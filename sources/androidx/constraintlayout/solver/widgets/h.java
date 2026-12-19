package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.widgets.analyzer.n;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class h extends ConstraintWidget implements g {
    public ConstraintWidget[] N0;
    public int O0;

    public h() {
        this.N0 = new ConstraintWidget[4];
    }

    @Override // androidx.constraintlayout.solver.widgets.g
    public void a(ConstraintWidget r4) {
        if (r4 == this) goto L10;
        if (r4 == null) goto L11;
        int r0 = this.O0 + 1;
        ConstraintWidget[] r1 = this.N0;
        if (r0 <= r1.length) goto L8;
        this.N0 = (ConstraintWidget[]) Arrays.copyOf(r1, r1.length * 2);
    L8:
        ConstraintWidget[] r2 = this.N0;
        int r3 = this.O0;
        r2[r3] = r4;
        this.O0 = r3 + 1;
        return;
    L11:
        return;
    }

    @Override // androidx.constraintlayout.solver.widgets.g
    public void b() {
        this.O0 = 0;
        Arrays.fill(this.N0, null);
    }

    @Override // androidx.constraintlayout.solver.widgets.g
    public void c(d r1) {
    }

    public void e1(ArrayList<n> r4, int r5, n r6) {
        int r0 = 0;
        int r1 = 0;
    L4:
        if (r1 >= this.O0) goto L7;
        r6.a(this.N0[r1]);
        r1 = r1 + 1;
    L7:
        if (r0 >= this.O0) goto L9;
        androidx.constraintlayout.solver.widgets.analyzer.h.a(this.N0[r0], r5, r4, r6);
        r0 = r0 + 1;
        goto L7
    }

    public int f1(int r5) {
        int r0 = 0;
    L4:
        if (r0 >= this.O0) goto L16;
        ConstraintWidget r1 = this.N0[r0];
        if (r5 != 0) goto L11;
        int r3 = r1.K0;
        if (r3 == (-1)) goto L11;
        return r3;
    L11:
        if (r5 != 1) goto L15;
        int r2 = r1.L0;
        if (r2 == (-1)) goto L15;
        return r2;
    L15:
        r0 = r0 + 1;
        goto L4
    L16:
        return -1;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public void m(ConstraintWidget r4, HashMap<ConstraintWidget, ConstraintWidget> r5) {
        super.m(r4, r5);
        h r6 = (h) r4;
        int r0 = 0;
        this.O0 = 0;
        int r1 = r6.O0;
    L3:
        if (r0 >= r1) goto L5;
        a(r5.get(r6.N0[r0]));
        r0 = r0 + 1;
        goto L3
    }
}
