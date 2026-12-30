package org.apache.syncope.core.logic;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

import org.apache.commons.jexl3.JexlContext;
import org.apache.commons.lang3.tuple.Pair;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInfo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyBoolean;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.when;

import org.apache.syncope.common.lib.request.AnyObjectCR;
import org.apache.syncope.common.lib.request.AnyObjectUR;
import org.apache.syncope.common.lib.request.GroupCR;
import org.apache.syncope.common.lib.request.GroupUR;
import org.apache.syncope.common.lib.request.StatusR;
import org.apache.syncope.common.lib.request.UserCR;
import org.apache.syncope.common.lib.request.UserUR;
import org.apache.syncope.common.lib.scim.SCIMConf;
import org.apache.syncope.common.lib.to.AnyObjectTO;
import org.apache.syncope.common.lib.to.GroupTO;
import org.apache.syncope.common.lib.to.UserTO;
import org.apache.syncope.common.lib.types.PatchOperation;
import org.apache.syncope.common.lib.types.StatusRType;
import org.apache.syncope.core.logic.scim.SCIMConfManager;
import org.apache.syncope.core.persistence.api.dao.GroupDAO;
import org.apache.syncope.core.persistence.api.entity.group.Group;
import org.apache.syncope.core.persistence.api.entity.user.UMembership;
import org.apache.syncope.core.provisioning.api.jexl.JexlTools;
import org.apache.syncope.core.spring.security.AuthDataAccessor;
import org.apache.syncope.ext.scimv2.api.data.SCIMAnyObject;
import org.apache.syncope.ext.scimv2.api.data.SCIMExtensionInfo;
import org.apache.syncope.ext.scimv2.api.data.SCIMGroup;
import org.apache.syncope.ext.scimv2.api.data.SCIMPatchOp;
import org.apache.syncope.ext.scimv2.api.data.SCIMPatchOperation;
import org.apache.syncope.ext.scimv2.api.data.SCIMUser;
import org.apache.syncope.ext.scimv2.api.type.PatchOp;

public class FewShotExample {

    private SCIMDataBinder scimDataBinder;

    private SCIMConfManager confManager;
    private UserLogicOp userLogic;
    private AuthDataAccessor authDataAccessor;
    private GroupDAO groupDAO;
    private JexlTools jexlTools;
    
    @BeforeEach
    public void setUpTest(final TestInfo testInfo) throws IOException {
        confManager = mock(SCIMConfManager.class);
        userLogic = mock(UserLogicOp.class);
        authDataAccessor = mock(AuthDataAccessor.class);
        groupDAO = mock(GroupDAO.class);
        jexlTools  = mock(JexlTools.class);

        scimDataBinder = new SCIMDataBinder(
                confManager,
                userLogic,
                authDataAccessor,
                groupDAO,
                jexlTools);
    }

    @Test
    public void filter2JexlExpressionTest1() {
        final String filter = "title pr and userType eq \"Employee\"";
        final String jexlExpression = "not(empty(title)) and userType eq \"Employee\"";

        final String result = SCIMDataBinder.filter2JexlExpression(filter);

        assertEquals(jexlExpression, result);
    }

    @Test
    public void toSCIMUserTest1() {
        // definizione delle configurazioni
        SCIMConf conf = SCIMDataBinderFactory.getSCIMConfiguration();
        when(confManager.get()).thenReturn(conf);

        UserTO managerUser = SCIMDataBinderUserFactory.getManager();
        when(userLogic.read(SCIMDataBinderUserFactory.MANAGER_ID)).thenReturn(managerUser);

        final UserTO user = SCIMDataBinderUserFactory.createUserTO(new UserTO());
        final String location = "https://example.test/scim/v2/Users/" + user.getKey(); 
        final List<String> attributes = List.of("userName",
                                                "active",
                                                "nickName",
                                                "userType",
                                                "locale",
                                                "addresses",
                                                "employeeNumber");

        final SCIMUser result =  scimDataBinder.toSCIMUser(user, location, attributes, List.of());

        assertNotNull(result);

        assertEquals(user.getKey(), result.getId());

        assertNotNull(result.getSchemas());
        assertTrue(result.getSchemas().contains("urn:ietf:params:scim:schemas:core:2.0:User"));
        assertTrue(result.getSchemas().contains("urn:ietf:params:scim:schemas:extension:enterprise:2.0:User"));

        assertEquals(user.getUsername(), result.getUserName());
        assertNotEquals(user.isSuspended(), result.getActive());
        assertEquals(user.getPlainAttr("nickName").orElseThrow().getValues().getFirst(), result.getNickName());
        assertEquals(user.getPlainAttr("userType").orElseThrow().getValues().getFirst(), result.getUserType());
        assertEquals(user.getPlainAttr("locale").orElseThrow().getValues().getFirst(), result.getLocale());
        assertEquals(user.getPlainAttr("addressFormatted").orElseThrow().getValues().getFirst(), result.getAddresses().getFirst().getFormatted());
        assertEquals(user.getPlainAttr("streetAddress").orElseThrow().getValues().getFirst(), result.getAddresses().getFirst().getStreetAddress());
        assertEquals(user.getPlainAttr("locality").orElseThrow().getValues().getFirst(), result.getAddresses().getFirst().getLocality());
        assertEquals(user.getPlainAttr("region").orElseThrow().getValues().getFirst(), result.getAddresses().getFirst().getRegion());
        assertEquals(user.getPlainAttr("country").orElseThrow().getValues().getFirst(), result.getAddresses().getFirst().getCountry());
        assertEquals(user.getPlainAttr("employeeNumber").orElseThrow().getValues().getFirst(), result.getEnterpriseInfo().getEmployeeNumber());

        assertNull(result.getExternalId());
    }
    
    @Test
    public void toUserTOTest1() {
        SCIMConf conf = SCIMDataBinderFactory.getSCIMConfiguration();
        when(confManager.get()).thenReturn(conf);

        SCIMUser plainUser = SCIMDataBinderUserFactory.createPlainSCIMUser(true, true);
        final SCIMUser user = SCIMDataBinderUserFactory.createSCIMUser(plainUser, true, true, true);

        final UserTO result = scimDataBinder.toUserTO(user, true);

        assertNotNull(result);
        assertEquals(result.getKey(), user.getId());

        assertEquals(user.getUserName(), result.getUsername());
        assertEquals(result.getPlainAttr("nickName").orElseThrow().getValues().getFirst(), user.getNickName());
        assertEquals(result.getPlainAttr("userType").orElseThrow().getValues().getFirst(), user.getUserType());
        assertEquals(result.getPlainAttr("locale").orElseThrow().getValues().getFirst(), user.getLocale());
        assertEquals(result.getPlainAttr("addressFormatted").orElseThrow().getValues().getFirst(), user.getAddresses().getFirst().getFormatted());
        assertEquals(result.getPlainAttr("streetAddress").orElseThrow().getValues().getFirst(), user.getAddresses().getFirst().getStreetAddress());
        assertEquals(result.getPlainAttr("locality").orElseThrow().getValues().getFirst(), user.getAddresses().getFirst().getLocality());
        assertEquals(result.getPlainAttr("region").orElseThrow().getValues().getFirst(), user.getAddresses().getFirst().getRegion());
        assertEquals(result.getPlainAttr("country").orElseThrow().getValues().getFirst(), user.getAddresses().getFirst().getCountry());
        assertEquals(result.getPlainAttr("employeeNumber").orElseThrow().getValues().getFirst(), user.getEnterpriseInfo().getEmployeeNumber());
   }

    @Test
    public void toUserCRTest1() {
        SCIMConf conf = SCIMDataBinderFactory.getSCIMConfiguration();
        when(confManager.get()).thenReturn(conf);

        SCIMUser plainUser = SCIMDataBinderUserFactory.createPlainSCIMUser(true, 
                                                                           true);

        final SCIMUser user = SCIMDataBinderUserFactory.createSCIMUser(plainUser, 
                                                                       true, 
                                                                       true, 
                                                                       true);
        final UserCR result = scimDataBinder.toUserCR(user);      
        
        assertNotNull(result);

        assertEquals(user.getUserName(), result.getUsername());
        assertEquals(user.getPassword(), result.getPassword());

        assertNotEquals(0, result.getMemberships().size());

        assertEquals(user.getEnterpriseInfo().getEmployeeNumber(), 
                     result.getPlainAttr("employeeNumber").orElseThrow().getValues().getFirst());
    
        assertEquals(user.getExtensionInfo().getAttributes().get("badgeNumber"), 
                     result.getPlainAttr("badge").orElseThrow().getValues().getFirst());
    
   }

   @Test 
    public void toUserUpdateTest1() {
        SCIMConf conf = SCIMDataBinderFactory.getSCIMConfiguration();
        when(confManager.get()).thenReturn(conf);

        when(jexlTools.evaluateExpression(anyString(), any(JexlContext.class))).thenReturn(true);

        final UserTO before = SCIMDataBinderUserFactory.createUserTO(new UserTO());
        
        String value = "new-value";
        List<String> replaceList = List.of("active", // attributo stato utente
                                                        "userName", "password", // attributi principali (non rimovibili)
                                                        "name.familyName", "name.formatted", "name.givenName", "name.honorificPrefix", "name.honorificSuffix", "name.middleName", // sotto-attributi
                                                        "emails.value", "photos.value", "phoneNumbers.value", "ims.display", // attributi multi-valore
                                                        "addresses.formatted", "addresses.streetAddress", "addresses.locality", "addresses.region", "addresses.postalCode", "addresses.country", // attributo multi-valore con sotto-attributi
                                                        "externalId", "displayName", "nickName", "profileUrl", "title", "userType", "preferredLanguage", "locale", "timezone", // user-conf attribute
                                                        "employeeNumber", "costCenter", "organization", "division", "department", "manager", // attributi enterprise
                                                        "badgeNumber"); // attributo extension
         

        SCIMPatchOp patch = new SCIMPatchOp();
        patch.setOperations(SCIMDataBinderFactory.getSCIMPatchOperations(
                replaceList, PatchOp.replace, value, true, "type eq \"work\""));



        Pair<List<UserUR>, StatusR> result = scimDataBinder.toUserUpdate(before, patch);

        assertNotNull(result);

        List<UserUR> result_list = result.getLeft();
        assertEquals(1, result_list.size());

        UserUR result_request = result_list.getFirst();
        assertEquals(value, result_request.getPassword().getValue());
        assertEquals(value, result_request.getUsername().getValue());

        for (String schema : List.of("formattedName", "addressFormatted")) {
            assertTrue(result_request.getPlainAttrs().stream().anyMatch(patchAttr ->
                    PatchOperation.ADD_REPLACE.equals(patchAttr.getOperation())
                    && schema.equals(patchAttr.getAttr().getSchema())
                    && List.of(value).equals(patchAttr.getAttr().getValues())), "Modifica attesa per " + schema);
        }
        
        assertTrue(result_request.getPlainAttrs().stream().anyMatch(p -> PatchOperation.ADD_REPLACE.equals(p.getOperation()) && 
                                                                 p.getAttr().getSchema().equals("externalId") && 
                                                                 p.getAttr().getValues().contains(value)));

        assertTrue(result_request.getPlainAttrs().stream().anyMatch(p -> PatchOperation.ADD_REPLACE.equals(p.getOperation()) && 
                                                                 p.getAttr().getSchema().equals("honorificPrefix") && 
                                                                 p.getAttr().getValues().contains(value)));                                                         
        
        assertTrue(result_request.getPlainAttrs().stream().anyMatch(p -> PatchOperation.ADD_REPLACE.equals(p.getOperation()) && 
                                                                 p.getAttr().getSchema().equals("costCenter") && 
                                                                 p.getAttr().getValues().contains(value)));

        assertTrue(result_request.getPlainAttrs().stream().anyMatch(p -> PatchOperation.ADD_REPLACE.equals(p.getOperation()) && 
                                                                 p.getAttr().getSchema().equals("badge") && 
                                                                 p.getAttr().getValues().contains(value)));

        assertTrue(result_request.getPlainAttrs().stream().anyMatch(attrPatch -> PatchOperation.ADD_REPLACE.equals(attrPatch.getOperation()) && 
                                                                                   attrPatch.getAttr().getSchema().equals("email") &&
                                                                                   attrPatch.getAttr().getValues().contains(value)));
        
        assertTrue(result_request.getPlainAttrs().stream().anyMatch(attrPatch -> PatchOperation.ADD_REPLACE.equals(attrPatch.getOperation()) && 
                                                                                   attrPatch.getAttr().getSchema().equals("photo") &&
                                                                                   attrPatch.getAttr().getValues().contains(value)));                                                                           

        StatusR result_status = result.getRight();
        assertTrue(result_status.isOnSyncope());
        assertEquals(StatusRType.SUSPEND, result_status.getType());
    }

    @Test
    public void toAnyObjectTOTest1() {
        SCIMConf conf = SCIMDataBinderFactory.getSCIMConfiguration();
        when(confManager.get()).thenReturn(conf);

        final SCIMAnyObject anyObject = SCIMDataBinderAnyObjectFactory.getSCIMAnyObject();
        final Boolean checkSchemas = true;

        final AnyObjectTO result = scimDataBinder.toAnyObjectTO(anyObject, checkSchemas);

        assertNotNull(result);

        assertEquals(anyObject.getId(), result.getKey());
        assertEquals(anyObject.getDisplayName(), result.getName());
        assertEquals(anyObject.getExtensionUrn(), "urn:ietf:params:scim:schemas:extension:syncope:2.0:" + result.getType());
        assertEquals("/", result.getRealm());

        assertEquals(2, result.getPlainAttrs().size());
        assertEquals(List.of(anyObject.getExternalId()),
                result.getPlainAttr("ext").orElseThrow().getValues());
        assertEquals(List.of(anyObject.getExtensionInfo().getAttributes().get("badge")),
                result.getPlainAttr("codice").orElseThrow().getValues());
    }

    @Test
    public void toAnyObjectURTest1() {
        SCIMConf conf = SCIMDataBinderFactory.getSCIMConfiguration();
        when(confManager.get()).thenReturn(conf);

        final AnyObjectTO before = SCIMDataBinderAnyObjectFactory.getAnyObjectTO();
        final SCIMPatchOperation op = SCIMDataBinderFactory.setSCIMPatchOperation(
            PatchOp.add, SCIMDataBinderFactory.setPatchPath("externalId"), List.of("new-value"));

        final AnyObjectUR result = scimDataBinder.toAnyObjectUR(before, op);

        assertNotNull(result);

        assertTrue(!result.isEmpty());
        assertNull(result.getName());
        assertTrue(!result.getPlainAttrs().isEmpty());
        assertTrue(result.getPlainAttrs().stream().anyMatch(patchAttr ->
                    PatchOperation.ADD_REPLACE.equals(patchAttr.getOperation())
                    && "ext".equals(patchAttr.getAttr().getSchema())
                    && "new-value".equals(patchAttr.getAttr().getValues().getFirst())));
    }

    @Test
    public void toSCIMAnyObjectTest1() {
        SCIMConf conf = SCIMDataBinderFactory.getSCIMConfiguration();
        when(confManager.get()).thenReturn(conf);

        final AnyObjectTO anyObjectTO = SCIMDataBinderAnyObjectFactory.getAnyObjectTO();
        final String location = "https://example.test/scim/v2/anyObjectTO/" + anyObjectTO.getKey(); 
        List<String> attributes = List.of("displayName", "externalId", "badge");
        List<String> excludedAttributes = List.of();

        final SCIMAnyObject result = scimDataBinder.toSCIMAnyObject(anyObjectTO, location, attributes, excludedAttributes);

        assertNotNull(result);

        assertNotNull(result.getDisplayName());     
        assertNotNull(result.getExternalId());
        
        assertNotNull(result.getExtensionInfo());
        SCIMExtensionInfo extensioninfo = result.getExtensionInfo();
        assertNotNull(extensioninfo.getAttributes().get("badge"));
    }

    @Test
    public void toGroupTOTest1() {
        SCIMConf conf = SCIMDataBinderFactory.getSCIMConfiguration();
        when(confManager.get()).thenReturn(conf);

        final SCIMGroup group = SCIMDataBinderGroupFactory.getSCIMGroup();
        final Boolean checkSchemas = true;

        final GroupTO result = scimDataBinder.toGroupTO(group, checkSchemas);

        assertNotNull(result);

        assertEquals(group.getId(), result.getKey());
        assertEquals(group.getDisplayName(), result.getName());
        assertEquals("/", result.getRealm());

        assertEquals(2, result.getPlainAttrs().size()); // externalId (ext) & badge (codice)
        assertEquals(List.of(group.getExternalId()), result.getPlainAttr("ext").orElseThrow().getValues());
        assertEquals(List.of(group.getExtensionInfo().getAttributes().get("badge")), result.getPlainAttr("codice").orElseThrow().getValues());
    }

    @Test
    public void toGroupURTest1() {
        SCIMConf conf = SCIMDataBinderFactory.getSCIMConfiguration();
        when(confManager.get()).thenReturn(conf);

        final GroupTO before = SCIMDataBinderGroupFactory.getGroupTO();
        final SCIMPatchOperation op = SCIMDataBinderFactory.setSCIMPatchOperation(
            PatchOp.add, SCIMDataBinderFactory.setPatchPath("externalId"), List.of("new-value"));

        final GroupUR result = scimDataBinder.toGroupUR(before, op);

        assertNotNull(result);

        assertTrue(!result.isEmpty());
        assertNull(result.getName());
        assertTrue(!result.getPlainAttrs().isEmpty());
        assertTrue(result.getPlainAttrs().stream().anyMatch(patchAttr ->
                    PatchOperation.ADD_REPLACE.equals(patchAttr.getOperation())
                    && "ext".equals(patchAttr.getAttr().getSchema())
                    && "new-value".equals(patchAttr.getAttr().getValues().getFirst())));
    }

    @Test
    public void toSCIMGroupTest1() {
        when(confManager.get()).thenReturn(SCIMDataBinderFactory.getSCIMConfiguration());

        final GroupTO groupTO = SCIMDataBinderGroupFactory.getGroupTO();
        final String location = "https://example.test/scim/v2/Groups/" + groupTO.getKey();
        final List<String> attributes = List.of("displayName", "externalId", "members", "badge");
        final List<String> excludedAttributes = List.of();

        final Group group = mock(Group.class);
        when(groupDAO.findById(groupTO.getKey())).thenAnswer(invocation -> Optional.of(group));

        final List<UMembership> members = List.of(
                SCIMDataBinderGroupFactory.membership("m1", "u1", "anna"),
                SCIMDataBinderGroupFactory.membership("m2", "u2", "luca"));

        when(groupDAO.findUMemberships(eq(group), any(Pageable.class))).thenAnswer(invocation -> {
            final Pageable page = invocation.getArgument(1);
            return page.getPageNumber() == 0 ? members : List.of();
        });

        final Page<?> page = mock(Page.class);
        when(page.getTotalElements()).thenReturn((long) members.size());
        doReturn(page).when(userLogic).search(any(), any(), anyString(), anyBoolean(), anyBoolean());

        final SCIMGroup result = scimDataBinder.toSCIMGroup(groupTO, location, attributes, excludedAttributes);

        assertNotNull(result);
        assertEquals(groupTO.getKey(), result.getId());
        assertEquals(groupTO.getName(), result.getDisplayName());
        assertEquals(groupTO.getPlainAttr("ext").orElseThrow().getValues().getFirst(), result.getExternalId());
        assertEquals(groupTO.getPlainAttr("codice").orElseThrow().getValues().getFirst(),
                result.getExtensionInfo().getAttributes().get("badge"));
        assertEquals(2, result.getMembers().size());
    }

    @Test
    public void toGroupCRTest1() {
        SCIMConf conf = SCIMDataBinderFactory.getSCIMConfiguration();
        when(confManager.get()).thenReturn(conf);

        final SCIMGroup group = SCIMDataBinderGroupFactory.getSCIMGroup();

        final GroupCR result = scimDataBinder.toGroupCR(group);

        assertNotNull(result);
        assertEquals(group.getDisplayName(), result.getName());

        assertEquals(2, result.getPlainAttrs().size());
        assertEquals(group.getExternalId(), result.getPlainAttr("ext").orElseThrow().getValues().getFirst());
        assertEquals(group.getExtensionInfo().getAttributes().get("badge"), result.getPlainAttr("codice").orElseThrow().getValues().getFirst());
    }

    @Test
    public void toAnyObjectCRTest1() {
        SCIMConf conf = SCIMDataBinderFactory.getSCIMConfiguration();
        when(confManager.get()).thenReturn(conf);

        final SCIMAnyObject anyObject = SCIMDataBinderAnyObjectFactory.getSCIMAnyObject();

        final AnyObjectCR result = scimDataBinder.toAnyObjectCR(anyObject);

        assertNotNull(result);
        assertEquals(anyObject.getDisplayName(), result.getName());
        assertEquals("PRINTER", result.getType());

        assertEquals(2, result.getPlainAttrs().size());
        assertEquals(List.of(anyObject.getExternalId()),
                result.getPlainAttr("ext").orElseThrow().getValues());
        assertEquals(List.of(anyObject.getExtensionInfo().getAttributes().get("badge")),
                result.getPlainAttr("codice").orElseThrow().getValues());
    }



}
