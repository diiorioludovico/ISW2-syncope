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

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.syncope.common.lib.Attr;
import org.apache.syncope.common.lib.to.MembershipTO;
import org.apache.syncope.common.lib.to.UserTO;
import org.apache.syncope.ext.scimv2.api.data.Group;
import org.apache.syncope.ext.scimv2.api.data.Meta;
import org.apache.syncope.ext.scimv2.api.data.SCIMComplexValue;
import org.apache.syncope.ext.scimv2.api.data.SCIMEnterpriseInfo;
import org.apache.syncope.ext.scimv2.api.data.SCIMExtensionInfo;
import org.apache.syncope.ext.scimv2.api.data.SCIMUser;
import org.apache.syncope.ext.scimv2.api.data.SCIMUserAddress;
import org.apache.syncope.ext.scimv2.api.data.SCIMUserManager;
import org.apache.syncope.ext.scimv2.api.data.SCIMUserName;
import org.apache.syncope.ext.scimv2.api.data.Value;
import org.apache.syncope.ext.scimv2.api.type.Function;
import org.apache.syncope.ext.scimv2.api.type.Resource;

public final class SCIMDataBinderUserFactory {

    static final String MANAGER_ID = "00000000-0000-4000-8000-000000000003";
    static final String MANAGER_DISPLAY_NAME = "Giuseppe Conte";

    private SCIMDataBinderUserFactory() {}

    // UserTO

    private static Attr createAttr(final String schema, final String value) {
        final Attr attr = new Attr();
        attr.setSchema(schema);
        attr.getValues().add(value);

        return attr;
    }

    public static UserTO createUserTO(UserTO user) {
        user.setKey("00000000-0000-4000-8000-000000000001");
        user.setUsername("mario.rossi");
        user.setSuspended(false);
        user.setPassword("1234");
        user.setRealm("//");

        user.setCreationDate(OffsetDateTime.parse("2025-01-10T08:00:00Z"));
        user.setLastChangeDate(OffsetDateTime.parse("2025-02-10T10:00:00Z"));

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

        user.getPlainAttrs().add(createAttr("email", "mario.rossi@example.test"));
        user.getPlainAttrs().add(createAttr("emailDisplay", "Work email"));

        user.getPlainAttrs().add(createAttr("phoneNumber", "+39 333 1234567"));
        user.getPlainAttrs().add(createAttr("phoneDisplay", "Mobile"));

        user.getPlainAttrs().add(createAttr("im", "mario.rossi"));
        user.getPlainAttrs().add(createAttr("imDisplay", "Work chat"));

        user.getPlainAttrs().add(createAttr("photo", "https://example.test/photos/mario.jpg"));
        user.getPlainAttrs().add(createAttr("photoDisplay", "Profile photo"));

        user.getPlainAttrs().add(createAttr("addressFormatted", "Via Roma 1, 20121 Milano, Italia"));
        user.getPlainAttrs().add(createAttr("streetAddress", "Via Roma 1"));
        user.getPlainAttrs().add(createAttr("locality", "Milano"));
        user.getPlainAttrs().add(createAttr("region", "Lombardia"));
        user.getPlainAttrs().add(createAttr("country", "Italia"));

        user.getPlainAttrs().add(createAttr("x509Certificate", "MIIDdzCCAl+gAwIBAgI..."));

        user.getPlainAttrs().add(createAttr("employeeNumber", "EMP-1024"));
        user.getPlainAttrs().add(createAttr("costCenter", "CC-42"));
        user.getPlainAttrs().add(createAttr("organization", "Example S.p.A."));
        user.getPlainAttrs().add(createAttr("division", "Technology"));
        user.getPlainAttrs().add(createAttr("department", "Engineering"));
        user.getPlainAttrs().add(createAttr("managerId", MANAGER_ID));
        user.getPlainAttrs().add(createAttr("managerDisplayName", MANAGER_DISPLAY_NAME));

        user.getPlainAttrs().add(createAttr("jobLevel", "L3"));
        user.getPlainAttrs().add(createAttr("badge", "BADGE-77"));

        final MembershipTO membership = new MembershipTO();
        membership.setGroupKey("00000000-0000-4000-8000-000000000006");
        membership.setGroupName("developers");
        user.getMemberships().add(membership);

        user.getRoles().add("PROJECT_MANAGER");

        return user;
    }

    public static UserTO getManager() {
        UserTO managerUser = new UserTO();
        managerUser.setKey(SCIMDataBinderUserFactory.MANAGER_ID);
        managerUser.getPlainAttrs().add(SCIMDataBinderUserFactory.createAttr(
                "managerDisplayName",
                SCIMDataBinderUserFactory.MANAGER_DISPLAY_NAME));

        return managerUser;
    }

    // SCIMUser
 
    public static SCIMUser createPlainSCIMUser(boolean includeEnterpriseInfoSchema, 
                                               boolean includeExtensionInfoSchema) {

        List<String> schemas = new ArrayList<>();
        schemas.add(Resource.User.schema());

        if (includeEnterpriseInfoSchema) {
            schemas.add(Resource.EnterpriseUser.schema());
        }

        if (includeExtensionInfoSchema) {
            schemas.add(Resource.ExtensionUser.schema());
        }

        if (!includeEnterpriseInfoSchema && !includeExtensionInfoSchema) {
            schemas.add("invalid-schema");
        }

        Meta meta = new Meta("543545002", 
                             OffsetDateTime.parse("2025-02-11T08:00:00Z"), 
                             OffsetDateTime.parse("2025-03-10T10:00:00Z"), 
                             null, 
                             "location");

        SCIMUser scimUser = new SCIMUser("00000000-0000-4000-8000-000000000003", schemas, meta, "giuseppe.bianchi", true);

        return scimUser;
    }

    public static SCIMUser createSCIMUser(SCIMUser scimUser, 
                                          boolean includeUserInfo,
                                          boolean includeEnterpriseInfo, 
                                          boolean includeExtensionInfo) {
                                            
        scimUser.setPassword("12345");

        if (includeUserInfo) {
            scimUser.setExternalId("EMP-10245");
            scimUser.setDisplayName("Giuseppe Bianchi");
            scimUser.setNickName("giuseppe");
            scimUser.setProfileUrl("https://example.test/giuseppe.bianchi");
            scimUser.setTitle("Software Engineer Jr.");
            scimUser.setUserType("Junior Employee");
            scimUser.setPreferredLanguage("en-EN");
            scimUser.setLocale("en-EN");
            scimUser.setTimezone("Europe/London");

            final SCIMUserName name = new SCIMUserName();
            name.setFormatted("Giuseppe Bianchi");
            name.setFamilyName("Bianchi");
            name.setGivenName("Giuseppe");
            name.setMiddleName("Mohamed");
            name.setHonorificPrefix("Sig.");
            name.setHonorificSuffix("Jr.");
            scimUser.setName(name);

            final SCIMComplexValue workEmail = new SCIMComplexValue();
            workEmail.setValue("giuseppe.bianchi@example.com");
            workEmail.setType("work");
            workEmail.setPrimary(true);
            workEmail.setDisplay("Email aziendale");
            scimUser.getEmails().add(workEmail);

            final SCIMComplexValue workPhone = new SCIMComplexValue();
            workPhone.setValue("+39 02 1234567");
            workPhone.setType("work");
            workPhone.setPrimary(true);
            workPhone.setDisplay("Telefono aziendale");
            scimUser.getPhoneNumbers().add(workPhone);

            final SCIMComplexValue im = new SCIMComplexValue();
            im.setValue("giuseppe.bianchi.skype");
            im.setType("xmpp");
            im.setPrimary(true);
            im.setDisplay("Skype aziendale");
            scimUser.getIms().add(im);

            final SCIMComplexValue profilePhoto = new SCIMComplexValue();
            profilePhoto.setValue("https://syncope.example.com/photos/giuseppe.bianchi.png");
            profilePhoto.setType("photo");
            profilePhoto.setPrimary(true);
            profilePhoto.setDisplay("Foto profilo");
            scimUser.getPhotos().add(profilePhoto);

            final SCIMUserAddress workAddress = new SCIMUserAddress();
            workAddress.setFormatted("Via Roma 10, 20121 Torino, Italia");
            workAddress.setStreetAddress("Via Roma 10");
            workAddress.setLocality("Torino");
            workAddress.setRegion("Piemonte");
            workAddress.setPostalCode("82594");
            workAddress.setCountry("USA");
            workAddress.setType("work");
            workAddress.setPrimary(true);
            scimUser.getAddresses().add(workAddress);

            final Value x509Certificate = new Value("x509Certificate");
            scimUser.getX509Certificates().add(x509Certificate);
        }
        
        if (includeEnterpriseInfo) {
            final SCIMUserManager manager = new SCIMUserManager();
            manager.setDisplayName(MANAGER_DISPLAY_NAME);
            manager.setRef("Ref-String");
            manager.setValue(MANAGER_ID);

            final SCIMEnterpriseInfo enterpriseInfo = new SCIMEnterpriseInfo();
            enterpriseInfo.setEmployeeNumber("EMP-000123");
            enterpriseInfo.setCostCenter("CC-IT-01");
            enterpriseInfo.setOrganization("Example2 S.p.A.");
            enterpriseInfo.setDivision("Information Technology");
            enterpriseInfo.setDepartment("Software Engineering");
            enterpriseInfo.setManager(manager);
            scimUser.setEnterpriseInfo(enterpriseInfo);
        }
        
        if (includeExtensionInfo) {
            final SCIMExtensionInfo extensionInfo = new SCIMExtensionInfo();
            extensionInfo.add("employeeLevel", "L2");
            extensionInfo.add("badgeNumber", "BADGE-767");
            scimUser.setExtensionInfo(extensionInfo);
        }

        final Group group = new Group(
                "123e4567-e89b-12d3-a456-426614174001",
                "https://syncope.example.com/scim/v2/Groups/123-471",
                "Dipendenti IT",
                null);
        scimUser.getGroups().add(group);

        final Value role = new Value("Developer");
        scimUser.getRoles().add(role);

        return scimUser;
    }

    private static void addComplexValue(
            final List<SCIMComplexValue> values, final String type, final String value, final String display) {

        if (value != null) {
            final SCIMComplexValue item = new SCIMComplexValue();
            item.setType(type);
            item.setPrimary(true);
            item.setValue(value);
            item.setDisplay(display);
            values.add(item);
        }
    }

    public static SCIMUser createEquivalentSCIMUser(final UserTO user) {
        // Gli attributi della factory sono monovalore.
        final Map<String, String> attrs = new HashMap<>();
        for (Attr attr : user.getPlainAttrs()) {
            if (!attr.getValues().isEmpty()) {
                attrs.put(attr.getSchema(), attr.getValues().getFirst());
            }
        }

        final List<String> schemas = List.of(
                Resource.User.schema(), Resource.EnterpriseUser.schema(), Resource.ExtensionUser.schema());
        final Meta meta = new Meta(Resource.User.name(), user.getCreationDate(), user.getLastChangeDate(),
                user.getETagValue(), null);
        final SCIMUser scimUser = new SCIMUser(user.getKey(), schemas, meta, user.getUsername(), !user.isSuspended());

        // Una password nella patch richiederebbe un aggiornamento anche a parità di valore.
        scimUser.setExternalId(attrs.get("externalId"));
        scimUser.setDisplayName(attrs.get("displayName"));
        scimUser.setNickName(attrs.get("nickName"));
        scimUser.setProfileUrl(attrs.get("profileUrl"));
        scimUser.setTitle(attrs.get("title"));
        scimUser.setUserType(attrs.get("userType"));
        scimUser.setPreferredLanguage(attrs.get("preferredLanguage"));
        scimUser.setLocale(attrs.get("locale"));
        scimUser.setTimezone(attrs.get("timezone"));

        final SCIMUserName name = new SCIMUserName();
        name.setFormatted(attrs.get("formattedName"));
        name.setFamilyName(attrs.get("familyName"));
        name.setGivenName(attrs.get("givenName"));
        name.setMiddleName(attrs.get("middleName"));
        name.setHonorificPrefix(attrs.get("honorificPrefix"));
        name.setHonorificSuffix(attrs.get("honorificSuffix"));
        if (!name.isEmpty()) {
            scimUser.setName(name);
        }

        addComplexValue(scimUser.getEmails(), "work", attrs.get("email"), attrs.get("emailDisplay"));
        addComplexValue(scimUser.getPhoneNumbers(), "work", attrs.get("phoneNumber"), attrs.get("phoneDisplay"));
        addComplexValue(scimUser.getIms(), "xmpp", attrs.get("im"), attrs.get("imDisplay"));
        addComplexValue(scimUser.getPhotos(), "photo", attrs.get("photo"), attrs.get("photoDisplay"));

        final SCIMUserAddress address = new SCIMUserAddress();
        address.setFormatted(attrs.get("addressFormatted"));
        address.setStreetAddress(attrs.get("streetAddress"));
        address.setLocality(attrs.get("locality"));
        address.setRegion(attrs.get("region"));
        address.setPostalCode(attrs.get("postalCode"));
        address.setCountry(attrs.get("country"));
        if (!address.isEmpty()) {
            address.setType("work");
            address.setPrimary(true);
            scimUser.getAddresses().add(address);
        }
        if (attrs.containsKey("x509Certificate")) {
            scimUser.getX509Certificates().add(new Value(attrs.get("x509Certificate")));
        }

        final SCIMEnterpriseInfo enterpriseInfo = new SCIMEnterpriseInfo();
        enterpriseInfo.setEmployeeNumber(attrs.get("employeeNumber"));
        enterpriseInfo.setCostCenter(attrs.get("costCenter"));
        enterpriseInfo.setOrganization(attrs.get("organization"));
        enterpriseInfo.setDivision(attrs.get("division"));
        enterpriseInfo.setDepartment(attrs.get("department"));

        final SCIMUserManager manager = new SCIMUserManager();
        manager.setValue(attrs.get("managerId"));
        manager.setDisplayName(attrs.get("managerDisplayName"));
        if (!manager.isEmpty()) {
            enterpriseInfo.setManager(manager);
        }
        if (!enterpriseInfo.isEmpty()) {
            scimUser.setEnterpriseInfo(enterpriseInfo);
        }

        final SCIMExtensionInfo extensionInfo = new SCIMExtensionInfo();
        if (attrs.containsKey("jobLevel")) {
            extensionInfo.add("employeeLevel", attrs.get("jobLevel"));
        }
        if (attrs.containsKey("badge")) {
            extensionInfo.add("badgeNumber", attrs.get("badge"));
        }
        if (!extensionInfo.isEmpty()) {
            scimUser.setExtensionInfo(extensionInfo);
        }

        for (MembershipTO membership : user.getMemberships()) {
            scimUser.getGroups().add(new Group(
                    membership.getGroupKey(), null, membership.getGroupName(), Function.direct));
        }
        for (String role : user.getRoles()) {
            scimUser.getRoles().add(new Value(role));
        }

        return scimUser;
    }

}
