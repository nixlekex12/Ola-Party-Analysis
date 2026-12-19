package com.applovin.impl;

import android.os.Handler;
import android.util.Pair;

/* JADX INFO: loaded from: classes.dex */
final class vd {
    private final go.b a;
    private final go.d b;
    private final r0 c;
    private final Handler d;
    private long e;
    private int f;
    private boolean g;
    private sd h;
    private sd i;
    private sd j;
    private int k;
    private Object l;
    private long m;

    public vd(r0 r1, Handler r2) {
        this.c = r1;
        this.d = r2;
        this.a = new go.b();
        this.b = new go.d();
    }

    private long a(go r6, Object r7) {
        int r0 = r6.a(r7, this.a).c;
        Object r1 = this.l;
        if (r1 == null) goto L10;
        int r2 = r6.a(r1);
        if (r2 == (-1)) goto L10;
        if (r6.a(r2, this.a).c != r0) goto L10;
        return this.m;
    L10:
        sd r3 = this.h;
    L11:
        if (r3 == null) goto L17;
        if (r3.b.equals(r7) == true) goto L15;
        r3 = r3.d();
    L15:
        return r3.f.a.d;
    L17:
        r3 = this.h;
    L18:
        if (r3 == null) goto L25;
        int r4 = r6.a(r3.b);
        if (r4 == (-1)) goto L24;
        if (r6.a(r4, this.a).c == r0) goto L15;
    L24:
        r3 = r3.d();
        goto L18
    L25:
        long r5 = this.e;
        this.e = 1 + r5;
        if (this.h != null) goto L28;
        this.l = r7;
        this.m = r5;
    L28:
        return r5;
    }

    private long a(go r4, Object r5, int r6) {
        r4.a(r5, this.a);
        long r7 = this.a.b(r6);
        if (r7 != Long.MIN_VALUE) goto L7;
        return this.a.d;
    L7:
        return r7 + this.a.c(r6);
    }

    private ud a(go r17, sd r18, long r19) {
        ud r11 = r18.f;
        long r6 = (r18.f() + r11.e) - r19;
        if (r11.g == false) goto L22;
        long r12 = 0;
        int r0 = r17.a(r17.a(r11.a.a), this.a, this.b, this.f, this.g);
        if (r0 != (-1)) goto L7;
        return null;
    L7:
        int r3 = r17.a(r0, this.a, true).c;
        Object r1 = this.a.b;
        long r4 = r11.a.d;
        if (r17.a(r3, this.b).p != r0) goto L19;
        Pair r2 = r17.a(this.b, this.a, r3, -9223372036854775807L, Math.max(0, r6));
        if (r2 != null) goto L12;
        return null;
    L12:
        r1 = r2.first;
        long r5 = ((Long) r2.second).longValue();
        sd r7 = r18.d();
        if (r7 != null) goto L15;
    L17:
        r4 = this.e;
        this.e = 1 + r4;
    L18:
        long r10 = r5;
        r12 = -9223372036854775807L;
    L21:
        return a(r17, a(r17, r1, r10, r4, this.a), r12, r10);
    L15:
        if (r7.b.equals(r1) == false) goto L17;
        r4 = r7.f.a.d;
        goto L18
    L19:
        r10 = 0;
        goto L21
    L22:
        wd.a r13 = r11.a;
        r17.a(r13.a, this.a);
        if (r13.a() == false) goto L39;
        int r8 = r13.b;
        int r9 = this.a.a(r8);
        if (r9 != (-1)) goto L27;
        return null;
    L27:
        int r14 = this.a.b(r8, r13.c);
        if (r14 < r9) goto L30;
        long r15 = r11.c;
        if (r15 != (-9223372036854775807L)) goto L38;
        go.d r16 = this.b;
        go.b r20 = this.a;
        Pair r21 = r17.a(r16, r20, r20.c, -9223372036854775807L, Math.max(0, r6));
        if (r21 != null) goto L36;
        return null;
    L36:
        r15 = ((Long) r21.second).longValue();
    L38:
        return a(r17, r13.a, Math.max(a(r17, r13.a, r13.b), r15), r11.c, r13.d);
    L30:
        return a(r17, r13.a, r8, r14, r11.c, r13.d);
    L39:
        int r22 = this.a.d(r13.e);
        if (r22 != this.a.a(r13.e)) goto L44;
        return a(r17, r13.a, a(r17, r13.a, r13.e), r11.e, r13.d);
    L44:
        return a(r17, r13.a, r13.e, r22, r11.e, r13.d);
    }

    private ud a(go r13, wd.a r14, long r15, long r17) {
        r13.a(r14.a, this.a);
        boolean r1 = r14.a();
        Object r4 = r14.a;
        if (r1 == false) goto L7;
        return a(r13, r4, r14.b, r14.c, r15, r14.d);
    L7:
        return a(r13, r4, r17, r15, r14.d);
    }

    private ud a(go r19, Object r20, int r21, int r22, long r23, long r25) {
        wd.a r7 = new wd.a(r20, r21, r22, r25);
        long r9 = r19.a(r7.a, this.a).a(r7.b, r7.c);
        if (r22 != this.a.d(r21)) goto L5;
        long r4 = this.a.b();
    L6:
        boolean r11 = this.a.f(r7.b);
        if (r9 != (-9223372036854775807L)) goto L9;
    L11:
        long r3 = r4;
    L13:
        return new ud(r7, r3, r23, -9223372036854775807L, r9, r11, false, false, false);
    L9:
        if (r4 < r9) goto L11;
        r3 = Math.max(0, r9 - 1);
        goto L13
    L5:
        r4 = 0;
        goto L6
    }

    private ud a(go r21, Object r22, long r23, long r25, long r27) {
        long r3 = r23;
        r21.a(r22, this.a);
        int r5 = this.a.a(r3);
        wd.a r7 = new wd.a(r22, r27, r5);
        boolean r2 = a(r7);
        boolean r18 = a(r21, r7);
        boolean r19 = a(r21, r7, r2);
        if (r5 != (-1)) goto L5;
    L7:
        boolean r16 = false;
    L9:
        if (r5 == (-1)) goto L11;
        long r12 = this.a.b(r5);
    L13:
        if (r12 != (-9223372036854775807L)) goto L15;
    L18:
        long r14 = this.a.d;
    L20:
        if (r14 == (-9223372036854775807L)) goto L25;
        if (r3 < r14) goto L25;
        r3 = Math.max(0, r14 - 1);
    L25:
        return new ud(r7, r3, r25, r12, r14, r16, r2, r18, r19);
    L15:
        if (r12 == Long.MIN_VALUE) goto L18;
        r14 = r12;
        goto L20
    L11:
        r12 = -9223372036854775807L;
        goto L13
    L5:
        if (this.a.f(r5) == false) goto L7;
        r16 = true;
        goto L9
    }

    private ud a(lh r8) {
        return a(r8.a, r8.b, r8.c, r8.s);
    }

    private static wd.a a(go r6, Object r7, long r8, long r10, go.b r12) {
        r6.a(r7, r12);
        int r2 = r12.b(r8);
        if (r2 != (-1)) goto L7;
        return new wd.a(r7, r10, r12.a(r8));
    L7:
        return new wd.a(r7, r2, r12.d(r2), r10);
    }

    private /* synthetic */ void a(ab.a r2, wd.a r3) {
        this.c.a(r2.a(), r3);
    }

    public static /* synthetic */ void a(vd r0, ab.a r1, wd.a r2) {
        r0.a(r1, r2);
    }

    private boolean a(long r4, long r6) {
        if (r4 != (-9223372036854775807L)) goto L5;
    L8:
        return true;
    L5:
        if (r4 == r6) goto L8;
        return false;
    }

    private boolean a(go r9) {
        sd r0 = this.h;
        if (r0 != null) goto L5;
        return true;
    L5:
        int r3 = r9.a(r0.b);
    L6:
        r3 = r9.a(r3, this.a, this.b, this.f, this.g);
    L8:
        if (r0.d() == null) goto L12;
        if (r0.f.g == true) goto L12;
        r0 = r0.d();
    L12:
        sd r2 = r0.d();
        if (r3 == (-1)) goto L20;
        if (r2 == null) goto L20;
        if (r9.a(r2.b) != r3) goto L20;
        r0 = r2;
    L20:
        boolean r4 = a(r0);
        r0.f = a(r9, r0.f);
        return !r4;
    }

    private boolean a(go r4, wd.a r5) {
        if (a(r5) == true) goto L5;
        return false;
    L5:
        int r0 = r4.a(r5.a, this.a).c;
        int r6 = r4.a(r5.a);
        if (r4.a(r0, this.b).q != r6) goto L9;
        return true;
    L9:
        return false;
    }

    private boolean a(go r7, wd.a r8, boolean r9) {
        int r1 = r7.a(r8.a);
        if (r7.a(r7.a(r1, this.a).c, this.b).j == false) goto L5;
    L8:
        return false;
    L5:
        if (r7.b(r1, this.a, this.b, this.f, this.g) == false) goto L8;
        if (r9 == false) goto L8;
        return true;
    }

    private boolean a(ud r6, ud r7) {
        if (r6.b == r7.b) goto L5;
    L7:
        return false;
    L5:
        if (r6.a.equals(r7.a) == false) goto L7;
        return true;
    }

    private boolean a(wd.a r2) {
        if (r2.a() == false) goto L5;
    L7:
        return false;
    L5:
        if (r2.e != (-1)) goto L7;
        return true;
    }

    private void g() {
        if (this.c == null) goto L14;
        final ab.a r0 = ab.f();
        sd r1 = this.h;
    L5:
        if (r1 == null) goto L7;
        r0.b(r1.f.a);
        r1 = r1.d();
        goto L5
    L7:
        sd r2 = this.i;
        if (r2 != null) goto L10;
        final wd.a r3 = null;
    L11:
        this.d.post(new n80(this, r0, r3));
        return;
    L10:
        r3 = r2.f.a;
        goto L11
    }

    public sd a() {
        sd r0 = this.h;
        if (r0 != null) goto L6;
        return null;
    L6:
        if (r0 != this.i) goto L8;
        this.i = r0.d();
    L8:
        this.h.l();
        int r1 = this.k - 1;
        this.k = r1;
        if (r1 != 0) goto L11;
        this.j = null;
        sd r2 = this.h;
        this.l = r2.b;
        this.m = r2.f.a.d;
    L11:
        this.h = this.h.d();
        g();
        return this.h;
    }

    public sd a(mi[] r12, wo r13, n0 r14, ae r15, ud r16, xo r17) {
        sd r1 = this.j;
        if (r1 == null) goto L5;
        long r2 = (r1.f() + this.j.f.e) - r16.b;
    L11:
        sd r10 = new sd(r12, r2, r13, r14, r15, r16, r17);
        sd r3 = this.j;
        if (r3 == null) goto L14;
        r3.a(r10);
    L15:
        this.l = null;
        this.j = r10;
        this.k++;
        g();
        return r10;
    L14:
        this.h = r10;
        this.i = r10;
        goto L15
    L5:
        if (r16.a.a() == false) goto L9;
        r2 = r16.c;
        if (r2 != (-9223372036854775807L)) goto L11;
    L9:
        r2 = 0;
        goto L11
    }

    public ud a(long r2, lh r4) {
        sd r0 = this.j;
        if (r0 != null) goto L6;
        return a(r4);
    L6:
        return a(r4.a, r0, r2);
    }

    public ud a(go r19, ud r20) {
        wd.a r3 = r20.a;
        boolean r12 = a(r3);
        boolean r13 = a(r19, r3);
        boolean r14 = a(r19, r3, r12);
        r19.a(r20.a.a, this.a);
        if (r3.a() == true) goto L8;
        int r1 = r3.e;
        if (r1 == (-1)) goto L8;
        long r7 = this.a.b(r1);
    L10:
        if (r3.a() == false) goto L14;
        long r5 = this.a.a(r3.b, r3.c);
    L12:
        long r9 = r5;
    L21:
        if (r3.a() == false) goto L23;
        boolean r11 = this.a.f(r3.b);
    L30:
        return new ud(r3, r20.b, r20.c, r7, r9, r11, r12, r13, r14);
    L23:
        int r2 = r3.e;
        if (r2 != (-1)) goto L26;
    L28:
        r11 = false;
        goto L30
    L26:
        if (this.a.f(r2) == false) goto L28;
        r11 = true;
        goto L30
    L14:
        if (r7 != (-9223372036854775807L)) goto L16;
    L19:
        r5 = this.a.c();
        goto L12
    L16:
        if (r7 == Long.MIN_VALUE) goto L19;
        r9 = r7;
    L8:
        r7 = -9223372036854775807L;
        goto L10
    }

    public wd.a a(go r8, Object r9, long r10) {
        return a(r8, r9, r10, a(r8, r9), this.a);
    }

    public void a(long r2) {
        sd r0 = this.j;
        if (r0 == null) goto L6;
        r0.b(r2);
        return;
    }

    public boolean a(go r1, int r2) {
        this.f = r2;
        return a(r1);
    }

    public boolean a(go r9, long r10, long r12) {
        sd r0 = this.h;
        sd r1 = null;
    L4:
        if (r0 == null) goto L39;
        ud r3 = r0.f;
        if (r1 != null) goto L8;
        ud r2 = a(r9, r3);
    L16:
        r0.f = r2.a(r3.c);
        if (a(r3.e, r2.e) == false) goto L18;
        r1 = r0;
        r0 = r0.d();
        goto L4
    L18:
        r0.m();
        long r11 = r2.e;
        if (r11 != (-9223372036854775807L)) goto L21;
        long r13 = Long.MAX_VALUE;
    L23:
        if (r0 == this.i) goto L25;
    L31:
        boolean r14 = false;
    L33:
        if (a(r0) == true) goto L36;
        if (r14 == true) goto L36;
        return true;
    L36:
        return false;
    L25:
        if (r0.f.f == true) goto L31;
        if (r12 != Long.MIN_VALUE) goto L29;
    L30:
        r14 = true;
        goto L33
    L29:
        if (r12 < r13) goto L31;
    L21:
        r13 = r0.e(r11);
        goto L23
    L8:
        ud r4 = a(r9, r1, r10);
        if (r4 == null) goto L11;
        if (a(r3, r4) == false) goto L11;
        r2 = r4;
    L11:
        return !a(r1);
    L39:
        return true;
    }

    public boolean a(go r1, boolean r2) {
        this.g = r2;
        return a(r1);
    }

    public boolean a(rd r2) {
        sd r0 = this.j;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.a != r2) goto L7;
        return true;
    }

    public boolean a(sd r4) {
        boolean r1 = false;
        if (r4 == null) goto L5;
        boolean r2 = true;
    L6:
        a1.b(r2);
        if (r4.equals(this.j) == false) goto L9;
        return false;
    L9:
        this.j = r4;
    L11:
        if (r4.d() == null) goto L16;
        r4 = r4.d();
        if (r4 != this.i) goto L15;
        this.i = this.h;
        r1 = true;
    L15:
        r4.l();
        this.k--;
        goto L11
    L16:
        this.j.a(null);
        g();
        return r1;
    L5:
        r2 = false;
        goto L6
    }

    public sd b() {
        sd r0 = this.i;
        if (r0 != null) goto L5;
    L7:
        boolean r1 = false;
    L8:
        a1.b(r1);
        this.i = this.i.d();
        g();
        return this.i;
    L5:
        if (r0.d() == null) goto L7;
        r1 = true;
        goto L8
    }

    public void c() {
        if (this.k != 0) goto L5;
        return;
    L5:
        sd r0 = (sd) a1.b(this.h);
        this.l = r0.b;
        this.m = r0.f.a.d;
    L6:
        if (r0 == null) goto L8;
        r0.l();
        r0 = r0.d();
        goto L6
    L8:
        this.h = null;
        this.j = null;
        this.i = null;
        this.k = 0;
        g();
    }

    public sd d() {
        return this.j;
    }

    public sd e() {
        return this.h;
    }

    public sd f() {
        return this.i;
    }

    public boolean h() {
        sd r0 = this.j;
        if (r0 != null) goto L5;
    L14:
        return true;
    L5:
        if (r0.f.i == false) goto L7;
    L13:
        return false;
    L7:
        if (r0.j() == false) goto L13;
        if (this.j.f.e == (-9223372036854775807L)) goto L13;
        if (this.k >= 100) goto L13;
        goto L13
    }
}
