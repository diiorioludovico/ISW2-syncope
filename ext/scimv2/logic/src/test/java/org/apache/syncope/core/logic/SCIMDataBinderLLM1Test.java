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
import static org.junit.Assert.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyBoolean;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import org.apache.commons.lang3.tuple.Pair;
import org.apache.syncope.common.lib.Attr;
import org.apache.syncope.common.lib.SyncopeConstants;
import org.apache.syncope.common.lib.request.AnyObjectCR;
import org.apache.syncope.common.lib.request.AnyObjectUR;
import org.apache.syncope.common.lib.request.GroupCR;
import org.apache.syncope.common.lib.request.GroupUR;
import org.apache.syncope.common.lib.request.StatusR;
import org.apache.syncope.common.lib.request.UserCR;
import org.apache.syncope.common.lib.request.UserUR;
import org.apache.syncope.common.lib.scim.SCIMComplexConf;
import org.apache.syncope.common.lib.scim.SCIMConf;
import org.apache.syncope.common.lib.scim.SCIMEnterpriseUserConf;
import org.apache.syncope.common.lib.scim.SCIMExtensionAnyObjectConf;
import org.apache.syncope.common.lib.scim.SCIMExtensionAnyConf;
import org.apache.syncope.common.lib.scim.SCIMGroupConf;
import org.apache.syncope.common.lib.scim.SCIMManagerConf;
import org.apache.syncope.common.lib.scim.SCIMUserAddressConf;
import org.apache.syncope.common.lib.scim.SCIMUserConf;
import org.apache.syncope.common.lib.scim.SCIMUserNameConf;
import org.apache.syncope.common.lib.scim.types.AddressCanonicalType;
import org.apache.syncope.common.lib.scim.types.EmailCanonicalType;
import org.apache.syncope.common.lib.to.AnyObjectTO;
import org.apache.syncope.common.lib.to.GroupTO;
import org.apache.syncope.common.lib.to.MembershipTO;
import org.apache.syncope.common.lib.to.UserTO;
import org.apache.syncope.common.lib.types.PatchOperation;
import org.apache.syncope.common.lib.types.StatusRType;
import org.apache.syncope.core.logic.scim.SCIMConfManager;
import org.apache.syncope.core.persistence.api.dao.GroupDAO;
import org.apache.syncope.core.persistence.api.dao.NotFoundException;
import org.apache.syncope.core.persistence.api.entity.group.Group;
import org.apache.syncope.core.persistence.api.entity.user.UMembership;
import org.apache.syncope.core.persistence.api.entity.user.User;
import org.apache.syncope.core.provisioning.api.jexl.JexlTools;
import org.apache.syncope.core.spring.security.AuthDataAccessor;
import org.apache.syncope.core.spring.security.SyncopeGrantedAuthority;
import org.apache.syncope.ext.scimv2.api.BadRequestException;
import org.apache.syncope.ext.scimv2.api.data.SCIMAnyObject;
import org.apache.syncope.ext.scimv2.api.data.SCIMComplexValue;
import org.apache.syncope.ext.scimv2.api.data.SCIMEnterpriseInfo;
import org.apache.syncope.ext.scimv2.api.data.SCIMExtensionInfo;
import org.apache.syncope.ext.scimv2.api.data.SCIMGroup;
import org.apache.syncope.ext.scimv2.api.data.SCIMPatchOp;
import org.apache.syncope.ext.scimv2.api.data.SCIMPatchOperation;
import org.apache.syncope.ext.scimv2.api.data.SCIMUser;
import org.apache.syncope.ext.scimv2.api.data.SCIMUserAddress;
import org.apache.syncope.ext.scimv2.api.data.SCIMUserManager;
import org.apache.syncope.ext.scimv2.api.data.SCIMUserName;
import org.apache.syncope.ext.scimv2.api.data.Value;
import org.apache.syncope.ext.scimv2.api.type.PatchOp;
import org.apache.syncope.ext.scimv2.api.type.Resource;
import org.junit.Before;
import org.junit.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

public class SCIMDataBinderLLM1Test {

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

    private SCIMConf scimConf;

    @Before
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        binder = new SCIMDataBinder(confManager, userLogic, authDataAccessor, groupDAO, jexlTools);

        scimConf = new SCIMConf();
        SCIMUserConf userConf = new SCIMUserConf();
        userConf.setExternalId("externalIdAttr");
        userConf.setDisplayName("displayNameAttr");
        userConf.setNickName("nickNameAttr");
        userConf.setProfileUrl("profileUrlAttr");
        userConf.setTitle("titleAttr");
        userConf.setUserType("userTypeAttr");
        userConf.setPreferredLanguage("langAttr");
        userConf.setLocale("localeAttr");
        userConf.setTimezone("tzAttr");

        SCIMUserNameConf nameConf = new SCIMUserNameConf();
        nameConf.setFamilyName("surname");
        nameConf.setFormatted("fullname");
        nameConf.setGivenName("firstname");
        nameConf.setHonorificPrefix("prefix");
        nameConf.setHonorificSuffix("suffix");
        nameConf.setMiddleName("middlename");
        userConf.setName(nameConf);

        SCIMComplexConf<EmailCanonicalType> emailConf = new SCIMComplexConf<>();
        emailConf.setType(EmailCanonicalType.work);
        emailConf.setValue("email");
        emailConf.setDisplay("emailDisplay");
        emailConf.setPrimary(true);
        userConf.getEmails().add(emailConf);

        SCIMUserAddressConf addressConf = new SCIMUserAddressConf();
        addressConf.setType(AddressCanonicalType.work);
        addressConf.setFormatted("addrFormatted");
        addressConf.setStreetAddress("street");
        addressConf.setLocality("city");
        addressConf.setRegion("region");
        addressConf.setPostalCode("zip");
        addressConf.setCountry("country");
        addressConf.setPrimary(true);
        userConf.getAddresses().add(addressConf);

        userConf.getX509Certificates().add("certAttr");
        scimConf.setUserConf(userConf);

        SCIMEnterpriseUserConf enterpriseConf = new SCIMEnterpriseUserConf();
        enterpriseConf.setEmployeeNumber("empNo");
        enterpriseConf.setCostCenter("costCenter");
        enterpriseConf.setOrganization("org");
        enterpriseConf.setDivision("division");
        enterpriseConf.setDepartment("dept");
        SCIMManagerConf managerConf = new SCIMManagerConf();
        managerConf.setKey("managerKey");
        managerConf.setDisplayName("managerName");
        enterpriseConf.setManager(managerConf);
        scimConf.setEnterpriseUserConf(enterpriseConf);

        SCIMExtensionAnyConf extUserConf = new SCIMExtensionAnyConf();
        extUserConf.getAttributes().add(SCIMDataBinderFactory.createSCIMItem("customAttr", "syncopeCustomAttr"));
        scimConf.setExtensionUserConf(extUserConf);

        SCIMGroupConf groupConf = new SCIMGroupConf();
        groupConf.setExternalId("groupExtId");
        scimConf.setGroupConf(groupConf);

        SCIMExtensionAnyObjectConf extAnyConf = new SCIMExtensionAnyObjectConf();
        extAnyConf.setType("PRINTER");
        extAnyConf.setExternalId("printerExtId");
        extUserConf.getAttributes().add(SCIMDataBinderFactory.createSCIMItem("model", "printerModel"));
        scimConf.getExtensionAnyObjectsConf().add(extAnyConf);

        when(confManager.get()).thenReturn(scimConf);
    }

    @Test
    public void testFilter2JexlExpression() {
        assertEquals("userName =~ 'foo'", SCIMDataBinder.filter2JexlExpression("userName co 'foo'"));
        assertEquals("userName =^ 'bar'", SCIMDataBinder.filter2JexlExpression("userName sw 'bar'"));
        assertEquals("userName =$ 'baz'", SCIMDataBinder.filter2JexlExpression("userName ew 'baz'"));
        assertEquals("not(empty(email))", SCIMDataBinder.filter2JexlExpression("email pr"));
        assertEquals("not(empty(email)) and userName =~ 'a'",
                SCIMDataBinder.filter2JexlExpression("email pr and userName co 'a'"));
    }

    @Test
    public void testToSCIMUser() {
        UserTO userTO = new UserTO();
        userTO.setKey("u1");
        userTO.setUsername("jdoe");
        userTO.setSuspended(false);
        userTO.setCreationDate(OffsetDateTime.now());
        userTO.getPlainAttrs().add(new Attr.Builder("externalIdAttr").value("ext-1").build());
        userTO.getPlainAttrs().add(new Attr.Builder("surname").value("Doe").build());
        userTO.getPlainAttrs().add(new Attr.Builder("firstname").value("John").build());
        userTO.getPlainAttrs().add(new Attr.Builder("email").value("john.doe@example.com").build());
        userTO.getPlainAttrs().add(new Attr.Builder("street").value("123 Main St").build());
        userTO.getPlainAttrs().add(new Attr.Builder("certAttr").value("CERTDATA").build());
        userTO.getPlainAttrs().add(new Attr.Builder("empNo").value("E123").build());
        userTO.getPlainAttrs().add(new Attr.Builder("managerKey").value("mgr1").build());
        userTO.getPlainAttrs().add(new Attr.Builder("syncopeCustomAttr").value("customVal").build());
        userTO.getMemberships().add(new MembershipTO.Builder("g1").groupName("Group1").build());
        userTO.getRoles().add("UserRole");

        UserTO managerTO = new UserTO();
        managerTO.setKey("mgr1");
        managerTO.getPlainAttrs().add(new Attr.Builder("managerName").value("Boss").build());
        when(userLogic.read("mgr1")).thenReturn(managerTO);

        SyncopeGrantedAuthority authority = new SyncopeGrantedAuthority("USER_READ", SyncopeConstants.ROOT_REALM);
        when(authDataAccessor.getAuthorities("jdoe", null)).thenReturn(Set.of(authority));

        SCIMUser result = binder.toSCIMUser(
                userTO, "http://localhost/scim/v2/Users/u1", Collections.emptyList(), Collections.emptyList());

        assertNotNull(result);
        assertEquals("u1", result.getId());
        assertEquals("jdoe", result.getUserName());
        assertTrue(result.isActive());
        assertEquals("ext-1", result.getExternalId());
        assertEquals("Doe", result.getName().getFamilyName());
        assertEquals("John", result.getName().getGivenName());
        assertEquals(1, result.getEmails().size());
        assertEquals("john.doe@example.com", result.getEmails().getFirst().getValue());
        assertEquals(1, result.getAddresses().size());
        assertEquals("123 Main St", result.getAddresses().getFirst().getStreetAddress());
        assertEquals(1, result.getX509Certificates().size());
        assertEquals("E123", result.getEnterpriseInfo().getEmployeeNumber());
        assertEquals("mgr1", result.getEnterpriseInfo().getManager().getValue());
        assertEquals("Boss", result.getEnterpriseInfo().getManager().getDisplayName());
        assertEquals("customVal", result.getExtensionInfo().getAttributes().get("customAttr"));
        assertEquals(1, result.getGroups().size());
        assertEquals(1, result.getEntitlements().size());
        assertEquals(1, result.getRoles().size());
    }

    @Test
    public void testToUserTOAndToUserCR() {
        List<String> schemas = List.of(
                Resource.User.schema(),
                Resource.EnterpriseUser.schema(),
                Resource.ExtensionUser.schema());
        SCIMUser scimUser = new SCIMUser("u2", schemas, null, "asmith", true);
        scimUser.setExternalId("ext-2");
        SCIMUserName name = new SCIMUserName();
        name.setFamilyName("Smith");
        name.setGivenName("Alice");
        scimUser.setName(name);
        scimUser.setPassword("secret");

        SCIMComplexValue email = new SCIMComplexValue();
        email.setType(EmailCanonicalType.work.name());
        email.setValue("alice@example.com");
        scimUser.getEmails().add(email);

        SCIMUserAddress address = new SCIMUserAddress();
        address.setType(AddressCanonicalType.work.name());
        address.setStreetAddress("456 Oak Ave");
        scimUser.getAddresses().add(address);

        scimUser.getX509Certificates().add(new Value("CERT2"));

        SCIMEnterpriseInfo ent = new SCIMEnterpriseInfo();
        ent.setEmployeeNumber("E456");
        SCIMUserManager mgr = new SCIMUserManager();
        mgr.setValue("mgr2");
        ent.setManager(mgr);
        scimUser.setEnterpriseInfo(ent);

        SCIMExtensionInfo ext = new SCIMExtensionInfo();
        ext.getAttributes().put("customAttr", "customVal2");
        scimUser.setExtensionInfo(ext);

        UserTO userTO = binder.toUserTO(scimUser, true);
        assertEquals("u2", userTO.getKey());
        assertEquals("asmith", userTO.getUsername());
        assertEquals("secret", userTO.getPassword());
        assertEquals(SyncopeConstants.ROOT_REALM, userTO.getRealm());
        assertEquals("Smith", userTO.getPlainAttr("surname").orElseThrow().getValues().getFirst());
        assertEquals("alice@example.com", userTO.getPlainAttr("email").orElseThrow().getValues().getFirst());
        assertEquals("E456", userTO.getPlainAttr("empNo").orElseThrow().getValues().getFirst());
        assertEquals("customVal2", userTO.getPlainAttr("syncopeCustomAttr").orElseThrow().getValues().getFirst());

        UserCR userCR = binder.toUserCR(scimUser);
        assertEquals("asmith", userCR.getUsername());
        assertEquals("secret", userCR.getPassword());
    }

    @Test(expected = BadRequestException.class)
    public void testToUserTOInvalidSchemas() {
        SCIMUser scimUser = new SCIMUser("u2", List.of(Resource.User.schema()), null, "asmith", true);
        binder.toUserTO(scimUser, true);
    }

    @Test
    public void testPopulateUserUR() {
        UserTO before = new UserTO();
        before.setKey("u1");
        before.setUsername("olduser");
        before.setRealm("/even");

        SCIMUser after = new SCIMUser("u1", List.of(Resource.User.schema()), null, "newuser", true);
        after.setPassword("newpass");
        after.setDisplayName("New Display");

        UserUR userUR = new UserUR.Builder("u1").build();
        SCIMPatchOperation op = new SCIMPatchOperation();
        op.setOp(PatchOp.replace);

        binder.populateUserUR(userUR, before, after, List.of("res1"), op);

        assertEquals(SyncopeConstants.ROOT_REALM, userUR.getRealm().getValue());
        assertEquals("newuser", userUR.getUsername().getValue());
        assertEquals("newpass", userUR.getPassword().getValue());
        assertTrue(userUR.getPlainAttrs().stream()
                .anyMatch(p -> "displayNameAttr".equals(p.getAttr().getSchema())
                && "New Display".equals(p.getAttr().getValues().getFirst())));
    }

    @Test
    public void testToUserUpdate() {
        UserTO before = new UserTO();
        before.setKey("u1");
        before.setUsername("jdoe");
        before.setSuspended(false);

        SCIMPatchOp patch = new SCIMPatchOp();
        patch.setOperations(new ArrayList<>());

        SCIMPatchOperation activeOp = new SCIMPatchOperation();
        activeOp.setOp(PatchOp.replace);
        activeOp.setPath(SCIMDataBinderFactory.setPatchPath("active"));
        activeOp.setValue(List.of("false"));
        patch.getOperations().add(activeOp);

        SCIMPatchOperation nameOp = new SCIMPatchOperation();
        nameOp.setOp(PatchOp.replace);
        nameOp.setPath(SCIMDataBinderFactory.setPatchPath("userName"));
        nameOp.setValue(List.of("jdoe2"));
        patch.getOperations().add(nameOp);

        SCIMPatchOperation extOp = new SCIMPatchOperation();
        extOp.setOp(PatchOp.add);
        extOp.setPath(SCIMDataBinderFactory.setPatchPath("customAttr"));
        extOp.setValue(List.of("val"));
        patch.getOperations().add(extOp);

        Pair<List<UserUR>, StatusR> result = binder.toUserUpdate(before, patch);
        assertNotNull(result.getRight());
        assertEquals(StatusRType.SUSPEND, result.getRight().getType());
        assertEquals(1, result.getLeft().size());
        assertEquals("jdoe2", result.getLeft().getFirst().getUsername().getValue());
        assertTrue(result.getLeft().getFirst().getPlainAttrs().stream()
                .anyMatch(p -> "syncopeCustomAttr".equals(p.getAttr().getSchema())));
    }

    @Test
    public void testToSCIMGroup() {
        GroupTO groupTO = new GroupTO();
        groupTO.setKey("g1");
        groupTO.setName("Admins");
        groupTO.setCreationDate(OffsetDateTime.now());
        groupTO.getPlainAttrs().add(new Attr.Builder("groupExtId").value("g-ext-1").build());

        Group groupEntity = mock(Group.class);
        doReturn(Optional.of(groupEntity)).when(groupDAO).findById("g1");

        Page<UserTO> page = new PageImpl<>(List.of(), Pageable.unpaged(), 1);
        when(userLogic.search(any(), any(), anyString(), anyBoolean(), anyBoolean())).thenReturn(page);

        UMembership memb = mock(UMembership.class);
        User user = mock(User.class);
        when(user.getKey()).thenReturn("u1");
        when(user.getUsername()).thenReturn("jdoe");
        when(memb.getKey()).thenReturn("m1");
        when(memb.getLeftEnd()).thenReturn(user);
        when(groupDAO.findUMemberships(any(), any())).thenReturn(List.of(memb));

        SCIMGroup scimGroup = binder.toSCIMGroup(
                groupTO, "http://localhost/scim/v2/Groups/g1", Collections.emptyList(), Collections.emptyList());

        assertEquals("g1", scimGroup.getId());
        assertEquals("Admins", scimGroup.getDisplayName());
        assertEquals("g-ext-1", scimGroup.getExternalId());
        assertFalse(scimGroup.getMembers().isEmpty());
        assertEquals("u1", scimGroup.getMembers().getFirst().getValue());
    }

    @Test
    public void testToGroupTOAndToGroupCRAndToGroupUR() {
        SCIMGroup scimGroup = new SCIMGroup("g1", List.of(Resource.Group.schema()), null, "Developers");
        scimGroup.setExternalId("dev-ext");

        GroupTO groupTO = binder.toGroupTO(scimGroup, true);
        assertEquals("g1", groupTO.getKey());
        assertEquals("Developers", groupTO.getName());
        assertEquals("dev-ext", groupTO.getPlainAttr("groupExtId").orElseThrow().getValues().getFirst());

        GroupCR groupCR = binder.toGroupCR(scimGroup);
        assertEquals("Developers", groupCR.getName());

        SCIMPatchOperation op = new SCIMPatchOperation();
        op.setOp(PatchOp.replace);
        op.setPath(SCIMDataBinderFactory.setPatchPath("displayName"));
        op.setValue(List.of("NewDevs"));

        GroupUR groupUR = binder.toGroupUR(groupTO, op);
        assertEquals("NewDevs", groupUR.getName().getValue());
        assertEquals(PatchOperation.ADD_REPLACE, groupUR.getName().getOperation());
    }

    @Test(expected = UnsupportedOperationException.class)
    public void testToGroupURNullPath() {
        SCIMPatchOperation op = new SCIMPatchOperation();
        op.setPath(null);
        binder.toGroupUR(new GroupTO(), op);
    }

    /*@Test
    public void testToSCIMAnyObjectAndConversions() {
        AnyObjectTO anyTO = new AnyObjectTO();
        anyTO.setKey("ao1");
        anyTO.setType("PRINTER");
        anyTO.setName("LaserJet");
        anyTO.setCreationDate(OffsetDateTime.now());
        anyTO.getPlainAttrs().add(new Attr.Builder("printerExtId").value("p-ext-1").build());
        anyTO.getPlainAttrs().add(new Attr.Builder("printerModel").value("HP-1000").build());

        SCIMAnyObject scimAny = binder.toSCIMAnyObject(
                anyTO, "http://localhost/scim/v2/AnyObjects/ao1", Collections.emptyList(), Collections.emptyList());

        assertEquals("ao1", scimAny.getId());
        assertEquals("LaserJet", scimAny.getDisplayName());
        assertEquals("p-ext-1", scimAny.getExternalId());
        assertEquals("HP-1000", scimAny.getExtensionInfo().getAttributes().get("model"));

        AnyObjectTO convertedTO = binder.toAnyObjectTO(scimAny, true);
        assertEquals("PRINTER", convertedTO.getType());
        assertEquals("LaserJet", convertedTO.getName());

        AnyObjectCR anyCR = binder.toAnyObjectCR(scimAny);
        assertEquals("PRINTER", anyCR.getType());

        SCIMPatchOperation op = new SCIMPatchOperation();
        op.setOp(PatchOp.replace);
        op.setPath(SCIMDataBinderFactory.setPatchPath("displayName"));
        op.setValue(List.of("ColorLaser"));

        AnyObjectUR anyUR = binder.toAnyObjectUR(anyTO, op);
        assertEquals("ColorLaser", anyUR.getName().getValue());
    }*/

    @Test(expected = NotFoundException.class)
    public void testToSCIMAnyObjectNotFoundConf() {
        AnyObjectTO anyTO = new AnyObjectTO();
        anyTO.setType("UNKNOWN");
        binder.toSCIMAnyObject(anyTO, "loc", Collections.emptyList(), Collections.emptyList());
    }

    @Test(expected = UnsupportedOperationException.class)
    public void testToAnyObjectURNullPath() {
        SCIMPatchOperation op = new SCIMPatchOperation();
        op.setPath(null);
        binder.toAnyObjectUR(new AnyObjectTO(), op);
    }
}