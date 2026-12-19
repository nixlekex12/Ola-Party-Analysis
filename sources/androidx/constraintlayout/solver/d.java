package androidx.constraintlayout.solver;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class d {
    public static boolean r = false;
    public static boolean s = true;
    public static boolean t = true;
    public static boolean u = true;
    public static boolean v = false;
    private static int w = 1000;
    public static long x;
    public static long y;
    public boolean a;
    int b;
    private HashMap<String, SolverVariable> c;
    private a d;
    private int e;
    private int f;
    androidx.constraintlayout.solver.b[] g;
    public boolean h;
    public boolean i;
    private boolean[] j;
    int k;
    int l;
    private int m;
    final c n;
    private SolverVariable[] o;
    private int p;
    private a q;

    interface a {
        void a(a r1);

        SolverVariable b(d r1, boolean[] r2);

        void c(SolverVariable r1);

        void clear();

        SolverVariable getKey();

        boolean isEmpty();
    }

    class b extends androidx.constraintlayout.solver.b {
        final /* synthetic */ d g;

        public b(d r1, c r2) {
            this.g = r1;
            this.e = new i(this, r2);
        }
    }

    static {
    }

    public d() {
        this.e = 32;
        this.f = 32;
        this.j = new boolean[32];
        this.k = 1;
        this.m = 32;
        this.o = new SolverVariable[w];
        this.g = new androidx.constraintlayout.solver.b[32];
        D();
        c r0 = new c();
        this.n = r0;
        this.d = new h(r0);
        if (v == false) goto L5;
        a r1 = new b(this, r0);
    L6:
        this.q = r1;
        return;
    L5:
        r1 = new androidx.constraintlayout.solver.b(r0);
        goto L6
    }

    private final int C(a r11, boolean r12) {
        int r0 = 0;
    L4:
        if (r0 >= this.k) goto L6;
        this.j[r0] = false;
        r0 = r0 + 1;
        goto L4
    L6:
        boolean r1 = false;
        int r2 = 0;
    L7:
        if (r1 == true) goto L41;
        r2 = r2 + 1;
        if (r2 >= (this.k * 2)) goto L10;
        if (r11.getKey() == null) goto L14;
        this.j[r11.getKey().c] = true;
    L14:
        SolverVariable r3 = r11.b(this, this.j);
        if (r3 == null) goto L20;
        boolean[] r4 = this.j;
        int r5 = r3.c;
        if (r4[r5] == true) goto L18;
        r4[r5] = true;
        goto L20
    L18:
        return r2;
    L20:
        if (r3 != null) goto L21;
        r1 = true;
        goto L7
    L21:
        float r6 = Float.MAX_VALUE;
        int r7 = 0;
        int r8 = -1;
    L23:
        if (r7 >= this.l) goto L38;
        androidx.constraintlayout.solver.b r9 = this.g[r7];
        if (r9.a.j == SolverVariable.Type.UNRESTRICTED) goto L37;
        if (r9.f == true) goto L37;
        if (r9.t(r3) == false) goto L37;
        float r10 = r9.e.b(r3);
        if (r10 >= 0.0f) goto L37;
        float r13 = (-r9.b) / r10;
        if (r13 >= r6) goto L37;
        r8 = r7;
        r6 = r13;
    L37:
        r7 = r7 + 1;
        goto L23
    L38:
        if (r8 <= (-1)) goto L7;
        androidx.constraintlayout.solver.b r14 = this.g[r8];
        r14.a.d = -1;
        r14.x(r3);
        SolverVariable r15 = r14.a;
        r15.d = r8;
        r15.g(this, r14);
        goto L7
    L10:
        return r2;
    L41:
        return r2;
    }

    private void D() {
        int r2 = 0;
        if (v == false) goto L11;
    L5:
        if (r2 >= this.l) goto L16;
        androidx.constraintlayout.solver.b r0 = this.g[r2];
        if (r0 == null) goto L9;
        this.n.a.b(r0);
    L9:
        this.g[r2] = null;
        r2 = r2 + 1;
        goto L5
    L16:
        return;
    L11:
        if (r2 >= this.l) goto L23;
        androidx.constraintlayout.solver.b r1 = this.g[r2];
        if (r1 == null) goto L15;
        this.n.b.b(r1);
    L15:
        this.g[r2] = null;
        r2 = r2 + 1;
        goto L11
    }

    private SolverVariable a(SolverVariable.Type r3, String r4) {
        SolverVariable r0 = this.n.c.a();
        if (r0 != null) goto L5;
        r0 = new SolverVariable(r3, r4);
    L6:
        r0.f(r3, r4);
        int r5 = this.p;
        int r6 = w;
        if (r5 < r6) goto L9;
        int r7 = r6 * 2;
        w = r7;
        this.o = (SolverVariable[]) Arrays.copyOf(this.o, r7);
    L9:
        SolverVariable[] r8 = this.o;
        int r9 = this.p;
        this.p = r9 + 1;
        r8[r9] = r0;
        return r0;
    L5:
        r0.d();
        goto L6
    }

    private final void l(androidx.constraintlayout.solver.b r8) {
        if (t == true) goto L5;
    L7:
        androidx.constraintlayout.solver.b[] r0 = this.g;
        int r1 = this.l;
        r0[r1] = r8;
        SolverVariable r2 = r8.a;
        r2.d = r1;
        this.l = r1 + 1;
        r2.g(this, r8);
    L9:
        if (t == true) goto L11;
        return;
    L11:
        if (this.a == false) goto L47;
        int r3 = 0;
    L14:
        if (r3 >= this.l) goto L37;
        if (this.g[r3] != null) goto L18;
        System.out.println("WTF");
    L18:
        androidx.constraintlayout.solver.b r4 = this.g[r3];
        if (r4 == null) goto L36;
        if (r4.f == false) goto L36;
        r4.a.e(this, r4.b);
        if (v == false) goto L25;
        f<androidx.constraintlayout.solver.b> r5 = this.n.a;
    L26:
        r5.b(r4);
        this.g[r3] = null;
        int r6 = r3 + 1;
        int r7 = r6;
    L27:
        int r9 = this.l;
        if (r6 >= r9) goto L33;
        androidx.constraintlayout.solver.b[] r10 = this.g;
        int r11 = r6 - 1;
        androidx.constraintlayout.solver.b r12 = r10[r6];
        r10[r11] = r12;
        SolverVariable r13 = r12.a;
        if (r13.d != r6) goto L32;
        r13.d = r11;
    L32:
        r7 = r6;
        r6 = r6 + 1;
        goto L27
    L33:
        if (r7 >= r9) goto L35;
        this.g[r7] = null;
    L35:
        this.l = r9 - 1;
        r3 = r3 - 1;
        goto L36
    L25:
        r5 = this.n.b;
    L36:
        r3 = r3 + 1;
        goto L14
    L37:
        this.a = false;
        return;
    L47:
        return;
    L5:
        if (r8.f == false) goto L7;
        r8.a.e(this, r8.b);
        goto L9
    }

    private void n() {
        int r0 = 0;
    L4:
        if (r0 >= this.l) goto L6;
        androidx.constraintlayout.solver.b r1 = this.g[r0];
        SolverVariable r2 = r1.a;
        r2.f = r1.b;
        r0 = r0 + 1;
        goto L4
    }

    public static androidx.constraintlayout.solver.b s(d r0, SolverVariable r1, SolverVariable r2, float r3) {
        return r0.r().j(r1, r2, r3);
    }

    private int u(a r20) throws Exception {
        int r2 = 0;
    L4:
        if (r2 >= this.l) goto L12;
        androidx.constraintlayout.solver.b r3 = this.g[r2];
        if (r3.a.j == SolverVariable.Type.UNRESTRICTED) goto L11;
        if (r3.b >= 0.0f) goto L11;
        boolean r4 = true;
    L13:
        if (r4 == false) goto L67;
        boolean r5 = false;
        int r6 = 0;
    L15:
        if (r5 == true) goto L92;
        r6 = r6 + 1;
        float r7 = Float.MAX_VALUE;
        int r8 = 0;
        int r9 = -1;
        int r10 = -1;
        int r11 = 0;
    L18:
        if (r8 >= this.l) goto L60;
        androidx.constraintlayout.solver.b r12 = this.g[r8];
        if (r12.a.j == SolverVariable.Type.UNRESTRICTED) goto L58;
        if (r12.f == true) goto L58;
        if (r12.b >= 0.0f) goto L58;
        int r14 = 9;
        if (u == false) goto L43;
        int r13 = r12.e.i();
        int r15 = 0;
    L30:
        if (r15 >= r13) goto L58;
        SolverVariable r1 = r12.e.a(r15);
        float r16 = r12.e.b(r1);
        if (r16 <= 0.0f) goto L42;
        int r17 = 0;
    L35:
        if (r17 >= r14) goto L42;
        float r18 = r1.h[r17] / r16;
        if (r18 >= r7) goto L39;
        if (r17 != r11) goto L39;
    L40:
        r10 = r1.c;
        r11 = r17;
        r9 = r8;
        r7 = r18;
    L41:
        r17 = r17 + 1;
        r14 = 9;
    L39:
        if (r17 <= r11) goto L41;
    L42:
        r15 = r15 + 1;
        r14 = 9;
        goto L30
    L43:
        int r19 = 1;
    L45:
        if (r19 >= this.k) goto L58;
        SolverVariable r21 = this.n.d[r19];
        float r22 = r12.e.b(r21);
        if (r22 <= 0.0f) goto L57;
        int r110 = 0;
    L50:
        if (r110 >= 9) goto L57;
        float r111 = r21.h[r110] / r22;
        if (r111 >= r7) goto L54;
        if (r110 != r11) goto L54;
    L55:
        r10 = r19;
        r9 = r8;
        r11 = r110;
        r7 = r111;
    L56:
        r110 = r110 + 1;
    L54:
        if (r110 <= r11) goto L56;
    L57:
        r19 = r19 + 1;
    L58:
        r8 = r8 + 1;
        goto L18
    L60:
        if (r9 == (-1)) goto L62;
        androidx.constraintlayout.solver.b r23 = this.g[r9];
        r23.a.d = -1;
        r23.x(this.n.d[r10]);
        SolverVariable r24 = r23.a;
        r24.d = r9;
        r24.g(this, r23);
    L64:
        if (r6 <= (this.k / 2)) goto L15;
        r5 = true;
        goto L15
    L62:
        r5 = true;
        goto L64
    L92:
        return r6;
    L67:
        return 0;
    L11:
        r2 = r2 + 1;
        goto L4
    L12:
        r4 = false;
        goto L13
    }

    public static e x() {
        return null;
    }

    private void z() {
        int r0 = this.e * 2;
        this.e = r0;
        this.g = (androidx.constraintlayout.solver.b[]) Arrays.copyOf(this.g, r0);
        c r1 = this.n;
        r1.d = (SolverVariable[]) Arrays.copyOf(r1.d, this.e);
        int r2 = this.e;
        this.j = new boolean[r2];
        this.f = r2;
        this.m = r2;
    }

    public void A() throws Exception {
        if (this.d.isEmpty() == false) goto L7;
        n();
        return;
    L7:
        if (this.h == false) goto L9;
    L12:
        boolean r0 = false;
        int r1 = 0;
    L14:
        if (r1 >= this.l) goto L19;
        if (this.g[r1].f == false) goto L20;
        r1 = r1 + 1;
    L20:
        if (r0 == false) goto L11;
        n();
        return;
    L11:
        B(this.d);
        return;
    L19:
        r0 = true;
        goto L20
    L9:
        if (this.i == false) goto L11;
        goto L11
    }

    void B(a r2) throws Exception {
        u(r2);
        C(r2, false);
        n();
    }

    public void E() {
        int r1 = 0;
    L3:
        c r2 = this.n;
        SolverVariable[] r3 = r2.d;
        if (r1 >= r3.length) goto L9;
        SolverVariable r4 = r3[r1];
        if (r4 == null) goto L8;
        r4.d();
    L8:
        r1 = r1 + 1;
        goto L3
    L9:
        r2.c.c(this.o, this.p);
        this.p = 0;
        Arrays.fill(this.n.d, null);
        HashMap<String, SolverVariable> r5 = this.c;
        if (r5 == null) goto L12;
        r5.clear();
    L12:
        this.b = 0;
        this.d.clear();
        this.k = 1;
        int r6 = 0;
    L14:
        if (r6 >= this.l) goto L19;
        androidx.constraintlayout.solver.b r7 = this.g[r6];
        if (r7 == null) goto L18;
        r7.c = false;
    L18:
        r6 = r6 + 1;
        goto L14
    L19:
        D();
        this.l = 0;
        if (v == false) goto L22;
        a r0 = new b(this, this.n);
    L23:
        this.q = r0;
        return;
    L22:
        r0 = new androidx.constraintlayout.solver.b(this.n);
        goto L23
    }

    public void b(ConstraintWidget r17, ConstraintWidget r18, float r19, int r20) {
        ConstraintAnchor.Type r3 = ConstraintAnchor.Type.LEFT;
        SolverVariable r6 = q(r17.p(r3));
        ConstraintAnchor.Type r4 = ConstraintAnchor.Type.TOP;
        SolverVariable r8 = q(r17.p(r4));
        ConstraintAnchor.Type r5 = ConstraintAnchor.Type.RIGHT;
        SolverVariable r13 = q(r17.p(r5));
        ConstraintAnchor.Type r7 = ConstraintAnchor.Type.BOTTOM;
        SolverVariable r9 = q(r17.p(r7));
        SolverVariable r1 = q(r18.p(r3));
        SolverVariable r10 = q(r18.p(r4));
        SolverVariable r11 = q(r18.p(r5));
        SolverVariable r12 = q(r18.p(r7));
        androidx.constraintlayout.solver.b r2 = r();
        double r14 = r19;
        double r15 = r20;
        r2.q(r8, r9, r10, r12, (float) (Math.sin(r14) * r15));
        d(r2);
        androidx.constraintlayout.solver.b r16 = r();
        r16.q(r6, r13, r1, r11, (float) (Math.cos(r14) * r15));
        d(r16);
    }

    public void c(SolverVariable r12, SolverVariable r13, int r14, float r15, SolverVariable r16, SolverVariable r17, int r18, int r19) {
        androidx.constraintlayout.solver.b r10 = r();
        r10.h(r12, r13, r14, r15, r16, r17, r18);
        if (r19 == 8) goto L5;
        r10.d(this, r19);
    L5:
        d(r10);
    }

    public void d(androidx.constraintlayout.solver.b r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        boolean r1 = true;
        if ((this.l + 1) < this.m) goto L7;
    L8:
        z();
    L9:
        boolean r0 = false;
        if (r6.f == true) goto L38;
        r6.D(this);
        if (r6.isEmpty() == false) goto L14;
        return;
    L14:
        r6.r();
        if (r6.f(this) == false) goto L33;
        SolverVariable r2 = p();
        r6.a = r2;
        int r3 = this.l;
        l(r6);
        if (this.l != (r3 + 1)) goto L33;
        this.q.a(r6);
        C(this.q, true);
        if (r2.d != (-1)) goto L35;
        if (r6.a != r2) goto L26;
        SolverVariable r4 = r6.v(r2);
        if (r4 == null) goto L26;
        r6.x(r4);
    L26:
        if (r6.f == true) goto L29;
        r6.a.g(this, r6);
    L29:
        if (v == false) goto L31;
        f<androidx.constraintlayout.solver.b> r5 = this.n.a;
    L32:
        r5.b(r6);
        this.l--;
        goto L35
    L31:
        r5 = this.n.b;
    L35:
        if (r6.s() == true) goto L37;
        return;
    L37:
        r0 = r1;
    L33:
        r1 = false;
    L38:
        if (r0 == true) goto L41;
        l(r6);
        return;
    L41:
        return;
    L7:
        if ((this.k + 1) < this.f) goto L9;
        goto L8
    }

    public androidx.constraintlayout.solver.b e(SolverVariable r4, SolverVariable r5, int r6, int r7) {
        if (s == false) goto L11;
        if (r7 != 8) goto L11;
        if (r5.g == false) goto L11;
        if (r4.d != (-1)) goto L11;
        r4.e(this, r5.f + r6);
        return null;
    L11:
        androidx.constraintlayout.solver.b r0 = r();
        r0.n(r4, r5, r6);
        if (r7 == 8) goto L14;
        r0.d(this, r7);
    L14:
        d(r0);
        return r0;
    }

    public void f(SolverVariable r6, int r7) {
        if (s == true) goto L5;
    L18:
        int r0 = r6.d;
        if (r0 == (-1)) goto L27;
        androidx.constraintlayout.solver.b r1 = this.g[r0];
        if (r1.f == false) goto L24;
    L22:
        r1.b = r7;
        return;
    L24:
        if (r1.e.i() != 0) goto L26;
        r1.f = true;
        goto L22
    L26:
        androidx.constraintlayout.solver.b r2 = r();
        r2.m(r6, r7);
    L28:
        d(r2);
        return;
    L27:
        r2 = r();
        r2.i(r6, r7);
        goto L28
    L5:
        if (r6.d != (-1)) goto L18;
        float r8 = r7;
        r6.e(this, r8);
        int r3 = 0;
    L8:
        if (r3 >= (this.b + 1)) goto L17;
        SolverVariable r4 = this.n.d[r3];
        if (r4 == null) goto L16;
        if (r4.n == false) goto L16;
        if (r4.o != r6.c) goto L16;
        r4.e(this, r4.p + r8);
    L16:
        r3 = r3 + 1;
        goto L8
    }

    public void g(SolverVariable r3, SolverVariable r4, int r5, boolean r6) {
        androidx.constraintlayout.solver.b r7 = r();
        SolverVariable r0 = t();
        r0.e = 0;
        r7.o(r3, r4, r0, r5);
        d(r7);
    }

    public void h(SolverVariable r4, SolverVariable r5, int r6, int r7) {
        androidx.constraintlayout.solver.b r0 = r();
        SolverVariable r1 = t();
        r1.e = 0;
        r0.o(r4, r5, r1, r6);
        if (r7 == 8) goto L5;
        m(r0, (int) (r0.e.b(r1) * (-1.0f)), r7);
    L5:
        d(r0);
    }

    public void i(SolverVariable r3, SolverVariable r4, int r5, boolean r6) {
        androidx.constraintlayout.solver.b r7 = r();
        SolverVariable r0 = t();
        r0.e = 0;
        r7.p(r3, r4, r0, r5);
        d(r7);
    }

    public void j(SolverVariable r4, SolverVariable r5, int r6, int r7) {
        androidx.constraintlayout.solver.b r0 = r();
        SolverVariable r1 = t();
        r1.e = 0;
        r0.p(r4, r5, r1, r6);
        if (r7 == 8) goto L5;
        m(r0, (int) (r0.e.b(r1) * (-1.0f)), r7);
    L5:
        d(r0);
    }

    public void k(SolverVariable r8, SolverVariable r9, SolverVariable r10, SolverVariable r11, float r12, int r13) {
        androidx.constraintlayout.solver.b r6 = r();
        r6.k(r8, r9, r10, r11, r12);
        if (r13 == 8) goto L5;
        r6.d(this, r13);
    L5:
        d(r6);
    }

    void m(androidx.constraintlayout.solver.b r2, int r3, int r4) {
        r2.e(o(r4, null), r3);
    }

    public SolverVariable o(int r3, String r4) {
        if ((this.k + 1) < this.f) goto L5;
        z();
    L5:
        SolverVariable r5 = a(SolverVariable.Type.ERROR, r4);
        int r0 = this.b + 1;
        this.b = r0;
        this.k++;
        r5.c = r0;
        r5.e = r3;
        this.n.d[r0] = r5;
        this.d.c(r5);
        return r5;
    }

    public SolverVariable p() {
        if ((this.k + 1) < this.f) goto L5;
        z();
    L5:
        SolverVariable r0 = a(SolverVariable.Type.SLACK, null);
        int r1 = this.b + 1;
        this.b = r1;
        this.k++;
        r0.c = r1;
        this.n.d[r1] = r0;
        return r0;
    }

    public SolverVariable q(Object r4) {
        SolverVariable r0 = null;
        if (r4 != null) goto L6;
        return null;
    L6:
        if ((this.k + 1) < this.f) goto L9;
        z();
    L9:
        if ((r4 instanceof ConstraintAnchor) == false) goto L22;
        ConstraintAnchor r5 = (ConstraintAnchor) r4;
        r0 = r5.i();
        if (r0 != null) goto L13;
        r5.s(this.n);
        r0 = r5.i();
    L13:
        int r6 = r0.c;
        if (r6 != (-1)) goto L16;
    L19:
        if (r6 == (-1)) goto L21;
        r0.d();
    L21:
        int r7 = this.b + 1;
        this.b = r7;
        this.k++;
        r0.c = r7;
        r0.j = SolverVariable.Type.UNRESTRICTED;
        this.n.d[r7] = r0;
        goto L22
    L16:
        if (r6 > this.b) goto L19;
        if (this.n.d[r6] == null) goto L19;
    L22:
        return r0;
    }

    public androidx.constraintlayout.solver.b r() {
        if (v == false) goto L7;
        androidx.constraintlayout.solver.b r0 = this.n.a.a();
        if (r0 != null) goto L10;
        r0 = new b(this, this.n);
        y++;
    L11:
        SolverVariable.b();
        return r0;
    L10:
        r0.y();
        goto L11
    L7:
        r0 = this.n.b.a();
        if (r0 != null) goto L10;
        r0 = new androidx.constraintlayout.solver.b(this.n);
        x++;
        goto L11
    }

    public SolverVariable t() {
        if ((this.k + 1) < this.f) goto L5;
        z();
    L5:
        SolverVariable r0 = a(SolverVariable.Type.SLACK, null);
        int r1 = this.b + 1;
        this.b = r1;
        this.k++;
        r0.c = r1;
        this.n.d[r1] = r0;
        return r0;
    }

    public void v(e r1) {
    }

    public c w() {
        return this.n;
    }

    public int y(Object r2) {
        SolverVariable r3 = ((ConstraintAnchor) r2).i();
        if (r3 != null) goto L5;
        return 0;
    L5:
        return (int) (r3.f + 0.5f);
    }
}
