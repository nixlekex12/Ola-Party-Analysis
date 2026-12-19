package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
class j extends WidgetRun {
    public j(ConstraintWidget r1) {
        super(r1);
    }

    private void q(DependencyNode r2) {
        this.h.k.add(r2);
        r2.l.add(this.h);
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun, androidx.constraintlayout.solver.widgets.analyzer.d
    public void a(d r7) {
        androidx.constraintlayout.solver.widgets.a r8 = (androidx.constraintlayout.solver.widgets.a) this.b;
        int r0 = r8.i1();
        Iterator<DependencyNode> r1 = this.h.l.iterator();
        int r3 = 0;
        int r4 = -1;
    L4:
        if (r1.hasNext() == false) goto L11;
        int r5 = r1.next().g;
        if (r4 == (-1)) goto L8;
        if (r5 < r4) goto L8;
    L9:
        if (r3 >= r5) goto L4;
        r3 = r5;
    L8:
        r4 = r5;
        goto L9
    L11:
        if (r0 != 0) goto L13;
    L16:
        this.h.d(r4 + r8.j1());
        return;
    L13:
        if (r0 == 2) goto L16;
        this.h.d(r3 + r8.j1());
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    void d() {
        ConstraintWidget r0 = this.b;
        if ((r0 instanceof androidx.constraintlayout.solver.widgets.a) == false) goto L68;
        this.h.b = true;
        androidx.constraintlayout.solver.widgets.a r1 = (androidx.constraintlayout.solver.widgets.a) r0;
        int r2 = r1.i1();
        boolean r3 = r1.h1();
        int r5 = 0;
        if (r2 == 0) goto L43;
        if (r2 != 1) goto L8;
        DependencyNode r4 = this.h;
        r4.e = DependencyNode.Type.RIGHT;
    L35:
        if (r5 >= r1.O0) goto L53;
        ConstraintWidget r6 = r1.N0[r5];
        if (r3 == false) goto L39;
    L41:
        DependencyNode r7 = r6.e.i;
        r7.k.add(this.h);
        this.h.l.add(r7);
    L42:
        r5 = r5 + 1;
        goto L35
    L39:
        if (r6.T() != 8) goto L41;
    L53:
        q(this.b.e.h);
        WidgetRun r8 = this.b.e;
    L54:
        q(r8.i);
        return;
    L8:
        if (r2 != 2) goto L10;
        DependencyNode r9 = this.h;
        r9.e = DependencyNode.Type.TOP;
    L24:
        if (r5 >= r1.O0) goto L32;
        ConstraintWidget r10 = r1.N0[r5];
        if (r3 == false) goto L28;
    L30:
        DependencyNode r11 = r10.f.h;
        r11.k.add(this.h);
        this.h.l.add(r11);
    L31:
        r5 = r5 + 1;
        goto L24
    L28:
        if (r10.T() != 8) goto L30;
    L32:
        q(this.b.f.h);
        r8 = this.b.f;
        goto L54
    L10:
        if (r2 != 3) goto L69;
        DependencyNode r12 = this.h;
        r12.e = DependencyNode.Type.BOTTOM;
    L14:
        if (r5 >= r1.O0) goto L32;
        ConstraintWidget r13 = r1.N0[r5];
        if (r3 == false) goto L18;
    L20:
        DependencyNode r14 = r13.f.i;
        r14.k.add(this.h);
        this.h.l.add(r14);
    L21:
        r5 = r5 + 1;
        goto L14
    L18:
        if (r13.T() != 8) goto L20;
    L69:
        return;
    L43:
        DependencyNode r15 = this.h;
        r15.e = DependencyNode.Type.LEFT;
    L45:
        if (r5 >= r1.O0) goto L53;
        ConstraintWidget r16 = r1.N0[r5];
        if (r3 == false) goto L49;
    L51:
        DependencyNode r17 = r16.e.h;
        r17.k.add(this.h);
        this.h.l.add(r17);
    L52:
        r5 = r5 + 1;
        goto L45
    L49:
        if (r16.T() != 8) goto L51;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public void e() {
        ConstraintWidget r0 = this.b;
        if ((r0 instanceof androidx.constraintlayout.solver.widgets.a) == false) goto L12;
        int r1 = ((androidx.constraintlayout.solver.widgets.a) r0).i1();
        if (r1 != 0) goto L7;
    L10:
        this.b.Z0(this.h.g);
        return;
    L7:
        if (r1 == 1) goto L10;
        this.b.a1(this.h.g);
        return;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    void f() {
        this.c = null;
        this.h.c();
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    boolean m() {
        return false;
    }
}
