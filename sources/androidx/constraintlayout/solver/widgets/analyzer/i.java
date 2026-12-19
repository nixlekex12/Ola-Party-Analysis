package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintWidget;

/* JADX INFO: loaded from: classes.dex */
class i extends WidgetRun {
    public i(ConstraintWidget r2) {
        super(r2);
        r2.e.f();
        r2.f.f();
        this.f = ((androidx.constraintlayout.solver.widgets.f) r2).f1();
    }

    private void q(DependencyNode r2) {
        this.h.k.add(r2);
        r2.l.add(this.h);
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun, androidx.constraintlayout.solver.widgets.analyzer.d
    public void a(d r3) {
        DependencyNode r4 = this.h;
        if (r4.c == true) goto L6;
        return;
    L6:
        if (r4.j == false) goto L8;
        return;
    L8:
        this.h.d((int) ((r4.l.get(0).g * ((androidx.constraintlayout.solver.widgets.f) this.b).i1()) + 0.5f));
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    void d() {
        androidx.constraintlayout.solver.widgets.f r0 = (androidx.constraintlayout.solver.widgets.f) this.b;
        int r1 = r0.g1();
        int r2 = r0.h1();
        r0.i1();
        if (r0.f1() != 1) goto L12;
        DependencyNode r3 = this.h;
        if (r1 == (-1)) goto L8;
        r3.l.add(this.b.V.e.h);
        this.b.V.e.h.k.add(this.h);
        DependencyNode r4 = this.h;
    L7:
        r4.f = r1;
    L11:
        q(this.b.e.h);
        WidgetRun r5 = this.b.e;
    L20:
        q(r5.i);
        return;
    L8:
        if (r2 == (-1)) goto L10;
        r3.l.add(this.b.V.e.i);
        this.b.V.e.i.k.add(this.h);
        r4 = this.h;
        r1 = -r2;
        goto L7
    L10:
        r3.b = true;
        r3.l.add(this.b.V.e.i);
        this.b.V.e.i.k.add(this.h);
        goto L11
    L12:
        DependencyNode r6 = this.h;
        if (r1 == (-1)) goto L16;
        r6.l.add(this.b.V.f.h);
        this.b.V.f.h.k.add(this.h);
        DependencyNode r7 = this.h;
    L15:
        r7.f = r1;
    L19:
        q(this.b.f.h);
        r5 = this.b.f;
        goto L20
    L16:
        if (r2 == (-1)) goto L18;
        r6.l.add(this.b.V.f.i);
        this.b.V.f.i.k.add(this.h);
        r7 = this.h;
        r1 = -r2;
        goto L15
    L18:
        r6.b = true;
        r6.l.add(this.b.V.f.i);
        this.b.V.f.i.k.add(this.h);
        goto L19
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public void e() {
        if (((androidx.constraintlayout.solver.widgets.f) this.b).f1() != 1) goto L5;
        this.b.Z0(this.h.g);
        return;
    L5:
        this.b.a1(this.h.g);
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    void f() {
        this.h.c();
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    boolean m() {
        return false;
    }
}
