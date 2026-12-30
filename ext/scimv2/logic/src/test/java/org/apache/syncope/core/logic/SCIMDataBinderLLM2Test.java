package org.apache.syncope.core.logic;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyBoolean;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.apache.commons.jexl3.JexlContext;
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
import org.apache.syncope.common.lib.scim.SCIMConf;
import org.apache.syncope.common.lib.scim.SCIMExtensionAnyObjectConf;
import org.apache.syncope.common.lib.to.AnyObjectTO;
import org.apache.syncope.common.lib.to.GroupTO;
import org.apache.syncope.common.lib.to.UserTO;
import org.apache.syncope.common.lib.to.Provision;
import org.apache.syncope.common.lib.types.AnyTypeKind;
import org.apache.syncope.common.lib.types.PatchOperation;
import org.apache.syncope.common.lib.types.StatusRType;
import org.apache.syncope.core.logic.scim.SCIMConfManager;
import org.apache.syncope.core.persistence.api.dao.GroupDAO;
import org.apache.syncope.core.persistence.api.dao.NotFoundException;
import org.apache.syncope.core.persistence.api.entity.ExternalResource;
import org.apache.syncope.core.persistence.api.entity.group.Group;
import org.apache.syncope.core.persistence.api.entity.user.UMembership;
import org.apache.syncope.core.provisioning.api.jexl.JexlTools;
import org.apache.syncope.core.spring.security.AuthDataAccessor;
import org.apache.syncope.ext.scimv2.api.BadRequestException;
import org.apache.syncope.ext.scimv2.api.data.SCIMAnyObject;
import org.apache.syncope.ext.scimv2.api.data.SCIMComplexValue;
import org.apache.syncope.ext.scimv2.api.data.SCIMGroup;
import org.apache.syncope.ext.scimv2.api.data.SCIMPatchOp;
import org.apache.syncope.ext.scimv2.api.data.SCIMPatchOperation;
import org.apache.syncope.ext.scimv2.api.data.SCIMUser;
import org.apache.syncope.ext.scimv2.api.data.Value;
import org.apache.syncope.ext.scimv2.api.type.PatchOp;
import org.apache.syncope.ext.scimv2.api.type.Resource;
import org.junit.Before;
import org.junit.Test;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public class SCIMDataBinderLLM2Test {

    private SCIMDataBinder scimDataBinder;

    private SCIMConfManager confManager;

    private UserLogicOp userLogic;

    private AuthDataAccessor authDataAccessor;

    private GroupDAO groupDAO;

    private JexlTools jexlTools;

    @Before
    public void setUp() {
        confManager = mock(SCIMConfManager.class);
        userLogic = mock(UserLogicOp.class);
        authDataAccessor = mock(AuthDataAccessor.class);
        groupDAO = mock(GroupDAO.class);
        jexlTools = mock(JexlTools.class);

        scimDataBinder = new SCIMDataBinder(
                confManager,
                userLogic,
                authDataAccessor,
                groupDAO,
                jexlTools);
    }

    @Test
    public void filter2JexlExpression_operators() {
        assertEquals("userName =~ \"john\"", SCIMDataBinder.filter2JexlExpression("userName co \"john\""));
        assertEquals("userName =^ \"jo\"", SCIMDataBinder.filter2JexlExpression("userName sw \"jo\""));
        assertEquals("userName =$ \"hn\"", SCIMDataBinder.filter2JexlExpression("userName ew \"hn\""));
    }

    @Test
    public void filter2JexlExpression_presentMiddleAndEnd() {
        String filter = "title pr and userType eq \"Employee\" and nickName pr";
        String expected = "not(empty(title)) and userType eq \"Employee\" and not(empty(nickName))";
        assertEquals(expected, SCIMDataBinder.filter2JexlExpression(filter));
    }

    @Test
    public void toSCIMUser_withAttributesFilterAndEnterpriseManager() {
        SCIMConf conf = SCIMDataBinderFactory.getSCIMConfiguration();
        when(confManager.get()).thenReturn(conf);

        UserTO managerUser = SCIMDataBinderUserFactory.getManager();
        when(userLogic.read(SCIMDataBinderUserFactory.MANAGER_ID)).thenReturn(managerUser);

        UserTO user = SCIMDataBinderUserFactory.createUserTO(new UserTO());
        String location = "https://example.test/scim/v2/Users/" + user.getKey();
        List<String> attributes = List.of(
                "userName",
                "active",
                "nickName",
                "userType",
                "locale",
                "addresses",
                "employeeNumber",
                "manager");

        SCIMUser result = scimDataBinder.toSCIMUser(user, location, attributes, List.of());

        assertNotNull(result);
        assertEquals(user.getKey(), result.getId());
        assertTrue(result.getSchemas().contains(Resource.User.schema()));
        assertTrue(result.getSchemas().contains(Resource.EnterpriseUser.schema()));
        assertEquals(user.getUsername(), result.getUserName());
        assertNotEquals(user.isSuspended(), result.getActive());
        assertEquals(user.getPlainAttr("nickName").orElseThrow().getValues().getFirst(), result.getNickName());
        assertEquals(user.getPlainAttr("userType").orElseThrow().getValues().getFirst(), result.getUserType());
        assertEquals(user.getPlainAttr("locale").orElseThrow().getValues().getFirst(), result.getLocale());
        assertFalse(result.getAddresses().isEmpty());
        assertEquals(
                user.getPlainAttr("employeeNumber").orElseThrow().getValues().getFirst(),
                result.getEnterpriseInfo().getEmployeeNumber());
        assertNotNull(result.getEnterpriseInfo().getManager());
        assertEquals(managerUser.getKey(), result.getEnterpriseInfo().getManager().getValue());
        assertNull(result.getExternalId());
    }

    @Test
    public void toSCIMUser_excludedAttributes() {
        SCIMConf conf = SCIMDataBinderFactory.getSCIMConfiguration();
        when(confManager.get()).thenReturn(conf);

        UserTO user = SCIMDataBinderUserFactory.createUserTO(new UserTO());
        String location = "https://example.test/scim/v2/Users/" + user.getKey();

        SCIMUser result = scimDataBinder.toSCIMUser(
                user, location, List.of(), List.of("userName", "externalId", "emails", "groups", "roles"));

        assertNotNull(result);
        assertNull(result.getUserName());
        assertNull(result.getExternalId());
        assertTrue(result.getEmails().isEmpty());
        assertTrue(result.getGroups().isEmpty());
        assertTrue(result.getRoles().isEmpty());
    }

    @Test
    public void toSCIMUser_managerReadFailureIsHandled() {
        SCIMConf conf = SCIMDataBinderFactory.getSCIMConfiguration();
        when(confManager.get()).thenReturn(conf);
        when(userLogic.read(anyString())).thenThrow(new NotFoundException("Manager not found"));

        UserTO user = SCIMDataBinderUserFactory.createUserTO(new UserTO());
        String location = "https://example.test/scim/v2/Users/" + user.getKey();

        SCIMUser result = scimDataBinder.toSCIMUser(user, location, List.of("manager"), List.of());

        assertNotNull(result);
        assertTrue(result.getEnterpriseInfo() == null || result.getEnterpriseInfo().getManager() == null);
    }

    @Test
    public void toUserTO_validSchemas() {
        SCIMConf conf = SCIMDataBinderFactory.getSCIMConfiguration();
        when(confManager.get()).thenReturn(conf);

        SCIMUser plainUser = SCIMDataBinderUserFactory.createPlainSCIMUser(true, true);
        SCIMUser user = SCIMDataBinderUserFactory.createSCIMUser(plainUser, true, true, true);

        UserTO result = scimDataBinder.toUserTO(user, true);

        assertNotNull(result);
        assertEquals(SyncopeConstants.ROOT_REALM, result.getRealm());
        assertEquals(user.getId(), result.getKey());
        assertEquals(user.getUserName(), result.getUsername());
        assertEquals(user.getNickName(), result.getPlainAttr("nickName").orElseThrow().getValues().getFirst());
        assertEquals(user.getUserType(), result.getPlainAttr("userType").orElseThrow().getValues().getFirst());
        assertEquals(user.getLocale(), result.getPlainAttr("locale").orElseThrow().getValues().getFirst());
        assertEquals(
                user.getAddresses().getFirst().getFormatted(),
                result.getPlainAttr("addressFormatted").orElseThrow().getValues().getFirst());
        assertEquals(
                user.getEnterpriseInfo().getEmployeeNumber(),
                result.getPlainAttr("employeeNumber").orElseThrow().getValues().getFirst());
    }

    @Test(expected = BadRequestException.class)
    public void toUserTO_invalidSchemasThrowsBadRequest() {
        SCIMConf conf = SCIMDataBinderFactory.getSCIMConfiguration();
        when(confManager.get()).thenReturn(conf);

        SCIMUser user = new SCIMUser("u1", List.of("urn:invalid:schema"), null, "jdoe", true);
        scimDataBinder.toUserTO(user, true);
    }

    @Test
    public void toUserCR_mapsFields() {
        SCIMConf conf = SCIMDataBinderFactory.getSCIMConfiguration();
        when(confManager.get()).thenReturn(conf);

        SCIMUser plainUser = SCIMDataBinderUserFactory.createPlainSCIMUser(true, true);
        SCIMUser user = SCIMDataBinderUserFactory.createSCIMUser(plainUser, true, true, true);

        UserCR result = scimDataBinder.toUserCR(user);

        assertNotNull(result);
        assertEquals(user.getUserName(), result.getUsername());
        assertEquals(user.getPassword(), result.getPassword());
        assertFalse(result.getMemberships().isEmpty());
        assertEquals(
                user.getEnterpriseInfo().getEmployeeNumber(),
                result.getPlainAttr("employeeNumber").orElseThrow().getValues().getFirst());
        assertEquals(
                user.getExtensionInfo().getAttributes().get("badgeNumber"),
                result.getPlainAttr("badge").orElseThrow().getValues().getFirst());
    }

    @Test
    public void populateUserUR_updatesRealmPasswordUsernameAndCollections() {
        SCIMConf conf = SCIMDataBinderFactory.getSCIMConfiguration();
        when(confManager.get()).thenReturn(conf);

        UserTO before = SCIMDataBinderUserFactory.createUserTO(new UserTO());
        before.setRealm("/other");

        SCIMUser plainUser = SCIMDataBinderUserFactory.createPlainSCIMUser(true, true);
        SCIMUser after = SCIMDataBinderUserFactory.createSCIMUser(plainUser, true, true, true);
        after.setPassword("newPass");
        after.getRoles().add(new Value("newRole"));

        SCIMPatchOperation op = SCIMDataBinderFactory.setSCIMPatchOperation(PatchOp.replace, null, List.of(after));
        UserUR userUR = new UserUR.Builder(before.getKey()).build();

        scimDataBinder.populateUserUR(userUR, before, after, List.of("res1"), op);

        assertEquals(SyncopeConstants.ROOT_REALM, userUR.getRealm().getValue());
        assertEquals("newPass", userUR.getPassword().getValue());
        assertTrue(userUR.getRoles().stream().anyMatch(r -> "newRole".equals(r.getValue())));
        assertFalse(userUR.getPlainAttrs().isEmpty());
    }

    @Test
    public void toUserUpdate_pathOperationsReplaceAndActive() {
        SCIMConf conf = SCIMDataBinderFactory.getSCIMConfiguration();
        when(confManager.get()).thenReturn(conf);
        when(jexlTools.evaluateExpression(anyString(), any(JexlContext.class))).thenReturn(true);

        UserTO before = SCIMDataBinderUserFactory.createUserTO(new UserTO());
        String value = "new-value";
        List<String> replaceList = List.of(
                "active",
                "userName",
                "password",
                "name.familyName",
                "name.formatted",
                "name.givenName",
                "name.honorificPrefix",
                "name.honorificSuffix",
                "name.middleName",
                "emails.value",
                "photos.value",
                "phoneNumbers.value",
                "ims.display",
                "addresses.formatted",
                "addresses.streetAddress",
                "addresses.locality",
                "addresses.region",
                "addresses.postalCode",
                "addresses.country",
                "externalId",
                "displayName",
                "nickName",
                "profileUrl",
                "title",
                "userType",
                "preferredLanguage",
                "locale",
                "timezone",
                "employeeNumber",
                "costCenter",
                "organization",
                "division",
                "department",
                "manager",
                "badgeNumber");

        SCIMPatchOp patch = new SCIMPatchOp();
        patch.setOperations(SCIMDataBinderFactory.getSCIMPatchOperations(
                replaceList, PatchOp.replace, value, true, "type eq \"work\""));

        Pair<List<UserUR>, StatusR> result = scimDataBinder.toUserUpdate(before, patch);

        assertNotNull(result);
        assertEquals(1, result.getLeft().size());

        UserUR userUR = result.getLeft().getFirst();
        assertEquals(value, userUR.getPassword().getValue());
        assertEquals(value, userUR.getUsername().getValue());
        assertTrue(userUR.getPlainAttrs().stream().anyMatch(p ->
                PatchOperation.ADD_REPLACE.equals(p.getOperation())
                && "externalId".equals(p.getAttr().getSchema())
                && p.getAttr().getValues().contains(value)));
        assertTrue(userUR.getPlainAttrs().stream().anyMatch(p ->
                PatchOperation.ADD_REPLACE.equals(p.getOperation())
                && "badge".equals(p.getAttr().getSchema())
                && p.getAttr().getValues().contains(value)));

        StatusR statusR = result.getRight();
        assertNotNull(statusR);
        assertEquals(StatusRType.SUSPEND, statusR.getType());
    }

    @Test
    public void toUserUpdate_nullPathWithSCIMUserAndGroupResourcesCreatesSecondUR() {
        SCIMConf conf = SCIMDataBinderFactory.getSCIMConfiguration();
        when(confManager.get()).thenReturn(conf);

        UserTO before = SCIMDataBinderUserFactory.createUserTO(new UserTO());
        before.setSuspended(true);

        SCIMUser plainUser = SCIMDataBinderUserFactory.createPlainSCIMUser(true, true);
        SCIMUser after = SCIMDataBinderUserFactory.createSCIMUser(plainUser, true, true, true);
        String groupKey = after.getGroups().getFirst().getValue();

        Group group = mock(Group.class);
        ExternalResource resource = mock(ExternalResource.class);
        Provision provision = mock(Provision.class);
        when(provision.getAnyType()).thenReturn(AnyTypeKind.USER.name());
        when(resource.getProvisions()).thenReturn(List.of(provision));
        when(resource.getKey()).thenReturn("res-ldap");
        doReturn(List.of(resource)).when(group).getResources();
        doReturn(Optional.of(group)).when(groupDAO).findById(groupKey);

        SCIMPatchOp patch = new SCIMPatchOp();
        patch.setOperations(List.of(SCIMDataBinderFactory.setSCIMPatchOperation(
                PatchOp.replace, null, List.of(after))));

        Pair<List<UserUR>, StatusR> result = scimDataBinder.toUserUpdate(before, patch);

        assertEquals(2, result.getLeft().size());
        assertNotNull(result.getRight());
        assertEquals(StatusRType.REACTIVATE, result.getRight().getType());
    }

    @Test
    public void toUserUpdate_entraStringActiveWorkaround() {
        SCIMConf conf = SCIMDataBinderFactory.getSCIMConfiguration();
        when(confManager.get()).thenReturn(conf);

        UserTO before = SCIMDataBinderUserFactory.createUserTO(new UserTO());
        SCIMPatchOp patch = new SCIMPatchOp();
        patch.setOperations(List.of(SCIMDataBinderFactory.setSCIMPatchOperation(
                PatchOp.replace, SCIMDataBinderFactory.setPatchPath("active"), List.of("true"))));

        Pair<List<UserUR>, StatusR> result = scimDataBinder.toUserUpdate(before, patch);

        assertNotNull(result.getRight());
        assertEquals(StatusRType.REACTIVATE, result.getRight().getType());
    }

    @Test
    public void toSCIMGroup_withMembersAndExtension() {
        when(confManager.get()).thenReturn(SCIMDataBinderFactory.getSCIMConfiguration());

        GroupTO groupTO = SCIMDataBinderGroupFactory.getGroupTO();
        String location = "https://example.test/scim/v2/Groups/" + groupTO.getKey();
        List<String> attributes = List.of("displayName", "externalId", "members", "badge");

        Group group = mock(Group.class);
        doReturn(Optional.of(group)).when(groupDAO).findById(groupTO.getKey());

        List<UMembership> members = List.of(
                SCIMDataBinderGroupFactory.membership("m1", "u1", "anna"),
                SCIMDataBinderGroupFactory.membership("m2", "u2", "luca"));

        when(groupDAO.findUMemberships(eq(group), any(Pageable.class))).thenAnswer(invocation -> {
            Pageable page = invocation.getArgument(1);
            return page.getPageNumber() == 0 ? members : List.of();
        });

        Page<?> page = mock(Page.class);
        when(page.getTotalElements()).thenReturn((long) members.size());
        doReturn(page).when(userLogic).search(any(), any(), anyString(), anyBoolean(), anyBoolean());

        SCIMGroup result = scimDataBinder.toSCIMGroup(groupTO, location, attributes, List.of());

        assertNotNull(result);
        assertEquals(groupTO.getKey(), result.getId());
        assertEquals(groupTO.getName(), result.getDisplayName());
        assertEquals(groupTO.getPlainAttr("ext").orElseThrow().getValues().getFirst(), result.getExternalId());
        assertEquals(
                groupTO.getPlainAttr("codice").orElseThrow().getValues().getFirst(),
                result.getExtensionInfo().getAttributes().get("badge"));
        assertEquals(2, result.getMembers().size());
    }

    @Test(expected = NotFoundException.class)
    public void toSCIMGroup_missingGroupThrowsNotFound() {
        when(confManager.get()).thenReturn(SCIMDataBinderFactory.getSCIMConfiguration());

        GroupTO groupTO = SCIMDataBinderGroupFactory.getGroupTO();
        when(groupDAO.findById(groupTO.getKey())).thenReturn(Optional.empty());

        Page<?> page = mock(Page.class);
        when(page.getTotalElements()).thenReturn(1L);
        doReturn(page).when(userLogic).search(any(), any(), anyString(), anyBoolean(), anyBoolean());

        scimDataBinder.toSCIMGroup(
                groupTO, "https://example.test/scim/v2/Groups/" + groupTO.getKey(), List.of("members"), List.of());
    }

    @Test
    public void toGroupTO_and_toGroupCR() {
        when(confManager.get()).thenReturn(SCIMDataBinderFactory.getSCIMConfiguration());

        SCIMGroup group = SCIMDataBinderGroupFactory.getSCIMGroup();

        GroupTO toResult = scimDataBinder.toGroupTO(group, true);
        assertNotNull(toResult);
        assertEquals(group.getId(), toResult.getKey());
        assertEquals(group.getDisplayName(), toResult.getName());
        assertEquals(SyncopeConstants.ROOT_REALM, toResult.getRealm());
        assertEquals(List.of(group.getExternalId()), toResult.getPlainAttr("ext").orElseThrow().getValues());
        assertEquals(
                List.of(group.getExtensionInfo().getAttributes().get("badge")),
                toResult.getPlainAttr("codice").orElseThrow().getValues());

        GroupCR crResult = scimDataBinder.toGroupCR(group);
        assertNotNull(crResult);
        assertEquals(group.getDisplayName(), crResult.getName());
        assertEquals(group.getExternalId(), crResult.getPlainAttr("ext").orElseThrow().getValues().getFirst());
    }

    @Test(expected = BadRequestException.class)
    public void toGroupTO_invalidSchemasThrowsBadRequest() {
        when(confManager.get()).thenReturn(SCIMDataBinderFactory.getSCIMConfiguration());

        SCIMGroup group = new SCIMGroup("g1", List.of("urn:invalid:schema"), null, "groupName");
        scimDataBinder.toGroupTO(group, true);
    }

    @Test
    public void toGroupUR_displayNameExternalIdAndExtension() {
        when(confManager.get()).thenReturn(SCIMDataBinderFactory.getSCIMConfiguration());
        GroupTO before = SCIMDataBinderGroupFactory.getGroupTO();

        SCIMPatchOperation displayNameOp = SCIMDataBinderFactory.setSCIMPatchOperation(
                PatchOp.replace, SCIMDataBinderFactory.setPatchPath("displayName"), List.of("new-group-name"));
        GroupUR nameUR = scimDataBinder.toGroupUR(before, displayNameOp);
        assertEquals("new-group-name", nameUR.getName().getValue());
        assertEquals(PatchOperation.ADD_REPLACE, nameUR.getName().getOperation());

        SCIMPatchOperation extIdOp = SCIMDataBinderFactory.setSCIMPatchOperation(
                PatchOp.add, SCIMDataBinderFactory.setPatchPath("externalId"), List.of("new-ext"));
        GroupUR extUR = scimDataBinder.toGroupUR(before, extIdOp);
        assertTrue(extUR.getPlainAttrs().stream().anyMatch(p ->
                PatchOperation.ADD_REPLACE.equals(p.getOperation())
                && "ext".equals(p.getAttr().getSchema())
                && "new-ext".equals(p.getAttr().getValues().getFirst())));

        SCIMPatchOperation badgeRemoveOp = SCIMDataBinderFactory.setSCIMPatchOperation(
                PatchOp.remove, SCIMDataBinderFactory.setPatchPath("badge"), List.of());
        GroupUR badgeUR = scimDataBinder.toGroupUR(before, badgeRemoveOp);
        assertTrue(badgeUR.getPlainAttrs().stream().anyMatch(p ->
                PatchOperation.DELETE.equals(p.getOperation())
                && "codice".equals(p.getAttr().getSchema())));
    }

    @Test(expected = UnsupportedOperationException.class)
    public void toGroupUR_nullPathThrowsUnsupported() {
        GroupTO before = SCIMDataBinderGroupFactory.getGroupTO();
        SCIMPatchOperation op = SCIMDataBinderFactory.setSCIMPatchOperation(PatchOp.replace, null, List.of("x"));
        scimDataBinder.toGroupUR(before, op);
    }

    @Test
    public void toSCIMAnyObject_mapsAttributesAndExtension() {
        when(confManager.get()).thenReturn(SCIMDataBinderFactory.getSCIMConfiguration());

        AnyObjectTO anyObjectTO = SCIMDataBinderAnyObjectFactory.getAnyObjectTO();
        String location = "https://example.test/scim/v2/anyObjectTO/" + anyObjectTO.getKey();

        SCIMAnyObject result = scimDataBinder.toSCIMAnyObject(
                anyObjectTO, location, List.of("displayName", "externalId", "badge"), List.of());

        assertNotNull(result);
        assertEquals(anyObjectTO.getName(), result.getDisplayName());
        assertNotNull(result.getExternalId());
        assertNotNull(result.getExtensionInfo());
        assertNotNull(result.getExtensionInfo().getAttributes().get("badge"));
    }

    @Test(expected = NotFoundException.class)
    public void toSCIMAnyObject_unknownTypeThrowsNotFound() {
        SCIMConf conf = new SCIMConf();
        when(confManager.get()).thenReturn(conf);

        AnyObjectTO anyObjectTO = SCIMDataBinderAnyObjectFactory.getAnyObjectTO();
        scimDataBinder.toSCIMAnyObject(anyObjectTO, "https://example.test/scim/v2/AnyObjects/1", List.of(), List.of());
    }

    @Test
    public void toAnyObjectTO_and_toAnyObjectCR() {
        when(confManager.get()).thenReturn(SCIMDataBinderFactory.getSCIMConfiguration());

        SCIMAnyObject anyObject = SCIMDataBinderAnyObjectFactory.getSCIMAnyObject();

        AnyObjectTO toResult = scimDataBinder.toAnyObjectTO(anyObject, true);
        assertNotNull(toResult);
        assertEquals(anyObject.getId(), toResult.getKey());
        assertEquals(anyObject.getDisplayName(), toResult.getName());
        assertEquals("urn:ietf:params:scim:schemas:extension:syncope:2.0:" + toResult.getType(),
                anyObject.getExtensionUrn());
        assertEquals(SyncopeConstants.ROOT_REALM, toResult.getRealm());
        assertEquals(List.of(anyObject.getExternalId()), toResult.getPlainAttr("ext").orElseThrow().getValues());

        AnyObjectCR crResult = scimDataBinder.toAnyObjectCR(anyObject);
        assertNotNull(crResult);
        assertEquals(anyObject.getDisplayName(), crResult.getName());
        assertEquals("PRINTER", crResult.getType());
        assertEquals(List.of(anyObject.getExternalId()), crResult.getPlainAttr("ext").orElseThrow().getValues());
    }

    @Test(expected = BadRequestException.class)
    public void toAnyObjectTO_invalidSchemasThrowsBadRequest() {
        SCIMConf conf = new SCIMConf();
        SCIMExtensionAnyObjectConf extConf = new SCIMExtensionAnyObjectConf();
        extConf.setType("PRINTER");
        conf.getExtensionAnyObjectsConf().add(extConf);
        when(confManager.get()).thenReturn(conf);

        SCIMAnyObject anyObject = new SCIMAnyObject(
                "a1",
                List.of("urn:invalid:schema"),
                null,
                "printer-1");
        anyObject.setExtensionUrn("urn:ietf:params:scim:schemas:extension:syncope:2.0:PRINTER");

        scimDataBinder.toAnyObjectTO(anyObject, true);
    }

    @Test
    public void toAnyObjectUR_displayNameExternalIdAndExtension() {
        when(confManager.get()).thenReturn(SCIMDataBinderFactory.getSCIMConfiguration());
        AnyObjectTO before = SCIMDataBinderAnyObjectFactory.getAnyObjectTO();

        SCIMPatchOperation displayNameOp = SCIMDataBinderFactory.setSCIMPatchOperation(
                PatchOp.replace, SCIMDataBinderFactory.setPatchPath("displayName"), List.of("printer-new"));
        AnyObjectUR nameUR = scimDataBinder.toAnyObjectUR(before, displayNameOp);
        assertEquals("printer-new", nameUR.getName().getValue());
        assertEquals(PatchOperation.ADD_REPLACE, nameUR.getName().getOperation());

        SCIMPatchOperation extIdOp = SCIMDataBinderFactory.setSCIMPatchOperation(
                PatchOp.add, SCIMDataBinderFactory.setPatchPath("externalId"), List.of("new-value"));
        AnyObjectUR extUR = scimDataBinder.toAnyObjectUR(before, extIdOp);
        assertTrue(extUR.getPlainAttrs().stream().anyMatch(p ->
                PatchOperation.ADD_REPLACE.equals(p.getOperation())
                && "ext".equals(p.getAttr().getSchema())
                && "new-value".equals(p.getAttr().getValues().getFirst())));
    }

    @Test(expected = UnsupportedOperationException.class)
    public void toAnyObjectUR_nullPathThrowsUnsupported() {
        AnyObjectTO before = SCIMDataBinderAnyObjectFactory.getAnyObjectTO();
        SCIMPatchOperation op = SCIMDataBinderFactory.setSCIMPatchOperation(PatchOp.replace, null, List.of("x"));
        scimDataBinder.toAnyObjectUR(before, op);
    }

    @Test
    public void protectedOutputHelpers() {
        assertTrue(scimDataBinder.output(List.of(), List.of(), "userName"));
        assertTrue(scimDataBinder.output(List.of("userName"), List.of(), "userName"));
        assertFalse(scimDataBinder.output(List.of("nickName"), List.of(), "userName"));
        assertFalse(scimDataBinder.output(List.of(), List.of("userName"), "userName"));

        assertEquals("val", scimDataBinder.output(List.of("userName"), List.of(), "userName", "val"));
        assertNull(scimDataBinder.output(List.of("nickName"), List.of(), "userName", "val"));
    }

    @Test
    public void protectedSetAttributeOverloads() {
        UserTO userTO = new UserTO();
        scimDataBinder.setAttribute(userTO, "username", "alice");
        scimDataBinder.setAttribute(userTO, "customAttr", "customVal");
        scimDataBinder.setAttribute(userTO, null, "ignored");
        assertEquals("alice", userTO.getUsername());
        assertEquals("customVal", userTO.getPlainAttr("customAttr").orElseThrow().getValues().getFirst());

        GroupTO groupTO = new GroupTO();
        scimDataBinder.setAttribute(groupTO, "name", "devs");
        scimDataBinder.setAttribute(groupTO, "gAttr", "gVal");
        assertEquals("devs", groupTO.getName());
        assertEquals("gVal", groupTO.getPlainAttr("gAttr").orElseThrow().getValues().getFirst());

        AnyObjectTO anyObjectTO = new AnyObjectTO();
        scimDataBinder.setAttribute(anyObjectTO, "name", "hp-laser");
        scimDataBinder.setAttribute(anyObjectTO, "aAttr", "aVal");
        assertEquals("hp-laser", anyObjectTO.getName());
        assertEquals("aVal", anyObjectTO.getPlainAttr("aAttr").orElseThrow().getValues().getFirst());
    }

    @Test
    public void protectedFillComplexValues() {
        SCIMConf conf = SCIMDataBinderFactory.getSCIMConfiguration();
        Map<String, Attr> attrs = Map.of(
                "email", new Attr.Builder("email").value("a@example.com").build());
        List<SCIMComplexValue> values = new java.util.ArrayList<>();

        scimDataBinder.fill(attrs, conf.getUserConf().getEmails(), values);

        assertFalse(values.isEmpty());
        assertEquals("a@example.com", values.getFirst().getValue());
    }
}