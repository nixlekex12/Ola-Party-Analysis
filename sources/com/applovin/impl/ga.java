package com.applovin.impl;

import java.util.Collections;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public final class ga implements o7 {
    private final jj a;
    private String b;
    private ro c;
    private a d;
    private boolean e;
    private final boolean[] f;
    private final tf g;
    private final tf h;
    private final tf i;
    private final tf j;
    private final tf k;
    private long l;
    private long m;
    private final yg n;

    private static final class a {
        private final ro a;
        private long b;
        private boolean c;
        private int d;
        private long e;
        private boolean f;
        private boolean g;
        private boolean h;
        private boolean i;
        private boolean j;
        private long k;
        private long l;
        private boolean m;

        public a(ro r1) {
            this.a = r1;
        }

        private static boolean a(int r1) {
            if (32 > r1) goto L7;
            if (r1 > 35) goto L7;
        L8:
            return true;
        L7:
            if (r1 == 39) goto L8;
            return false;
        }

        private static boolean b(int r1) {
            if (r1 >= 32) goto L5;
        L8:
            return true;
        L5:
            if (r1 == 40) goto L8;
            return false;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        private void c(int r9) {
            long r1 = this.l;
            if (r1 != (-9223372036854775807L)) goto L5;
            return;
        L5:
            boolean r3 = this.m;
            int r4 = (int) (this.b - this.k);
            this.a.a(r1, r3 ? 1 : 0, r4, r9, null);
        }

        public void a() {
            this.f = false;
            this.g = false;
            this.h = false;
            this.i = false;
            this.j = false;
        }

        public void a(long r2, int r4, int r5, long r6, boolean r8) {
            boolean r0 = false;
            this.g = false;
            this.h = false;
            this.e = r6;
            this.d = 0;
            this.b = r2;
            if (b(r5) == true) goto L15;
            if (this.i == false) goto L12;
            if (this.j == true) goto L12;
            if (r8 == false) goto L10;
            c(r4);
        L10:
            this.i = false;
        L12:
            if (a(r5) == false) goto L15;
            this.h = !this.j;
            this.j = true;
        L15:
            if (r5 >= 16) goto L17;
        L19:
            boolean r3 = false;
        L20:
            this.c = r3;
            if (r3 == false) goto L23;
        L24:
            r0 = true;
        L25:
            this.f = r0;
            return;
        L23:
            if (r5 > 9) goto L25;
        L17:
            if (r5 > 21) goto L19;
            r3 = true;
            goto L20
        }

        public void a(long r3, int r5, boolean r6) {
            if (this.j == false) goto L8;
            if (this.g == false) goto L8;
            this.m = this.c;
            this.j = false;
            return;
        L8:
            if (this.h == false) goto L10;
        L11:
            if (r6 == true) goto L13;
        L15:
            this.k = this.b;
            this.l = this.e;
            this.m = this.c;
            this.i = true;
            return;
        L13:
            if (this.i == false) goto L15;
            c(r5 + ((int) (r3 - this.b)));
            goto L15
        L10:
            if (this.g == true) goto L11;
        }

        public void a(byte[] r3, int r4, int r5) {
            if (this.f == false) goto L13;
            int r1 = this.d;
            int r0 = (r4 + 2) - r1;
            if (r0 < r5) goto L7;
            this.d = r1 + (r5 - r4);
            return;
        L7:
            if ((r3[r0] & 128) == 0) goto L9;
            boolean r6 = true;
        L10:
            this.g = r6;
            this.f = false;
            return;
        L9:
            r6 = false;
            goto L10
        }
    }

    public ga(jj r3) {
        this.a = r3;
        this.f = new boolean[3];
        this.g = new tf(32, TJ.FLAG_FORCESSE3);
        this.h = new tf(33, TJ.FLAG_FORCESSE3);
        this.i = new tf(34, TJ.FLAG_FORCESSE3);
        this.j = new tf(39, TJ.FLAG_FORCESSE3);
        this.k = new tf(40, TJ.FLAG_FORCESSE3);
        this.m = -9223372036854775807L;
        this.n = new yg();
    }

    private static d9 a(String r16, tf r17, tf r18, tf r19) {
        int r3 = r17.e;
        byte[] r4 = new byte[(r18.e + r3) + r19.e];
        System.arraycopy(r17.d, 0, r4, 0, r3);
        System.arraycopy(r18.d, 0, r4, r17.e, r18.e);
        System.arraycopy(r19.d, 0, r4, r17.e + r18.e, r19.e);
        zg r0 = new zg(r18.d, 0, r18.e);
        r0.d(44);
        int r5 = r0.b(3);
        r0.g();
        r0.d(88);
        r0.d(8);
        int r7 = 0;
        int r8 = 0;
    L3:
        if (r7 >= r5) goto L11;
        if (r0.c() == false) goto L8;
        r8 = r8 + 89;
    L8:
        if (r0.c() == false) goto L10;
        r8 = r8 + 8;
    L10:
        r7 = r7 + 1;
        goto L3
    L11:
        r0.d(r8);
        if (r5 <= 0) goto L14;
        r0.d((8 - r5) * 2);
    L14:
        r0.f();
        int r9 = r0.f();
        if (r9 != 3) goto L17;
        r0.g();
    L17:
        int r2 = r0.f();
        int r10 = r0.f();
        if (r0.c() == false) goto L28;
        int r11 = r0.f();
        int r12 = r0.f();
        int r13 = r0.f();
        int r14 = r0.f();
        int r15 = 1;
        if (r9 == 1) goto L24;
        if (r9 == 2) goto L24;
        int r110 = 1;
    L25:
        if (r9 != 1) goto L27;
        r15 = 2;
    L27:
        r2 = r2 - (r110 * (r11 + r12));
        r10 = r10 - (r15 * (r13 + r14));
    L24:
        r110 = 2;
    L28:
        r0.f();
        r0.f();
        int r20 = r0.f();
        if (r0.c() == false) goto L31;
        int r111 = 0;
    L32:
        r0.f();
        r0.f();
        r0.f();
        if (r111 > r5) goto L35;
        r111 = r111 + 1;
        goto L32
    L35:
        r0.f();
        r0.f();
        r0.f();
        if (r0.c() == true) goto L38;
    L40:
        r0.d(2);
        if (r0.c() == false) goto L43;
        r0.d(8);
        r0.f();
        r0.f();
        r0.g();
    L43:
        b(r0);
        if (r0.c() == false) goto L49;
        int r6 = 0;
    L47:
        if (r6 >= r0.f()) goto L49;
        r0.d(r20 + 5);
        r6 = r6 + 1;
    L49:
        r0.d(2);
        float r21 = 1.0f;
        if (r0.c() == true) goto L52;
    L77:
        r0.a(r18.d, 0, r18.e);
        r0.d(24);
        return new d9.b().c(r16).f("video/hevc").a(m3.a(r0)).q(r2).g(r10).b(r21).a(Collections.singletonList(r4)).a();
    L52:
        if (r0.c() == false) goto L64;
        int r22 = r0.b(8);
        if (r22 != 255) goto L59;
        int r23 = r0.b(16);
        int r24 = r0.b(16);
        if (r23 == 0) goto L64;
        if (r24 == 0) goto L64;
        r21 = r23 / r24;
        goto L64
    L59:
        float[] r25 = uf.b;
        if (r22 >= r25.length) goto L62;
        r21 = r25[r22];
        goto L64
    L62:
        kc.d("H265Reader", "Unexpected aspect_ratio_idc value: " + r22);
    L64:
        if (r0.c() == false) goto L67;
        r0.g();
    L67:
        if (r0.c() == false) goto L72;
        r0.d(4);
        if (r0.c() == false) goto L72;
        r0.d(24);
    L72:
        if (r0.c() == false) goto L74;
        r0.f();
        r0.f();
    L74:
        r0.g();
        if (r0.c() == false) goto L77;
        r10 = r10 * 2;
        goto L77
    L38:
        if (r0.c() == false) goto L40;
        a(r0);
        goto L40
    L31:
        r111 = r5;
        goto L32
    }

    private void a(long r3, int r5, int r6, long r7) {
        this.d.a(r3, r5, this.e);
        if (this.e == true) goto L12;
        this.g.a(r6);
        this.h.a(r6);
        this.i.a(r6);
        if (this.g.a() == false) goto L12;
        if (this.h.a() == false) goto L12;
        if (this.i.a() == false) goto L12;
        this.c.a(a(this.b, this.g, this.h, this.i));
        this.e = true;
    L12:
        if (this.j.a(r6) == false) goto L15;
        tf r4 = this.j;
        int r8 = uf.c(r4.d, r4.e);
        this.n.a(this.j.d, r8);
        this.n.g(5);
        this.a.a(r7, this.n);
    L15:
        if (this.k.a(r6) == false) goto L18;
        tf r9 = this.k;
        int r10 = uf.c(r9.d, r9.e);
        this.n.a(this.k.d, r10);
        this.n.g(5);
        this.a.a(r7, this.n);
        return;
    }

    private static void a(zg r7) {
        int r1 = 0;
    L4:
        if (r1 >= 4) goto L22;
        int r3 = 0;
    L7:
        if (r3 >= 6) goto L21;
        int r5 = 1;
        if (r7.c() == true) goto L11;
        r7.f();
    L18:
        if (r1 != 3) goto L20;
        r5 = 3;
    L20:
        r3 = r3 + r5;
        goto L7
    L11:
        int r4 = Math.min(64, 1 << ((r1 << 1) + 4));
        if (r1 <= 1) goto L14;
        r7.e();
    L14:
        int r6 = 0;
    L15:
        if (r6 >= r4) goto L18;
        r7.e();
        r6 = r6 + 1;
        goto L15
    L21:
        r1 = r1 + 1;
        goto L4
    }

    private void a(byte[] r2, int r3, int r4) {
        this.d.a(r2, r3, r4);
        if (this.e == true) goto L5;
        this.g.a(r2, r3, r4);
        this.h.a(r2, r3, r4);
        this.i.a(r2, r3, r4);
    L5:
        this.j.a(r2, r3, r4);
        this.k.a(r2, r3, r4);
    }

    private void b(long r9, int r11, int r12, long r13) {
        this.d.a(r9, r11, r12, r13, this.e);
        if (this.e == true) goto L5;
        this.g.b(r12);
        this.h.b(r12);
        this.i.b(r12);
    L5:
        this.j.b(r12);
        this.k.b(r12);
    }

    private static void b(zg r8) {
        int r0 = r8.f();
        int r2 = 0;
        boolean r3 = false;
        int r4 = 0;
    L3:
        if (r2 >= r0) goto L21;
        if (r2 == 0) goto L6;
        r3 = r8.c();
    L6:
        if (r3 == false) goto L13;
        r8.g();
        r8.f();
        int r5 = 0;
    L8:
        if (r5 > r4) goto L20;
        if (r8.c() == false) goto L12;
        r8.g();
    L12:
        r5 = r5 + 1;
    L20:
        r2 = r2 + 1;
        goto L3
    L13:
        int r6 = r8.f();
        int r7 = r8.f();
        int r9 = r6 + r7;
        int r10 = 0;
    L14:
        if (r10 >= r6) goto L16;
        r8.f();
        r8.g();
        r10 = r10 + 1;
        goto L14
    L16:
        int r11 = 0;
    L17:
        if (r11 >= r7) goto L19;
        r8.f();
        r8.g();
        r11 = r11 + 1;
        goto L17
    L19:
        r4 = r9;
        goto L20
    }

    private void c() {
        a1.b(this.c);
        yp.a(this.d);
    }

    @Override // com.applovin.impl.o7
    public void a() {
        this.l = 0;
        this.m = -9223372036854775807L;
        uf.a(this.f);
        this.g.b();
        this.h.b();
        this.i.b();
        this.j.b();
        this.k.b();
        a r0 = this.d;
        if (r0 == null) goto L6;
        r0.a();
        return;
    }

    @Override // com.applovin.impl.o7
    public void a(long r3, int r5) {
        if (r3 == (-9223372036854775807L)) goto L6;
        this.m = r3;
        return;
    }

    @Override // com.applovin.impl.o7
    public void a(k8 r3, ep.d r4) {
        r4.a();
        this.b = r4.b();
        ro r0 = r3.a(r4.c(), 2);
        this.c = r0;
        this.d = new a(r0);
        this.a.a(r3, r4);
    }

    @Override // com.applovin.impl.o7
    public void a(yg r17) {
        c();
    L4:
        if (r17.a() <= 0) goto L19;
        int r0 = r17.d();
        int r8 = r17.e();
        byte[] r9 = r17.c();
        this.l += (long) r17.a();
        this.c.a(r17, r17.a());
    L6:
        if (r0 >= r8) goto L4;
        int r11 = uf.a(r9, r0, r8, this.f);
        if (r11 == r8) goto L9;
        int r12 = uf.a(r9, r11);
        int r1 = r11 - r0;
        if (r1 <= 0) goto L14;
        a(r9, r0, r11);
    L14:
        int r13 = r8 - r11;
        long r14 = this.l - ((long) r13);
        if (r1 >= 0) goto L17;
        int r4 = -r1;
    L18:
        a(r14, r13, r4, this.m);
        b(r14, r13, r12, this.m);
        r0 = r11 + 3;
        goto L6
    L17:
        r4 = 0;
        goto L18
    L9:
        a(r9, r0, r8);
        return;
    }

    @Override // com.applovin.impl.o7
    public void b() {
    }
}
