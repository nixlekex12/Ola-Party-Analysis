package com.applovin.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class cq {
    private final String a;
    private final List b;
    private final String c;
    private final Set d;

    private cq(String r1, List r2, String r3, Set r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    public static cq a(fs r6, fq r7, com.applovin.impl.sdk.k r8) {
        String r1 = (String) r6.a().get("vendor");     // Catch: Throwable -> L15
        fs r2 = r6.b("VerificationParameters");     // Catch: Throwable -> L15
        if (r2 == null) goto L6;
        String r3 = r2.d();     // Catch: Throwable -> L15
    L7:
        List r4 = r6.a("JavaScriptResource");     // Catch: Throwable -> L15
        ArrayList r5 = new ArrayList(r4.size());     // Catch: Throwable -> L15
        Iterator r9 = r4.iterator();     // Catch: Throwable -> L15
    L9:
        if (r9.hasNext() == false) goto L13;
        iq r10 = iq.a((fs) r9.next(), r8);     // Catch: Throwable -> L15
        if (r10 == null) goto L9;
        r5.add(r10);     // Catch: Throwable -> L15
        goto L9
    L13:
        HashMap r11 = new HashMap();     // Catch: Throwable -> L15
        nq.a(r6, r11, r7, r8);     // Catch: Throwable -> L15
        return new cq(r1, r5, r3, (Set) r11.get("verificationNotExecuted"));
    L6:
        r3 = null;
    L15:
        th = move-exception;
        r8.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L19;
        r8.L().a("VastAdVerification", "Error occurred while initializing", th);
    L19:
        r8.B().a("VastAdVerification", th);
        return null;
    }

    public Set a() {
        return this.d;
    }

    public List b() {
        return this.b;
    }

    public String c() {
        return this.a;
    }

    public String d() {
        return this.c;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L41:
        return false;
    L8:
        if (getClass() != r5.getClass()) goto L41;
        cq r6 = (cq) r5;
        String r2 = this.a;
        if (r2 == null) goto L16;
        if (r2.equals(r6.a) == false) goto L17;
    L18:
        List r3 = this.b;
        if (r3 == null) goto L24;
        if (r3.equals(r6.b) == false) goto L25;
    L26:
        String r4 = this.c;
        if (r4 == null) goto L32;
        if (r4.equals(r6.c) == false) goto L33;
    L34:
        Set r7 = this.d;
        Set r8 = r6.d;
        if (r7 != null) goto L42;
        if (r8 == null) goto L43;
        return false;
    L43:
        return true;
    L42:
        return r7.equals(r8);
    L33:
        return false;
    L32:
        if (r6.c == null) goto L34;
    L25:
        return false;
    L24:
        if (r6.b == null) goto L26;
    L17:
        return false;
    L16:
        if (r6.a == null) goto L18;
        goto L17
    }

    public int hashCode() {
        String r0 = this.a;
        int r1 = 0;
        if (r0 == null) goto L5;
        int r2 = r0.hashCode();
    L6:
        int r3 = r2 * 31;
        List r4 = this.b;
        if (r4 == null) goto L9;
        int r5 = r4.hashCode();
    L10:
        int r6 = (r3 + r5) * 31;
        String r7 = this.c;
        if (r7 == null) goto L13;
        int r8 = r7.hashCode();
    L14:
        int r9 = (r6 + r8) * 31;
        Set r10 = this.d;
        if (r10 == null) goto L18;
        r1 = r10.hashCode();
    L18:
        return r9 + r1;
    L13:
        r8 = 0;
        goto L14
    L9:
        r5 = 0;
        goto L10
    L5:
        r2 = 0;
        goto L6
    }

    public String toString() {
        return "VastAdVerification{vendorId='" + this.a + "'javascriptResources='" + this.b + "'verificationParameters='" + this.c + "'errorEventTrackers='" + this.d + "'}";
    }
}
