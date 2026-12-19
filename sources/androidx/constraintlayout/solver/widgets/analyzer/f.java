package androidx.constraintlayout.solver.widgets.analyzer;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
class f extends DependencyNode {
    public int m;

    public f(WidgetRun r1) {
        super(r1);
        if ((r1 instanceof k) == false) goto L5;
        DependencyNode.Type r2 = DependencyNode.Type.HORIZONTAL_DIMENSION;
    L6:
        this.e = r2;
        return;
    L5:
        r2 = DependencyNode.Type.VERTICAL_DIMENSION;
        goto L6
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.DependencyNode
    public void d(int r2) {
        if (this.j == false) goto L5;
        return;
    L5:
        this.j = true;
        this.g = r2;
        Iterator<d> r3 = this.k.iterator();
    L7:
        if (r3.hasNext() == false) goto L9;
        d r0 = r3.next();
        r0.a(r0);
        goto L7
    }
}
