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

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.apache.commons.jexl3.JexlContext;
import org.apache.commons.lang3.tuple.Pair;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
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
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyBoolean;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.verify;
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
import org.apache.syncope.common.lib.to.Provision;
import org.apache.syncope.common.lib.to.UserTO;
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
import org.apache.syncope.ext.scimv2.api.data.SCIMExtensionInfo;
import org.apache.syncope.ext.scimv2.api.data.SCIMGroup;
import org.apache.syncope.ext.scimv2.api.data.SCIMPatchOp;
import org.apache.syncope.ext.scimv2.api.data.SCIMPatchOperation;
import org.apache.syncope.ext.scimv2.api.data.SCIMUser;
import org.apache.syncope.ext.scimv2.api.type.PatchOp;

public class SCIMDataBinderBBTest {

    private SCIMDataBinder scimDataBinder;

    private SCIMConfManager confManager;
    private UserLogicOp userLogic;
    private AuthDataAccessor authDataAccessor;
    private GroupDAO groupDAO;
    private JexlTools jexlTools;

    private static BufferedWriter logWriter;

    private static void log(final String message) throws IOException {
        logWriter.write(message);
        logWriter.newLine();
        logWriter.flush();
    }

    @BeforeAll
    public static void setUp() throws IOException {
        final Path logFile = Paths.get("target", "test-logs", "SCIMDataBinder.log");

        Files.createDirectories(logFile.getParent());
        logWriter = Files.newBufferedWriter(
                logFile,
                StandardCharsets.UTF_8,
                StandardOpenOption.CREATE,
                StandardOpenOption.TRUNCATE_EXISTING,
                StandardOpenOption.WRITE);

        log("File di log: " + logFile.toAbsolutePath());
    }

    @AfterAll
    public static void closeLog() throws IOException {
        if (logWriter != null) {
            logWriter.close();
        }
    }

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

        log("");
        log("==================================================");
        log("TEST: " + testInfo.getDisplayName());
        log("==================================================");
    }

   /*  _____________________________________
       |                                    |
       |  test per filter2JexlExpression()  |
       |____________________________________|  */

    @Test
    public void filter2JexlExpressionTest1() throws IOException {
        final String filter = "title pr and userType eq \"Employee\"";
        final String jexlExpression = "not(empty(title)) and userType eq \"Employee\"";

        final String result = SCIMDataBinder.filter2JexlExpression(filter);

        log("input: " + filter);
        log("expected: " + jexlExpression);
        log("result: " + result);

        assertEquals(jexlExpression, result);
    }

    @Test
    public void filter2JexlExpressionTest2() throws IOException {
        final String filter = "bho in bal";
        final String jexlExpression = "bho in bal";

        final String result = SCIMDataBinder.filter2JexlExpression(filter);

        log("input: " + filter);
        log("expected: " + jexlExpression);
        log("result: " + result);

        assertEquals(jexlExpression, result);
    }

    @Test
    public void filter2JexlExpressionTest3() {
        assertThrows(NullPointerException.class,
                () -> SCIMDataBinder.filter2JexlExpression(null));
    }

    /*  _____________________________________
       |                                    |
       |        test per toSCIMUser()       |
       |____________________________________|  */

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
    public void toSCIMUserTest2() {
        // definizione delle configurazioni
        SCIMConf conf = SCIMDataBinderFactory.getSCIMConfiguration();
        when(confManager.get()).thenReturn(conf);

        UserTO managerUser = SCIMDataBinderUserFactory.getManager();
        when(userLogic.read(SCIMDataBinderUserFactory.MANAGER_ID)).thenReturn(managerUser);

        final UserTO user = SCIMDataBinderUserFactory.createUserTO(new UserTO());
        final String location = "";
        final List<String> excludedAttributes = List.of("userName",
                                                        "nickName",
                                                        "userType",
                                                        "locale",
                                                        "addresses",
                                                        "employeeNumber");

        final SCIMUser result =  scimDataBinder.toSCIMUser(user, location, List.of(), excludedAttributes);
        
        assertNotNull(result);
        assertEquals(user.getKey(), result.getId());
        assertNotNull(result.getSchemas());
        assertTrue(result.getSchemas().contains("urn:ietf:params:scim:schemas:core:2.0:User"));
        assertTrue(result.getSchemas().contains("urn:ietf:params:scim:schemas:extension:enterprise:2.0:User"));

        assertNotNull(result.getMeta());
        assertEquals("User", result.getMeta().getResourceType());
        assertEquals(user.getCreationDate(), result.getMeta().getCreated());
        assertEquals(user.getLastChangeDate(), result.getMeta().getLastModified());
        assertEquals(location, result.getMeta().getLocation());

        assertNotNull(result.getName());
        assertEquals("Mario", result.getName().getGivenName());
        assertEquals("Rossi", result.getName().getFamilyName());

        assertEquals("Mario Rossi", result.getDisplayName());

        assertNotNull(result.getEmails());
        assertEquals(1, result.getEmails().size());
        assertEquals("mario.rossi@example.test", result.getEmails().get(0).getValue());

        assertNotNull(result.getGroups());
        assertEquals(1, result.getGroups().size());
        assertEquals(user.getMemberships().get(0).getGroupKey(), result.getGroups().get(0).getValue());
        assertEquals(user.getMemberships().get(0).getGroupName(), result.getGroups().get(0).getDisplay());

        assertNotNull(result.getRoles());
        assertEquals(1, result.getRoles().size());
        assertEquals(user.getRoles().get(0), result.getRoles().get(0).getValue());

        verify(userLogic).read(managerUser.getKey());

        assertNotNull(result.getExtensionInfo());
        assertNotNull(result.getExtensionInfo().getAttributes());

        final var extensionInfo = result.getExtensionInfo();
        assertEquals(user.getPlainAttr("jobLevel").orElseThrow().getValues().getFirst(), extensionInfo.getAttributes().get("employeeLevel"));
        assertEquals(user.getPlainAttr("badge").orElseThrow().getValues().getFirst(), extensionInfo.getAttributes().get("badgeNumber"));

        assertNotNull(result.getEnterpriseInfo());
        assertEquals(user.getPlainAttr("costCenter").orElseThrow().getValues().getFirst(), result.getEnterpriseInfo().getCostCenter());
        
        assertNull(result.getUserName());
        assertNull(result.getNickName());
        assertNull(result.getUserType());
        assertNull(result.getLocale());
        assertEquals(0, result.getAddresses().size());
        assertNull(result.getEnterpriseInfo().getEmployeeNumber());
    }

    @Test
    public void toSCIMUserTest3() {
        // definizione delle configurazioni
        SCIMConf conf = SCIMDataBinderFactory.getSCIMConfiguration();
        when(confManager.get()).thenReturn(conf);

        UserTO managerUser = SCIMDataBinderUserFactory.getManager();
        when(userLogic.read(SCIMDataBinderUserFactory.MANAGER_ID)).thenReturn(managerUser);

        final UserTO user = SCIMDataBinderUserFactory.createUserTO(new UserTO());
        final String location = null;
        final List<String> attributes = List.of("userName",
                                                "externalId",
                                                "profileUrl",
                                                "preferredLanguage",
                                                "timezone",
                                                "ims",
                                                "organization");

        final List<String> excludedAttributes = List.of("preferredLanguage",
                                                        "ims");

        final SCIMUser result =  scimDataBinder.toSCIMUser(user, location, attributes, excludedAttributes);

        assertNotNull(result);

        assertEquals(user.getUsername(), result.getUserName());
        assertEquals(user.getPlainAttr("externalId").orElseThrow().getValues().getFirst(), result.getExternalId());
        assertEquals(user.getPlainAttr("profileUrl").orElseThrow().getValues().getFirst(), result.getProfileUrl());
        assertEquals(user.getPlainAttr("timezone").orElseThrow().getValues().getFirst(), result.getTimezone());
        assertEquals(user.getPlainAttr("organization").orElseThrow().getValues().getFirst(), result.getEnterpriseInfo().getOrganization());

        assertNull(result.getPreferredLanguage());
        assertEquals(result.getIms().size(), 0);
    }

    @Test
    public void toSCIMUserTest4() {
        // definizione delle configurazioni
        SCIMConf conf = new SCIMConf();
        when(confManager.get()).thenReturn(conf);

        UserTO managerUser = SCIMDataBinderUserFactory.getManager();
        when(userLogic.read(SCIMDataBinderUserFactory.MANAGER_ID)).thenReturn(managerUser);

        final UserTO user = new UserTO();
        final String location = "https://example.test/scim/v2/Groups/" + user.getKey(); 

        final SCIMUser result = scimDataBinder.toSCIMUser(user, location, List.of(), List.of());

        assertNotNull(result);

        assertNull(result.getId());
        assertNull(result.getUserName());
        assertNull(result.getNickName());
        assertNull(result.getUserType());
        assertNull(result.getLocale());
        assertNull(result.getTimezone());
        assertNull(result.getEnterpriseInfo());
        assertNull(result.getExtensionInfo());
        assertNull(result.getExternalId());
    }

    @Test
    public void toSCIMUserTest5() {
        // definizione delle configurazioni
        SCIMConf conf = new SCIMConf();
        when(confManager.get()).thenReturn(conf);

        UserTO managerUser = SCIMDataBinderUserFactory.getManager();
        when(userLogic.read(SCIMDataBinderUserFactory.MANAGER_ID)).thenReturn(managerUser);

        final UserTO user = null;
        final String location = "https://example.test/scim/v2/Groups/6546529"; 

        assertThrows(NullPointerException.class,
                () -> scimDataBinder.toSCIMUser(user, location, List.of(), List.of()));
    }
   
   /*  _____________________________________
       |                                    |
       |        test per toUserTO()         |
       |____________________________________|  */
   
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
   public void toUserTOTest2() {
        SCIMConf conf = SCIMDataBinderFactory.getSCIMConfiguration();
        when(confManager.get()).thenReturn(conf);

        SCIMUser plainUser = SCIMDataBinderUserFactory.createPlainSCIMUser(false, false);
        final SCIMUser user = SCIMDataBinderUserFactory.createSCIMUser(plainUser, true, false, false);

        assertThrows(BadRequestException.class, 
                () -> scimDataBinder.toUserTO(user, true));
   }
   
   @Test
   public void toUserTOTest3() {
        SCIMConf conf = SCIMDataBinderFactory.getSCIMConfiguration();
        when(confManager.get()).thenReturn(conf);

        SCIMUser plainUser = SCIMDataBinderUserFactory.createPlainSCIMUser(false, 
                                                                           false);

        final SCIMUser user = SCIMDataBinderUserFactory.createSCIMUser(plainUser, 
                                                                       true, 
                                                                       false, 
                                                                       false);

        final UserTO result = scimDataBinder.toUserTO(user, false);

        assertNotNull(result);

        assertEquals(user.getId(), result.getKey());
        assertEquals(user.getPassword(), result.getPassword());
        assertEquals(user.getUserName(), result.getUsername());
        
        //user conf
        assertEquals(user.getExternalId(), result.getPlainAttr("externalId").orElseThrow().getValues().getFirst());
        assertEquals(user.getName().getFamilyName(), result.getPlainAttr("familyName").orElseThrow().getValues().getFirst());

        // enterpriseInfo
        assertFalse(result.getPlainAttrs().stream().anyMatch(attr -> attr != null && "managerId".equals(attr.getSchema())));

        //extensionInfo
        assertFalse(result.getPlainAttrs().stream().anyMatch(attr -> attr != null && "jobLevel".equals(attr.getSchema())));
   }
   
   @Test
   public void toUserTOTest4() {
        // definizione delle configurazioni
        SCIMConf conf = new SCIMConf();
        when(confManager.get()).thenReturn(conf);

        SCIMUser plainUser = SCIMDataBinderUserFactory.createPlainSCIMUser(false, 
                                                                           false);

        final SCIMUser user = SCIMDataBinderUserFactory.createSCIMUser(plainUser, 
                                                                       true, 
                                                                       false, 
                                                                       false);

        assertThrows(BadRequestException.class, 
                () -> scimDataBinder.toUserTO(user, true));
   }

   @Test
   public void toUserTOTest5() {
        // definizione delle configurazioni
        SCIMConf conf = new SCIMConf();
        when(confManager.get()).thenReturn(conf);

        assertThrows(NullPointerException.class, 
                () -> scimDataBinder.toUserTO(null, false));
   }
   
   /*  _____________________________________
       |                                    |
       |        test per toUserCR()         |
       |____________________________________|  */
   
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
   public void toUserCRTest2() {
        // definizione delle configurazioni
        SCIMConf conf = new SCIMConf();
        when(confManager.get()).thenReturn(conf);

        SCIMUser plainUser = SCIMDataBinderUserFactory.createPlainSCIMUser(false, 
                                                                           false); 
        
        assertThrows(BadRequestException.class, 
            () -> scimDataBinder.toUserCR(plainUser));
   }

   @Test
   public void toUserCRTest3() {
        SCIMConf conf = SCIMDataBinderFactory.getSCIMConfiguration();
        when(confManager.get()).thenReturn(conf);

        final SCIMUser user = null;

        assertThrows(NullPointerException.class, 
            () -> scimDataBinder.toUserCR(user));
   }
   
   /*  _____________________________________
       |                                    |
       |      test per toUserUpdate()       |
       |____________________________________| */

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
    public void toUserUpdateTest2() {
        SCIMConf conf = SCIMDataBinderFactory.getSCIMConfiguration();
        when(confManager.get()).thenReturn(conf);

        when(jexlTools.evaluateExpression(anyString(), any(JexlContext.class))).thenReturn(true);

        final UserTO before = SCIMDataBinderUserFactory.createUserTO(new UserTO());

        List<String> removeList = List.of("userName", "password", // attributi principali (non rimovibili)
                                                       "name.familyName", "name.formatted", "name.givenName", "name.honorificPrefix", "name.honorificSuffix", "name.middleName", // sotto-attributi
                                                       "emails.value", "photos.value", "phoneNumbers.value", "ims.display", // attributi multi-valore
                                                       "addresses.formatted", "addresses.streetAddress", "addresses.locality", "addresses.region", "addresses.postalCode", "addresses.country", // attributo multi-valore con sotto-attributi
                                                       "externalId", "displayName", "nickName", "profileUrl", "title", "userType", "preferredLanguage", "locale", "timezone", // user-conf attribute
                                                       "employeeNumber", "costCenter", "organization", "division", "department", "manager", // attributi enterprise
                                                       "badgeNumber"); // attributo extension

        SCIMPatchOp patch = new SCIMPatchOp();
        patch.setOperations(SCIMDataBinderFactory.getSCIMPatchOperations(removeList, PatchOp.remove, null, null, "type eq \"work\""));

        final Pair<List<UserUR>, StatusR> result = scimDataBinder.toUserUpdate(before, patch);

        assertNotNull(result);
        assertEquals(1, result.getLeft().size());
        final UserUR request = result.getLeft().getFirst();
        assertEquals(before.getKey(), request.getKey());
        assertNull(result.getRight());

        // Username e password non prevedono una richiesta di rimozione.
        assertNull(request.getUsername());
        assertNull(request.getPassword());

        // Schemi Syncope corrispondenti agli attributi rimovibili di removeList.
        List<String> expectedSchemas = List.of(
                "familyName", "formattedName", "givenName", "honorificPrefix", "honorificSuffix", "middleName",
                "email", "photo", "phoneNumber", "imDisplay",
                "addressFormatted", "streetAddress", "locality", "region", "postalCode", "country",
                "externalId", "displayName", "nickName", "profileUrl", "title", "userType",
                "preferredLanguage", "locale", "timezone",
                "employeeNumber", "costCenter", "organization", "division", "department", "managerId",
                "badge");

        assertEquals(expectedSchemas.size(), request.getPlainAttrs().size());
        for (String schema : expectedSchemas) {
            assertTrue(request.getPlainAttrs().stream().anyMatch(attrPatch ->
                    PatchOperation.DELETE.equals(attrPatch.getOperation())
                    && schema.equals(attrPatch.getAttr().getSchema())
                    && attrPatch.getAttr().getValues().isEmpty()));
        }
    }

    @Test 
    public void toUserUpdateTest3() {
        SCIMConf conf = SCIMDataBinderFactory.getSCIMConfiguration();
        when(confManager.get()).thenReturn(conf);

        final UserTO before = SCIMDataBinderUserFactory.createUserTO(new UserTO());
        before.setSuspended(true);
        

        SCIMUser plainUser = SCIMDataBinderUserFactory.createPlainSCIMUser(true, true);
        final SCIMUser user = SCIMDataBinderUserFactory.createSCIMUser(plainUser, true, true, true);

        SCIMUser equivalentBefore = SCIMDataBinderUserFactory.createEquivalentSCIMUser(before);

        SCIMPatchOp patch = new SCIMPatchOp();
        patch.setOperations(List.of(SCIMDataBinderFactory.setSCIMPatchOperation(PatchOp.replace, null, List.of(user)), 
                                    SCIMDataBinderFactory.setSCIMPatchOperation(PatchOp.replace, null, List.of(equivalentBefore))));

        final String groupKey1 = user.getGroups().getFirst().getValue();
        final String groupKey2 = equivalentBefore.getGroups().getFirst().getValue();

        final Group group1 = mock(Group.class);
        final Group group2 = mock(Group.class);

        when(groupDAO.findById(groupKey1)).thenAnswer(invocation -> Optional.of(group1));
        when(group1.getResources()).thenReturn(List.of());

        when(groupDAO.findById(groupKey2)).thenAnswer(invocation -> Optional.of(group2));
        final ExternalResource resource = mock(ExternalResource.class);
        final Provision provision = new Provision();
        provision.setAnyType(AnyTypeKind.USER.name());
        when(resource.getKey()).thenReturn("group2-resource");
        when(resource.getProvisions()).thenReturn(List.of(provision));
        doReturn(List.of(resource)).when(group2).getResources();

        // facciamo in modo che before non abbia lo stesso gruppo di equivalentBefore
        before.getMemberships().removeFirst();

        Pair<List<UserUR>, StatusR> result = scimDataBinder.toUserUpdate(before, patch);
        
        assertNotNull(result);
        assertEquals(2, result.getLeft().size());

        // Ogni richiesta mantiene il destinatario e normalizza il realm della factory.
        for (UserUR request : result.getLeft()) {
            assertNotNull(request);
            assertEquals(before.getKey(), request.getKey());
            assertEquals(PatchOperation.ADD_REPLACE, request.getRealm().getOperation());
            assertTrue(request.getResources().isEmpty());
            assertTrue(request.getAuxClasses().isEmpty());
            assertTrue(request.getRelationships().isEmpty());
            assertTrue(request.getLinkedAccounts().isEmpty());
            assertNull(request.getSecurityQuestion());
            assertNull(request.getSecurityAnswer());
            assertNull(request.getMustChangePassword());
        }

        final UserUR request1 = result.getLeft().getFirst();
        final UserUR request2 = result.getLeft().get(1);

        assertEquals(user.getUserName(), request1.getUsername().getValue());
        assertEquals(PatchOperation.ADD_REPLACE, request1.getUsername().getOperation());
        assertEquals(user.getPassword(), request1.getPassword().getValue());
        assertEquals(PatchOperation.ADD_REPLACE, request1.getPassword().getOperation());

        final Map<String, String> expectedAttrs = Map.ofEntries(
                Map.entry("externalId", user.getExternalId()),
                Map.entry("familyName", user.getName().getFamilyName()),
                Map.entry("formattedName", user.getName().getFormatted()),
                Map.entry("givenName", user.getName().getGivenName()),
                Map.entry("honorificPrefix", user.getName().getHonorificPrefix()),
                Map.entry("honorificSuffix", user.getName().getHonorificSuffix()),
                Map.entry("middleName", user.getName().getMiddleName()),
                Map.entry("displayName", user.getDisplayName()),
                Map.entry("nickName", user.getNickName()),
                Map.entry("profileUrl", user.getProfileUrl()),
                Map.entry("title", user.getTitle()),
                Map.entry("userType", user.getUserType()),
                Map.entry("preferredLanguage", user.getPreferredLanguage()),
                Map.entry("locale", user.getLocale()),
                Map.entry("timezone", user.getTimezone()),
                Map.entry("addressFormatted", user.getAddresses().getFirst().getFormatted()),
                Map.entry("streetAddress", user.getAddresses().getFirst().getStreetAddress()),
                Map.entry("locality", user.getAddresses().getFirst().getLocality()),
                Map.entry("region", user.getAddresses().getFirst().getRegion()),
                Map.entry("postalCode", user.getAddresses().getFirst().getPostalCode()),
                Map.entry("country", user.getAddresses().getFirst().getCountry()),
                Map.entry("x509Certificate", user.getX509Certificates().getFirst().getValue()),
                Map.entry("employeeNumber", user.getEnterpriseInfo().getEmployeeNumber()),
                Map.entry("costCenter", user.getEnterpriseInfo().getCostCenter()),
                Map.entry("organization", user.getEnterpriseInfo().getOrganization()),
                Map.entry("division", user.getEnterpriseInfo().getDivision()),
                Map.entry("department", user.getEnterpriseInfo().getDepartment()),
                Map.entry("jobLevel", user.getExtensionInfo().getAttributes().get("employeeLevel")),
                Map.entry("badge", user.getExtensionInfo().getAttributes().get("badgeNumber")));

        assertEquals(expectedAttrs.size(), request1.getPlainAttrs().size());
        expectedAttrs.forEach((schema, value) ->
                assertTrue(request1.getPlainAttrs().stream().anyMatch(attrPatch ->
                        schema.equals(attrPatch.getAttr().getSchema())
                        && PatchOperation.ADD_REPLACE.equals(attrPatch.getOperation())
                        && List.of(value).equals(attrPatch.getAttr().getValues())),
                        "Modifica attesa in request1 per " + schema));

        assertEquals(1, request1.getRoles().size());
        final var role1 = request1.getRoles().iterator().next();
        assertEquals(user.getRoles().getFirst().getValue(), role1.getValue());
        assertEquals(PatchOperation.ADD_REPLACE, role1.getOperation());
        assertEquals(1, request1.getMemberships().size());
        final var membership1 = request1.getMemberships().iterator().next();
        assertEquals(groupKey1, membership1.getGroup());
        assertEquals(PatchOperation.ADD_REPLACE, membership1.getOperation());

        // La seconda operazione ripropone gli attributi di before e aggiunge il gruppo rimosso nel setup.
        assertTrue(request2.getPlainAttrs().isEmpty());
        assertTrue(request2.getRoles().isEmpty());
        assertEquals(1, request2.getMemberships().size());
        final var membership2 = request2.getMemberships().iterator().next();
        assertEquals(groupKey2, membership2.getGroup());
        assertEquals(PatchOperation.ADD_REPLACE, membership2.getOperation());
        
        // richiesta di cambio di stato ricavato dal primo SCIMPatchOperation
        final StatusR status = result.getRight();
        assertNotNull(status);
        assertEquals(before.getKey(), status.getKey());
        assertTrue(status.isOnSyncope());
        assertEquals(StatusRType.REACTIVATE, status.getType());
    }

    @Test 
    public void toUserUpdateTest4() {
        SCIMConf conf = SCIMDataBinderFactory.getSCIMConfiguration();
        when(confManager.get()).thenReturn(conf);

        final UserTO before = SCIMDataBinderUserFactory.createUserTO(new UserTO());

        SCIMUser plainUser = SCIMDataBinderUserFactory.createPlainSCIMUser(true, true);
        final SCIMUser user = SCIMDataBinderUserFactory.createSCIMUser(plainUser, true, true, true);
        
        SCIMPatchOp patch = new SCIMPatchOp();
        patch.setOperations(new ArrayList<>());
        patch.getOperations().addAll(SCIMDataBinderFactory.getSCIMPatchOperations(List.of("emails", "phoneNumbers", "addresses"), 
                                                                                      PatchOp.remove, 
                                                                                      user, 
                                                                                      null, 
                                                                                      "type eq \"work\""));

        patch.getOperations().add(SCIMDataBinderFactory.setSCIMPatchOperation(PatchOp.remove, 
                                                                                  SCIMDataBinderFactory.setPatchPath(null, 
                                                                                                                         "photos", 
                                                                                                                         "type eq \"photo\"", 
                                                                                                                         null), 
                                                                                  List.of(user)));

        patch.getOperations().add(SCIMDataBinderFactory.setSCIMPatchOperation(PatchOp.remove, 
                                                                                  SCIMDataBinderFactory.setPatchPath(null, 
                                                                                                                         "ims", 
                                                                                                                         "type eq \"xmpp\"", 
                                                                                                                         null), 
                                                                                  List.of(user)));
                                                                        
        Pair<List<UserUR>, StatusR> result = scimDataBinder.toUserUpdate(before, patch);

        assertNotNull(result);
        assertEquals(1, result.getLeft().size());

        final UserUR request = result.getLeft().getFirst();

        // Schemi Syncope associati ai quattro attributi multivalore e ai campi dell'indirizzo.
        final List<String> expectedSchemas = List.of("email", "phoneNumber", "photo", "im", "addressFormatted", 
                                                     "streetAddress", "locality", "region", "postalCode", "country");

        assertEquals(expectedSchemas.size(), request.getPlainAttrs().size());
        for (String schema : expectedSchemas) {
            assertTrue(request.getPlainAttrs().stream().anyMatch(attrPatch ->
                    schema.equals(attrPatch.getAttr().getSchema())
                    && PatchOperation.DELETE.equals(attrPatch.getOperation())));
        }

        assertNull(request.getUsername());
        assertNull(request.getPassword());
        assertNull(request.getRealm());
        assertTrue(request.getMemberships().isEmpty());
        assertTrue(request.getRoles().isEmpty());
        assertTrue(request.getResources().isEmpty());

        assertNull(result.getRight());
    }

    @Test
    public void toUserUpdateTest5() {
        final UserTO before = new UserTO();
        
        SCIMPatchOp patch = new SCIMPatchOp();
        patch.setOperations(List.of());

        Pair<List<UserUR>, StatusR> result = scimDataBinder.toUserUpdate(before, patch);

        assertNotNull(result);
        assertTrue(result.getLeft().getFirst().isEmpty());
        assertNull(result.getRight());
    }

    @Test
    public void toUserUpdateTest6() {
        final UserTO before = null;
        final String value = "new-value";

        SCIMPatchOp patch = new SCIMPatchOp();
        patch.setOperations(SCIMDataBinderFactory.getSCIMPatchOperations(
                List.of("externalId"), PatchOp.add, value, true, ""));

        assertThrows(NullPointerException.class, () -> scimDataBinder.toUserUpdate(before, patch));
    }

    @Test
    public void toUserUpdateTest7() {
        SCIMConf conf = SCIMDataBinderFactory.getSCIMConfiguration();
        when(confManager.get()).thenReturn(conf);

        when(jexlTools.evaluateExpression(anyString(), any(JexlContext.class))).thenReturn(false);

        final UserTO before = SCIMDataBinderUserFactory.createUserTO(new UserTO());

        SCIMPatchOperation op1 = SCIMDataBinderFactory.setSCIMPatchOperation(PatchOp.remove, SCIMDataBinderFactory.setPatchPath("active"), null);     
        SCIMPatchOperation op2 = SCIMDataBinderFactory.setSCIMPatchOperation(PatchOp.remove, SCIMDataBinderFactory.setPatchPath("userName"), null); 
        SCIMPatchOperation op3 = SCIMDataBinderFactory.setSCIMPatchOperation(PatchOp.remove, SCIMDataBinderFactory.setPatchPath("password"), null); 
        SCIMPatchOperation op4 = SCIMDataBinderFactory.setSCIMPatchOperation(PatchOp.replace, SCIMDataBinderFactory.setPatchPath("attributo"), null);
        SCIMPatchOperation op5 = SCIMDataBinderFactory.setSCIMPatchOperation(PatchOp.replace, SCIMDataBinderFactory.setPatchPath("userName"), null); 
        SCIMPatchOperation op6 = SCIMDataBinderFactory.setSCIMPatchOperation(PatchOp.replace, SCIMDataBinderFactory.setPatchPath(null, 
                                                                                                                                         "photos", 
                                                                                                                                         "type eq \"work\"", 
                                                                                                                                         null), 
                                                                                                                                         List.of(""));
        SCIMPatchOp patch = new SCIMPatchOp();
        patch.setOperations(List.of(op1, op2, op3, op4, op5, op6));

        Pair<List<UserUR>, StatusR> result = scimDataBinder.toUserUpdate(before, patch);

        assertNotNull(result);
        assertTrue(result.getLeft().getFirst().isEmpty());
        assertNull(result.getRight());
    }

    @Test
    public void toUserUpdateTest8() {
        SCIMConf conf = SCIMDataBinderFactory.getSCIMConfiguration();
        when(confManager.get()).thenReturn(conf);

        final UserTO before = SCIMDataBinderUserFactory.createUserTO(new UserTO());

        final SCIMPatchOp patch1 = new SCIMPatchOp();
        patch1.setOperations(List.of(SCIMDataBinderFactory.setSCIMPatchOperation(PatchOp.add, null, List.of(""))));

        assertThrows(NullPointerException.class, () -> scimDataBinder.toUserUpdate(before, patch1));

        final SCIMPatchOp patch2 = new SCIMPatchOp();
        patch2.setOperations(List.of(SCIMDataBinderFactory.setSCIMPatchOperation(PatchOp.add, SCIMDataBinderFactory.setPatchPath(null), List.of("")))); 

        assertThrows(NullPointerException.class, () -> scimDataBinder.toUserUpdate(before, patch2));
    }

    /*@Test
    public void toUserUpdateTest9() throws IOException {
        SCIMConf conf = SCIMDataBinderFactory.getSCIMConfiguration();
        when(confManager.get()).thenReturn(conf);

        final UserTO before = SCIMDataBinderUserFactory.createUserTO(new UserTO());

        SCIMPatchPath path = SCIMDataBinderFactory.setPatchPath("active");
        SCIMPatchOp patch = new SCIMPatchOp();
        patch.setOperations(List.of(SCIMDataBinderFactory.setSCIMPatchOperation(PatchOp.replace,
                                                                                  path,
                                                                                  List.of("new-email@test.com"))));

        Pair<List<UserUR>, StatusR> result = scimDataBinder.toUserUpdate(before, patch);
        assertTrue(result.getLeft().getFirst().isEmpty());
        assertNull(result.getRight());
    }*/

    /*@Test
    public void toUserUpdateTest10() {
        SCIMConf conf = SCIMDataBinderFactory.getSCIMConfiguration();
        when(confManager.get()).thenReturn(conf);

        final UserTO before = SCIMDataBinderUserFactory.createUserTO(new UserTO());

        SCIMUser plainUser = SCIMDataBinderUserFactory.createPlainSCIMUser(true, true);
        final SCIMUser user = SCIMDataBinderUserFactory.createSCIMUser(plainUser, true, true, true);

        final SCIMPatchOperation op = SCIMDataBinderFactory.setSCIMPatchOperation(
            PatchOp.replace, SCIMDataBinderFactory.setPatchPath("externalId"), List.of(user));

        SCIMPatchOp patch = new SCIMPatchOp();
        patch.setOperations(List.of(op));

        Pair<List<UserUR>, StatusR> result = scimDataBinder.toUserUpdate(before, patch); 
        
        UserUR request = result.getLeft().getFirst();        

        assertTrue(request.isEmpty());
    }*/

    @Test
    public void toUserUpdateTest11() {
        SCIMConf conf = SCIMDataBinderFactory.getSCIMConfiguration();
        when(confManager.get()).thenReturn(conf);

        final UserTO before = SCIMDataBinderUserFactory.createUserTO(new UserTO());

        SCIMUser plainUser = SCIMDataBinderUserFactory.createPlainSCIMUser(true, true);
        SCIMUser user = SCIMDataBinderUserFactory.createSCIMUser(plainUser, true, true, true);

        SCIMPatchOp patch1 = new SCIMPatchOp();
        patch1.setOperations(List.of(SCIMDataBinderFactory.setSCIMPatchOperation(
            PatchOp.remove, SCIMDataBinderFactory.setPatchPath(null), List.of(user))));

        assertThrows(NullPointerException.class, () -> scimDataBinder.toUserUpdate(before, patch1)); 
        
        SCIMPatchOp patch2 = new SCIMPatchOp();
        patch2.setOperations(List.of(SCIMDataBinderFactory.setSCIMPatchOperation(
            PatchOp.remove, null, List.of(user))));

        assertThrows(NullPointerException.class, () -> scimDataBinder.toUserUpdate(before, patch2)); 

        SCIMPatchOp patch3 = new SCIMPatchOp();
        patch3.setOperations(List.of(SCIMDataBinderFactory.setSCIMPatchOperation(
            PatchOp.replace, SCIMDataBinderFactory.setPatchPath(null), List.of(user))));

        assertThrows(NullPointerException.class, () -> scimDataBinder.toUserUpdate(before, patch3)); 
    }

    @Test
    public void toUserUpdateTest12() {
        final UserTO before = SCIMDataBinderUserFactory.createUserTO(new UserTO());

        SCIMUser plainUser = SCIMDataBinderUserFactory.createPlainSCIMUser(true, true);
        final SCIMUser user = SCIMDataBinderUserFactory.createSCIMUser(plainUser, true, true, true);

        SCIMPatchOp patch1 = new SCIMPatchOp();
        patch1.setOperations(List.of(SCIMDataBinderFactory.setSCIMPatchOperation(
            PatchOp.remove, SCIMDataBinderFactory.setPatchPath(null), List.of(user))));

        Pair<List<UserUR>, StatusR> result = scimDataBinder.toUserUpdate(before, patch1); 
                
        assertTrue(result.getLeft().getFirst().isEmpty());
        
        SCIMPatchOp patch2 = new SCIMPatchOp();
        patch2.setOperations(List.of(SCIMDataBinderFactory.setSCIMPatchOperation(
            PatchOp.remove, null, List.of(user))));

        result = scimDataBinder.toUserUpdate(before, patch2); 
                
        assertTrue(result.getLeft().getFirst().isEmpty());

        SCIMPatchOp patch3 = new SCIMPatchOp();
        patch3.setOperations(List.of(SCIMDataBinderFactory.setSCIMPatchOperation(
            PatchOp.replace, SCIMDataBinderFactory.setPatchPath(null), List.of(user))));
        
        result = scimDataBinder.toUserUpdate(before, patch2); 
                
        assertTrue(result.getLeft().getFirst().isEmpty());
    }

    @Test
    public void toUserUpdateTest13() {
        SCIMConf conf = SCIMDataBinderFactory.getSCIMConfiguration();
        when(confManager.get()).thenReturn(conf);

        final UserTO before = SCIMDataBinderUserFactory.createUserTO(new UserTO());

        
        final SCIMUser user = new SCIMUser(null, null, null, null, null);

        SCIMPatchOp patch1 = new SCIMPatchOp();
        patch1.setOperations(List.of(SCIMDataBinderFactory.setSCIMPatchOperation(
            PatchOp.remove, SCIMDataBinderFactory.setPatchPath(null), List.of(user))));

        assertThrows(NullPointerException.class, () -> scimDataBinder.toUserUpdate(before, patch1)); 
        
        SCIMPatchOp patch2 = new SCIMPatchOp();
        patch2.setOperations(List.of(SCIMDataBinderFactory.setSCIMPatchOperation(
            PatchOp.remove, null, List.of(user))));

        assertThrows(NullPointerException.class, () -> scimDataBinder.toUserUpdate(before, patch2)); 

        SCIMPatchOp patch3 = new SCIMPatchOp();
        patch3.setOperations(List.of(SCIMDataBinderFactory.setSCIMPatchOperation(
            PatchOp.replace, SCIMDataBinderFactory.setPatchPath(null), List.of(user))));

        assertThrows(NullPointerException.class, () -> scimDataBinder.toUserUpdate(before, patch3)); 
    }

    /*  _____________________________________
       |                                    |
       |      test per toAnyObjectTO()      |
       |____________________________________| */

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
    public void toAnyObjectTOTest2() {
        SCIMConf conf = SCIMDataBinderFactory.getSCIMConfiguration();
        when(confManager.get()).thenReturn(conf);

        final SCIMAnyObject anyObject = SCIMDataBinderAnyObjectFactory.getSCIMAnyObject("");
        final Boolean checkSchemas = true;

        assertThrows(BadRequestException.class, () -> scimDataBinder.toAnyObjectTO(anyObject, checkSchemas));
    }

    @Test
    public void toAnyObjectTOTest3() {
        SCIMConf conf = SCIMDataBinderFactory.getSCIMConfiguration();
        when(confManager.get()).thenReturn(conf);

        final SCIMAnyObject anyObject = SCIMDataBinderAnyObjectFactory.getSCIMAnyObject("");
        final Boolean checkSchemas = false;

        final AnyObjectTO result = scimDataBinder.toAnyObjectTO(anyObject, checkSchemas);

        assertNotNull(result);

        assertEquals(anyObject.getId(), result.getKey());
        assertEquals(anyObject.getDisplayName(), result.getName());
        assertEquals("/", result.getRealm());
    }

    @Test
    public void toAnyObjectTOTest4() {
        SCIMConf conf = new SCIMConf();
        when(confManager.get()).thenReturn(conf);

        final SCIMAnyObject anyObject = SCIMDataBinderAnyObjectFactory.getSCIMAnyObject("");
        final Boolean checkSchemas = false;

        final AnyObjectTO result = scimDataBinder.toAnyObjectTO(anyObject, checkSchemas);

        assertNotNull(result);

        assertEquals(anyObject.getId(), result.getKey());
        assertEquals(anyObject.getDisplayName(), result.getName());
        assertEquals("/", result.getRealm());
    }

    @Test
    public void toAnyObjectTOTest5() {
        SCIMConf conf = new SCIMConf();
        when(confManager.get()).thenReturn(conf);

        final SCIMAnyObject anyObject = null;
        final Boolean checkSchemas = false;

        assertThrows(NullPointerException.class, () -> scimDataBinder.toAnyObjectTO(anyObject, checkSchemas));
    }

    /*  _____________________________________
       |                                    |
       |      test per toAnyObjectUR()      |
       |____________________________________| */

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
    public void toAnyObjectURTest2() {
        SCIMConf conf = new SCIMConf();
        when(confManager.get()).thenReturn(conf);

        final AnyObjectTO before = SCIMDataBinderAnyObjectFactory.getAnyObjectTO();
        final SCIMPatchOperation op = SCIMDataBinderFactory.setSCIMPatchOperation(
            PatchOp.replace, SCIMDataBinderFactory.setPatchPath("displayName"), List.of("new-value"));

        final AnyObjectUR result = scimDataBinder.toAnyObjectUR(before, op);

        assertNotNull(result);

        assertTrue(!result.isEmpty());
        assertEquals("new-value", result.getName().getValue());
        assertTrue(result.getPlainAttrs().isEmpty());
    }

    @Test
    public void toAnyObjectURTest3() {
        SCIMConf conf = SCIMDataBinderFactory.getSCIMConfiguration();
        when(confManager.get()).thenReturn(conf);

        final AnyObjectTO before = SCIMDataBinderAnyObjectFactory.getAnyObjectTO();

        final SCIMPatchOperation op = SCIMDataBinderFactory.setSCIMPatchOperation(
            PatchOp.remove, SCIMDataBinderFactory.setPatchPath("not-existing-attribute"), List.of("new-value"));

        final AnyObjectUR result = scimDataBinder.toAnyObjectUR(before, op);

        assertNotNull(result);

        assertTrue(result.isEmpty());
    }

    @Test
    public void toAnyObjectURTest4() {
        SCIMConf conf = SCIMDataBinderFactory.getSCIMConfiguration();
        when(confManager.get()).thenReturn(conf);

        final AnyObjectTO before = new AnyObjectTO();

        final SCIMPatchOperation op = SCIMDataBinderFactory.setSCIMPatchOperation(
            PatchOp.replace, SCIMDataBinderFactory.setPatchPath("badge"), List.of("new-value"));

        final AnyObjectUR result = scimDataBinder.toAnyObjectUR(before, op);

        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    public void toAnyObjectURTest5() {
        SCIMConf conf = new SCIMConf();
        when(confManager.get()).thenReturn(conf);

        final AnyObjectTO before = null;

        final SCIMPatchOperation op = SCIMDataBinderFactory.setSCIMPatchOperation(
            PatchOp.replace, SCIMDataBinderFactory.setPatchPath("badge"), List.of("new-value"));

        assertThrows(NullPointerException.class, () -> scimDataBinder.toAnyObjectUR(before, op));
    }

    @Test
    public void toAnyObjectURTest6() {
        SCIMConf conf = SCIMDataBinderFactory.getSCIMConfiguration();
        when(confManager.get()).thenReturn(conf);

        final AnyObjectTO before = SCIMDataBinderAnyObjectFactory.getAnyObjectTO();

        final SCIMPatchOperation op = SCIMDataBinderFactory.setSCIMPatchOperation(
            PatchOp.replace, SCIMDataBinderFactory.setPatchPath(null), List.of());

        final AnyObjectUR result = scimDataBinder.toAnyObjectUR(before, op);

        assertNotNull(result);

        assertTrue(result.isEmpty());
    }

    @Test
    public void toAnyObjectURTest7() {
        SCIMConf conf = SCIMDataBinderFactory.getSCIMConfiguration();
        when(confManager.get()).thenReturn(conf);

        final AnyObjectTO before = SCIMDataBinderAnyObjectFactory.getAnyObjectTO();

        final SCIMPatchOperation op = SCIMDataBinderFactory.setSCIMPatchOperation(
            PatchOp.replace, null, List.of());

        assertThrows(UnsupportedOperationException.class, () -> scimDataBinder.toAnyObjectUR(before, op));
    }

    @Test
    public void toAnyObjectURTest8() {
        SCIMConf conf = new SCIMConf();
        when(confManager.get()).thenReturn(conf);

        final AnyObjectTO before = new AnyObjectTO();
        final SCIMPatchOperation op = null;

        assertThrows(NullPointerException.class, () -> scimDataBinder.toAnyObjectUR(before, op));
    }

    @Test
    public void toAnyObjectURTest9() {
        SCIMConf conf = SCIMDataBinderFactory.getSCIMConfiguration();
        when(confManager.get()).thenReturn(conf);

        final AnyObjectTO before = SCIMDataBinderAnyObjectFactory.getAnyObjectTO();

        final SCIMPatchOperation op = SCIMDataBinderFactory.setSCIMPatchOperation(
            PatchOp.replace, SCIMDataBinderFactory.setPatchPath("externalId"), null);

        final AnyObjectUR result = scimDataBinder.toAnyObjectUR(before, op);

        assertNotNull(result);
                
        assertTrue(!result.isEmpty());
        assertTrue(!result.getPlainAttrs().isEmpty());
        assertTrue(result.getPlainAttrs().stream().anyMatch(patchAttr ->
                    PatchOperation.ADD_REPLACE.equals(patchAttr.getOperation())
                    && "ext".equals(patchAttr.getAttr().getSchema())
                    && patchAttr.getAttr().getValues().size() == 0));
    }

    /*@Test
    public void toAnyObjectURTest10() {
        SCIMConf conf = SCIMDataBinderFactory.getSCIMConfiguration();
        when(confManager.get()).thenReturn(conf);

        final SCIMUser after = SCIMDataBinderUserFactory.createPlainSCIMUser(false, false);

        final AnyObjectTO before = SCIMDataBinderAnyObjectFactory.getAnyObjectTO();
        final SCIMPatchOperation op = SCIMDataBinderFactory.setSCIMPatchOperation(
            PatchOp.replace, SCIMDataBinderFactory.setPatchPath("displayName"), List.of(after));

        final AnyObjectUR result = scimDataBinder.toAnyObjectUR(before, op);

        assertNotNull(result);
        assertTrue(result.isEmpty());
    }*/

    /*  _____________________________________
       |                                    |
       |     test per toSCIMAnyObject()     |
       |____________________________________| */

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
    public void toSCIMAnyObjectTest2() {
        SCIMConf conf = SCIMDataBinderFactory.getSCIMConfiguration();
        when(confManager.get()).thenReturn(conf);

        final AnyObjectTO anyObjectTO = SCIMDataBinderAnyObjectFactory.getAnyObjectTO();
        final String location = "not-URI-string"; 
        List<String> attributes = List.of("displayName", "externalId");
        List<String> excludedAttributes = List.of("externalId");

        final SCIMAnyObject result = scimDataBinder.toSCIMAnyObject(anyObjectTO, location, attributes, excludedAttributes);

        assertNotNull(result);

        assertNotNull(result.getDisplayName());   

        assertNull(result.getExternalId());
        assertNull(result.getExtensionInfo());
        //SCIMExtensionInfo extensioninfo = result.getExtensionInfo();
        //assertNotNull(extensioninfo.getAttributes().get("badge"));
    }

    @Test
    public void toSCIMAnyObjectTest3() {
        SCIMConf conf = SCIMDataBinderFactory.getSCIMConfiguration();
        when(confManager.get()).thenReturn(conf);

        final AnyObjectTO anyObjectTO = SCIMDataBinderAnyObjectFactory.getAnyObjectTO();
        final String location = null; 
        List<String> attributes = List.of();
        List<String> excludedAttributes = List.of("displayName", "externalId");

        final SCIMAnyObject result = scimDataBinder.toSCIMAnyObject(anyObjectTO, location, attributes, excludedAttributes);

        assertNotNull(result);

        assertNull(result.getDisplayName());     
        assertNull(result.getExternalId());
        
        assertNotNull(result.getExtensionInfo());
        SCIMExtensionInfo extensioninfo = result.getExtensionInfo();
        assertNotNull(extensioninfo.getAttributes().get("badge"));
    }

    @Test
    public void toSCIMAnyObjectTest4() {
        SCIMConf conf = new SCIMConf();
        when(confManager.get()).thenReturn(conf);

        final AnyObjectTO anyObjectTO = new AnyObjectTO();
        final String location = ""; 
        List<String> attributes = List.of();
        List<String> excludedAttributes = List.of();

        assertThrows(NotFoundException.class, () -> scimDataBinder.toSCIMAnyObject(anyObjectTO, location, attributes, excludedAttributes));
    }

    @Test
    public void toSCIMAnyObjectTest5() {
        SCIMConf conf = SCIMDataBinderFactory.getSCIMConfiguration();
        when(confManager.get()).thenReturn(conf);

        final AnyObjectTO anyObjectTO = null;
        final String location = ""; 
        List<String> attributes = List.of("externalId");
        List<String> excludedAttributes = List.of();

        assertThrows(NullPointerException.class, () -> scimDataBinder.toSCIMAnyObject(anyObjectTO, location, attributes, excludedAttributes));
    }

    /*  _____________________________________
       |                                    |
       |        test per toGroupTO()        |
       |____________________________________| */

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
    public void toGroupTOTest2() {
        SCIMConf conf = SCIMDataBinderFactory.getSCIMConfiguration();
        when(confManager.get()).thenReturn(conf);

        final SCIMGroup group = SCIMDataBinderGroupFactory.getSCIMGroup(false, true);
        final Boolean checkSchemas = true;

        assertThrows(BadRequestException.class, () -> scimDataBinder.toGroupTO(group, checkSchemas));
    }

    @Test
    public void toGroupTOTest3() {
        SCIMConf conf = SCIMDataBinderFactory.getSCIMConfiguration();
        when(confManager.get()).thenReturn(conf);

        final SCIMGroup group = SCIMDataBinderGroupFactory.getSCIMGroup(false, true);
        final Boolean checkSchemas = false;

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
    public void toGroupTOTest4() {
        SCIMConf conf = new SCIMConf();
        when(confManager.get()).thenReturn(conf);

        final SCIMGroup group = SCIMDataBinderGroupFactory.getSCIMGroup(false, true);
        final Boolean checkSchemas = true;

        assertThrows(BadRequestException.class, () -> scimDataBinder.toGroupTO(group, checkSchemas));
    }

    @Test
    public void toGroupTOTest5() {
        SCIMConf conf = new SCIMConf();
        when(confManager.get()).thenReturn(conf);

        final SCIMGroup group = new SCIMGroup(null, null, null, null);
        final Boolean checkSchemas = false;

        final GroupTO result = scimDataBinder.toGroupTO(group, checkSchemas);

        assertNotNull(result);

        assertNull(result.getName());
        assertNull(result.getKey());
        assertEquals(0, result.getPlainAttrs().size());
    }

    @Test
    public void toGroupTOTest6() {
        SCIMConf conf = new SCIMConf();
        when(confManager.get()).thenReturn(conf);

        final SCIMGroup group = null;
        final Boolean checkSchemas = false;

        assertThrows(NullPointerException.class, () -> scimDataBinder.toGroupTO(group, checkSchemas));
    }

    /*  _____________________________________
       |                                    |
       |        test per toGroupUR()        |
       |____________________________________| */

    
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
    public void toGroupURTest2() {
        SCIMConf conf = new SCIMConf();
        when(confManager.get()).thenReturn(conf);

        final GroupTO before = SCIMDataBinderGroupFactory.getGroupTO();
        final SCIMPatchOperation op = SCIMDataBinderFactory.setSCIMPatchOperation(
            PatchOp.replace, SCIMDataBinderFactory.setPatchPath("displayName"), List.of("new-value"));

        final GroupUR result = scimDataBinder.toGroupUR(before, op);

        assertNotNull(result);

        assertTrue(!result.isEmpty());
        assertEquals("new-value", result.getName().getValue());
        assertTrue(result.getPlainAttrs().isEmpty());
    }

    @Test
    public void toGroupURTest3() {
        SCIMConf conf = SCIMDataBinderFactory.getSCIMConfiguration();
        when(confManager.get()).thenReturn(conf);

        final GroupTO before = SCIMDataBinderGroupFactory.getGroupTO();

        final SCIMPatchOperation op = SCIMDataBinderFactory.setSCIMPatchOperation(
            PatchOp.remove, SCIMDataBinderFactory.setPatchPath("not-existing-attribute"), List.of("new-value"));

        final GroupUR result = scimDataBinder.toGroupUR(before, op);

        assertNotNull(result);

        assertTrue(result.isEmpty());
    }

    @Test
    public void toGroupURTest4() {
        SCIMConf conf = SCIMDataBinderFactory.getSCIMConfiguration();
        when(confManager.get()).thenReturn(conf);

        final GroupTO before = new GroupTO();

        final SCIMPatchOperation op = SCIMDataBinderFactory.setSCIMPatchOperation(
            PatchOp.replace, SCIMDataBinderFactory.setPatchPath("badge"), List.of("new-value"));

        final GroupUR result = scimDataBinder.toGroupUR(before, op);

        assertNotNull(result);

        assertTrue(!result.isEmpty());
        assertTrue(!result.getPlainAttrs().isEmpty());
        assertTrue(result.getPlainAttrs().stream().anyMatch(patchAttr ->
                    PatchOperation.ADD_REPLACE.equals(patchAttr.getOperation())
                    && "codice".equals(patchAttr.getAttr().getSchema())
                    && patchAttr.getAttr().getValues().getFirst().equals("new-value")));
    }

    @Test
    public void toGroupURTest5() {
        SCIMConf conf = new SCIMConf();
        when(confManager.get()).thenReturn(conf);

        final GroupTO before = null;

        final SCIMPatchOperation op = SCIMDataBinderFactory.setSCIMPatchOperation(
            PatchOp.replace, SCIMDataBinderFactory.setPatchPath("badge"), List.of("new-value"));

        assertThrows(NullPointerException.class, () -> scimDataBinder.toGroupUR(before, op));
    }

    @Test
    public void toGroupURTest6() {
        SCIMConf conf = SCIMDataBinderFactory.getSCIMConfiguration();
        when(confManager.get()).thenReturn(conf);

        final GroupTO before = SCIMDataBinderGroupFactory.getGroupTO();

        final SCIMPatchOperation op = SCIMDataBinderFactory.setSCIMPatchOperation(
            PatchOp.replace, SCIMDataBinderFactory.setPatchPath(null), List.of());

        final GroupUR result = scimDataBinder.toGroupUR(before, op);

        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    public void toGroupURTest7() {
        SCIMConf conf = SCIMDataBinderFactory.getSCIMConfiguration();
        when(confManager.get()).thenReturn(conf);

        final GroupTO before = SCIMDataBinderGroupFactory.getGroupTO();

        final SCIMPatchOperation op = SCIMDataBinderFactory.setSCIMPatchOperation(
            PatchOp.replace, null, List.of());

        assertThrows(UnsupportedOperationException.class, () -> scimDataBinder.toGroupUR(before, op));
    }

    @Test
    public void toGroupURTest8() {
        SCIMConf conf = new SCIMConf();
        when(confManager.get()).thenReturn(conf);

        final GroupTO before = new GroupTO();
        final SCIMPatchOperation op = null;

        assertThrows(NullPointerException.class, () -> scimDataBinder.toGroupUR(before, op));
    }

    @Test
    public void toGroupURTest9() {
        SCIMConf conf = SCIMDataBinderFactory.getSCIMConfiguration();
        when(confManager.get()).thenReturn(conf);

        final GroupTO before = SCIMDataBinderGroupFactory.getGroupTO();

        final SCIMPatchOperation op = SCIMDataBinderFactory.setSCIMPatchOperation(
            PatchOp.replace, SCIMDataBinderFactory.setPatchPath("externalId"), null);

        final GroupUR result = scimDataBinder.toGroupUR(before, op);

        assertNotNull(result);
                
        assertTrue(!result.isEmpty());
        assertTrue(!result.getPlainAttrs().isEmpty());
        assertTrue(result.getPlainAttrs().stream().anyMatch(patchAttr ->
                    PatchOperation.ADD_REPLACE.equals(patchAttr.getOperation())
                    && "ext".equals(patchAttr.getAttr().getSchema())
                    && patchAttr.getAttr().getValues().size() == 0));
    }

    /*@Test
    public void toGroupURTest10() {
        SCIMConf conf = SCIMDataBinderFactory.getSCIMConfiguration();
        when(confManager.get()).thenReturn(conf);

        final SCIMUser after = SCIMDataBinderUserFactory.createPlainSCIMUser(false, false);

        final GroupTO before = SCIMDataBinderGroupFactory.getGroupTO();
        final SCIMPatchOperation op = SCIMDataBinderFactory.setSCIMPatchOperation(
            PatchOp.replace, SCIMDataBinderFactory.setPatchPath("displayName"), List.of(after));

        final GroupUR result = scimDataBinder.toGroupUR(before, op);

        assertNotNull(result);
        assertTrue(result.isEmpty());
    }*/

    /*  _____________________________________
       |                                    |
       |       test per toSCIMGroup()       |
       |____________________________________|  */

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
    public void toSCIMGroupTest2() {
        when(confManager.get()).thenReturn(SCIMDataBinderFactory.getSCIMConfiguration());

        final GroupTO groupTO = SCIMDataBinderGroupFactory.getGroupTO();
        final String location = "invalid-string";
        final List<String> attributes = List.of();
        final List<String> excludedAttributes = List.of("displayName", "externalId", "members", "badge");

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

        assertNull(result.getDisplayName());
        assertNull(result.getExternalId());
        assertNull(result.getExtensionInfo().getAttributes().get("badge"));
        assertTrue(result.getMembers().isEmpty());
    }

    @Test
    public void toSCIMGroupTest3() {
        when(confManager.get()).thenReturn(SCIMDataBinderFactory.getSCIMConfiguration());

        final GroupTO groupTO = SCIMDataBinderGroupFactory.getGroupTO();
        final String location = null;
        final List<String> attributes = List.of("displayName", "externalId");
        final List<String> excludedAttributes = List.of("externalId", "members", "badge");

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
        
        assertNull(result.getExternalId());
        assertNull(result.getExtensionInfo());
        assertTrue(result.getMembers().isEmpty());
    }

    @Test
    public void toSCIMGroupTest4() {
        when(confManager.get()).thenReturn(new SCIMConf());

        final GroupTO groupTO = new GroupTO();
        final String location = "";
        final List<String> attributes = List.of();
        final List<String> excludedAttributes = List.of();

        final Group group = mock(Group.class);
        when(groupDAO.findById(groupTO.getKey())).thenAnswer(invocation -> Optional.empty());

        final List<UMembership> members = List.of();

        when(groupDAO.findUMemberships(eq(group), any(Pageable.class))).thenAnswer(invocation -> List.of());

        final Page<?> page = mock(Page.class);
        when(page.getTotalElements()).thenReturn((long) members.size());
        doReturn(page).when(userLogic).search(any(), any(), anyString(), anyBoolean(), anyBoolean());

        assertThrows(NotFoundException.class, () -> scimDataBinder.toSCIMGroup(groupTO, location, attributes, excludedAttributes));
    }

    @Test
    public void toSCIMGroupTest5() {
        when(confManager.get()).thenReturn(SCIMDataBinderFactory.getSCIMConfiguration());

        final GroupTO groupTO = null;
        final String location = "https://example.test/scim/v2/Users/"; 
        final List<String> attributes = List.of();
        final List<String> excludedAttributes = List.of();

        assertThrows(NullPointerException.class, () -> scimDataBinder.toSCIMGroup(groupTO, location, attributes, excludedAttributes));
    }

    /*  _____________________________________
       |                                    |
       |        test per toGroupCR()        |
       |____________________________________|  */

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
   public void toGroupCRTest2() {
        // definizione delle configurazioni
        SCIMConf conf = new SCIMConf();
        when(confManager.get()).thenReturn(conf);

        final SCIMGroup group = new SCIMGroup(null, null, null, null);
        
        assertThrows(BadRequestException.class, 
            () -> scimDataBinder.toGroupCR(group));
   }

   @Test
   public void toGroupCRTest3() {
        // definizione delle configurazioni
        SCIMConf conf = new SCIMConf();
        when(confManager.get()).thenReturn(conf);

        final SCIMGroup group = null;
        
        assertThrows(NullPointerException.class, 
            () -> scimDataBinder.toGroupCR(group));
   }

   /*  _____________________________________    
       |                                    |   
       |      test per toAnyObjectCR()      |   
       |____________________________________|  */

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

   /*@Test
   public void toAnyObjectCRTest2() {
        // definizione delle configurazioni
        SCIMConf conf = new SCIMConf();
        when(confManager.get()).thenReturn(conf);

        final SCIMAnyObject anyObject = new SCIMAnyObject(null, List.of(), null, null);

        assertThrows(BadRequestException.class, 
            () -> scimDataBinder.toAnyObjectCR(anyObject)); 
   }*/

   @Test
   public void toAnyObjectCRTest3() {
        // definizione delle configurazioni
        SCIMConf conf = new SCIMConf();
        when(confManager.get()).thenReturn(conf);

        final SCIMAnyObject anyObject = null;
        
        assertThrows(NullPointerException.class, 
            () -> scimDataBinder.toAnyObjectCR(anyObject));
   }
   








}
