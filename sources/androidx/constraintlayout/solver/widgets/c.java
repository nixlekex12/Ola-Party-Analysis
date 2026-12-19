package androidx.constraintlayout.solver.widgets;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class c {
    protected ConstraintWidget a;
    protected ConstraintWidget b;
    protected ConstraintWidget c;
    protected ConstraintWidget d;
    protected ConstraintWidget e;
    protected ConstraintWidget f;
    protected ConstraintWidget g;
    protected ArrayList<ConstraintWidget> h;
    protected int i;
    protected int j;
    protected float k;
    int l;
    int m;
    int n;
    boolean o;
    private int p;
    private boolean q;
    protected boolean r;
    protected boolean s;
    protected boolean t;
    protected boolean u;
    private boolean v;

    public c(ConstraintWidget r1, int r2, boolean r3) {
        this.a = r1;
        this.p = r2;
        this.q = r3;
    }

    private void b() {
        int r0 = this.p * 2;
        ConstraintWidget r2 = this.a;
        boolean r3 = true;
        this.o = true;
        ConstraintWidget r5 = r2;
        boolean r6 = false;
    L3:
        if (r6 == true) goto L74;
        this.i++;
        ConstraintWidget[] r7 = r2.H0;
        int r8 = this.p;
        ConstraintWidget r9 = null;
        r7[r8] = null;
        r2.G0[r8] = null;
        if (r2.T() == 8) goto L60;
        this.l++;
        ConstraintWidget.DimensionBehaviour r10 = r2.v(this.p);
        ConstraintWidget.DimensionBehaviour r11 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        if (r10 == r11) goto L9;
        this.m += r2.F(this.p);
    L9:
        int r12 = this.m + r2.R[r0].f();
        this.m = r12;
        int r13 = r0 + 1;
        this.m = r12 + r2.R[r13].f();
        int r14 = this.n + r2.R[r0].f();
        this.n = r14;
        this.n = r14 + r2.R[r13].f();
        if (this.b != null) goto L12;
        this.b = r2;
    L12:
        this.d = r2;
        ConstraintWidget.DimensionBehaviour[] r15 = r2.U;
        int r16 = this.p;
        if (r15[r16] != r11) goto L60;
        int r17 = r2.r[r16];
        if (r17 != 0) goto L17;
    L19:
        this.j++;
        float r18 = r2.F0[r16];
        if (r18 <= 0.0f) goto L23;
        this.k += r18;
    L23:
        if (c(r2, r16) == false) goto L33;
        if (r18 >= 0.0f) goto L27;
        this.r = true;
    L29:
        if (this.h != null) goto L31;
        this.h = new ArrayList();
    L31:
        this.h.add(r2);
        goto L33
    L27:
        this.s = true;
    L33:
        if (this.f != null) goto L35;
        this.f = r2;
    L35:
        ConstraintWidget r19 = this.g;
        if (r19 == null) goto L38;
        r19.G0[this.p] = r2;
    L38:
        this.g = r2;
    L40:
        if (this.p != 0) goto L50;
        if (r2.p == 0) goto L45;
    L51:
        this.o = false;
    L58:
        if (r2.Y == 0.0f) goto L60;
        this.o = false;
        this.u = true;
        goto L60
    L45:
        if (r2.s != 0) goto L51;
        if (r2.t == 0) goto L58;
    L50:
        if (r2.q != 0) goto L51;
        if (r2.v != 0) goto L51;
        if (r2.w == 0) goto L58;
    L17:
        if (r17 == 3) goto L19;
        if (r17 != 2) goto L40;
    L60:
        if (r5 == r2) goto L62;
        r5.H0[this.p] = r2;
    L62:
        ConstraintAnchor r20 = r2.R[r0 + 1].f;
        if (r20 == null) goto L70;
        ConstraintWidget r21 = r20.d;
        ConstraintAnchor r22 = r21.R[r0].f;
        if (r22 == null) goto L70;
        if (r22.d != r2) goto L70;
        r9 = r21;
    L70:
        if (r9 != null) goto L73;
        r9 = r2;
        r6 = true;
    L73:
        r5 = r2;
        r2 = r9;
        goto L3
    L74:
        ConstraintWidget r1 = this.b;
        if (r1 == null) goto L77;
        this.m -= r1.R[r0].f();
    L77:
        ConstraintWidget r4 = this.d;
        if (r4 == null) goto L80;
        this.m -= r4.R[r0 + 1].f();
    L80:
        this.c = r2;
        if (this.p == 0) goto L83;
    L85:
        this.e = this.a;
    L87:
        if (this.s == true) goto L89;
    L91:
        r3 = false;
    L92:
        this.t = r3;
        return;
    L89:
        if (this.r == false) goto L91;
    L83:
        if (this.q == false) goto L85;
        this.e = r2;
        goto L87
    }

    private static boolean c(ConstraintWidget r2, int r3) {
        if (r2.T() != 8) goto L5;
    L11:
        return false;
    L5:
        if (r2.U[r3] != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) goto L11;
        int r4 = r2.r[r3];
        if (r4 != 0) goto L9;
    L10:
        return true;
    L9:
        if (r4 != 3) goto L11;
        goto L10
    }

    public void a() {
        if (this.v == true) goto L5;
        b();
    L5:
        this.v = true;
    }
}
