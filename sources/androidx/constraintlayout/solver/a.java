package androidx.constraintlayout.solver;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class a implements b.a {
    private static float l = 0.001f;
    int a;
    private final b b;
    protected final c c;
    private int d;
    private SolverVariable e;
    private int[] f;
    private int[] g;
    private float[] h;
    private int i;
    private int j;
    private boolean k;

    static {
    }

    a(b r3, c r4) {
        this.d = 8;
        this.f = new int[8];
        this.g = new int[8];
        this.h = new float[8];
        this.i = -1;
        this.j = -1;
        this.b = r3;
        this.c = r4;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public SolverVariable a(int r4) {
        int r0 = this.i;
        int r1 = 0;
    L4:
        if (r0 == (-1)) goto L11;
        if (r1 >= this.a) goto L16;
        if (r1 == r4) goto L9;
        r0 = this.g[r0];
        r1 = r1 + 1;
        goto L4
    L9:
        return this.c.d[this.f[r0]];
    L16:
        return null;
    L11:
        return null;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final float b(SolverVariable r5) {
        int r0 = this.i;
        int r1 = 0;
    L4:
        if (r0 == (-1)) goto L12;
        if (r1 >= this.a) goto L17;
        if (this.f[r0] == r5.c) goto L10;
        r0 = this.g[r0];
        r1 = r1 + 1;
        goto L4
    L10:
        return this.h[r0];
    L17:
        return 0.0f;
    L12:
        return 0.0f;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public float c(b r6, boolean r7) {
        float r0 = b(r6.a);
        e(r6.a, r7);
        b.a r8 = r6.e;
        int r1 = r8.i();
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L5;
        SolverVariable r3 = r8.a(r2);
        h(r3, r8.b(r3) * r0, r7);
        r2 = r2 + 1;
        goto L3
    L5:
        return r0;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final void clear() {
        int r0 = this.i;
        int r2 = 0;
    L4:
        if (r0 == (-1)) goto L11;
        if (r2 >= this.a) goto L11;
        SolverVariable r3 = this.c.d[this.f[r0]];
        if (r3 == null) goto L10;
        r3.c(this.b);
    L10:
        r0 = this.g[r0];
        r2 = r2 + 1;
    L11:
        this.i = -1;
        this.j = -1;
        this.k = false;
        this.a = 0;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final void d(SolverVariable r9, float r10) {
        if (r10 != 0.0f) goto L6;
        e(r9, true);
        return;
    L6:
        int r1 = this.i;
        if (r1 != (-1)) goto L14;
        this.i = 0;
        this.h[0] = r10;
        this.f[0] = r9.c;
        this.g[0] = -1;
        r9.m++;
        r9.a(this.b);
        this.a++;
        if (this.k == true) goto L67;
        int r11 = this.j + 1;
        this.j = r11;
        int[] r12 = this.f;
        if (r11 < r12.length) goto L68;
        this.k = true;
        this.j = r12.length - 1;
        return;
    L68:
        return;
    L67:
        return;
    L14:
        int r4 = 0;
        int r5 = -1;
    L15:
        if (r1 == (-1)) goto L25;
        if (r4 >= this.a) goto L25;
        int r6 = this.f[r1];
        int r7 = r9.c;
        if (r6 == r7) goto L20;
        if (r6 >= r7) goto L24;
        r5 = r1;
    L24:
        r1 = this.g[r1];
        r4 = r4 + 1;
        goto L15
    L20:
        this.h[r1] = r10;
        return;
    L25:
        int r2 = this.j;
        int r8 = r2 + 1;
        if (this.k == false) goto L31;
        int[] r13 = this.f;
        if (r13[r2] == (-1)) goto L32;
        r2 = r13.length;
    L32:
        int[] r14 = this.f;
        if (r2 >= r14.length) goto L35;
    L43:
        int[] r15 = this.f;
        if (r2 < r15.length) goto L46;
        r2 = r15.length;
        int r16 = this.d * 2;
        this.d = r16;
        this.k = false;
        this.j = r2 - 1;
        this.h = Arrays.copyOf(this.h, r16);
        this.f = Arrays.copyOf(this.f, this.d);
        this.g = Arrays.copyOf(this.g, this.d);
    L46:
        this.f[r2] = r9.c;
        this.h[r2] = r10;
        int[] r17 = this.g;
        if (r5 == (-1)) goto L49;
        r17[r2] = r17[r5];
        r17[r5] = r2;
    L50:
        r9.m++;
        r9.a(this.b);
        int r18 = this.a + 1;
        this.a = r18;
        if (this.k == true) goto L53;
        this.j++;
    L53:
        int[] r19 = this.f;
        if (r18 < r19.length) goto L57;
        this.k = true;
    L57:
        if (this.j < r19.length) goto L69;
        this.k = true;
        this.j = r19.length - 1;
        return;
    L69:
        return;
    L49:
        r17[r2] = this.i;
        this.i = r2;
        goto L50
    L35:
        if (this.a >= r14.length) goto L43;
        int r20 = 0;
    L37:
        int[] r21 = this.f;
        if (r20 >= r21.length) goto L43;
        if (r21[r20] == (-1)) goto L41;
        r20 = r20 + 1;
        goto L37
    L41:
        r2 = r20;
        goto L43
    L31:
        r2 = r8;
        goto L32
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final float e(SolverVariable r9, boolean r10) {
        if (this.e != r9) goto L5;
        this.e = null;
    L5:
        int r0 = this.i;
        if (r0 != (-1)) goto L8;
        return 0.0f;
    L8:
        int r3 = 0;
        int r4 = -1;
    L9:
        if (r0 == (-1)) goto L26;
        if (r3 >= this.a) goto L26;
        if (this.f[r0] == r9.c) goto L15;
        r3 = r3 + 1;
        r4 = r0;
        r0 = this.g[r0];
        goto L9
    L15:
        if (r0 != this.i) goto L17;
        this.i = this.g[r0];
    L18:
        if (r10 == false) goto L20;
        r9.c(this.b);
    L20:
        r9.m--;
        this.a--;
        this.f[r0] = -1;
        if (this.k == false) goto L24;
        this.j = r0;
    L24:
        return this.h[r0];
    L17:
        int[] r1 = this.g;
        r1[r4] = r1[r0];
    L26:
        return 0.0f;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public void f(float r5) {
        int r0 = this.i;
        int r1 = 0;
    L4:
        if (r0 == (-1)) goto L8;
        if (r1 >= this.a) goto L11;
        float[] r2 = this.h;
        r2[r0] = r2[r0] / r5;
        r0 = this.g[r0];
        r1 = r1 + 1;
        goto L4
    L11:
        return;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public void g() {
        int r0 = this.i;
        int r1 = 0;
    L4:
        if (r0 == (-1)) goto L8;
        if (r1 >= this.a) goto L11;
        float[] r2 = this.h;
        r2[r0] = r2[r0] * (-1.0f);
        r0 = this.g[r0];
        r1 = r1 + 1;
        goto L4
    L11:
        return;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public void h(SolverVariable r9, float r10, boolean r11) {
        float r0 = l;
        if (r10 > (-r0)) goto L5;
    L7:
        int r1 = this.i;
        if (r1 != (-1)) goto L15;
        this.i = 0;
        this.h[0] = r10;
        this.f[0] = r9.c;
        this.g[0] = -1;
        r9.m++;
        r9.a(this.b);
        this.a++;
        if (this.k == true) goto L81;
        int r12 = this.j + 1;
        this.j = r12;
        int[] r13 = this.f;
        if (r12 < r13.length) goto L82;
        this.k = true;
        this.j = r13.length - 1;
        return;
    L82:
        return;
    L81:
        return;
    L15:
        int r4 = 0;
        int r5 = -1;
    L16:
        if (r1 == (-1)) goto L42;
        if (r4 >= this.a) goto L42;
        int r6 = this.f[r1];
        int r7 = r9.c;
        if (r6 == r7) goto L21;
        if (r6 >= r7) goto L41;
        r5 = r1;
    L41:
        r1 = this.g[r1];
        r4 = r4 + 1;
        goto L16
    L21:
        float[] r2 = this.h;
        float r3 = r2[r1] + r10;
        float r14 = l;
        if (r3 > (-r14)) goto L24;
    L26:
        r2[r1] = r3;
        if (r3 == 0.0f) goto L29;
        return;
    L29:
        if (r1 != this.i) goto L31;
        this.i = this.g[r1];
    L32:
        if (r11 == false) goto L35;
        r9.c(this.b);
    L35:
        if (this.k == false) goto L37;
        this.j = r1;
    L37:
        r9.m--;
        this.a--;
        return;
    L31:
        int[] r15 = this.g;
        r15[r5] = r15[r1];
        goto L32
    L24:
        if (r3 >= r14) goto L26;
        r3 = 0.0f;
    L42:
        int r16 = this.j;
        int r8 = r16 + 1;
        if (this.k == false) goto L48;
        int[] r17 = this.f;
        if (r17[r16] == (-1)) goto L49;
        r16 = r17.length;
    L49:
        int[] r18 = this.f;
        if (r16 >= r18.length) goto L52;
    L60:
        int[] r19 = this.f;
        if (r16 < r19.length) goto L63;
        r16 = r19.length;
        int r20 = this.d * 2;
        this.d = r20;
        this.k = false;
        this.j = r16 - 1;
        this.h = Arrays.copyOf(this.h, r20);
        this.f = Arrays.copyOf(this.f, this.d);
        this.g = Arrays.copyOf(this.g, this.d);
    L63:
        this.f[r16] = r9.c;
        this.h[r16] = r10;
        int[] r110 = this.g;
        if (r5 == (-1)) goto L66;
        r110[r16] = r110[r5];
        r110[r5] = r16;
    L67:
        r9.m++;
        r9.a(this.b);
        this.a++;
        if (this.k == true) goto L70;
        this.j++;
    L70:
        int r21 = this.j;
        int[] r111 = this.f;
        if (r21 < r111.length) goto L84;
        this.k = true;
        this.j = r111.length - 1;
        return;
    L84:
        return;
    L66:
        r110[r16] = this.i;
        this.i = r16;
        goto L67
    L52:
        if (this.a >= r18.length) goto L60;
        int r22 = 0;
    L54:
        int[] r23 = this.f;
        if (r22 >= r23.length) goto L60;
        if (r23[r22] == (-1)) goto L58;
        r22 = r22 + 1;
        goto L54
    L58:
        r16 = r22;
        goto L60
    L48:
        r16 = r8;
        goto L49
    L5:
        if (r10 >= r0) goto L7;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public int i() {
        return this.a;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public float j(int r4) {
        int r0 = this.i;
        int r1 = 0;
    L4:
        if (r0 == (-1)) goto L11;
        if (r1 >= this.a) goto L16;
        if (r1 == r4) goto L9;
        r0 = this.g[r0];
        r1 = r1 + 1;
        goto L4
    L9:
        return this.h[r0];
    L16:
        return 0.0f;
    L11:
        return 0.0f;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public boolean k(SolverVariable r7) {
        int r0 = this.i;
        if (r0 != (-1)) goto L5;
        return false;
    L5:
        int r3 = 0;
    L6:
        if (r0 == (-1)) goto L14;
        if (r3 >= this.a) goto L14;
        if (this.f[r0] == r7.c) goto L11;
        r0 = this.g[r0];
        r3 = r3 + 1;
        goto L6
    L11:
        return true;
    L14:
        return false;
    }

    public String toString() {
        int r0 = this.i;
        String r1 = "";
        int r2 = 0;
    L4:
        if (r0 == (-1)) goto L8;
        if (r2 >= this.a) goto L8;
        r1 = ((r1 + " -> ") + this.h[r0] + " : ") + this.c.d[this.f[r0]];
        r0 = this.g[r0];
        r2 = r2 + 1;
    L8:
        return r1;
    }
}
