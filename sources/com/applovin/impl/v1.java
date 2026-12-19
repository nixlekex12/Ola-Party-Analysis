package com.applovin.impl;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class v1 {
    public final List a;
    public final int b;
    public final int c;
    public final int d;
    public final float e;
    public final String f;

    private v1(List r1, int r2, int r3, int r4, float r5, String r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.e = r5;
        this.f = r6;
    }

    private static byte[] a(yg r2) {
        int r0 = r2.C();
        int r1 = r2.d();
        r2.g(r0);
        return m3.a(r2.c(), r1, r0);
    }

    public static v1 b(yg r9) {
        r9.g(4);     // Catch: ArrayIndexOutOfBoundsException -> L19
        int r4 = (r9.w() & 3) + 1;     // Catch: ArrayIndexOutOfBoundsException -> L19
        if (r4 == 3) goto L18;
        ArrayList r3 = new ArrayList();     // Catch: ArrayIndexOutOfBoundsException -> L19
        int r0 = r9.w() & 31;     // Catch: ArrayIndexOutOfBoundsException -> L19
        int r2 = 0;
    L6:
        if (r2 >= r0) goto L8;
        r3.add(a(r9));     // Catch: ArrayIndexOutOfBoundsException -> L19
        r2 = r2 + 1;     // Catch: ArrayIndexOutOfBoundsException -> L19
        goto L6
    L8:
        int r5 = r9.w();     // Catch: ArrayIndexOutOfBoundsException -> L19
        int r6 = 0;
    L9:
        if (r6 >= r5) goto L11;
        r3.add(a(r9));     // Catch: ArrayIndexOutOfBoundsException -> L19
        r6 = r6 + 1;     // Catch: ArrayIndexOutOfBoundsException -> L19
        goto L9
    L11:
        int r7 = -1;
        if (r0 <= 0) goto L14;
        uf.b r10 = uf.c((byte[]) r3.get(0), r4, ((byte[]) r3.get(0)).length);     // Catch: ArrayIndexOutOfBoundsException -> L19
        int r1 = r10.e;     // Catch: ArrayIndexOutOfBoundsException -> L19
        int r8 = r10.f;     // Catch: ArrayIndexOutOfBoundsException -> L19
        float r11 = r10.g;     // Catch: ArrayIndexOutOfBoundsException -> L19
        String r12 = m3.a(r10.a, r10.b, r10.c);     // Catch: ArrayIndexOutOfBoundsException -> L19
        r7 = r1;
        int r13 = r8;
        float r14 = r11;
    L16:
        return new v1(r3, r4, r7, r13, r14, r12);
    L14:
        r12 = null;
        r13 = -1;
        r14 = 1.0f;
        goto L16
    L18:
        throw new IllegalStateException();     // Catch: ArrayIndexOutOfBoundsException -> L19
    L19:
        e = move-exception;
        throw ah.a("Error parsing AVC config", e);
    }
}
