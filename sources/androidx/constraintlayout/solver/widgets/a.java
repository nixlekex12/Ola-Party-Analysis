package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.SolverVariable;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class a extends h {
    private int P0;
    private boolean Q0;
    private int R0;
    boolean S0;

    public a() {
        this.Q0 = true;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public void g(androidx.constraintlayout.solver.d r13, boolean r14) {
        ConstraintAnchor[] r15 = this.R;
        r15[0] = this.f808J;
        r15[2] = this.K;
        r15[1] = this.L;
        r15[3] = this.M;
        int r16 = 0;
    L3:
        ConstraintAnchor[] r0 = this.R;
        if (r16 >= r0.length) goto L6;
        ConstraintAnchor r1 = r0[r16];
        r1.i = r13.q(r1);
        r16 = r16 + 1;
        goto L3
    L6:
        int r17 = this.P0;
        if (r17 >= 0) goto L9;
        return;
    L9:
        if (r17 >= 4) goto L129;
        ConstraintAnchor r18 = r0[r17];
        if (this.S0 == true) goto L14;
        g1();
    L14:
        if (this.S0 == false) goto L25;
        this.S0 = false;
        int r19 = this.P0;
        if (r19 == 0) goto L22;
        if (r19 == 1) goto L22;
        if (r19 == 2) goto L21;
        if (r19 == 3) goto L21;
        return;
    L21:
        r13.f(this.K.i, this.b0);
        SolverVariable r110 = this.M.i;
        int r2 = this.b0;
    L23:
        r13.f(r110, r2);
        return;
    L22:
        r13.f(this.f808J.i, this.a0);
        r110 = this.L.i;
        r2 = this.a0;
        goto L23
    L25:
        int r3 = 0;
    L27:
        if (r3 >= this.O0) goto L54;
        ConstraintWidget r6 = this.N0[r3];
        if (this.Q0 == false) goto L31;
    L33:
        int r7 = this.P0;
        if (r7 == 0) goto L37;
        if (r7 == 1) goto L37;
    L43:
        int r8 = this.P0;
        if (r8 == 2) goto L47;
        if (r8 == 3) goto L47;
    L53:
        r3 = r3 + 1;
    L47:
        if (r6.R() != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) goto L53;
        if (r6.K.f == null) goto L53;
        if (r6.M.f == null) goto L53;
    L42:
        boolean r4 = true;
    L56:
        if (this.f808J.l() == false) goto L58;
    L61:
        boolean r9 = true;
    L63:
        if (this.K.l() == false) goto L65;
    L68:
        boolean r10 = true;
    L69:
        if (r4 == true) goto L80;
        int r11 = this.P0;
        if (r11 != 0) goto L73;
        if (r9 == false) goto L73;
    L79:
        boolean r12 = true;
    L81:
        int r20 = 5;
        if (r12 == true) goto L84;
        r20 = 4;
    L84:
        int r21 = 0;
    L86:
        if (r21 >= this.O0) goto L105;
        ConstraintWidget r22 = this.N0[r21];
        if (this.Q0 == false) goto L90;
    L92:
        SolverVariable r23 = r13.q(r22.R[this.P0]);
        ConstraintAnchor[] r24 = r22.R;
        int r111 = this.P0;
        ConstraintAnchor r25 = r24[r111];
        r25.i = r23;
        ConstraintAnchor r112 = r25.f;
        if (r112 != null) goto L95;
    L97:
        int r26 = 0;
    L98:
        if (r111 == 0) goto L102;
        if (r111 == 2) goto L102;
        r13.g(r18.i, r23, this.R0 + r26, r4);
    L103:
        r13.e(r18.i, r23, this.R0 + r26, r20);
    L104:
        r21 = r21 + 1;
    L102:
        r13.i(r18.i, r23, this.R0 - r26, r4);
        goto L103
    L95:
        if (r112.d != this) goto L97;
        r26 = r25.g + 0;
        goto L98
    L90:
        if (r22.h() == true) goto L92;
    L105:
        int r113 = this.P0;
        if (r113 != 0) goto L109;
        r13.e(this.L.i, this.f808J.i, 0, 8);
        r13.e(this.f808J.i, this.V.L.i, 0, 4);
        SolverVariable r114 = this.f808J.i;
        ConstraintAnchor r5 = this.V.f808J;
    L108:
        r13.e(r114, r5.i, 0, 0);
        return;
    L109:
        if (r113 != 1) goto L111;
        r13.e(this.f808J.i, this.L.i, 0, 8);
        r13.e(this.f808J.i, this.V.f808J.i, 0, 4);
        r114 = this.f808J.i;
        r5 = this.V.L;
        goto L108
    L111:
        if (r113 != 2) goto L113;
        r13.e(this.M.i, this.K.i, 0, 8);
        r13.e(this.K.i, this.V.M.i, 0, 4);
        r114 = this.K.i;
        r5 = this.V.K;
        goto L108
    L113:
        if (r113 != 3) goto L131;
        r13.e(this.K.i, this.M.i, 0, 8);
        r13.e(this.K.i, this.V.K.i, 0, 4);
        r114 = this.K.i;
        r5 = this.V.M;
        goto L108
    L131:
        return;
    L73:
        if (r11 != 2) goto L75;
        if (r10 == true) goto L79;
    L75:
        if (r11 != 1) goto L77;
        if (r9 == true) goto L79;
    L77:
        if (r11 != 3) goto L80;
        if (r10 == true) goto L79;
    L80:
        r12 = false;
        goto L81
    L65:
        if (this.M.l() == true) goto L68;
        r10 = false;
        goto L69
    L58:
        if (this.L.l() == true) goto L61;
        r9 = false;
    L37:
        if (r6.B() != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) goto L43;
        if (r6.f808J.f == null) goto L43;
        if (r6.L.f == null) goto L43;
    L31:
        if (r6.h() == true) goto L33;
    L54:
        r4 = false;
        goto L56
    }

    public boolean g1() {
        int r0 = 0;
        int r2 = 0;
        boolean r3 = true;
    L3:
        int r4 = this.O0;
        if (r2 >= r4) goto L23;
        ConstraintWidget r5 = this.N0[r2];
        if (this.Q0 == false) goto L8;
    L10:
        int r7 = this.P0;
        if (r7 == 0) goto L14;
        if (r7 == 1) goto L14;
    L16:
        int r8 = this.P0;
        if (r8 == 2) goto L20;
        if (r8 == 3) goto L20;
    L22:
        r2 = r2 + 1;
    L20:
        if (r5.i0() == true) goto L22;
    L15:
        r3 = false;
    L14:
        if (r5.h0() == true) goto L16;
    L8:
        if (r5.h() == true) goto L10;
    L23:
        if (r3 == false) goto L65;
        if (r4 <= 0) goto L65;
        int r6 = 0;
        boolean r9 = false;
    L27:
        if (r0 >= this.O0) goto L57;
        ConstraintWidget r10 = this.N0[r0];
        if (this.Q0 == false) goto L31;
    L33:
        if (r9 == true) goto L45;
        int r11 = this.P0;
        if (r11 != 0) goto L38;
        ConstraintAnchor.Type r12 = ConstraintAnchor.Type.LEFT;
    L37:
        r6 = r10.p(r12).e();
    L44:
        r9 = true;
        goto L45
    L38:
        if (r11 != 1) goto L40;
        r12 = ConstraintAnchor.Type.RIGHT;
        goto L37
    L40:
        if (r11 != 2) goto L42;
        r12 = ConstraintAnchor.Type.TOP;
        goto L37
    L42:
        if (r11 != 3) goto L44;
        r12 = ConstraintAnchor.Type.BOTTOM;
    L45:
        int r13 = this.P0;
        if (r13 != 0) goto L49;
        ConstraintAnchor.Type r14 = ConstraintAnchor.Type.LEFT;
    L48:
        r6 = Math.min(r6, r10.p(r14).e());
    L56:
        r0 = r0 + 1;
        goto L27
    L49:
        if (r13 != 1) goto L52;
        ConstraintAnchor.Type r15 = ConstraintAnchor.Type.RIGHT;
    L51:
        r6 = Math.max(r6, r10.p(r15).e());
        goto L56
    L52:
        if (r13 != 2) goto L54;
        r14 = ConstraintAnchor.Type.TOP;
        goto L48
    L54:
        if (r13 != 3) goto L56;
        r15 = ConstraintAnchor.Type.BOTTOM;
        goto L51
    L31:
        if (r10.h() == true) goto L33;
    L57:
        int r16 = r6 + this.R0;
        int r1 = this.P0;
        if (r1 == 0) goto L62;
        if (r1 == 1) goto L62;
        w0(r16, r16);
    L63:
        this.S0 = true;
        return true;
    L62:
        t0(r16, r16);
    L65:
        return false;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public boolean h() {
        return true;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public boolean h0() {
        return this.S0;
    }

    public boolean h1() {
        return this.Q0;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public boolean i0() {
        return this.S0;
    }

    public int i1() {
        return this.P0;
    }

    public int j1() {
        return this.R0;
    }

    public int k1() {
        int r0 = this.P0;
        if (r0 != 0) goto L5;
        return 0;
    L5:
        if (r0 != 1) goto L7;
        return 0;
    L7:
        if (r0 != 2) goto L9;
    L12:
        return 1;
    L9:
        if (r0 == 3) goto L12;
        return -1;
    }

    protected void l1() {
        int r1 = 0;
    L4:
        if (r1 >= this.O0) goto L16;
        ConstraintWidget r2 = this.N0[r1];
        int r3 = this.P0;
        if (r3 == 0) goto L14;
        if (r3 == 1) goto L14;
        if (r3 != 2) goto L12;
    L13:
        r2.G0(1, true);
    L15:
        r1 = r1 + 1;
        goto L4
    L12:
        if (r3 != 3) goto L15;
    L14:
        r2.G0(0, true);
        goto L15
    }

    @Override // androidx.constraintlayout.solver.widgets.h, androidx.constraintlayout.solver.widgets.ConstraintWidget
    public void m(ConstraintWidget r1, HashMap<ConstraintWidget, ConstraintWidget> r2) {
        super.m(r1, r2);
        a r3 = (a) r1;
        this.P0 = r3.P0;
        this.Q0 = r3.Q0;
        this.R0 = r3.R0;
    }

    public void m1(boolean r1) {
        this.Q0 = r1;
    }

    public void n1(int r1) {
        this.P0 = r1;
    }

    public void o1(int r1) {
        this.R0 = r1;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public String toString() {
        String r0 = "[Barrier] " + u() + " {";
        int r1 = 0;
    L4:
        if (r1 >= this.O0) goto L10;
        ConstraintWidget r2 = this.N0[r1];
        if (r1 <= 0) goto L8;
        r0 = r0 + ", ";
    L8:
        r0 = r0 + r2.u();
        r1 = r1 + 1;
        goto L4
    L10:
        return r0 + "}";
    }
}
