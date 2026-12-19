package androidx.constraintlayout.solver.widgets;

/* JADX INFO: loaded from: classes.dex */
public class i {
    static boolean[] a;

    static {
        a = new boolean[3];
    }

    static void a(d r6, androidx.constraintlayout.solver.d r7, ConstraintWidget r8) {
        r8.n = -1;
        r8.o = -1;
        ConstraintWidget.DimensionBehaviour r0 = r6.U[0];
        ConstraintWidget.DimensionBehaviour r2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (r0 == r2) goto L8;
        if (r8.U[0] != ConstraintWidget.DimensionBehaviour.MATCH_PARENT) goto L8;
        int r1 = r8.f808J.g;
        int r3 = r6.U() - r8.L.g;
        ConstraintAnchor r4 = r8.f808J;
        r4.i = r7.q(r4);
        ConstraintAnchor r5 = r8.L;
        r5.i = r7.q(r5);
        r7.f(r8.f808J.i, r1);
        r7.f(r8.L.i, r3);
        r8.n = 2;
        r8.C0(r1, r3);
    L8:
        if (r6.U[1] != r2) goto L10;
        return;
    L10:
        if (r8.U[1] != ConstraintWidget.DimensionBehaviour.MATCH_PARENT) goto L19;
        int r9 = r8.K.g;
        int r10 = r6.y() - r8.M.g;
        ConstraintAnchor r11 = r8.K;
        r11.i = r7.q(r11);
        ConstraintAnchor r12 = r8.M;
        r12.i = r7.q(r12);
        r7.f(r8.K.i, r9);
        r7.f(r8.M.i, r10);
        if (r8.g0 <= 0) goto L14;
    L15:
        ConstraintAnchor r13 = r8.N;
        r13.i = r7.q(r13);
        r7.f(r8.N.i, r8.g0 + r9);
    L16:
        r8.o = 2;
        r8.T0(r9, r10);
        return;
    L14:
        if (r8.T() != 8) goto L16;
    }

    public static final boolean b(int r0, int r1) {
        if ((r0 & r1) != r1) goto L5;
        return true;
    L5:
        return false;
    }
}
