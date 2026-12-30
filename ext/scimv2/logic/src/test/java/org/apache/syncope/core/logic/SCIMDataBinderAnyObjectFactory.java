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
import java.util.List;
import org.apache.syncope.common.lib.Attr;
import org.apache.syncope.common.lib.to.AnyObjectTO;
import org.apache.syncope.common.lib.to.MembershipTO;
import org.apache.syncope.common.lib.to.RelationshipTO;
import org.apache.syncope.ext.scimv2.api.data.Meta;
import org.apache.syncope.ext.scimv2.api.data.SCIMAnyObject;
import org.apache.syncope.ext.scimv2.api.data.SCIMExtensionInfo;

public final class SCIMDataBinderAnyObjectFactory {

    private static final String SCHEMA_PREFIX = "urn:ietf:params:scim:schemas:extension:syncope:2.0:";

    private static final String BASE_LOCATION = "https://example.org/scim/v2/AnyObjects/";

    private SCIMDataBinderAnyObjectFactory() {
    }

    // SCIMAnyObject
    public static SCIMAnyObject getSCIMAnyObject(String schema) {
        final OffsetDateTime created = OffsetDateTime.parse("2025-01-10T09:00:00Z");
        final OffsetDateTime modified = OffsetDateTime.parse("2025-02-12T10:00:00Z");
        final Meta meta = new Meta(schema, created, modified,
                String.valueOf(modified.toInstant().toEpochMilli()), BASE_LOCATION + "a1");

        final SCIMAnyObject object = new SCIMAnyObject("a1", List.of(schema), meta, "Laser");
        object.setExternalId("E1");

        final SCIMExtensionInfo extension = new SCIMExtensionInfo();
        extension.add("badge", "B1");
        object.setExtensionInfo(extension);

        return object;
    }

    public static SCIMAnyObject getSCIMAnyObject() {
        final String schema = SCHEMA_PREFIX + "PRINTER";
        final OffsetDateTime created = OffsetDateTime.parse("2025-01-10T09:00:00Z");
        final OffsetDateTime modified = OffsetDateTime.parse("2025-02-12T10:00:00Z");
        final Meta meta = new Meta(schema, created, modified,
                String.valueOf(modified.toInstant().toEpochMilli()), BASE_LOCATION + "a1");

        final SCIMAnyObject object = new SCIMAnyObject("a1", List.of(schema), meta, "Laser");
        object.setExternalId("E1");

        final SCIMExtensionInfo extension = new SCIMExtensionInfo();
        extension.add("badge", "B1");
        object.setExtensionInfo(extension);

        return object;
    }

    // AnyObjectTO
    public static AnyObjectTO getAnyObjectTO() {
        final AnyObjectTO object = new AnyObjectTO();
        object.setKey("a2");
        object.setType("SENSOR");
        object.setName("Termometro");
        object.setRealm("/");
        object.setStatus("active");
        object.setCreator("admin");
        object.setCreationDate(OffsetDateTime.parse("2025-03-15T08:00:00Z"));
        object.setCreationContext("console");
        object.setLastModifier("operatore");
        object.setLastChangeDate(OffsetDateTime.parse("2025-04-20T11:00:00Z"));
        object.setLastChangeContext("rest");
        object.setuManager("u1");
        object.setgManager("g1");
        object.getAuxClasses().add("Dispositivo");
        object.getPlainAttrs().add(new Attr.Builder("ext").value("E2").build());
        object.getPlainAttrs().add(new Attr.Builder("codice").value("B2").build());
        object.getDerAttrs().add(new Attr.Builder("etichetta").value("Termometro-B2").build());
        object.getResources().add("r1");
        object.getMemberships().add(new MembershipTO.Builder("g1").groupName("Ricerca").build());
        object.getRelationships().add(new RelationshipTO.Builder("collegatoA")
                .otherEnd("SENSOR", "a3", "Igrometro").build());
        return object;
    }

    public static SCIMAnyObject getEquivalentSCIMAnyObject(final AnyObjectTO object) {
        final String schema = SCHEMA_PREFIX + object.getType();
        final OffsetDateTime modified = object.getLastChangeDate() == null
                ? object.getCreationDate() : object.getLastChangeDate();
        final Meta meta = new Meta(schema, object.getCreationDate(), modified,
                object.getETagValue(), BASE_LOCATION + object.getKey());
        final SCIMAnyObject result = new SCIMAnyObject(object.getKey(), List.of(schema), meta, object.getName());

        final SCIMExtensionInfo extension = new SCIMExtensionInfo();
        for (Attr attr : object.getPlainAttrs()) {
            copyAttribute(attr, result, extension);
        }
        for (Attr attr : object.getDerAttrs()) {
            copyAttribute(attr, result, extension);
        }
        if (!extension.isEmpty()) {
            result.setExtensionInfo(extension);
        }
        return result;
    }

    private static void copyAttribute(final Attr attr, final SCIMAnyObject result, final SCIMExtensionInfo extension) {
        if (!attr.getValues().isEmpty()) {
            final String value = attr.getValues().getFirst();
            switch (attr.getSchema()) {
                case "ext" -> result.setExternalId(value);
                case "codice" -> extension.add("badge", value);
                default -> extension.add(attr.getSchema(), value);
            }
        }
    }

    public static AnyObjectTO getEquivalentAnyObjectTO(final SCIMAnyObject object) {
        final AnyObjectTO result = new AnyObjectTO();
        result.setKey(object.getId());
        result.setName(object.getDisplayName());
        final String urn = object.getExtensionUrn();
        result.setType(urn.substring(urn.lastIndexOf(':') + 1));
        result.setRealm("/");
        if (object.getMeta() != null) {
            result.setCreationDate(object.getMeta().getCreated());
            result.setLastChangeDate(object.getMeta().getLastModified());
        }
        if (object.getExternalId() != null) {
            result.getPlainAttrs().add(new Attr.Builder("ext").value(object.getExternalId()).build());
        }
        if (object.getExtensionInfo() != null) {
            object.getExtensionInfo().getAttributes().forEach((name, value) -> {
                final String schema = "badge".equals(name) ? "codice" : name;
                final Attr attr = new Attr.Builder(schema).value(value).build();
                if ("etichetta".equals(schema)) {
                    result.getDerAttrs().add(attr);
                } else {
                    result.getPlainAttrs().add(attr);
                }
            });
        }
        return result;
    }

}
