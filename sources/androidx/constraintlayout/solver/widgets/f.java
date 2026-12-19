package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.SolverVariable;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class f extends ConstraintWidget {
    protected float N0;
    protected int O0;
    protected int P0;
    private ConstraintAnchor Q0;
    private int R0;
    private boolean S0;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[ConstraintAnchor.Type.values().length];
            a = r0;
            r0[ConstraintAnchor.Type.LEFT.ordinal()] = 1;     // Catch: NoSuchFieldError -> L13
        L24:
            a[ConstraintAnchor.Type.RIGHT.ordinal()] = 2;     // Catch: NoSuchFieldError -> L14
        L28:
            a[ConstraintAnchor.Type.TOP.ordinal()] = 3;     // Catch: NoSuchFieldError -> L15
        L38:
            a[ConstraintAnchor.Type.BOTTOM.ordinal()] = 4;     // Catch: NoSuchFieldError -> L16
        L26:
            a[ConstraintAnchor.Type.BASELINE.ordinal()] = 5;     // Catch: NoSuchFieldError -> L17
        L30:
            a[ConstraintAnchor.Type.CENTER.ordinal()] = 6;     // Catch: NoSuchFieldError -> L18
        L32:
            a[ConstraintAnchor.Type.CENTER_X.ordinal()] = 7;     // Catch: NoSuchFieldError -> L19
        L34:
            a[ConstraintAnchor.Type.CENTER_Y.ordinal()] = 8;     // Catch: NoSuchFieldError -> L20
        L22:
            a[ConstraintAnchor.Type.NONE.ordinal()] = 9;     // Catch: NoSuchFieldError -> L21
            return;
        }
    }

    public f() {
        this.N0 = -1.0f;
        this.O0 = -1;
        this.P0 = -1;
        this.Q0 = this.K;
        this.S.clear();
        this.S.add(this.Q0);
        int r0 = this.R.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        this.R[r1] = this.Q0;
        r1 = r1 + 1;
        goto L3
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public void d1(androidx.constraintlayout.solver.d r3, boolean r4) {
        if (L() != null) goto L5;
        return;
    L5:
        int r5 = r3.y(this.Q0);
        if (this.R0 != 1) goto L8;
        Z0(r5);
        a1(0);
        z0(L().y());
        Y0(0);
        return;
    L8:
        Z0(0);
        a1(r5);
        Y0(L().U());
        z0(0);
    }

    public ConstraintAnchor e1() {
        return this.Q0;
    }

    public int f1() {
        return this.R0;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public void g(androidx.constraintlayout.solver.d r8, boolean r9) {
        d r10 = (d) L();
        if (r10 != null) goto L5;
        return;
    L5:
        ConstraintAnchor r0 = r10.p(ConstraintAnchor.Type.LEFT);
        ConstraintAnchor r1 = r10.p(ConstraintAnchor.Type.RIGHT);
        ConstraintWidget r2 = this.V;
        boolean r3 = true;
        if (r2 != null) goto L8;
    L10:
        boolean r4 = false;
    L12:
        if (this.R0 != 0) goto L21;
        r0 = r10.p(ConstraintAnchor.Type.TOP);
        r1 = r10.p(ConstraintAnchor.Type.BOTTOM);
        ConstraintWidget r11 = this.V;
        if (r11 != null) goto L16;
    L18:
        r3 = false;
    L19:
        r4 = r3;
        goto L21
    L16:
        if (r11.U[1] != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) goto L18;
    L21:
        if (this.S0 == false) goto L35;
        if (this.Q0.n() == false) goto L35;
        SolverVariable r12 = r8.q(this.Q0);
        r8.f(r12, this.Q0.e());
        if (this.O0 == (-1)) goto L29;
        if (r4 == false) goto L32;
        r8.h(r8.q(r1), r12, 0, 5);
    L32:
        this.S0 = false;
        return;
    L29:
        if (this.P0 == (-1)) goto L32;
        if (r4 == false) goto L32;
        SolverVariable r5 = r8.q(r1);
        r8.h(r12, r8.q(r0), 0, 5);
        r8.h(r5, r12, 0, 5);
    L35:
        if (this.O0 == (-1)) goto L40;
        SolverVariable r13 = r8.q(this.Q0);
        r8.e(r13, r8.q(r0), this.O0, 8);
        if (r4 == false) goto L48;
        r8.h(r8.q(r1), r13, 0, 5);
        return;
    L48:
        return;
    L40:
        if (this.P0 == (-1)) goto L45;
        SolverVariable r14 = r8.q(this.Q0);
        SolverVariable r6 = r8.q(r1);
        r8.e(r14, r6, -this.P0, 8);
        if (r4 == false) goto L50;
        r8.h(r14, r8.q(r0), 0, 5);
        r8.h(r6, r14, 0, 5);
        return;
    L50:
        return;
    L45:
        if (this.N0 == (-1.0f)) goto L52;
        r8.d(androidx.constraintlayout.solver.d.s(r8, r8.q(this.Q0), r8.q(r1), this.N0));
        return;
    L52:
        return;
    L8:
        if (r2.U[0] != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) goto L10;
        r4 = true;
        goto L12
    }

    public int g1() {
        return this.O0;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public boolean h() {
        return true;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public boolean h0() {
        return this.S0;
    }

    public int h1() {
        return this.P0;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public boolean i0() {
        return this.S0;
    }

    public float i1() {
        return this.N0;
    }

    public void j1(int r2) {
        this.Q0.t(r2);
        this.S0 = true;
    }

    public void k1(int r3) {
        if (r3 <= (-1)) goto L6;
        this.N0 = -1.0f;
        this.O0 = r3;
        this.P0 = -1;
        return;
    }

    public void l1(int r3) {
        if (r3 <= (-1)) goto L6;
        this.N0 = -1.0f;
        this.O0 = -1;
        this.P0 = r3;
        return;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public void m(ConstraintWidget r1, HashMap<ConstraintWidget, ConstraintWidget> r2) {
        super.m(r1, r2);
        f r3 = (f) r1;
        this.N0 = r3.N0;
        this.O0 = r3.O0;
        this.P0 = r3.P0;
        n1(r3.R0);
    }

    public void m1(float r2) {
        if (r2 <= (-1.0f)) goto L6;
        this.N0 = r2;
        this.O0 = -1;
        this.P0 = -1;
        return;
    }

    public void n1(int r4) {
        if (this.R0 != r4) goto L5;
        return;
    L5:
        this.R0 = r4;
        this.S.clear();
        if (this.R0 != 1) goto L8;
        ConstraintAnchor r5 = this.f808J;
    L9:
        this.Q0 = r5;
        this.S.add(this.Q0);
        int r6 = this.R.length;
        int r0 = 0;
    L10:
        if (r0 >= r6) goto L12;
        this.R[r0] = this.Q0;
        r0 = r0 + 1;
        goto L10
    L12:
        return;
    L8:
        r5 = this.K;
        goto L9
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public ConstraintAnchor p(ConstraintAnchor.Type r3) {
        switch(a.a[r3.ordinal()]) {
            case 1: goto L12;
            case 2: goto L12;
            case 3: goto L8;
            case 4: goto L8;
            case 5: goto L5;
            case 6: goto L5;
            case 7: goto L5;
            case 8: goto L5;
            case 9: goto L5;
            default: goto L16;
        };
    L5:
        return null;
    L8:
        if (this.R0 != 0) goto L16;
        return this.Q0;
    L12:
        if (this.R0 != 1) goto L16;
        return this.Q0;
    L16:
        throw new AssertionError(r3.name());
    }
}
