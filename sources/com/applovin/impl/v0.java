package com.applovin.impl;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class v0 {
    private final Map a;
    private final List b;

    public v0(Map r1, List r2) {
        this.a = r1;
        this.b = r2;
    }

    public Map a() {
        return this.a;
    }

    protected boolean a(Object r1) {
        return r1 instanceof v0;
    }

    public List b() {
        return this.b;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof v0) == true) goto L8;
        return false;
    L8:
        v0 r6 = (v0) r5;
        if (r6.a(this) == true) goto L11;
        return false;
    L11:
        Map r1 = a();
        Map r3 = r6.a();
        if (r1 != null) goto L16;
        if (r3 != null) goto L17;
    L18:
        List r2 = b();
        List r7 = r6.b();
        if (r2 != null) goto L23;
        if (r7 != null) goto L24;
    L25:
        return true;
    L24:
        return false;
    L23:
        if (r2.equals(r7) == true) goto L25;
    L17:
        return false;
    L16:
        if (r1.equals(r3) == true) goto L18;
        goto L17
    }

    public int hashCode() {
        Map r0 = a();
        int r1 = 43;
        if (r0 != null) goto L5;
        int r2 = 43;
    L6:
        List r3 = b();
        int r4 = (r2 + 59) * 59;
        if (r3 == null) goto L11;
        r1 = r3.hashCode();
    L11:
        return r4 + r1;
    L5:
        r2 = r0.hashCode();
        goto L6
    }

    public String toString() {
        return "AppAdsTxt(domainEntries=" + a() + ", invalidEntries=" + b() + ")";
    }
}
