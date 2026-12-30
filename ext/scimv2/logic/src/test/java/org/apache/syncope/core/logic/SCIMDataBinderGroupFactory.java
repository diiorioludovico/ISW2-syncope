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

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import org.apache.syncope.common.lib.Attr;
import org.apache.syncope.common.lib.to.GroupTO;
import org.apache.syncope.common.lib.to.RelationshipTO;
import org.apache.syncope.common.lib.to.TypeExtensionTO;
import org.apache.syncope.core.persistence.api.entity.user.UMembership;
import org.apache.syncope.core.persistence.api.entity.user.User;
import org.apache.syncope.ext.scimv2.api.data.Member;
import org.apache.syncope.ext.scimv2.api.data.Meta;
import org.apache.syncope.ext.scimv2.api.data.SCIMExtensionInfo;
import org.apache.syncope.ext.scimv2.api.data.SCIMGroup;
import org.apache.syncope.ext.scimv2.api.type.Resource;

public final class SCIMDataBinderGroupFactory {

    private static final String BASE_LOCATION = "https://example.org/scim/v2/";

    private SCIMDataBinderGroupFactory() {}

    // GroupTO

    public static GroupTO getGroupTO() {
        final GroupTO group = new GroupTO();
        group.setKey("g2");
        group.setName("Sviluppo");
        group.setRealm("/");
        group.setStatus("active");
        group.setCreator("admin");
        group.setCreationDate(OffsetDateTime.parse("2025-03-15T08:00:00Z"));
        group.setCreationContext("console");
        group.setLastModifier("operatore");
        group.setLastChangeDate(OffsetDateTime.parse("2025-04-20T11:00:00Z"));
        group.setLastChangeContext("rest");
        group.setuManager("u2");
        group.setgManager("g3");
        group.setUserMembershipCount(2);
        group.setAnyObjectMembershipCount(1);
        group.getAuxClasses().add("Reparto");
        group.getPlainAttrs().add(new Attr.Builder("ext").value("E2").build());
        group.getPlainAttrs().add(new Attr.Builder("codice").value("B2").build());
        group.getDerAttrs().add(new Attr.Builder("etichetta").value("Sviluppo-B2").build());
        group.getResources().add("r1");
        group.getRelationships().add(new RelationshipTO.Builder("collaboraCon")
                .otherEnd("GROUP", "g1", "Ricerca").build());

        final TypeExtensionTO extension = new TypeExtensionTO();
        extension.setAnyType("USER");
        extension.getAuxClasses().add("Dipendente");
        group.getTypeExtensions().add(extension);
        return group;
    }

    // SCIMGroup

    public static SCIMGroup getSCIMGroup() {
        return getSCIMGroup(true, true);
    }

    public static SCIMGroup getSCIMGroup(boolean includeSchema, boolean includeExtension) {
        final List<String> schemas = new ArrayList<>();       
        if (includeSchema) {
            schemas.add(Resource.Group.schema());
        }

        final OffsetDateTime created = OffsetDateTime.parse("2025-01-10T09:00:00Z");
        final OffsetDateTime modified = OffsetDateTime.parse("2025-02-12T10:00:00Z");
        
        final Meta meta = new Meta(Resource.Group.name(), created, modified,
                String.valueOf(modified.toInstant().toEpochMilli()), BASE_LOCATION + "Groups/g1");

        final SCIMGroup group = new SCIMGroup("g1", schemas, meta, "Ricerca");
        group.setExternalId("E1");
        group.getMembers().add(new Member("u1", BASE_LOCATION + "Users/u1", "anna"));
        
        if (includeExtension) {
            group.getSchemas().add(Resource.ExtensionGroup.schema());
            final SCIMExtensionInfo extension = new SCIMExtensionInfo();
            extension.add("badge", "B1");
            group.setExtensionInfo(extension);
        }
        
        return group;
    }

    // UMembership
    
    public static UMembership membership(final String key, final String userKey, final String username) {
        final User user = mock(User.class);
        when(user.getKey()).thenReturn(userKey);
        when(user.getUsername()).thenReturn(username);

        final UMembership membership = mock(UMembership.class);
        when(membership.getKey()).thenReturn(key);
        when(membership.getLeftEnd()).thenReturn(user);
        return membership;
    }
}
