package com.applovin.impl;

import com.huawei.hms.support.api.entity.core.JosStatusCodes;
import java.io.EOFException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class q0 implements i8 {
    public static final m8 p = null;
    private static final int[] q = null;
    private static final int[] r = null;
    private static final byte[] s = null;
    private static final byte[] t = null;
    private static final int u = 0;
    private final byte[] a;
    private final int b;
    private boolean c;
    private long d;
    private int e;
    private int f;
    private boolean g;
    private long h;
    private int i;
    private int j;
    private long k;
    private k8 l;
    private ro m;
    private ej n;
    private boolean o;

    static {
        p = new s20();
        q = new int[]{13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
        int[] r0 = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
        r = r0;
        s = yp.c("#!AMR\n");
        t = yp.c("#!AMR-WB\n");
        u = r0[8];
    }

    public q0() {
        this(0);
    }

    public q0(int r2) {
        if ((r2 & 2) == 0) goto L5;
        r2 = r2 | 1;
    L5:
        this.b = r2;
        this.a = new byte[1];
        this.i = -1;
    }

    private int a(int r3) {
        if (c(r3) == true) goto L11;
        StringBuilder r0 = new StringBuilder();
        r0.append("Illegal AMR ");
        if (this.c == false) goto L7;
        String r1 = "WB";
    L8:
        r0.append(r1);
        r0.append(" frame type ");
        r0.append(r3);
        throw ah.a(r0.toString(), null);
    L7:
        r1 = "NB";
        goto L8
    L11:
        if (this.c == false) goto L14;
        return r[r3];
    L14:
        return q[r3];
    }

    private static int a(int r4, long r5) {
        return (int) ((((long) (r4 * 8)) * 1000000) / r5);
    }

    private ej a(long r12, boolean r14) {
        int r8 = a(this.i, 20000);
        return new n4(r12, this.h, r8, this.i, r14);
    }

    private void a(long r6, int r8) {
        if (this.g == false) goto L5;
        return;
    L5:
        int r0 = this.b;
        if ((r0 & 1) != 0) goto L8;
    L22:
        ej r7 = new ej.b(-9223372036854775807L);
    L23:
        this.n = r7;
        this.l.a(r7);
        this.g = true;
        return;
    L8:
        if (r6 == (-1)) goto L22;
        int r1 = this.i;
        if (r1 == (-1)) goto L15;
        if (r1 != this.e) goto L22;
    L15:
        if (this.j >= 20) goto L18;
        if (r8 == (-1)) goto L18;
        return;
    L18:
        if ((r0 & 2) == 0) goto L20;
        boolean r9 = true;
    L21:
        r7 = a(r6, r9);
        goto L23
    L20:
        r9 = false;
        goto L21
    }

    private static boolean a(j8 r3, byte[] r4) {
        r3.b();
        byte[] r0 = new byte[r4.length];
        r3.c(r0, 0, r4.length);
        return Arrays.equals(r0, r4);
    }

    private int b(j8 r4) {
        r4.b();
        r4.c(this.a, 0, 1);
        byte r5 = this.a[0];
        if ((r5 & 131) > 0) goto L7;
        return a((r5 >> 3) & 15);
    L7:
        throw ah.a("Invalid padding bits for frame header " + r5, null);
    }

    private void b() {
        a1.b(this.m);
        yp.a(this.l);
    }

    private boolean b(int r2) {
        if (this.c == false) goto L5;
    L9:
        return false;
    L5:
        if (r2 >= 12) goto L7;
    L8:
        return true;
    L7:
        if (r2 <= 14) goto L9;
        goto L8
    }

    private boolean c(int r2) {
        if (r2 >= 0) goto L4;
    L10:
        return false;
    L4:
        if (r2 > 15) goto L10;
        if (d(r2) == false) goto L8;
    L9:
        return true;
    L8:
        if (b(r2) == false) goto L10;
        goto L9
    }

    private boolean c(j8 r5) {
        byte[] r0 = s;
        if (a(r5, r0) == false) goto L7;
        this.c = false;
        int r1 = r0.length;
    L5:
        r5.a(r1);
        return true;
    L7:
        byte[] r2 = t;
        if (a(r5, r2) == false) goto L10;
        this.c = true;
        r1 = r2.length;
        goto L5
    L10:
        return false;
    }

    private static /* synthetic */ i8[] c() {
        return new i8[]{new q0()};
    }

    private int d(j8 r9) {
        if (this.f == 0) goto L20;
    L12:
        int r10 = this.m.a(r9, this.f, true);
        if (r10 != (-1)) goto L15;
        return -1;
    L15:
        int r0 = this.f - r10;
        this.f = r0;
        if (r0 <= 0) goto L18;
        return 0;
    L18:
        this.m.a(this.k + this.d, 1, this.e, 0, null);
        this.d += 20000;
        return 0;
    L20:
        int r1 = b(r9);     // Catch: EOFException -> L11
        this.e = r1;     // Catch: EOFException -> L11
        this.f = r1;
        if (this.i != (-1)) goto L9;
        this.h = r9.f();
        this.i = this.e;
    L9:
        if (this.i != this.e) goto L12;
        this.j++;
    L11:
        return -1;
    }

    private void d() {
        if (this.o == true) goto L13;
        this.o = true;
        boolean r1 = this.c;
        if (r1 == false) goto L7;
        String r2 = "audio/amr-wb";
    L8:
        if (r1 == false) goto L10;
        int r3 = 16000;
    L11:
        this.m.a(new d9.b().f(r2).i(u).c(1).n(r3).a());
        return;
    L10:
        r3 = JosStatusCodes.RTN_CODE_COMMON_ERROR;
        goto L11
    L7:
        r2 = "audio/3gpp";
        goto L8
    }

    private boolean d(int r2) {
        if (this.c == true) goto L5;
    L9:
        return false;
    L5:
        if (r2 >= 10) goto L7;
    L8:
        return true;
    L7:
        if (r2 <= 13) goto L9;
        goto L8
    }

    public static /* synthetic */ i8[] e() {
        return c();
    }

    @Override // com.applovin.impl.i8
    public int a(j8 r5, qh r6) {
        b();
        if (r5.f() == 0) goto L5;
    L9:
        d();
        int r7 = d(r5);
        a(r5.a(), r7);
        return r7;
    L5:
        if (c(r5) == true) goto L9;
        throw ah.a("Could not find AMR header.", null);
    }

    @Override // com.applovin.impl.i8
    public void a() {
    }

    @Override // com.applovin.impl.i8
    public void a(long r3, long r5) {
        this.d = 0;
        this.e = 0;
        this.f = 0;
        if (r3 == 0) goto L7;
        ej r0 = this.n;
        if ((r0 instanceof n4) == false) goto L7;
        this.k = ((n4) r0).d(r3);
        return;
    L7:
        this.k = 0;
    }

    @Override // com.applovin.impl.i8
    public void a(k8 r3) {
        this.l = r3;
        this.m = r3.a(0, 1);
        r3.c();
    }

    @Override // com.applovin.impl.i8
    public boolean a(j8 r1) {
        return c(r1);
    }
}
