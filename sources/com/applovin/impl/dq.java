package com.applovin.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class dq {
    private final List a;

    private dq(List r1) {
        this.a = r1;
    }

    public static dq a(fs r1, dq r2, fq r3, com.applovin.impl.sdk.k r4) {
        if (r2 == null) goto L4;
        List r5 = r2.a();     // Catch: Throwable -> L13
    L5:
        Iterator r6 = r1.a("Verification").iterator();     // Catch: Throwable -> L13
    L7:
        if (r6.hasNext() == false) goto L11;
        cq r0 = cq.a((fs) r6.next(), r3, r4);     // Catch: Throwable -> L13
        if (r0 == null) goto L7;
        r5.add(r0);     // Catch: Throwable -> L13
        goto L7
    L11:
        return new dq(r5);
    L4:
        r5 = new ArrayList();     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        r4.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L17;
        r4.L().a("VastAdVerifications", "Error occurred while initializing", th);
    L17:
        r4.B().a("VastAdVerifications", th);
        return null;
    }

    public List a() {
        return this.a;
    }

    public boolean equals(Object r2) {
        if (this != r2) goto L6;
        return true;
    L6:
        if ((r2 instanceof dq) == true) goto L10;
        return false;
    L10:
        return this.a.equals(((dq) r2).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return "VastAdVerification{verifications='" + this.a + "'}";
    }
}
