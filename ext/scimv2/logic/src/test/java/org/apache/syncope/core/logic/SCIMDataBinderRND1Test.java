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

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class SCIMDataBinderRND1Test {

    public static boolean debug = false;

    public void assertBooleanArrayEquals(boolean[] expectedArray, boolean[] actualArray) {
        if (expectedArray.length != actualArray.length) {
            throw new AssertionError("Array lengths differ: " + expectedArray.length + " != " + actualArray.length);
        }
        for (int i = 0; i < expectedArray.length; i++) {
            if (expectedArray[i] != actualArray[i]) {
                throw new AssertionError("Arrays differ at index " + i + ": " + expectedArray[i] + " != " + actualArray[i]);
            }
        }
    }

    @Test
    public void test01() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test01");
        java.lang.String str1 = org.apache.syncope.core.logic.SCIMDataBinder.filter2JexlExpression("");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "" + "'", str1, "");
    }

    @Test
    public void test02() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test02");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.ext.scimv2.api.data.SCIMAnyObject sCIMAnyObject6 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.to.AnyObjectTO anyObjectTO8 = sCIMDataBinder5.toAnyObjectTO(sCIMAnyObject6, true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.logic.scim.SCIMConfManager.get()\" because \"this.confManager\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test03() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test03");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.ext.scimv2.api.data.SCIMGroup sCIMGroup6 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.to.GroupTO groupTO8 = sCIMDataBinder5.toGroupTO(sCIMGroup6, false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.logic.scim.SCIMConfManager.get()\" because \"this.confManager\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test04() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test04");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.common.lib.to.AnyObjectTO anyObjectTO6 = null;
        org.apache.syncope.ext.scimv2.api.data.SCIMPatchOperation sCIMPatchOperation7 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.request.AnyObjectUR anyObjectUR8 = sCIMDataBinder5.toAnyObjectUR(anyObjectTO6, sCIMPatchOperation7);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.ext.scimv2.api.data.SCIMPatchOperation.getPath()\" because \"op\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test05");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.ext.scimv2.api.data.SCIMGroup sCIMGroup6 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.request.GroupCR groupCR7 = sCIMDataBinder5.toGroupCR(sCIMGroup6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.logic.scim.SCIMConfManager.get()\" because \"this.confManager\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test06() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test06");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.common.lib.to.GroupTO groupTO6 = null;
        java.lang.String[] strArray10 = new java.lang.String[] { "", "hi!" };
        java.util.ArrayList<java.lang.String> strList11 = new java.util.ArrayList<java.lang.String>();
        boolean boolean12 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList11, strArray10);
        java.lang.String[] strArray15 = new java.lang.String[] { "hi!", "hi!" };
        java.util.ArrayList<java.lang.String> strList16 = new java.util.ArrayList<java.lang.String>();
        boolean boolean17 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList16, strArray15);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.ext.scimv2.api.data.SCIMGroup sCIMGroup18 = sCIMDataBinder5.toSCIMGroup(groupTO6, "", (java.util.List<java.lang.String>) strList11, (java.util.List<java.lang.String>) strList16);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.logic.scim.SCIMConfManager.get()\" because \"this.confManager\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] { "", "hi!" });
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(strArray15);
        org.junit.Assert.assertArrayEquals(strArray15, new java.lang.String[] { "hi!", "hi!" });
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
    }

    @Test
    public void test07() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test07");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.ext.scimv2.api.data.SCIMGroup sCIMGroup6 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.to.GroupTO groupTO8 = sCIMDataBinder5.toGroupTO(sCIMGroup6, true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.logic.scim.SCIMConfManager.get()\" because \"this.confManager\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test08");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.ext.scimv2.api.data.SCIMUser sCIMUser6 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.request.UserCR userCR7 = sCIMDataBinder5.toUserCR(sCIMUser6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.logic.scim.SCIMConfManager.get()\" because \"this.confManager\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test09() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test09");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.common.lib.to.GroupTO groupTO6 = null;
        java.lang.String[] strArray9 = new java.lang.String[] { "hi!" };
        java.util.ArrayList<java.lang.String> strList10 = new java.util.ArrayList<java.lang.String>();
        boolean boolean11 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList10, strArray9);
        java.lang.String[] strArray13 = new java.lang.String[] { "hi!" };
        java.util.ArrayList<java.lang.String> strList14 = new java.util.ArrayList<java.lang.String>();
        boolean boolean15 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList14, strArray13);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.ext.scimv2.api.data.SCIMGroup sCIMGroup16 = sCIMDataBinder5.toSCIMGroup(groupTO6, "", (java.util.List<java.lang.String>) strList10, (java.util.List<java.lang.String>) strList14);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.logic.scim.SCIMConfManager.get()\" because \"this.confManager\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "hi!" });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(strArray13);
        org.junit.Assert.assertArrayEquals(strArray13, new java.lang.String[] { "hi!" });
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
    }

    @Test
    public void test10() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test10");
        java.lang.Object obj0 = new java.lang.Object();
        java.lang.Class<?> wildcardClass1 = obj0.getClass();
        org.junit.Assert.assertNotNull(wildcardClass1);
    }

    @Test
    public void test11() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test11");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.ext.scimv2.api.data.SCIMUser sCIMUser6 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.to.UserTO userTO8 = sCIMDataBinder5.toUserTO(sCIMUser6, true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.logic.scim.SCIMConfManager.get()\" because \"this.confManager\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test12() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test12");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.common.lib.to.UserTO userTO6 = null;
        org.apache.syncope.ext.scimv2.api.data.SCIMPatchOp sCIMPatchOp7 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.lang3.tuple.Pair<java.util.List<org.apache.syncope.common.lib.request.UserUR>, org.apache.syncope.common.lib.request.StatusR> userURListPair8 = sCIMDataBinder5.toUserUpdate(userTO6, sCIMPatchOp7);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.common.lib.to.UserTO.getKey()\" because \"before\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test13() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test13");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.common.lib.to.UserTO userTO6 = null;
        java.lang.String[] strArray10 = new java.lang.String[] { "hi!", "hi!" };
        java.util.ArrayList<java.lang.String> strList11 = new java.util.ArrayList<java.lang.String>();
        boolean boolean12 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList11, strArray10);
        java.lang.String[] strArray14 = new java.lang.String[] { "" };
        java.util.ArrayList<java.lang.String> strList15 = new java.util.ArrayList<java.lang.String>();
        boolean boolean16 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList15, strArray14);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.ext.scimv2.api.data.SCIMUser sCIMUser17 = sCIMDataBinder5.toSCIMUser(userTO6, "hi!", (java.util.List<java.lang.String>) strList11, (java.util.List<java.lang.String>) strList15);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.logic.scim.SCIMConfManager.get()\" because \"this.confManager\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] { "hi!", "hi!" });
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(strArray14);
        org.junit.Assert.assertArrayEquals(strArray14, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test14() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test14");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.common.lib.to.GroupTO groupTO6 = null;
        java.lang.String[] strArray9 = new java.lang.String[] { "" };
        java.util.ArrayList<java.lang.String> strList10 = new java.util.ArrayList<java.lang.String>();
        boolean boolean11 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList10, strArray9);
        java.lang.String[] strArray14 = new java.lang.String[] { "", "hi!" };
        java.util.ArrayList<java.lang.String> strList15 = new java.util.ArrayList<java.lang.String>();
        boolean boolean16 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList15, strArray14);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.ext.scimv2.api.data.SCIMGroup sCIMGroup17 = sCIMDataBinder5.toSCIMGroup(groupTO6, "hi!", (java.util.List<java.lang.String>) strList10, (java.util.List<java.lang.String>) strList15);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.logic.scim.SCIMConfManager.get()\" because \"this.confManager\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(strArray14);
        org.junit.Assert.assertArrayEquals(strArray14, new java.lang.String[] { "", "hi!" });
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test15() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test15");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.common.lib.to.GroupTO groupTO6 = null;
        java.lang.String[] strArray10 = new java.lang.String[] { "hi!", "hi!" };
        java.util.ArrayList<java.lang.String> strList11 = new java.util.ArrayList<java.lang.String>();
        boolean boolean12 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList11, strArray10);
        java.lang.String[] strArray15 = new java.lang.String[] { "", "" };
        java.util.ArrayList<java.lang.String> strList16 = new java.util.ArrayList<java.lang.String>();
        boolean boolean17 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList16, strArray15);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.ext.scimv2.api.data.SCIMGroup sCIMGroup18 = sCIMDataBinder5.toSCIMGroup(groupTO6, "hi!", (java.util.List<java.lang.String>) strList11, (java.util.List<java.lang.String>) strList16);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.logic.scim.SCIMConfManager.get()\" because \"this.confManager\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] { "hi!", "hi!" });
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(strArray15);
        org.junit.Assert.assertArrayEquals(strArray15, new java.lang.String[] { "", "" });
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
    }

    @Test
    public void test16() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test16");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.common.lib.to.UserTO userTO6 = null;
        java.lang.String[] strArray9 = new java.lang.String[] { "" };
        java.util.ArrayList<java.lang.String> strList10 = new java.util.ArrayList<java.lang.String>();
        boolean boolean11 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList10, strArray9);
        java.lang.String[] strArray14 = new java.lang.String[] { "hi!", "hi!" };
        java.util.ArrayList<java.lang.String> strList15 = new java.util.ArrayList<java.lang.String>();
        boolean boolean16 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList15, strArray14);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.ext.scimv2.api.data.SCIMUser sCIMUser17 = sCIMDataBinder5.toSCIMUser(userTO6, "", (java.util.List<java.lang.String>) strList10, (java.util.List<java.lang.String>) strList15);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.logic.scim.SCIMConfManager.get()\" because \"this.confManager\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(strArray14);
        org.junit.Assert.assertArrayEquals(strArray14, new java.lang.String[] { "hi!", "hi!" });
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test17() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test17");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        java.lang.Class<?> wildcardClass6 = sCIMDataBinder5.getClass();
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test18() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test18");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.common.lib.to.AnyObjectTO anyObjectTO6 = null;
        java.lang.String[] strArray10 = new java.lang.String[] { "hi!", "hi!" };
        java.util.ArrayList<java.lang.String> strList11 = new java.util.ArrayList<java.lang.String>();
        boolean boolean12 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList11, strArray10);
        java.lang.String[] strArray15 = new java.lang.String[] { "", "hi!" };
        java.util.ArrayList<java.lang.String> strList16 = new java.util.ArrayList<java.lang.String>();
        boolean boolean17 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList16, strArray15);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.ext.scimv2.api.data.SCIMAnyObject sCIMAnyObject18 = sCIMDataBinder5.toSCIMAnyObject(anyObjectTO6, "", (java.util.List<java.lang.String>) strList11, (java.util.List<java.lang.String>) strList16);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.logic.scim.SCIMConfManager.get()\" because \"this.confManager\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] { "hi!", "hi!" });
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(strArray15);
        org.junit.Assert.assertArrayEquals(strArray15, new java.lang.String[] { "", "hi!" });
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
    }

    @Test
    public void test19() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test19");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.ext.scimv2.api.data.SCIMUser sCIMUser6 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.to.UserTO userTO8 = sCIMDataBinder5.toUserTO(sCIMUser6, false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.logic.scim.SCIMConfManager.get()\" because \"this.confManager\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test20() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test20");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.common.lib.to.UserTO userTO6 = null;
        java.lang.String[] strArray9 = new java.lang.String[] { "hi!" };
        java.util.ArrayList<java.lang.String> strList10 = new java.util.ArrayList<java.lang.String>();
        boolean boolean11 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList10, strArray9);
        java.lang.String[] strArray13 = new java.lang.String[] { "hi!" };
        java.util.ArrayList<java.lang.String> strList14 = new java.util.ArrayList<java.lang.String>();
        boolean boolean15 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList14, strArray13);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.ext.scimv2.api.data.SCIMUser sCIMUser16 = sCIMDataBinder5.toSCIMUser(userTO6, "", (java.util.List<java.lang.String>) strList10, (java.util.List<java.lang.String>) strList14);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.logic.scim.SCIMConfManager.get()\" because \"this.confManager\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "hi!" });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(strArray13);
        org.junit.Assert.assertArrayEquals(strArray13, new java.lang.String[] { "hi!" });
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
    }

    @Test
    public void test21() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test21");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.common.lib.to.GroupTO groupTO6 = null;
        java.lang.String[] strArray10 = new java.lang.String[] { "hi!", "" };
        java.util.ArrayList<java.lang.String> strList11 = new java.util.ArrayList<java.lang.String>();
        boolean boolean12 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList11, strArray10);
        java.lang.String[] strArray15 = new java.lang.String[] { "hi!", "" };
        java.util.ArrayList<java.lang.String> strList16 = new java.util.ArrayList<java.lang.String>();
        boolean boolean17 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList16, strArray15);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.ext.scimv2.api.data.SCIMGroup sCIMGroup18 = sCIMDataBinder5.toSCIMGroup(groupTO6, "hi!", (java.util.List<java.lang.String>) strList11, (java.util.List<java.lang.String>) strList16);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.logic.scim.SCIMConfManager.get()\" because \"this.confManager\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] { "hi!", "" });
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(strArray15);
        org.junit.Assert.assertArrayEquals(strArray15, new java.lang.String[] { "hi!", "" });
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
    }

    @Test
    public void test22() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test22");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.ext.scimv2.api.data.SCIMAnyObject sCIMAnyObject6 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.request.AnyObjectCR anyObjectCR7 = sCIMDataBinder5.toAnyObjectCR(sCIMAnyObject6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.logic.scim.SCIMConfManager.get()\" because \"this.confManager\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test23() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test23");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.common.lib.request.UserUR userUR6 = null;
        org.apache.syncope.common.lib.to.UserTO userTO7 = null;
        org.apache.syncope.ext.scimv2.api.data.SCIMUser sCIMUser8 = null;
        java.lang.String[] strArray11 = new java.lang.String[] { "", "" };
        java.util.ArrayList<java.lang.String> strList12 = new java.util.ArrayList<java.lang.String>();
        boolean boolean13 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList12, strArray11);
        org.apache.syncope.ext.scimv2.api.data.SCIMPatchOperation sCIMPatchOperation14 = null;
        // The following exception was thrown during execution in test generation
        try {
            sCIMDataBinder5.populateUserUR(userUR6, userTO7, sCIMUser8, (java.util.Collection<java.lang.String>) strList12, sCIMPatchOperation14);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.logic.scim.SCIMConfManager.get()\" because \"this.confManager\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray11);
        org.junit.Assert.assertArrayEquals(strArray11, new java.lang.String[] { "", "" });
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test24() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test24");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.ext.scimv2.api.data.SCIMAnyObject sCIMAnyObject6 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.to.AnyObjectTO anyObjectTO8 = sCIMDataBinder5.toAnyObjectTO(sCIMAnyObject6, false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.logic.scim.SCIMConfManager.get()\" because \"this.confManager\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test25() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test25");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.common.lib.to.GroupTO groupTO6 = null;
        java.lang.String[] strArray9 = new java.lang.String[] { "hi!" };
        java.util.ArrayList<java.lang.String> strList10 = new java.util.ArrayList<java.lang.String>();
        boolean boolean11 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList10, strArray9);
        java.lang.String[] strArray13 = new java.lang.String[] { "" };
        java.util.ArrayList<java.lang.String> strList14 = new java.util.ArrayList<java.lang.String>();
        boolean boolean15 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList14, strArray13);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.ext.scimv2.api.data.SCIMGroup sCIMGroup16 = sCIMDataBinder5.toSCIMGroup(groupTO6, "hi!", (java.util.List<java.lang.String>) strList10, (java.util.List<java.lang.String>) strList14);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.logic.scim.SCIMConfManager.get()\" because \"this.confManager\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "hi!" });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(strArray13);
        org.junit.Assert.assertArrayEquals(strArray13, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
    }

    @Test
    public void test26() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test26");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.common.lib.to.UserTO userTO6 = null;
        java.lang.String[] strArray10 = new java.lang.String[] { "hi!", "hi!" };
        java.util.ArrayList<java.lang.String> strList11 = new java.util.ArrayList<java.lang.String>();
        boolean boolean12 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList11, strArray10);
        java.lang.String[] strArray14 = new java.lang.String[] { "" };
        java.util.ArrayList<java.lang.String> strList15 = new java.util.ArrayList<java.lang.String>();
        boolean boolean16 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList15, strArray14);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.ext.scimv2.api.data.SCIMUser sCIMUser17 = sCIMDataBinder5.toSCIMUser(userTO6, "", (java.util.List<java.lang.String>) strList11, (java.util.List<java.lang.String>) strList15);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.logic.scim.SCIMConfManager.get()\" because \"this.confManager\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] { "hi!", "hi!" });
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(strArray14);
        org.junit.Assert.assertArrayEquals(strArray14, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test27() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test27");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.common.lib.request.UserUR userUR6 = null;
        org.apache.syncope.common.lib.to.UserTO userTO7 = null;
        org.apache.syncope.ext.scimv2.api.data.SCIMUser sCIMUser8 = null;
        java.lang.String[] strArray11 = new java.lang.String[] { "hi!", "hi!" };
        java.util.ArrayList<java.lang.String> strList12 = new java.util.ArrayList<java.lang.String>();
        boolean boolean13 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList12, strArray11);
        org.apache.syncope.ext.scimv2.api.data.SCIMPatchOperation sCIMPatchOperation14 = null;
        // The following exception was thrown during execution in test generation
        try {
            sCIMDataBinder5.populateUserUR(userUR6, userTO7, sCIMUser8, (java.util.Collection<java.lang.String>) strList12, sCIMPatchOperation14);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.logic.scim.SCIMConfManager.get()\" because \"this.confManager\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray11);
        org.junit.Assert.assertArrayEquals(strArray11, new java.lang.String[] { "hi!", "hi!" });
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test28() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test28");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.common.lib.to.UserTO userTO6 = null;
        java.lang.String[] strArray9 = new java.lang.String[] { "hi!" };
        java.util.ArrayList<java.lang.String> strList10 = new java.util.ArrayList<java.lang.String>();
        boolean boolean11 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList10, strArray9);
        java.lang.String[] strArray14 = new java.lang.String[] { "", "" };
        java.util.ArrayList<java.lang.String> strList15 = new java.util.ArrayList<java.lang.String>();
        boolean boolean16 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList15, strArray14);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.ext.scimv2.api.data.SCIMUser sCIMUser17 = sCIMDataBinder5.toSCIMUser(userTO6, "", (java.util.List<java.lang.String>) strList10, (java.util.List<java.lang.String>) strList15);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.logic.scim.SCIMConfManager.get()\" because \"this.confManager\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "hi!" });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(strArray14);
        org.junit.Assert.assertArrayEquals(strArray14, new java.lang.String[] { "", "" });
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test29() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test29");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.common.lib.to.GroupTO groupTO6 = null;
        org.apache.syncope.ext.scimv2.api.data.SCIMPatchOperation sCIMPatchOperation7 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.request.GroupUR groupUR8 = sCIMDataBinder5.toGroupUR(groupTO6, sCIMPatchOperation7);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.ext.scimv2.api.data.SCIMPatchOperation.getPath()\" because \"op\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test30() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test30");
        java.lang.String str1 = org.apache.syncope.core.logic.SCIMDataBinder.filter2JexlExpression("hi!");
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "hi!" + "'", str1, "hi!");
    }

    @Test
    public void test31() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test31");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.common.lib.to.UserTO userTO6 = null;
        java.lang.String[] strArray9 = new java.lang.String[] { "hi!" };
        java.util.ArrayList<java.lang.String> strList10 = new java.util.ArrayList<java.lang.String>();
        boolean boolean11 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList10, strArray9);
        java.lang.String[] strArray13 = new java.lang.String[] { "" };
        java.util.ArrayList<java.lang.String> strList14 = new java.util.ArrayList<java.lang.String>();
        boolean boolean15 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList14, strArray13);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.ext.scimv2.api.data.SCIMUser sCIMUser16 = sCIMDataBinder5.toSCIMUser(userTO6, "hi!", (java.util.List<java.lang.String>) strList10, (java.util.List<java.lang.String>) strList14);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.logic.scim.SCIMConfManager.get()\" because \"this.confManager\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "hi!" });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(strArray13);
        org.junit.Assert.assertArrayEquals(strArray13, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
    }

    @Test
    public void test32() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test32");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.common.lib.request.UserUR userUR6 = null;
        org.apache.syncope.common.lib.to.UserTO userTO7 = null;
        org.apache.syncope.ext.scimv2.api.data.SCIMUser sCIMUser8 = null;
        java.lang.String[] strArray11 = new java.lang.String[] { "hi!", "" };
        java.util.ArrayList<java.lang.String> strList12 = new java.util.ArrayList<java.lang.String>();
        boolean boolean13 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList12, strArray11);
        org.apache.syncope.ext.scimv2.api.data.SCIMPatchOperation sCIMPatchOperation14 = null;
        // The following exception was thrown during execution in test generation
        try {
            sCIMDataBinder5.populateUserUR(userUR6, userTO7, sCIMUser8, (java.util.Collection<java.lang.String>) strList12, sCIMPatchOperation14);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.logic.scim.SCIMConfManager.get()\" because \"this.confManager\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray11);
        org.junit.Assert.assertArrayEquals(strArray11, new java.lang.String[] { "hi!", "" });
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test33() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test33");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.common.lib.to.AnyObjectTO anyObjectTO6 = null;
        java.lang.String[] strArray9 = new java.lang.String[] { "hi!" };
        java.util.ArrayList<java.lang.String> strList10 = new java.util.ArrayList<java.lang.String>();
        boolean boolean11 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList10, strArray9);
        java.lang.String[] strArray13 = new java.lang.String[] { "" };
        java.util.ArrayList<java.lang.String> strList14 = new java.util.ArrayList<java.lang.String>();
        boolean boolean15 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList14, strArray13);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.ext.scimv2.api.data.SCIMAnyObject sCIMAnyObject16 = sCIMDataBinder5.toSCIMAnyObject(anyObjectTO6, "", (java.util.List<java.lang.String>) strList10, (java.util.List<java.lang.String>) strList14);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.logic.scim.SCIMConfManager.get()\" because \"this.confManager\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "hi!" });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(strArray13);
        org.junit.Assert.assertArrayEquals(strArray13, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
    }

    @Test
    public void test34() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test34");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.common.lib.request.UserUR userUR6 = null;
        org.apache.syncope.common.lib.to.UserTO userTO7 = null;
        org.apache.syncope.ext.scimv2.api.data.SCIMUser sCIMUser8 = null;
        java.lang.String[] strArray10 = new java.lang.String[] { "" };
        java.util.ArrayList<java.lang.String> strList11 = new java.util.ArrayList<java.lang.String>();
        boolean boolean12 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList11, strArray10);
        org.apache.syncope.ext.scimv2.api.data.SCIMPatchOperation sCIMPatchOperation13 = null;
        // The following exception was thrown during execution in test generation
        try {
            sCIMDataBinder5.populateUserUR(userUR6, userTO7, sCIMUser8, (java.util.Collection<java.lang.String>) strList11, sCIMPatchOperation13);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.logic.scim.SCIMConfManager.get()\" because \"this.confManager\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test35() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test35");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.common.lib.to.AnyObjectTO anyObjectTO6 = null;
        java.lang.String[] strArray9 = new java.lang.String[] { "hi!" };
        java.util.ArrayList<java.lang.String> strList10 = new java.util.ArrayList<java.lang.String>();
        boolean boolean11 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList10, strArray9);
        java.lang.String[] strArray13 = new java.lang.String[] { "" };
        java.util.ArrayList<java.lang.String> strList14 = new java.util.ArrayList<java.lang.String>();
        boolean boolean15 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList14, strArray13);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.ext.scimv2.api.data.SCIMAnyObject sCIMAnyObject16 = sCIMDataBinder5.toSCIMAnyObject(anyObjectTO6, "hi!", (java.util.List<java.lang.String>) strList10, (java.util.List<java.lang.String>) strList14);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.logic.scim.SCIMConfManager.get()\" because \"this.confManager\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "hi!" });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(strArray13);
        org.junit.Assert.assertArrayEquals(strArray13, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
    }

    @Test
    public void test36() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test36");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.common.lib.to.AnyObjectTO anyObjectTO6 = null;
        java.lang.String[] strArray10 = new java.lang.String[] { "hi!", "hi!" };
        java.util.ArrayList<java.lang.String> strList11 = new java.util.ArrayList<java.lang.String>();
        boolean boolean12 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList11, strArray10);
        java.lang.String[] strArray14 = new java.lang.String[] { "hi!" };
        java.util.ArrayList<java.lang.String> strList15 = new java.util.ArrayList<java.lang.String>();
        boolean boolean16 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList15, strArray14);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.ext.scimv2.api.data.SCIMAnyObject sCIMAnyObject17 = sCIMDataBinder5.toSCIMAnyObject(anyObjectTO6, "hi!", (java.util.List<java.lang.String>) strList11, (java.util.List<java.lang.String>) strList15);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.logic.scim.SCIMConfManager.get()\" because \"this.confManager\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] { "hi!", "hi!" });
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(strArray14);
        org.junit.Assert.assertArrayEquals(strArray14, new java.lang.String[] { "hi!" });
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test37() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test37");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.common.lib.to.GroupTO groupTO6 = null;
        java.lang.String[] strArray9 = new java.lang.String[] { "" };
        java.util.ArrayList<java.lang.String> strList10 = new java.util.ArrayList<java.lang.String>();
        boolean boolean11 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList10, strArray9);
        java.lang.String[] strArray13 = new java.lang.String[] { "hi!" };
        java.util.ArrayList<java.lang.String> strList14 = new java.util.ArrayList<java.lang.String>();
        boolean boolean15 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList14, strArray13);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.ext.scimv2.api.data.SCIMGroup sCIMGroup16 = sCIMDataBinder5.toSCIMGroup(groupTO6, "", (java.util.List<java.lang.String>) strList10, (java.util.List<java.lang.String>) strList14);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.logic.scim.SCIMConfManager.get()\" because \"this.confManager\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(strArray13);
        org.junit.Assert.assertArrayEquals(strArray13, new java.lang.String[] { "hi!" });
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
    }

    @Test
    public void test38() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test38");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.common.lib.request.UserUR userUR6 = null;
        org.apache.syncope.common.lib.to.UserTO userTO7 = null;
        org.apache.syncope.ext.scimv2.api.data.SCIMUser sCIMUser8 = null;
        java.lang.String[] strArray10 = new java.lang.String[] { "hi!" };
        java.util.ArrayList<java.lang.String> strList11 = new java.util.ArrayList<java.lang.String>();
        boolean boolean12 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList11, strArray10);
        org.apache.syncope.ext.scimv2.api.data.SCIMPatchOperation sCIMPatchOperation13 = null;
        // The following exception was thrown during execution in test generation
        try {
            sCIMDataBinder5.populateUserUR(userUR6, userTO7, sCIMUser8, (java.util.Collection<java.lang.String>) strList11, sCIMPatchOperation13);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.logic.scim.SCIMConfManager.get()\" because \"this.confManager\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] { "hi!" });
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test39() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test39");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.common.lib.to.AnyObjectTO anyObjectTO6 = null;
        java.lang.String[] strArray9 = new java.lang.String[] { "" };
        java.util.ArrayList<java.lang.String> strList10 = new java.util.ArrayList<java.lang.String>();
        boolean boolean11 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList10, strArray9);
        java.lang.String[] strArray13 = new java.lang.String[] { "hi!" };
        java.util.ArrayList<java.lang.String> strList14 = new java.util.ArrayList<java.lang.String>();
        boolean boolean15 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList14, strArray13);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.ext.scimv2.api.data.SCIMAnyObject sCIMAnyObject16 = sCIMDataBinder5.toSCIMAnyObject(anyObjectTO6, "", (java.util.List<java.lang.String>) strList10, (java.util.List<java.lang.String>) strList14);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.logic.scim.SCIMConfManager.get()\" because \"this.confManager\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(strArray13);
        org.junit.Assert.assertArrayEquals(strArray13, new java.lang.String[] { "hi!" });
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
    }

    @Test
    public void test40() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test40");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.common.lib.to.GroupTO groupTO6 = null;
        java.util.List<java.lang.String> strList8 = null;
        java.lang.String[] strArray10 = new java.lang.String[] { "" };
        java.util.ArrayList<java.lang.String> strList11 = new java.util.ArrayList<java.lang.String>();
        boolean boolean12 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList11, strArray10);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.ext.scimv2.api.data.SCIMGroup sCIMGroup13 = sCIMDataBinder5.toSCIMGroup(groupTO6, "hi!", strList8, (java.util.List<java.lang.String>) strList11);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.logic.scim.SCIMConfManager.get()\" because \"this.confManager\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test41() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test41");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.common.lib.to.UserTO userTO6 = null;
        java.lang.String[] strArray10 = new java.lang.String[] { "hi!", "hi!" };
        java.util.ArrayList<java.lang.String> strList11 = new java.util.ArrayList<java.lang.String>();
        boolean boolean12 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList11, strArray10);
        java.lang.String[] strArray15 = new java.lang.String[] { "", "" };
        java.util.ArrayList<java.lang.String> strList16 = new java.util.ArrayList<java.lang.String>();
        boolean boolean17 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList16, strArray15);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.ext.scimv2.api.data.SCIMUser sCIMUser18 = sCIMDataBinder5.toSCIMUser(userTO6, "hi!", (java.util.List<java.lang.String>) strList11, (java.util.List<java.lang.String>) strList16);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.logic.scim.SCIMConfManager.get()\" because \"this.confManager\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] { "hi!", "hi!" });
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(strArray15);
        org.junit.Assert.assertArrayEquals(strArray15, new java.lang.String[] { "", "" });
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
    }

    @Test
    public void test42() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test42");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.common.lib.request.UserUR userUR6 = null;
        org.apache.syncope.common.lib.to.UserTO userTO7 = null;
        org.apache.syncope.ext.scimv2.api.data.SCIMUser sCIMUser8 = null;
        java.lang.String[] strArray11 = new java.lang.String[] { "", "hi!" };
        java.util.ArrayList<java.lang.String> strList12 = new java.util.ArrayList<java.lang.String>();
        boolean boolean13 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList12, strArray11);
        org.apache.syncope.ext.scimv2.api.data.SCIMPatchOperation sCIMPatchOperation14 = null;
        // The following exception was thrown during execution in test generation
        try {
            sCIMDataBinder5.populateUserUR(userUR6, userTO7, sCIMUser8, (java.util.Collection<java.lang.String>) strList12, sCIMPatchOperation14);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.logic.scim.SCIMConfManager.get()\" because \"this.confManager\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray11);
        org.junit.Assert.assertArrayEquals(strArray11, new java.lang.String[] { "", "hi!" });
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test43() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test43");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.common.lib.to.UserTO userTO6 = null;
        java.lang.String[] strArray9 = new java.lang.String[] { "" };
        java.util.ArrayList<java.lang.String> strList10 = new java.util.ArrayList<java.lang.String>();
        boolean boolean11 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList10, strArray9);
        java.lang.String[] strArray13 = new java.lang.String[] { "" };
        java.util.ArrayList<java.lang.String> strList14 = new java.util.ArrayList<java.lang.String>();
        boolean boolean15 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList14, strArray13);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.ext.scimv2.api.data.SCIMUser sCIMUser16 = sCIMDataBinder5.toSCIMUser(userTO6, "hi!", (java.util.List<java.lang.String>) strList10, (java.util.List<java.lang.String>) strList14);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.logic.scim.SCIMConfManager.get()\" because \"this.confManager\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(strArray13);
        org.junit.Assert.assertArrayEquals(strArray13, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
    }

    @Test
    public void test44() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test44");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.common.lib.to.AnyObjectTO anyObjectTO6 = null;
        java.lang.String[] strArray9 = new java.lang.String[] { "hi!" };
        java.util.ArrayList<java.lang.String> strList10 = new java.util.ArrayList<java.lang.String>();
        boolean boolean11 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList10, strArray9);
        java.lang.String[] strArray13 = new java.lang.String[] { "hi!" };
        java.util.ArrayList<java.lang.String> strList14 = new java.util.ArrayList<java.lang.String>();
        boolean boolean15 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList14, strArray13);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.ext.scimv2.api.data.SCIMAnyObject sCIMAnyObject16 = sCIMDataBinder5.toSCIMAnyObject(anyObjectTO6, "", (java.util.List<java.lang.String>) strList10, (java.util.List<java.lang.String>) strList14);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.logic.scim.SCIMConfManager.get()\" because \"this.confManager\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "hi!" });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(strArray13);
        org.junit.Assert.assertArrayEquals(strArray13, new java.lang.String[] { "hi!" });
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
    }

    @Test
    public void test45() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test45");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.common.lib.to.AnyObjectTO anyObjectTO6 = null;
        java.lang.String[] strArray10 = new java.lang.String[] { "hi!", "" };
        java.util.ArrayList<java.lang.String> strList11 = new java.util.ArrayList<java.lang.String>();
        boolean boolean12 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList11, strArray10);
        java.lang.String[] strArray14 = new java.lang.String[] { "" };
        java.util.ArrayList<java.lang.String> strList15 = new java.util.ArrayList<java.lang.String>();
        boolean boolean16 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList15, strArray14);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.ext.scimv2.api.data.SCIMAnyObject sCIMAnyObject17 = sCIMDataBinder5.toSCIMAnyObject(anyObjectTO6, "hi!", (java.util.List<java.lang.String>) strList11, (java.util.List<java.lang.String>) strList15);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.logic.scim.SCIMConfManager.get()\" because \"this.confManager\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] { "hi!", "" });
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(strArray14);
        org.junit.Assert.assertArrayEquals(strArray14, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test46() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test46");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.common.lib.to.UserTO userTO6 = null;
        java.lang.String[] strArray9 = new java.lang.String[] { "hi!" };
        java.util.ArrayList<java.lang.String> strList10 = new java.util.ArrayList<java.lang.String>();
        boolean boolean11 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList10, strArray9);
        java.lang.String[] strArray14 = new java.lang.String[] { "hi!", "hi!" };
        java.util.ArrayList<java.lang.String> strList15 = new java.util.ArrayList<java.lang.String>();
        boolean boolean16 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList15, strArray14);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.ext.scimv2.api.data.SCIMUser sCIMUser17 = sCIMDataBinder5.toSCIMUser(userTO6, "", (java.util.List<java.lang.String>) strList10, (java.util.List<java.lang.String>) strList15);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.logic.scim.SCIMConfManager.get()\" because \"this.confManager\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "hi!" });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(strArray14);
        org.junit.Assert.assertArrayEquals(strArray14, new java.lang.String[] { "hi!", "hi!" });
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test47() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test47");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.common.lib.to.UserTO userTO6 = null;
        java.lang.String[] strArray9 = new java.lang.String[] { "hi!" };
        java.util.ArrayList<java.lang.String> strList10 = new java.util.ArrayList<java.lang.String>();
        boolean boolean11 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList10, strArray9);
        java.lang.String[] strArray14 = new java.lang.String[] { "", "" };
        java.util.ArrayList<java.lang.String> strList15 = new java.util.ArrayList<java.lang.String>();
        boolean boolean16 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList15, strArray14);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.ext.scimv2.api.data.SCIMUser sCIMUser17 = sCIMDataBinder5.toSCIMUser(userTO6, "hi!", (java.util.List<java.lang.String>) strList10, (java.util.List<java.lang.String>) strList15);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.logic.scim.SCIMConfManager.get()\" because \"this.confManager\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "hi!" });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(strArray14);
        org.junit.Assert.assertArrayEquals(strArray14, new java.lang.String[] { "", "" });
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test48() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test48");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.common.lib.to.GroupTO groupTO6 = null;
        java.lang.String[] strArray9 = new java.lang.String[] { "" };
        java.util.ArrayList<java.lang.String> strList10 = new java.util.ArrayList<java.lang.String>();
        boolean boolean11 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList10, strArray9);
        java.util.List<java.lang.String> strList12 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.ext.scimv2.api.data.SCIMGroup sCIMGroup13 = sCIMDataBinder5.toSCIMGroup(groupTO6, "hi!", (java.util.List<java.lang.String>) strList10, strList12);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.logic.scim.SCIMConfManager.get()\" because \"this.confManager\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test49() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test49");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.common.lib.to.GroupTO groupTO6 = null;
        java.lang.String[] strArray9 = new java.lang.String[] { "hi!" };
        java.util.ArrayList<java.lang.String> strList10 = new java.util.ArrayList<java.lang.String>();
        boolean boolean11 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList10, strArray9);
        java.lang.String[] strArray14 = new java.lang.String[] { "", "" };
        java.util.ArrayList<java.lang.String> strList15 = new java.util.ArrayList<java.lang.String>();
        boolean boolean16 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList15, strArray14);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.ext.scimv2.api.data.SCIMGroup sCIMGroup17 = sCIMDataBinder5.toSCIMGroup(groupTO6, "", (java.util.List<java.lang.String>) strList10, (java.util.List<java.lang.String>) strList15);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.logic.scim.SCIMConfManager.get()\" because \"this.confManager\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "hi!" });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(strArray14);
        org.junit.Assert.assertArrayEquals(strArray14, new java.lang.String[] { "", "" });
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test50() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test50");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.common.lib.to.UserTO userTO6 = null;
        java.lang.String[] strArray10 = new java.lang.String[] { "hi!", "" };
        java.util.ArrayList<java.lang.String> strList11 = new java.util.ArrayList<java.lang.String>();
        boolean boolean12 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList11, strArray10);
        java.lang.String[] strArray15 = new java.lang.String[] { "hi!", "hi!" };
        java.util.ArrayList<java.lang.String> strList16 = new java.util.ArrayList<java.lang.String>();
        boolean boolean17 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList16, strArray15);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.ext.scimv2.api.data.SCIMUser sCIMUser18 = sCIMDataBinder5.toSCIMUser(userTO6, "hi!", (java.util.List<java.lang.String>) strList11, (java.util.List<java.lang.String>) strList16);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.logic.scim.SCIMConfManager.get()\" because \"this.confManager\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] { "hi!", "" });
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(strArray15);
        org.junit.Assert.assertArrayEquals(strArray15, new java.lang.String[] { "hi!", "hi!" });
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
    }

    @Test
    public void test51() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test51");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.common.lib.to.AnyObjectTO anyObjectTO6 = null;
        java.lang.String[] strArray9 = new java.lang.String[] { "" };
        java.util.ArrayList<java.lang.String> strList10 = new java.util.ArrayList<java.lang.String>();
        boolean boolean11 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList10, strArray9);
        java.lang.String[] strArray13 = new java.lang.String[] { "hi!" };
        java.util.ArrayList<java.lang.String> strList14 = new java.util.ArrayList<java.lang.String>();
        boolean boolean15 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList14, strArray13);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.ext.scimv2.api.data.SCIMAnyObject sCIMAnyObject16 = sCIMDataBinder5.toSCIMAnyObject(anyObjectTO6, "hi!", (java.util.List<java.lang.String>) strList10, (java.util.List<java.lang.String>) strList14);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.logic.scim.SCIMConfManager.get()\" because \"this.confManager\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(strArray13);
        org.junit.Assert.assertArrayEquals(strArray13, new java.lang.String[] { "hi!" });
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
    }

    @Test
    public void test52() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test52");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.common.lib.to.AnyObjectTO anyObjectTO6 = null;
        java.lang.String[] strArray10 = new java.lang.String[] { "", "" };
        java.util.ArrayList<java.lang.String> strList11 = new java.util.ArrayList<java.lang.String>();
        boolean boolean12 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList11, strArray10);
        java.lang.String[] strArray14 = new java.lang.String[] { "hi!" };
        java.util.ArrayList<java.lang.String> strList15 = new java.util.ArrayList<java.lang.String>();
        boolean boolean16 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList15, strArray14);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.ext.scimv2.api.data.SCIMAnyObject sCIMAnyObject17 = sCIMDataBinder5.toSCIMAnyObject(anyObjectTO6, "", (java.util.List<java.lang.String>) strList11, (java.util.List<java.lang.String>) strList15);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.logic.scim.SCIMConfManager.get()\" because \"this.confManager\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] { "", "" });
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(strArray14);
        org.junit.Assert.assertArrayEquals(strArray14, new java.lang.String[] { "hi!" });
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test53() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test53");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.common.lib.to.GroupTO groupTO6 = null;
        java.lang.String[] strArray9 = new java.lang.String[] { "" };
        java.util.ArrayList<java.lang.String> strList10 = new java.util.ArrayList<java.lang.String>();
        boolean boolean11 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList10, strArray9);
        java.lang.String[] strArray14 = new java.lang.String[] { "hi!", "" };
        java.util.ArrayList<java.lang.String> strList15 = new java.util.ArrayList<java.lang.String>();
        boolean boolean16 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList15, strArray14);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.ext.scimv2.api.data.SCIMGroup sCIMGroup17 = sCIMDataBinder5.toSCIMGroup(groupTO6, "", (java.util.List<java.lang.String>) strList10, (java.util.List<java.lang.String>) strList15);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.logic.scim.SCIMConfManager.get()\" because \"this.confManager\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(strArray14);
        org.junit.Assert.assertArrayEquals(strArray14, new java.lang.String[] { "hi!", "" });
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test54() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test54");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.common.lib.to.UserTO userTO6 = null;
        java.lang.String[] strArray9 = new java.lang.String[] { "" };
        java.util.ArrayList<java.lang.String> strList10 = new java.util.ArrayList<java.lang.String>();
        boolean boolean11 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList10, strArray9);
        java.lang.String[] strArray14 = new java.lang.String[] { "hi!", "hi!" };
        java.util.ArrayList<java.lang.String> strList15 = new java.util.ArrayList<java.lang.String>();
        boolean boolean16 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList15, strArray14);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.ext.scimv2.api.data.SCIMUser sCIMUser17 = sCIMDataBinder5.toSCIMUser(userTO6, "hi!", (java.util.List<java.lang.String>) strList10, (java.util.List<java.lang.String>) strList15);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.logic.scim.SCIMConfManager.get()\" because \"this.confManager\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(strArray14);
        org.junit.Assert.assertArrayEquals(strArray14, new java.lang.String[] { "hi!", "hi!" });
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test55() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test55");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.common.lib.to.UserTO userTO6 = null;
        java.lang.String[] strArray10 = new java.lang.String[] { "", "" };
        java.util.ArrayList<java.lang.String> strList11 = new java.util.ArrayList<java.lang.String>();
        boolean boolean12 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList11, strArray10);
        java.lang.String[] strArray14 = new java.lang.String[] { "" };
        java.util.ArrayList<java.lang.String> strList15 = new java.util.ArrayList<java.lang.String>();
        boolean boolean16 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList15, strArray14);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.ext.scimv2.api.data.SCIMUser sCIMUser17 = sCIMDataBinder5.toSCIMUser(userTO6, "hi!", (java.util.List<java.lang.String>) strList11, (java.util.List<java.lang.String>) strList15);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.logic.scim.SCIMConfManager.get()\" because \"this.confManager\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] { "", "" });
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(strArray14);
        org.junit.Assert.assertArrayEquals(strArray14, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test56() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test56");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.common.lib.to.AnyObjectTO anyObjectTO6 = null;
        java.lang.String[] strArray9 = new java.lang.String[] { "hi!" };
        java.util.ArrayList<java.lang.String> strList10 = new java.util.ArrayList<java.lang.String>();
        boolean boolean11 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList10, strArray9);
        java.lang.String[] strArray14 = new java.lang.String[] { "", "" };
        java.util.ArrayList<java.lang.String> strList15 = new java.util.ArrayList<java.lang.String>();
        boolean boolean16 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList15, strArray14);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.ext.scimv2.api.data.SCIMAnyObject sCIMAnyObject17 = sCIMDataBinder5.toSCIMAnyObject(anyObjectTO6, "", (java.util.List<java.lang.String>) strList10, (java.util.List<java.lang.String>) strList15);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.logic.scim.SCIMConfManager.get()\" because \"this.confManager\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "hi!" });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(strArray14);
        org.junit.Assert.assertArrayEquals(strArray14, new java.lang.String[] { "", "" });
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test57() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test57");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.common.lib.to.AnyObjectTO anyObjectTO6 = null;
        java.util.List<java.lang.String> strList8 = null;
        java.lang.String[] strArray10 = new java.lang.String[] { "" };
        java.util.ArrayList<java.lang.String> strList11 = new java.util.ArrayList<java.lang.String>();
        boolean boolean12 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList11, strArray10);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.ext.scimv2.api.data.SCIMAnyObject sCIMAnyObject13 = sCIMDataBinder5.toSCIMAnyObject(anyObjectTO6, "", strList8, (java.util.List<java.lang.String>) strList11);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.logic.scim.SCIMConfManager.get()\" because \"this.confManager\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test58() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test58");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.common.lib.to.UserTO userTO6 = null;
        java.lang.String[] strArray10 = new java.lang.String[] { "hi!", "hi!" };
        java.util.ArrayList<java.lang.String> strList11 = new java.util.ArrayList<java.lang.String>();
        boolean boolean12 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList11, strArray10);
        java.lang.String[] strArray14 = new java.lang.String[] { "hi!" };
        java.util.ArrayList<java.lang.String> strList15 = new java.util.ArrayList<java.lang.String>();
        boolean boolean16 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList15, strArray14);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.ext.scimv2.api.data.SCIMUser sCIMUser17 = sCIMDataBinder5.toSCIMUser(userTO6, "hi!", (java.util.List<java.lang.String>) strList11, (java.util.List<java.lang.String>) strList15);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.logic.scim.SCIMConfManager.get()\" because \"this.confManager\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] { "hi!", "hi!" });
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(strArray14);
        org.junit.Assert.assertArrayEquals(strArray14, new java.lang.String[] { "hi!" });
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test59() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test59");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.common.lib.to.UserTO userTO6 = null;
        java.lang.String[] strArray10 = new java.lang.String[] { "", "" };
        java.util.ArrayList<java.lang.String> strList11 = new java.util.ArrayList<java.lang.String>();
        boolean boolean12 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList11, strArray10);
        java.lang.String[] strArray14 = new java.lang.String[] { "" };
        java.util.ArrayList<java.lang.String> strList15 = new java.util.ArrayList<java.lang.String>();
        boolean boolean16 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList15, strArray14);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.ext.scimv2.api.data.SCIMUser sCIMUser17 = sCIMDataBinder5.toSCIMUser(userTO6, "", (java.util.List<java.lang.String>) strList11, (java.util.List<java.lang.String>) strList15);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.logic.scim.SCIMConfManager.get()\" because \"this.confManager\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] { "", "" });
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(strArray14);
        org.junit.Assert.assertArrayEquals(strArray14, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test60() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test60");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.common.lib.to.UserTO userTO6 = null;
        java.lang.String[] strArray10 = new java.lang.String[] { "", "hi!" };
        java.util.ArrayList<java.lang.String> strList11 = new java.util.ArrayList<java.lang.String>();
        boolean boolean12 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList11, strArray10);
        java.lang.String[] strArray15 = new java.lang.String[] { "", "hi!" };
        java.util.ArrayList<java.lang.String> strList16 = new java.util.ArrayList<java.lang.String>();
        boolean boolean17 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList16, strArray15);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.ext.scimv2.api.data.SCIMUser sCIMUser18 = sCIMDataBinder5.toSCIMUser(userTO6, "hi!", (java.util.List<java.lang.String>) strList11, (java.util.List<java.lang.String>) strList16);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.logic.scim.SCIMConfManager.get()\" because \"this.confManager\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] { "", "hi!" });
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(strArray15);
        org.junit.Assert.assertArrayEquals(strArray15, new java.lang.String[] { "", "hi!" });
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
    }

    @Test
    public void test61() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test61");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.common.lib.to.AnyObjectTO anyObjectTO6 = null;
        java.lang.String[] strArray9 = new java.lang.String[] { "" };
        java.util.ArrayList<java.lang.String> strList10 = new java.util.ArrayList<java.lang.String>();
        boolean boolean11 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList10, strArray9);
        java.lang.String[] strArray14 = new java.lang.String[] { "", "" };
        java.util.ArrayList<java.lang.String> strList15 = new java.util.ArrayList<java.lang.String>();
        boolean boolean16 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList15, strArray14);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.ext.scimv2.api.data.SCIMAnyObject sCIMAnyObject17 = sCIMDataBinder5.toSCIMAnyObject(anyObjectTO6, "", (java.util.List<java.lang.String>) strList10, (java.util.List<java.lang.String>) strList15);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.logic.scim.SCIMConfManager.get()\" because \"this.confManager\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(strArray14);
        org.junit.Assert.assertArrayEquals(strArray14, new java.lang.String[] { "", "" });
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test62() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test62");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.common.lib.to.GroupTO groupTO6 = null;
        java.lang.String[] strArray9 = new java.lang.String[] { "hi!" };
        java.util.ArrayList<java.lang.String> strList10 = new java.util.ArrayList<java.lang.String>();
        boolean boolean11 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList10, strArray9);
        java.lang.String[] strArray14 = new java.lang.String[] { "hi!", "hi!" };
        java.util.ArrayList<java.lang.String> strList15 = new java.util.ArrayList<java.lang.String>();
        boolean boolean16 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList15, strArray14);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.ext.scimv2.api.data.SCIMGroup sCIMGroup17 = sCIMDataBinder5.toSCIMGroup(groupTO6, "", (java.util.List<java.lang.String>) strList10, (java.util.List<java.lang.String>) strList15);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.logic.scim.SCIMConfManager.get()\" because \"this.confManager\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "hi!" });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(strArray14);
        org.junit.Assert.assertArrayEquals(strArray14, new java.lang.String[] { "hi!", "hi!" });
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test63() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test63");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.common.lib.to.GroupTO groupTO6 = null;
        java.lang.String[] strArray10 = new java.lang.String[] { "", "" };
        java.util.ArrayList<java.lang.String> strList11 = new java.util.ArrayList<java.lang.String>();
        boolean boolean12 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList11, strArray10);
        java.lang.String[] strArray14 = new java.lang.String[] { "" };
        java.util.ArrayList<java.lang.String> strList15 = new java.util.ArrayList<java.lang.String>();
        boolean boolean16 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList15, strArray14);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.ext.scimv2.api.data.SCIMGroup sCIMGroup17 = sCIMDataBinder5.toSCIMGroup(groupTO6, "", (java.util.List<java.lang.String>) strList11, (java.util.List<java.lang.String>) strList15);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.logic.scim.SCIMConfManager.get()\" because \"this.confManager\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] { "", "" });
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(strArray14);
        org.junit.Assert.assertArrayEquals(strArray14, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test64() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test64");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.common.lib.to.GroupTO groupTO6 = null;
        java.lang.String[] strArray9 = new java.lang.String[] { "hi!" };
        java.util.ArrayList<java.lang.String> strList10 = new java.util.ArrayList<java.lang.String>();
        boolean boolean11 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList10, strArray9);
        java.lang.String[] strArray13 = new java.lang.String[] { "" };
        java.util.ArrayList<java.lang.String> strList14 = new java.util.ArrayList<java.lang.String>();
        boolean boolean15 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList14, strArray13);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.ext.scimv2.api.data.SCIMGroup sCIMGroup16 = sCIMDataBinder5.toSCIMGroup(groupTO6, "", (java.util.List<java.lang.String>) strList10, (java.util.List<java.lang.String>) strList14);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.logic.scim.SCIMConfManager.get()\" because \"this.confManager\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "hi!" });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(strArray13);
        org.junit.Assert.assertArrayEquals(strArray13, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
    }

    @Test
    public void test65() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test65");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.common.lib.to.UserTO userTO6 = null;
        java.lang.String[] strArray9 = new java.lang.String[] { "hi!" };
        java.util.ArrayList<java.lang.String> strList10 = new java.util.ArrayList<java.lang.String>();
        boolean boolean11 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList10, strArray9);
        java.lang.String[] strArray13 = new java.lang.String[] { "" };
        java.util.ArrayList<java.lang.String> strList14 = new java.util.ArrayList<java.lang.String>();
        boolean boolean15 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList14, strArray13);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.ext.scimv2.api.data.SCIMUser sCIMUser16 = sCIMDataBinder5.toSCIMUser(userTO6, "", (java.util.List<java.lang.String>) strList10, (java.util.List<java.lang.String>) strList14);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.logic.scim.SCIMConfManager.get()\" because \"this.confManager\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "hi!" });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(strArray13);
        org.junit.Assert.assertArrayEquals(strArray13, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
    }

    @Test
    public void test66() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test66");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.common.lib.to.AnyObjectTO anyObjectTO6 = null;
        java.lang.String[] strArray9 = new java.lang.String[] { "" };
        java.util.ArrayList<java.lang.String> strList10 = new java.util.ArrayList<java.lang.String>();
        boolean boolean11 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList10, strArray9);
        java.lang.String[] strArray14 = new java.lang.String[] { "", "" };
        java.util.ArrayList<java.lang.String> strList15 = new java.util.ArrayList<java.lang.String>();
        boolean boolean16 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList15, strArray14);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.ext.scimv2.api.data.SCIMAnyObject sCIMAnyObject17 = sCIMDataBinder5.toSCIMAnyObject(anyObjectTO6, "hi!", (java.util.List<java.lang.String>) strList10, (java.util.List<java.lang.String>) strList15);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.logic.scim.SCIMConfManager.get()\" because \"this.confManager\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(strArray14);
        org.junit.Assert.assertArrayEquals(strArray14, new java.lang.String[] { "", "" });
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test67() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test67");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.common.lib.to.UserTO userTO6 = null;
        java.lang.String[] strArray9 = new java.lang.String[] { "" };
        java.util.ArrayList<java.lang.String> strList10 = new java.util.ArrayList<java.lang.String>();
        boolean boolean11 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList10, strArray9);
        java.lang.String[] strArray13 = new java.lang.String[] { "hi!" };
        java.util.ArrayList<java.lang.String> strList14 = new java.util.ArrayList<java.lang.String>();
        boolean boolean15 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList14, strArray13);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.ext.scimv2.api.data.SCIMUser sCIMUser16 = sCIMDataBinder5.toSCIMUser(userTO6, "", (java.util.List<java.lang.String>) strList10, (java.util.List<java.lang.String>) strList14);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.logic.scim.SCIMConfManager.get()\" because \"this.confManager\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray9);
        org.junit.Assert.assertArrayEquals(strArray9, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(strArray13);
        org.junit.Assert.assertArrayEquals(strArray13, new java.lang.String[] { "hi!" });
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
    }

    @Test
    public void test68() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test68");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.common.lib.to.UserTO userTO6 = null;
        java.lang.String[] strArray10 = new java.lang.String[] { "", "" };
        java.util.ArrayList<java.lang.String> strList11 = new java.util.ArrayList<java.lang.String>();
        boolean boolean12 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList11, strArray10);
        java.lang.String[] strArray15 = new java.lang.String[] { "", "hi!" };
        java.util.ArrayList<java.lang.String> strList16 = new java.util.ArrayList<java.lang.String>();
        boolean boolean17 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList16, strArray15);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.ext.scimv2.api.data.SCIMUser sCIMUser18 = sCIMDataBinder5.toSCIMUser(userTO6, "", (java.util.List<java.lang.String>) strList11, (java.util.List<java.lang.String>) strList16);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.logic.scim.SCIMConfManager.get()\" because \"this.confManager\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] { "", "" });
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(strArray15);
        org.junit.Assert.assertArrayEquals(strArray15, new java.lang.String[] { "", "hi!" });
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
    }

    @Test
    public void test69() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "SCIMDataBinderRegressionTest0.test69");
        org.apache.syncope.core.logic.scim.SCIMConfManager sCIMConfManager0 = null;
        org.apache.syncope.core.logic.UserLogicOp userLogicOp1 = null;
        org.apache.syncope.core.spring.security.AuthDataAccessor authDataAccessor2 = null;
        org.apache.syncope.core.persistence.api.dao.GroupDAO groupDAO3 = null;
        org.apache.syncope.core.provisioning.api.jexl.JexlTools jexlTools4 = null;
        org.apache.syncope.core.logic.SCIMDataBinder sCIMDataBinder5 = new org.apache.syncope.core.logic.SCIMDataBinder(sCIMConfManager0, userLogicOp1, authDataAccessor2, groupDAO3, jexlTools4);
        org.apache.syncope.common.lib.to.AnyObjectTO anyObjectTO6 = null;
        java.lang.String[] strArray10 = new java.lang.String[] { "", "" };
        java.util.ArrayList<java.lang.String> strList11 = new java.util.ArrayList<java.lang.String>();
        boolean boolean12 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList11, strArray10);
        java.lang.String[] strArray14 = new java.lang.String[] { "" };
        java.util.ArrayList<java.lang.String> strList15 = new java.util.ArrayList<java.lang.String>();
        boolean boolean16 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList15, strArray14);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.ext.scimv2.api.data.SCIMAnyObject sCIMAnyObject17 = sCIMDataBinder5.toSCIMAnyObject(anyObjectTO6, "hi!", (java.util.List<java.lang.String>) strList11, (java.util.List<java.lang.String>) strList15);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.logic.scim.SCIMConfManager.get()\" because \"this.confManager\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(strArray10);
        org.junit.Assert.assertArrayEquals(strArray10, new java.lang.String[] { "", "" });
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(strArray14);
        org.junit.Assert.assertArrayEquals(strArray14, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }
}

