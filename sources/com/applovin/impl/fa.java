package com.applovin.impl;

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public final class fa implements o7 {
    private final jj a;
    private final boolean b;
    private final boolean c;
    private final tf d;
    private final tf e;
    private final tf f;
    private long g;
    private final boolean[] h;
    private String i;
    private ro j;
    private b k;
    private boolean l;
    private long m;
    private boolean n;
    private final yg o;

    static /* synthetic */ class a {
    }

    private static final class b {
        private final ro a;
        private final boolean b;
        private final boolean c;
        private final SparseArray d;
        private final SparseArray e;
        private final zg f;
        private byte[] g;
        private int h;
        private int i;
        private long j;
        private boolean k;
        private long l;
        private a m;
        private a n;
        private boolean o;
        private long p;
        private long q;
        private boolean r;

        private static final class a {
            private boolean a;
            private boolean b;
            private uf.b c;
            private int d;
            private int e;
            private int f;
            private int g;
            private boolean h;
            private boolean i;
            private boolean j;
            private boolean k;
            private int l;
            private int m;
            private int n;
            private int o;
            private int p;

            private a() {
            }

            /* synthetic */ a(a r1) {
                this();
            }

            private boolean a(a r7) {
                if (this.a == true) goto L6;
                return false;
            L6:
                if (r7.a == true) goto L8;
                return true;
            L8:
                uf.b r0 = (uf.b) a1.b(this.c);
                uf.b r3 = (uf.b) a1.b(r7.c);
                if (this.f == r7.f) goto L11;
            L44:
                return true;
            L11:
                if (this.g != r7.g) goto L44;
                if (this.h != r7.h) goto L44;
                if (this.i == true) goto L17;
            L20:
                int r4 = this.d;
                int r5 = r7.d;
                if (r4 == r5) goto L24;
                if (r4 == 0) goto L44;
                if (r5 == 0) goto L44;
            L24:
                int r1 = r0.k;
                if (r1 == 0) goto L27;
            L32:
                if (r1 == 1) goto L34;
            L39:
                boolean r2 = this.k;
                if (r2 != r7.k) goto L44;
                if (r2 == true) goto L43;
                return false;
            L43:
                if (this.l != r7.l) goto L44;
                return false;
            L34:
                if (r3.k != 1) goto L39;
                if (this.o != r7.o) goto L44;
                if (this.p != r7.p) goto L44;
            L27:
                if (r3.k != 0) goto L32;
                if (this.m != r7.m) goto L44;
                if (this.n != r7.n) goto L44;
            L17:
                if (r7.i == false) goto L20;
                if (this.j != r7.j) goto L44;
                goto L20
            }

            static /* synthetic */ boolean a(a r0, a r1) {
                return r0.a(r1);
            }

            public void a() {
                this.b = false;
                this.a = false;
            }

            public void a(int r1) {
                this.e = r1;
                this.b = true;
            }

            public void a(uf.b r1, int r2, int r3, int r4, int r5, boolean r6, boolean r7, boolean r8, boolean r9, int r10, int r11, int r12, int r13, int r14) {
                this.c = r1;
                this.d = r2;
                this.e = r3;
                this.f = r4;
                this.g = r5;
                this.h = r6;
                this.i = r7;
                this.j = r8;
                this.k = r9;
                this.l = r10;
                this.m = r11;
                this.n = r12;
                this.o = r13;
                this.p = r14;
                this.a = true;
                this.b = true;
            }

            public boolean b() {
                if (this.b == false) goto L9;
                int r0 = this.e;
                if (r0 != 7) goto L7;
            L8:
                return true;
            L7:
                if (r0 == 2) goto L8;
            L9:
                return false;
            }
        }

        public b(ro r1, boolean r2, boolean r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = new SparseArray();
            this.e = new SparseArray();
            a r4 = null;
            this.m = new a(r4);
            this.n = new a(r4);
            byte[] r5 = new byte[TJ.FLAG_FORCESSE3];
            this.g = r5;
            this.f = new zg(r5, 0, 0);
            b();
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
        private void a(int r9) {
            long r1 = this.q;
            if (r1 != (-9223372036854775807L)) goto L5;
            return;
        L5:
            boolean r3 = this.r;
            int r4 = (int) (this.j - this.p);
            this.a.a(r1, r3 ? 1 : 0, r4, r9, null);
        }

        public void a(long r1, int r3, long r4) {
            this.i = r3;
            this.l = r4;
            this.j = r1;
            if (this.b == false) goto L6;
            if (r3 != 1) goto L6;
        L12:
            a r2 = this.m;
            this.m = this.n;
            this.n = r2;
            r2.a();
            this.h = 0;
            this.k = true;
            return;
        L6:
            if (this.c == true) goto L8;
            return;
        L8:
            if (r3 == 5) goto L12;
            if (r3 == 1) goto L12;
            if (r3 == 2) goto L12;
        }

        public void a(uf.a r3) {
            this.e.append(r3.a, r3);
        }

        public void a(uf.b r3) {
            this.d.append(r3.d, r3);
        }

        public void a(byte[] r23, int r24, int r25) {
            if (this.k == true) goto L5;
            return;
        L5:
            int r2 = r25 - r24;
            byte[] r3 = this.g;
            int r4 = r3.length;
            int r5 = this.h + r2;
            if (r4 >= r5) goto L8;
            this.g = Arrays.copyOf(r3, r5 * 2);
        L8:
            System.arraycopy(r23, r24, this.g, this.h, r2);
            int r1 = this.h + r2;
            this.h = r1;
            this.f.a(this.g, 0, r1);
            if (this.f.a(8) == true) goto L11;
            return;
        L11:
            this.f.g();
            int r9 = this.f.b(2);
            this.f.d(5);
            if (this.f.b() == true) goto L14;
            return;
        L14:
            this.f.f();
            if (this.f.b() == true) goto L17;
            return;
        L17:
            int r10 = this.f.f();
            if (this.c == true) goto L22;
            this.k = false;
            this.n.a(r10);
            return;
        L22:
            if (this.f.b() == true) goto L24;
            return;
        L24:
            int r12 = this.f.f();
            if (this.e.indexOfKey(r12) >= 0) goto L28;
            this.k = false;
            return;
        L28:
            uf.a r6 = (uf.a) this.e.get(r12);
            uf.b r8 = (uf.b) this.d.get(r6.b);
            if (r8.h == false) goto L35;
            if (this.f.a(2) == true) goto L33;
            return;
        L33:
            this.f.d(2);
        L35:
            if (this.f.a(r8.j) == true) goto L37;
            return;
        L37:
            int r11 = this.f.b(r8.j);
            if (r8.i == false) goto L40;
            boolean r13 = false;
        L50:
            boolean r14 = false;
            boolean r15 = false;
        L52:
            if (this.i != 5) goto L54;
            boolean r16 = true;
        L55:
            if (r16 == true) goto L57;
            int r17 = 0;
        L61:
            int r7 = r8.k;
            if (r7 == 0) goto L64;
            if (r7 == 1) goto L76;
        L88:
            int r18 = 0;
        L89:
            int r19 = 0;
        L90:
            int r20 = 0;
        L91:
            int r21 = 0;
        L92:
            this.n.a(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21);
            this.k = false;
            return;
        L76:
            if (r8.m == true) goto L88;
            if (this.f.b() == true) goto L80;
            return;
        L80:
            int r22 = this.f.e();
            if (r6.c == false) goto L87;
            if (r13 == true) goto L87;
            if (this.f.b() == true) goto L86;
            return;
        L86:
            r21 = this.f.e();
            r20 = r22;
            r18 = 0;
            r19 = 0;
        L87:
            r20 = r22;
            r18 = 0;
            r19 = 0;
            goto L91
        L64:
            if (this.f.a(r8.l) == true) goto L66;
            return;
        L66:
            int r26 = this.f.b(r8.l);
            if (r6.c == false) goto L73;
            if (r13 == true) goto L73;
            if (this.f.b() == true) goto L72;
            return;
        L72:
            r19 = this.f.e();
            r18 = r26;
        L73:
            r18 = r26;
            goto L89
        L57:
            if (this.f.b() == true) goto L59;
            return;
        L59:
            r17 = this.f.f();
            goto L61
        L54:
            r16 = false;
            goto L55
        L40:
            if (this.f.a(1) == true) goto L42;
            return;
        L42:
            boolean r27 = this.f.c();
            if (r27 == true) goto L45;
            r13 = r27;
            goto L50
        L45:
            if (this.f.a(1) == true) goto L47;
            return;
        L47:
            r13 = r27;
            r15 = this.f.c();
            r14 = true;
            goto L52
        }

        public boolean a() {
            return this.c;
        }

        public boolean a(long r6, int r8, boolean r9, boolean r10) {
            boolean r1 = false;
            if (this.i != 9) goto L5;
        L8:
            if (r9 == true) goto L10;
        L12:
            this.p = this.j;
            this.q = this.l;
            this.r = false;
            this.o = true;
        L14:
            if (this.b == false) goto L16;
            r10 = this.n.b();
        L16:
            boolean r7 = this.r;
            int r11 = this.i;
            if (r11 == 5) goto L20;
            if (r10 == false) goto L21;
            if (r11 == 1) goto L20;
        L21:
            boolean r12 = r7 | r1;
            this.r = r12;
            return r12;
        L20:
            r1 = true;
            goto L21
        L10:
            if (this.o == false) goto L12;
            a(r8 + ((int) (r6 - this.j)));
            goto L12
        L5:
            if (this.c == false) goto L14;
            if (a.a(this.n, this.m) == false) goto L14;
            goto L8
        }

        public void b() {
            this.k = false;
            this.o = false;
            this.n.a();
        }
    }

    public fa(jj r1, boolean r2, boolean r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.h = new boolean[3];
        this.d = new tf(7, TJ.FLAG_FORCESSE3);
        this.e = new tf(8, TJ.FLAG_FORCESSE3);
        this.f = new tf(6, TJ.FLAG_FORCESSE3);
        this.m = -9223372036854775807L;
        this.o = new yg();
    }

    private void a(long r8, int r10, int r11, long r12) {
        if (this.l == true) goto L5;
    L6:
        this.d.a(r11);
        this.e.a(r11);
        if (this.l == true) goto L14;
        if (this.d.a() == true) goto L11;
    L22:
        if (this.f.a(r11) == false) goto L25;
        tf r13 = this.f;
        int r14 = uf.c(r13.d, r13.e);
        this.o.a(this.f.d, r14);
        this.o.f(4);
        this.a.a(r12, this.o);
    L25:
        if (this.k.a(r8, r10, this.l, this.n) == false) goto L28;
        this.n = false;
        return;
    L28:
        return;
    L11:
        if (this.e.a() == false) goto L22;
        ArrayList r0 = new ArrayList();
        tf r2 = this.d;
        r0.add(Arrays.copyOf(r2.d, r2.e));
        tf r3 = this.e;
        r0.add(Arrays.copyOf(r3.d, r3.e));
        tf r4 = this.d;
        uf.b r5 = uf.c(r4.d, 3, r4.e);
        tf r6 = this.e;
        uf.a r1 = uf.b(r6.d, 3, r6.e);
        String r7 = m3.a(r5.a, r5.b, r5.c);
        this.j.a(new d9.b().c(this.i).f("video/avc").a(r7).q(r5.e).g(r5.f).b(r5.g).a(r0).a());
        this.l = true;
        this.k.a(r5);
        this.k.a(r1);
        this.d.b();
    L20:
        tf r9 = this.e;
    L16:
        r9.b();
        goto L22
    L14:
        if (this.d.a() == false) goto L18;
        tf r15 = this.d;
        uf.b r16 = uf.c(r15.d, 3, r15.e);
        this.k.a(r16);
        r9 = this.d;
        goto L16
    L18:
        if (this.e.a() == false) goto L22;
        tf r17 = this.e;
        uf.a r18 = uf.b(r17.d, 3, r17.e);
        this.k.a(r18);
        goto L20
    L5:
        if (this.k.a() == false) goto L22;
        goto L6
    }

    private void a(long r8, int r10, long r11) {
        if (this.l == true) goto L5;
    L6:
        this.d.b(r10);
        this.e.b(r10);
    L7:
        this.f.b(r10);
        this.k.a(r8, r10, r11);
        return;
    L5:
        if (this.k.a() == false) goto L7;
        goto L6
    }

    private void a(byte[] r2, int r3, int r4) {
        if (this.l == true) goto L5;
    L6:
        this.d.a(r2, r3, r4);
        this.e.a(r2, r3, r4);
    L7:
        this.f.a(r2, r3, r4);
        this.k.a(r2, r3, r4);
        return;
    L5:
        if (this.k.a() == false) goto L7;
        goto L6
    }

    private void c() {
        a1.b(this.j);
        yp.a(this.k);
    }

    @Override // com.applovin.impl.o7
    public void a() {
        this.g = 0;
        this.n = false;
        this.m = -9223372036854775807L;
        uf.a(this.h);
        this.d.b();
        this.e.b();
        this.f.b();
        b r0 = this.k;
        if (r0 == null) goto L6;
        r0.b();
        return;
    }

    @Override // com.applovin.impl.o7
    public void a(long r4, int r6) {
        if (r4 == (-9223372036854775807L)) goto L5;
        this.m = r4;
    L5:
        boolean r5 = this.n;
        if ((r6 & 2) == 0) goto L8;
        boolean r7 = true;
    L9:
        this.n = r5 | r7;
        return;
    L8:
        r7 = false;
        goto L9
    }

    @Override // com.applovin.impl.o7
    public void a(k8 r5, ep.d r6) {
        r6.a();
        this.i = r6.b();
        ro r0 = r5.a(r6.c(), 2);
        this.j = r0;
        this.k = new b(r0, this.b, this.c);
        this.a.a(r5, r6);
    }

    @Override // com.applovin.impl.o7
    public void a(yg r15) {
        c();
        int r0 = r15.d();
        int r1 = r15.e();
        byte[] r2 = r15.c();
        this.g += (long) r15.a();
        this.j.a(r15, r15.a());
    L3:
        int r16 = uf.a(r2, r0, r1, this.h);
        if (r16 == r1) goto L5;
        int r6 = uf.b(r2, r16);
        int r3 = r16 - r0;
        if (r3 <= 0) goto L10;
        a(r2, r0, r16);
    L10:
        int r10 = r1 - r16;
        long r4 = this.g - ((long) r10);
        if (r3 >= 0) goto L13;
        int r11 = -r3;
    L14:
        a(r4, r10, r11, this.m);
        a(r4, r6, this.m);
        r0 = r16 + 3;
        goto L3
    L13:
        r11 = 0;
        goto L14
    L5:
        a(r2, r0, r1);
    }

    @Override // com.applovin.impl.o7
    public void b() {
    }
}
