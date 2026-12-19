package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.SolverVariable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import okio.Segment;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public class d extends k {
    androidx.constraintlayout.solver.widgets.analyzer.b O0;
    public androidx.constraintlayout.solver.widgets.analyzer.e P0;
    protected androidx.constraintlayout.solver.widgets.analyzer.b.InterfaceC0031b Q0;
    private boolean R0;
    protected androidx.constraintlayout.solver.d S0;
    int T0;
    int U0;
    int V0;
    int W0;
    public int X0;
    public int Y0;
    c[] Z0;
    c[] a1;
    public boolean b1;
    public boolean c1;
    public boolean d1;
    public int e1;
    public int f1;
    private int g1;
    public boolean h1;
    private boolean i1;
    private boolean j1;
    int k1;
    private WeakReference<ConstraintAnchor> l1;
    private WeakReference<ConstraintAnchor> m1;
    private WeakReference<ConstraintAnchor> n1;
    private WeakReference<ConstraintAnchor> o1;
    public androidx.constraintlayout.solver.widgets.analyzer.b.a p1;

    static {
    }

    public d() {
        this.O0 = new androidx.constraintlayout.solver.widgets.analyzer.b(this);
        this.P0 = new androidx.constraintlayout.solver.widgets.analyzer.e(this);
        this.Q0 = null;
        this.R0 = false;
        this.S0 = new androidx.constraintlayout.solver.d();
        this.X0 = 0;
        this.Y0 = 0;
        this.Z0 = new c[4];
        this.a1 = new c[4];
        this.b1 = false;
        this.c1 = false;
        this.d1 = false;
        this.e1 = 0;
        this.f1 = 0;
        this.g1 = 257;
        this.h1 = false;
        this.i1 = false;
        this.j1 = false;
        this.k1 = 0;
        this.l1 = null;
        this.m1 = null;
        this.n1 = null;
        this.o1 = null;
        this.p1 = new androidx.constraintlayout.solver.widgets.analyzer.b.a();
    }

    public static boolean G1(ConstraintWidget r7, androidx.constraintlayout.solver.widgets.analyzer.b.InterfaceC0031b r8, androidx.constraintlayout.solver.widgets.analyzer.b.a r9, int r10) {
        if (r8 != null) goto L5;
        return false;
    L5:
        r9.a = r7.B();
        r9.b = r7.R();
        r9.c = r7.U();
        r9.d = r7.y();
        r9.i = false;
        r9.j = r10;
        ConstraintWidget.DimensionBehaviour r11 = r9.a;
        ConstraintWidget.DimensionBehaviour r1 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        if (r11 != r1) goto L8;
        boolean r12 = true;
    L10:
        if (r9.b != r1) goto L12;
        boolean r2 = true;
    L14:
        if (r12 == true) goto L16;
    L18:
        boolean r4 = false;
    L19:
        if (r2 == true) goto L21;
    L23:
        boolean r3 = false;
    L24:
        if (r12 == true) goto L26;
    L36:
        if (r2 == false) goto L49;
        if (r7.Y(1) == false) goto L49;
        if (r7.q != 0) goto L49;
        if (r3 == true) goto L49;
        r9.b = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (r12 == true) goto L45;
    L47:
        r2 = false;
        goto L49
    L45:
        if (r7.p != 0) goto L47;
        r9.b = ConstraintWidget.DimensionBehaviour.FIXED;
    L49:
        if (r7.h0() == false) goto L52;
        r9.a = ConstraintWidget.DimensionBehaviour.FIXED;
        r12 = false;
    L52:
        if (r7.i0() == false) goto L55;
        r9.b = ConstraintWidget.DimensionBehaviour.FIXED;
        r2 = false;
    L55:
        if (r4 == true) goto L57;
    L71:
        if (r3 == true) goto L73;
    L87:
        r8.b(r7, r9);
        r7.Y0(r9.e);
        r7.z0(r9.f);
        r7.y0(r9.h);
        r7.o0(r9.g);
        r9.j = androidx.constraintlayout.solver.widgets.analyzer.b.a.k;
        return r9.i;
    L73:
        if (r7.r[1] != 4) goto L75;
        r9.b = ConstraintWidget.DimensionBehaviour.FIXED;
        goto L87
    L75:
        if (r12 == true) goto L87;
        ConstraintWidget.DimensionBehaviour r13 = r9.a;
        ConstraintWidget.DimensionBehaviour r0 = ConstraintWidget.DimensionBehaviour.FIXED;
        if (r13 != r0) goto L79;
        int r14 = r9.c;
    L80:
        r9.b = r0;
        int r5 = r7.Z;
        if (r5 == 0) goto L85;
        if (r5 == (-1)) goto L85;
        float r15 = r14 * r7.w();
    L86:
        r9.d = (int) r15;
    L85:
        r15 = r14 / r7.w();
        goto L86
    L79:
        r9.b = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        r8.b(r7, r9);
        r14 = r9.e;
        goto L80
    L57:
        if (r7.r[0] != 4) goto L59;
        r9.a = ConstraintWidget.DimensionBehaviour.FIXED;
        goto L71
    L59:
        if (r2 == true) goto L71;
        ConstraintWidget.DimensionBehaviour r6 = r9.b;
        ConstraintWidget.DimensionBehaviour r16 = ConstraintWidget.DimensionBehaviour.FIXED;
        if (r6 != r16) goto L63;
        int r17 = r9.d;
    L64:
        r9.a = r16;
        int r18 = r7.Z;
        if (r18 == 0) goto L69;
        if (r18 == (-1)) goto L69;
        float r19 = r7.w() / r17;
    L70:
        r9.c = (int) r19;
    L69:
        r19 = r7.w() * r17;
        goto L70
    L63:
        r9.a = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        r8.b(r7, r9);
        r17 = r9.f;
        goto L64
    L26:
        if (r7.Y(0) == false) goto L36;
        if (r7.p != 0) goto L36;
        if (r4 == true) goto L36;
        r9.a = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (r2 == true) goto L33;
    L35:
        r12 = false;
        goto L36
    L33:
        if (r7.q != 0) goto L35;
        r9.a = ConstraintWidget.DimensionBehaviour.FIXED;
        goto L35
    L21:
        if (r7.Y <= 0.0f) goto L23;
        r3 = true;
        goto L24
    L16:
        if (r7.Y <= 0.0f) goto L18;
        r4 = true;
        goto L19
    L12:
        r2 = false;
        goto L14
    L8:
        r12 = false;
        goto L10
    }

    private void I1() {
        this.X0 = 0;
        this.Y0 = 0;
    }

    private void k1(ConstraintWidget r6) {
        int r0 = this.X0 + 1;
        c[] r1 = this.a1;
        if (r0 < r1.length) goto L5;
        this.a1 = (c[]) Arrays.copyOf(r1, r1.length * 2);
    L5:
        this.a1[this.X0] = new c(r6, 0, D1());
        this.X0++;
    }

    private void n1(ConstraintAnchor r4, SolverVariable r5) {
        SolverVariable r6 = this.S0.q(r4);
        this.S0.h(r5, r6, 0, 5);
    }

    private void o1(ConstraintAnchor r4, SolverVariable r5) {
        SolverVariable r6 = this.S0.q(r4);
        this.S0.h(r6, r5, 0, 5);
    }

    private void p1(ConstraintWidget r6) {
        int r0 = this.Y0 + 1;
        c[] r2 = this.Z0;
        if (r0 < r2.length) goto L5;
        this.Z0 = (c[]) Arrays.copyOf(r2, r2.length * 2);
    L5:
        this.Z0[this.Y0] = new c(r6, 1, D1());
        this.Y0++;
    }

    public void A1() {
        this.P0.j();
    }

    public void B1() {
        this.P0.k();
    }

    public boolean C1() {
        return this.j1;
    }

    public boolean D1() {
        return this.R0;
    }

    public boolean E1() {
        return this.i1;
    }

    public long F1(int r13, int r14, int r15, int r16, int r17, int r18, int r19, int r20, int r21) {
        this.T0 = r20;
        this.U0 = r21;
        return this.O0.d(this, r13, r20, r21, r14, r15, r16, r17, r18, r19);
    }

    public boolean H1(int r2) {
        if ((this.g1 & r2) != r2) goto L5;
        return true;
    L5:
        return false;
    }

    public void J1(androidx.constraintlayout.solver.widgets.analyzer.b.InterfaceC0031b r2) {
        this.Q0 = r2;
        this.P0.n(r2);
    }

    public void K1(int r1) {
        this.g1 = r1;
        androidx.constraintlayout.solver.d.r = H1(512);
    }

    public void L1(boolean r1) {
        this.R0 = r1;
    }

    public void M1(androidx.constraintlayout.solver.d r4, boolean[] r5) {
        int r1 = 0;
        r5[2] = false;
        boolean r6 = H1(64);
        d1(r4, r6);
        int r0 = this.N0.size();
    L3:
        if (r1 >= r0) goto L5;
        this.N0.get(r1).d1(r4, r6);
        r1 = r1 + 1;
        goto L3
    }

    public void N1() {
        this.O0.e(this);
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public void c1(boolean r4, boolean r5) {
        super.c1(r4, r5);
        int r0 = this.N0.size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        this.N0.get(r1).c1(r4, r5);
        r1 = r1 + 1;
        goto L3
    }

    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [boolean] */
    @Override // androidx.constraintlayout.solver.widgets.k
    public void f1() {
        this.a0 = 0;
        this.b0 = 0;
        this.i1 = false;
        this.j1 = false;
        int r3 = this.N0.size();
        int r0 = Math.max(0, U());
        int r4 = Math.max(0, y());
        ConstraintWidget.DimensionBehaviour[] r5 = this.U;
        ConstraintWidget.DimensionBehaviour r7 = r5[1];
        ConstraintWidget.DimensionBehaviour r6 = r5[0];
        if (i.b(this.g1, 1) == false) goto L29;
        androidx.constraintlayout.solver.widgets.analyzer.g.h(this, w1());
        int r8 = 0;
    L5:
        if (r8 >= r3) goto L29;
        ConstraintWidget r9 = this.N0.get(r8);
        if (r9.g0() == false) goto L27;
        if ((r9 instanceof f) == true) goto L27;
        if ((r9 instanceof a) == true) goto L27;
        if ((r9 instanceof j) == true) goto L27;
        if (r9.f0() == true) goto L27;
        ConstraintWidget.DimensionBehaviour r10 = r9.v(0);
        ConstraintWidget.DimensionBehaviour r11 = r9.v(1);
        ConstraintWidget.DimensionBehaviour r12 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        if (r10 == r12) goto L19;
    L24:
        boolean r13 = false;
    L25:
        if (r13 == true) goto L27;
        G1(r9, this.Q0, new androidx.constraintlayout.solver.widgets.analyzer.b.a(), androidx.constraintlayout.solver.widgets.analyzer.b.a.k);
        goto L27
    L19:
        if (r9.p == 1) goto L24;
        if (r11 != r12) goto L24;
        if (r9.q == 1) goto L24;
        r13 = true;
    L27:
        r8 = r8 + 1;
    L29:
        if (r3 <= 2) goto L50;
        ConstraintWidget.DimensionBehaviour r14 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (r6 == r14) goto L34;
        if (r7 != r14) goto L50;
    L34:
        if (i.b(this.g1, Segment.SHARE_MINIMUM) == false) goto L50;
        if (androidx.constraintlayout.solver.widgets.analyzer.h.c(this, w1()) == false) goto L50;
        if (r6 == r14) goto L39;
    L43:
        if (r7 == r14) goto L45;
    L49:
        int r15 = r4;
        int r16 = r0;
        boolean r1 = true;
    L52:
        if (H1(64) == false) goto L54;
    L57:
        boolean r17 = true;
    L58:
        androidx.constraintlayout.solver.d r18 = this.S0;
        r18.h = false;
        r18.i = false;
        if (this.g1 == 0) goto L62;
        if (r17 == false) goto L62;
        r18.i = true;
    L62:
        ArrayList<ConstraintWidget> r19 = this.N0;
        ConstraintWidget.DimensionBehaviour r110 = B();
        ConstraintWidget.DimensionBehaviour r111 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (r110 != r111) goto L65;
    L68:
        boolean r112 = true;
    L69:
        I1();
        int r113 = 0;
    L70:
        if (r113 >= r3) goto L75;
        ConstraintWidget r114 = this.N0.get(r113);
        if ((r114 instanceof k) == false) goto L74;
        ((k) r114).f1();
    L74:
        r113 = r113 + 1;
        goto L70
    L75:
        boolean r115 = H1(64);
        boolean r116 = r1;
        int r2 = 0;
        boolean r117 = true;
    L76:
        if (r117 == false) goto L153;
        int r118 = r2 + 1;
        this.S0.E();     // Catch: Exception -> L104
        I1();     // Catch: Exception -> L104
        n(this.S0);     // Catch: Exception -> L104
        int r20 = 0;
    L79:
        if (r20 >= r3) goto L81;
        this.N0.get(r20).n(this.S0);     // Catch: Exception -> L104
        r20 = r20 + 1;     // Catch: Exception -> L104
        goto L79
    L81:
        r117 = j1(this.S0);     // Catch: Exception -> L104
        WeakReference<ConstraintAnchor> r21 = this.l1;     // Catch: Exception -> L104
        if (r21 != null) goto L84;
    L86:
        WeakReference<ConstraintAnchor> r22 = this.n1;     // Catch: Exception -> L104
        if (r22 != null) goto L89;
    L91:
        WeakReference<ConstraintAnchor> r23 = this.m1;     // Catch: Exception -> L104
        if (r23 != null) goto L94;
    L96:
        WeakReference<ConstraintAnchor> r24 = this.o1;     // Catch: Exception -> L104
        if (r24 != null) goto L99;
    L101:
        if (r117 == false) goto L106;
        this.S0.A();     // Catch: Exception -> L104
    L106:
        androidx.constraintlayout.solver.d r25 = this.S0;
        if (r117 == false) goto L109;
        M1(r25, i.a);
    L112:
        if (r112 == true) goto L114;
    L130:
        boolean r26 = false;
    L131:
        int r27 = Math.max(this.h0, U());
        if (r27 <= U()) goto L134;
        Y0(r27);
        this.U[0] = ConstraintWidget.DimensionBehaviour.FIXED;
        r26 = true;
        r116 = true;
    L134:
        int r28 = Math.max(this.i0, y());
        if (r28 <= y()) goto L137;
        z0(r28);
        ?? r29 = 1;
        this.U[1] = ConstraintWidget.DimensionBehaviour.FIXED;
        r26 = true;
        boolean r30 = true;
    L138:
        if (r30 == true) goto L151;
        ConstraintWidget.DimensionBehaviour r31 = this.U[0];
        ConstraintWidget.DimensionBehaviour r119 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (r31 != r119) goto L146;
        if (r16 <= 0) goto L146;
        if (U() <= r16) goto L146;
        this.i1 = r29;
        this.U[0] = ConstraintWidget.DimensionBehaviour.FIXED;
        Y0(r16);
        r26 = true;
        r30 = true;
    L146:
        if (this.U[r29] != r119) goto L151;
        if (r15 <= 0) goto L151;
        if (y() <= r15) goto L151;
        this.j1 = r29;
        this.U[r29] = ConstraintWidget.DimensionBehaviour.FIXED;
        z0(r15);
        r116 = true;
        r117 = true;
    L152:
        r2 = r118;
    L151:
        r117 = r26;
        r116 = r30;
        goto L152
    L137:
        r29 = 1;
        r30 = r116;
        goto L138
    L114:
        if (r118 >= 8) goto L130;
        if (i.a[2] == false) goto L130;
        int r32 = 0;
        int r33 = 0;
        int r34 = 0;
    L118:
        if (r32 >= r3) goto L120;
        ConstraintWidget r120 = this.N0.get(r32);
        r33 = Math.max(r33, r120.a0 + r120.U());
        r34 = Math.max(r34, r120.b0 + r120.y());
        r32 = r32 + 1;
        goto L118
    L120:
        int r35 = Math.max(this.h0, r33);
        int r36 = Math.max(this.i0, r34);
        ConstraintWidget.DimensionBehaviour r37 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (r6 == r37) goto L123;
    L125:
        r26 = false;
    L126:
        if (r7 != r37) goto L131;
        if (y() >= r36) goto L131;
        z0(r36);
        this.U[1] = r37;
        r26 = true;
        r116 = true;
        goto L131
    L123:
        if (U() >= r35) goto L125;
        Y0(r35);
        this.U[0] = r37;
        r26 = true;
        r116 = true;
        goto L126
    L109:
        d1(r25, r115);
        int r38 = 0;
    L110:
        if (r38 >= r3) goto L112;
        this.N0.get(r38).d1(this.S0, r115);
        r38 = r38 + 1;
        goto L110
    L99:
        if (r24.get() == null) goto L101;
        n1(this.o1.get(), this.S0.q(this.L));     // Catch: Exception -> L104
        this.o1 = null;     // Catch: Exception -> L104
        goto L101
    L94:
        if (r23.get() == null) goto L96;
        o1(this.m1.get(), this.S0.q(this.f808J));     // Catch: Exception -> L104
        this.m1 = null;     // Catch: Exception -> L104
        goto L96
    L89:
        if (r22.get() == null) goto L91;
        n1(this.n1.get(), this.S0.q(this.M));     // Catch: Exception -> L104
        this.n1 = null;     // Catch: Exception -> L104
        goto L91
    L84:
        if (r21.get() == null) goto L86;
        o1(this.l1.get(), this.S0.q(this.K));     // Catch: Exception -> L104
        this.l1 = null;     // Catch: Exception -> L104
    L104:
        e = move-exception;
        e.printStackTrace();
        System.out.println("EXCEPTION : " + e);
        goto L106
    L153:
        this.N0 = r19;
        if (r116 == false) goto L156;
        ConstraintWidget.DimensionBehaviour[] r39 = this.U;
        r39[0] = r6;
        r39[1] = r7;
    L156:
        n0(this.S0.w());
        return;
    L65:
        if (R() == r111) goto L68;
        r112 = false;
        goto L69
    L54:
        if (H1(TJ.FLAG_FORCESSE3) == true) goto L57;
        r17 = false;
        goto L58
    L45:
        if (r4 >= y()) goto L48;
        if (r4 <= 0) goto L48;
        z0(r4);
        this.j1 = true;
    L48:
        r4 = y();
        goto L49
    L39:
        if (r0 >= U()) goto L42;
        if (r0 <= 0) goto L42;
        Y0(r0);
        this.i1 = true;
    L42:
        r0 = U();
    L50:
        r15 = r4;
        r16 = r0;
        r1 = false;
        goto L52
    }

    void i1(ConstraintWidget r2, int r3) {
        if (r3 != 0) goto L5;
        k1(r2);
        return;
    L5:
        if (r3 != 1) goto L9;
        p1(r2);
        return;
    }

    public boolean j1(androidx.constraintlayout.solver.d r13) {
        boolean r0 = H1(64);
        g(r13, r0);
        int r1 = this.N0.size();
        int r3 = 0;
        boolean r4 = false;
    L4:
        if (r3 >= r1) goto L9;
        ConstraintWidget r6 = this.N0.get(r3);
        r6.G0(0, false);
        r6.G0(1, false);
        if ((r6 instanceof a) == false) goto L8;
        r4 = true;
    L8:
        r3 = r3 + 1;
        goto L4
    L9:
        if (r4 == false) goto L16;
        int r5 = 0;
    L11:
        if (r5 >= r1) goto L16;
        ConstraintWidget r7 = this.N0.get(r5);
        if ((r7 instanceof a) == false) goto L15;
        ((a) r7).l1();
    L15:
        r5 = r5 + 1;
    L16:
        int r8 = 0;
    L17:
        if (r8 >= r1) goto L23;
        ConstraintWidget r9 = this.N0.get(r8);
        if (r9.f() == false) goto L21;
        r9.g(r13, r0);
    L21:
        r8 = r8 + 1;
        goto L17
    L23:
        if (androidx.constraintlayout.solver.d.r == false) goto L38;
        HashSet<ConstraintWidget> r10 = new HashSet();
        int r11 = 0;
    L25:
        if (r11 >= r1) goto L31;
        ConstraintWidget r12 = this.N0.get(r11);
        if (r12.f() == true) goto L29;
        r10.add(r12);
    L29:
        r11 = r11 + 1;
        goto L25
    L31:
        if (B() != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) goto L33;
        int r14 = 0;
    L34:
        e(this, r13, r10, r14, false);
        Iterator<ConstraintWidget> r2 = r10.iterator();
    L36:
        if (r2.hasNext() == false) goto L57;
        ConstraintWidget r15 = r2.next();
        i.a(this, r13, r15);
        r15.g(r13, r0);
    L57:
        if (this.X0 <= 0) goto L60;
        b.b(this, r13, null, 0);
    L60:
        if (this.Y0 <= 0) goto L62;
        b.b(this, r13, null, 1);
    L62:
        return true;
    L33:
        r14 = 1;
        goto L34
    L38:
        int r16 = 0;
    L39:
        if (r16 >= r1) goto L57;
        ConstraintWidget r17 = this.N0.get(r16);
        if ((r17 instanceof d) == false) goto L52;
        ConstraintWidget.DimensionBehaviour[] r18 = r17.U;
        ConstraintWidget.DimensionBehaviour r19 = r18[0];
        ConstraintWidget.DimensionBehaviour r20 = r18[1];
        ConstraintWidget.DimensionBehaviour r21 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (r19 != r21) goto L45;
        r17.D0(ConstraintWidget.DimensionBehaviour.FIXED);
    L45:
        if (r20 != r21) goto L47;
        r17.U0(ConstraintWidget.DimensionBehaviour.FIXED);
    L47:
        r17.g(r13, r0);
        if (r19 != r21) goto L50;
        r17.D0(r19);
    L50:
        if (r20 != r21) goto L55;
        r17.U0(r20);
    L55:
        r16 = r16 + 1;
        goto L39
    L52:
        i.a(this, r13, r17);
        if (r17.f() == true) goto L55;
        r17.g(r13, r0);
        goto L55
    }

    @Override // androidx.constraintlayout.solver.widgets.k, androidx.constraintlayout.solver.widgets.ConstraintWidget
    public void k0() {
        this.S0.E();
        this.T0 = 0;
        this.V0 = 0;
        this.U0 = 0;
        this.W0 = 0;
        this.h1 = false;
        super.k0();
    }

    public void l1(ConstraintAnchor r3) {
        WeakReference<ConstraintAnchor> r0 = this.o1;
        if (r0 != null) goto L5;
    L8:
        this.o1 = new WeakReference(r3);
        return;
    L5:
        if (r0.get() == null) goto L8;
        if (r3.e() > this.o1.get().e()) goto L8;
    }

    public void m1(ConstraintAnchor r3) {
        WeakReference<ConstraintAnchor> r0 = this.m1;
        if (r0 != null) goto L5;
    L8:
        this.m1 = new WeakReference(r3);
        return;
    L5:
        if (r0.get() == null) goto L8;
        if (r3.e() > this.m1.get().e()) goto L8;
    }

    void q1(ConstraintAnchor r3) {
        WeakReference<ConstraintAnchor> r0 = this.n1;
        if (r0 != null) goto L5;
    L8:
        this.n1 = new WeakReference(r3);
        return;
    L5:
        if (r0.get() == null) goto L8;
        if (r3.e() > this.n1.get().e()) goto L8;
    }

    void r1(ConstraintAnchor r3) {
        WeakReference<ConstraintAnchor> r0 = this.l1;
        if (r0 != null) goto L5;
    L8:
        this.l1 = new WeakReference(r3);
        return;
    L5:
        if (r0.get() == null) goto L8;
        if (r3.e() > this.l1.get().e()) goto L8;
    }

    public boolean s1(boolean r2) {
        return this.P0.f(r2);
    }

    public boolean t1(boolean r2) {
        return this.P0.g(r2);
    }

    public boolean u1(boolean r2, int r3) {
        return this.P0.h(r2, r3);
    }

    public void v1(androidx.constraintlayout.solver.e r2) {
        this.S0.v(r2);
    }

    public androidx.constraintlayout.solver.widgets.analyzer.b.InterfaceC0031b w1() {
        return this.Q0;
    }

    public int x1() {
        return this.g1;
    }

    public androidx.constraintlayout.solver.d y1() {
        return this.S0;
    }

    public boolean z1() {
        return false;
    }
}
