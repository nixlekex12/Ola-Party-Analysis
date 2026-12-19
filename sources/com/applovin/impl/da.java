package com.applovin.impl;

import android.util.Pair;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.Arrays;
import java.util.Collections;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public final class da implements o7 {
    private static final double[] q = null;
    private String a;
    private ro b;
    private final wp c;
    private final yg d;
    private final tf e;
    private final boolean[] f;
    private final a g;
    private long h;
    private boolean i;
    private boolean j;
    private long k;
    private long l;
    private long m;
    private long n;
    private boolean o;
    private boolean p;

    private static final class a {
        private static final byte[] e = null;
        private boolean a;
        public int b;
        public int c;
        public byte[] d;

        static {
            e = new byte[]{0, 0, 1};
        }

        public a(int r1) {
            this.d = new byte[r1];
        }

        public void a() {
            this.a = false;
            this.b = 0;
            this.c = 0;
        }

        public void a(byte[] r4, int r5, int r6) {
            if (this.a == true) goto L5;
            return;
        L5:
            int r7 = r6 - r5;
            byte[] r0 = this.d;
            int r1 = r0.length;
            int r2 = this.b + r7;
            if (r1 >= r2) goto L8;
            this.d = Arrays.copyOf(r0, r2 * 2);
        L8:
            System.arraycopy(r4, r5, this.d, this.b, r7);
            this.b += r7;
        }

        public boolean a(int r4, int r5) {
            if (this.a == false) goto L12;
            int r0 = this.b - r5;
            this.b = r0;
            if (this.c == 0) goto L7;
        L9:
            this.a = false;
            return true;
        L7:
            if (r4 != 181) goto L9;
            this.c = r0;
        L14:
            byte[] r6 = e;
            a(r6, 0, r6.length);
            return false;
        L12:
            if (r4 != 179) goto L14;
            this.a = true;
            goto L14
        }
    }

    static {
        q = new double[]{23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    }

    public da() {
        this(null);
    }

    da(wp r3) {
        this.c = r3;
        this.f = new boolean[4];
        this.g = new a(TJ.FLAG_FORCESSE3);
        if (r3 == null) goto L5;
        this.e = new tf(178, TJ.FLAG_FORCESSE3);
        yg r4 = new yg();
    L6:
        this.d = r4;
        this.l = -9223372036854775807L;
        this.n = -9223372036854775807L;
        return;
    L5:
        r4 = null;
        this.e = null;
        goto L6
    }

    private static Pair a(a r8, String r9) {
        byte[] r0 = Arrays.copyOf(r8.d, r8.b);
        int r2 = r0[4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        byte r4 = r0[5];
        int r3 = (r2 << 4) | ((r4 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> 4);
        int r5 = ((r4 & 15) << 8) | (r0[6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        int r6 = (r0[7] & 240) >> 4;
        if (r6 != 2) goto L5;
        float r1 = r5 * 4;
        int r7 = r3 * 3;
    L11:
        float r10 = r1 / r7;
    L12:
        d9 r11 = new d9.b().c(r9).f("video/mpeg2").q(r3).g(r5).b(r10).a(Collections.singletonList(r0)).a();
        long r12 = 0;
        int r13 = (r0[7] & 15) - 1;
        if (r13 < 0) goto L21;
        double[] r14 = q;
        if (r13 >= r14.length) goto L21;
        double r15 = r14[r13];
        byte r16 = r0[r8.c + 9];
        int r17 = (r16 & 96) >> 5;
        int r18 = r16 & 31;
        if (r17 == r18) goto L19;
        r15 = r15 * ((((double) r17) + 1.0d) / ((double) (r18 + 1)));
    L19:
        r12 = (long) (1000000.0d / r15);
    L21:
        return Pair.create(r11, Long.valueOf(r12));
    L5:
        if (r6 == 3) goto L9;
        if (r6 == 4) goto L8;
        r10 = 1.0f;
        goto L12
    L8:
        r1 = r5 * 121;
        r7 = r3 * 100;
        goto L11
    L9:
        r1 = r5 * 16;
        r7 = r3 * 9;
        goto L11
    }

    @Override // com.applovin.impl.o7
    public void a() {
        uf.a(this.f);
        this.g.a();
        tf r0 = this.e;
        if (r0 == null) goto L5;
        r0.b();
    L5:
        this.h = 0;
        this.i = false;
        this.l = -9223372036854775807L;
        this.n = -9223372036854775807L;
    }

    @Override // com.applovin.impl.o7
    public void a(long r1, int r3) {
        this.l = r1;
    }

    @Override // com.applovin.impl.o7
    public void a(k8 r3, ep.d r4) {
        r4.a();
        this.a = r4.b();
        this.b = r3.a(r4.c(), 2);
        wp r0 = this.c;
        if (r0 == null) goto L6;
        r0.a(r3, r4);
        return;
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
    @Override // com.applovin.impl.o7
    public void a(yg r21) {
        a1.b(this.b);
        int r1 = r21.d();
        int r2 = r21.e();
        byte[] r3 = r21.c();
        this.h += (long) r21.a();
        this.b.a(r21, r21.a());
    L3:
        int r4 = uf.a(r3, r1, r2, this.f);
        if (r4 == r2) goto L6;
        int r7 = r4 + 3;
        int r5 = r21.c()[r7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r8 = r4 - r1;
        boolean r10 = false;
        if (this.j == true) goto L22;
        if (r8 <= 0) goto L16;
        this.g.a(r3, r1, r4);
    L16:
        if (r8 >= 0) goto L18;
        int r9 = -r8;
    L20:
        if (this.g.a(r5, r9) == false) goto L22;
        Pair r11 = a(this.g, (String) a1.a(this.a));
        this.b.a((d9) r11.first);
        this.k = ((Long) r11.second).longValue();
        this.j = true;
        goto L22
    L18:
        r9 = 0;
    L22:
        tf r12 = this.e;
        if (r12 == null) goto L35;
        if (r8 <= 0) goto L26;
        r12.a(r3, r1, r4);
        int r6 = 0;
    L28:
        if (this.e.a(r6) == false) goto L31;
        tf r13 = this.e;
        ((yg) yp.a(this.d)).a(this.e.d, uf.c(r13.d, r13.e));
        ((wp) yp.a(this.c)).a(this.n, this.d);
    L31:
        if (r5 != 178) goto L35;
        if (r21.c()[r4 + 2] != 1) goto L35;
        this.e.b(r5);
        goto L35
    L26:
        r6 = -r8;
    L35:
        if (r5 != 0) goto L37;
    L42:
        int r14 = r2 - r4;
        if (this.p == false) goto L51;
        if (this.j == false) goto L51;
        long r15 = this.n;
        if (r15 == (-9223372036854775807L)) goto L51;
        boolean r16 = this.o;
        this.b.a(r15, r16 ? 1 : 0, ((int) (this.h - this.m)) - r14, r14, null);
    L51:
        if (this.i == true) goto L53;
    L56:
        this.m = this.h - ((long) r14);
        long r17 = this.l;
        if (r17 != (-9223372036854775807L)) goto L63;
        long r18 = this.n;
        if (r18 == (-9223372036854775807L)) goto L62;
        r17 = r18 + this.k;
        goto L63
    L62:
        r17 = -9223372036854775807L;
    L63:
        this.n = r17;
        this.o = false;
        this.l = -9223372036854775807L;
        this.i = true;
    L64:
        if (r5 != 0) goto L66;
        r10 = true;
    L66:
        this.p = r10;
    L67:
        r1 = r7;
        goto L3
    L53:
        if (this.p == false) goto L64;
    L37:
        if (r5 == 179) goto L42;
        if (r5 != 184) goto L67;
        this.o = true;
        goto L67
    L6:
        if (this.j == true) goto L8;
        this.g.a(r3, r1, r2);
    L8:
        tf r19 = this.e;
        if (r19 == null) goto L72;
        r19.a(r3, r1, r2);
        return;
    }

    @Override // com.applovin.impl.o7
    public void b() {
    }
}
