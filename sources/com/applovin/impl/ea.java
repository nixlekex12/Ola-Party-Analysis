package com.applovin.impl;

import com.inmobi.commons.core.configs.AdConfig;
import java.util.Arrays;
import java.util.Collections;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public final class ea implements o7 {
    private static final float[] l = null;
    private final wp a;
    private final yg b;
    private final boolean[] c;
    private final a d;
    private final tf e;
    private b f;
    private long g;
    private String h;
    private ro i;
    private boolean j;
    private long k;

    private static final class a {
        private static final byte[] f = null;
        private boolean a;
        private int b;
        public int c;
        public int d;
        public byte[] e;

        static {
            f = new byte[]{0, 0, 1};
        }

        public a(int r1) {
            this.e = new byte[r1];
        }

        public void a() {
            this.a = false;
            this.c = 0;
            this.b = 0;
        }

        public void a(byte[] r4, int r5, int r6) {
            if (this.a == true) goto L5;
            return;
        L5:
            int r7 = r6 - r5;
            byte[] r0 = this.e;
            int r1 = r0.length;
            int r2 = this.c + r7;
            if (r1 >= r2) goto L8;
            this.e = Arrays.copyOf(r0, r2 * 2);
        L8:
            System.arraycopy(r4, r5, this.e, this.c, r7);
            this.c += r7;
        }

        public boolean a(int r9, int r10) {
            int r0 = this.b;
            if (r0 == 0) goto L30;
            int r4 = 2;
            if (r0 != 1) goto L7;
            if (r9 == 181) goto L28;
        L27:
            kc.d("H263Reader", "Unexpected start code value");
            a();
        L32:
            byte[] r11 = f;
            a(r11, 0, r11.length);
            return false;
        L28:
            this.b = r4;
            goto L32
        L7:
            if (r0 == 2) goto L23;
            r4 = 4;
            if (r0 == 3) goto L19;
            if (r0 != 4) goto L17;
            if (r9 == 179) goto L14;
            if (r9 != 181) goto L32;
        L14:
            this.c -= r10;
            this.a = false;
            return true;
        L17:
            throw new IllegalStateException();
        L19:
            if ((r9 & 240) != 32) goto L27;
            this.d = this.c;
            goto L28
        L23:
            if (r9 > 31) goto L27;
            this.b = 3;
            goto L32
        L30:
            if (r9 != 176) goto L32;
            this.b = 1;
            this.a = true;
            goto L32
        }
    }

    private static final class b {
        private final ro a;
        private boolean b;
        private boolean c;
        private boolean d;
        private int e;
        private int f;
        private long g;
        private long h;

        public b(ro r1) {
            this.a = r1;
        }

        public void a() {
            this.b = false;
            this.c = false;
            this.d = false;
            this.e = -1;
        }

        public void a(int r5, long r6) {
            this.e = r5;
            this.d = false;
            boolean r1 = true;
            if (r5 != 182) goto L5;
        L8:
            boolean r3 = true;
        L9:
            this.b = r3;
            if (r5 == 182) goto L13;
            r1 = false;
        L13:
            this.c = r1;
            this.f = 0;
            this.h = r6;
            return;
        L5:
            if (r5 == 179) goto L8;
            r3 = false;
            goto L9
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
        public void a(long r8, int r10, boolean r11) {
            if (this.e != 182) goto L11;
            if (r11 == false) goto L11;
            if (this.b == false) goto L11;
            long r1 = this.h;
            if (r1 == (-9223372036854775807L)) goto L11;
            int r4 = (int) (r8 - this.g);
            boolean r3 = this.d;
            this.a.a(r1, r3 ? 1 : 0, r4, r10, null);
        L11:
            if (this.e == 179) goto L14;
            this.g = r8;
            return;
        }

        public void a(byte[] r3, int r4, int r5) {
            if (this.c == false) goto L13;
            int r1 = this.f;
            int r0 = (r4 + 1) - r1;
            if (r0 < r5) goto L7;
            this.f = r1 + (r5 - r4);
            return;
        L7:
            if (((r3[r0] & 192) >> 6) != 0) goto L9;
            boolean r6 = true;
        L10:
            this.d = r6;
            this.c = false;
            return;
        L9:
            r6 = false;
            goto L10
        }
    }

    static {
        l = new float[]{1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    }

    ea(wp r5) {
        this.a = r5;
        this.c = new boolean[4];
        this.d = new a(TJ.FLAG_FORCESSE3);
        this.k = -9223372036854775807L;
        if (r5 == null) goto L5;
        this.e = new tf(178, TJ.FLAG_FORCESSE3);
        yg r6 = new yg();
    L6:
        this.b = r6;
        return;
    L5:
        r6 = null;
        this.e = null;
        goto L6
    }

    private static d9 a(a r8, int r9, String r10) {
        byte[] r11 = Arrays.copyOf(r8.e, r8.c);
        xg r0 = new xg(r11);
        r0.e(r9);
        r0.e(4);
        r0.g();
        r0.d(8);
        if (r0.f() == false) goto L5;
        r0.d(4);
        r0.d(3);
    L5:
        int r12 = r0.a(4);
        float r2 = 1.0f;
        if (r12 != 15) goto L11;
        int r13 = r0.a(8);
        int r1 = r0.a(8);
        if (r1 == 0) goto L14;
        r2 = r13 / r1;
    L16:
        if (r0.f() == false) goto L21;
        r0.d(2);
        r0.d(1);
        if (r0.f() == false) goto L21;
        r0.d(15);
        r0.g();
        r0.d(15);
        r0.g();
        r0.d(15);
        r0.g();
        r0.d(3);
        r0.d(11);
        r0.g();
        r0.d(15);
        r0.g();
    L21:
        if (r0.a(2) == 0) goto L23;
        kc.d("H263Reader", "Unhandled video object layer shape");
    L23:
        r0.g();
        int r14 = r0.a(16);
        r0.g();
        if (r0.f() == false) goto L31;
        if (r14 != 0) goto L27;
        kc.d("H263Reader", "Invalid vop_increment_time_resolution");
        goto L31
    L27:
        int r15 = r14 - 1;
        int r3 = 0;
    L28:
        if (r15 <= 0) goto L30;
        r3 = r3 + 1;
        r15 = r15 >> 1;
        goto L28
    L30:
        r0.d(r3);
    L31:
        r0.g();
        int r4 = r0.a(13);
        r0.g();
        int r16 = r0.a(13);
        r0.g();
        r0.g();
        return new d9.b().c(r10).f("video/mp4v-es").q(r4).g(r16).b(r2).a(Collections.singletonList(r11)).a();
    L14:
        kc.d("H263Reader", "Invalid aspect ratio");
        goto L16
    L11:
        float[] r5 = l;
        if (r12 >= r5.length) goto L14;
        r2 = r5[r12];
        goto L16
    }

    @Override // com.applovin.impl.o7
    public void a() {
        uf.a(this.c);
        this.d.a();
        b r0 = this.f;
        if (r0 == null) goto L5;
        r0.a();
    L5:
        tf r1 = this.e;
        if (r1 == null) goto L8;
        r1.b();
    L8:
        this.g = 0;
        this.k = -9223372036854775807L;
    }

    @Override // com.applovin.impl.o7
    public void a(long r3, int r5) {
        if (r3 == (-9223372036854775807L)) goto L6;
        this.k = r3;
        return;
    }

    @Override // com.applovin.impl.o7
    public void a(k8 r3, ep.d r4) {
        r4.a();
        this.h = r4.b();
        ro r0 = r3.a(r4.c(), 2);
        this.i = r0;
        this.f = new b(r0);
        wp r1 = this.a;
        if (r1 == null) goto L6;
        r1.a(r3, r4);
        return;
    }

    @Override // com.applovin.impl.o7
    public void a(yg r14) {
        a1.b(this.f);
        a1.b(this.i);
        int r0 = r14.d();
        int r1 = r14.e();
        byte[] r2 = r14.c();
        this.g += (long) r14.a();
        this.i.a(r14, r14.a());
    L3:
        int r3 = uf.a(r2, r0, r1, this.c);
        if (r3 == r1) goto L6;
        int r5 = r3 + 3;
        int r4 = r14.c()[r5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r6 = r3 - r0;
        int r9 = 0;
        if (this.j == true) goto L22;
        if (r6 <= 0) goto L16;
        this.d.a(r2, r0, r3);
    L16:
        if (r6 >= 0) goto L18;
        int r7 = -r6;
    L20:
        if (this.d.a(r4, r7) == false) goto L22;
        ro r8 = this.i;
        a r10 = this.d;
        r8.a(a(r10, r10.d, (String) a1.a(this.h)));
        this.j = true;
        goto L22
    L18:
        r7 = 0;
    L22:
        this.f.a(r2, r0, r3);
        tf r11 = this.e;
        if (r11 == null) goto L35;
        if (r6 <= 0) goto L26;
        r11.a(r2, r0, r3);
    L28:
        if (this.e.a(r9) == false) goto L31;
        tf r12 = this.e;
        ((yg) yp.a(this.b)).a(this.e.d, uf.c(r12.d, r12.e));
        ((wp) yp.a(this.a)).a(this.k, this.b);
    L31:
        if (r4 != 178) goto L35;
        if (r14.c()[r3 + 2] != 1) goto L35;
        this.e.b(r4);
        goto L35
    L26:
        r9 = -r6;
    L35:
        int r13 = r1 - r3;
        this.f.a(this.g - ((long) r13), r13, this.j);
        this.f.a(r4, this.k);
        r0 = r5;
        goto L3
    L6:
        if (this.j == true) goto L8;
        this.d.a(r2, r0, r1);
    L8:
        this.f.a(r2, r0, r1);
        tf r15 = this.e;
        if (r15 == null) goto L41;
        r15.a(r2, r0, r1);
        return;
    }

    @Override // com.applovin.impl.o7
    public void b() {
    }
}
