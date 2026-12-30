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

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.apache.syncope.common.lib.scim.*;
import org.apache.syncope.common.lib.scim.types.*;
import org.apache.syncope.common.lib.to.AnyObjectTO;
import org.apache.syncope.common.lib.to.GroupTO;
import org.apache.syncope.common.lib.to.UserTO;
import org.apache.syncope.core.persistence.api.entity.user.UMembership;
import org.apache.syncope.core.logic.scim.SCIMConfManager;
import org.apache.syncope.core.persistence.api.dao.GroupDAO;
import org.apache.syncope.core.persistence.api.entity.group.Group;
import org.apache.syncope.core.spring.security.AuthDataAccessor;
import org.apache.syncope.core.provisioning.api.jexl.JexlTools;
import org.springframework.data.domain.PageImpl;
import static org.mockito.Mockito.*;
import org.apache.syncope.ext.scimv2.api.data.*;
import org.apache.syncope.ext.scimv2.api.type.PatchOp;
import org.apache.syncope.ext.scimv2.api.type.Resource;

/** Sequenze di costruzione per EvoSuite. Ogni chiamata crea dati indipendenti. */
public final class SCIMPool {

    private SCIMPool() {
    }

    public static SCIMConfManager configurationManager() {
        return new SCIMConfManager(null, null) {
            private final SCIMConf configuration = getSCIMConfiguration();

            @Override
            public SCIMConf get() {
                return configuration;
            }
        };
    }

    public static SCIMDataBinder binder() {
        return new SCIMDataBinder(configurationManager(), null, null, null, null);
    }

    public static SCIMDataBinder binderWithServices() {
        return new SCIMDataBinder(configurationManager(), userLogic(), authAccessor(), groupDAO(), jexl());
    }

    public static UserLogicOp userLogic() {
        UserLogicOp users = mock(UserLogicOp.class);
        when(users.read(managerTO().getKey())).thenReturn(managerTO());
        when(users.search(any(), any(), anyString(), anyBoolean(), anyBoolean()))
                .thenReturn(new PageImpl<UserTO>(Collections.emptyList()));
        return users;
    }

    public static GroupDAO groupDAO() {
        GroupDAO groups = mock(GroupDAO.class);
        Group group = mock(Group.class);
        when(group.getKey()).thenReturn("g2");
        doReturn(java.util.Optional.of(group)).when(groups).findById("g2");
        return groups;
    }

    public static AuthDataAccessor authAccessor() {
        return mock(AuthDataAccessor.class);
    }

    public static JexlTools jexl() {
        return mock(JexlTools.class);
    }

    // Utenti

    public static UserTO userTO() {
        return SCIMDataBinderUserFactory.createUserTO(new UserTO());
    }

    public static UserTO managerTO() {
        return SCIMDataBinderUserFactory.getManager();
    }

    public static UserTO suspendedUserTO() {
        UserTO user = userTO();
        user.setSuspended(true);
        return user;
    }

    public static SCIMUser plainUserInvalidSchema() {
        return SCIMDataBinderUserFactory.createPlainSCIMUser(false, false);
    }

    public static SCIMUser plainUserEnterprise() {
        return SCIMDataBinderUserFactory.createPlainSCIMUser(true, false);
    }

    public static SCIMUser plainUserExtension() {
        return SCIMDataBinderUserFactory.createPlainSCIMUser(false, true);
    }

    public static SCIMUser plainUserBothSchemas() {
        return SCIMDataBinderUserFactory.createPlainSCIMUser(true, true);
    }

    public static SCIMUser userBasic() {
        return SCIMDataBinderUserFactory.createSCIMUser(
                plainUserBothSchemas(), true, false, false);
    }

    public static SCIMUser userEnterprise() {
        return SCIMDataBinderUserFactory.createSCIMUser(
                plainUserEnterprise(), true, true, false);
    }

    public static SCIMUser userExtension() {
        return SCIMDataBinderUserFactory.createSCIMUser(
                plainUserExtension(), true, false, true);
    }

    public static SCIMUser userFull() {
        return SCIMDataBinderUserFactory.createSCIMUser(
                plainUserBothSchemas(), true, true, true);
    }

    public static SCIMUser userEnterpriseOnly() {
        return SCIMDataBinderUserFactory.createSCIMUser(
                plainUserEnterprise(), false, true, false);
    }

    public static SCIMUser userExtensionOnly() {
        return SCIMDataBinderUserFactory.createSCIMUser(
                plainUserExtension(), false, false, true);
    }

    public static SCIMUser userWithoutBasicInfo() {
        return SCIMDataBinderUserFactory.createSCIMUser(
                plainUserBothSchemas(), false, true, true);
    }

    public static SCIMUser equivalentUser() {
        return SCIMDataBinderUserFactory.createEquivalentSCIMUser(userTO());
    }

    public static SCIMUser equivalentSuspendedUser() {
        return SCIMDataBinderUserFactory.createEquivalentSCIMUser(suspendedUserTO());
    }

    // Gruppi e appartenenze

    public static GroupTO groupTO() {
        return SCIMDataBinderGroupFactory.getGroupTO();
    }

    public static SCIMGroup groupFull() {
        return SCIMDataBinderGroupFactory.getSCIMGroup();
    }

    public static SCIMGroup groupWithoutExtension() {
        return SCIMDataBinderGroupFactory.getSCIMGroup(true, false);
    }

    public static SCIMGroup groupExtensionOnly() {
        return SCIMDataBinderGroupFactory.getSCIMGroup(false, true);
    }

    public static SCIMGroup groupWithoutSchemas() {
        return SCIMDataBinderGroupFactory.getSCIMGroup(false, false);
    }

    public static UMembership membershipAnna() {
        return SCIMDataBinderGroupFactory.membership("m1", "u1", "anna");
    }

    public static UMembership membershipMario() {
        return SCIMDataBinderGroupFactory.membership("m2", "u2", "mario");
    }

    // Oggetti generici

    public static AnyObjectTO sensorTO() {
        return SCIMDataBinderAnyObjectFactory.getAnyObjectTO();
    }

    public static SCIMAnyObject printer() {
        return SCIMDataBinderAnyObjectFactory.getSCIMAnyObject();
    }

    public static SCIMAnyObject sensor() {
        return SCIMDataBinderAnyObjectFactory.getSCIMAnyObject(
                "urn:ietf:params:scim:schemas:extension:syncope:2.0:SENSOR");
    }

    public static SCIMAnyObject unknown() {
        return SCIMDataBinderAnyObjectFactory.getSCIMAnyObject(
                "urn:ietf:params:scim:schemas:extension:syncope:2.0:UNKNOWN");
    }

    public static SCIMAnyObject equivalentSensor() {
        return SCIMDataBinderAnyObjectFactory.getEquivalentSCIMAnyObject(sensorTO());
    }

    public static AnyObjectTO equivalentPrinterTO() {
        return SCIMDataBinderAnyObjectFactory.getEquivalentAnyObjectTO(printer());
    }

    public static AnyObjectTO equivalentSensorTO() {
        return SCIMDataBinderAnyObjectFactory.getEquivalentAnyObjectTO(sensor());
    }

    // Configurazione e mapping

    public static SCIMEnterpriseUserConf getSCIMEnterpriseUserConf() {
        return SCIMDataBinderFactory.getSCIMEnterpriseUserConf();
    }

    public static SCIMExtensionAnyConf getSCIMExtensionAnyConf() {
        return SCIMDataBinderFactory.getSCIMExtensionAnyConf();
    }

    public static SCIMUserConf getSCIMUserConf() {
        return SCIMDataBinderFactory.getSCIMUserConf();
    }

    public static List<SCIMExtensionAnyObjectConf> getExtensionAnyObjectsConf() {
        return SCIMDataBinderFactory.getExtensionAnyObjectsConf();
    }

    public static SCIMGroupConf getSCIMGroupConf() {
        return SCIMDataBinderFactory.getSCIMGroupConf();
    }

    public static SCIMConf getSCIMConfiguration() {
        return SCIMDataBinderFactory.getSCIMConfiguration();
    }

    public static SCIMExtensionAnyConf getExtensionGroupConf() {
        return SCIMDataBinderFactory.getExtensionGroupConf();
    }

    public static SCIMItem renamedItem() {
        return SCIMDataBinderFactory.createSCIMItem("badge", "codice");
    }

    public static SCIMItem identityItem() {
        return SCIMDataBinderFactory.createSCIMItem("etichetta", "etichetta");
    }

    public static SCIMComplexConf<EmailCanonicalType> primaryEmail() {
        return SCIMDataBinderFactory.createComplexConf(
                "email", "emailDisplay", EmailCanonicalType.work, true);
    }

    public static SCIMComplexConf<EmailCanonicalType> secondaryEmail() {
        return SCIMDataBinderFactory.createComplexConf(
                "email", "emailDisplay", EmailCanonicalType.work, false);
    }

    public static SCIMComplexConf<PhoneNumberCanonicalType> workPhone() {
        return SCIMDataBinderFactory.createComplexConf(
                "phoneNumber", "phoneDisplay", PhoneNumberCanonicalType.work, true);
    }

    public static SCIMComplexConf<IMCanonicalType> instantMessage() {
        return SCIMDataBinderFactory.createComplexConf(
                "im", "imDisplay", IMCanonicalType.xmpp, true);
    }

    public static SCIMComplexConf<PhotoCanonicalType> profilePhoto() {
        return SCIMDataBinderFactory.createComplexConf(
                "photo", "photoDisplay", PhotoCanonicalType.photo, true);
    }

    // Percorsi e operazioni PATCH

    public static SCIMPatchOp updateProfile() {
        SCIMPatchOp patch = new SCIMPatchOp();
        patch.setOperations(replaceDisplayName());
        patch.getOperations().add(removeExternalId());
        patch.getOperations().add(addDepartment());
        patch.getOperations().addAll(suspendUser());
        return patch;
    }

    public static SCIMPatchOp reactivate() {
        SCIMPatchOp patch = new SCIMPatchOp();
        patch.setOperations(activateUser());
        return patch;
    }

    public static SCIMPatchOp replaceUser() {
        SCIMPatchOp patch = new SCIMPatchOp();
        SCIMUser replacement = userFull();
        // La variante senza servizi non dispone di GroupDAO.
        replacement.getGroups().clear();
        patch.setOperations(Collections.singletonList(SCIMDataBinderFactory.setSCIMPatchOperation(
                PatchOp.replace, null, Collections.singletonList(replacement))));
        return patch;
    }

    public static SCIMPatchPath externalIdPath() {
        return SCIMDataBinderFactory.setPatchPath("externalId");
    }

    public static SCIMPatchPath workEmailPath() {
        return SCIMDataBinderFactory.setPatchPath(null, "emails", "type eq \"work\"", "value");
    }

    public static SCIMPatchPath departmentPath() {
        return SCIMDataBinderFactory.setPatchPath(Resource.EnterpriseUser.schema(), "department", null, null);
    }

    public static SCIMPatchOperation removeExternalId() {
        return SCIMDataBinderFactory.setSCIMPatchOperation(
                PatchOp.remove, externalIdPath(), Collections.emptyList());
    }

    public static SCIMPatchOperation replaceWorkEmail() {
        return SCIMDataBinderFactory.setSCIMPatchOperation(
                PatchOp.replace, workEmailPath(), Collections.singletonList("mario@example.org"));
    }

    public static SCIMPatchOperation addDepartment() {
        return SCIMDataBinderFactory.setSCIMPatchOperation(
                PatchOp.add, departmentPath(), Collections.singletonList("Ricerca"));
    }

    public static List<SCIMPatchOperation> suspendUser() {
        return SCIMDataBinderFactory.getSCIMPatchOperations(
                Collections.singletonList("active"), PatchOp.replace, null, true, null);
    }

    public static List<SCIMPatchOperation> activateUser() {
        return SCIMDataBinderFactory.getSCIMPatchOperations(
                Collections.singletonList("active"), PatchOp.replace, null, false, null);
    }

    public static List<SCIMPatchOperation> removeWorkContacts() {
        return SCIMDataBinderFactory.getSCIMPatchOperations(
                Arrays.asList("emails.value", "phoneNumbers.value"), PatchOp.remove, null, null, "type eq \"work\"");
    }

    public static List<SCIMPatchOperation> replaceDisplayName() {
        return SCIMDataBinderFactory.getSCIMPatchOperations(
                Collections.singletonList("displayName"), PatchOp.replace, "Mario Rossi", null, null);
    }
}
