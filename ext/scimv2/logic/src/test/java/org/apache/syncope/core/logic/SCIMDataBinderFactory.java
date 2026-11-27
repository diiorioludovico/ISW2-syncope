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

import org.apache.syncope.common.lib.Attr;
import org.apache.syncope.common.lib.scim.SCIMComplexConf;
import org.apache.syncope.common.lib.scim.SCIMConf;
import org.apache.syncope.common.lib.scim.SCIMEnterpriseUserConf;
import org.apache.syncope.common.lib.scim.SCIMExtensionAnyConf;
import org.apache.syncope.common.lib.scim.SCIMItem;
import org.apache.syncope.common.lib.scim.SCIMManagerConf;
import org.apache.syncope.common.lib.scim.SCIMUserAddressConf;
import org.apache.syncope.common.lib.scim.SCIMUserConf;
import org.apache.syncope.common.lib.scim.SCIMUserNameConf;
import org.apache.syncope.common.lib.scim.types.AddressCanonicalType;
import org.apache.syncope.common.lib.scim.types.EmailCanonicalType;
import org.apache.syncope.common.lib.scim.types.IMCanonicalType;
import org.apache.syncope.common.lib.scim.types.PhoneNumberCanonicalType;
import org.apache.syncope.common.lib.scim.types.PhotoCanonicalType;
import org.apache.syncope.common.lib.to.MembershipTO;
import org.apache.syncope.common.lib.to.UserTO;
import org.apache.syncope.ext.scimv2.api.data.Group;
import org.apache.syncope.ext.scimv2.api.data.SCIMComplexValue;
import org.apache.syncope.ext.scimv2.api.data.SCIMEnterpriseInfo;
import org.apache.syncope.ext.scimv2.api.data.SCIMExtensionInfo;
import org.apache.syncope.ext.scimv2.api.data.SCIMUser;
import org.apache.syncope.ext.scimv2.api.data.SCIMUserAddress;
import org.apache.syncope.ext.scimv2.api.data.SCIMUserManager;
import org.apache.syncope.ext.scimv2.api.data.SCIMUserName;
import org.apache.syncope.ext.scimv2.api.data.Value;

public final class SCIMDataBinderFactory {

    static final String MANAGER_ID = "00000000-0000-4000-8000-000000000003";
    static final String MANAGER_DISPLAY_NAME = "Giuseppe Conte";

    private SCIMDataBinderFactory() {
    }

    public static Attr createAttr(final String schema, final String value) {
        final Attr attr = new Attr();
        attr.setSchema(schema);
        attr.getValues().add(value);

        return attr;
    }

    public static SCIMItem createSCIMItem(
            final String intAttrName,
            final String extAttrName) {

        final SCIMItem item = new SCIMItem();
        item.setIntAttrName(intAttrName);
        item.setExtAttrName(extAttrName);

        return item;
    }

    public static <E extends Enum<E>> SCIMComplexConf<E> createComplexConf(
            final String valueAttr,
            final String displayAttr,
            final E type,
            final boolean primary) {

        final SCIMComplexConf<E> conf = new SCIMComplexConf<>();
        conf.setValue(valueAttr);
        conf.setDisplay(displayAttr);
        conf.setType(type);
        conf.setPrimary(primary);

        return conf;
    }

    public static UserTO createPlainUserTO() {
        return new UserTO();
    }

    public static UserTO createUserTO(final UserTO user) {
        user.setKey("00000000-0000-4000-8000-000000000001");
        user.setUsername("mario.rossi");
        user.setSuspended(false);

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
        user.getPlainAttrs().add(createAttr("postalCode", "20121"));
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

    public static SCIMUser createSCIMUser(final SCIMUser scimUser) {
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

        final SCIMComplexValue workEmail = new SCIMComplexValue();
        workEmail.setValue("mario.rossi@example.com");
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
        im.setValue("mario.rossi.skype");
        im.setType("xmpp");
        im.setPrimary(true);
        im.setDisplay("Skype aziendale");
        scimUser.getIms().add(im);

        final SCIMUserName name = new SCIMUserName();
        name.setFormatted("Mario Rossi");
        name.setFamilyName("Rossi");
        name.setGivenName("Mario");
        name.setMiddleName("Antonio");
        name.setHonorificPrefix("Sig.");
        name.setHonorificSuffix("Jr.");
        scimUser.setName(name);

        final SCIMComplexValue profilePhoto = new SCIMComplexValue();
        profilePhoto.setValue("https://syncope.example.com/photos/mario-rossi.png");
        profilePhoto.setType("photo");
        profilePhoto.setPrimary(true);
        profilePhoto.setDisplay("Foto profilo");
        scimUser.getPhotos().add(profilePhoto);

        final SCIMUserAddress workAddress = new SCIMUserAddress();
        workAddress.setFormatted("Via Roma 1, 20121 Milano, Italia");
        workAddress.setStreetAddress("Via Roma 1");
        workAddress.setLocality("Milano");
        workAddress.setRegion("Lombardia");
        workAddress.setPostalCode("20121");
        workAddress.setCountry("Italia");
        workAddress.setType("work");
        workAddress.setPrimary(true);
        scimUser.getAddresses().add(workAddress);

        final Value x509Certificate = new Value("x509Certificate");
        scimUser.getX509Certificates().add(x509Certificate);

        final SCIMUserManager manager = new SCIMUserManager();
        manager.setDisplayName(MANAGER_DISPLAY_NAME);
        manager.setRef("Ref-String");
        manager.setValue(MANAGER_ID);

        final SCIMEnterpriseInfo enterpriseInfo = new SCIMEnterpriseInfo();
        enterpriseInfo.setEmployeeNumber("EMP-000123");
        enterpriseInfo.setCostCenter("CC-IT-01");
        enterpriseInfo.setOrganization("Example S.p.A.");
        enterpriseInfo.setDivision("Information Technology");
        enterpriseInfo.setDepartment("Software Engineering");
        enterpriseInfo.setManager(manager);
        scimUser.setEnterpriseInfo(enterpriseInfo);

        final SCIMExtensionInfo extensionInfo = new SCIMExtensionInfo();
        extensionInfo.add("employeeLevel", "L3");
        extensionInfo.add("badgeNumber", "BADGE-77");
        scimUser.setExtensionInfo(extensionInfo);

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

    public static SCIMEnterpriseUserConf createSCIMEnterpriseUserConf() {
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

    public static SCIMExtensionAnyConf createSCIMExtensionAnyConf() {
        final SCIMExtensionAnyConf extensionAnyConf = new SCIMExtensionAnyConf();

        extensionAnyConf.setName("UserExtension");
        extensionAnyConf.setDescription("SCIM extension attributes for users");

        extensionAnyConf.add(createSCIMItem("employeeLevel", "jobLevel"));
        extensionAnyConf.add(createSCIMItem("badgeNumber", "badge"));

        return extensionAnyConf;
    }

    public static SCIMConf createSCIMConf(final SCIMEnterpriseUserConf enterpriseUserConf) {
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

        userConf.getEmails().add(
                createComplexConf("email", "emailDisplay", EmailCanonicalType.work, true));
        userConf.getPhoneNumbers().add(
                createComplexConf("phoneNumber", "phoneDisplay", PhoneNumberCanonicalType.work, true));
        userConf.getIms().add(
                createComplexConf("im", "imDisplay", IMCanonicalType.xmpp, true));
        userConf.getPhotos().add(
                createComplexConf("photo", "photoDisplay", PhotoCanonicalType.photo, true));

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
        conf.setExtensionUserConf(createSCIMExtensionAnyConf());

        return conf;
    }
}