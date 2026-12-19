package androidx.constraintlayout.solver;

/* JADX INFO: loaded from: classes.dex */
class g<T> implements f<T> {
    private final Object[] a;
    private int b;

    g(int r2) {
        if (r2 <= 0) goto L7;
        this.a = new Object[r2];
        return;
    L7:
        throw new IllegalArgumentException("The max pool size must be > 0");
    }

    @Override // androidx.constraintlayout.solver.f
    public T a() {
        int r0 = this.b;
        if (r0 <= 0) goto L6;
        int r2 = r0 - 1;
        Object[] r3 = this.a;
        T r4 = (T) r3[r2];
        r3[r2] = null;
        this.b = r0 - 1;
        return r4;
    L6:
        return null;
    }

    @Override // androidx.constraintlayout.solver.f
    public boolean b(T r4) {
        int r0 = this.b;
        Object[] r1 = this.a;
        if (r0 >= r1.length) goto L6;
        r1[r0] = r4;
        this.b = r0 + 1;
        return true;
    L6:
        return false;
    }

    @Override // androidx.constraintlayout.solver.f
    public void c(T[] r6, int r7) {
        if (r7 <= r6.length) goto L5;
        r7 = r6.length;
    L5:
        int r0 = 0;
    L6:
        if (r0 >= r7) goto L11;
        T r1 = r6[r0];
        int r2 = this.b;
        Object[] r3 = this.a;
        if (r2 >= r3.length) goto L10;
        r3[r2] = r1;
        this.b = r2 + 1;
    L10:
        r0 = r0 + 1;
        goto L6
    }
}
