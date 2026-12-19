package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class g {
    private static b.a a;

    static {
        a = new b.a();
    }

    private static boolean a(ConstraintWidget r7) {
        ConstraintWidget.DimensionBehaviour r0 = r7.B();
        ConstraintWidget.DimensionBehaviour r1 = r7.R();
        if (r7.L() == null) goto L5;
        androidx.constraintlayout.solver.widgets.d r2 = (androidx.constraintlayout.solver.widgets.d) r7.L();
    L6:
        if (r2 == null) goto L8;
        r2.B();
        ConstraintWidget.DimensionBehaviour r4 = ConstraintWidget.DimensionBehaviour.FIXED;
    L8:
        if (r2 == null) goto L10;
        r2.R();
        ConstraintWidget.DimensionBehaviour r3 = ConstraintWidget.DimensionBehaviour.FIXED;
    L10:
        ConstraintWidget.DimensionBehaviour r5 = ConstraintWidget.DimensionBehaviour.FIXED;
        if (r0 != r5) goto L13;
    L26:
        boolean r6 = true;
    L27:
        if (r1 != r5) goto L29;
    L42:
        boolean r8 = true;
    L44:
        if (r7.Y <= 0.0f) goto L48;
        if (r6 == true) goto L47;
        if (r8 == false) goto L48;
    L47:
        return true;
    L48:
        if (r6 == false) goto L52;
        if (r8 == false) goto L53;
        return true;
    L53:
        return false;
    L52:
        return false;
    L29:
        if (r1 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) goto L42;
        if (r1 != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) goto L39;
        if (r7.q != 0) goto L39;
        if (r7.Y != 0.0f) goto L39;
        if (r7.Y(1) == true) goto L42;
    L39:
        if (r7.i0() == true) goto L42;
        r8 = false;
        goto L44
    L13:
        if (r0 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) goto L26;
        if (r0 != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) goto L23;
        if (r7.p != 0) goto L23;
        if (r7.Y != 0.0f) goto L23;
        if (r7.Y(0) == true) goto L26;
    L23:
        if (r7.h0() == true) goto L26;
        r6 = false;
        goto L27
    L5:
        r2 = null;
        goto L6
    }

    private static void b(ConstraintWidget r13, b.InterfaceC0031b r14, boolean r15) {
        if ((r13 instanceof androidx.constraintlayout.solver.widgets.d) == false) goto L5;
    L9:
        ConstraintAnchor r0 = r13.p(ConstraintAnchor.Type.LEFT);
        ConstraintAnchor r1 = r13.p(ConstraintAnchor.Type.RIGHT);
        int r2 = r0.e();
        int r3 = r1.e();
        if (r0.d() == null) goto L81;
        if (r0.n() == false) goto L81;
        Iterator<ConstraintAnchor> r4 = r0.d().iterator();
    L15:
        if (r4.hasNext() == false) goto L81;
        ConstraintAnchor r5 = r4.next();
        ConstraintWidget r9 = r5.d;
        boolean r10 = a(r9);
        if (r9.g0() == false) goto L20;
        if (r10 == false) goto L20;
        androidx.constraintlayout.solver.widgets.d.G1(r9, r14, new b.a(), b.a.k);
    L20:
        ConstraintWidget.DimensionBehaviour r11 = r9.B();
        ConstraintWidget.DimensionBehaviour r12 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        if (r11 != r12) goto L59;
        if (r10 == true) goto L59;
        if (r9.B() != r12) goto L15;
        if (r9.t < 0) goto L15;
        if (r9.s < 0) goto L15;
        if (r9.T() == 8) goto L37;
        if (r9.p != 0) goto L15;
        if (r9.w() != 0.0f) goto L15;
    L37:
        if (r9.c0() == true) goto L15;
        if (r9.f0() == true) goto L15;
        if (r5 != r9.f808J) goto L47;
        ConstraintAnchor r16 = r9.L.f;
        if (r16 == null) goto L47;
        if (r16.n() == false) goto L47;
    L52:
        boolean r6 = true;
    L54:
        if (r6 == false) goto L15;
        if (r9.c0() == true) goto L15;
        e(r13, r14, r9, r15);
    L47:
        if (r5 != r9.L) goto L53;
        ConstraintAnchor r7 = r9.f808J.f;
        if (r7 == null) goto L53;
        if (r7.n() == true) goto L52;
    L53:
        r6 = false;
    L59:
        if (r9.g0() == true) goto L15;
        ConstraintAnchor r17 = r9.f808J;
        if (r5 == r17) goto L64;
    L67:
        ConstraintAnchor r18 = r9.L;
        if (r5 != r18) goto L72;
        if (r17.f != null) goto L72;
        int r8 = r2 - r18.f();
        r9.t0(r8 - r9.U(), r8);
    L66:
        b(r9, r14, r15);
    L72:
        if (r5 != r17) goto L15;
        ConstraintAnchor r19 = r18.f;
        if (r19 == null) goto L15;
        if (r19.n() == false) goto L15;
        if (r9.c0() == true) goto L15;
        d(r14, r9, r15);
        goto L15
    L64:
        if (r9.L.f != null) goto L67;
        int r20 = r17.f() + r2;
        r9.t0(r20, r9.U() + r20);
    L81:
        if ((r13 instanceof androidx.constraintlayout.solver.widgets.f) == false) goto L84;
        return;
    L84:
        if (r1.d() != null) goto L86;
        return;
    L86:
        if (r1.n() == false) goto L229;
        Iterator<ConstraintAnchor> r21 = r1.d().iterator();
    L89:
        if (r21.hasNext() == false) goto L230;
        ConstraintAnchor r22 = r21.next();
        ConstraintWidget r23 = r22.d;
        boolean r24 = a(r23);
        if (r23.g0() == false) goto L95;
        if (r24 == false) goto L95;
        androidx.constraintlayout.solver.widgets.d.G1(r23, r14, new b.a(), b.a.k);
    L95:
        if (r22 != r23.f808J) goto L101;
        ConstraintAnchor r25 = r23.L.f;
        if (r25 == null) goto L101;
        if (r25.n() == false) goto L101;
    L106:
        boolean r26 = true;
    L108:
        ConstraintWidget.DimensionBehaviour r110 = r23.B();
        ConstraintWidget.DimensionBehaviour r111 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        if (r110 != r111) goto L133;
        if (r24 == true) goto L133;
        if (r23.B() != r111) goto L89;
        if (r23.t < 0) goto L89;
        if (r23.s < 0) goto L89;
        if (r23.T() == 8) goto L125;
        if (r23.p != 0) goto L89;
        if (r23.w() != 0.0f) goto L89;
    L125:
        if (r23.c0() == true) goto L89;
        if (r23.f0() == true) goto L89;
        if (r26 == false) goto L89;
        if (r23.c0() == true) goto L89;
        e(r13, r14, r23, r15);
    L133:
        if (r23.g0() == true) goto L89;
        ConstraintAnchor r27 = r23.f808J;
        if (r22 == r27) goto L138;
    L141:
        ConstraintAnchor r112 = r23.L;
        if (r22 != r112) goto L146;
        if (r27.f != null) goto L146;
        int r28 = r3 - r112.f();
        r23.t0(r28 - r23.U(), r28);
    L140:
        b(r23, r14, r15);
    L146:
        if (r26 == false) goto L89;
        if (r23.c0() == true) goto L89;
        d(r14, r23, r15);
        goto L89
    L138:
        if (r23.L.f != null) goto L141;
        int r29 = r27.f() + r3;
        r23.t0(r29, r23.U() + r29);
    L101:
        if (r22 != r23.L) goto L107;
        ConstraintAnchor r30 = r23.f808J.f;
        if (r30 == null) goto L107;
        if (r30.n() == true) goto L106;
    L107:
        r26 = false;
        goto L108
    L230:
        return;
    L229:
        return;
    L5:
        if (r13.g0() == false) goto L9;
        if (a(r13) == false) goto L9;
        androidx.constraintlayout.solver.widgets.d.G1(r13, r14, new b.a(), b.a.k);
        goto L9
    }

    private static void c(androidx.constraintlayout.solver.widgets.a r1, b.InterfaceC0031b r2, int r3, boolean r4) {
        if (r1.g1() == false) goto L8;
        if (r3 != 0) goto L6;
        b(r1, r2, r4);
        return;
    L6:
        i(r1, r2);
        return;
    }

    private static void d(b.InterfaceC0031b r6, ConstraintWidget r7, boolean r8) {
        float r0 = r7.z();
        int r1 = r7.f808J.f.e();
        int r2 = r7.L.f.e();
        int r3 = r7.f808J.f() + r1;
        int r4 = r2 - r7.L.f();
        if (r1 != r2) goto L5;
        r0 = 0.5f;
    L6:
        int r5 = r7.U();
        int r9 = (r2 - r1) - r5;
        if (r1 <= r2) goto L9;
        r9 = (r1 - r2) - r5;
    L9:
        int r10 = ((int) ((r0 * r9) + 0.5f)) + r1;
        int r11 = r10 + r5;
        if (r1 <= r2) goto L12;
        r11 = r10 - r5;
    L12:
        r7.t0(r10, r11);
        b(r7, r6, r8);
        return;
    L5:
        r1 = r3;
        r2 = r4;
        goto L6
    }

    private static void e(ConstraintWidget r7, b.InterfaceC0031b r8, ConstraintWidget r9, boolean r10) {
        float r0 = r9.z();
        int r1 = r9.f808J.f.e() + r9.f808J.f();
        int r2 = r9.L.f.e() - r9.L.f();
        if (r2 < r1) goto L20;
        int r3 = r9.U();
        if (r9.T() == 8) goto L18;
        int r4 = r9.p;
        if (r4 == 2) goto L9;
        if (r4 != 0) goto L15;
        r3 = r2 - r1;
    L15:
        r3 = Math.max(r9.s, r3);
        int r11 = r9.t;
        if (r11 <= 0) goto L18;
        r3 = Math.min(r11, r3);
        goto L18
    L9:
        if ((r7 instanceof androidx.constraintlayout.solver.widgets.d) == true) goto L12;
        r7 = r7.L();
    L12:
        r3 = (int) ((r9.z() * 0.5f) * r7.U());
    L18:
        int r5 = r1 + ((int) ((r0 * ((r2 - r1) - r3)) + 0.5f));
        r9.t0(r5, r3 + r5);
        b(r9, r8, r10);
        return;
    }

    private static void f(b.InterfaceC0031b r6, ConstraintWidget r7) {
        float r0 = r7.P();
        int r1 = r7.K.f.e();
        int r2 = r7.M.f.e();
        int r3 = r7.K.f() + r1;
        int r4 = r2 - r7.M.f();
        if (r1 != r2) goto L5;
        r0 = 0.5f;
    L6:
        int r5 = r7.y();
        int r8 = (r2 - r1) - r5;
        if (r1 <= r2) goto L9;
        r8 = (r1 - r2) - r5;
    L9:
        int r9 = (int) ((r0 * r8) + 0.5f);
        int r10 = r1 + r9;
        int r11 = r10 + r5;
        if (r1 <= r2) goto L12;
        r10 = r1 - r9;
        r11 = r10 - r5;
    L12:
        r7.w0(r10, r11);
        i(r7, r6);
        return;
    L5:
        r1 = r3;
        r2 = r4;
        goto L6
    }

    private static void g(ConstraintWidget r7, b.InterfaceC0031b r8, ConstraintWidget r9) {
        float r0 = r9.P();
        int r1 = r9.K.f.e() + r9.K.f();
        int r2 = r9.M.f.e() - r9.M.f();
        if (r2 < r1) goto L20;
        int r3 = r9.y();
        if (r9.T() == 8) goto L18;
        int r4 = r9.q;
        if (r4 == 2) goto L9;
        if (r4 != 0) goto L15;
        r3 = r2 - r1;
    L15:
        r3 = Math.max(r9.v, r3);
        int r10 = r9.w;
        if (r10 <= 0) goto L18;
        r3 = Math.min(r10, r3);
        goto L18
    L9:
        if ((r7 instanceof androidx.constraintlayout.solver.widgets.d) == true) goto L12;
        r7 = r7.L();
    L12:
        r3 = (int) ((r0 * 0.5f) * r7.y());
    L18:
        int r5 = r1 + ((int) ((r0 * ((r2 - r1) - r3)) + 0.5f));
        r9.w0(r5, r3 + r5);
        i(r9, r8);
        return;
    }

    public static void h(androidx.constraintlayout.solver.widgets.d r13, b.InterfaceC0031b r14) {
        ConstraintWidget.DimensionBehaviour r0 = r13.B();
        ConstraintWidget.DimensionBehaviour r1 = r13.R();
        r13.m0();
        ArrayList<ConstraintWidget> r2 = r13.e1();
        int r3 = r2.size();
        int r4 = 0;
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L5;
        r2.get(r5).m0();
        r5 = r5 + 1;
        goto L3
    L5:
        boolean r6 = r13.D1();
        if (r0 != ConstraintWidget.DimensionBehaviour.FIXED) goto L8;
        r13.t0(0, r13.U());
    L9:
        int r7 = 0;
        boolean r8 = false;
        boolean r9 = false;
    L11:
        if (r7 >= r3) goto L35;
        ConstraintWidget r11 = r2.get(r7);
        if ((r11 instanceof androidx.constraintlayout.solver.widgets.f) == false) goto L30;
        androidx.constraintlayout.solver.widgets.f r12 = (androidx.constraintlayout.solver.widgets.f) r11;
        if (r12.f1() != 1) goto L34;
        if (r12.g1() == (-1)) goto L21;
        int r10 = r12.g1();
    L19:
        r12.j1(r10);
    L28:
        r8 = true;
        goto L34
    L21:
        if (r12.h1() == (-1)) goto L26;
        if (r13.h0() == false) goto L26;
        r10 = r13.U() - r12.h1();
    L26:
        if (r13.h0() == false) goto L28;
        r10 = (int) ((r12.i1() * r13.U()) + 0.5f);
    L34:
        r7 = r7 + 1;
        goto L11
    L30:
        if ((r11 instanceof androidx.constraintlayout.solver.widgets.a) == false) goto L34;
        if (((androidx.constraintlayout.solver.widgets.a) r11).k1() != 0) goto L34;
        r9 = true;
        goto L34
    L35:
        if (r8 == false) goto L44;
        int r15 = 0;
    L37:
        if (r15 >= r3) goto L44;
        ConstraintWidget r16 = r2.get(r15);
        if ((r16 instanceof androidx.constraintlayout.solver.widgets.f) == false) goto L43;
        androidx.constraintlayout.solver.widgets.f r17 = (androidx.constraintlayout.solver.widgets.f) r16;
        if (r17.f1() != 1) goto L43;
        b(r17, r14, r6);
    L43:
        r15 = r15 + 1;
    L44:
        b(r13, r14, r6);
        if (r9 == false) goto L55;
        int r18 = 0;
    L47:
        if (r18 >= r3) goto L55;
        ConstraintWidget r19 = r2.get(r18);
        if ((r19 instanceof androidx.constraintlayout.solver.widgets.a) == false) goto L53;
        androidx.constraintlayout.solver.widgets.a r20 = (androidx.constraintlayout.solver.widgets.a) r19;
        if (r20.k1() != 0) goto L53;
        c(r20, r14, 0, r6);
    L53:
        r18 = r18 + 1;
    L55:
        if (r1 != ConstraintWidget.DimensionBehaviour.FIXED) goto L57;
        r13.w0(0, r13.y());
    L58:
        int r21 = 0;
        boolean r22 = false;
        boolean r23 = false;
    L59:
        if (r21 >= r3) goto L83;
        ConstraintWidget r24 = r2.get(r21);
        if ((r24 instanceof androidx.constraintlayout.solver.widgets.f) == false) goto L78;
        androidx.constraintlayout.solver.widgets.f r25 = (androidx.constraintlayout.solver.widgets.f) r24;
        if (r25.f1() != 0) goto L82;
        if (r25.g1() == (-1)) goto L69;
        int r26 = r25.g1();
    L67:
        r25.j1(r26);
    L76:
        r22 = true;
        goto L82
    L69:
        if (r25.h1() == (-1)) goto L74;
        if (r13.i0() == false) goto L74;
        r26 = r13.y() - r25.h1();
    L74:
        if (r13.i0() == false) goto L76;
        r26 = (int) ((r25.i1() * r13.y()) + 0.5f);
    L82:
        r21 = r21 + 1;
        goto L59
    L78:
        if ((r24 instanceof androidx.constraintlayout.solver.widgets.a) == false) goto L82;
        if (((androidx.constraintlayout.solver.widgets.a) r24).k1() != 1) goto L82;
        r23 = true;
        goto L82
    L83:
        if (r22 == false) goto L92;
        int r27 = 0;
    L85:
        if (r27 >= r3) goto L92;
        ConstraintWidget r28 = r2.get(r27);
        if ((r28 instanceof androidx.constraintlayout.solver.widgets.f) == false) goto L91;
        androidx.constraintlayout.solver.widgets.f r29 = (androidx.constraintlayout.solver.widgets.f) r28;
        if (r29.f1() != 0) goto L91;
        i(r29, r14);
    L91:
        r27 = r27 + 1;
    L92:
        i(r13, r14);
        if (r23 == false) goto L102;
        int r110 = 0;
    L95:
        if (r110 >= r3) goto L102;
        ConstraintWidget r30 = r2.get(r110);
        if ((r30 instanceof androidx.constraintlayout.solver.widgets.a) == false) goto L101;
        androidx.constraintlayout.solver.widgets.a r31 = (androidx.constraintlayout.solver.widgets.a) r30;
        if (r31.k1() != 1) goto L101;
        c(r31, r14, 1, r6);
    L101:
        r110 = r110 + 1;
    L102:
        if (r4 >= r3) goto L109;
        ConstraintWidget r111 = r2.get(r4);
        if (r111.g0() == false) goto L108;
        if (a(r111) == false) goto L108;
        androidx.constraintlayout.solver.widgets.d.G1(r111, r14, a, b.a.k);
        b(r111, r14, r6);
        i(r111, r14);
    L108:
        r4 = r4 + 1;
        goto L102
    L109:
        return;
    L57:
        r13.v0(0);
        goto L58
    L8:
        r13.u0(0);
        goto L9
    }

    private static void i(ConstraintWidget r13, b.InterfaceC0031b r14) {
        if ((r13 instanceof androidx.constraintlayout.solver.widgets.d) == false) goto L5;
    L9:
        ConstraintAnchor r0 = r13.p(ConstraintAnchor.Type.TOP);
        ConstraintAnchor r1 = r13.p(ConstraintAnchor.Type.BOTTOM);
        int r2 = r0.e();
        int r3 = r1.e();
        if (r0.d() == null) goto L79;
        if (r0.n() == false) goto L79;
        Iterator<ConstraintAnchor> r4 = r0.d().iterator();
    L15:
        if (r4.hasNext() == false) goto L79;
        ConstraintAnchor r5 = r4.next();
        ConstraintWidget r9 = r5.d;
        boolean r10 = a(r9);
        if (r9.g0() == false) goto L20;
        if (r10 == false) goto L20;
        androidx.constraintlayout.solver.widgets.d.G1(r9, r14, new b.a(), b.a.k);
    L20:
        ConstraintWidget.DimensionBehaviour r11 = r9.R();
        ConstraintWidget.DimensionBehaviour r12 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        if (r11 != r12) goto L59;
        if (r10 == true) goto L59;
        if (r9.R() != r12) goto L15;
        if (r9.w < 0) goto L15;
        if (r9.v < 0) goto L15;
        if (r9.T() == 8) goto L37;
        if (r9.q != 0) goto L15;
        if (r9.w() != 0.0f) goto L15;
    L37:
        if (r9.e0() == true) goto L15;
        if (r9.f0() == true) goto L15;
        if (r5 != r9.K) goto L47;
        ConstraintAnchor r15 = r9.M.f;
        if (r15 == null) goto L47;
        if (r15.n() == false) goto L47;
    L52:
        boolean r6 = true;
    L54:
        if (r6 == false) goto L15;
        if (r9.e0() == true) goto L15;
        g(r13, r14, r9);
    L47:
        if (r5 != r9.M) goto L53;
        ConstraintAnchor r7 = r9.K.f;
        if (r7 == null) goto L53;
        if (r7.n() == true) goto L52;
    L53:
        r6 = false;
    L59:
        if (r9.g0() == true) goto L15;
        ConstraintAnchor r16 = r9.K;
        if (r5 == r16) goto L64;
    L67:
        ConstraintAnchor r17 = r9.M;
        if (r5 != r17) goto L72;
        if (r17.f != null) goto L72;
        int r8 = r2 - r17.f();
        r9.w0(r8 - r9.y(), r8);
    L66:
        i(r9, r14);
    L72:
        if (r5 != r16) goto L15;
        ConstraintAnchor r18 = r17.f;
        if (r18 == null) goto L15;
        if (r18.n() == false) goto L15;
        f(r14, r9);
        goto L15
    L64:
        if (r9.M.f != null) goto L67;
        int r19 = r16.f() + r2;
        r9.w0(r19, r9.y() + r19);
    L79:
        if ((r13 instanceof androidx.constraintlayout.solver.widgets.f) == false) goto L82;
        return;
    L82:
        if (r1.d() != null) goto L84;
    L148:
        ConstraintAnchor r110 = r13.p(ConstraintAnchor.Type.BASELINE);
        if (r110.d() != null) goto L151;
        return;
    L151:
        if (r110.n() == false) goto L261;
        int r20 = r110.e();
        Iterator<ConstraintAnchor> r111 = r110.d().iterator();
    L154:
        if (r111.hasNext() == false) goto L262;
        ConstraintAnchor r21 = r111.next();
        ConstraintWidget r22 = r21.d;
        boolean r23 = a(r22);
        if (r22.g0() == false) goto L160;
        if (r23 == false) goto L160;
        androidx.constraintlayout.solver.widgets.d.G1(r22, r14, new b.a(), b.a.k);
    L160:
        if (r22.R() != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) goto L163;
        if (r23 == false) goto L154;
    L163:
        if (r22.g0() == true) goto L154;
        if (r21 != r22.N) goto L154;
        r22.s0(r20);
        i(r22, r14);     // Catch: Throwable -> L171
    L171:
        th = move-exception;
        throw th;
    L262:
        return;
    L261:
        return;
    L84:
        if (r1.n() == false) goto L148;
        Iterator<ConstraintAnchor> r24 = r1.d().iterator();
    L87:
        if (r24.hasNext() == false) goto L148;
        ConstraintAnchor r25 = r24.next();
        ConstraintWidget r26 = r25.d;
        boolean r27 = a(r26);
        if (r26.g0() == false) goto L93;
        if (r27 == false) goto L93;
        androidx.constraintlayout.solver.widgets.d.G1(r26, r14, new b.a(), b.a.k);
    L93:
        if (r25 != r26.K) goto L99;
        ConstraintAnchor r28 = r26.M.f;
        if (r28 == null) goto L99;
        if (r28.n() == false) goto L99;
    L104:
        boolean r29 = true;
    L106:
        ConstraintWidget.DimensionBehaviour r112 = r26.R();
        ConstraintWidget.DimensionBehaviour r113 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        if (r112 != r113) goto L131;
        if (r27 == true) goto L131;
        if (r26.R() != r113) goto L87;
        if (r26.w < 0) goto L87;
        if (r26.v < 0) goto L87;
        if (r26.T() == 8) goto L123;
        if (r26.q != 0) goto L87;
        if (r26.w() != 0.0f) goto L87;
    L123:
        if (r26.e0() == true) goto L87;
        if (r26.f0() == true) goto L87;
        if (r29 == false) goto L87;
        if (r26.e0() == true) goto L87;
        g(r13, r14, r26);
    L131:
        if (r26.g0() == true) goto L87;
        ConstraintAnchor r30 = r26.K;
        if (r25 == r30) goto L136;
    L139:
        ConstraintAnchor r114 = r26.M;
        if (r25 != r114) goto L144;
        if (r30.f != null) goto L144;
        int r31 = r3 - r114.f();
        r26.w0(r31 - r26.y(), r31);
    L138:
        i(r26, r14);
    L144:
        if (r29 == false) goto L87;
        if (r26.e0() == true) goto L87;
        f(r14, r26);
        goto L87
    L136:
        if (r26.M.f != null) goto L139;
        int r32 = r30.f() + r3;
        r26.w0(r32, r26.y() + r32);
    L99:
        if (r25 != r26.M) goto L105;
        ConstraintAnchor r33 = r26.K.f;
        if (r33 == null) goto L105;
        if (r33.n() == true) goto L104;
    L105:
        r29 = false;
        goto L106
    L5:
        if (r13.g0() == false) goto L9;
        if (a(r13) == false) goto L9;
        androidx.constraintlayout.solver.widgets.d.G1(r13, r14, new b.a(), b.a.k);
        goto L9
    }
}
