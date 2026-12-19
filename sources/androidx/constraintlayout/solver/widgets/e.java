package androidx.constraintlayout.solver.widgets;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class e extends j {
    private int A1;
    private int c1;
    private int d1;
    private int e1;
    private int f1;
    private int g1;
    private int h1;
    private float i1;
    private float j1;
    private float k1;
    private float l1;
    private float m1;
    private float n1;
    private int o1;
    private int p1;
    private int q1;
    private int r1;
    private int s1;
    private int t1;
    private int u1;
    private ArrayList<a> v1;
    private ConstraintWidget[] w1;
    private ConstraintWidget[] x1;
    private int[] y1;
    private ConstraintWidget[] z1;

    private class a {
        private int a;
        private ConstraintWidget b;
        int c;
        private ConstraintAnchor d;
        private ConstraintAnchor e;
        private ConstraintAnchor f;
        private ConstraintAnchor g;
        private int h;
        private int i;
        private int j;
        private int k;
        private int l;
        private int m;
        private int n;
        private int o;
        private int p;
        private int q;
        final /* synthetic */ e r;

        public a(e r1, int r2, ConstraintAnchor r3, ConstraintAnchor r4, ConstraintAnchor r5, ConstraintAnchor r6, int r7) {
            this.r = r1;
            this.a = r2;
            this.d = r3;
            this.e = r4;
            this.f = r5;
            this.g = r6;
            this.h = r1.l1();
            this.i = r1.n1();
            this.j = r1.m1();
            this.k = r1.k1();
            this.q = r7;
        }

        static /* synthetic */ ConstraintWidget a(a r0) {
            return r0.b;
        }

        private void h() {
            this.l = 0;
            this.m = 0;
            this.b = null;
            this.c = 0;
            int r1 = this.o;
            int r2 = 0;
        L3:
            if (r2 >= r1) goto L26;
            if ((this.n + r2) >= e.P1(this.r)) goto L33;
            ConstraintWidget r3 = e.Q1(this.r)[this.n + r2];
            if (this.a != 0) goto L17;
            int r4 = r3.U();
            int r6 = e.B1(this.r);
            if (r3.T() != 8) goto L12;
            r6 = 0;
        L12:
            this.l += r4 + r6;
            int r5 = e.O1(this.r, r3, this.q);
            if (this.b != null) goto L15;
        L16:
            this.b = r3;
            this.c = r5;
            this.m = r5;
        L25:
            r2 = r2 + 1;
            goto L3
        L15:
            if (this.c >= r5) goto L25;
        L17:
            int r7 = e.N1(this.r, r3, this.q);
            int r8 = e.O1(this.r, r3, this.q);
            int r9 = e.C1(this.r);
            if (r3.T() != 8) goto L20;
            r9 = 0;
        L20:
            this.m += r8 + r9;
            if (this.b != null) goto L23;
        L24:
            this.b = r3;
            this.c = r7;
            this.l = r7;
            goto L25
        L23:
            if (this.c >= r7) goto L25;
        L33:
            return;
        }

        public void b(ConstraintWidget r7) {
            int r2 = 0;
            if (this.a != 0) goto L16;
            int r0 = e.N1(this.r, r7, this.q);
            if (r7.B() != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) goto L7;
            this.p++;
            r0 = 0;
        L7:
            int r3 = e.B1(this.r);
            if (r7.T() == 8) goto L11;
            r2 = r3;
        L11:
            this.l += r0 + r2;
            int r1 = e.O1(this.r, r7, this.q);
            if (this.b != null) goto L14;
        L15:
            this.b = r7;
            this.c = r1;
            this.m = r1;
        L28:
            this.o++;
            return;
        L14:
            if (this.c >= r1) goto L28;
        L16:
            int r4 = e.N1(this.r, r7, this.q);
            int r5 = e.O1(this.r, r7, this.q);
            if (r7.R() != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) goto L19;
            this.p++;
            r5 = 0;
        L19:
            int r6 = e.C1(this.r);
            if (r7.T() == 8) goto L23;
            r2 = r6;
        L23:
            this.m += r5 + r2;
            if (this.b != null) goto L26;
        L27:
            this.b = r7;
            this.c = r4;
            this.l = r4;
            goto L28
        L26:
            if (this.c >= r4) goto L28;
            goto L27
        }

        public void c() {
            this.c = 0;
            this.b = null;
            this.l = 0;
            this.m = 0;
            this.n = 0;
            this.o = 0;
            this.p = 0;
        }

        public void d(boolean r17, int r18, boolean r19) {
            int r1 = this.o;
            int r3 = 0;
        L3:
            if (r3 >= r1) goto L11;
            if ((this.n + r3) >= e.P1(this.r)) goto L11;
            ConstraintWidget r4 = e.Q1(this.r)[this.n + r3];
            if (r4 == null) goto L10;
            r4.l0();
        L10:
            r3 = r3 + 1;
        L11:
            if (r1 != 0) goto L13;
            return;
        L13:
            if (this.b == null) goto L205;
            if (r19 == false) goto L18;
            if (r18 != 0) goto L18;
            boolean r5 = true;
        L19:
            int r6 = 0;
            int r7 = -1;
            int r8 = -1;
        L20:
            if (r6 >= r1) goto L33;
            if (r17 == false) goto L23;
            int r9 = (r1 - 1) - r6;
        L25:
            if ((this.n + r9) >= e.P1(this.r)) goto L33;
            if (e.Q1(this.r)[this.n + r9].T() != 0) goto L32;
            if (r7 != (-1)) goto L31;
            r7 = r6;
        L31:
            r8 = r6;
        L32:
            r6 = r6 + 1;
            goto L20
        L23:
            r9 = r6;
        L33:
            ConstraintWidget r10 = null;
            if (this.a != 0) goto L114;
            ConstraintWidget r11 = this.b;
            r11.S0(e.R1(this.r));
            int r12 = this.i;
            if (r18 <= 0) goto L38;
            r12 = r12 + e.C1(this.r);
        L38:
            r11.K.a(this.e, r12);
            if (r19 == false) goto L41;
            r11.M.a(this.g, this.k);
        L41:
            if (r18 <= 0) goto L44;
            this.e.d.M.a(r11.K, 0);
        L44:
            if (e.S1(this.r) == 3) goto L46;
        L59:
            ConstraintWidget r13 = r11;
        L60:
            int r14 = 0;
        L61:
            if (r14 >= r1) goto L206;
            if (r17 == false) goto L64;
            int r15 = (r1 - 1) - r14;
        L66:
            if ((this.n + r15) >= e.P1(this.r)) goto L207;
            ConstraintWidget r16 = e.Q1(this.r)[this.n + r15];
            if (r14 != 0) goto L71;
            r16.k(r16.f808J, this.d, this.h);
        L71:
            if (r15 != 0) goto L83;
            int r20 = e.T1(this.r);
            float r110 = e.U1(this.r);
            if (this.n == 0) goto L75;
        L77:
            if (r19 == true) goto L79;
        L81:
            r16.B0(r20);
            r16.A0(r110);
            goto L83
        L79:
            if (e.F1(this.r) == (-1)) goto L81;
            r20 = e.F1(this.r);
            r110 = e.G1(this.r);
            goto L81
        L75:
            if (e.D1(this.r) == (-1)) goto L77;
            r20 = e.D1(this.r);
            r110 = e.E1(this.r);
        L83:
            if (r14 != (r1 - 1)) goto L85;
            r16.k(r16.L, this.f, this.j);
        L85:
            if (r10 == null) goto L92;
            r16.f808J.a(r10.L, e.B1(this.r));
            if (r14 != r7) goto L89;
            r16.f808J.u(this.h);
        L89:
            r10.L.a(r16.f808J, 0);
            if (r14 != (r8 + 1)) goto L92;
            r10.L.u(this.j);
        L92:
            if (r16 == r11) goto L113;
            if (e.S1(this.r) == 3) goto L96;
        L101:
            int r21 = e.S1(this.r);
            if (r21 != 0) goto L104;
            ConstraintAnchor r22 = r16.K;
            ConstraintAnchor r111 = r11.K;
        L111:
            r22.a(r111, 0);
            goto L113
        L104:
            if (r21 == 1) goto L109;
            ConstraintAnchor r23 = r16.K;
            if (r5 == false) goto L108;
            r23.a(this.e, this.i);
            r16.M.a(this.g, this.k);
            goto L113
        L108:
            r23.a(r11.K, 0);
        L109:
            r22 = r16.M;
            r111 = r11.M;
            goto L111
        L96:
            if (r13.X() == false) goto L101;
            if (r16 == r13) goto L101;
            if (r16.X() == false) goto L101;
            r22 = r16.N;
            r111 = r13.N;
        L113:
            r14 = r14 + 1;
            r10 = r16;
            goto L61
        L207:
            return;
        L64:
            r15 = r14;
            goto L66
        L206:
            return;
        L46:
            if (r11.X() == true) goto L59;
            int r112 = 0;
        L48:
            if (r112 >= r1) goto L59;
            if (r17 == false) goto L51;
            int r113 = (r1 - 1) - r112;
        L53:
            if ((this.n + r113) >= e.P1(this.r)) goto L59;
            r13 = e.Q1(this.r)[this.n + r113];
            if (r13.X() == true) goto L60;
            r112 = r112 + 1;
            goto L48
        L51:
            r113 = r112;
            goto L53
        L114:
            ConstraintWidget r24 = this.b;
            r24.B0(e.T1(this.r));
            int r25 = this.h;
            if (r18 <= 0) goto L117;
            r25 = r25 + e.B1(this.r);
        L117:
            if (r17 == false) goto L123;
            r24.L.a(this.f, r25);
            if (r19 == false) goto L121;
            r24.f808J.a(this.d, this.j);
        L121:
            if (r18 <= 0) goto L129;
            ConstraintAnchor r26 = this.f.d.f808J;
            ConstraintAnchor r114 = r24.L;
        L128:
            r26.a(r114, 0);
        L129:
            int r27 = 0;
        L130:
            if (r27 >= r1) goto L208;
            if ((this.n + r27) >= e.P1(this.r)) goto L209;
            ConstraintWidget r115 = e.Q1(this.r)[this.n + r27];
            if (r27 != 0) goto L147;
            r115.k(r115.K, this.e, this.i);
            int r116 = e.R1(this.r);
            float r117 = e.H1(this.r);
            if (this.n == 0) goto L139;
        L141:
            if (r19 == true) goto L143;
        L145:
            r115.S0(r116);
            r115.R0(r117);
            goto L147
        L143:
            if (e.K1(this.r) == (-1)) goto L145;
            r116 = e.K1(this.r);
            r117 = e.L1(this.r);
            goto L145
        L139:
            if (e.I1(this.r) == (-1)) goto L141;
            r116 = e.I1(this.r);
            r117 = e.J1(this.r);
        L147:
            if (r27 != (r1 - 1)) goto L149;
            r115.k(r115.M, this.g, this.k);
        L149:
            if (r10 == null) goto L156;
            r115.K.a(r10.M, e.C1(this.r));
            if (r27 != r7) goto L153;
            r115.K.u(this.i);
        L153:
            r10.M.a(r115.K, 0);
            if (r27 != (r8 + 1)) goto L156;
            r10.M.u(this.k);
        L156:
            if (r115 == r24) goto L181;
            int r118 = e.M1(this.r);
            if (r17 == false) goto L169;
            if (r118 != 0) goto L161;
        L166:
            ConstraintAnchor r28 = r115.L;
            ConstraintAnchor r119 = r24.L;
        L167:
            r28.a(r119, 0);
            goto L181
        L161:
            if (r118 == 1) goto L165;
            if (r118 != 2) goto L181;
            r115.f808J.a(r24.f808J, 0);
            goto L166
        L165:
            r28 = r115.f808J;
            r119 = r24.f808J;
            goto L167
        L169:
            if (r118 == 0) goto L178;
            if (r118 == 1) goto L177;
            if (r118 != 2) goto L181;
            ConstraintAnchor r29 = r115.f808J;
            if (r5 == false) goto L176;
            r29.a(this.d, this.h);
            r115.L.a(this.f, this.j);
            goto L181
        L176:
            r29.a(r24.f808J, 0);
        L177:
            ConstraintAnchor r30 = r115.L;
            ConstraintAnchor r120 = r24.L;
        L179:
            r30.a(r120, 0);
            goto L181
        L178:
            r30 = r115.f808J;
            r120 = r24.f808J;
        L181:
            r27 = r27 + 1;
            r10 = r115;
            goto L130
        L209:
            return;
        L208:
            return;
        L123:
            r24.f808J.a(this.d, r25);
            if (r19 == false) goto L126;
            r24.L.a(this.f, this.j);
        L126:
            if (r18 <= 0) goto L129;
            r26 = this.d.d.L;
            r114 = r24.f808J;
        L18:
            r5 = false;
            goto L19
        }

        public int e() {
            if (this.a != 1) goto L7;
            return this.m - e.C1(this.r);
        L7:
            return this.m;
        }

        public int f() {
            if (this.a != 0) goto L7;
            return this.l - e.B1(this.r);
        L7:
            return this.l;
        }

        public void g(int r9) {
            int r0 = this.p;
            if (r0 != 0) goto L5;
            return;
        L5:
            int r1 = this.o;
            int r10 = r9 / r0;
            int r2 = 0;
        L6:
            if (r2 >= r1) goto L26;
            if ((this.n + r2) >= e.P1(this.r)) goto L26;
            ConstraintWidget r3 = e.Q1(this.r)[this.n + r2];
            if (this.a != 0) goto L18;
            if (r3 == null) goto L25;
            if (r3.B() != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) goto L25;
            if (r3.p != 0) goto L25;
            e r4 = this.r;
            ConstraintWidget.DimensionBehaviour r5 = ConstraintWidget.DimensionBehaviour.FIXED;
            ConstraintWidget.DimensionBehaviour r6 = r3.R();
            int r7 = r3.y();
            int r8 = r10;
        L24:
            r4.p1(r3, r5, r8, r6, r7);
        L25:
            r2 = r2 + 1;
            goto L6
        L18:
            if (r3 == null) goto L25;
            if (r3.R() != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) goto L25;
            if (r3.q != 0) goto L25;
            r4 = this.r;
            r5 = r3.B();
            r8 = r3.U();
            r6 = ConstraintWidget.DimensionBehaviour.FIXED;
            r7 = r10;
        L26:
            h();
        }

        public void i(int r1) {
            this.n = r1;
        }

        public void j(int r1, ConstraintAnchor r2, ConstraintAnchor r3, ConstraintAnchor r4, ConstraintAnchor r5, int r6, int r7, int r8, int r9, int r10) {
            this.a = r1;
            this.d = r2;
            this.e = r3;
            this.f = r4;
            this.g = r5;
            this.h = r6;
            this.i = r7;
            this.j = r8;
            this.k = r9;
            this.q = r10;
        }
    }

    public e() {
        this.c1 = -1;
        this.d1 = -1;
        this.e1 = -1;
        this.f1 = -1;
        this.g1 = -1;
        this.h1 = -1;
        this.i1 = 0.5f;
        this.j1 = 0.5f;
        this.k1 = 0.5f;
        this.l1 = 0.5f;
        this.m1 = 0.5f;
        this.n1 = 0.5f;
        this.q1 = 2;
        this.r1 = 2;
        this.t1 = -1;
        this.v1 = new ArrayList();
        this.w1 = null;
        this.x1 = null;
        this.y1 = null;
        this.A1 = 0;
    }

    static /* synthetic */ int B1(e r0) {
        return r0.o1;
    }

    static /* synthetic */ int C1(e r0) {
        return r0.p1;
    }

    static /* synthetic */ int D1(e r0) {
        return r0.e1;
    }

    static /* synthetic */ float E1(e r0) {
        return r0.k1;
    }

    static /* synthetic */ int F1(e r0) {
        return r0.g1;
    }

    static /* synthetic */ float G1(e r0) {
        return r0.m1;
    }

    static /* synthetic */ float H1(e r0) {
        return r0.j1;
    }

    static /* synthetic */ int I1(e r0) {
        return r0.f1;
    }

    static /* synthetic */ float J1(e r0) {
        return r0.l1;
    }

    static /* synthetic */ int K1(e r0) {
        return r0.h1;
    }

    static /* synthetic */ float L1(e r0) {
        return r0.n1;
    }

    static /* synthetic */ int M1(e r0) {
        return r0.q1;
    }

    static /* synthetic */ int N1(e r0, ConstraintWidget r1, int r2) {
        return r0.X1(r1, r2);
    }

    static /* synthetic */ int O1(e r0, ConstraintWidget r1, int r2) {
        return r0.W1(r1, r2);
    }

    static /* synthetic */ int P1(e r0) {
        return r0.A1;
    }

    static /* synthetic */ ConstraintWidget[] Q1(e r0) {
        return r0.z1;
    }

    static /* synthetic */ int R1(e r0) {
        return r0.d1;
    }

    static /* synthetic */ int S1(e r0) {
        return r0.r1;
    }

    static /* synthetic */ int T1(e r0) {
        return r0.c1;
    }

    static /* synthetic */ float U1(e r0) {
        return r0.i1;
    }

    private void V1(boolean r12) {
        if (this.y1 != null) goto L5;
        return;
    L5:
        if (this.x1 != null) goto L7;
        return;
    L7:
        if (this.w1 == null) goto L89;
        int r1 = 0;
    L11:
        if (r1 >= this.A1) goto L13;
        this.z1[r1].l0();
        r1 = r1 + 1;
        goto L11
    L13:
        int[] r2 = this.y1;
        int r3 = r2[0];
        int r4 = r2[1];
        ConstraintWidget r5 = null;
        int r6 = 0;
    L15:
        if (r6 >= r3) goto L33;
        if (r12 == false) goto L18;
        int r7 = (r3 - r6) - 1;
    L19:
        ConstraintWidget r8 = this.x1[r7];
        if (r8 == null) goto L32;
        if (r8.T() == 8) goto L32;
        if (r6 != 0) goto L27;
        r8.k(r8.f808J, this.f808J, l1());
        r8.B0(this.c1);
        r8.A0(this.i1);
    L27:
        if (r6 != (r3 - 1)) goto L29;
        r8.k(r8.L, this.L, m1());
    L29:
        if (r6 <= 0) goto L31;
        r8.k(r8.f808J, r5.L, this.o1);
        r5.k(r5.L, r8.f808J, 0);
    L31:
        r5 = r8;
    L32:
        r6 = r6 + 1;
        goto L15
    L18:
        r7 = r6;
        goto L19
    L33:
        int r13 = 0;
    L34:
        if (r13 >= r4) goto L49;
        ConstraintWidget r9 = this.w1[r13];
        if (r9 == null) goto L48;
        if (r9.T() == 8) goto L48;
        if (r13 != 0) goto L43;
        r9.k(r9.K, this.K, n1());
        r9.S0(this.d1);
        r9.R0(this.j1);
    L43:
        if (r13 != (r4 - 1)) goto L45;
        r9.k(r9.M, this.M, k1());
    L45:
        if (r13 <= 0) goto L47;
        r9.k(r9.K, r5.M, this.p1);
        r5.k(r5.M, r9.K, 0);
    L47:
        r5 = r9;
    L48:
        r13 = r13 + 1;
        goto L34
    L49:
        int r14 = 0;
    L50:
        if (r14 >= r3) goto L90;
        int r10 = 0;
    L52:
        if (r10 >= r4) goto L70;
        int r11 = (r10 * r3) + r14;
        if (this.u1 != 1) goto L56;
        r11 = (r14 * r4) + r10;
    L56:
        ConstraintWidget[] r15 = this.z1;
        if (r11 >= r15.length) goto L69;
        ConstraintWidget r16 = r15[r11];
        if (r16 == null) goto L69;
        if (r16.T() == 8) goto L69;
        ConstraintWidget r17 = this.x1[r14];
        ConstraintWidget r18 = this.w1[r10];
        if (r16 == r17) goto L67;
        r16.k(r16.f808J, r17.f808J, 0);
        r16.k(r16.L, r17.L, 0);
    L67:
        if (r16 == r18) goto L69;
        r16.k(r16.K, r18.K, 0);
        r16.k(r16.M, r18.M, 0);
    L69:
        r10 = r10 + 1;
        goto L52
    L70:
        r14 = r14 + 1;
        goto L50
    L90:
        return;
    }

    private final int W1(ConstraintWidget r10, int r11) {
        if (r10 != null) goto L6;
        return 0;
    L6:
        if (r10.R() != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) goto L24;
        int r1 = r10.q;
        if (r1 != 0) goto L11;
        return 0;
    L11:
        if (r1 != 2) goto L16;
        int r12 = (int) (r10.x * r11);
        if (r12 == r10.y()) goto L15;
        r10.M0(true);
        p1(r10, r10.B(), r10.U(), ConstraintWidget.DimensionBehaviour.FIXED, r12);
    L15:
        return r12;
    L16:
        if (r1 != 1) goto L20;
        return r10.y();
    L20:
        if (r1 != 3) goto L24;
        return (int) ((r10.U() * r10.Y) + 0.5f);
    L24:
        return r10.y();
    }

    private final int X1(ConstraintWidget r10, int r11) {
        if (r10 != null) goto L6;
        return 0;
    L6:
        if (r10.B() != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) goto L24;
        int r1 = r10.p;
        if (r1 != 0) goto L11;
        return 0;
    L11:
        if (r1 != 2) goto L16;
        int r12 = (int) (r10.u * r11);
        if (r12 == r10.U()) goto L15;
        r10.M0(true);
        p1(r10, ConstraintWidget.DimensionBehaviour.FIXED, r12, r10.R(), r10.y());
    L15:
        return r12;
    L16:
        if (r1 != 1) goto L20;
        return r10.U();
    L20:
        if (r1 != 3) goto L24;
        return (int) ((r10.y() * r10.Y) + 0.5f);
    L24:
        return r10.U();
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:103:0x010b -> B:40:0x0057). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:104:0x010d -> B:40:0x0057). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:106:0x0113 -> B:40:0x0057). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:107:0x0115 -> B:40:0x0057). Please report as a decompilation issue!!! */
    private void Y1(ConstraintWidget[] r11, int r12, int r13, int r14, int[] r15) {
        int r1 = this.t1;
        if (r13 != 0) goto L18;
        if (r1 > 0) goto L17;
        r1 = 0;
        int r2 = 0;
        int r3 = 0;
    L6:
        if (r2 >= r12) goto L17;
        if (r2 <= 0) goto L9;
        r3 = r3 + this.o1;
    L9:
        ConstraintWidget r4 = r11[r2];
        if (r4 == null) goto L16;
        r3 = r3 + X1(r4, r14);
        if (r3 > r14) goto L17;
        r1 = r1 + 1;
    L16:
        r2 = r2 + 1;
    L17:
        int r5 = r1;
        r1 = 0;
    L33:
        if (this.y1 != null) goto L36;
        this.y1 = new int[2];
    L36:
        if (r1 != 0) goto L38;
        if (r13 != 1) goto L38;
    L40:
        boolean r6 = true;
    L42:
        if (r6 == true) goto L109;
        if (r13 != 0) goto L45;
        r1 = (int) Math.ceil(r12 / r5);
    L46:
        ConstraintWidget[] r7 = this.x1;
        if (r7 != null) goto L49;
    L52:
        this.x1 = new ConstraintWidget[r5];
    L53:
        ConstraintWidget[] r8 = this.w1;
        if (r8 != null) goto L56;
    L59:
        this.w1 = new ConstraintWidget[r1];
    L60:
        int r9 = 0;
    L61:
        if (r9 >= r5) goto L85;
        int r10 = 0;
    L63:
        if (r10 >= r1) goto L84;
        int r16 = (r10 * r5) + r9;
        if (r13 != 1) goto L68;
        r16 = (r9 * r1) + r10;
    L68:
        if (r16 >= r11.length) goto L83;
        ConstraintWidget r17 = r11[r16];
        if (r17 == null) goto L83;
        int r18 = X1(r17, r14);
        ConstraintWidget r19 = this.x1[r9];
        if (r19 != null) goto L76;
    L77:
        this.x1[r9] = r17;
    L78:
        int r20 = W1(r17, r14);
        ConstraintWidget r21 = this.w1[r10];
        if (r21 != null) goto L81;
    L82:
        this.w1[r10] = r17;
        goto L83
    L81:
        if (r21.y() >= r20) goto L83;
    L76:
        if (r19.U() >= r18) goto L78;
    L83:
        r10 = r10 + 1;
        goto L63
    L84:
        r9 = r9 + 1;
        goto L61
    L85:
        int r22 = 0;
        int r23 = 0;
    L86:
        if (r22 >= r5) goto L93;
        ConstraintWidget r24 = this.x1[r22];
        if (r24 == null) goto L92;
        if (r22 <= 0) goto L91;
        r23 = r23 + this.o1;
    L91:
        r23 = r23 + X1(r24, r14);
    L92:
        r22 = r22 + 1;
        goto L86
    L93:
        int r25 = 0;
        int r26 = 0;
    L94:
        if (r25 >= r1) goto L101;
        ConstraintWidget r27 = this.w1[r25];
        if (r27 == null) goto L100;
        if (r25 <= 0) goto L99;
        r26 = r26 + this.p1;
    L99:
        r26 = r26 + W1(r27, r14);
    L100:
        r25 = r25 + 1;
        goto L94
    L101:
        r15[0] = r23;
        r15[1] = r26;
        if (r13 == 0) goto L103;
        if (r26 <= r14) goto L40;
        if (r1 <= 1) goto L40;
        r1 = r1 - 1;
        goto L42
    L103:
        if (r23 <= r14) goto L40;
        if (r5 <= 1) goto L40;
        r5 = r5 - 1;
        goto L42
    L56:
        if (r8.length < r1) goto L59;
        Arrays.fill(r8, null);
        goto L60
    L49:
        if (r7.length < r5) goto L52;
        Arrays.fill(r7, null);
        goto L53
    L45:
        r5 = (int) Math.ceil(r12 / r1);
        goto L46
    L109:
        int[] r110 = this.y1;
        r110[0] = r5;
        r110[1] = r1;
        return;
    L38:
        if (r5 != 0) goto L41;
        if (r13 == 0) goto L40;
    L41:
        r6 = false;
        goto L42
    L18:
        if (r1 > 0) goto L31;
        r1 = 0;
        int r28 = 0;
        int r29 = 0;
    L20:
        if (r28 >= r12) goto L31;
        if (r28 <= 0) goto L23;
        r29 = r29 + this.p1;
    L23:
        ConstraintWidget r30 = r11[r28];
        if (r30 == null) goto L30;
        r29 = r29 + W1(r30, r14);
        if (r29 > r14) goto L31;
        r1 = r1 + 1;
    L30:
        r28 = r28 + 1;
    L31:
        r5 = 0;
        goto L33
    }

    private void Z1(ConstraintWidget[] r29, int r30, int r31, int r32, int[] r33) {
        if (r30 != 0) goto L5;
        return;
    L5:
        this.v1.clear();
        a r10 = new a(this, r31, this.f808J, this.K, this.L, this.M, r32);
        this.v1.add(r10);
        int r0 = 0;
        int r1 = 0;
        int r11 = 0;
        if (r31 != 0) goto L32;
    L7:
        if (r11 >= r30) goto L57;
        ConstraintWidget r12 = r29[r11];
        int r13 = X1(r12, r32);
        if (r12.B() != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) goto L11;
        r0 = r0 + 1;
    L11:
        int r14 = r0;
        if (r1 == r32) goto L16;
        if (((this.o1 + r1) + r13) > r32) goto L16;
    L18:
        boolean r2 = false;
    L19:
        if (r2 == true) goto L26;
        if (r11 <= 0) goto L26;
        int r3 = this.t1;
        if (r3 <= 0) goto L26;
        if ((r11 % r3) != 0) goto L26;
        r2 = true;
    L26:
        if (r2 == false) goto L29;
        r10 = new a(this, r31, this.f808J, this.K, this.L, this.M, r32);
        r10.i(r11);
        this.v1.add(r10);
    L28:
        r1 = r13;
    L31:
        r10.b(r12);
        r11 = r11 + 1;
        r0 = r14;
        goto L7
    L29:
        if (r11 <= 0) goto L28;
        r1 = r1 + (this.o1 + r13);
    L16:
        if (a.a(r10) == null) goto L18;
        r2 = true;
    L57:
        int r4 = this.v1.size();
        ConstraintAnchor r5 = this.f808J;
        ConstraintAnchor r6 = this.K;
        ConstraintAnchor r7 = this.L;
        ConstraintAnchor r8 = this.M;
        int r9 = l1();
        int r15 = n1();
        int r16 = m1();
        int r17 = k1();
        ConstraintWidget.DimensionBehaviour r18 = B();
        ConstraintWidget.DimensionBehaviour r19 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (r18 != r19) goto L60;
    L63:
        boolean r110 = true;
    L64:
        if (r0 <= 0) goto L73;
        if (r110 == false) goto L73;
        int r20 = 0;
    L67:
        if (r20 >= r4) goto L73;
        a r111 = this.v1.get(r20);
        if (r31 != 0) goto L71;
        int r112 = r111.f();
    L72:
        r111.g(r32 - r112);
        r20 = r20 + 1;
        goto L67
    L71:
        r112 = r111.e();
    L73:
        int r22 = r15;
        int r21 = r16;
        int r113 = 0;
        int r114 = 0;
        int r115 = 0;
        int r23 = r9;
        ConstraintAnchor r24 = r6;
        ConstraintAnchor r25 = r5;
        int r26 = r17;
    L74:
        if (r115 >= r4) goto L94;
        a r27 = this.v1.get(r115);
        if (r31 == 0) goto L78;
        ConstraintAnchor r210 = r25;
        int r28 = r113;
        int r34 = r114;
        int r35 = r115;
        if (r35 >= (r4 - 1)) goto L88;
        ConstraintAnchor r211 = a.a(this.v1.get(r35 + 1)).f808J;
        int r212 = 0;
    L89:
        ConstraintAnchor r116 = a.a(r27).L;
        r27.j(r31, r210, r24, r211, r8, r23, r22, r212, r26, r32);
        r114 = r34 + r27.f();
        int r36 = Math.max(r28, r27.e());
        if (r35 <= 0) goto L92;
        r114 = r114 + this.o1;
    L92:
        r113 = r36;
        r21 = r212;
        r25 = r116;
        r23 = 0;
    L93:
        r115 = r35 + 1;
        r7 = r211;
        goto L74
    L88:
        r211 = this.L;
        r212 = m1();
        goto L89
    L78:
        if (r115 >= (r4 - 1)) goto L80;
        ConstraintAnchor r37 = a.a(this.v1.get(r115 + 1)).K;
        int r38 = 0;
    L81:
        ConstraintAnchor r117 = a.a(r27).M;
        ConstraintAnchor r118 = r25;
        ConstraintAnchor r213 = r25;
        int r39 = r113;
        ConstraintAnchor r119 = r24;
        int r40 = r114;
        ConstraintAnchor r120 = r7;
        ConstraintAnchor r310 = r7;
        r35 = r115;
        r27.j(r31, r118, r119, r120, r37, r23, r22, r21, r38, r32);
        int r41 = Math.max(r40, r27.f());
        r113 = r39 + r27.e();
        if (r35 <= 0) goto L84;
        r113 = r113 + this.p1;
    L84:
        r25 = r213;
        r114 = r41;
        r24 = r117;
        r22 = 0;
        r211 = r310;
        int r214 = r38;
        r8 = r37;
        r26 = r214;
        goto L93
    L80:
        r37 = this.M;
        r38 = k1();
        goto L81
    L94:
        r33[0] = r114;
        r33[1] = r113;
        return;
    L60:
        if (R() == r19) goto L63;
        r110 = false;
    L32:
        if (r11 >= r30) goto L57;
        ConstraintWidget r121 = r29[r11];
        int r122 = W1(r121, r32);
        if (r121.R() != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) goto L36;
        r0 = r0 + 1;
    L36:
        int r123 = r0;
        if (r1 == r32) goto L41;
        if (((this.p1 + r1) + r122) > r32) goto L41;
    L43:
        boolean r42 = false;
    L44:
        if (r42 == true) goto L51;
        if (r11 <= 0) goto L51;
        int r43 = this.t1;
        if (r43 <= 0) goto L51;
        if ((r11 % r43) != 0) goto L51;
        r42 = true;
    L51:
        if (r42 == false) goto L54;
        r10 = new a(this, r31, this.f808J, this.K, this.L, this.M, r32);
        r10.i(r11);
        this.v1.add(r10);
    L53:
        r1 = r122;
    L56:
        r10.b(r121);
        r11 = r11 + 1;
        r0 = r123;
        goto L32
    L54:
        if (r11 <= 0) goto L53;
        r1 = r1 + (this.p1 + r122);
    L41:
        if (a.a(r10) == null) goto L43;
        r42 = true;
        goto L44
    }

    private void a2(ConstraintWidget[] r23, int r24, int r25, int r26, int[] r27) {
        if (r24 != 0) goto L6;
        return;
    L6:
        if (this.v1.size() != 0) goto L8;
        a r11 = new a(this, r25, this.f808J, this.K, this.L, this.M, r26);
        this.v1.add(r11);
    L9:
        int r0 = 0;
    L10:
        if (r0 >= r24) goto L12;
        r11.b(r23[r0]);
        r0 = r0 + 1;
        goto L10
    L12:
        r27[0] = r11.f();
        r27[1] = r11.e();
        return;
    L8:
        a r1 = this.v1.get(0);
        r1.c();
        r11 = r1;
        r11.j(r25, this.f808J, this.K, this.L, this.M, l1(), n1(), m1(), k1(), r26);
        goto L9
    }

    public void b2(float r1) {
        this.k1 = r1;
    }

    public void c2(int r1) {
        this.e1 = r1;
    }

    public void d2(float r1) {
        this.l1 = r1;
    }

    public void e2(int r1) {
        this.f1 = r1;
    }

    public void f2(int r1) {
        this.q1 = r1;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public void g(androidx.constraintlayout.solver.d r6, boolean r7) {
        super.g(r6, r7);
        if (L() == null) goto L5;
        boolean r8 = ((d) L()).D1();
    L6:
        int r0 = this.s1;
        if (r0 == 0) goto L21;
        if (r0 != 1) goto L10;
        int r1 = this.v1.size();
        int r2 = 0;
    L14:
        if (r2 >= r1) goto L23;
        a r3 = this.v1.get(r2);
        if (r2 != (r1 - 1)) goto L18;
        boolean r4 = true;
    L19:
        r3.d(r8, r2, r4);
        r2 = r2 + 1;
        goto L14
    L18:
        r4 = false;
    L23:
        s1(false);
        return;
    L10:
        if (r0 != 2) goto L23;
        V1(r8);
        goto L23
    L21:
        if (this.v1.size() <= 0) goto L23;
        this.v1.get(0).d(r8, 0, true);
        goto L23
    L5:
        r8 = false;
        goto L6
    }

    public void g2(float r1) {
        this.i1 = r1;
    }

    public void h2(int r1) {
        this.o1 = r1;
    }

    public void i2(int r1) {
        this.c1 = r1;
    }

    public void j2(float r1) {
        this.m1 = r1;
    }

    public void k2(int r1) {
        this.g1 = r1;
    }

    public void l2(float r1) {
        this.n1 = r1;
    }

    @Override // androidx.constraintlayout.solver.widgets.h, androidx.constraintlayout.solver.widgets.ConstraintWidget
    public void m(ConstraintWidget r1, HashMap<ConstraintWidget, ConstraintWidget> r2) {
        super.m(r1, r2);
        e r3 = (e) r1;
        this.c1 = r3.c1;
        this.d1 = r3.d1;
        this.e1 = r3.e1;
        this.f1 = r3.f1;
        this.g1 = r3.g1;
        this.h1 = r3.h1;
        this.i1 = r3.i1;
        this.j1 = r3.j1;
        this.k1 = r3.k1;
        this.l1 = r3.l1;
        this.m1 = r3.m1;
        this.n1 = r3.n1;
        this.o1 = r3.o1;
        this.p1 = r3.p1;
        this.q1 = r3.q1;
        this.r1 = r3.r1;
        this.s1 = r3.s1;
        this.t1 = r3.t1;
        this.u1 = r3.u1;
    }

    public void m2(int r1) {
        this.h1 = r1;
    }

    public void n2(int r1) {
        this.t1 = r1;
    }

    @Override // androidx.constraintlayout.solver.widgets.j
    public void o1(int r19, int r20, int r21, int r22) {
        if (this.O0 > 0) goto L5;
    L8:
        int r12 = l1();
        int r13 = m1();
        int r14 = n1();
        int r15 = k1();
        int[] r5 = new int[2];
        int r1 = (r20 - r12) - r13;
        int r2 = this.u1;
        if (r2 != 1) goto L11;
        r1 = (r22 - r14) - r15;
    L11:
        int r16 = r1;
        if (r2 != 0) goto L20;
        if (this.c1 != (-1)) goto L17;
        this.c1 = 0;
    L17:
        if (this.d1 == (-1)) goto L24;
    L25:
        ConstraintWidget[] r3 = this.N0;
        int r4 = 0;
        int r6 = 0;
    L26:
        int r11 = this.O0;
        if (r4 >= r11) goto L32;
        if (this.N0[r4].T() != 8) goto L31;
        r6 = r6 + 1;
    L31:
        r4 = r4 + 1;
        goto L26
    L32:
        if (r6 <= 0) goto L41;
        r3 = new ConstraintWidget[r11 - r6];
        int r7 = 0;
        int r8 = 0;
    L35:
        if (r7 >= this.O0) goto L40;
        ConstraintWidget r17 = this.N0[r7];
        if (r17.T() == 8) goto L39;
        r3[r8] = r17;
        r8 = r8 + 1;
    L39:
        r7 = r7 + 1;
        goto L35
    L40:
        int r9 = r8;
    L42:
        this.z1 = r3;
        this.A1 = r9;
        int r0 = this.s1;
        if (r0 != 0) goto L45;
        boolean r18 = true;
        a2(r3, r9, this.u1, r16, r5);
    L52:
        char r10 = 0;
    L53:
        int r23 = (r5[r10] + r12) + r13;
        int r24 = (r5[r18 ? 1 : 0] + r14) + r15;
        if (r19 != 1073741824) goto L56;
        r23 = r20;
    L61:
        if (r21 != 1073741824) goto L63;
        r24 = r22;
    L68:
        t1(r23, r24);
        Y0(r23);
        z0(r24);
        if (this.O0 > 0) goto L72;
        r18 = false;
    L72:
        s1(r18);
        return;
    L63:
        if (r21 != Integer.MIN_VALUE) goto L65;
        r24 = Math.min(r24, r22);
        goto L68
    L65:
        if (r21 == 0) goto L68;
        r24 = 0;
        goto L68
    L56:
        if (r19 != Integer.MIN_VALUE) goto L58;
        r23 = Math.min(r23, r20);
        goto L61
    L58:
        if (r19 == 0) goto L61;
        r23 = 0;
        goto L61
    L45:
        if (r0 != 1) goto L47;
        r18 = true;
        Z1(r3, r9, this.u1, r16, r5);
        goto L52
    L47:
        if (r0 == 2) goto L49;
        r5 = r5;
        r10 = 0;
        r18 = true;
        goto L53
    L49:
        r18 = true;
        Y1(r3, r9, this.u1, r16, r5);
        goto L52
    L41:
        r9 = r11;
    L24:
        this.d1 = 0;
        goto L25
    L20:
        if (this.c1 != (-1)) goto L23;
        this.c1 = 0;
    L23:
        if (this.d1 != (-1)) goto L25;
    L5:
        if (q1() == true) goto L8;
        t1(0, 0);
        s1(false);
    }

    public void o2(int r1) {
        this.u1 = r1;
    }

    public void p2(int r1) {
        this.r1 = r1;
    }

    public void q2(float r1) {
        this.j1 = r1;
    }

    public void r2(int r1) {
        this.p1 = r1;
    }

    public void s2(int r1) {
        this.d1 = r1;
    }

    public void t2(int r1) {
        this.s1 = r1;
    }
}
