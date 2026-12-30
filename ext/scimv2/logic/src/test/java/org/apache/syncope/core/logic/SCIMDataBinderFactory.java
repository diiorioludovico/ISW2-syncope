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

import java.io.Serializable;
import java.util.List;
import java.util.ArrayList;

import org.apache.syncope.common.lib.scim.SCIMComplexConf;
import org.apache.syncope.common.lib.scim.SCIMConf;
import org.apache.syncope.common.lib.scim.SCIMEnterpriseUserConf;
import org.apache.syncope.common.lib.scim.SCIMExtensionAnyConf;
import org.apache.syncope.common.lib.scim.SCIMExtensionAnyObjectConf;
import org.apache.syncope.common.lib.scim.SCIMGroupConf;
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
import org.apache.syncope.ext.scimv2.api.data.SCIMPatchOperation;
import org.apache.syncope.ext.scimv2.api.data.SCIMPatchPath;
import org.apache.syncope.ext.scimv2.api.type.PatchOp;

public class SCIMDataBinderFactory {
    
    private SCIMDataBinderFactory() {}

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

    // SCIMUserConfiguration

    public static SCIMEnterpriseUserConf getSCIMEnterpriseUserConf() {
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

    public static SCIMExtensionAnyConf getSCIMExtensionAnyConf() {
        final SCIMExtensionAnyConf extensionAnyConf = new SCIMExtensionAnyConf();

        extensionAnyConf.setName("UserExtension");
        extensionAnyConf.setDescription("SCIM extension attributes for users");

        extensionAnyConf.add(createSCIMItem("employeeLevel", "jobLevel"));
        extensionAnyConf.add(createSCIMItem("badgeNumber", "badge"));

        return extensionAnyConf;
    }

    public static SCIMUserConf getSCIMUserConf() {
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

        return userConf;
    }
    
    // SCIMAnyObjectConfiguration

    public static List<SCIMExtensionAnyObjectConf> getExtensionAnyObjectsConf() {
        final SCIMExtensionAnyObjectConf printer = new SCIMExtensionAnyObjectConf();
        printer.setType("PRINTER");
        printer.setName("PrinterExtension");
        printer.setDescription("SCIM extension attributes for printers");
        printer.setExternalId("ext");
        printer.add(createSCIMItem("badge", "codice"));

        final SCIMExtensionAnyObjectConf sensor = new SCIMExtensionAnyObjectConf();
        sensor.setType("SENSOR");
        sensor.setName("SensorExtension");
        sensor.setDescription("SCIM extension attributes for sensors");
        sensor.setExternalId("ext");
        sensor.add(createSCIMItem("badge", "codice"));
        sensor.add(createSCIMItem("etichetta", "etichetta"));

        return List.of(printer, sensor);
    }

    // SCIMGroupConfiguration

    public static SCIMGroupConf getSCIMGroupConf() {
        SCIMGroupConf groupConf = new SCIMGroupConf();
        groupConf.setExternalId("ext");

        return groupConf;
    }

    public static SCIMExtensionAnyConf getExtensionGroupConf() {
        final SCIMExtensionAnyConf extension = new SCIMExtensionAnyConf();
        extension.setName("GroupExtension");
        extension.setDescription("SCIM extension attributes for groups");
        extension.add(createSCIMItem("badge", "codice"));
        extension.add(createSCIMItem("etichetta", "etichetta"));

        return extension;
    }

    // SCIMConfiguration

    public static SCIMConf getSCIMConfiguration() {
        SCIMConf conf = new SCIMConf();

        SCIMUserConf userConf = getSCIMUserConf();
        conf.setUserConf(userConf);

        SCIMEnterpriseUserConf enterpriseUserConf = getSCIMEnterpriseUserConf();
        conf.setEnterpriseUserConf(enterpriseUserConf);

        SCIMExtensionAnyConf extensionInfoConf = getSCIMExtensionAnyConf();
        conf.setExtensionUserConf(extensionInfoConf);

        List<SCIMExtensionAnyObjectConf> anyObjectConf = getExtensionAnyObjectsConf();
        conf.getExtensionAnyObjectsConf().addAll(anyObjectConf);

        SCIMGroupConf groupConf = getSCIMGroupConf();
        conf.setGroupConf(groupConf);

        SCIMExtensionAnyConf extensionGroupConf = getExtensionGroupConf();
        conf.setExtensionGroupConf(extensionGroupConf);

        return conf;
    }

    // SCIMPatchOp

    public static SCIMPatchPath setPatchPath(String attribute) {
        SCIMPatchPath path = new SCIMPatchPath();
        path.setAttribute(attribute);

        return path;
    }

    public static SCIMPatchPath setPatchPath(String schema, String attribute, String filter, String sub) {
        SCIMPatchPath path = new SCIMPatchPath();
        path.setSchema(schema);
        path.setAttribute(attribute);
        path.setFilter(filter);
        path.setSub(sub);
        
        return path;
    }

    public static SCIMPatchOperation setSCIMPatchOperation(PatchOp op,
                                                           SCIMPatchPath path,
                                                           List<Serializable> value) {
        SCIMPatchOperation operation = new SCIMPatchOperation();

        operation.setOp(op);
        operation.setPath(path);
        operation.setValue(value);

        return  operation;
    }
 
    public static List<SCIMPatchOperation> getSCIMPatchOperations(
            List<String> paths, PatchOp op, Serializable value, Boolean suspended, String filter) {
        // I percorsi possono indicare un attributo intero o un sotto-attributo, ad esempio "addresses.formatted".
        List<SCIMPatchOperation> operations = new ArrayList<>();
        List<String> multiValued = List.of("emails", "phoneNumbers", "ims", "photos", "addresses");

        for (String path : paths) {
            String[] parts = path.split("\\.", 2);
            String attribute = parts[0];
            String sub = parts.length == 2 ? parts[1] : null;
            String pathFilter = multiValued.contains(attribute) ? filter : null;
            SCIMPatchPath patchPath = setPatchPath(null, attribute, pathFilter, sub);

            List<Serializable> values = value == null ? List.of() : List.of(value);
            if ("active".equals(attribute) && suspended != null) {
                values = List.of(!suspended);
            }
            operations.add(setSCIMPatchOperation(op, patchPath, values));
        }

        return operations;
    }
}
