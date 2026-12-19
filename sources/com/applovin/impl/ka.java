package com.applovin.impl;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ka {
    public final List a;
    public final int b;
    public final String c;

    private ka(List r1, int r2, String r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    public static ka a(yg r16) {
        r16.g(21);     // Catch: ArrayIndexOutOfBoundsException -> L25
        int r1 = r16.w() & 3;     // Catch: ArrayIndexOutOfBoundsException -> L25
        int r2 = r16.w();     // Catch: ArrayIndexOutOfBoundsException -> L25
        int r3 = r16.d();     // Catch: ArrayIndexOutOfBoundsException -> L25
        int r5 = 0;
        int r6 = 0;
    L5:
        if (r5 >= r2) goto L10;
        r16.g(1);     // Catch: ArrayIndexOutOfBoundsException -> L25
        int r7 = r16.C();     // Catch: ArrayIndexOutOfBoundsException -> L25
        int r8 = 0;
    L7:
        if (r8 >= r7) goto L9;
        int r9 = r16.C();     // Catch: ArrayIndexOutOfBoundsException -> L25
        r6 = r6 + (r9 + 4);     // Catch: ArrayIndexOutOfBoundsException -> L25
        r16.g(r9);     // Catch: ArrayIndexOutOfBoundsException -> L25
        r8 = r8 + 1;     // Catch: ArrayIndexOutOfBoundsException -> L25
        goto L7
    L9:
        r5 = r5 + 1;     // Catch: ArrayIndexOutOfBoundsException -> L25
        goto L5
    L10:
        r16.f(r3);     // Catch: ArrayIndexOutOfBoundsException -> L25
        byte[] r4 = new byte[r6];     // Catch: ArrayIndexOutOfBoundsException -> L25
        int r10 = 0;
        String r11 = null;
        int r12 = 0;
    L11:
        if (r10 >= r2) goto L20;
        int r13 = r16.w() & 127;     // Catch: ArrayIndexOutOfBoundsException -> L25
        int r14 = r16.C();     // Catch: ArrayIndexOutOfBoundsException -> L25
        int r15 = 0;
    L13:
        if (r15 >= r14) goto L19;
        int r17 = r16.C();     // Catch: ArrayIndexOutOfBoundsException -> L25
        byte[] r18 = uf.a;     // Catch: ArrayIndexOutOfBoundsException -> L25
        System.arraycopy(r18, 0, r4, r12, r18.length);     // Catch: ArrayIndexOutOfBoundsException -> L25
        int r19 = r12 + r18.length;     // Catch: ArrayIndexOutOfBoundsException -> L25
        System.arraycopy(r16.c(), r16.d(), r4, r19, r17);     // Catch: ArrayIndexOutOfBoundsException -> L25
        if (r13 != 33) goto L18;
        if (r15 != 0) goto L18;
        r11 = m3.a(new zg(r4, r19, r19 + r17));     // Catch: ArrayIndexOutOfBoundsException -> L25
    L18:
        r12 = r19 + r17;     // Catch: ArrayIndexOutOfBoundsException -> L25
        r16.g(r17);     // Catch: ArrayIndexOutOfBoundsException -> L25
        r15 = r15 + 1;     // Catch: ArrayIndexOutOfBoundsException -> L25
        goto L13
    L19:
        r10 = r10 + 1;     // Catch: ArrayIndexOutOfBoundsException -> L25
        goto L11
    L20:
        if (r6 != 0) goto L22;
        List r20 = null;
    L23:
        return new ka(r20, r1 + 1, r11);
    L22:
        r20 = Collections.singletonList(r4);     // Catch: ArrayIndexOutOfBoundsException -> L25
    L25:
        e = move-exception;
        throw ah.a("Error parsing HEVC config", e);
    }
}
