package com.applovin.impl;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ec implements Comparable {
    private final String a;
    private final String b;
    private final boolean c;
    private final fe d;

    ec(String r1, String r2, boolean r3, fe r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    public int a(ec r2) {
        return this.b.compareToIgnoreCase(r2.b);
    }

    public String a() {
        return this.b;
    }

    public List b() {
        List r0 = this.d.l();
        if (r0 == null) goto L8;
        if (r0.isEmpty() == true) goto L8;
        return r0;
    L8:
        return Collections.singletonList(this.a);
    }

    public String c() {
        return this.a;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object r1) {
        return a((ec) r1);
    }

    public fe d() {
        return this.d;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L31:
        return false;
    L8:
        if (getClass() != r5.getClass()) goto L31;
        ec r6 = (ec) r5;
        String r2 = this.a;
        if (r2 == null) goto L16;
        if (r2.equals(r6.a) == false) goto L17;
    L18:
        String r3 = this.b;
        if (r3 == null) goto L24;
        if (r3.equals(r6.b) == true) goto L27;
    L25:
        return false;
    L27:
        if (this.c == r6.c) goto L32;
        return false;
    L32:
        return true;
    L24:
        if (r6.b == null) goto L27;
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
        String r4 = this.b;
        if (r4 == null) goto L10;
        r1 = r4.hashCode();
    L10:
        return ((r3 + r1) * 31) + (this.c ? 1 : 0);
    L5:
        r2 = 0;
        goto L6
    }
}
