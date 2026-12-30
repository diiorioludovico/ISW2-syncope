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

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.node.BigIntegerNode;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.Set;
import java.util.Stack;
import java.util.TreeSet;
import java.util.Vector;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.stream.Stream;
import org.apache.syncope.common.keymaster.client.api.ConfParamOps;
import org.apache.syncope.common.lib.Attr;
import org.apache.syncope.common.lib.EntityTOUtils;
import org.apache.syncope.common.lib.request.AnyObjectCR;
import org.apache.syncope.common.lib.request.AnyObjectUR;
import org.apache.syncope.common.lib.request.AttrPatch;
import org.apache.syncope.common.lib.request.GroupCR;
import org.apache.syncope.common.lib.request.GroupUR;
import org.apache.syncope.common.lib.request.StringReplacePatchItem;
import org.apache.syncope.common.lib.request.UserCR;
import org.apache.syncope.common.lib.request.UserUR;
import org.apache.syncope.common.lib.scim.SCIMComplexConf;
import org.apache.syncope.common.lib.scim.SCIMItem;
import org.apache.syncope.common.lib.scim.SCIMUserAddressConf;
import org.apache.syncope.common.lib.to.AnyObjectTO;
import org.apache.syncope.common.lib.to.AnyTO;
import org.apache.syncope.common.lib.to.GroupTO;
import org.apache.syncope.common.lib.to.SchemaTO;
import org.apache.syncope.common.lib.to.UserTO;
import org.apache.syncope.core.logic.scim.SCIMConfManager;
import org.apache.syncope.core.persistence.api.dao.GroupDAO;
import org.apache.syncope.core.persistence.api.entity.group.Group;
import org.apache.syncope.core.provisioning.api.jexl.JexlTools;
import org.apache.syncope.core.spring.security.AuthDataAccessor;
import org.apache.syncope.core.spring.security.SyncopeGrantedAuthority;
import org.apache.syncope.ext.scimv2.api.data.SCIMAnyObject;
import org.apache.syncope.ext.scimv2.api.data.SCIMComplexValue;
import org.apache.syncope.ext.scimv2.api.data.SCIMExtensionInfo;
import org.apache.syncope.ext.scimv2.api.data.SCIMGroup;
import org.apache.syncope.ext.scimv2.api.data.SCIMPatchOp;
import org.apache.syncope.ext.scimv2.api.data.SCIMPatchOperation;
import org.apache.syncope.ext.scimv2.api.data.SCIMPatchPath;
import org.apache.syncope.ext.scimv2.api.data.SCIMUser;
import org.apache.syncope.ext.scimv2.api.data.SCIMUserName;
import org.apache.syncope.ext.scimv2.api.type.PatchOp;
import org.junit.BeforeClass;
import org.junit.Test;
import org.junit.function.ThrowingRunnable;
import org.springframework.data.domain.Page;

@SuppressWarnings({"unchecked", "rawtypes"})
public class SCIMDataBinderESTest {

    // Inizializza Mockito prima che parta il timeout del primo test.
    @BeforeClass
    public static void initMocksToAvoidTimeoutsInTheTests() {
        mock(UserLogicOp.class);
        mock(AuthDataAccessor.class);
        mock(GroupDAO.class);
        mock(JexlTools.class);
    }

    // Verifica anche l'origine dell'eccezione, come nei test generati.
    private static void assertThrownBy(Class<?> source, Class<? extends Throwable> type, ThrowingRunnable call) {
        Throwable thrown = assertThrows(type, call);
        StackTraceElement[] trace = thrown.getStackTrace();
        if (trace.length > 0) {
            assertEquals(source.getName(), trace[0].getClassName());
        }
    }

    @Test(timeout = 4000)
    public void test00() throws Throwable {
        SCIMConfManager sCIMConfManager0 = SCIMPool.configurationManager();
        UserLogicOp userLogicOp0 = mock(UserLogicOp.class);
        AuthDataAccessor authDataAccessor0 = mock(AuthDataAccessor.class);
        GroupDAO groupDAO0 = mock(GroupDAO.class);
        JexlTools jexlTools0 = mock(JexlTools.class);
        SCIMDataBinder sCIMDataBinder0 = new SCIMDataBinder(sCIMConfManager0, userLogicOp0, authDataAccessor0, groupDAO0, jexlTools0);
        UserTO userTO0 = SCIMPool.userTO();
        sCIMDataBinder0.setAttribute(userTO0, "title", "] 27");
        assertEquals("mario.rossi", userTO0.getUsername());
    }

    @Test(timeout = 4000)
    public void test01() throws Throwable {
        SCIMConfManager sCIMConfManager0 = SCIMPool.configurationManager();
        UserLogicOp userLogicOp0 = mock(UserLogicOp.class);
        AuthDataAccessor authDataAccessor0 = mock(AuthDataAccessor.class);
        GroupDAO groupDAO0 = mock(GroupDAO.class);
        JexlTools jexlTools0 = mock(JexlTools.class);
        SCIMDataBinder sCIMDataBinder0 = new SCIMDataBinder(sCIMConfManager0, userLogicOp0, authDataAccessor0, groupDAO0, jexlTools0);
        Set<Attr> set0 = (Set<Attr>) mock(Set.class);
        Set<AttrPatch> set1 = (Set<AttrPatch>) mock(Set.class);
        List<SCIMComplexConf<JsonToken>> list0 = (List<SCIMComplexConf<JsonToken>>) mock(List.class);
        Stack<SCIMComplexValue> stack0 = new Stack<SCIMComplexValue>();
        sCIMDataBinder0.setAttribute(set0, set1, list0, (List<SCIMComplexValue>) stack0);
        assertTrue(stack0.empty());
    }

    @Test(timeout = 4000)
    public void test02() throws Throwable {
        SCIMDataBinder.filter2JexlExpression("M*`fgjbnZ");
        SCIMConfManager sCIMConfManager0 = SCIMPool.configurationManager();
        UserLogicOp userLogicOp0 = mock(UserLogicOp.class);
        AuthDataAccessor authDataAccessor0 = mock(AuthDataAccessor.class);
        GroupDAO groupDAO0 = mock(GroupDAO.class);
        JexlTools jexlTools0 = mock(JexlTools.class);
        SCIMDataBinder sCIMDataBinder0 = new SCIMDataBinder(sCIMConfManager0, userLogicOp0, authDataAccessor0, groupDAO0, jexlTools0);
        UserTO userTO0 = SCIMPool.userTO();
        UserUR userUR0 = new UserUR();
        SCIMPatchOperation sCIMPatchOperation0 = SCIMPool.replaceWorkEmail();
        sCIMDataBinder0.setAttribute(userTO0, userUR0, "9S4CpKo/*vAAute", "M*`fgjbnZ", sCIMPatchOperation0);
        AnyObjectTO anyObjectTO0 = SCIMPool.sensorTO();
        sCIMDataBinder0.toAnyObjectUR(anyObjectTO0, sCIMPatchOperation0);
        UserTO userTO1 = SCIMPool.suspendedUserTO();
        SCIMPatchOp sCIMPatchOp0 = SCIMPool.replaceUser();
        sCIMDataBinder0.toUserUpdate(userTO1, sCIMPatchOp0);
        UserTO userTO2 = SCIMPool.userTO();
        SCIMUser sCIMUser0 = SCIMPool.equivalentSuspendedUser();
        SCIMItem sCIMItem0 = new SCIMItem();
        List<String> list0 = sCIMItem0.getTransformers();
        sCIMDataBinder0.populateUserUR(userUR0, userTO2, sCIMUser0, list0, sCIMPatchOperation0);
        Set<Attr> set0 = (Set<Attr>) mock(Set.class);
        List<SCIMComplexConf<JsonToken>> list1 = (List<SCIMComplexConf<JsonToken>>) mock(List.class);
        doReturn((Stream) null).when(list1).stream();
        List<SCIMComplexValue> list2 = sCIMUser0.getEmails();
        assertThrownBy(SCIMDataBinder.class, NullPointerException.class,
                () -> sCIMDataBinder0.setAttribute(set0, list1, list2));
    }

    @Test(timeout = 4000)
    public void test03() throws Throwable {
        SCIMConfManager sCIMConfManager0 = SCIMPool.configurationManager();
        UserLogicOp userLogicOp0 = mock(UserLogicOp.class);
        AuthDataAccessor authDataAccessor0 = mock(AuthDataAccessor.class);
        GroupDAO groupDAO0 = mock(GroupDAO.class);
        JexlTools jexlTools0 = mock(JexlTools.class);
        SCIMDataBinder sCIMDataBinder0 = new SCIMDataBinder(sCIMConfManager0, userLogicOp0, authDataAccessor0, groupDAO0, jexlTools0);
        LinkedList<String> linkedList0 = new LinkedList<String>();
        String string0 = sCIMDataBinder0.output((List<String>) linkedList0, (List<String>) linkedList0, "@*", "Not a JSON Object: ");
        assertEquals("Not a JSON Object: ", string0);
    }

    @Test(timeout = 4000)
    public void test04() throws Throwable {
        SCIMConfManager sCIMConfManager0 = SCIMPool.configurationManager();
        UserLogicOp userLogicOp0 = mock(UserLogicOp.class);
        AuthDataAccessor authDataAccessor0 = mock(AuthDataAccessor.class);
        GroupDAO groupDAO0 = mock(GroupDAO.class);
        JexlTools jexlTools0 = mock(JexlTools.class);
        SCIMDataBinder sCIMDataBinder0 = new SCIMDataBinder(sCIMConfManager0, userLogicOp0, authDataAccessor0, groupDAO0, jexlTools0);
        Stack<Locale.LanguageRange> stack0 = new Stack<Locale.LanguageRange>();
        LinkedHashSet<String> linkedHashSet0 = new LinkedHashSet<String>();
        Locale.FilteringMode locale_FilteringMode0 = Locale.FilteringMode.AUTOSELECT_FILTERING;
        List<String> list0 = Locale.filterTags((List<Locale.LanguageRange>) stack0, (Collection<String>) linkedHashSet0, locale_FilteringMode0);
        boolean boolean0 = sCIMDataBinder0.output(list0, list0, "f3:");
        assertTrue(boolean0);
    }

    @Test(timeout = 4000)
    public void test05() throws Throwable {
        SCIMDataBinder.filter2JexlExpression("M*`fgjbnZ");
        SCIMConfManager sCIMConfManager0 = SCIMPool.configurationManager();
        UserLogicOp userLogicOp0 = mock(UserLogicOp.class);
        AuthDataAccessor authDataAccessor0 = mock(AuthDataAccessor.class);
        GroupDAO groupDAO0 = mock(GroupDAO.class);
        JexlTools jexlTools0 = mock(JexlTools.class);
        SCIMDataBinder sCIMDataBinder0 = new SCIMDataBinder(sCIMConfManager0, userLogicOp0, authDataAccessor0, groupDAO0, jexlTools0);
        UserTO userTO0 = SCIMPool.userTO();
        UserUR userUR0 = new UserUR();
        StringReplacePatchItem stringReplacePatchItem0 = mock(StringReplacePatchItem.class);
        userUR0.setuManager(stringReplacePatchItem0);
        SCIMPatchOperation sCIMPatchOperation0 = SCIMPool.replaceWorkEmail();
        sCIMDataBinder0.setAttribute(userTO0, userUR0, "9S4CpKo/*vAAute", "M*`fgjbnZ", sCIMPatchOperation0);
        UserTO userTO1 = SCIMPool.suspendedUserTO();
        SCIMPatchOp sCIMPatchOp0 = SCIMPool.replaceUser();
        sCIMDataBinder0.toUserUpdate(userTO1, sCIMPatchOp0);
        TreeSet<AttrPatch> treeSet0 = new TreeSet<AttrPatch>();
        List<SCIMComplexConf<JsonToken>> list0 = (List<SCIMComplexConf<JsonToken>>) mock(List.class);
        doReturn((Stream) null).when(list0).stream();
        assertThrownBy(SCIMDataBinder.class, NullPointerException.class,
                () -> sCIMDataBinder0.setAttribute((Set<AttrPatch>) treeSet0, list0, sCIMPatchOperation0));
    }

    @Test(timeout = 4000)
    public void test06() throws Throwable {
        SCIMPool.unknown();
        SCIMConfManager sCIMConfManager0 = SCIMPool.configurationManager();
        UserLogicOp userLogicOp0 = mock(UserLogicOp.class);
        AuthDataAccessor authDataAccessor0 = mock(AuthDataAccessor.class);
        GroupDAO groupDAO0 = mock(GroupDAO.class);
        JexlTools jexlTools0 = mock(JexlTools.class);
        SCIMDataBinder sCIMDataBinder0 = new SCIMDataBinder(sCIMConfManager0, userLogicOp0, authDataAccessor0, groupDAO0, jexlTools0);
        UserUR userUR0 = new UserUR();
        Set<AttrPatch> set0 = userUR0.getPlainAttrs();
        List<SCIMComplexConf<JsonToken>> list0 = (List<SCIMComplexConf<JsonToken>>) mock(List.class);
        List<SCIMComplexValue> list1 = (List<SCIMComplexValue>) mock(List.class);
        doReturn((Stream) null).when(list1).stream();
        PatchOp patchOp0 = PatchOp.add;
        assertThrownBy(SCIMDataBinder.class, NullPointerException.class,
                () -> sCIMDataBinder0.setAttribute(set0, list0, list1, patchOp0));
    }

    @Test(timeout = 4000)
    public void test07() throws Throwable {
        SCIMConfManager sCIMConfManager0 = SCIMPool.configurationManager();
        UserLogicOp userLogicOp0 = mock(UserLogicOp.class);
        AuthDataAccessor authDataAccessor0 = mock(AuthDataAccessor.class);
        GroupDAO groupDAO0 = mock(GroupDAO.class);
        JexlTools jexlTools0 = mock(JexlTools.class);
        SCIMDataBinder sCIMDataBinder0 = new SCIMDataBinder(sCIMConfManager0, userLogicOp0, authDataAccessor0, groupDAO0, jexlTools0);
        SCIMPatchOperation sCIMPatchOperation0 = SCIMPool.replaceWorkEmail();
        AnyObjectTO anyObjectTO0 = SCIMPool.sensorTO();
        anyObjectTO0.setType("M*`fgjbnZ");
        AnyObjectUR anyObjectUR0 = sCIMDataBinder0.toAnyObjectUR(anyObjectTO0, sCIMPatchOperation0);
        assertTrue(anyObjectUR0.isEmpty());
    }

    @Test(timeout = 4000)
    public void test08() throws Throwable {
        SCIMConfManager sCIMConfManager0 = SCIMPool.configurationManager();
        UserLogicOp userLogicOp0 = mock(UserLogicOp.class);
        AuthDataAccessor authDataAccessor0 = mock(AuthDataAccessor.class);
        GroupDAO groupDAO0 = mock(GroupDAO.class);
        JexlTools jexlTools0 = mock(JexlTools.class);
        SCIMDataBinder sCIMDataBinder0 = new SCIMDataBinder(sCIMConfManager0, userLogicOp0, authDataAccessor0, groupDAO0, jexlTools0);
        SCIMPatchOperation sCIMPatchOperation0 = new SCIMPatchOperation();
        AnyObjectTO anyObjectTO0 = mock(AnyObjectTO.class);
        assertThrownBy(SCIMDataBinder.class, UnsupportedOperationException.class,
                () -> sCIMDataBinder0.toAnyObjectUR(anyObjectTO0, sCIMPatchOperation0));
    }

    @Test(timeout = 4000)
    public void test09() throws Throwable {
        SCIMConfManager sCIMConfManager0 = SCIMPool.configurationManager();
        UserLogicOp userLogicOp0 = mock(UserLogicOp.class);
        AuthDataAccessor authDataAccessor0 = mock(AuthDataAccessor.class);
        GroupDAO groupDAO0 = mock(GroupDAO.class);
        JexlTools jexlTools0 = mock(JexlTools.class);
        SCIMDataBinder sCIMDataBinder0 = new SCIMDataBinder(sCIMConfManager0, userLogicOp0, authDataAccessor0, groupDAO0, jexlTools0);
        AnyObjectTO anyObjectTO0 = SCIMPool.sensorTO();
        LinkedList<String> linkedList0 = new LinkedList<String>();
        linkedList0.offer("Z");
        ArrayList<String> arrayList0 = new ArrayList<String>();
        SCIMAnyObject sCIMAnyObject0 = sCIMDataBinder0.toSCIMAnyObject(anyObjectTO0, "+w5uX[ym>", linkedList0, arrayList0);
        assertEquals(1, linkedList0.size());

        AnyObjectTO anyObjectTO1 = sCIMDataBinder0.toAnyObjectTO(sCIMAnyObject0, true);
        assertEquals("/", anyObjectTO1.getRealm());
    }

    @Test(timeout = 4000)
    public void test10() throws Throwable {
        SCIMConfManager sCIMConfManager0 = SCIMPool.configurationManager();
        UserLogicOp userLogicOp0 = mock(UserLogicOp.class);
        AuthDataAccessor authDataAccessor0 = mock(AuthDataAccessor.class);
        GroupDAO groupDAO0 = mock(GroupDAO.class);
        JexlTools jexlTools0 = mock(JexlTools.class);
        SCIMDataBinder sCIMDataBinder0 = new SCIMDataBinder(sCIMConfManager0, userLogicOp0, authDataAccessor0, groupDAO0, jexlTools0);
        AnyObjectTO anyObjectTO0 = SCIMPool.sensorTO();
        LinkedList<String> linkedList0 = new LinkedList<String>();
        SCIMAnyObject sCIMAnyObject0 = sCIMDataBinder0.toSCIMAnyObject(anyObjectTO0, "+w5uX[ym>", linkedList0, linkedList0);
        assertEquals("urn:ietf:params:scim:schemas:extension:syncope:2.0:SENSOR", sCIMAnyObject0.getExtensionUrn());

        sCIMAnyObject0.setExtensionUrn("nickName");
        AnyObjectTO anyObjectTO1 = sCIMDataBinder0.toAnyObjectTO(sCIMAnyObject0, false);
        assertEquals("/", anyObjectTO1.getRealm());
    }

    @Test(timeout = 4000)
    public void test11() throws Throwable {
        SCIMConfManager sCIMConfManager0 = SCIMPool.configurationManager();
        UserLogicOp userLogicOp0 = mock(UserLogicOp.class);
        AuthDataAccessor authDataAccessor0 = mock(AuthDataAccessor.class);
        GroupDAO groupDAO0 = mock(GroupDAO.class);
        JexlTools jexlTools0 = mock(JexlTools.class);
        SCIMDataBinder sCIMDataBinder0 = new SCIMDataBinder(sCIMConfManager0, userLogicOp0, authDataAccessor0, groupDAO0, jexlTools0);
        GroupTO groupTO0 = SCIMPool.groupTO();
        SCIMPatchOperation sCIMPatchOperation0 = mock(SCIMPatchOperation.class);
        doReturn((SCIMPatchPath) null).when(sCIMPatchOperation0).getPath();
        assertThrownBy(SCIMDataBinder.class, UnsupportedOperationException.class,
                () -> sCIMDataBinder0.toGroupUR(groupTO0, sCIMPatchOperation0));
    }

    @Test(timeout = 4000)
    public void test12() throws Throwable {
        SCIMConfManager sCIMConfManager0 = SCIMPool.configurationManager();
        UserLogicOp userLogicOp0 = mock(UserLogicOp.class);
        AuthDataAccessor authDataAccessor0 = mock(AuthDataAccessor.class);
        GroupDAO groupDAO0 = mock(GroupDAO.class);
        JexlTools jexlTools0 = mock(JexlTools.class);
        SCIMDataBinder sCIMDataBinder0 = new SCIMDataBinder(sCIMConfManager0, userLogicOp0, authDataAccessor0, groupDAO0, jexlTools0);
        SCIMPatchOperation sCIMPatchOperation0 = SCIMPool.replaceWorkEmail();
        GroupTO groupTO0 = SCIMPool.groupTO();
        GroupUR groupUR0 = sCIMDataBinder0.toGroupUR(groupTO0, sCIMPatchOperation0);
        assertTrue(groupUR0.isEmpty());
    }

    @Test(timeout = 4000)
    public void test13() throws Throwable {
        SCIMConfManager sCIMConfManager0 = SCIMPool.configurationManager();
        UserLogicOp userLogicOp0 = mock(UserLogicOp.class);
        AuthDataAccessor authDataAccessor0 = mock(AuthDataAccessor.class);
        GroupDAO groupDAO0 = mock(GroupDAO.class);
        JexlTools jexlTools0 = mock(JexlTools.class);
        SCIMDataBinder sCIMDataBinder0 = new SCIMDataBinder(sCIMConfManager0, userLogicOp0, authDataAccessor0, groupDAO0, jexlTools0);
        SCIMGroup sCIMGroup0 = mock(SCIMGroup.class);
        doReturn((SCIMExtensionInfo) null).when(sCIMGroup0).getExtensionInfo();
        doReturn((String) null).when(sCIMGroup0).getDisplayName();
        doReturn((String) null).when(sCIMGroup0).getExternalId();
        doReturn((String) null).when(sCIMGroup0).getId();
        GroupTO groupTO0 = sCIMDataBinder0.toGroupTO(sCIMGroup0, false);
        assertEquals("/", groupTO0.getRealm());
    }

    @Test(timeout = 4000)
    public void test14() throws Throwable {
        SCIMConfManager sCIMConfManager0 = SCIMPool.configurationManager();
        UserLogicOp userLogicOp0 = mock(UserLogicOp.class);
        AuthDataAccessor authDataAccessor0 = mock(AuthDataAccessor.class);
        GroupDAO groupDAO0 = mock(GroupDAO.class);
        JexlTools jexlTools0 = mock(JexlTools.class);
        SCIMDataBinder sCIMDataBinder0 = new SCIMDataBinder(sCIMConfManager0, userLogicOp0, authDataAccessor0, groupDAO0, jexlTools0);
        SCIMGroup sCIMGroup0 = SCIMPool.groupWithoutSchemas();
        assertThrownBy(SCIMDataBinder.class, RuntimeException.class,
                () -> sCIMDataBinder0.toGroupCR(sCIMGroup0));
    }

    @Test(timeout = 4000)
    public void test15() throws Throwable {
        SCIMDataBinder.filter2JexlExpression("M*`fgjbnZ");
        SCIMConfManager sCIMConfManager0 = SCIMPool.configurationManager();
        Page<UserTO> page0 = (Page<UserTO>) mock(Page.class);
        doReturn(1L).when(page0).getTotalElements();
        UserLogicOp userLogicOp0 = mock(UserLogicOp.class);
        doReturn(page0).when(userLogicOp0).search(any(org.apache.syncope.core.persistence.api.dao.search.SearchCond.class), any(org.springframework.data.domain.Pageable.class), anyString(), anyBoolean(), anyBoolean());
        AuthDataAccessor authDataAccessor0 = mock(AuthDataAccessor.class);
        Group group0 = mock(Group.class);
        Optional<Group> optional0 = Optional.ofNullable(group0);
        GroupDAO groupDAO0 = mock(GroupDAO.class);
        doReturn(optional0).when(groupDAO0).findById(anyString());
        doReturn((List) null).when(groupDAO0).findUMemberships(any(org.apache.syncope.core.persistence.api.entity.group.Group.class), any(org.springframework.data.domain.Pageable.class));
        JexlTools jexlTools0 = mock(JexlTools.class);
        SCIMDataBinder sCIMDataBinder0 = new SCIMDataBinder(sCIMConfManager0, userLogicOp0, authDataAccessor0, groupDAO0, jexlTools0);
        GroupTO groupTO0 = SCIMPool.groupTO();
        Stack<String> stack0 = new Stack<String>();
        assertThrownBy(SCIMDataBinder.class, NullPointerException.class,
                () -> sCIMDataBinder0.toSCIMGroup(groupTO0, "M*`fgjbnZ", stack0, stack0));
    }

    @Test(timeout = 4000)
    public void test16() throws Throwable {
        SCIMConfManager sCIMConfManager0 = SCIMPool.configurationManager();
        UserLogicOp userLogicOp0 = mock(UserLogicOp.class);
        AuthDataAccessor authDataAccessor0 = mock(AuthDataAccessor.class);
        GroupDAO groupDAO0 = mock(GroupDAO.class);
        JexlTools jexlTools0 = mock(JexlTools.class);
        SCIMDataBinder sCIMDataBinder0 = new SCIMDataBinder(sCIMConfManager0, userLogicOp0, authDataAccessor0, groupDAO0, jexlTools0);
        UserTO userTO0 = SCIMPool.userTO();
        UserUR userUR0 = new UserUR();
        SCIMPatchOperation sCIMPatchOperation0 = SCIMPool.replaceWorkEmail();
        sCIMDataBinder0.setAttribute(userTO0, userUR0, "9S4CpKo/*vAAute", "h{7YWz5esr8F0pHR*9", sCIMPatchOperation0);
        UserTO userTO1 = SCIMPool.suspendedUserTO();
        SCIMPatchOp sCIMPatchOp0 = SCIMPool.replaceUser();
        sCIMDataBinder0.toUserUpdate(userTO1, sCIMPatchOp0);
        AnyObjectTO anyObjectTO0 = SCIMPool.sensorTO();
        BigInteger bigInteger0 = mock(BigInteger.class);
        BigIntegerNode bigIntegerNode0 = BigIntegerNode.valueOf(bigInteger0);
        LinkedList<String> linkedList0 = new LinkedList<String>();
        List<String> list0 = bigIntegerNode0.findValuesAsText("nickName", (List<String>) linkedList0);
        Iterator<String> iterator0 = (Iterator<String>) mock(Iterator.class);
        List<String> list1 = (List<String>) mock(List.class);
        doReturn(false).when(list1).isEmpty();
        doReturn((-3091)).when(list1).size();
        SCIMAnyObject sCIMAnyObject0 = sCIMDataBinder0.toSCIMAnyObject(anyObjectTO0, "+w5uX[ym>", list0, list1);
        Set<AttrPatch> set0 = (Set<AttrPatch>) mock(Set.class);
        doReturn(false).when(set0).add(any(org.apache.syncope.common.lib.request.AttrPatch.class));
        sCIMDataBinder0.setAttribute(set0, "9S4CpKo/*vAAute", sCIMPatchOperation0);
        bigIntegerNode0.optional("nickName");
        sCIMDataBinder0.setAttribute(anyObjectTO0, "z0+5S`X5KYU_", "honorificPrefix");
        AnyObjectTO anyObjectTO1 = sCIMDataBinder0.toAnyObjectTO(sCIMAnyObject0, false);
        SCIMDataBinder.filter2JexlExpression("honorificPrefix");
        sCIMDataBinder0.toAnyObjectUR(anyObjectTO1, sCIMPatchOperation0);
        GroupTO groupTO0 = mock(GroupTO.class);
        doReturn((OffsetDateTime) null).when(groupTO0).getCreationDate();
        doReturn((String) null).when(groupTO0).getETagValue();
        doReturn((String) null).when(groupTO0).getKey();
        doReturn((OffsetDateTime) null).when(groupTO0).getLastChangeDate();
        doReturn((Set) null).when(groupTO0).getPlainAttrs();
        doReturn((String) null).when(groupTO0).getName();
        assertThrownBy(EntityTOUtils.class, NullPointerException.class,
                () -> sCIMDataBinder0.toSCIMGroup(groupTO0, "honorificPrefix", linkedList0, linkedList0));
    }

    @Test(timeout = 4000)
    public void test17() throws Throwable {
        SCIMConfManager sCIMConfManager0 = SCIMPool.configurationManager();
        UserLogicOp userLogicOp0 = mock(UserLogicOp.class);
        AuthDataAccessor authDataAccessor0 = mock(AuthDataAccessor.class);
        GroupDAO groupDAO0 = mock(GroupDAO.class);
        JexlTools jexlTools0 = mock(JexlTools.class);
        SCIMDataBinder sCIMDataBinder0 = new SCIMDataBinder(sCIMConfManager0, userLogicOp0, authDataAccessor0, groupDAO0, jexlTools0);
        GroupTO groupTO0 = SCIMPool.groupTO();
        // Riproduce gli alias di Windows-1252 del JDK 8 nell'ordine del test originale.
        Vector<String> vector0 = new Vector<>(Arrays.asList("cp5348", "cp1252"));
        vector0.retainAll(Charset.forName("windows-1252").aliases());
        sCIMDataBinder0.toSCIMGroup(groupTO0, "M*`fgjbnZ", vector0, vector0);
        assertEquals(2, vector0.size());
        assertEquals("[cp5348, cp1252]", vector0.toString());
    }

    @Test(timeout = 4000)
    public void test18() throws Throwable {
        SCIMConfManager sCIMConfManager0 = SCIMPool.configurationManager();
        Page<UserTO> page0 = (Page<UserTO>) mock(Page.class);
        doReturn(2006L).when(page0).getTotalElements();
        UserLogicOp userLogicOp0 = mock(UserLogicOp.class);
        doReturn(page0).when(userLogicOp0).search(any(org.apache.syncope.core.persistence.api.dao.search.SearchCond.class), any(org.springframework.data.domain.Pageable.class), anyString(), anyBoolean(), anyBoolean());
        AuthDataAccessor authDataAccessor0 = mock(AuthDataAccessor.class);
        Optional<Group> optional0 = Optional.empty();
        GroupDAO groupDAO0 = mock(GroupDAO.class);
        doReturn(optional0).when(groupDAO0).findById(anyString());
        JexlTools jexlTools0 = mock(JexlTools.class);
        SCIMDataBinder sCIMDataBinder0 = new SCIMDataBinder(sCIMConfManager0, userLogicOp0, authDataAccessor0, groupDAO0, jexlTools0);
        SCIMGroup sCIMGroup0 = SCIMPool.groupExtensionOnly();
        GroupTO groupTO0 = sCIMDataBinder0.toGroupTO(sCIMGroup0, false);
        Stack<String> stack0 = new Stack<String>();
        assertThrownBy(SCIMDataBinder.class, RuntimeException.class,
                () -> sCIMDataBinder0.toSCIMGroup(groupTO0, "M*`fgjbnZ", stack0, stack0));
    }

    @Test(timeout = 4000)
    public void test19() throws Throwable {
        SCIMConfManager sCIMConfManager0 = SCIMPool.configurationManager();
        UserLogicOp userLogicOp0 = mock(UserLogicOp.class);
        AuthDataAccessor authDataAccessor0 = mock(AuthDataAccessor.class);
        GroupDAO groupDAO0 = mock(GroupDAO.class);
        JexlTools jexlTools0 = mock(JexlTools.class);
        SCIMDataBinder sCIMDataBinder0 = new SCIMDataBinder(sCIMConfManager0, userLogicOp0, authDataAccessor0, groupDAO0, jexlTools0);
        SCIMPatchOperation sCIMPatchOperation0 = SCIMPool.replaceWorkEmail();
        LinkedHashSet<AttrPatch> linkedHashSet0 = new LinkedHashSet<AttrPatch>();
        SCIMUserAddressConf sCIMUserAddressConf0 = new SCIMUserAddressConf();
        sCIMDataBinder0.setAttribute(linkedHashSet0, sCIMUserAddressConf0, sCIMPatchOperation0);
        assertNull(sCIMUserAddressConf0.getRegion());
    }

    @Test(timeout = 4000)
    public void test20() throws Throwable {
        SCIMConfManager sCIMConfManager0 = SCIMPool.configurationManager();
        UserTO userTO0 = SCIMPool.suspendedUserTO();
        UserLogicOp userLogicOp0 = mock(UserLogicOp.class);
        doReturn(userTO0).when(userLogicOp0).read(anyString());
        Set<SyncopeGrantedAuthority> set0 = (Set<SyncopeGrantedAuthority>) mock(Set.class);
        AuthDataAccessor authDataAccessor0 = mock(AuthDataAccessor.class);
        doReturn(set0).when(authDataAccessor0).getAuthorities(anyString(), anyString());
        GroupDAO groupDAO0 = mock(GroupDAO.class);
        JexlTools jexlTools0 = mock(JexlTools.class);
        SCIMDataBinder sCIMDataBinder0 = new SCIMDataBinder(sCIMConfManager0, userLogicOp0, authDataAccessor0, groupDAO0, jexlTools0);
        UserUR userUR0 = new UserUR();
        LinkedList<String> linkedList0 = new LinkedList<String>();
        SCIMUser sCIMUser0 = sCIMDataBinder0.toSCIMUser(userTO0, "nickName", linkedList0, linkedList0);
        SCIMPatchOperation sCIMPatchOperation0 = SCIMPool.removeExternalId();
        sCIMDataBinder0.populateUserUR(userUR0, userTO0, sCIMUser0, linkedList0, sCIMPatchOperation0);
        assertFalse(sCIMUser0.getActive());
    }

    @Test(timeout = 4000)
    public void test21() throws Throwable {
        SCIMConfManager sCIMConfManager0 = SCIMPool.configurationManager();
        UserLogicOp userLogicOp0 = mock(UserLogicOp.class);
        AuthDataAccessor authDataAccessor0 = mock(AuthDataAccessor.class);
        GroupDAO groupDAO0 = mock(GroupDAO.class);
        JexlTools jexlTools0 = mock(JexlTools.class);
        SCIMDataBinder sCIMDataBinder0 = new SCIMDataBinder(sCIMConfManager0, userLogicOp0, authDataAccessor0, groupDAO0, jexlTools0);
        UserTO userTO0 = SCIMPool.userTO();
        UserUR userUR0 = new UserUR();
        SCIMPatchOperation sCIMPatchOperation0 = SCIMPool.replaceWorkEmail();
        sCIMDataBinder0.setAttribute(userTO0, userUR0, "9S4CpKo/*vAAute", "M*`fgjbnZ", sCIMPatchOperation0);
        sCIMDataBinder0.setAttribute(userTO0, userUR0, "9S4CpKo/*vAAute", "Bsiy", sCIMPatchOperation0);
        assertFalse(userUR0.isEmpty());
    }

    @Test(timeout = 4000)
    public void test22() throws Throwable {
        SCIMConfManager sCIMConfManager0 = SCIMPool.configurationManager();
        UserLogicOp userLogicOp0 = mock(UserLogicOp.class);
        AuthDataAccessor authDataAccessor0 = mock(AuthDataAccessor.class);
        GroupDAO groupDAO0 = mock(GroupDAO.class);
        JexlTools jexlTools0 = mock(JexlTools.class);
        SCIMDataBinder sCIMDataBinder0 = new SCIMDataBinder(sCIMConfManager0, userLogicOp0, authDataAccessor0, groupDAO0, jexlTools0);
        UserTO userTO0 = SCIMPool.userTO();
        SCIMPatchOperation sCIMPatchOperation0 = SCIMPool.replaceWorkEmail();
        sCIMDataBinder0.setAttribute(userTO0, (UserUR) null, (String) null, "M*`fgjbnZ", sCIMPatchOperation0);
        assertNull(userTO0.getLastChangeContext());
    }

    @Test(timeout = 4000)
    public void test23() throws Throwable {
        SCIMConfManager sCIMConfManager0 = SCIMPool.configurationManager();
        UserLogicOp userLogicOp0 = mock(UserLogicOp.class);
        AuthDataAccessor authDataAccessor0 = mock(AuthDataAccessor.class);
        GroupDAO groupDAO0 = mock(GroupDAO.class);
        JexlTools jexlTools0 = mock(JexlTools.class);
        SCIMDataBinder sCIMDataBinder0 = new SCIMDataBinder(sCIMConfManager0, userLogicOp0, authDataAccessor0, groupDAO0, jexlTools0);
        UserTO userTO0 = SCIMPool.userTO();
        LinkedList<String> linkedList0 = new LinkedList<String>();
        linkedList0.offer("Z");
        SCIMUser sCIMUser0 = sCIMDataBinder0.toSCIMUser(userTO0, "+w5uX[ym>", linkedList0, linkedList0);
        UserCR userCR0 = sCIMDataBinder0.toUserCR(sCIMUser0);
        assertEquals("/", userCR0.getRealm());
        assertFalse(userCR0.requiresApproval());
        assertTrue(sCIMUser0.getActive());
    }

    @Test(timeout = 4000)
    public void test24() throws Throwable {
        SCIMConfManager sCIMConfManager0 = SCIMPool.configurationManager();
        UserLogicOp userLogicOp0 = mock(UserLogicOp.class);
        AuthDataAccessor authDataAccessor0 = mock(AuthDataAccessor.class);
        GroupDAO groupDAO0 = mock(GroupDAO.class);
        JexlTools jexlTools0 = mock(JexlTools.class);
        SCIMDataBinder sCIMDataBinder0 = new SCIMDataBinder(sCIMConfManager0, userLogicOp0, authDataAccessor0, groupDAO0, jexlTools0);
        SCIMUser sCIMUser0 = SCIMPool.plainUserEnterprise();
        assertThrownBy(SCIMDataBinder.class, RuntimeException.class,
                () -> sCIMDataBinder0.toUserTO(sCIMUser0, true));
    }

    @Test(timeout = 4000)
    public void test25() throws Throwable {
        UserLogicOp userLogicOp0 = mock(UserLogicOp.class);
        AuthDataAccessor authDataAccessor0 = mock(AuthDataAccessor.class);
        GroupDAO groupDAO0 = mock(GroupDAO.class);
        JexlTools jexlTools0 = mock(JexlTools.class);
        ConfParamOps confParamOps0 = mock(ConfParamOps.class);
        doReturn((Object) null).when(confParamOps0).get(anyString(), anyString(), nullable(java.lang.Object.class), nullable(java.lang.Class.class));
        SchemaLogic schemaLogic0 = mock(SchemaLogic.class);
        doReturn((SchemaTO) null).when(schemaLogic0).read(any(org.apache.syncope.common.lib.types.SchemaType.class), anyString());
        SCIMConfManager sCIMConfManager0 = new SCIMConfManager(confParamOps0, schemaLogic0);
        SCIMDataBinder sCIMDataBinder0 = new SCIMDataBinder(sCIMConfManager0, userLogicOp0, authDataAccessor0, groupDAO0, jexlTools0);
        SCIMUser sCIMUser0 = SCIMPool.plainUserBothSchemas();
        UserTO userTO0 = sCIMDataBinder0.toUserTO(sCIMUser0, false);
        assertEquals("/", userTO0.getRealm());
    }

    @Test(timeout = 4000)
    public void test26() throws Throwable {
        SCIMConfManager sCIMConfManager0 = SCIMPool.configurationManager();
        UserLogicOp userLogicOp0 = mock(UserLogicOp.class);
        AuthDataAccessor authDataAccessor0 = mock(AuthDataAccessor.class);
        GroupDAO groupDAO0 = mock(GroupDAO.class);
        JexlTools jexlTools0 = mock(JexlTools.class);
        SCIMDataBinder sCIMDataBinder0 = new SCIMDataBinder(sCIMConfManager0, userLogicOp0, authDataAccessor0, groupDAO0, jexlTools0);
        UserTO userTO0 = SCIMPool.userTO();
        UserUR userUR0 = new UserUR();
        SCIMPatchOperation sCIMPatchOperation0 = SCIMPool.replaceWorkEmail();
        LinkedList<String> linkedList0 = new LinkedList<String>();
        SCIMUser sCIMUser0 = mock(SCIMUser.class);
        doReturn((String) null).when(sCIMUser0).getDisplayName();
        doReturn((String) null).when(sCIMUser0).getExternalId();
        doReturn((List) null).when(sCIMUser0).getEmails();
        doReturn((String) null).when(sCIMUser0).getLocale();
        doReturn((SCIMUserName) null).when(sCIMUser0).getName();
        doReturn((String) null).when(sCIMUser0).getNickName();
        doReturn((String) null).when(sCIMUser0).getPassword();
        doReturn((String) null).when(sCIMUser0).getPreferredLanguage();
        doReturn((String) null).when(sCIMUser0).getProfileUrl();
        doReturn((String) null).when(sCIMUser0).getTimezone();
        doReturn((String) null).when(sCIMUser0).getTitle();
        doReturn((String) null).when(sCIMUser0).getUserName();
        doReturn((String) null).when(sCIMUser0).getUserType();
        assertThrownBy(SCIMDataBinder.class, NullPointerException.class,
                () -> sCIMDataBinder0.populateUserUR(userUR0, userTO0, sCIMUser0, linkedList0, sCIMPatchOperation0));
    }

    @Test(timeout = 4000)
    public void test27() throws Throwable {
        SCIMConfManager sCIMConfManager0 = SCIMPool.configurationManager();
        UserLogicOp userLogicOp0 = mock(UserLogicOp.class);
        AuthDataAccessor authDataAccessor0 = mock(AuthDataAccessor.class);
        GroupDAO groupDAO0 = mock(GroupDAO.class);
        JexlTools jexlTools0 = mock(JexlTools.class);
        SCIMDataBinder sCIMDataBinder0 = new SCIMDataBinder(sCIMConfManager0, userLogicOp0, authDataAccessor0, groupDAO0, jexlTools0);
        UserTO userTO0 = SCIMPool.userTO();
        UserUR userUR0 = new UserUR();
        SCIMPatchOperation sCIMPatchOperation0 = SCIMPool.replaceWorkEmail();
        SCIMUser sCIMUser0 = SCIMPool.plainUserInvalidSchema();
        LinkedBlockingDeque<String> linkedBlockingDeque0 = new LinkedBlockingDeque<String>();
        sCIMDataBinder0.populateUserUR(userUR0, userTO0, sCIMUser0, linkedBlockingDeque0, sCIMPatchOperation0);
        assertNull(userTO0.getuManager());
    }

    @Test(timeout = 4000)
    public void test28() throws Throwable {
        SCIMConfManager sCIMConfManager0 = SCIMPool.configurationManager();
        UserLogicOp userLogicOp0 = mock(UserLogicOp.class);
        AuthDataAccessor authDataAccessor0 = mock(AuthDataAccessor.class);
        GroupDAO groupDAO0 = mock(GroupDAO.class);
        JexlTools jexlTools0 = mock(JexlTools.class);
        SCIMDataBinder sCIMDataBinder0 = new SCIMDataBinder(sCIMConfManager0, userLogicOp0, authDataAccessor0, groupDAO0, jexlTools0);
        SCIMAnyObject sCIMAnyObject0 = SCIMPool.sensor();
        AnyObjectCR anyObjectCR0 = sCIMDataBinder0.toAnyObjectCR(sCIMAnyObject0);
        assertEquals("/", anyObjectCR0.getRealm());
        assertEquals("Laser", anyObjectCR0.getName());
        assertEquals("SENSOR", anyObjectCR0.getType());
    }

    @Test(timeout = 4000)
    public void test29() throws Throwable {
        SCIMConfManager sCIMConfManager0 = SCIMPool.configurationManager();
        UserLogicOp userLogicOp0 = mock(UserLogicOp.class);
        AuthDataAccessor authDataAccessor0 = mock(AuthDataAccessor.class);
        GroupDAO groupDAO0 = mock(GroupDAO.class);
        JexlTools jexlTools0 = mock(JexlTools.class);
        GroupTO groupTO0 = mock(GroupTO.class);
        SCIMDataBinder sCIMDataBinder0 = new SCIMDataBinder(sCIMConfManager0, userLogicOp0, authDataAccessor0, groupDAO0, jexlTools0);
        sCIMDataBinder0.setAttribute(groupTO0, (String) null, "phoneNumber");
    }

    @Test(timeout = 4000)
    public void test30() throws Throwable {
        SCIMConfManager sCIMConfManager0 = SCIMPool.configurationManager();
        UserLogicOp userLogicOp0 = mock(UserLogicOp.class);
        doReturn((AnyTO) null).when(userLogicOp0).read(anyString());
        AuthDataAccessor authDataAccessor0 = mock(AuthDataAccessor.class);
        doReturn((Set) null).when(authDataAccessor0).getAuthorities(anyString(), anyString());
        GroupDAO groupDAO0 = mock(GroupDAO.class);
        JexlTools jexlTools0 = mock(JexlTools.class);
        SCIMDataBinder sCIMDataBinder0 = new SCIMDataBinder(sCIMConfManager0, userLogicOp0, authDataAccessor0, groupDAO0, jexlTools0);
        UserTO userTO0 = SCIMPool.userTO();
        LinkedList<String> linkedList0 = new LinkedList<String>();
        SCIMUser sCIMUser0 = sCIMDataBinder0.toSCIMUser(userTO0, "+w5uX[ym>", linkedList0, linkedList0);
        assertEquals(0, linkedList0.size());

        UserCR userCR0 = sCIMDataBinder0.toUserCR(sCIMUser0);
        assertTrue(userCR0.requiresApproval());
        assertTrue(sCIMUser0.getActive());
        assertEquals("mario.rossi", userCR0.getUsername());
        assertEquals("/", userCR0.getRealm());
    }

    @Test(timeout = 4000)
    public void test31() throws Throwable {
        SCIMConfManager sCIMConfManager0 = SCIMPool.configurationManager();
        UserTO userTO0 = mock(UserTO.class);
        doReturn((String) null).when(userTO0).getKey();
        doReturn((Optional) null).when(userTO0).getPlainAttr(anyString());
        UserLogicOp userLogicOp0 = mock(UserLogicOp.class);
        doReturn(userTO0).when(userLogicOp0).read(anyString());
        Set<SyncopeGrantedAuthority> set0 = (Set<SyncopeGrantedAuthority>) mock(Set.class);
        AuthDataAccessor authDataAccessor0 = mock(AuthDataAccessor.class);
        doReturn(set0).when(authDataAccessor0).getAuthorities(anyString(), anyString());
        GroupDAO groupDAO0 = mock(GroupDAO.class);
        JexlTools jexlTools0 = mock(JexlTools.class);
        SCIMDataBinder sCIMDataBinder0 = new SCIMDataBinder(sCIMConfManager0, userLogicOp0, authDataAccessor0, groupDAO0, jexlTools0);
        UserTO userTO1 = SCIMPool.userTO();
        LinkedList<String> linkedList0 = new LinkedList<String>();
        SCIMUser sCIMUser0 = sCIMDataBinder0.toSCIMUser(userTO1, "nickName", linkedList0, linkedList0);
        assertEquals(0, linkedList0.size());
        assertTrue(sCIMUser0.getActive());
    }

    @Test(timeout = 4000)
    public void test32() throws Throwable {
        SCIMConfManager sCIMConfManager0 = SCIMPool.configurationManager();
        UserLogicOp userLogicOp0 = mock(UserLogicOp.class);
        AuthDataAccessor authDataAccessor0 = mock(AuthDataAccessor.class);
        GroupDAO groupDAO0 = mock(GroupDAO.class);
        JexlTools jexlTools0 = mock(JexlTools.class);
        SCIMDataBinder sCIMDataBinder0 = new SCIMDataBinder(sCIMConfManager0, userLogicOp0, authDataAccessor0, groupDAO0, jexlTools0);
        SCIMPool.userTO();
        SCIMPatchOperation sCIMPatchOperation0 = SCIMPool.replaceWorkEmail();
        UserTO userTO0 = SCIMPool.suspendedUserTO();
        SCIMPatchOp sCIMPatchOp0 = SCIMPool.replaceUser();
        SCIMPatchPath sCIMPatchPath0 = new SCIMPatchPath();
        sCIMPatchOperation0.setPath(sCIMPatchPath0);
        sCIMDataBinder0.toUserUpdate(userTO0, sCIMPatchOp0);
        AnyObjectTO anyObjectTO0 = SCIMPool.sensorTO();
        BigInteger bigInteger0 = mock(BigInteger.class);
        BigIntegerNode bigIntegerNode0 = BigIntegerNode.valueOf(bigInteger0);
        LinkedList<String> linkedList0 = new LinkedList<String>();
        List<String> list0 = bigIntegerNode0.findValuesAsText("nickName", (List<String>) linkedList0);
        Iterator<String> iterator0 = (Iterator<String>) mock(Iterator.class);
        sCIMPatchOperation0.setPath(sCIMPatchPath0);
        List<String> list1 = (List<String>) mock(List.class);
        doReturn(false).when(list1).isEmpty();
        doReturn((-3091)).when(list1).size();
        SCIMAnyObject sCIMAnyObject0 = sCIMDataBinder0.toSCIMAnyObject(anyObjectTO0, "+w5uX[ym>", list0, list1);
        Set<AttrPatch> set0 = (Set<AttrPatch>) mock(Set.class);
        doReturn(false).when(set0).add(any(org.apache.syncope.common.lib.request.AttrPatch.class));
        sCIMDataBinder0.setAttribute(set0, "9S4CpKo/*vAAute", sCIMPatchOperation0);
        bigIntegerNode0.optional("nickName");
        sCIMDataBinder0.setAttribute(anyObjectTO0, "z0+5S`X5KYU_", "honorificPrefix");
        sCIMDataBinder0.toAnyObjectTO(sCIMAnyObject0, false);
        SCIMDataBinder.filter2JexlExpression("honorificPrefix");
        UserTO userTO1 = mock(UserTO.class);
        doReturn((OffsetDateTime) null).when(userTO1).getCreationDate();
        doReturn((String) null).when(userTO1).getETagValue();
        doReturn((String) null).when(userTO1).getKey();
        doReturn((OffsetDateTime) null).when(userTO1).getLastChangeDate();
        doReturn((Set) null).when(userTO1).getPlainAttrs();
        doReturn((String) null).when(userTO1).getUsername();
        doReturn(false).when(userTO1).isSuspended();
        assertThrownBy(EntityTOUtils.class, NullPointerException.class,
                () -> sCIMDataBinder0.toSCIMUser(userTO1, "userType", list0, list0));
    }

    @Test(timeout = 4000)
    public void test33() throws Throwable {
        SCIMConfManager sCIMConfManager0 = SCIMPool.configurationManager();
        UserLogicOp userLogicOp0 = mock(UserLogicOp.class);
        AuthDataAccessor authDataAccessor0 = mock(AuthDataAccessor.class);
        GroupDAO groupDAO0 = mock(GroupDAO.class);
        JexlTools jexlTools0 = mock(JexlTools.class);
        SCIMDataBinder sCIMDataBinder0 = new SCIMDataBinder(sCIMConfManager0, userLogicOp0, authDataAccessor0, groupDAO0, jexlTools0);
        SCIMPatchOp sCIMPatchOp0 = SCIMPool.replaceUser();
        AnyObjectTO anyObjectTO0 = SCIMPool.sensorTO();
        LinkedList<String> linkedList0 = new LinkedList<String>();
        List<String> list0 = sCIMPatchOp0.getSchemas();
        SCIMAnyObject sCIMAnyObject0 = sCIMDataBinder0.toSCIMAnyObject(anyObjectTO0, "9S4CpKo/*vAAute", linkedList0, list0);
        assertEquals(0, linkedList0.size());
        assertEquals("urn:ietf:params:scim:schemas:extension:syncope:2.0:SENSOR", sCIMAnyObject0.getExtensionUrn());
    }

    @Test(timeout = 4000)
    public void test34() throws Throwable {
        String string0 = SCIMDataBinder.filter2JexlExpression("`JsonNode` not of type `ObjectNode` (but ` pr");
        assertEquals("`JsonNode` not of type `ObjectNode` (but not(empty(`))", string0);
    }

    @Test(timeout = 4000)
    public void test35() throws Throwable {
        String string0 = SCIMDataBinder.filter2JexlExpression("Iy( pr");
        assertEquals("not(empty(Iy())", string0);
    }

    @Test(timeout = 4000)
    public void test36() throws Throwable {
        SCIMConfManager sCIMConfManager0 = SCIMPool.configurationManager();
        UserLogicOp userLogicOp0 = mock(UserLogicOp.class);
        AuthDataAccessor authDataAccessor0 = mock(AuthDataAccessor.class);
        GroupDAO groupDAO0 = mock(GroupDAO.class);
        JexlTools jexlTools0 = mock(JexlTools.class);
        SCIMDataBinder sCIMDataBinder0 = new SCIMDataBinder(sCIMConfManager0, userLogicOp0, authDataAccessor0, groupDAO0, jexlTools0);
        SCIMGroup sCIMGroup0 = SCIMPool.groupFull();
        GroupCR groupCR0 = sCIMDataBinder0.toGroupCR(sCIMGroup0);
        assertEquals("Ricerca", groupCR0.getName());
        assertEquals("/", groupCR0.getRealm());
    }

    @Test(timeout = 4000)
    public void test37() throws Throwable {
        SCIMConfManager sCIMConfManager0 = SCIMPool.configurationManager();
        UserLogicOp userLogicOp0 = mock(UserLogicOp.class);
        AuthDataAccessor authDataAccessor0 = mock(AuthDataAccessor.class);
        GroupDAO groupDAO0 = mock(GroupDAO.class);
        JexlTools jexlTools0 = mock(JexlTools.class);
        SCIMDataBinder sCIMDataBinder0 = new SCIMDataBinder(sCIMConfManager0, userLogicOp0, authDataAccessor0, groupDAO0, jexlTools0);
        SCIMAnyObject sCIMAnyObject0 = SCIMPool.unknown();
        assertThrownBy(SCIMDataBinder.class, RuntimeException.class,
                () -> sCIMDataBinder0.toAnyObjectCR(sCIMAnyObject0));
    }
}
