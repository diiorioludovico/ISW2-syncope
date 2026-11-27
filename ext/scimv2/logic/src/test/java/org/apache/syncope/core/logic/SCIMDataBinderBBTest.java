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

import java.beans.Transient;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.OffsetDateTime;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInfo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

import org.apache.syncope.core.logic.SCIMDataBinder;
import org.apache.syncope.core.logic.scim.SCIMConfManager;

import org.apache.syncope.core.spring.security.AuthDataAccessor;
import org.apache.syncope.core.persistence.api.dao.GroupDAO;
import org.apache.syncope.core.provisioning.api.jexl.JexlTools;

import org.apache.syncope.common.lib.Attr;
import org.apache.syncope.common.lib.scim.SCIMConf;
import org.apache.syncope.common.lib.scim.SCIMUserConf;
import org.apache.syncope.common.lib.scim.SCIMEnterpriseUserConf;
import org.apache.syncope.common.lib.scim.SCIMManagerConf;
import org.apache.syncope.common.lib.scim.SCIMExtensionAnyConf;
import org.apache.syncope.common.lib.scim.SCIMItem;
import org.apache.syncope.common.lib.scim.SCIMComplexConf;
import org.apache.syncope.common.lib.scim.types.AddressCanonicalType;
import org.apache.syncope.common.lib.scim.types.EmailCanonicalType;
import org.apache.syncope.common.lib.scim.types.IMCanonicalType;
import org.apache.syncope.common.lib.scim.types.PhoneNumberCanonicalType;
import org.apache.syncope.common.lib.scim.types.PhotoCanonicalType;
import org.apache.syncope.common.lib.scim.SCIMUserAddressConf;
import org.apache.syncope.common.lib.scim.SCIMUserNameConf;

import org.apache.syncope.common.lib.to.LinkedAccountTO;
import org.apache.syncope.common.lib.to.MembershipTO;
import org.apache.syncope.common.lib.to.RelationshipTO;
import org.apache.syncope.common.lib.to.UserTO;

import org.apache.syncope.ext.scimv2.api.data.SCIMAnyObject;
import org.apache.syncope.ext.scimv2.api.data.SCIMUser;
import org.apache.syncope.ext.scimv2.api.data.SCIMEnterpriseInfo;
import org.apache.syncope.ext.scimv2.api.data.SCIMUserManager;
import org.apache.syncope.ext.scimv2.api.data.SCIMExtensionInfo;
import org.apache.syncope.ext.scimv2.api.data.SCIMComplexValue;
import org.apache.syncope.ext.scimv2.api.data.SCIMUserName;
import org.apache.syncope.ext.scimv2.api.data.SCIMUserAddress;
import org.apache.syncope.ext.scimv2.api.data.Value;
import org.apache.syncope.ext.scimv2.api.BadRequestException;
import org.apache.syncope.ext.scimv2.api.data.Group;

import org.apache.syncope.common.lib.EntityTOUtils;
import java.util.HashMap;
import java.util.Map;

public class SCIMDataBinderBBTest {

    private SCIMDataBinder scimDataBinder;

    private UserTO user;
    private SCIMEnterpriseUserConf enterpriseUserConf;
    private SCIMConf conf;

    private UserTO managerUser;

    private SCIMConfManager confManager;
    private UserLogicOp userLogic;
    private AuthDataAccessor authDataAccessor;
    private GroupDAO groupDAO;
    private JexlTools jexlTools;

    private static BufferedWriter logWriter;

    private final String managerId = "00000000-0000-4000-8000-000000000003";
    private final String managerDisplayName = "Giuseppe Conte";


    private static void log(String message) throws IOException {
        logWriter.write(message);
        logWriter.newLine();
        logWriter.flush();
    }

    @BeforeAll
    public static void setUp() throws IOException {
        Path logFile = Paths.get("target","test-logs","SCIMDataBinder.log");
        Files.createDirectories(logFile.getParent());
        logWriter = Files.newBufferedWriter(
                logFile,
                StandardCharsets.UTF_8,
                StandardOpenOption.CREATE,
                StandardOpenOption.TRUNCATE_EXISTING,
                StandardOpenOption.WRITE
        );
        log("File di log: " + logFile.toAbsolutePath());
    }

    @AfterAll
    public static void closeLog() throws IOException {
        if (logWriter != null) {
            logWriter.close();
        }
    }

    @BeforeEach
    public void buildContext() throws IOException {
        confManager = mock(SCIMConfManager.class);
        userLogic = mock(UserLogicOp.class);
        authDataAccessor = mock(AuthDataAccessor.class);
        groupDAO = mock(GroupDAO.class);
        jexlTools = mock(JexlTools.class);

        scimDataBinder = new SCIMDataBinder(confManager, userLogic, authDataAccessor, groupDAO, jexlTools);

        user = createUserTO();
        enterpriseUserConf = createSCIMEnterpriseUserConf();
        conf = createSCIMConf(enterpriseUserConf);


        managerUser = new UserTO();
        managerUser.setKey(managerId);
        managerUser.getPlainAttrs().add(createAttr("managerDisplayName", managerDisplayName));

        when(userLogic.read(managerId)).thenReturn(managerUser);
        when(confManager.get()).thenReturn(conf);
    }

    @BeforeEach
    public void logTestName(TestInfo testInfo) throws IOException {
        log("");
        log("==================================================");
        log("TEST: " + testInfo.getDisplayName());
        log("==================================================");
    }

    private Attr createAttr(final String schema, final String value) {
        final Attr attr = new Attr();
        attr.setSchema(schema);
        attr.getValues().add(value);
        return attr;
    }

    private SCIMItem createSCIMItem(final String intAttrName, final String extAttrName) {

        final SCIMItem item = new SCIMItem();

        item.setIntAttrName(intAttrName);
        item.setExtAttrName(extAttrName);

        return item;
    }

    private <E extends Enum<E>> SCIMComplexConf<E> createComplexConf(final String valueAttr, final String displayAttr, final E type, final boolean primary) {

        final SCIMComplexConf<E> conf = new SCIMComplexConf<>();
        conf.setValue(valueAttr);
        conf.setDisplay(displayAttr);
        conf.setType(type);
        conf.setPrimary(primary);

        return conf;
    }

    private UserTO createUserTO() {
        final UserTO user = new UserTO();

        // Campi diretti usati da toSCIMUser()
        user.setKey("00000000-0000-4000-8000-000000000001");
        user.setUsername("mario.rossi");
        user.setSuspended(false);

        user.setCreationDate(OffsetDateTime.parse("2025-01-10T08:00:00Z"));
        user.setLastChangeDate(OffsetDateTime.parse("2025-02-10T10:00:00Z"));
        //user.setETagValue("W/\"2025-02-10T10:00:00Z\""); non esiste il metodo per fare set ma solo il get, poichè viene costruito usando diversi campi

        // Attributi standard SCIM User
        user.getPlainAttrs().add(createAttr("externalId", "EMP-1024"));

        user.getPlainAttrs().add(createAttr("familyName", "Rossi"));
        user.getPlainAttrs().add(createAttr("formattedName", "Mario Rossi"));
        user.getPlainAttrs().add(createAttr("givenName", "Mario"));
        user.getPlainAttrs().add(createAttr("honorificPrefix", "Dr."));
        user.getPlainAttrs().add(createAttr("honorificSuffix", "Ph.D."));
        user.getPlainAttrs().add(createAttr("middleName", "Antonio"));

        user.getPlainAttrs().add(createAttr("displayName", "Mario Rossi"));
        user.getPlainAttrs().add(createAttr("nickName", "mario"));
        user.getPlainAttrs().add(createAttr("profileUrl", "https://example.test/mario.rossi"));
        user.getPlainAttrs().add(createAttr("title", "Software Engineer"));
        user.getPlainAttrs().add(createAttr("userType", "Employee"));
        user.getPlainAttrs().add(createAttr("preferredLanguage", "it-IT"));
        user.getPlainAttrs().add(createAttr("locale", "it-IT"));
        user.getPlainAttrs().add(createAttr("timezone", "Europe/Rome"));

        // Email
        user.getPlainAttrs().add(createAttr("email", "mario.rossi@example.test"));
        user.getPlainAttrs().add(createAttr("emailDisplay", "Work email"));

        // Phone
        user.getPlainAttrs().add(createAttr("phoneNumber", "+39 333 1234567"));
        user.getPlainAttrs().add(createAttr("phoneDisplay", "Mobile"));

        // IM
        user.getPlainAttrs().add(createAttr("im", "mario.rossi"));
        user.getPlainAttrs().add(createAttr("imDisplay", "Work chat"));

        // Photo
        user.getPlainAttrs().add(createAttr("photo", "https://example.test/photos/mario.jpg"));
        user.getPlainAttrs().add(createAttr("photoDisplay", "Profile photo"));

        // Address
        user.getPlainAttrs().add(createAttr("addressFormatted", "Via Roma 1, 20121 Milano, Italia"));
        user.getPlainAttrs().add(createAttr("streetAddress", "Via Roma 1"));
        user.getPlainAttrs().add(createAttr("locality", "Milano"));
        user.getPlainAttrs().add(createAttr("region", "Lombardia"));
        user.getPlainAttrs().add(createAttr("postalCode", "20121"));
        user.getPlainAttrs().add(createAttr("country", "Italia"));

        // X.509 certificate
        user.getPlainAttrs().add(createAttr("x509Certificate", "MIIDdzCCAl+gAwIBAgI..."));

        // Enterprise User
        user.getPlainAttrs().add(createAttr("employeeNumber", "EMP-1024"));
        user.getPlainAttrs().add(createAttr("costCenter", "CC-42"));
        user.getPlainAttrs().add(createAttr("organization", "Example S.p.A."));
        user.getPlainAttrs().add(createAttr("division", "Technology"));
        user.getPlainAttrs().add(createAttr("department", "Engineering"));
        user.getPlainAttrs().add(createAttr("managerId", managerId));
        user.getPlainAttrs().add(createAttr("managerDisplayName", managerDisplayName));

        // Attributi dell'estensione utente
        user.getPlainAttrs().add(createAttr("jobLevel", "L3"));
        user.getPlainAttrs().add(createAttr("badge", "BADGE-77"));

        // Gruppi e ruoli
        final MembershipTO membership = new MembershipTO();
        membership.setGroupKey("00000000-0000-4000-8000-000000000006");
        membership.setGroupName("developers");
        user.getMemberships().add(membership);

        user.getRoles().add("PROJECT_MANAGER");

        return user;
    }

    private SCIMUser createSCIMUser(SCIMUser scimUser) {
        scimUser.setExternalId("EMP-1024");
        scimUser.setPassword("1234");
        scimUser.setDisplayName("Mario Rossi");
        scimUser.setNickName("mario");
        scimUser.setProfileUrl("https://example.test/mario.rossi");
        scimUser.setTitle("Software Engineer");
        scimUser.setUserType("Employee");
        scimUser.setPreferredLanguage("it-IT");
        scimUser.setLocale("it-IT");
        scimUser.setTimezone("Europe/Rome");

        SCIMComplexValue workEmail = new SCIMComplexValue();
        workEmail.setValue("mario.rossi@example.com");
        workEmail.setType("work");
        workEmail.setPrimary(true);
        workEmail.setDisplay("Email aziendale");
        scimUser.getEmails().add(workEmail);

        SCIMComplexValue workPhone = new SCIMComplexValue();
        workPhone.setValue("+39 02 1234567");
        workPhone.setType("work");
        workPhone.setPrimary(true);
        workPhone.setDisplay("Telefono aziendale");
        scimUser.getPhoneNumbers().add(workPhone);

        SCIMComplexValue im = new SCIMComplexValue();
        im.setValue("mario.rossi.skype");
        im.setType("xmpp");
        im.setPrimary(true);
        im.setDisplay("Skype aziendale");
        scimUser.getIms().add(im);

        SCIMUserName name = new SCIMUserName();
        name.setFormatted("Mario Rossi");
        name.setFamilyName("Rossi");
        name.setGivenName("Mario");
        name.setMiddleName("Antonio");
        name.setHonorificPrefix("Sig.");
        name.setHonorificSuffix("Jr.");
        scimUser.setName(name);

        SCIMComplexValue profilePhoto = new SCIMComplexValue();
        profilePhoto.setValue("https://syncope.example.com/photos/mario-rossi.png");
        profilePhoto.setType("photo");
        profilePhoto.setPrimary(true);
        profilePhoto.setDisplay("Foto profilo");
        scimUser.getPhotos().add(profilePhoto);

        SCIMUserAddress workAddress = new SCIMUserAddress();
        workAddress.setFormatted("Via Roma 1, 20121 Milano, Italia");
        workAddress.setStreetAddress("Via Roma 1");
        workAddress.setLocality("Milano");
        workAddress.setRegion("Lombardia");
        workAddress.setPostalCode("20121");
        workAddress.setCountry("Italia");
        workAddress.setType("work");
        workAddress.setPrimary(true);
        scimUser.getAddresses().add(workAddress);

        Value x509Certificate = new Value("x509Certificate");
        scimUser.getX509Certificates().add(x509Certificate);

        SCIMUserManager manager = new SCIMUserManager();
        manager.setDisplayName(managerDisplayName);
        manager.setRef("Ref-String");
        manager.setValue(managerId);

        SCIMEnterpriseInfo enterpriseInfo = new SCIMEnterpriseInfo();
        enterpriseInfo.setEmployeeNumber("EMP-000123");
        enterpriseInfo.setCostCenter("CC-IT-01");
        enterpriseInfo.setOrganization("Example S.p.A.");
        enterpriseInfo.setDivision("Information Technology");
        enterpriseInfo.setDepartment("Software Engineering");
        enterpriseInfo.setManager(manager);
        scimUser.setEnterpriseInfo(enterpriseInfo);

        SCIMExtensionInfo extensionInfo = new SCIMExtensionInfo();
        extensionInfo.add("employeeLevel", "L3");
        extensionInfo.add("badgeNumber", "BADGE-77");
        scimUser.setExtensionInfo(extensionInfo);

        Group group = new Group("123e4567-e89b-12d3-a456-426614174001",
                                "https://syncope.example.com/scim/v2/Groups/123-471",
                                "Dipendenti IT",
                                null);
        scimUser.getGroups().add(group);

        Value role = new Value("Developer");
        scimUser.getRoles().add(role);

        return scimUser;
    }

    private SCIMEnterpriseUserConf createSCIMEnterpriseUserConf() {
        final SCIMEnterpriseUserConf enterpriseUserConf = new SCIMEnterpriseUserConf();

        enterpriseUserConf.setEmployeeNumber("employeeNumber");
        enterpriseUserConf.setCostCenter("costCenter");
        enterpriseUserConf.setOrganization("organization");
        enterpriseUserConf.setDivision("division");
        enterpriseUserConf.setDepartment("department");

        final SCIMManagerConf managerConf = new SCIMManagerConf();
        managerConf.setKey("managerId");
        managerConf.setDisplayName("managerDisplayName");

        enterpriseUserConf.setManager(managerConf);

        return enterpriseUserConf;
    }

    private SCIMExtensionAnyConf createSCIMExtensionAnyConf() {
        final SCIMExtensionAnyConf extensionAnyConf = new SCIMExtensionAnyConf();

        extensionAnyConf.setName("UserExtension");
        extensionAnyConf.setDescription("SCIM extension attributes for users");

        extensionAnyConf.add(createSCIMItem("employeeLevel", "jobLevel"));
        extensionAnyConf.add(createSCIMItem("badgeNumber", "badge"));

        return extensionAnyConf;
    }

    private SCIMConf createSCIMConf(final SCIMEnterpriseUserConf enterpriseUserConf) {
        final SCIMConf conf = new SCIMConf();

        final SCIMUserConf userConf = new SCIMUserConf();
        userConf.setExternalId("externalId");

        final SCIMUserNameConf nameConf = new SCIMUserNameConf();
        nameConf.setFamilyName("familyName");
        nameConf.setFormatted("formattedName");
        nameConf.setGivenName("givenName");
        nameConf.setHonorificPrefix("honorificPrefix");
        nameConf.setHonorificSuffix("honorificSuffix");
        nameConf.setMiddleName("middleName");
        userConf.setName(nameConf);

        userConf.setDisplayName("displayName");
        userConf.setNickName("nickName");
        userConf.setProfileUrl("profileUrl");
        userConf.setTitle("title");
        userConf.setUserType("userType");
        userConf.setPreferredLanguage("preferredLanguage");
        userConf.setLocale("locale");
        userConf.setTimezone("timezone");

        userConf.getEmails().add(createComplexConf("email", "emailDisplay", EmailCanonicalType.work, true));
        userConf.getPhoneNumbers().add(createComplexConf("phoneNumber", "phoneDisplay", PhoneNumberCanonicalType.work, true));
        userConf.getIms().add(createComplexConf("im", "imDisplay", IMCanonicalType.xmpp, true));
        userConf.getPhotos().add(createComplexConf("photo", "photoDisplay", PhotoCanonicalType.photo, true));

        final SCIMUserAddressConf addressConf = new SCIMUserAddressConf();
        addressConf.setFormatted("addressFormatted");
        addressConf.setStreetAddress("streetAddress");
        addressConf.setLocality("locality");
        addressConf.setRegion("region");
        addressConf.setPostalCode("postalCode");
        addressConf.setCountry("country");
        addressConf.setType(AddressCanonicalType.work);
        addressConf.setPrimary(true);
        
        userConf.getAddresses().add(addressConf);
        userConf.getX509Certificates().add("x509Certificate");

        conf.setUserConf(userConf);
        conf.setEnterpriseUserConf(enterpriseUserConf);

        final SCIMExtensionAnyConf SCIMExtensionInfoConf = createSCIMExtensionAnyConf();
        conf.setExtensionUserConf(SCIMExtensionInfoConf);

        return conf;
    }

     /* ____________________________________   
       |                                    |  
       |  test per filter2JexlExpression()  |  
       |____________________________________| */

    @Test 
    public void filter2JexlExpressionCorrectFilterTest() throws IOException {
        String filter = "title pr and userType eq \"Employee\"";
        String jexlExpression = "not(empty(title)) and userType eq \"Employee\"";

        String result = SCIMDataBinder.filter2JexlExpression(filter);
        
        log("input: " + filter);
        log("expected:" + jexlExpression);
        log("result: " + result);

        assertEquals(result, jexlExpression);
    }

    @Test
    public void filter2JexlExpressionIncorrectFilterTest() throws IOException {
        String filter = "bho in bal";
        String jexlExpression = "bho in bal";

        String result = SCIMDataBinder.filter2JexlExpression(filter);

        log("input: " + filter);
        log("expected:" + jexlExpression);
        log("result: " + result);

        assertEquals(result, jexlExpression);
    }

    @Test
    public void filter2JexlExpressionNullFilterTest() throws IOException {
        String filter = null;

        assertThrows(NullPointerException.class, () -> SCIMDataBinder.filter2JexlExpression(null));
    }

    /*  ____________________________________
       |                                    |
       |        test per toSCIMUser()       |
       |____________________________________| */
    
    @Test
    public void toSCIMUserValidUserTOTest() {
        final String location = "https://example.test/scim/v2/Users/" + user.getKey();
        
        SCIMUser result = scimDataBinder.toSCIMUser(user, location, List.of(), List.of());

        // L'oggetto SCIMUser deve essere stato creato
        assertNotNull(result);

        // Identificativo dell'utente Syncope
        assertEquals(user.getKey(), result.getId());

        // Schemi SCIM
        assertNotNull(result.getSchemas());
        assertTrue(result.getSchemas().contains("urn:ietf:params:scim:schemas:core:2.0:User"));
        assertTrue(result.getSchemas().contains("urn:ietf:params:scim:schemas:extension:enterprise:2.0:User"));

        // Metadati SCIM
        assertNotNull(result.getMeta());
        assertEquals("User", result.getMeta().getResourceType());
        assertEquals(user.getCreationDate(), result.getMeta().getCreated());
        
        assertEquals(user.getLastChangeDate(), result.getMeta().getLastModified());
        assertEquals(location, result.getMeta().getLocation());

        
        // Campi principali dell'utente
        assertEquals(user.getUsername(), result.getUserName());
        assertEquals(!user.isSuspended(), result.getActive());

        // Nome SCIM costruito dagli attributi Syncope
        assertNotNull(result.getName());
        assertEquals("Mario", result.getName().getGivenName());
        assertEquals("Rossi", result.getName().getFamilyName());

        // Attributo derivato fullname -> displayName
        assertEquals("Mario Rossi", result.getDisplayName());

        // Email SCIM costruita dall'attributo Syncope email
        assertNotNull(result.getEmails());
        assertEquals(1, result.getEmails().size());
        assertEquals("mario.rossi@example.test", result.getEmails().get(0).getValue());

        // Membership -> gruppo SCIM
        assertNotNull(result.getGroups());
        assertEquals(1, result.getGroups().size());

        assertEquals(user.getMemberships().get(0).getGroupKey(), result.getGroups().get(0).getValue());

        assertEquals(user.getMemberships().get(0).getGroupName(), result.getGroups().get(0).getDisplay());

        assertEquals(
                "https://example.test/scim/v2/Groups/"
                        + user.getMemberships().get(0).getGroupKey(),
                result.getGroups().get(0).getRef());

        // Ruoli Syncope -> ruoli SCIM
        assertNotNull(result.getRoles());
        assertEquals(1, result.getRoles().size());
        assertEquals(user.getRoles().get(0), result.getRoles().get(0).getValue());

        //User Enterprise assert
        assertNotNull(result.getEnterpriseInfo());
        assertNotNull(result.getEnterpriseInfo().getManager());

        final SCIMUserManager resultManager = result.getEnterpriseInfo().getManager();
        assertEquals(managerUser.getKey(), resultManager.getValue());
        assertEquals(managerUser.getPlainAttr("managerDisplayName").orElseThrow().getValues().getFirst(), resultManager.getDisplayName());

        verify(userLogic).read(managerUser.getKey());

        // SCIMExtensionInfo
        assertNotNull(result.getExtensionInfo());
        assertNotNull(result.getExtensionInfo().getAttributes());

        final SCIMExtensionInfo extensionInfo = result.getExtensionInfo();
        assertEquals(user.getPlainAttr("jobLevel").orElseThrow().getValues().getFirst(), extensionInfo.getAttributes().get("employeeLevel"));
        assertEquals(user.getPlainAttr("badge").orElseThrow().getValues().getFirst(), extensionInfo.getAttributes().get("badgeNumber"));
    }

    @Test
    public void toUserTOInvalidLocationTest() {
        final String location = "NotURLStringFormat";
        final List<String> excludedAttributes = List.of("employeeNumber", "costCenter", "organization", 
                                                        "division", "department", "manager", "employeeLevel", "badgeNumber");

        final SCIMUser result = scimDataBinder.toSCIMUser(user, location, List.of(), excludedAttributes);

        // L'oggetto SCIMUser deve essere stato creato
        assertNotNull(result);

        // Identificativo dell'utente Syncope
        assertEquals(user.getKey(), result.getId());

        // Schemi SCIM
        assertNotNull(result.getSchemas());
        assertTrue(result.getSchemas().contains("urn:ietf:params:scim:schemas:core:2.0:User"));
        assertTrue(result.getSchemas().contains("urn:ietf:params:scim:schemas:extension:enterprise:2.0:User"));

        // Metadati SCIM
        assertNotNull(result.getMeta());
        assertEquals("User", result.getMeta().getResourceType());
        assertEquals(user.getCreationDate(), result.getMeta().getCreated());
        
        assertEquals(user.getLastChangeDate(), result.getMeta().getLastModified());
        //assertEquals(user.getETagValue(), result.getMeta().getVersion());
        assertEquals(location, result.getMeta().getLocation());

        
        // Campi principali dell'utente
        assertEquals(user.getUsername(), result.getUserName());
        assertEquals(!user.isSuspended(), result.getActive());

        // Nome SCIM costruito dagli attributi Syncope
        assertNotNull(result.getName());
        assertEquals("Mario", result.getName().getGivenName());
        assertEquals("Rossi", result.getName().getFamilyName());

        // Attributo derivato fullname -> displayName
        assertEquals("Mario Rossi", result.getDisplayName());

        // Email SCIM costruita dall'attributo Syncope email
        assertNotNull(result.getEmails());
        assertEquals(1, result.getEmails().size());
        assertEquals("mario.rossi@example.test", result.getEmails().get(0).getValue());

        // Membership -> gruppo SCIM
        assertNotNull(result.getGroups());
        assertEquals(1, result.getGroups().size());

        assertEquals(
                user.getMemberships().get(0).getGroupKey(),
                result.getGroups().get(0).getValue());

        assertEquals(
                user.getMemberships().get(0).getGroupName(),
                result.getGroups().get(0).getDisplay());

        // Ruoli Syncope -> ruoli SCIM
        assertNotNull(result.getRoles());
        assertEquals(1, result.getRoles().size());
        assertEquals(user.getRoles().get(0), result.getRoles().get(0).getValue());

        // controlliamo che i valori Enterprise ed ExtensionInfo non sono stati presi
        assertNull(result.getEnterpriseInfo());
        assertNull(result.getExtensionInfo());
    }

    @Test
    public void toUserTONullLocationTest() {
        final String location = null;
        final List<String> attributes = List.of("userName", "displayName", "userType", "not_existing_attribute");

        final SCIMUser result = scimDataBinder.toSCIMUser(user, location, attributes, List.of());

        // L'oggetto SCIMUser deve essere stato creato
        assertNotNull(result);

        // Elementi del costruttore SCIMUser
        assertEquals(user.getKey(), result.getId());
        assertNotNull(result.getSchemas());
        assertTrue(result.getSchemas().contains("urn:ietf:params:scim:schemas:core:2.0:User"));
        assertTrue(result.getSchemas().contains("urn:ietf:params:scim:schemas:extension:enterprise:2.0:User"));
        assertNotNull(result.getMeta());
        assertEquals("User", result.getMeta().getResourceType());
        assertEquals(user.getCreationDate(), result.getMeta().getCreated());
        assertEquals(user.getLastChangeDate(), result.getMeta().getLastModified());
        assertEquals(location, result.getMeta().getLocation());
        assertEquals(!user.isSuspended(), result.getActive());
        
        // Campi impostati poichè presenti dentro attributes
        assertEquals(user.getUsername(), result.getUserName());
        assertEquals("Mario Rossi", result.getDisplayName());
        assertEquals("Employee", result.getUserType());        

        // Campi di SCIMUser che dovrebbero essere nulli, poiché non presenti dentro attributes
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
    public void toUserTOOverlappingAttributesTest() {
        final String location = "https://example.test/scim/v2/Users/" + user.getKey() + "123-test";

        // i valori che sono in entrambe le liste sono quelli associati a SCIMExtensionInfo, per cui quando faremo gli assert
        // bisognerà controllare che sono stati esclusi dallo SCIMUser sia quelli SCIMEnterpriseInfo (che si trovano sono dentro
        // excluededAttributes) che quelli di SCIMExtensionInfo (che si trovano in entrambe le liste e quindi devono essere ignorati)
        final List<String> attributes = List.of("employeeLevel", "badgeNumber");
        final List<String> excludedAttributes = List.of("employeeNumber", "costCenter", "organization", 
                                                        "division", "department", "manager", "employeeLevel", "badgeNumber");

        
        final SCIMUser result = scimDataBinder.toSCIMUser(user, location, attributes, excludedAttributes);

        // L'oggetto SCIMUser deve essere stato creato
        assertNotNull(result);

        // Identificativo dell'utente Syncope
        assertEquals(user.getKey(), result.getId());

        // Schemi SCIM
        assertNotNull(result.getSchemas());
        assertTrue(result.getSchemas().contains("urn:ietf:params:scim:schemas:core:2.0:User"));
        assertTrue(result.getSchemas().contains("urn:ietf:params:scim:schemas:extension:enterprise:2.0:User"));

        // Metadati SCIM
        assertNotNull(result.getMeta());
        assertEquals("User", result.getMeta().getResourceType());
        assertEquals(user.getCreationDate(), result.getMeta().getCreated());
        
        assertEquals(user.getLastChangeDate(), result.getMeta().getLastModified());
        //assertEquals(user.getETagValue(), result.getMeta().getVersion());
        assertEquals(location, result.getMeta().getLocation());

        
        // Campi principali dell'utente
        assertNull(result.getUserName());
        assertEquals(!user.isSuspended(), result.getActive());
        assertNull(result.getExternalId());

        assertNull(result.getName());
        assertNull(result.getDisplayName());

        assertTrue(result.getEmails().isEmpty());
        assertTrue(result.getGroups().isEmpty());
        assertTrue(result.getRoles().isEmpty());
        

        // controlliamo che i valori Enterprise ed ExtensionInfo non sono stati presi
        assertNull(result.getEnterpriseInfo());
        assertNull(result.getExtensionInfo());
    }

    @Test
    public void toSCIMUserEmptyUserTOTest() {
        final UserTO userTO = new UserTO();
        final String location = "test-location";
        final List<String> attributes = List.of("externalId");

        final SCIMUser result = scimDataBinder.toSCIMUser(userTO, location, attributes, List.of());   

        assertNull(result.getExternalId());
        assertNull(result.getUserName());
        assertNull(result.getName());
        assertNull(result.getDisplayName());

    }

    @Test
    public void toSCIMUserNullUserTOTest() {
        final UserTO userTO = null;
        final String location = null;

        assertThrows(NullPointerException.class,
            () -> scimDataBinder.toSCIMUser(userTO, location, List.of(), List.of()));
    }

    /*  ____________________________________
       |                                    |
       |         test per toUserTO()        |
       |____________________________________| */

    @Test
    public void toUserTOValideSCIMUserTest() {
        SCIMUser scimUser = new SCIMUser(
                "123e4567-e89b-12d3-a456-426614174000",
                List.of("urn:ietf:params:scim:schemas:core:2.0:User", "urn:ietf:params:scim:schemas:extension:enterprise:2.0:User"),
                null,
                "mario.rossi",
                Boolean.TRUE);

        final SCIMUser user = createSCIMUser(scimUser);
        final boolean checkSchemas = false;

        final UserTO result = scimDataBinder.toUserTO(user, checkSchemas);

        
        
        assertNotNull(result);

        // verifichiamo se tutti i campi di UserTO sono stati compilati
        assertEquals(user.getUserName(), result.getUsername());
        assertEquals(user.getPassword(), result.getPassword());
        assertEquals(user.getId(), result.getKey());

        assertNotNull(result.getRoles());
        assertEquals(1, result.getRoles().size());
        assertEquals("Developer", result.getRoles().getFirst());

        assertNotNull(result.getMemberships());
        assertEquals(1, result.getMemberships().size());
        assertEquals("123e4567-e89b-12d3-a456-426614174001", result.getMemberships().getFirst().getGroupKey());

        Map<String, Attr> attrs = new HashMap<>();
        attrs.putAll(EntityTOUtils.buildAttrMap(result.getPlainAttrs()));

        // check per valori base di SCIMUser
        assertEquals(user.getExternalId(), attrs.get("externalId").getValues().getFirst());
        assertEquals(user.getDisplayName(), attrs.get("displayName").getValues().getFirst());
        assertEquals(user.getNickName(), attrs.get("nickName").getValues().getFirst());
        assertEquals(user.getProfileUrl(), attrs.get("profileUrl").getValues().getFirst());
        assertEquals(user.getTitle(), attrs.get("title").getValues().getFirst());
        assertEquals(user.getUserType(), attrs.get("userType").getValues().getFirst());
        assertEquals(user.getPreferredLanguage(), attrs.get("preferredLanguage").getValues().getFirst());
        assertEquals(user.getLocale(), attrs.get("locale").getValues().getFirst());
        assertEquals(user.getTimezone(), attrs.get("timezone").getValues().getFirst());

        // check per le liste
        assertEquals(user.getEmails().getFirst().getValue(), attrs.get("email").getValues().getFirst());
        assertEquals(user.getPhoneNumbers().getFirst().getValue(), attrs.get("phoneNumber").getValues().getFirst());
        assertEquals(user.getIms().getFirst().getValue(), attrs.get("im").getValues().getFirst());
        assertEquals(user.getPhotos().getFirst().getValue(), attrs.get("photo").getValues().getFirst());
        assertEquals(user.getAddresses().getFirst().getFormatted(), attrs.get("addressFormatted").getValues().getFirst());
        assertEquals(user.getAddresses().getFirst().getStreetAddress(), attrs.get("streetAddress").getValues().getFirst());
        assertEquals(user.getAddresses().getFirst().getLocality(), attrs.get("locality").getValues().getFirst());
        assertEquals(user.getAddresses().getFirst().getRegion(), attrs.get("region").getValues().getFirst());
        assertEquals(user.getAddresses().getFirst().getPostalCode(), attrs.get("postalCode").getValues().getFirst());
        assertEquals(user.getAddresses().getFirst().getCountry(), attrs.get("country").getValues().getFirst());

        // check per il name
        assertEquals(user.getName().getFamilyName(), attrs.get("familyName").getValues().getFirst());
        assertEquals(user.getName().getFormatted(), attrs.get("formattedName").getValues().getFirst());
        assertEquals(user.getName().getGivenName(), attrs.get("givenName").getValues().getFirst());
        assertEquals(user.getName().getHonorificPrefix(), attrs.get("honorificPrefix").getValues().getFirst());
        assertEquals(user.getName().getHonorificSuffix(), attrs.get("honorificSuffix").getValues().getFirst());
        assertEquals(user.getName().getMiddleName(), attrs.get("middleName").getValues().getFirst());

        assertEquals(user.getEnterpriseInfo().getManager().getValue(), attrs.get("managerId").getValues().getFirst());
        assertEquals(user.getEnterpriseInfo().getEmployeeNumber(), attrs.get("employeeNumber").getValues().getFirst());
        assertEquals(user.getEnterpriseInfo().getCostCenter(), attrs.get("costCenter").getValues().getFirst());
        assertEquals(user.getEnterpriseInfo().getOrganization(), attrs.get("organization").getValues().getFirst());
        assertEquals(user.getEnterpriseInfo().getDivision(), attrs.get("division").getValues().getFirst());
        assertEquals(user.getEnterpriseInfo().getDepartment(), attrs.get("department").getValues().getFirst());

        assertEquals(user.getExtensionInfo().getAttributes().get("employeeLevel"), attrs.get("jobLevel").getValues().getFirst());
        assertEquals(user.getExtensionInfo().getAttributes().get("badgeNumber"), attrs.get("badge").getValues().getFirst());
    }

    @Test
    public void toUserTOInvalidSchemaTest() {
        SCIMUser scimUser = new SCIMUser(
                "123e4567-e89b-12d3-a456-426614174000",
                List.of("not-existing-schemas"),
                null,
                "mario.rossi",
                Boolean.TRUE);

        final SCIMUser user = createSCIMUser(scimUser);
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