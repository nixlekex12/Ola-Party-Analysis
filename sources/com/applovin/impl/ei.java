package com.applovin.impl;

import android.util.SparseArray;
import com.inmobi.commons.core.configs.AdConfig;

/* JADX INFO: loaded from: classes.dex */
public final class ei implements i8 {
    public static final m8 l = null;
    private final io a;
    private final SparseArray b;
    private final yg c;
    private final di d;
    private boolean e;
    private boolean f;
    private boolean g;
    private long h;
    private ci i;
    private k8 j;
    private boolean k;

    private static final class a {
        private final o7 a;
        private final io b;
        private final xg c;
        private boolean d;
        private boolean e;
        private boolean f;
        private int g;
        private long h;

        public a(o7 r1, io r2) {
            this.a = r1;
            this.b = r2;
            this.c = new xg(new byte[64]);
        }

        private void a() {
            this.c.d(8);
            this.d = this.c.f();
            this.e = this.c.f();
            this.c.d(6);
            this.g = this.c.a(8);
        }

        private void b() {
            this.h = 0;
            if (this.d == false) goto L11;
            this.c.d(4);
            long r3 = ((long) this.c.a(3)) << 30;
            this.c.d(1);
            long r4 = r3 | ((long) (this.c.a(15) << 15));
            this.c.d(1);
            long r5 = r4 | ((long) this.c.a(15));
            this.c.d(1);
            if (this.f == false) goto L7;
        L9:
            this.h = this.b.b(r5);
            return;
        L7:
            if (this.e == false) goto L9;
            this.c.d(4);
            long r0 = ((long) this.c.a(3)) << 30;
            this.c.d(1);
            long r1 = r0 | ((long) (this.c.a(15) << 15));
            this.c.d(1);
            long r2 = r1 | ((long) this.c.a(15));
            this.c.d(1);
            this.b.b(r2);
            this.f = true;
            goto L9
        }

        public void a(yg r5) {
            r5.a(this.c.a, 0, 3);
            this.c.c(0);
            a();
            r5.a(this.c.a, 0, this.g);
            this.c.c(0);
            b();
            this.a.a(this.h, 4);
            this.a.a(r5);
            this.a.b();
        }

        public void c() {
            this.f = false;
            this.a.a();
        }
    }

    static {
        l = new kw();
    }

    public ei() {
        this(new io(0));
    }

    public ei(io r2) {
        this.a = r2;
        this.c = new yg(4096);
        this.b = new SparseArray();
        this.d = new di();
    }

    private void a(long r12) {
        if (this.k == true) goto L10;
        this.k = true;
        if (this.d.a() == (-9223372036854775807L)) goto L7;
        ci r0 = new ci(this.d.b(), this.d.a(), r12);
        this.i = r0;
        k8 r13 = this.j;
        ej r14 = r0.a();
    L8:
        r13.a(r14);
        return;
    L7:
        r13 = this.j;
        r14 = new ej.b(this.d.a());
        goto L8
    }

    private static /* synthetic */ i8[] b() {
        return new i8[]{new ei()};
    }

    public static /* synthetic */ i8[] c() {
        return b();
    }

    @Override // com.applovin.impl.i8
    public int a(j8 r11, qh r12) {
        a1.b(this.j);
        long r0 = r11.a();
        if (r0 != (-1)) goto L5;
    L8:
        a(r0);
        ci r5 = this.i;
        if (r5 != null) goto L11;
    L14:
        r11.b();
        if (r0 == (-1)) goto L17;
        long r1 = r0 - r11.d();
    L19:
        if (r1 == (-1)) goto L24;
        if (r1 >= 4) goto L24;
        return -1;
    L24:
        if (r11.b(this.c.c(), 0, 4, true) == true) goto L26;
        return -1;
    L26:
        this.c.f(0);
        int r2 = this.c.j();
        if (r2 != 441) goto L30;
        return -1;
    L30:
        if (r2 != 442) goto L35;
        r11.c(this.c.c(), 0, 10);
        this.c.f(9);
        int r13 = (this.c.w() & 7) + 14;
    L32:
        r11.a(r13);
        return 0;
    L35:
        if (r2 != 443) goto L38;
        r11.c(this.c.c(), 0, 2);
        this.c.f(0);
        r13 = this.c.C() + 6;
        goto L32
    L38:
        if (((r2 & (-256)) >> 8) == 1) goto L41;
        r11.a(1);
        return 0;
    L41:
        int r14 = r2 & 255;
        a r6 = (a) this.b.get(r14);
        if (this.e == true) goto L66;
        if (r6 != null) goto L58;
        o7 r7 = null;
        if (r14 != 189) goto L50;
        r7 = new j();
    L47:
        this.f = true;
    L48:
        this.h = r11.f();
    L55:
        if (r7 == null) goto L58;
        r7.a(this.j, new ep.d(r14, 256));
        a r3 = new a(r7, this.a);
        this.b.put(r14, r3);
        r6 = r3;
        goto L58
    L50:
        if ((r2 & 224) != 192) goto L53;
        r7 = new nf();
        goto L47
    L53:
        if ((r2 & 240) != 224) goto L55;
        r7 = new da();
        this.g = true;
    L58:
        if (this.f == true) goto L60;
    L62:
        long r8 = 1048576;
    L64:
        if (r11.f() <= r8) goto L66;
        this.e = true;
        this.j.c();
        goto L66
    L60:
        if (this.g == false) goto L62;
        r8 = this.h + 8192;
    L66:
        r11.c(this.c.c(), 0, 2);
        this.c.f(0);
        int r15 = this.c.C() + 6;
        if (r6 != null) goto L69;
        r11.a(r15);
    L70:
        return 0;
    L69:
        this.c.d(r15);
        r11.d(this.c.c(), 0, r15);
        this.c.f(6);
        r6.a(this.c);
        yg r16 = this.c;
        r16.e(r16.b());
        goto L70
    L17:
        r1 = -1;
        goto L19
    L11:
        if (r5.b() == false) goto L14;
        return this.i.a(r11, r12);
    L5:
        if (this.d.c() == true) goto L8;
        return this.d.a(r11, r12);
    }

    @Override // com.applovin.impl.i8
    public void a() {
    }

    @Override // com.applovin.impl.i8
    public void a(long r5, long r7) {
        int r0 = 0;
        if (this.a.c() != (-9223372036854775807L)) goto L5;
        boolean r6 = true;
    L6:
        if (r6 == true) goto L14;
        long r8 = this.a.a();
        if (r8 != (-9223372036854775807L)) goto L10;
    L16:
        ci r9 = this.i;
        if (r9 == null) goto L20;
        r9.b(r7);
    L20:
        if (r0 >= this.b.size()) goto L22;
        ((a) this.b.valueAt(r0)).c();
        r0 = r0 + 1;
        goto L20
    L22:
        return;
    L10:
        if (r8 == 0) goto L16;
        if (r8 == r7) goto L16;
    L15:
        this.a.d(r7);
        goto L16
    L14:
        if (r6 == false) goto L16;
    L5:
        r6 = false;
        goto L6
    }

    @Override // com.applovin.impl.i8
    public void a(k8 r1) {
        this.j = r1;
    }

    @Override // com.applovin.impl.i8
    public boolean a(j8 r10) {
        byte[] r1 = new byte[14];
        r10.c(r1, 0, 14);
        if (442 == (((((r1[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | ((r1[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16)) | ((r1[2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) | (r1[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED))) goto L6;
        return false;
    L6:
        if ((r1[4] & 196) == 68) goto L9;
        return false;
    L9:
        if ((r1[6] & 4) == 4) goto L12;
        return false;
    L12:
        if ((r1[8] & 4) == 4) goto L15;
        return false;
    L15:
        if ((r1[9] & 1) == 1) goto L18;
        return false;
    L18:
        if ((r1[12] & 3) == 3) goto L20;
        return false;
    L20:
        r10.c(r1[13] & 7);
        r10.c(r1, 0, 3);
        if (1 != ((((r1[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((r1[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) | (r1[2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED))) goto L24;
        return true;
    L24:
        return false;
    }
}
