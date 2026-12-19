package androidx.constraintlayout.solver;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class i implements b.a {
    private static float n = 0.001f;
    private final int a;
    private int b;
    private int c;
    int[] d;
    int[] e;
    int[] f;
    float[] g;
    int[] h;
    int[] i;
    int j;
    int k;
    private final b l;
    protected final c m;

    static {
    }

    i(b r4, c r5) {
        this.a = -1;
        this.b = 16;
        this.c = 16;
        this.d = new int[16];
        this.e = new int[16];
        this.f = new int[16];
        this.g = new float[16];
        this.h = new int[16];
        this.i = new int[16];
        this.k = -1;
        this.l = r4;
        this.m = r5;
        clear();
    }

    private void l(SolverVariable r4, int r5) {
        int r6 = r4.c % this.c;
        int[] r0 = this.d;
        int r1 = r0[r6];
        if (r1 != (-1)) goto L5;
        r0[r6] = r5;
    L9:
        this.e[r5] = -1;
        return;
    L5:
        int[] r7 = this.e;
        int r2 = r7[r1];
        if (r2 == (-1)) goto L8;
        r1 = r2;
        goto L5
    L8:
        r7[r1] = r5;
        goto L9
    }

    private void m(int r3, SolverVariable r4, float r5) {
        this.f[r3] = r4.c;
        this.g[r3] = r5;
        this.h[r3] = -1;
        this.i[r3] = -1;
        r4.a(this.l);
        r4.m++;
        this.j++;
    }

    private int n() {
        int r0 = 0;
    L4:
        if (r0 >= this.b) goto L9;
        if (this.f[r0] == (-1)) goto L7;
        r0 = r0 + 1;
        goto L4
    L7:
        return r0;
    L9:
        return -1;
    }

    private void o() {
        int r0 = this.b * 2;
        this.f = Arrays.copyOf(this.f, r0);
        this.g = Arrays.copyOf(this.g, r0);
        this.h = Arrays.copyOf(this.h, r0);
        this.i = Arrays.copyOf(this.i, r0);
        this.e = Arrays.copyOf(this.e, r0);
        int r1 = this.b;
    L3:
        if (r1 >= r0) goto L5;
        this.f[r1] = -1;
        this.e[r1] = -1;
        r1 = r1 + 1;
        goto L3
    L5:
        this.b = r0;
    }

    private void q(int r4, SolverVariable r5, float r6) {
        int r0 = n();
        m(r0, r5, r6);
        if (r4 == (-1)) goto L5;
        this.h[r0] = r4;
        int[] r1 = this.i;
        r1[r0] = r1[r4];
        r1[r4] = r0;
    L9:
        int r7 = this.i[r0];
        if (r7 == (-1)) goto L12;
        this.h[r7] = r0;
    L12:
        l(r5, r0);
        return;
    L5:
        this.h[r0] = -1;
        if (this.j <= 0) goto L8;
        this.i[r0] = this.k;
        this.k = r0;
        goto L9
    L8:
        this.i[r0] = -1;
        goto L9
    }

    private void r(SolverVariable r6) {
        int r7 = r6.c;
        int r0 = r7 % this.c;
        int[] r1 = this.d;
        int r2 = r1[r0];
        if (r2 != (-1)) goto L6;
        return;
    L6:
        if (this.f[r2] != r7) goto L8;
        int[] r8 = this.e;
        r1[r0] = r8[r2];
        r8[r2] = -1;
        return;
    L8:
        int[] r3 = this.e;
        int r4 = r3[r2];
        if (r4 == (-1)) goto L13;
        if (this.f[r4] == r7) goto L13;
        r2 = r4;
    L13:
        if (r4 != (-1)) goto L15;
        return;
    L15:
        if (this.f[r4] != r7) goto L22;
        r3[r2] = r3[r4];
        r3[r4] = -1;
        return;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public SolverVariable a(int r7) {
        int r0 = this.j;
        if (r0 != 0) goto L5;
        return null;
    L5:
        int r2 = this.k;
        int r3 = 0;
    L6:
        if (r3 >= r0) goto L16;
        if (r3 != r7) goto L12;
        if (r2 == (-1)) goto L12;
        return this.m.d[this.f[r2]];
    L12:
        r2 = this.i[r2];
        if (r2 == (-1)) goto L16;
        r3 = r3 + 1;
    L16:
        return null;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public float b(SolverVariable r2) {
        int r3 = p(r2);
        if (r3 != (-1)) goto L5;
        return 0.0f;
    L5:
        return this.g[r3];
    }

    @Override // androidx.constraintlayout.solver.b.a
    public float c(b r8, boolean r9) {
        float r0 = b(r8.a);
        e(r8.a, r9);
        i r10 = (i) r8.e;
        int r1 = r10.i();
        int r2 = 0;
        int r3 = 0;
    L3:
        if (r2 >= r1) goto L8;
        int r4 = r10.f[r3];
        if (r4 == (-1)) goto L7;
        float r5 = r10.g[r3];
        h(this.m.d[r4], r5 * r0, r9);
        r2 = r2 + 1;
    L7:
        r3 = r3 + 1;
        goto L3
    L8:
        return r0;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public void clear() {
        int r0 = this.j;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L8;
        SolverVariable r3 = a(r2);
        if (r3 == null) goto L7;
        r3.c(this.l);
    L7:
        r2 = r2 + 1;
        goto L3
    L8:
        int r1 = 0;
    L10:
        if (r1 >= this.b) goto L12;
        this.f[r1] = -1;
        this.e[r1] = -1;
        r1 = r1 + 1;
        goto L10
    L12:
        int r4 = 0;
    L14:
        if (r4 >= this.c) goto L16;
        this.d[r4] = -1;
        r4 = r4 + 1;
        goto L14
    L16:
        this.j = 0;
        this.k = -1;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public void d(SolverVariable r8, float r9) {
        float r0 = n;
        if (r9 > (-r0)) goto L5;
    L8:
        int r1 = 0;
        if (this.j != 0) goto L11;
        m(0, r8, r9);
        l(r8, 0);
        this.k = 0;
        return;
    L11:
        int r2 = p(r8);
        if (r2 == (-1)) goto L15;
        this.g[r2] = r9;
        return;
    L15:
        if ((this.j + 1) < this.b) goto L17;
        o();
    L17:
        int r3 = this.j;
        int r4 = this.k;
        int r5 = -1;
    L18:
        if (r1 >= r3) goto L29;
        int r6 = this.f[r4];
        int r7 = r8.c;
        if (r6 == r7) goto L21;
        if (r6 >= r7) goto L25;
        r5 = r4;
    L25:
        r4 = this.i[r4];
        if (r4 == (-1)) goto L29;
        r1 = r1 + 1;
        goto L18
    L21:
        this.g[r4] = r9;
        return;
    L29:
        q(r5, r8, r9);
        return;
    L5:
        if (r9 >= r0) goto L8;
        e(r8, true);
    }

    @Override // androidx.constraintlayout.solver.b.a
    public float e(SolverVariable r8, boolean r9) {
        int r0 = p(r8);
        if (r0 != (-1)) goto L6;
        return 0.0f;
    L6:
        r(r8);
        float r2 = this.g[r0];
        if (this.k != r0) goto L9;
        this.k = this.i[r0];
    L9:
        this.f[r0] = -1;
        int[] r3 = this.h;
        int r4 = r3[r0];
        if (r4 == (-1)) goto L12;
        int[] r5 = this.i;
        r5[r4] = r5[r0];
    L12:
        int r6 = this.i[r0];
        if (r6 == (-1)) goto L15;
        r3[r6] = r3[r0];
    L15:
        this.j--;
        r8.m--;
        if (r9 == false) goto L18;
        r8.c(this.l);
    L18:
        return r2;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public void f(float r6) {
        int r0 = this.j;
        int r1 = this.k;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L8;
        float[] r3 = this.g;
        r3[r1] = r3[r1] / r6;
        r1 = this.i[r1];
        if (r1 == (-1)) goto L11;
        r2 = r2 + 1;
        goto L3
    L11:
        return;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public void g() {
        int r0 = this.j;
        int r1 = this.k;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L8;
        float[] r3 = this.g;
        r3[r1] = r3[r1] * (-1.0f);
        r1 = this.i[r1];
        if (r1 == (-1)) goto L11;
        r2 = r2 + 1;
        goto L3
    L11:
        return;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public void h(SolverVariable r5, float r6, boolean r7) {
        float r0 = n;
        if (r6 > (-r0)) goto L5;
    L7:
        int r1 = p(r5);
        if (r1 != (-1)) goto L10;
        d(r5, r6);
        return;
    L10:
        float[] r2 = this.g;
        float r3 = r2[r1] + r6;
        r2[r1] = r3;
        float r8 = n;
        if (r3 > (-r8)) goto L13;
        return;
    L13:
        if (r3 >= r8) goto L18;
        r2[r1] = 0.0f;
        e(r5, r7);
        return;
    L18:
        return;
    L5:
        if (r6 >= r0) goto L7;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public int i() {
        return this.j;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public float j(int r5) {
        int r0 = this.j;
        int r1 = this.k;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L11;
        if (r2 == r5) goto L6;
        r1 = this.i[r1];
        if (r1 == (-1)) goto L16;
        r2 = r2 + 1;
        goto L3
    L16:
        return 0.0f;
    L6:
        return this.g[r1];
    L11:
        return 0.0f;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public boolean k(SolverVariable r2) {
        if (p(r2) == (-1)) goto L5;
        return true;
    L5:
        return false;
    }

    public int p(SolverVariable r4) {
        if (this.j == 0) goto L22;
        if (r4 == null) goto L22;
        int r5 = r4.c;
        int r0 = r5 % this.c;
        int r1 = this.d[r0];
        if (r1 != (-1)) goto L10;
        return -1;
    L10:
        if (this.f[r1] != r5) goto L12;
        return r1;
    L12:
        r1 = this.e[r1];
        if (r1 == (-1)) goto L17;
        if (this.f[r1] != r5) goto L12;
    L17:
        if (r1 != (-1)) goto L20;
        return -1;
    L20:
        if (this.f[r1] != r5) goto L22;
        return r1;
    L22:
        return -1;
    }

    public String toString() {
        String r0 = hashCode() + " { ";
        int r1 = this.j;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L18;
        SolverVariable r3 = a(r2);
        if (r3 == null) goto L16;
        String r4 = r0 + r3 + " = " + j(r2) + " ";
        int r5 = p(r3);
        String r6 = r4 + "[p: ";
        if (this.h[r5] == (-1)) goto L10;
        StringBuilder r7 = new StringBuilder();
        r7.append(r6);
        r7.append(this.m.d[this.f[this.h[r5]]]);
    L11:
        String r8 = r7.toString() + ", n: ";
        if (this.i[r5] == (-1)) goto L14;
        String r9 = r8 + this.m.d[this.f[this.i[r5]]];
    L15:
        r0 = r9 + "]";
        goto L16
    L14:
        r9 = r8 + "none";
        goto L15
    L10:
        r7 = new StringBuilder();
        r7.append(r6);
        r7.append("none");
    L16:
        r2 = r2 + 1;
        goto L3
    L18:
        return r0 + " }";
    }
}
