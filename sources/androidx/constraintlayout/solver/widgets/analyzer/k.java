package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class k extends WidgetRun {
    private static int[] k;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[WidgetRun.RunType.values().length];
            a = r0;
            r0[WidgetRun.RunType.START.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L10:
            a[WidgetRun.RunType.END.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L12:
            a[WidgetRun.RunType.CENTER.ordinal()] = 3;     // Catch: NoSuchFieldError -> L9
            return;
        }
    }

    static {
        k = new int[2];
    }

    public k(ConstraintWidget r2) {
        super(r2);
        DependencyNode r3 = this.h;
        r3.e = DependencyNode.Type.LEFT;
        DependencyNode r4 = this.i;
        r4.e = DependencyNode.Type.RIGHT;
    }

    private void q(int[] r3, int r4, int r5, int r6, int r7, float r8, int r9) {
        int r10 = r5 - r4;
        int r11 = r7 - r6;
        if (r9 == (-1)) goto L9;
        if (r9 == 0) goto L8;
        if (r9 != 1) goto L19;
        r3[0] = r10;
        r3[1] = (int) ((r10 * r8) + 0.5f);
        return;
    L19:
        return;
    L8:
        r3[0] = (int) ((r11 * r8) + 0.5f);
        r3[1] = r11;
        return;
    L9:
        int r12 = (int) ((r11 * r8) + 0.5f);
        int r13 = (int) ((r10 / r8) + 0.5f);
        if (r12 > r10) goto L12;
        r3[0] = r12;
        r3[1] = r11;
        return;
    L12:
        if (r13 > r11) goto L18;
        r3[0] = r10;
        r3[1] = r13;
        return;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun, androidx.constraintlayout.solver.widgets.analyzer.d
    public void a(d r17) {
        int r0 = a.a[this.j.ordinal()];
        if (r0 == 1) goto L10;
        if (r0 == 2) goto L9;
        if (r0 != 3) goto L12;
        ConstraintWidget r1 = this.b;
        n(r17, r1.f808J, r1.L, 0);
        return;
    L12:
        if (this.e.j == false) goto L14;
    L134:
        DependencyNode r2 = this.h;
        if (r2.c == false) goto L186;
        DependencyNode r3 = this.i;
        if (r3.c == true) goto L140;
        return;
    L140:
        if (r2.j == false) goto L147;
        if (r3.j == false) goto L147;
        if (this.e.j == false) goto L147;
        return;
    L147:
        if (this.e.j == true) goto L157;
        if (this.d != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) goto L157;
        ConstraintWidget r4 = this.b;
        if (r4.p != 0) goto L157;
        if (r4.c0() == true) goto L157;
        DependencyNode r5 = this.h.l.get(0);
        DependencyNode r6 = this.i.l.get(0);
        int r7 = r5.g;
        DependencyNode r8 = this.h;
        int r9 = r7 + r8.f;
        int r10 = r6.g + this.i.f;
        r8.d(r9);
        this.i.d(r10);
        this.e.d(r10 - r9);
        return;
    L157:
        if (this.e.j == true) goto L171;
        if (this.d != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) goto L171;
        if (this.a != 1) goto L171;
        if (this.h.l.size() <= 0) goto L171;
        if (this.i.l.size() <= 0) goto L171;
        DependencyNode r11 = this.h.l.get(0);
        DependencyNode r12 = this.i.l.get(0);
        int r13 = Math.min((r12.g + this.i.f) - (r11.g + this.h.f), this.e.m);
        ConstraintWidget r14 = this.b;
        int r15 = r14.t;
        int r16 = Math.max(r14.s, r13);
        if (r15 <= 0) goto L169;
        r16 = Math.min(r15, r16);
    L169:
        this.e.d(r16);
    L171:
        if (this.e.j == true) goto L173;
        return;
    L173:
        DependencyNode r18 = this.h.l.get(0);
        DependencyNode r19 = this.i.l.get(0);
        int r20 = r18.g + this.h.f;
        int r21 = r19.g + this.i.f;
        float r22 = this.b.z();
        if (r18 != r19) goto L176;
        r20 = r18.g;
        r21 = r19.g;
        r22 = 0.5f;
    L176:
        this.h.d((int) ((r20 + 0.5f) + (((r21 - r20) - this.e.g) * r22)));
        this.i.d(this.h.g + this.e.g);
        return;
    L186:
        return;
    L14:
        if (this.d != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) goto L134;
        ConstraintWidget r23 = this.b;
        int r24 = r23.p;
        if (r24 == 2) goto L128;
        if (r24 != 3) goto L134;
        int r25 = r23.q;
        if (r25 == 0) goto L31;
        if (r25 == 3) goto L31;
        int r26 = r23.x();
        if (r26 == (-1)) goto L29;
        if (r26 == 0) goto L28;
        if (r26 == 1) goto L29;
        int r27 = 0;
    L133:
        this.e.d(r27);
        goto L134
    L28:
        ConstraintWidget r28 = this.b;
        float r29 = r28.f.e.g / r28.w();
    L30:
        r27 = (int) (r29 + 0.5f);
    L29:
        ConstraintWidget r30 = this.b;
        r29 = r30.f.e.g * r30.w();
    L31:
        m r31 = r23.f;
        DependencyNode r110 = r31.h;
        DependencyNode r111 = r31.i;
        if (r23.f808J.f == null) goto L34;
        boolean r32 = true;
    L36:
        if (r23.K.f == null) goto L38;
        boolean r33 = true;
    L40:
        if (r23.L.f == null) goto L42;
        boolean r34 = true;
    L44:
        if (r23.M.f == null) goto L46;
        boolean r35 = true;
    L47:
        int r112 = r23.x();
        if (r32 == false) goto L85;
        if (r33 == false) goto L85;
        if (r34 == false) goto L85;
        if (r35 == false) goto L85;
        float r113 = this.b.w();
        if (r110.j == true) goto L55;
    L63:
        DependencyNode r36 = this.h;
        if (r36.j == false) goto L74;
        DependencyNode r37 = this.i;
        if (r37.j == false) goto L74;
        if (r110.c == true) goto L70;
        return;
    L70:
        if (r111.c == false) goto L180;
        q(k, r36.g + r36.f, r37.g - r37.f, r110.l.get(0).g + r110.f, r111.l.get(0).g - r111.f, r113, r112);
        this.e.d(k[0]);
        this.b.f.e.d(k[1]);
        goto L74
    L180:
        return;
    L74:
        DependencyNode r38 = this.h;
        if (r38.c == true) goto L77;
        return;
    L77:
        if (this.i.c == true) goto L79;
        return;
    L79:
        if (r110.c == true) goto L81;
        return;
    L81:
        if (r111.c == false) goto L183;
        q(k, r38.l.get(0).g + this.h.f, this.i.l.get(0).g - this.i.f, r110.l.get(0).g + r110.f, r111.l.get(0).g - r111.f, r113, r112);
        this.e.d(k[0]);
        f r39 = this.b.f.e;
        int r40 = k[1];
    L126:
        r39.d(r40);
        goto L134
    L183:
        return;
    L55:
        if (r111.j == false) goto L63;
        DependencyNode r41 = this.h;
        if (r41.c == true) goto L59;
        return;
    L59:
        if (this.i.c == false) goto L179;
        q(k, r41.l.get(0).g + this.h.f, this.i.l.get(0).g - this.i.f, r110.g + r110.f, r111.g - r111.f, r113, r112);
        this.e.d(k[0]);
        this.b.f.e.d(k[1]);
        return;
    L179:
        return;
    L85:
        if (r32 == false) goto L106;
        if (r34 == false) goto L106;
        if (this.h.c == true) goto L90;
        return;
    L90:
        if (this.i.c == false) goto L184;
        float r42 = this.b.w();
        int r43 = this.h.l.get(0).g + this.h.f;
        int r44 = this.i.l.get(0).g - this.i.f;
        if (r112 == (-1)) goto L100;
        if (r112 == 0) goto L100;
        if (r112 != 1) goto L134;
        int r45 = g(r44 - r43, 0);
        int r46 = (int) ((r45 / r42) + 0.5f);
        int r47 = g(r46, 1);
        if (r46 == r47) goto L104;
        float r48 = r47 * r42;
    L103:
        r45 = (int) (r48 + 0.5f);
    L104:
        this.e.d(r45);
        this.b.f.e.d(r47);
    L100:
        r45 = g(r44 - r43, 0);
        int r49 = (int) ((r45 * r42) + 0.5f);
        r47 = g(r49, 1);
        if (r49 == r47) goto L104;
        r48 = r47 / r42;
        goto L103
    L184:
        return;
    L106:
        if (r33 == false) goto L134;
        if (r35 == false) goto L134;
        if (r110.c == true) goto L111;
        return;
    L111:
        if (r111.c == false) goto L185;
        float r50 = this.b.w();
        int r51 = r110.l.get(0).g + r110.f;
        int r52 = r111.l.get(0).g - r111.f;
        if (r112 == (-1)) goto L121;
        if (r112 == 0) goto L118;
        if (r112 == 1) goto L121;
    L118:
        r40 = g(r52 - r51, 1);
        int r53 = (int) ((r40 * r50) + 0.5f);
        int r54 = g(r53, 0);
        if (r53 == r54) goto L125;
        float r55 = r54 / r50;
    L124:
        r40 = (int) (r55 + 0.5f);
    L125:
        this.e.d(r54);
        r39 = this.b.f.e;
    L121:
        r40 = g(r52 - r51, 1);
        int r56 = (int) ((r40 / r50) + 0.5f);
        r54 = g(r56, 0);
        if (r56 == r54) goto L125;
        r55 = r54 * r50;
        goto L124
    L185:
        return;
    L46:
        r35 = false;
        goto L47
    L42:
        r34 = false;
        goto L44
    L38:
        r33 = false;
        goto L40
    L34:
        r32 = false;
        goto L36
    L128:
        ConstraintWidget r57 = r23.L();
        if (r57 == null) goto L134;
        f r58 = r57.e.e;
        if (r58.j == false) goto L134;
        r27 = (int) ((r58.g * this.b.u) + 0.5f);
        goto L133
    L9:
        o(r17);
        goto L12
    L10:
        p(r17);
        goto L12
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    void d() {
        ConstraintWidget r0 = this.b;
        if (r0.a == false) goto L6;
        this.e.d(r0.U());
    L6:
        if (this.e.j == true) goto L22;
        ConstraintWidget.DimensionBehaviour r1 = this.b.B();
        this.d = r1;
        if (r1 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) goto L32;
        ConstraintWidget.DimensionBehaviour r2 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
        if (r1 != r2) goto L20;
        ConstraintWidget r3 = this.b.L();
        if (r3 == null) goto L16;
        if (r3.B() != ConstraintWidget.DimensionBehaviour.FIXED) goto L16;
    L17:
        int r4 = (r3.U() - this.b.f808J.f()) - this.b.L.f();
        b(this.h, r3.e.h, this.b.f808J.f());
        b(this.i, r3.e.i, -this.b.L.f());
        this.e.d(r4);
        return;
    L16:
        if (r3.B() == r2) goto L17;
    L20:
        if (this.d != ConstraintWidget.DimensionBehaviour.FIXED) goto L32;
        this.e.d(this.b.U());
    L32:
        f r5 = this.e;
        if (r5.j == false) goto L69;
        ConstraintWidget r6 = this.b;
        if (r6.a == false) goto L69;
        ConstraintAnchor[] r7 = r6.R;
        ConstraintAnchor r8 = r7[0];
        ConstraintAnchor r9 = r8.f;
        if (r9 != null) goto L39;
    L50:
        if (r9 == null) goto L54;
        DependencyNode r10 = h(r8);
        if (r10 == null) goto L118;
        DependencyNode r11 = this.h;
        int r12 = this.b.R[0].f();
    L66:
        b(r11, r10, r12);
        DependencyNode r13 = this.i;
        DependencyNode r14 = this.h;
        int r15 = this.e.g;
    L67:
        b(r13, r14, r15);
        return;
    L118:
        return;
    L54:
        ConstraintAnchor r16 = r7[1];
        if (r16.f == null) goto L60;
        DependencyNode r17 = h(r16);
        if (r17 == null) goto L119;
        b(this.i, r17, -this.b.R[1].f());
        r13 = this.h;
        r14 = this.i;
        r15 = -this.e.g;
        goto L67
    L119:
        return;
    L60:
        if ((r6 instanceof androidx.constraintlayout.solver.widgets.g) == false) goto L62;
        return;
    L62:
        if (r6.L() != null) goto L64;
        return;
    L64:
        if (this.b.p(ConstraintAnchor.Type.CENTER).f != null) goto L122;
        r10 = this.b.L().e.h;
        r11 = this.h;
        r12 = this.b.V();
        goto L66
    L122:
        return;
    L39:
        if (r7[1].f == null) goto L50;
        if (r6.c0() == false) goto L43;
        DependencyNode r18 = this.h;
        r18.f = this.b.R[0].f();
        DependencyNode r19 = this.i;
        ConstraintAnchor r20 = this.b.R[1];
    L99:
        r19.f = -r20.f();
        return;
    L43:
        DependencyNode r21 = h(this.b.R[0]);
        if (r21 == null) goto L46;
        b(this.h, r21, this.b.R[0].f());
    L46:
        DependencyNode r22 = h(this.b.R[1]);
        if (r22 == null) goto L49;
        b(this.i, r22, -this.b.R[1].f());
    L49:
        this.h.b = true;
        this.i.b = true;
        return;
    L69:
        if (this.d != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) goto L92;
        ConstraintWidget r23 = this.b;
        int r24 = r23.p;
        if (r24 != 2) goto L73;
        ConstraintWidget r25 = r23.L();
        if (r25 == null) goto L92;
        f r26 = r25.f.e;
        this.e.l.add(r26);
        r26.k.add(this.e);
        f r27 = this.e;
        r27.b = true;
        r27.k.add(this.h);
        List<d> r28 = this.e.k;
        d r29 = this.i;
    L91:
        r28.add(r29);
        goto L92
    L73:
        if (r24 != 3) goto L92;
        if (r23.q != 3) goto L84;
        this.h.a = this;
        this.i.a = this;
        m r30 = r23.f;
        r30.h.a = this;
        r30.i.a = this;
        r5.a = this;
        if (r23.e0() == false) goto L81;
        this.e.l.add(this.b.f.e);
        this.b.f.e.k.add(this.e);
        m r31 = this.b.f;
        r31.e.a = this;
        this.e.l.add(r31.h);
        this.e.l.add(this.b.f.i);
        this.b.f.h.k.add(this.e);
        r28 = this.b.f.i.k;
    L86:
        r29 = this.e;
        goto L91
    L81:
        if (this.b.c0() == false) goto L83;
        this.b.f.e.l.add(this.e);
        r28 = this.e.k;
        r29 = this.b.f.e;
        goto L91
    L83:
        DependencyNode r32 = this.b.f.e;
    L85:
        r28 = r32.l;
        goto L86
    L84:
        f r33 = r23.f.e;
        r5.l.add(r33);
        r33.k.add(this.e);
        this.b.f.h.k.add(this.e);
        this.b.f.i.k.add(this.e);
        f r34 = this.e;
        r34.b = true;
        r34.k.add(this.h);
        this.e.k.add(this.i);
        this.h.l.add(this.e);
        r32 = this.i;
    L92:
        ConstraintWidget r35 = this.b;
        ConstraintAnchor[] r36 = r35.R;
        ConstraintAnchor r37 = r36[0];
        ConstraintAnchor r38 = r37.f;
        if (r38 != null) goto L95;
    L101:
        if (r38 == null) goto L105;
        DependencyNode r39 = h(r37);
        if (r39 == null) goto L126;
        DependencyNode r40 = this.h;
        int r41 = this.b.R[0].f();
    L115:
        b(r40, r39, r41);
        c(this.i, this.h, 1, this.e);
        return;
    L126:
        return;
    L105:
        ConstraintAnchor r42 = r36[1];
        if (r42.f == null) goto L111;
        DependencyNode r43 = h(r42);
        if (r43 == null) goto L127;
        b(this.i, r43, -this.b.R[1].f());
        c(this.h, this.i, -1, this.e);
        return;
    L127:
        return;
    L111:
        if ((r35 instanceof androidx.constraintlayout.solver.widgets.g) == false) goto L113;
        return;
    L113:
        if (r35.L() == null) goto L130;
        r39 = this.b.L().e.h;
        r40 = this.h;
        r41 = this.b.V();
        goto L115
    L130:
        return;
    L95:
        if (r36[1].f == null) goto L101;
        if (r35.c0() == false) goto L100;
        DependencyNode r44 = this.h;
        r44.f = this.b.R[0].f();
        r19 = this.i;
        r20 = this.b.R[1];
        goto L99
    L100:
        DependencyNode r45 = h(this.b.R[0]);
        DependencyNode r46 = h(this.b.R[1]);
        r45.b(this);
        r46.b(this);
        this.j = WidgetRun.RunType.CENTER;
        return;
    L22:
        ConstraintWidget.DimensionBehaviour r47 = this.d;
        ConstraintWidget.DimensionBehaviour r48 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
        if (r47 != r48) goto L32;
        ConstraintWidget r49 = this.b.L();
        if (r49 == null) goto L29;
        if (r49.B() != ConstraintWidget.DimensionBehaviour.FIXED) goto L29;
    L30:
        b(this.h, r49.e.h, this.b.f808J.f());
        b(this.i, r49.e.i, -this.b.L.f());
        return;
    L29:
        if (r49.B() != r48) goto L32;
        goto L30
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public void e() {
        DependencyNode r0 = this.h;
        if (r0.j == false) goto L6;
        this.b.Z0(r0.g);
        return;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    void f() {
        this.c = null;
        this.h.c();
        this.i.c();
        this.e.c();
        this.g = false;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    boolean m() {
        if (this.d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) goto L5;
        return true;
    L5:
        if (this.b.p != 0) goto L7;
        return true;
    L7:
        return false;
    }

    void r() {
        this.g = false;
        this.h.c();
        this.h.j = false;
        this.i.c();
        this.i.j = false;
        this.e.j = false;
    }

    public String toString() {
        return "HorizontalRun " + this.b.u();
    }
}
