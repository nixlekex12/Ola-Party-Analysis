package androidx.constraintlayout.solver.widgets;

/* JADX INFO: loaded from: classes.dex */
public class j extends h {
    private int P0;
    private int Q0;
    private int R0;
    private int S0;
    private int T0;
    private int U0;
    private int V0;
    private int W0;
    private boolean X0;
    private int Y0;
    private int Z0;
    protected androidx.constraintlayout.solver.widgets.analyzer.b.a a1;
    androidx.constraintlayout.solver.widgets.analyzer.b.InterfaceC0031b b1;

    public j() {
        this.a1 = new androidx.constraintlayout.solver.widgets.analyzer.b.a();
        this.b1 = null;
    }

    public void A1(int r1) {
        this.P0 = r1;
    }

    @Override // androidx.constraintlayout.solver.widgets.h, androidx.constraintlayout.solver.widgets.g
    public void c(d r1) {
        h1();
    }

    public void g1(boolean r3) {
        int r0 = this.T0;
        if (r0 <= 0) goto L5;
    L6:
        if (r3 == false) goto L8;
        this.V0 = this.U0;
        this.W0 = r0;
        return;
    L8:
        this.V0 = r0;
        this.W0 = this.U0;
        return;
    L5:
        if (this.U0 > 0) goto L6;
    }

    public void h1() {
        int r0 = 0;
    L4:
        if (r0 >= this.O0) goto L9;
        ConstraintWidget r1 = this.N0[r0];
        if (r1 == null) goto L8;
        r1.I0(true);
    L8:
        r0 = r0 + 1;
        goto L4
    }

    public int i1() {
        return this.Z0;
    }

    public int j1() {
        return this.Y0;
    }

    public int k1() {
        return this.Q0;
    }

    public int l1() {
        return this.V0;
    }

    public int m1() {
        return this.W0;
    }

    public int n1() {
        return this.P0;
    }

    public void o1(int r1, int r2, int r3, int r4) {
    }

    protected void p1(ConstraintWidget r2, ConstraintWidget.DimensionBehaviour r3, int r4, ConstraintWidget.DimensionBehaviour r5, int r6) {
    L3:
        if (this.b1 != null) goto L7;
        if (L() == null) goto L7;
        this.b1 = ((d) L()).w1();
    L7:
        androidx.constraintlayout.solver.widgets.analyzer.b.a r0 = this.a1;
        r0.a = r3;
        r0.b = r5;
        r0.c = r4;
        r0.d = r6;
        this.b1.b(r2, r0);
        r2.Y0(this.a1.e);
        r2.z0(this.a1.f);
        r2.y0(this.a1.h);
        r2.o0(this.a1.g);
    }

    protected boolean q1() {
        ConstraintWidget r0 = this.V;
        if (r0 == null) goto L5;
        androidx.constraintlayout.solver.widgets.analyzer.b.InterfaceC0031b r1 = ((d) r0).w1();
    L7:
        if (r1 != null) goto L9;
        return false;
    L9:
        int r2 = 0;
    L10:
        boolean r4 = true;
        if (r2 >= this.O0) goto L35;
        ConstraintWidget r3 = this.N0[r2];
        if (r3 == null) goto L34;
        if ((r3 instanceof f) == true) goto L34;
        ConstraintWidget.DimensionBehaviour r5 = r3.v(0);
        ConstraintWidget.DimensionBehaviour r6 = r3.v(1);
        ConstraintWidget.DimensionBehaviour r7 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        if (r5 == r7) goto L21;
    L26:
        r4 = false;
    L27:
        if (r4 == true) goto L34;
        if (r5 != r7) goto L31;
        r5 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
    L31:
        if (r6 != r7) goto L33;
        r6 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
    L33:
        androidx.constraintlayout.solver.widgets.analyzer.b.a r8 = this.a1;
        r8.a = r5;
        r8.b = r6;
        r8.c = r3.U();
        androidx.constraintlayout.solver.widgets.analyzer.b.a r9 = this.a1;
        r9.d = r3.y();
        r1.b(r3, this.a1);
        r3.Y0(this.a1.e);
        r3.z0(this.a1.f);
        r3.o0(this.a1.g);
        goto L34
    L21:
        if (r3.p == 1) goto L26;
        if (r6 != r7) goto L26;
        if (r3.q == 1) goto L26;
    L34:
        r2 = r2 + 1;
        goto L10
    L35:
        return true;
    L5:
        r1 = null;
        goto L7
    }

    public boolean r1() {
        return this.X0;
    }

    protected void s1(boolean r1) {
        this.X0 = r1;
    }

    public void t1(int r1, int r2) {
        this.Y0 = r1;
        this.Z0 = r2;
    }

    public void u1(int r1) {
        this.R0 = r1;
        this.P0 = r1;
        this.S0 = r1;
        this.Q0 = r1;
        this.T0 = r1;
        this.U0 = r1;
    }

    public void v1(int r1) {
        this.Q0 = r1;
    }

    public void w1(int r1) {
        this.U0 = r1;
    }

    public void x1(int r1) {
        this.R0 = r1;
        this.V0 = r1;
    }

    public void y1(int r1) {
        this.S0 = r1;
        this.W0 = r1;
    }

    public void z1(int r1) {
        this.T0 = r1;
        this.V0 = r1;
        this.W0 = r1;
    }
}
