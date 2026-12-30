/*
 * Licensed to the Apache Software Foundation (ASF) under one
 * or more contributor license agreements.  See the NOTICE file
 * distributed with this work for additional information
 * regarding copyright ownership.  The ASF licenses this file
 * to you under the Apache License, Version 2.0 (the
 * "License"); you may not use this file except in compliance
 * with the License.  You may obtain a copy of the License at
 *
 *   http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing,
 * software distributed under the License is distributed on an
 * "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
 * KIND, either express or implied.  See the License for the
 * specific language governing permissions and limitations
 * under the License.
 */
package org.apache.syncope.core.logic;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyBoolean;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.when;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import org.apache.commons.lang3.tuple.Pair;
import org.apache.syncope.common.lib.SyncopeConstants;
import org.apache.syncope.common.lib.request.AnyObjectCR;
import org.apache.syncope.common.lib.request.AnyObjectUR;
import org.apache.syncope.common.lib.request.GroupCR;
import org.apache.syncope.common.lib.request.GroupUR;
import org.apache.syncope.common.lib.request.UserCR;
import org.apache.syncope.common.lib.request.UserUR;
import org.apache.syncope.common.lib.scim.SCIMConf;
import org.apache.syncope.common.lib.scim.SCIMExtensionAnyObjectConf;
import org.apache.syncope.common.lib.scim.SCIMGroupConf;
import org.apache.syncope.common.lib.scim.SCIMUserConf;
import org.apache.syncope.common.lib.to.AnyObjectTO;
import org.apache.syncope.common.lib.to.GroupTO;
import org.apache.syncope.common.lib.to.UserTO;
import org.apache.syncope.common.lib.types.PatchOperation;
import org.apache.syncope.core.logic.scim.SCIMConfManager;
import org.apache.syncope.core.persistence.api.dao.GroupDAO;
import org.apache.syncope.core.persistence.api.dao.NotFoundException;
import org.apache.syncope.core.provisioning.api.jexl.JexlTools;
import org.apache.syncope.core.spring.security.AuthDataAccessor;
import org.apache.syncope.ext.scimv2.api.BadRequestException;
import org.apache.syncope.ext.scimv2.api.data.SCIMAnyObject;
import org.apache.syncope.ext.scimv2.api.data.SCIMGroup;
import org.apache.syncope.ext.scimv2.api.data.SCIMPatchOp;
import org.apache.syncope.ext.scimv2.api.data.SCIMPatchOperation;
import org.apache.syncope.ext.scimv2.api.data.SCIMUser;
import org.apache.syncope.ext.scimv2.api.type.PatchOp;
import org.apache.syncope.ext.scimv2.api.type.Resource;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;
import org.springframework.data.domain.PageImpl;

@RunWith(MockitoJUnitRunner.class)
public class SCIMDataBinderLLM3Test {

    @Mock
    private SCIMConfManager confManager;

    @Mock
    private UserLogicOp userLogic;

    @Mock
    private AuthDataAccessor authDataAccessor;

    @Mock
    private GroupDAO groupDAO;

    @Mock
    private JexlTools jexlTools;

    private SCIMDataBinder binder;
    private SCIMConf conf;

    @Before
    public void setUp() {
        binder = new SCIMDataBinder(confManager, userLogic, authDataAccessor, groupDAO, jexlTools);
        conf = new SCIMConf();
        conf.setUserConf(new SCIMUserConf());
        conf.setGroupConf(new SCIMGroupConf());

        SCIMExtensionAnyObjectConf extConf = new SCIMExtensionAnyObjectConf();
        extConf.setType("PRINTER");
        conf.getExtensionAnyObjectsConf().add(extConf);

        lenient().when(confManager.get()).thenReturn(conf);
        lenient().when(authDataAccessor.getAuthorities(any(), any())).thenReturn(Collections.emptySet());
    }

    // --- filter2JexlExpression ---

    @Test
    public void testFilter2JexlExpressionBasic() {
        String translated = SCIMDataBinder.filter2JexlExpression(
                "userName sw \"j\" and emails.value co \"@example\" and title ew \"Engineer\" and nickName pr");
        assertEquals(
                "userName =^ \"j\" and emails.value =~ \"@example\" and title =$ \"Engineer\" and not(empty(nickName))",
                translated);
    }

    @Test(expected = NullPointerException.class)
    public void testFilter2JexlExpressionNullThrowsNPE() {
        SCIMDataBinder.filter2JexlExpression(null);
    }

    @Test
    public void testFilter2JexlExpressionPresenceEdgeCases() {
        assertEquals("not(empty(title)) and userName eq \"alice\"",
                SCIMDataBinder.filter2JexlExpression("title pr and userName eq \"alice\""));
    }

    // --- User conversions ---

    @Test
    public void testToSCIMUserBasic() {
        UserTO userTO = new UserTO();
        userTO.setKey("u1");
        userTO.setUsername("alice");
        userTO.setCreationDate(OffsetDateTime.now());
        userTO.setSuspended(false);

        SCIMUser scimUser = binder.toSCIMUser(
                userTO, "http://localhost/Users/u1", Collections.emptyList(), Collections.emptyList());

        assertEquals("u1", scimUser.getId());
        assertEquals("alice", scimUser.getUserName());
        assertTrue(scimUser.getActive());
    }

    @Test
    public void testToSCIMUserFallbackDateAndFiltering() {
        UserTO userTO = new UserTO();
        userTO.setKey("u2");
        userTO.setUsername("bob");
        OffsetDateTime created = OffsetDateTime.now();
        userTO.setCreationDate(created);
        userTO.setLastChangeDate(null);

        SCIMUser scimUser = binder.toSCIMUser(
                userTO, "http://localhost/Users/u2", Collections.emptyList(), List.of("userName"));

        assertEquals(created, scimUser.getMeta().getLastModified());
        assertNull(scimUser.getUserName());
    }

    @Test
    public void testToUserTOBasic() {
        SCIMUser scimUser = new SCIMUser("u1", List.of(Resource.User.schema()), null, "alice", true);
        scimUser.setPassword("secret");

        UserTO userTO = binder.toUserTO(scimUser, true);
        assertEquals("u1", userTO.getKey());
        assertEquals("alice", userTO.getUsername());
        assertEquals(SyncopeConstants.ROOT_REALM, userTO.getRealm());
    }

    @Test(expected = BadRequestException.class)
    public void testToUserTOInvalidSchemasThrowsBadRequest() {
        SCIMUser scimUser = new SCIMUser("u1", List.of("urn:invalid:schema"), null, "alice", true);
        binder.toUserTO(scimUser, true);
    }

    @Test
    public void testToUserCRBasic() {
        SCIMUser scimUser = new SCIMUser("u1", List.of(Resource.User.schema()), null, "alice", true);
        UserCR userCR = binder.toUserCR(scimUser);
        assertNotNull(userCR);
        assertEquals("alice", userCR.getUsername());
    }

    @Test
    public void testPopulateUserURBasic() {
        UserTO before = new UserTO();
        before.setKey("u1");
        before.setRealm("/other");
        before.setUsername("alice");

        SCIMUser after = new SCIMUser("u1", List.of(Resource.User.schema()), null, "alice2", true);
        after.setPassword("newPass");

        UserUR userUR = new UserUR.Builder("u1").build();
        SCIMPatchOperation op = new SCIMPatchOperation();
        op.setOp(PatchOp.replace);

        binder.populateUserUR(userUR, before, after, List.of("res1"), op);

        assertEquals(PatchOperation.ADD_REPLACE, userUR.getRealm().getOperation());
        assertNotNull(userUR.getPassword());
        assertEquals("alice2", userUR.getUsername().getValue());
    }

    @Test
    public void testPopulateUserURRemoveOperation() {
        conf.getUserConf().setTitle("titleAttr");
        UserTO before = new UserTO();
        before.setKey("u1");
        before.setRealm(SyncopeConstants.ROOT_REALM);
        before.getPlainAttrs().add(new org.apache.syncope.common.lib.Attr.Builder("titleAttr").value("Dev").build());

        SCIMUser after = new SCIMUser("u1", List.of(Resource.User.schema()), null, null, true);
        after.setTitle("Dev");

        UserUR userUR = new UserUR.Builder("u1").build();
        SCIMPatchOperation op = new SCIMPatchOperation();
        op.setOp(PatchOp.remove);

        binder.populateUserUR(userUR, before, after, Collections.emptyList(), op);

        assertFalse(userUR.getPlainAttrs().isEmpty());
        assertEquals(PatchOperation.DELETE, userUR.getPlainAttrs().iterator().next().getOperation());
    }

    @Test
    public void testToUserUpdateBasic() {
        UserTO before = new UserTO();
        before.setKey("u1");
        before.setUsername("alice");

        SCIMPatchOperation op = new SCIMPatchOperation();
        op.setOp(PatchOp.replace);
        op.setPath(SCIMDataBinderFactory.setPatchPath("userName"));
        op.setValue(List.of("alice-new"));

        SCIMPatchOp patch = new SCIMPatchOp();
        patch.setOperations(new ArrayList<>());
        patch.getOperations().add(op);

        var result = binder.toUserUpdate(before, patch);
        assertEquals(1, result.getLeft().size());
        assertEquals("alice-new", result.getLeft().get(0).getUsername().getValue());
    }

    @Test
    public void testToUserUpdateActiveStringWorkaround() {
        UserTO before = new UserTO();
        before.setKey("u1");

        SCIMPatchOperation op = new SCIMPatchOperation();
        op.setOp(PatchOp.replace);
        op.setPath(SCIMDataBinderFactory.setPatchPath("active"));
        op.setValue(List.of("false"));

        SCIMPatchOp patch = new SCIMPatchOp();
        patch.setOperations(new ArrayList<>());
        patch.getOperations().add(op);

        Pair<List<UserUR>, ?> result = binder.toUserUpdate(before, patch);
        assertNotNull(result.getRight());
    }

    // --- Group conversions ---

    @Test
    public void testToSCIMGroupBasic() {
        GroupTO groupTO = new GroupTO();
        groupTO.setKey("g1");
        groupTO.setName("admins");
        groupTO.setCreationDate(OffsetDateTime.now());

        org.apache.syncope.core.persistence.api.entity.group.Group groupEntity =
                org.mockito.Mockito.mock(org.apache.syncope.core.persistence.api.entity.group.Group.class);
        doReturn(Optional.of(groupEntity)).when(groupDAO).findById("g1");
        when(groupDAO.findUMemberships(eq(groupEntity), any())).thenReturn(Collections.emptyList());
        when(userLogic.search(any(), any(), any(), anyBoolean(), anyBoolean()))
                .thenReturn(new PageImpl<>(Collections.emptyList()));

        SCIMGroup scimGroup = binder.toSCIMGroup(
                groupTO, "http://localhost/Groups/g1", Collections.emptyList(), Collections.emptyList());
        assertEquals("g1", scimGroup.getId());
        assertEquals("admins", scimGroup.getDisplayName());
    }

    @Test(expected = NotFoundException.class)
    public void testToSCIMGroupMissingGroupThrowsNotFound() {
        GroupTO groupTO = new GroupTO();
        groupTO.setKey("missing");
        groupTO.setName("admins");
        groupTO.setCreationDate(OffsetDateTime.now());

        when(userLogic.search(any(), any(), any(), anyBoolean(), anyBoolean()))
                .thenReturn(new PageImpl<>(Collections.emptyList()));
        when(groupDAO.findById("missing")).thenReturn(Optional.empty());

        binder.toSCIMGroup(groupTO, "http://localhost/Groups/missing", Collections.emptyList(), Collections.emptyList());
    }

    @Test
    public void testToGroupTOBasic() {
        SCIMGroup scimGroup = new SCIMGroup("g1", List.of(Resource.Group.schema()), null, "admins");
        GroupTO groupTO = binder.toGroupTO(scimGroup, true);
        assertEquals("g1", groupTO.getKey());
        assertEquals("admins", groupTO.getName());
    }

    @Test(expected = BadRequestException.class)
    public void testToGroupTOInvalidSchemasThrowsBadRequest() {
        SCIMGroup scimGroup = new SCIMGroup("g1", List.of("urn:bad:group"), null, "admins");
        binder.toGroupTO(scimGroup, true);
    }

    @Test
    public void testToGroupCRBasic() {
        SCIMGroup scimGroup = new SCIMGroup("g1", List.of(Resource.Group.schema()), null, "admins");
        GroupCR groupCR = binder.toGroupCR(scimGroup);
        assertEquals("admins", groupCR.getName());
    }

    @Test
    public void testToGroupURBasic() {
        GroupTO before = new GroupTO();
        before.setKey("g1");

        SCIMPatchOperation op = new SCIMPatchOperation();
        op.setOp(PatchOp.replace);
        op.setPath(SCIMDataBinderFactory.setPatchPath("displayName"));
        op.setValue(List.of("renamed"));

        GroupUR groupUR = binder.toGroupUR(before, op);
        assertEquals("renamed", groupUR.getName().getValue());
    }

    @Test(expected = UnsupportedOperationException.class)
    public void testToGroupURNullPathThrowsUnsupported() {
        GroupTO before = new GroupTO();
        before.setKey("g1");
        binder.toGroupUR(before, new SCIMPatchOperation());
    }

    // --- AnyObject conversions ---

    @Test
    public void testToSCIMAnyObjectBasic() {
        AnyObjectTO anyObjectTO = new AnyObjectTO();
        anyObjectTO.setKey("a1");
        anyObjectTO.setType("PRINTER");
        anyObjectTO.setName("LaserJet");
        anyObjectTO.setCreationDate(OffsetDateTime.now());

        SCIMAnyObject scimAnyObject = binder.toSCIMAnyObject(
                anyObjectTO, "http://localhost/PRINTER/a1", Collections.emptyList(), Collections.emptyList());
        assertEquals("a1", scimAnyObject.getId());
        assertEquals("LaserJet", scimAnyObject.getDisplayName());
    }

    @Test(expected = NotFoundException.class)
    public void testToSCIMAnyObjectMissingConfThrowsNotFound() {
        AnyObjectTO anyObjectTO = new AnyObjectTO();
        anyObjectTO.setKey("a1");
        anyObjectTO.setType("UNKNOWN");
        anyObjectTO.setCreationDate(OffsetDateTime.now());

        binder.toSCIMAnyObject(anyObjectTO, "http://localhost/UNKNOWN/a1", Collections.emptyList(), Collections.emptyList());
    }

    @Test
    public void testToAnyObjectTOBasic() {
        String urn = "urn:ietf:params:scim:schemas:extension:syncope:2.0:PRINTER";
        SCIMAnyObject scimAnyObject = new SCIMAnyObject("a1", List.of(urn), null, "LaserJet");
        AnyObjectTO anyObjectTO = binder.toAnyObjectTO(scimAnyObject, true);
        assertEquals("PRINTER", anyObjectTO.getType());
        assertEquals("LaserJet", anyObjectTO.getName());
    }

    @Test(expected = BadRequestException.class)
    public void testToAnyObjectTOInvalidSchemasThrowsBadRequest() {
        String urn = "urn:ietf:params:scim:schemas:extension:syncope:2.0:PRINTER";
        SCIMAnyObject scimAnyObject = new SCIMAnyObject("a1", List.of("urn:wrong"), null, "LaserJet");
        binder.toAnyObjectTO(scimAnyObject, true);
    }

    @Test
    public void testToAnyObjectCRBasic() {
        String urn = "urn:ietf:params:scim:schemas:extension:syncope:2.0:PRINTER";
        SCIMAnyObject scimAnyObject = new SCIMAnyObject("a1", List.of(urn), null, "LaserJet");
        AnyObjectCR anyObjectCR = binder.toAnyObjectCR(scimAnyObject);
        assertEquals("LaserJet", anyObjectCR.getName());
    }

    @Test
    public void testToAnyObjectURBasic() {
        AnyObjectTO before = new AnyObjectTO();
        before.setKey("a1");
        before.setType("PRINTER");

        SCIMPatchOperation op = new SCIMPatchOperation();
        op.setOp(PatchOp.replace);
        op.setPath(SCIMDataBinderFactory.setPatchPath("displayName"));
        op.setValue(List.of("LaserJet-Pro"));

        AnyObjectUR anyObjectUR = binder.toAnyObjectUR(before, op);
        assertEquals("LaserJet-Pro", anyObjectUR.getName().getValue());
    }

    @Test(expected = UnsupportedOperationException.class)
    public void testToAnyObjectURNullPathThrowsUnsupported() {
        AnyObjectTO before = new AnyObjectTO();
        before.setKey("a1");
        binder.toAnyObjectUR(before, new SCIMPatchOperation());
    }
}