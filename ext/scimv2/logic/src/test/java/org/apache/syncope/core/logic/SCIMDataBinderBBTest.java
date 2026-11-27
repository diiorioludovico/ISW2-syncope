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
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInfo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.apache.syncope.common.lib.Attr;
import org.apache.syncope.common.lib.EntityTOUtils;
import org.apache.syncope.common.lib.scim.SCIMConf;
import org.apache.syncope.common.lib.scim.SCIMEnterpriseUserConf;
import org.apache.syncope.common.lib.to.UserTO;
import org.apache.syncope.core.logic.scim.SCIMConfManager;
import org.apache.syncope.core.persistence.api.dao.GroupDAO;
import org.apache.syncope.core.provisioning.api.jexl.JexlTools;
import org.apache.syncope.core.spring.security.AuthDataAccessor;
import org.apache.syncope.ext.scimv2.api.BadRequestException;
import org.apache.syncope.ext.scimv2.api.data.SCIMUser;

public class SCIMDataBinderBBTest {

    private SCIMDataBinder scimDataBinder;

    private SCIMEnterpriseUserConf enterpriseUserConf;
    private SCIMConf conf;

    private UserTO managerUser;

    private SCIMConfManager confManager;
    private UserLogicOp userLogic;
    private AuthDataAccessor authDataAccessor;
    private GroupDAO groupDAO;
    private JexlTools jexlTools;

    private static BufferedWriter logWriter;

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

    private static void log(final String message) throws IOException {
        logWriter.write(message);
        logWriter.newLine();
        logWriter.flush();
    }

    @BeforeEach
    public void buildContext() throws IOException {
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

        enterpriseUserConf = SCIMDataBinderFactory.createSCIMEnterpriseUserConf();
        conf = SCIMDataBinderFactory.createSCIMConf(enterpriseUserConf);

        managerUser = new UserTO();
        managerUser.setKey(SCIMDataBinderFactory.MANAGER_ID);
        managerUser.getPlainAttrs().add(SCIMDataBinderFactory.createAttr(
                "managerDisplayName",
                SCIMDataBinderFactory.MANAGER_DISPLAY_NAME));

        when(userLogic.read(SCIMDataBinderFactory.MANAGER_ID)).thenReturn(managerUser);
        when(confManager.get()).thenReturn(conf);
    }

    @BeforeEach
    public void logTestName(final TestInfo testInfo) throws IOException {
        log("");
        log("==================================================");
        log("TEST: " + testInfo.getDisplayName());
        log("==================================================");
    }

    /*
     * Tests for filter2JexlExpression()
     */

    @Test
    public void filter2JexlExpressionCorrectFilterTest() throws IOException {
        final String filter = "title pr and userType eq \"Employee\"";
        final String jexlExpression = "not(empty(title)) and userType eq \"Employee\"";

        final String result = SCIMDataBinder.filter2JexlExpression(filter);

        log("input: " + filter);
        log("expected: " + jexlExpression);
        log("result: " + result);

        assertEquals(jexlExpression, result);
    }

    @Test
    public void filter2JexlExpressionIncorrectFilterTest() throws IOException {
        final String filter = "bho in bal";
        final String jexlExpression = "bho in bal";

        final String result = SCIMDataBinder.filter2JexlExpression(filter);

        log("input: " + filter);
        log("expected: " + jexlExpression);
        log("result: " + result);

        assertEquals(jexlExpression, result);
    }

    @Test
    public void filter2JexlExpressionNullFilterTest() {
        assertThrows(NullPointerException.class,
                () -> SCIMDataBinder.filter2JexlExpression(null));
    }

    /*
     * Tests for toSCIMUser()
     */

    @Test
    public void toSCIMUserValidUserTOTest() throws IOException {
        final UserTO user = SCIMDataBinderFactory.createUserTO(
                SCIMDataBinderFactory.createPlainUserTO());

        final String location = "https://example.test/scim/v2/Users/" + user.getKey();
        final SCIMUser result =
                scimDataBinder.toSCIMUser(user, location, List.of(), List.of());

        log("location: " + location);

        assertNotNull(result);

        assertEquals(user.getKey(), result.getId());

        assertNotNull(result.getSchemas());
        assertTrue(result.getSchemas().contains("urn:ietf:params:scim:schemas:core:2.0:User"));
        assertTrue(result.getSchemas().contains(
                "urn:ietf:params:scim:schemas:extension:enterprise:2.0:User"));

        assertNotNull(result.getMeta());
        assertEquals("User", result.getMeta().getResourceType());
        assertEquals(user.getCreationDate(), result.getMeta().getCreated());
        assertEquals(user.getLastChangeDate(), result.getMeta().getLastModified());
        assertEquals(location, result.getMeta().getLocation());

        assertEquals(user.getUsername(), result.getUserName());
        assertEquals(!user.isSuspended(), result.getActive());

        assertNotNull(result.getName());
        assertEquals("Mario", result.getName().getGivenName());
        assertEquals("Rossi", result.getName().getFamilyName());

        assertEquals("Mario Rossi", result.getDisplayName());

        assertNotNull(result.getEmails());
        assertEquals(1, result.getEmails().size());
        assertEquals("mario.rossi@example.test", result.getEmails().get(0).getValue());

        assertNotNull(result.getGroups());
        assertEquals(1, result.getGroups().size());

        assertEquals(
                user.getMemberships().get(0).getGroupKey(),
                result.getGroups().get(0).getValue());
        assertEquals(
                user.getMemberships().get(0).getGroupName(),
                result.getGroups().get(0).getDisplay());
        assertEquals(
                "https://example.test/scim/v2/Groups/"
                        + user.getMemberships().get(0).getGroupKey(),
                result.getGroups().get(0).getRef());

        assertNotNull(result.getRoles());
        assertEquals(1, result.getRoles().size());
        assertEquals(user.getRoles().get(0), result.getRoles().get(0).getValue());

        assertNotNull(result.getEnterpriseInfo());
        assertNotNull(result.getEnterpriseInfo().getManager());

        final var resultManager = result.getEnterpriseInfo().getManager();
        assertEquals(managerUser.getKey(), resultManager.getValue());
        assertEquals(
                managerUser.getPlainAttr("managerDisplayName").orElseThrow().getValues().getFirst(),
                resultManager.getDisplayName());

        verify(userLogic).read(managerUser.getKey());

        assertNotNull(result.getExtensionInfo());
        assertNotNull(result.getExtensionInfo().getAttributes());

        final var extensionInfo = result.getExtensionInfo();
        assertEquals(
                user.getPlainAttr("jobLevel").orElseThrow().getValues().getFirst(),
                extensionInfo.getAttributes().get("employeeLevel"));
        assertEquals(
                user.getPlainAttr("badge").orElseThrow().getValues().getFirst(),
                extensionInfo.getAttributes().get("badgeNumber"));
    }

    @Test
    public void toUserTOInvalidLocationTest() throws IOException {
        final UserTO user = SCIMDataBinderFactory.createUserTO(
                SCIMDataBinderFactory.createPlainUserTO());

        final String location = "NotURLStringFormat";
        final List<String> excludedAttributes = List.of(
                "employeeNumber",
                "costCenter",
                "organization",
                "division",
                "department",
                "manager",
                "employeeLevel",
                "badgeNumber");

        final SCIMUser result = scimDataBinder.toSCIMUser(
                user,
                location,
                List.of(),
                excludedAttributes);

        log("location: " + location);

        assertNotNull(result);

        assertEquals(user.getKey(), result.getId());

        assertNotNull(result.getSchemas());
        assertTrue(result.getSchemas().contains("urn:ietf:params:scim:schemas:core:2.0:User"));
        assertTrue(result.getSchemas().contains(
                "urn:ietf:params:scim:schemas:extension:enterprise:2.0:User"));

        assertNotNull(result.getMeta());
        assertEquals("User", result.getMeta().getResourceType());
        assertEquals(user.getCreationDate(), result.getMeta().getCreated());
        assertEquals(user.getLastChangeDate(), result.getMeta().getLastModified());
        assertEquals(location, result.getMeta().getLocation());

        assertEquals(user.getUsername(), result.getUserName());
        assertEquals(!user.isSuspended(), result.getActive());

        assertNotNull(result.getName());
        assertEquals("Mario", result.getName().getGivenName());
        assertEquals("Rossi", result.getName().getFamilyName());

        assertEquals("Mario Rossi", result.getDisplayName());

        assertNotNull(result.getEmails());
        assertEquals(1, result.getEmails().size());
        assertEquals("mario.rossi@example.test", result.getEmails().get(0).getValue());

        assertNotNull(result.getGroups());
        assertEquals(1, result.getGroups().size());

        assertEquals(
                user.getMemberships().get(0).getGroupKey(),
                result.getGroups().get(0).getValue());
        assertEquals(
                user.getMemberships().get(0).getGroupName(),
                result.getGroups().get(0).getDisplay());

        assertNotNull(result.getRoles());
        assertEquals(1, result.getRoles().size());
        assertEquals(user.getRoles().get(0), result.getRoles().get(0).getValue());

        assertNull(result.getEnterpriseInfo());
        assertNull(result.getExtensionInfo());
    }

    @Test
    public void toUserTONullLocationTest() throws IOException {
        final UserTO user = SCIMDataBinderFactory.createUserTO(
                SCIMDataBinderFactory.createPlainUserTO());

        final String location = null;
        final List<String> attributes = List.of(
                "userName",
                "displayName",
                "userType",
                "not_existing_attribute");

        final SCIMUser result = scimDataBinder.toSCIMUser(
                user,
                location,
                attributes,
                List.of());

        log("location: " + location);

        assertNotNull(result);

        assertEquals(user.getKey(), result.getId());

        assertNotNull(result.getSchemas());
        assertTrue(result.getSchemas().contains("urn:ietf:params:scim:schemas:core:2.0:User"));
        assertTrue(result.getSchemas().contains(
                "urn:ietf:params:scim:schemas:extension:enterprise:2.0:User"));

        assertNotNull(result.getMeta());
        assertEquals("User", result.getMeta().getResourceType());
        assertEquals(user.getCreationDate(), result.getMeta().getCreated());
        assertEquals(user.getLastChangeDate(), result.getMeta().getLastModified());
        assertEquals(location, result.getMeta().getLocation());
        assertEquals(!user.isSuspended(), result.getActive());

        assertEquals(user.getUsername(), result.getUserName());
        assertEquals("Mario Rossi", result.getDisplayName());
        assertEquals("Employee", result.getUserType());

        assertNull(result.getPassword());
        assertNull(result.getName());
        assertNull(result.getNickName());
        assertNull(result.getTitle());
        assertNull(result.getTimezone());
        assertNull(result.getPreferredLanguage());

        assertEquals(0, result.getEmails().size());
        assertEquals(0, result.getGroups().size());
        assertEquals(0, result.getAddresses().size());
    }

    @Test
    public void toUserTOOverlappingAttributesTest() throws IOException {
        final UserTO user = SCIMDataBinderFactory.createUserTO(
                SCIMDataBinderFactory.createPlainUserTO());

        final String location =
                "https://example.test/scim/v2/Users/" + user.getKey() + "123-test";

        final List<String> attributes = List.of("employeeLevel", "badgeNumber");
        final List<String> excludedAttributes = List.of(
                "employeeNumber",
                "costCenter",
                "organization",
                "division",
                "department",
                "manager",
                "employeeLevel",
                "badgeNumber");

        final SCIMUser result = scimDataBinder.toSCIMUser(
                user,
                location,
                attributes,
                excludedAttributes);

        log("location: " + location);

        assertNotNull(result);

        assertEquals(user.getKey(), result.getId());

        assertNotNull(result.getSchemas());
        assertTrue(result.getSchemas().contains("urn:ietf:params:scim:schemas:core:2.0:User"));
        assertTrue(result.getSchemas().contains(
                "urn:ietf:params:scim:schemas:extension:enterprise:2.0:User"));

        assertNotNull(result.getMeta());
        assertEquals("User", result.getMeta().getResourceType());
        assertEquals(user.getCreationDate(), result.getMeta().getCreated());
        assertEquals(user.getLastChangeDate(), result.getMeta().getLastModified());
        assertEquals(location, result.getMeta().getLocation());

        assertNull(result.getUserName());
        assertEquals(!user.isSuspended(), result.getActive());
        assertNull(result.getExternalId());

        assertNull(result.getName());
        assertNull(result.getDisplayName());

        assertTrue(result.getEmails().isEmpty());
        assertTrue(result.getGroups().isEmpty());
        assertTrue(result.getRoles().isEmpty());

        assertNull(result.getEnterpriseInfo());
        assertNull(result.getExtensionInfo());
    }

    @Test
    public void toSCIMUserEmptyUserTOTest() throws IOException {
        final UserTO user = new UserTO();
        final String location = "test-location";
        final List<String> attributes = List.of("externalId");

        final SCIMUser result = scimDataBinder.toSCIMUser(
                user,
                location,
                attributes,
                List.of());

        log("location: " + location);

        assertNotNull(result);

        assertNull(result.getExternalId());
        assertNull(result.getUserName());
        assertNull(result.getName());
        assertNull(result.getDisplayName());
    }

    @Test
    public void toSCIMUserNullUserTOTest() {
        final UserTO user = null;
        final String location = null;

        assertThrows(NullPointerException.class,
                () -> scimDataBinder.toSCIMUser(user, location, List.of(), List.of()));
    }

    /*
     * Tests for toUserTO()
     */

    @Test
    public void toUserTOValideSCIMUserTest() {
        final SCIMUser scimUser = new SCIMUser(
                "123e4567-e89b-12d3-a456-426614174000",
                List.of(
                        "urn:ietf:params:scim:schemas:core:2.0:User",
                        "urn:ietf:params:scim:schemas:extension:enterprise:2.0:User"),
                null,
                "mario.rossi",
                Boolean.TRUE);

        final SCIMUser user = SCIMDataBinderFactory.createSCIMUser(scimUser);
        final boolean checkSchemas = false;

        final UserTO result = scimDataBinder.toUserTO(user, checkSchemas);

        assertNotNull(result);

        assertEquals(user.getUserName(), result.getUsername());
        assertEquals(user.getPassword(), result.getPassword());
        assertEquals(user.getId(), result.getKey());

        assertNotNull(result.getRoles());
        assertEquals(1, result.getRoles().size());
        assertEquals("Developer", result.getRoles().getFirst());

        assertNotNull(result.getMemberships());
        assertEquals(1, result.getMemberships().size());
        assertEquals(
                "123e4567-e89b-12d3-a456-426614174001",
                result.getMemberships().getFirst().getGroupKey());

        final Map<String, Attr> attrs = new HashMap<>();
        attrs.putAll(EntityTOUtils.buildAttrMap(result.getPlainAttrs()));

        assertEquals(
                user.getExternalId(),
                attrs.get("externalId").getValues().getFirst());
        assertEquals(
                user.getDisplayName(),
                attrs.get("displayName").getValues().getFirst());
        assertEquals(
                user.getNickName(),
                attrs.get("nickName").getValues().getFirst());
        assertEquals(
                user.getProfileUrl(),
                attrs.get("profileUrl").getValues().getFirst());
        assertEquals(
                user.getTitle(),
                attrs.get("title").getValues().getFirst());
        assertEquals(
                user.getUserType(),
                attrs.get("userType").getValues().getFirst());
        assertEquals(
                user.getPreferredLanguage(),
                attrs.get("preferredLanguage").getValues().getFirst());
        assertEquals(
                user.getLocale(),
                attrs.get("locale").getValues().getFirst());
        assertEquals(
                user.getTimezone(),
                attrs.get("timezone").getValues().getFirst());

        assertEquals(
                user.getEmails().getFirst().getValue(),
                attrs.get("email").getValues().getFirst());
        assertEquals(
                user.getPhoneNumbers().getFirst().getValue(),
                attrs.get("phoneNumber").getValues().getFirst());
        assertEquals(
                user.getIms().getFirst().getValue(),
                attrs.get("im").getValues().getFirst());
        assertEquals(
                user.getPhotos().getFirst().getValue(),
                attrs.get("photo").getValues().getFirst());
        assertEquals(
                user.getAddresses().getFirst().getFormatted(),
                attrs.get("addressFormatted").getValues().getFirst());
        assertEquals(
                user.getAddresses().getFirst().getStreetAddress(),
                attrs.get("streetAddress").getValues().getFirst());
        assertEquals(
                user.getAddresses().getFirst().getLocality(),
                attrs.get("locality").getValues().getFirst());
        assertEquals(
                user.getAddresses().getFirst().getRegion(),
                attrs.get("region").getValues().getFirst());
        assertEquals(
                user.getAddresses().getFirst().getPostalCode(),
                attrs.get("postalCode").getValues().getFirst());
        assertEquals(
                user.getAddresses().getFirst().getCountry(),
                attrs.get("country").getValues().getFirst());

        assertEquals(
                user.getName().getFamilyName(),
                attrs.get("familyName").getValues().getFirst());
        assertEquals(
                user.getName().getFormatted(),
                attrs.get("formattedName").getValues().getFirst());
        assertEquals(
                user.getName().getGivenName(),
                attrs.get("givenName").getValues().getFirst());
        assertEquals(
                user.getName().getHonorificPrefix(),
                attrs.get("honorificPrefix").getValues().getFirst());
        assertEquals(
                user.getName().getHonorificSuffix(),
                attrs.get("honorificSuffix").getValues().getFirst());
        assertEquals(
                user.getName().getMiddleName(),
                attrs.get("middleName").getValues().getFirst());

        assertEquals(
                user.getEnterpriseInfo().getManager().getValue(),
                attrs.get("managerId").getValues().getFirst());
        assertEquals(
                user.getEnterpriseInfo().getEmployeeNumber(),
                attrs.get("employeeNumber").getValues().getFirst());
        assertEquals(
                user.getEnterpriseInfo().getCostCenter(),
                attrs.get("costCenter").getValues().getFirst());
        assertEquals(
                user.getEnterpriseInfo().getOrganization(),
                attrs.get("organization").getValues().getFirst());
        assertEquals(
                user.getEnterpriseInfo().getDivision(),
                attrs.get("division").getValues().getFirst());
        assertEquals(
                user.getEnterpriseInfo().getDepartment(),
                attrs.get("department").getValues().getFirst());

        assertEquals(
                user.getExtensionInfo().getAttributes().get("employeeLevel"),
                attrs.get("jobLevel").getValues().getFirst());
        assertEquals(
                user.getExtensionInfo().getAttributes().get("badgeNumber"),
                attrs.get("badge").getValues().getFirst());
    }

    @Test
    public void toUserTOInvalidSchemaTest() {
        final SCIMUser scimUser = new SCIMUser(
                "123e4567-e89b-12d3-a456-426614174000",
                List.of("not-existing-schemas"),
                null,
                "mario.rossi",
                Boolean.TRUE);

        final SCIMUser user = SCIMDataBinderFactory.createSCIMUser(scimUser);
        final boolean checkSchemas = true;

        assertThrows(BadRequestException.class,
                () -> scimDataBinder.toUserTO(user, checkSchemas));
    }

    @Test
    public void toUserTONullSCIMUserTest() {
        final SCIMUser user = null;
        final boolean checkSchemas = true;

        assertThrows(NullPointerException.class,
                () -> scimDataBinder.toUserTO(user, checkSchemas));
    }
}