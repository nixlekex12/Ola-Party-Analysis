package androidx.constraintlayout.solver.widgets;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class k extends ConstraintWidget {
    public ArrayList<ConstraintWidget> N0;

    public k() {
        this.N0 = new ArrayList();
    }

    public void a(ConstraintWidget r2) {
        this.N0.add(r2);
        if (r2.L() == null) goto L5;
        ((k) r2.L()).g1(r2);
    L5:
        r2.Q0(this);
    }

    public ArrayList<ConstraintWidget> e1() {
        return this.N0;
    }

    public void f1() {
        ArrayList<ConstraintWidget> r0 = this.N0;
        if (r0 != null) goto L5;
        return;
    L5:
        int r1 = r0.size();
        int r2 = 0;
    L6:
        if (r2 >= r1) goto L11;
        ConstraintWidget r3 = this.N0.get(r2);
        if ((r3 instanceof k) == false) goto L10;
        ((k) r3).f1();
    L10:
        r2 = r2 + 1;
        goto L6
    }

    public void g1(ConstraintWidget r2) {
        this.N0.remove(r2);
        r2.k0();
    }

    public void h1() {
        this.N0.clear();
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public void k0() {
        this.N0.clear();
        super.k0();
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public void n0(androidx.constraintlayout.solver.c r4) {
        super.n0(r4);
        int r0 = this.N0.size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        this.N0.get(r1).n0(r4);
        r1 = r1 + 1;
        goto L3
    }
}
