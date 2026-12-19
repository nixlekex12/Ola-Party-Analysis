package com.applovin.impl;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class re {
    private static final Set b = null;
    public static final re c = null;
    public static final re d = null;
    private String a;

    public interface a {
        Object a(Object r1);
    }

    static {
        b = new HashSet();
        c = a("ar");
        d = a("ttdasi_ms");
    }

    private re(String r1) {
        this.a = r1;
    }

    private static re a(String r3) {
        Set r0 = b;
        if (r0.contains(r3) == true) goto L7;
        r0.add(r3);
        return new re(r3);
    L7:
        throw new IllegalArgumentException("Key has already been used: " + r3);
    }

    public String a() {
        return this.a;
    }

    protected boolean a(Object r1) {
        return r1 instanceof re;
    }

    public boolean equals(Object r4) {
        if (r4 != this) goto L6;
        return true;
    L6:
        if ((r4 instanceof re) == true) goto L8;
        return false;
    L8:
        re r5 = (re) r4;
        if (r5.a(this) == true) goto L11;
        return false;
    L11:
        String r1 = a();
        String r6 = r5.a();
        if (r1 != null) goto L16;
        if (r6 != null) goto L17;
    L18:
        return true;
    L17:
        return false;
    L16:
        if (r1.equals(r6) == true) goto L18;
        goto L17
    }

    public int hashCode() {
        String r0 = a();
        if (r0 != null) goto L5;
        int r1 = 43;
    L7:
        return r1 + 59;
    L5:
        r1 = r0.hashCode();
        goto L7
    }

    public String toString() {
        return this.a;
    }
}
