package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;

/* JADX INFO: loaded from: classes.dex */
public class m extends WidgetRun {
    public DependencyNode k;
    f l;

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

    public m(ConstraintWidget r3) {
        super(r3);
        DependencyNode r4 = new DependencyNode(this);
        this.k = r4;
        this.l = null;
        DependencyNode r0 = this.h;
        r0.e = DependencyNode.Type.TOP;
        DependencyNode r1 = this.i;
        r1.e = DependencyNode.Type.BOTTOM;
        r4.e = DependencyNode.Type.BASELINE;
        this.f = 1;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun, androidx.constraintlayout.solver.widgets.analyzer.d
    public void a(d r7) {
        int r0 = a.a[this.j.ordinal()];
        if (r0 == 1) goto L10;
        if (r0 == 2) goto L9;
        if (r0 != 3) goto L11;
        ConstraintWidget r1 = this.b;
        n(r7, r1.K, r1.M, 1);
        return;
    L11:
        f r8 = this.e;
        if (r8.c == true) goto L14;
    L37:
        DependencyNode r9 = this.h;
        if (r9.c == false) goto L85;
        DependencyNode r2 = this.i;
        if (r2.c == true) goto L43;
        return;
    L43:
        if (r9.j == false) goto L50;
        if (r2.j == false) goto L50;
        if (this.e.j == false) goto L50;
        return;
    L50:
        if (this.e.j == true) goto L60;
        if (this.d != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) goto L60;
        ConstraintWidget r10 = this.b;
        if (r10.p != 0) goto L60;
        if (r10.e0() == true) goto L60;
        DependencyNode r11 = this.h.l.get(0);
        DependencyNode r3 = this.i.l.get(0);
        int r12 = r11.g;
        DependencyNode r4 = this.h;
        int r13 = r12 + r4.f;
        int r5 = r3.g + this.i.f;
        r4.d(r13);
        this.i.d(r5);
        this.e.d(r5 - r13);
        return;
    L60:
        if (this.e.j == true) goto L74;
        if (this.d != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) goto L74;
        if (this.a != 1) goto L74;
        if (this.h.l.size() <= 0) goto L74;
        if (this.i.l.size() <= 0) goto L74;
        DependencyNode r14 = this.h.l.get(0);
        DependencyNode r6 = this.i.l.get(0);
        int r15 = (r6.g + this.i.f) - (r14.g + this.h.f);
        f r16 = this.e;
        int r17 = r16.m;
        if (r15 >= r17) goto L72;
        r16.d(r15);
        goto L74
    L72:
        r16.d(r17);
    L74:
        if (this.e.j == true) goto L77;
        return;
    L77:
        if (this.h.l.size() > 0) goto L79;
        return;
    L79:
        if (this.i.l.size() <= 0) goto L87;
        DependencyNode r18 = this.h.l.get(0);
        DependencyNode r19 = this.i.l.get(0);
        int r20 = r18.g + this.h.f;
        int r21 = r19.g + this.i.f;
        float r22 = this.b.P();
        if (r18 != r19) goto L83;
        r20 = r18.g;
        r21 = r19.g;
        r22 = 0.5f;
    L83:
        this.h.d((int) ((r20 + 0.5f) + (((r21 - r20) - this.e.g) * r22)));
        this.i.d(this.h.g + this.e.g);
        return;
    L87:
        return;
    L85:
        return;
    L14:
        if (r8.j == true) goto L37;
        if (this.d != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) goto L37;
        ConstraintWidget r23 = this.b;
        int r24 = r23.q;
        if (r24 == 2) goto L31;
        if (r24 != 3) goto L37;
        if (r23.e.e.j == false) goto L37;
        int r25 = r23.x();
        if (r25 == (-1)) goto L29;
        if (r25 == 0) goto L28;
        if (r25 == 1) goto L29;
        int r26 = 0;
    L36:
        this.e.d(r26);
        goto L37
    L28:
        ConstraintWidget r27 = this.b;
        float r28 = r27.e.e.g * r27.w();
    L30:
        r26 = (int) (r28 + 0.5f);
    L29:
        ConstraintWidget r29 = this.b;
        r28 = r29.e.e.g / r29.w();
        goto L30
    L31:
        ConstraintWidget r30 = r23.L();
        if (r30 == null) goto L37;
        f r31 = r30.f.e;
        if (r31.j == false) goto L37;
        r26 = (int) ((r31.g * this.b.x) + 0.5f);
        goto L36
    L9:
        o(r7);
        goto L11
    L10:
        p(r7);
        goto L11
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    void d() {
        ConstraintWidget r0 = this.b;
        if (r0.a == false) goto L6;
        this.e.d(r0.y());
    L6:
        if (this.e.j == true) goto L24;
        this.d = this.b.R();
        if (this.b.X() == false) goto L10;
        this.l = new androidx.constraintlayout.solver.widgets.analyzer.a(this);
    L10:
        ConstraintWidget.DimensionBehaviour r1 = this.d;
        if (r1 != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) goto L13;
    L31:
        f r2 = this.e;
        boolean r3 = r2.j;
        if (r3 == false) goto L81;
        ConstraintWidget r7 = this.b;
        if (r7.a == false) goto L81;
        ConstraintAnchor[] r4 = r7.R;
        ConstraintAnchor r5 = r4[2];
        ConstraintAnchor r8 = r5.f;
        if (r8 != null) goto L38;
    L53:
        if (r8 == null) goto L59;
        DependencyNode r6 = h(r5);
        if (r6 == null) goto L158;
        b(this.h, r6, this.b.R[2].f());
        b(this.i, this.h, this.e.g);
        if (this.b.X() == false) goto L159;
    L51:
        DependencyNode r9 = this.k;
        DependencyNode r10 = this.h;
        int r11 = this.b.q();
    L52:
        b(r9, r10, r11);
        return;
    L159:
        return;
    L158:
        return;
    L59:
        ConstraintAnchor r12 = r4[3];
        if (r12.f == null) goto L67;
        DependencyNode r13 = h(r12);
        if (r13 == null) goto L65;
        b(this.i, r13, -this.b.R[3].f());
        b(this.h, this.i, -this.e.g);
    L65:
        if (this.b.X() == true) goto L51;
        return;
    L67:
        ConstraintAnchor r14 = r4[4];
        if (r14.f == null) goto L73;
        DependencyNode r15 = h(r14);
        if (r15 == null) goto L161;
        b(this.k, r15, 0);
        b(this.h, this.k, -this.b.q());
        r9 = this.i;
        r10 = this.h;
        r11 = this.e.g;
        goto L52
    L161:
        return;
    L73:
        if ((r7 instanceof androidx.constraintlayout.solver.widgets.g) == false) goto L75;
        return;
    L75:
        if (r7.L() != null) goto L77;
        return;
    L77:
        if (this.b.p(ConstraintAnchor.Type.CENTER).f != null) goto L164;
        DependencyNode r16 = this.b.L().f.h;
        b(this.h, r16, this.b.W());
        b(this.i, this.h, this.e.g);
        if (this.b.X() == true) goto L51;
        return;
    L164:
        return;
    L38:
        if (r4[3].f == null) goto L53;
        if (r7.e0() == false) goto L42;
        DependencyNode r17 = this.h;
        r17.f = this.b.R[2].f();
        DependencyNode r18 = this.i;
        r18.f = -this.b.R[3].f();
    L50:
        if (this.b.X() == true) goto L51;
        return;
    L42:
        DependencyNode r19 = h(this.b.R[2]);
        if (r19 == null) goto L45;
        b(this.h, r19, this.b.R[2].f());
    L45:
        DependencyNode r20 = h(this.b.R[3]);
        if (r20 == null) goto L48;
        b(this.i, r20, -this.b.R[3].f());
    L48:
        this.h.b = true;
        this.i.b = true;
    L81:
        if (r3 == false) goto L83;
    L99:
        r2.b(this);
    L100:
        ConstraintWidget r21 = this.b;
        ConstraintAnchor[] r22 = r21.R;
        ConstraintAnchor r23 = r22[2];
        ConstraintAnchor r24 = r23.f;
        if (r24 == null) goto L113;
        if (r22[3].f == null) goto L113;
        if (r21.e0() == false) goto L107;
        DependencyNode r25 = this.h;
        r25.f = this.b.R[2].f();
        DependencyNode r26 = this.i;
        r26.f = -this.b.R[3].f();
    L109:
        if (this.b.X() == false) goto L153;
    L110:
        DependencyNode r27 = this.k;
        DependencyNode r28 = this.h;
        f r29 = this.l;
    L111:
        c(r27, r28, 1, r29);
    L153:
        if (this.e.l.size() != 0) goto L166;
        this.e.c = true;
        return;
    L166:
        return;
    L107:
        DependencyNode r30 = h(this.b.R[2]);
        DependencyNode r31 = h(this.b.R[3]);
        r30.b(this);
        r31.b(this);
        this.j = WidgetRun.RunType.CENTER;
    L113:
        if (r24 == null) goto L126;
        DependencyNode r32 = h(r23);
        if (r32 == null) goto L153;
        b(this.h, r32, this.b.R[2].f());
        c(this.i, this.h, 1, this.e);
        if (this.b.X() == false) goto L119;
        c(this.k, this.h, 1, this.l);
    L119:
        ConstraintWidget.DimensionBehaviour r33 = this.d;
        ConstraintWidget.DimensionBehaviour r34 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        if (r33 != r34) goto L153;
        if (this.b.w() <= 0.0f) goto L153;
        k r35 = this.b.e;
        if (r35.d != r34) goto L153;
    L151:
        r35.e.k.add(this.e);
        this.e.l.add(this.b.e.e);
        this.e.a = this;
        goto L153
    L126:
        ConstraintAnchor r36 = r22[3];
        if (r36.f == null) goto L133;
        DependencyNode r37 = h(r36);
        if (r37 == null) goto L153;
        b(this.i, r37, -this.b.R[3].f());
        c(this.h, this.i, -1, this.e);
        if (this.b.X() == false) goto L153;
    L133:
        ConstraintAnchor r38 = r22[4];
        if (r38.f == null) goto L139;
        DependencyNode r39 = h(r38);
        if (r39 == null) goto L153;
        b(this.k, r39, 0);
        c(this.h, this.k, -1, this.l);
        r27 = this.i;
        r28 = this.h;
        r29 = this.e;
        goto L111
    L139:
        if ((r21 instanceof androidx.constraintlayout.solver.widgets.g) == true) goto L153;
        if (r21.L() == null) goto L153;
        DependencyNode r40 = this.b.L().f.h;
        b(this.h, r40, this.b.W());
        c(this.i, this.h, 1, this.e);
        if (this.b.X() == false) goto L145;
        c(this.k, this.h, 1, this.l);
    L145:
        ConstraintWidget.DimensionBehaviour r41 = this.d;
        ConstraintWidget.DimensionBehaviour r42 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        if (r41 != r42) goto L153;
        if (this.b.w() <= 0.0f) goto L153;
        r35 = this.b.e;
        if (r35.d != r42) goto L153;
    L83:
        if (this.d != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) goto L99;
        ConstraintWidget r43 = this.b;
        int r44 = r43.q;
        if (r44 == 2) goto L94;
        if (r44 != 3) goto L100;
        if (r43.e0() == true) goto L100;
        ConstraintWidget r45 = this.b;
        if (r45.p == 3) goto L100;
        WidgetRun r46 = r45.e;
    L98:
        f r47 = r46.e;
        this.e.l.add(r47);
        r47.k.add(this.e);
        f r48 = this.e;
        r48.b = true;
        r48.k.add(this.h);
        this.e.k.add(this.i);
        goto L100
    L94:
        ConstraintWidget r49 = r43.L();
        if (r49 == null) goto L100;
        r46 = r49.f;
        goto L98
    L13:
        if (r1 != ConstraintWidget.DimensionBehaviour.MATCH_PARENT) goto L21;
        ConstraintWidget r50 = this.b.L();
        if (r50 == null) goto L21;
        if (r50.R() != ConstraintWidget.DimensionBehaviour.FIXED) goto L21;
        int r51 = (r50.y() - this.b.K.f()) - this.b.M.f();
        b(this.h, r50.f.h, this.b.K.f());
        b(this.i, r50.f.i, -this.b.M.f());
        this.e.d(r51);
        return;
    L21:
        if (this.d != ConstraintWidget.DimensionBehaviour.FIXED) goto L31;
        this.e.d(this.b.y());
        goto L31
    L24:
        if (this.d != ConstraintWidget.DimensionBehaviour.MATCH_PARENT) goto L31;
        ConstraintWidget r52 = this.b.L();
        if (r52 == null) goto L31;
        if (r52.R() != ConstraintWidget.DimensionBehaviour.FIXED) goto L31;
        b(this.h, r52.f.h, this.b.K.f());
        b(this.i, r52.f.i, -this.b.M.f());
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public void e() {
        DependencyNode r0 = this.h;
        if (r0.j == false) goto L6;
        this.b.a1(r0.g);
        return;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    void f() {
        this.c = null;
        this.h.c();
        this.i.c();
        this.k.c();
        this.e.c();
        this.g = false;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    boolean m() {
        if (this.d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) goto L5;
        return true;
    L5:
        if (this.b.q != 0) goto L7;
        return true;
    L7:
        return false;
    }

    void q() {
        this.g = false;
        this.h.c();
        this.h.j = false;
        this.i.c();
        this.i.j = false;
        this.k.c();
        this.k.j = false;
        this.e.j = false;
    }

    public String toString() {
        return "VerticalRun " + this.b.u();
    }
}
