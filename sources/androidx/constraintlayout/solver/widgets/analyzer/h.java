package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class h {
    public static n a(ConstraintWidget r6, int r7, ArrayList<n> r8, n r9) {
        if (r7 != 0) goto L4;
        int r0 = r6.K0;
    L5:
        int r1 = 0;
        if (r0 == (-1)) goto L19;
        if (r9 != null) goto L9;
    L10:
        int r3 = 0;
    L12:
        if (r3 >= r8.size()) goto L21;
        n r4 = r8.get(r3);
        if (r4.c() == r0) goto L15;
        r3 = r3 + 1;
        goto L12
    L15:
        if (r9 == null) goto L17;
        r9.g(r7, r4);
        r8.remove(r9);
    L17:
        r9 = r4;
    L21:
        if (r9 != null) goto L37;
        if ((r6 instanceof androidx.constraintlayout.solver.widgets.h) == false) goto L33;
        int r2 = ((androidx.constraintlayout.solver.widgets.h) r6).f1(r7);
        if (r2 == (-1)) goto L33;
        int r5 = 0;
    L28:
        if (r5 >= r8.size()) goto L33;
        n r10 = r8.get(r5);
        if (r10.c() == r2) goto L31;
        r5 = r5 + 1;
        goto L28
    L31:
        r9 = r10;
    L33:
        if (r9 != null) goto L35;
        r9 = new n(r7);
    L35:
        r8.add(r9);
    L37:
        if (r9.a(r6) == true) goto L39;
    L49:
        return r9;
    L39:
        if ((r6 instanceof androidx.constraintlayout.solver.widgets.f) == false) goto L44;
        androidx.constraintlayout.solver.widgets.f r11 = (androidx.constraintlayout.solver.widgets.f) r6;
        ConstraintAnchor r12 = r11.e1();
        if (r11.f1() != 0) goto L43;
        r1 = 1;
    L43:
        r12.c(r1, r8, r9);
    L44:
        int r13 = r9.c();
        if (r7 != 0) goto L47;
        r6.K0 = r13;
        r6.f808J.c(r7, r8, r9);
        ConstraintAnchor r14 = r6.L;
    L48:
        r14.c(r7, r8, r9);
        r6.Q.c(r7, r8, r9);
        goto L49
    L47:
        r6.L0 = r13;
        r6.K.c(r7, r8, r9);
        r6.N.c(r7, r8, r9);
        r14 = r6.M;
        goto L48
    L9:
        if (r0 != r9.b) goto L10;
    L19:
        if (r0 == (-1)) goto L21;
        return r9;
    L4:
        r0 = r6.L0;
        goto L5
    }

    private static n b(ArrayList<n> r4, int r5) {
        int r0 = r4.size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L8;
        n r2 = r4.get(r1);
        if (r5 == r2.b) goto L6;
        r1 = r1 + 1;
        goto L3
    L6:
        return r2;
    L8:
        return null;
    }

    public static boolean c(androidx.constraintlayout.solver.widgets.d r16, b.InterfaceC0031b r17) {
        ArrayList<ConstraintWidget> r1 = r16.e1();
        int r2 = r1.size();
        int r4 = 0;
    L3:
        if (r4 >= r2) goto L11;
        ConstraintWidget r5 = r1.get(r4);
        if (d(r16.B(), r16.R(), r5.B(), r5.R()) == false) goto L6;
        if ((r5 instanceof androidx.constraintlayout.solver.widgets.e) == true) goto L9;
        r4 = r4 + 1;
        goto L3
    L9:
        return false;
    L6:
        return false;
    L11:
        int r6 = 0;
        ArrayList r7 = null;
        ArrayList r8 = null;
        ArrayList r9 = null;
        ArrayList r10 = null;
        ArrayList r11 = null;
        ArrayList r12 = null;
    L13:
        if (r6 >= r2) goto L73;
        ConstraintWidget r13 = r1.get(r6);
        if (d(r16.B(), r16.R(), r13.B(), r13.R()) == true) goto L18;
        androidx.constraintlayout.solver.widgets.d.G1(r13, r17, r16.p1, b.a.k);
    L18:
        boolean r3 = r13 instanceof androidx.constraintlayout.solver.widgets.f;
        if (r3 == false) goto L31;
        androidx.constraintlayout.solver.widgets.f r14 = (androidx.constraintlayout.solver.widgets.f) r13;
        if (r14.f1() != 0) goto L26;
        if (r9 != null) goto L24;
        r9 = new ArrayList();
    L24:
        r9.add(r14);
    L26:
        if (r14.f1() != 1) goto L31;
        if (r7 != null) goto L29;
        r7 = new ArrayList();
    L29:
        r7.add(r14);
    L31:
        if ((r13 instanceof androidx.constraintlayout.solver.widgets.h) == false) goto L51;
        if ((r13 instanceof androidx.constraintlayout.solver.widgets.a) == false) goto L43;
        androidx.constraintlayout.solver.widgets.a r15 = (androidx.constraintlayout.solver.widgets.a) r13;
        if (r15.k1() != 0) goto L39;
        if (r8 != null) goto L38;
        r8 = new ArrayList();
    L38:
        r8.add(r15);
    L39:
        int r18 = r15.k1();
        Object r19 = r15;
        if (r18 != 1) goto L51;
        if (r10 != null) goto L49;
        r10 = new ArrayList();
        r19 = r15;
    L49:
        r10.add(r19);
        goto L51
    L43:
        androidx.constraintlayout.solver.widgets.h r20 = (androidx.constraintlayout.solver.widgets.h) r13;
        if (r8 != null) goto L46;
        r8 = new ArrayList();
    L46:
        r8.add(r20);
        r19 = r20;
        if (r10 != null) goto L49;
        r10 = new ArrayList();
        r19 = r20;
    L51:
        if (r13.f808J.f != null) goto L61;
        if (r13.L.f != null) goto L61;
        if (r3 == true) goto L61;
        if ((r13 instanceof androidx.constraintlayout.solver.widgets.a) == true) goto L61;
        if (r11 != null) goto L59;
        r11 = new ArrayList();
    L59:
        r11.add(r13);
    L61:
        if (r13.K.f != null) goto L72;
        if (r13.M.f != null) goto L72;
        if (r13.N.f != null) goto L72;
        if (r3 == true) goto L72;
        if ((r13 instanceof androidx.constraintlayout.solver.widgets.a) == true) goto L72;
        if (r12 != null) goto L71;
        r12 = new ArrayList();
    L71:
        r12.add(r13);
    L72:
        r6 = r6 + 1;
        goto L13
    L73:
        ArrayList<n> r21 = new ArrayList();
        if (r7 == null) goto L79;
        Iterator r22 = r7.iterator();
    L77:
        if (r22.hasNext() == false) goto L79;
        a((androidx.constraintlayout.solver.widgets.f) r22.next(), 0, r21, null);
    L79:
        int r23 = 0;
        n r110 = null;
        if (r8 == null) goto L85;
        Iterator r24 = r8.iterator();
    L83:
        if (r24.hasNext() == false) goto L85;
        androidx.constraintlayout.solver.widgets.h r25 = (androidx.constraintlayout.solver.widgets.h) r24.next();
        n r26 = a(r25, r23, r21, r110);
        r25.e1(r21, r23, r26);
        r26.b(r21);
        r23 = 0;
        r110 = null;
    L85:
        ConstraintAnchor r27 = r16.p(ConstraintAnchor.Type.LEFT);
        if (r27.d() == null) goto L91;
        Iterator<ConstraintAnchor> r28 = r27.d().iterator();
    L89:
        if (r28.hasNext() == false) goto L91;
        a(r28.next().d, 0, r21, null);
    L91:
        ConstraintAnchor r29 = r16.p(ConstraintAnchor.Type.RIGHT);
        if (r29.d() == null) goto L97;
        Iterator<ConstraintAnchor> r30 = r29.d().iterator();
    L95:
        if (r30.hasNext() == false) goto L97;
        a(r30.next().d, 0, r21, null);
    L97:
        ConstraintAnchor r31 = r16.p(ConstraintAnchor.Type.CENTER);
        if (r31.d() == null) goto L103;
        Iterator<ConstraintAnchor> r32 = r31.d().iterator();
    L101:
        if (r32.hasNext() == false) goto L103;
        a(r32.next().d, 0, r21, null);
    L103:
        n r33 = null;
        if (r11 == null) goto L109;
        Iterator r34 = r11.iterator();
    L107:
        if (r34.hasNext() == false) goto L109;
        a((ConstraintWidget) r34.next(), 0, r21, null);
    L109:
        if (r9 == null) goto L114;
        Iterator r35 = r9.iterator();
    L112:
        if (r35.hasNext() == false) goto L114;
        a((androidx.constraintlayout.solver.widgets.f) r35.next(), 1, r21, null);
    L114:
        if (r10 == null) goto L119;
        Iterator r36 = r10.iterator();
    L117:
        if (r36.hasNext() == false) goto L119;
        androidx.constraintlayout.solver.widgets.h r37 = (androidx.constraintlayout.solver.widgets.h) r36.next();
        n r38 = a(r37, 1, r21, r33);
        r37.e1(r21, 1, r38);
        r38.b(r21);
        r33 = null;
    L119:
        ConstraintAnchor r39 = r16.p(ConstraintAnchor.Type.TOP);
        if (r39.d() == null) goto L125;
        Iterator<ConstraintAnchor> r40 = r39.d().iterator();
    L123:
        if (r40.hasNext() == false) goto L125;
        a(r40.next().d, 1, r21, null);
    L125:
        ConstraintAnchor r41 = r16.p(ConstraintAnchor.Type.BASELINE);
        if (r41.d() == null) goto L131;
        Iterator<ConstraintAnchor> r42 = r41.d().iterator();
    L129:
        if (r42.hasNext() == false) goto L131;
        a(r42.next().d, 1, r21, null);
    L131:
        ConstraintAnchor r43 = r16.p(ConstraintAnchor.Type.BOTTOM);
        if (r43.d() == null) goto L137;
        Iterator<ConstraintAnchor> r44 = r43.d().iterator();
    L135:
        if (r44.hasNext() == false) goto L137;
        a(r44.next().d, 1, r21, null);
    L137:
        ConstraintAnchor r45 = r16.p(ConstraintAnchor.Type.CENTER);
        if (r45.d() == null) goto L144;
        Iterator<ConstraintAnchor> r46 = r45.d().iterator();
    L141:
        if (r46.hasNext() == false) goto L144;
        a(r46.next().d, 1, r21, null);
    L144:
        if (r12 == null) goto L149;
        Iterator r47 = r12.iterator();
    L147:
        if (r47.hasNext() == false) goto L149;
        a((ConstraintWidget) r47.next(), 1, r21, null);
    L149:
        int r48 = 0;
    L150:
        if (r48 >= r2) goto L159;
        ConstraintWidget r49 = r1.get(r48);
        if (r49.j0() == false) goto L157;
        n r50 = b(r21, r49.K0);
        n r51 = b(r21, r49.L0);
        if (r50 == null) goto L157;
        if (r51 == null) goto L157;
        r50.g(0, r51);
        r51.i(2);
        r21.remove(r50);
    L157:
        r48 = r48 + 1;
        goto L150
    L159:
        if (r21.size() > 1) goto L163;
        return false;
    L163:
        if (r16.B() != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) goto L175;
        Iterator<n> r52 = r21.iterator();
        n r53 = null;
        int r54 = 0;
    L166:
        if (r52.hasNext() == false) goto L173;
        n r55 = r52.next();
        if (r55.d() == 1) goto L166;
        r55.h(false);
        int r56 = r55.f(r16.y1(), 0);
        if (r56 <= r54) goto L166;
        r53 = r55;
        r54 = r56;
        goto L166
    L173:
        if (r53 == null) goto L175;
        r16.D0(ConstraintWidget.DimensionBehaviour.FIXED);
        r16.Y0(r54);
        r53.h(true);
    L177:
        if (r16.R() != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) goto L191;
        Iterator<n> r57 = r21.iterator();
        n r58 = null;
        int r59 = 0;
    L180:
        if (r57.hasNext() == false) goto L188;
        n r60 = r57.next();
        if (r60.d() == 0) goto L180;
        r60.h(false);
        int r61 = r60.f(r16.y1(), 1);
        if (r61 <= r59) goto L180;
        r58 = r60;
        r59 = r61;
        goto L180
    L188:
        if (r58 == null) goto L191;
        r16.U0(ConstraintWidget.DimensionBehaviour.FIXED);
        r16.z0(r59);
        r58.h(true);
        n r62 = r58;
    L192:
        if (r53 != null) goto L196;
        if (r62 != null) goto L196;
        return false;
    L196:
        return true;
    L191:
        r62 = null;
    L175:
        r53 = null;
        goto L177
    }

    public static boolean d(ConstraintWidget.DimensionBehaviour r5, ConstraintWidget.DimensionBehaviour r6, ConstraintWidget.DimensionBehaviour r7, ConstraintWidget.DimensionBehaviour r8) {
        ConstraintWidget.DimensionBehaviour r0 = ConstraintWidget.DimensionBehaviour.FIXED;
        if (r7 == r0) goto L11;
        ConstraintWidget.DimensionBehaviour r3 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (r7 == r3) goto L11;
        if (r7 != ConstraintWidget.DimensionBehaviour.MATCH_PARENT) goto L10;
        if (r5 != r3) goto L11;
    L10:
        boolean r9 = false;
    L12:
        if (r8 == r0) goto L20;
        ConstraintWidget.DimensionBehaviour r10 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (r8 == r10) goto L20;
        if (r8 != ConstraintWidget.DimensionBehaviour.MATCH_PARENT) goto L19;
        if (r6 != r10) goto L20;
    L19:
        boolean r11 = false;
    L21:
        if (r9 == true) goto L25;
        if (r11 == true) goto L25;
        return false;
    L25:
        return true;
    L20:
        r11 = true;
    L11:
        r9 = true;
        goto L12
    }
}
