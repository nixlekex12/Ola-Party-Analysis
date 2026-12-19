package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class e {
    private androidx.constraintlayout.solver.widgets.d a;
    private boolean b;
    private boolean c;
    private androidx.constraintlayout.solver.widgets.d d;
    private ArrayList<WidgetRun> e;
    private ArrayList<l> f;
    private b.InterfaceC0031b g;
    private b.a h;
    ArrayList<l> i;

    public e(androidx.constraintlayout.solver.widgets.d r2) {
        this.b = true;
        this.c = true;
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.g = null;
        this.h = new b.a();
        this.i = new ArrayList();
        this.a = r2;
        this.d = r2;
    }

    private void a(DependencyNode r9, int r10, int r11, DependencyNode r12, ArrayList<l> r13, l r14) {
        WidgetRun r15 = r9.d;
        if (r15.c != null) goto L56;
        androidx.constraintlayout.solver.widgets.d r0 = this.a;
        if (r15 != r0.e) goto L7;
        return;
    L7:
        if (r15 == r0.f) goto L87;
        if (r14 != null) goto L11;
        r14 = new l(r15, r11);
        r13.add(r14);
    L11:
        r15.c = r14;
        r14.a(r15);
        Iterator<d> r16 = r15.h.k.iterator();
    L13:
        if (r16.hasNext() == false) goto L17;
        d r1 = r16.next();
        if ((r1 instanceof DependencyNode) == false) goto L13;
        a((DependencyNode) r1, r10, 0, r12, r13, r14);
        goto L13
    L17:
        Iterator<d> r17 = r15.i.k.iterator();
    L19:
        if (r17.hasNext() == false) goto L24;
        d r2 = r17.next();
        if ((r2 instanceof DependencyNode) == false) goto L19;
        a((DependencyNode) r2, r10, 1, r12, r13, r14);
        goto L19
    L24:
        if (r10 == 1) goto L26;
    L33:
        Iterator<DependencyNode> r7 = r15.h.l.iterator();
    L35:
        if (r7.hasNext() == false) goto L40;
        DependencyNode r3 = r7.next();
        if (r3 != r12) goto L39;
        r14.a = true;
    L39:
        a(r3, r10, 0, r12, r13, r14);
        goto L35
    L40:
        Iterator<DependencyNode> r8 = r15.i.l.iterator();
    L42:
        if (r8.hasNext() == false) goto L47;
        DependencyNode r4 = r8.next();
        if (r4 != r12) goto L46;
        r14.a = true;
    L46:
        a(r4, r10, 1, r12, r13, r14);
        goto L42
    L47:
        if (r10 == 1) goto L49;
        return;
    L49:
        if ((r15 instanceof m) == false) goto L86;
        Iterator<DependencyNode> r18 = ((m) r15).k.l.iterator();
    L52:
        if (r18.hasNext() == false) goto L88;
        a(r18.next(), r10, 2, r12, r13, r14);     // Catch: Throwable -> L57
    L57:
        th = move-exception;
        throw th;
    L88:
        return;
    L86:
        return;
    L26:
        if ((r15 instanceof m) == false) goto L33;
        Iterator<d> r19 = ((m) r15).k.k.iterator();
    L29:
        if (r19.hasNext() == false) goto L33;
        d r5 = r19.next();
        if ((r5 instanceof DependencyNode) == false) goto L29;
        a((DependencyNode) r5, r10, 2, r12, r13, r14);
        goto L29
    L87:
        return;
    }

    private boolean b(androidx.constraintlayout.solver.widgets.d r17) {
        Iterator<ConstraintWidget> r1 = r17.N0.iterator();
    L4:
        if (r1.hasNext() == false) goto L150;
        ConstraintWidget r2 = r1.next();
        ConstraintWidget.DimensionBehaviour[] r4 = r2.U;
        ConstraintWidget.DimensionBehaviour r5 = r4[0];
        ConstraintWidget.DimensionBehaviour r6 = r4[1];
        if (r2.T() == 8) goto L7;
        if (r2.u >= 1.0f) goto L14;
        if (r5 != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) goto L14;
        r2.p = 2;
    L14:
        if (r2.x >= 1.0f) goto L19;
        if (r6 != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) goto L19;
        r2.q = 2;
    L19:
        if (r2.w() <= 0.0f) goto L41;
        ConstraintWidget.DimensionBehaviour r7 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        if (r5 == r7) goto L23;
    L27:
        if (r6 == r7) goto L29;
    L33:
        if (r5 != r7) goto L41;
        if (r6 != r7) goto L41;
        if (r2.p != 0) goto L39;
        r2.p = 3;
    L39:
        if (r2.q != 0) goto L41;
    L32:
        r2.q = 3;
        goto L41
    L29:
        if (r5 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) goto L32;
        if (r5 != ConstraintWidget.DimensionBehaviour.FIXED) goto L33;
    L23:
        if (r6 != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) goto L25;
    L26:
        r2.p = 3;
        goto L41
    L25:
        if (r6 != ConstraintWidget.DimensionBehaviour.FIXED) goto L27;
    L41:
        ConstraintWidget.DimensionBehaviour r8 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        if (r5 == r8) goto L44;
    L50:
        ConstraintWidget.DimensionBehaviour r9 = r5;
        if (r6 == r8) goto L53;
    L59:
        ConstraintWidget.DimensionBehaviour r12 = r6;
        k r10 = r2.e;
        r10.d = r9;
        int r11 = r2.p;
        r10.a = r11;
        m r13 = r2.f;
        r13.d = r12;
        int r14 = r2.q;
        r13.a = r14;
        ConstraintWidget.DimensionBehaviour r15 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
        if (r9 != r15) goto L62;
    L65:
        if (r12 == r15) goto L140;
        if (r12 == ConstraintWidget.DimensionBehaviour.FIXED) goto L140;
        if (r12 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) goto L140;
    L72:
        if (r9 != r8) goto L98;
        ConstraintWidget.DimensionBehaviour r16 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (r12 != r16) goto L76;
    L77:
        if (r11 == 3) goto L78;
        if (r11 == 1) goto L84;
        if (r11 != 2) goto L91;
        ConstraintWidget.DimensionBehaviour r18 = r17.U[0];
        r16 = ConstraintWidget.DimensionBehaviour.FIXED;
        if (r18 == r16) goto L90;
        if (r18 != r15) goto L98;
    L90:
        int r19 = (int) ((r2.u * r17.U()) + 0.5f);
        int r20 = r2.y();
    L96:
        ConstraintWidget.DimensionBehaviour r21 = r16;
    L97:
        ConstraintWidget.DimensionBehaviour r22 = r12;
    L149:
        this.l(r2, r21, r19, r22, r20);
        r2.e.e.d(r2.U());
        r2.f.e.d(r2.y());
        goto L7
    L91:
        ConstraintAnchor[] r110 = r2.R;
        if (r110[0].f == null) goto L95;
        if (r110[1].f != null) goto L98;
    L95:
        r19 = 0;
        r20 = 0;
        goto L96
    L84:
        l(r2, r16, 0, r12, 0);
        f r3 = r2.e.e;
        int r23 = r2.U();
    L85:
        r3.m = r23;
        goto L4
    L78:
        if (r12 != r16) goto L80;
        l(r2, r16, 0, r16, 0);
    L80:
        r20 = r2.y();
        r19 = (int) ((r20 * r2.Y) + 0.5f);
    L81:
        r22 = ConstraintWidget.DimensionBehaviour.FIXED;
    L82:
        e this = this;
        r2 = r2;
        r21 = r22;
        goto L149
    L76:
        if (r12 == ConstraintWidget.DimensionBehaviour.FIXED) goto L77;
    L98:
        if (r12 != r8) goto L123;
        ConstraintWidget.DimensionBehaviour r111 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (r9 != r111) goto L102;
    L103:
        if (r14 == 3) goto L104;
        if (r14 == 1) goto L111;
        if (r14 != 2) goto L118;
        ConstraintWidget.DimensionBehaviour r24 = r17.U[1];
        ConstraintWidget.DimensionBehaviour r25 = ConstraintWidget.DimensionBehaviour.FIXED;
        if (r24 == r25) goto L117;
        if (r24 != r15) goto L123;
    L117:
        float r26 = r2.x;
        r19 = r2.U();
        this = this;
        r2 = r2;
        r21 = r9;
        r22 = r25;
        r20 = (int) ((r26 * r17.y()) + 0.5f);
        goto L149
    L118:
        ConstraintAnchor[] r27 = r2.R;
        if (r27[2].f == null) goto L122;
        if (r27[3].f != null) goto L123;
    L122:
        r19 = 0;
        r20 = 0;
        r21 = r111;
        goto L97
    L111:
        l(r2, r9, 0, r111, 0);
    L139:
        r3 = r2.f.e;
        r23 = r2.y();
        goto L85
    L104:
        if (r9 != r111) goto L106;
        l(r2, r111, 0, r111, 0);
    L106:
        r19 = r2.U();
        float r28 = r2.Y;
        if (r2.x() != (-1)) goto L109;
        r28 = 1.0f / r28;
    L109:
        r20 = (int) ((r19 * r28) + 0.5f);
        goto L81
    L102:
        if (r9 == ConstraintWidget.DimensionBehaviour.FIXED) goto L103;
    L123:
        if (r9 != r8) goto L4;
        if (r12 != r8) goto L4;
        if (r11 == 1) goto L138;
        if (r14 == 1) goto L138;
        if (r14 != 2) goto L4;
        if (r11 != 2) goto L4;
        ConstraintWidget.DimensionBehaviour[] r29 = r17.U;
        ConstraintWidget.DimensionBehaviour r30 = r29[0];
        r22 = ConstraintWidget.DimensionBehaviour.FIXED;
        if (r30 == r22) goto L134;
        if (r30 != r22) goto L4;
    L134:
        ConstraintWidget.DimensionBehaviour r31 = r29[1];
        if (r31 == r22) goto L137;
        if (r31 != r22) goto L4;
    L137:
        float r32 = r2.u;
        float r33 = r2.x;
        r19 = (int) ((r32 * r17.U()) + 0.5f);
        r20 = (int) ((r33 * r17.y()) + 0.5f);
    L138:
        ConstraintWidget.DimensionBehaviour r34 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        l(r2, r34, 0, r34, 0);
        r2.e.e.m = r2.U();
    L140:
        int r35 = r2.U();
        if (r9 != r15) goto L143;
        r19 = (r17.U() - r2.f808J.g) - r2.L.g;
        r21 = ConstraintWidget.DimensionBehaviour.FIXED;
    L144:
        int r36 = r2.y();
        if (r12 != r15) goto L147;
        r20 = (r17.y() - r2.K.g) - r2.M.g;
        r22 = ConstraintWidget.DimensionBehaviour.FIXED;
    L148:
        this = this;
        r2 = r2;
        goto L149
    L147:
        r20 = r36;
        r22 = r12;
        goto L148
    L143:
        r19 = r35;
        r21 = r9;
        goto L144
    L62:
        if (r9 == ConstraintWidget.DimensionBehaviour.FIXED) goto L65;
        if (r9 != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) goto L72;
    L53:
        if (r2.q != 1) goto L59;
        if (r2.K.f != null) goto L57;
    L58:
        r6 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        goto L59
    L57:
        if (r2.M.f != null) goto L59;
    L44:
        if (r2.p != 1) goto L50;
        if (r2.f808J.f != null) goto L48;
    L49:
        r5 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        goto L50
    L48:
        if (r2.L.f != null) goto L50;
    L7:
        r2.a = true;
        goto L4
    L150:
        return false;
    }

    private int e(androidx.constraintlayout.solver.widgets.d r7, int r8) {
        int r0 = this.i.size();
        long r1 = 0;
        int r3 = 0;
    L3:
        if (r3 >= r0) goto L6;
        r1 = Math.max(r1, this.i.get(r3).b(r7, r8));
        r3 = r3 + 1;
        goto L3
    L6:
        return (int) r1;
    }

    private void i(WidgetRun r11, int r12, ArrayList<l> r13) {
        Iterator<d> r0 = r11.h.k.iterator();
    L4:
        if (r0.hasNext() == false) goto L11;
        d r1 = r0.next();
        if ((r1 instanceof DependencyNode) == true) goto L7;
        if ((r1 instanceof WidgetRun) == false) goto L4;
        a(((WidgetRun) r1).h, r12, 0, r11.i, r13, null);
        goto L4
    L7:
        a((DependencyNode) r1, r12, 0, r11.i, r13, null);
        goto L4
    L11:
        Iterator<d> r2 = r11.i.k.iterator();
    L13:
        if (r2.hasNext() == false) goto L21;
        d r3 = r2.next();
        if ((r3 instanceof DependencyNode) == true) goto L16;
        if ((r3 instanceof WidgetRun) == false) goto L13;
        a(((WidgetRun) r3).i, r12, 1, r11.h, r13, null);
        goto L13
    L16:
        a((DependencyNode) r3, r12, 1, r11.h, r13, null);
        goto L13
    L21:
        if (r12 != 1) goto L28;
        Iterator<d> r14 = ((m) r11).k.k.iterator();
    L24:
        if (r14.hasNext() == false) goto L50;
        d r4 = r14.next();
        if ((r4 instanceof DependencyNode) == false) goto L24;
        a((DependencyNode) r4, r12, 2, null, r13, null);
        goto L24
    L50:
        return;
    }

    private void l(ConstraintWidget r2, ConstraintWidget.DimensionBehaviour r3, int r4, ConstraintWidget.DimensionBehaviour r5, int r6) {
        b.a r0 = this.h;
        r0.a = r3;
        r0.b = r5;
        r0.c = r4;
        r0.d = r6;
        this.g.b(r2, r0);
        r2.Y0(this.h.e);
        r2.z0(this.h.f);
        r2.y0(this.h.h);
        r2.o0(this.h.g);
    }

    public void c() {
        d(this.e);
        this.i.clear();
        l.g = 0;
        i(this.a.e, 0, this.i);
        i(this.a.f, 1, this.i);
        this.b = false;
    }

    public void d(ArrayList<WidgetRun> r6) {
        r6.clear();
        this.d.e.f();
        this.d.f.f();
        r6.add(this.d.e);
        r6.add(this.d.f);
        Iterator<ConstraintWidget> r0 = this.d.N0.iterator();
        HashSet r1 = null;
    L4:
        if (r0.hasNext() == false) goto L30;
        ConstraintWidget r2 = r0.next();
        if ((r2 instanceof androidx.constraintlayout.solver.widgets.f) == true) goto L7;
        if (r2.c0() == true) goto L12;
        r6.add(r2.e);
    L19:
        if (r2.e0() == true) goto L21;
        r6.add(r2.f);
    L28:
        if ((r2 instanceof androidx.constraintlayout.solver.widgets.h) == false) goto L4;
        WidgetRun r3 = new j(r2);
    L8:
        r6.add(r3);
        goto L4
    L21:
        if (r2.d != null) goto L23;
        r2.d = new c(r2, 1);
    L23:
        if (r1 != null) goto L25;
        r1 = new HashSet();
    L25:
        r1.add(r2.d);
        goto L28
    L12:
        if (r2.c != null) goto L14;
        r2.c = new c(r2, 0);
    L14:
        if (r1 != null) goto L16;
        r1 = new HashSet();
    L16:
        r1.add(r2.c);
        goto L19
    L7:
        r3 = new i(r2);
        goto L8
    L30:
        if (r1 == null) goto L32;
        r6.addAll(r1);
    L32:
        Iterator<WidgetRun> r4 = r6.iterator();
    L34:
        if (r4.hasNext() == false) goto L36;
        r4.next().f();
        goto L34
    L36:
        Iterator<WidgetRun> r7 = r6.iterator();
    L38:
        if (r7.hasNext() == false) goto L43;
        WidgetRun r5 = r7.next();
        if (r5.b == this.d) goto L38;
        r5.d();
        goto L38
    }

    public boolean f(boolean r10) {
        boolean r0 = true;
        boolean r11 = r10 & true;
        if (this.b == false) goto L5;
    L6:
        Iterator<ConstraintWidget> r1 = this.a.N0.iterator();
    L8:
        if (r1.hasNext() == false) goto L10;
        ConstraintWidget r3 = r1.next();
        r3.o();
        r3.a = false;
        r3.e.r();
        r3.f.q();
        goto L8
    L10:
        this.a.o();
        androidx.constraintlayout.solver.widgets.d r2 = this.a;
        r2.a = false;
        r2.e.r();
        this.a.f.q();
        this.c = false;
    L12:
        if (b(this.d) == false) goto L14;
        return false;
    L14:
        this.a.Z0(0);
        this.a.a1(0);
        ConstraintWidget.DimensionBehaviour r4 = this.a.v(0);
        ConstraintWidget.DimensionBehaviour r5 = this.a.v(1);
        if (this.b == false) goto L17;
        c();
    L17:
        int r6 = this.a.V();
        int r7 = this.a.W();
        this.a.e.h.d(r6);
        this.a.f.h.d(r7);
        m();
        ConstraintWidget.DimensionBehaviour r8 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (r4 == r8) goto L20;
        if (r5 == r8) goto L20;
    L35:
        androidx.constraintlayout.solver.widgets.d r12 = this.a;
        ConstraintWidget.DimensionBehaviour r9 = r12.U[0];
        ConstraintWidget.DimensionBehaviour r13 = ConstraintWidget.DimensionBehaviour.FIXED;
        if (r9 != r13) goto L38;
    L41:
        int r14 = r12.U() + r6;
        this.a.e.i.d(r14);
        this.a.e.e.d(r14 - r6);
        m();
        androidx.constraintlayout.solver.widgets.d r15 = this.a;
        ConstraintWidget.DimensionBehaviour r16 = r15.U[1];
        if (r16 != r13) goto L44;
    L45:
        int r17 = r15.y() + r7;
        this.a.f.i.d(r17);
        this.a.f.e.d(r17 - r7);
    L46:
        m();
        boolean r18 = true;
    L47:
        Iterator<WidgetRun> r19 = this.e.iterator();
    L49:
        if (r19.hasNext() == false) goto L56;
        WidgetRun r20 = r19.next();
        if (r20.b != this.a) goto L55;
        if (r20.g == false) goto L49;
    L55:
        r20.e();
        goto L49
    L56:
        Iterator<WidgetRun> r21 = this.e.iterator();
    L58:
        if (r21.hasNext() == false) goto L79;
        WidgetRun r22 = r21.next();
        if (r18 == true) goto L65;
        if (r22.b == this.a) goto L58;
    L65:
        if (r22.h.j == false) goto L66;
        if (r22.i.j == true) goto L73;
        if ((r22 instanceof i) == false) goto L66;
    L73:
        if (r22.e.j == true) goto L58;
        if ((r22 instanceof c) == true) goto L58;
        if ((r22 instanceof i) == true) goto L58;
    L66:
        r0 = false;
    L79:
        this.a.D0(r4);
        this.a.U0(r5);
        return r0;
    L44:
        if (r16 != ConstraintWidget.DimensionBehaviour.MATCH_PARENT) goto L46;
    L38:
        if (r9 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) goto L41;
        r18 = false;
    L20:
        if (r11 == false) goto L27;
        Iterator<WidgetRun> r23 = this.e.iterator();
    L23:
        if (r23.hasNext() == false) goto L27;
        if (r23.next().m() == true) goto L23;
        r11 = false;
    L27:
        if (r11 == true) goto L29;
    L31:
        if (r11 == false) goto L35;
        if (r5 != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) goto L35;
        this.a.U0(ConstraintWidget.DimensionBehaviour.FIXED);
        androidx.constraintlayout.solver.widgets.d r110 = this.a;
        r110.z0(e(r110, 1));
        androidx.constraintlayout.solver.widgets.d r111 = this.a;
        r111.f.e.d(r111.y());
        goto L35
    L29:
        if (r4 != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) goto L31;
        this.a.D0(ConstraintWidget.DimensionBehaviour.FIXED);
        androidx.constraintlayout.solver.widgets.d r24 = this.a;
        r24.Y0(e(r24, 0));
        androidx.constraintlayout.solver.widgets.d r25 = this.a;
        r25.e.e.d(r25.U());
        goto L31
    L5:
        if (this.c == false) goto L12;
        goto L6
    }

    public boolean g(boolean r5) {
        if (this.b == false) goto L10;
        Iterator<ConstraintWidget> r6 = this.a.N0.iterator();
    L6:
        if (r6.hasNext() == false) goto L8;
        ConstraintWidget r1 = r6.next();
        r1.o();
        r1.a = false;
        k r2 = r1.e;
        r2.e.j = false;
        r2.g = false;
        r2.r();
        m r3 = r1.f;
        r3.e.j = false;
        r3.g = false;
        r3.q();
        goto L6
    L8:
        this.a.o();
        androidx.constraintlayout.solver.widgets.d r7 = this.a;
        r7.a = false;
        k r8 = r7.e;
        r8.e.j = false;
        r8.g = false;
        r8.r();
        m r9 = this.a.f;
        r9.e.j = false;
        r9.g = false;
        r9.q();
        c();
    L10:
        if (b(this.d) == false) goto L12;
        return false;
    L12:
        this.a.Z0(0);
        this.a.a1(0);
        this.a.e.h.d(0);
        this.a.f.h.d(0);
        return true;
    }

    public boolean h(boolean r10, int r11) {
        boolean r0 = true;
        boolean r12 = r10 & true;
        ConstraintWidget.DimensionBehaviour r1 = this.a.v(0);
        ConstraintWidget.DimensionBehaviour r3 = this.a.v(1);
        int r4 = this.a.V();
        int r5 = this.a.W();
        if (r12 == false) goto L25;
        ConstraintWidget.DimensionBehaviour r6 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (r1 == r6) goto L7;
        if (r3 != r6) goto L25;
    L7:
        Iterator<WidgetRun> r7 = this.e.iterator();
    L9:
        if (r7.hasNext() == false) goto L15;
        WidgetRun r8 = r7.next();
        if (r8.f != r11) goto L9;
        if (r8.m() == true) goto L9;
        r12 = false;
    L15:
        if (r11 != 0) goto L20;
        if (r12 == false) goto L25;
        if (r1 != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) goto L25;
        this.a.D0(ConstraintWidget.DimensionBehaviour.FIXED);
        androidx.constraintlayout.solver.widgets.d r13 = this.a;
        r13.Y0(e(r13, 0));
        androidx.constraintlayout.solver.widgets.d r14 = this.a;
        f r9 = r14.e.e;
        int r15 = r14.U();
    L24:
        r9.d(r15);
        goto L25
    L20:
        if (r12 == false) goto L25;
        if (r3 != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) goto L25;
        this.a.U0(ConstraintWidget.DimensionBehaviour.FIXED);
        androidx.constraintlayout.solver.widgets.d r16 = this.a;
        r16.z0(e(r16, 1));
        androidx.constraintlayout.solver.widgets.d r17 = this.a;
        r9 = r17.f.e;
        r15 = r17.y();
    L25:
        androidx.constraintlayout.solver.widgets.d r18 = this.a;
        if (r11 != 0) goto L32;
        ConstraintWidget.DimensionBehaviour r19 = r18.U[0];
        if (r19 != ConstraintWidget.DimensionBehaviour.FIXED) goto L30;
    L31:
        int r110 = r18.U() + r4;
        this.a.e.i.d(r110);
        this.a.e.e.d(r110 - r4);
    L39:
        boolean r111 = true;
    L40:
        m();
        Iterator<WidgetRun> r20 = this.e.iterator();
    L42:
        if (r20.hasNext() == false) goto L52;
        WidgetRun r21 = r20.next();
        if (r21.f != r11) goto L42;
        if (r21.b != this.a) goto L51;
        if (r21.g == false) goto L42;
    L51:
        r21.e();
        goto L42
    L52:
        Iterator<WidgetRun> r22 = this.e.iterator();
    L54:
        if (r22.hasNext() == false) goto L73;
        WidgetRun r23 = r22.next();
        if (r23.f != r11) goto L54;
        if (r111 == true) goto L63;
        if (r23.b == this.a) goto L54;
    L63:
        if (r23.h.j == false) goto L64;
        if (r23.i.j == false) goto L64;
        if ((r23 instanceof c) == true) goto L54;
        if (r23.e.j == true) goto L54;
    L64:
        r0 = false;
    L73:
        this.a.D0(r1);
        this.a.U0(r3);
        return r0;
    L30:
        if (r19 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) goto L31;
    L37:
        r111 = false;
        goto L40
    L32:
        ConstraintWidget.DimensionBehaviour r24 = r18.U[1];
        if (r24 != ConstraintWidget.DimensionBehaviour.FIXED) goto L35;
    L38:
        int r112 = r18.y() + r5;
        this.a.f.i.d(r112);
        this.a.f.e.d(r112 - r5);
        goto L39
    L35:
        if (r24 != ConstraintWidget.DimensionBehaviour.MATCH_PARENT) goto L37;
        goto L37
    }

    public void j() {
        this.b = true;
    }

    public void k() {
        this.c = true;
    }

    public void m() {
        Iterator<ConstraintWidget> r0 = this.a.N0.iterator();
    L4:
        if (r0.hasNext() == false) goto L45;
        ConstraintWidget r1 = r0.next();
        if (r1.a == true) goto L4;
        ConstraintWidget.DimensionBehaviour[] r2 = r1.U;
        boolean r3 = false;
        ConstraintWidget.DimensionBehaviour r8 = r2[0];
        ConstraintWidget.DimensionBehaviour r10 = r2[1];
        int r4 = r1.p;
        int r5 = r1.q;
        ConstraintWidget.DimensionBehaviour r6 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (r8 != r6) goto L11;
    L15:
        boolean r7 = true;
    L16:
        if (r10 != r6) goto L18;
    L20:
        r3 = true;
    L21:
        f r9 = r1.e.e;
        boolean r11 = r9.j;
        f r12 = r1.f.e;
        boolean r13 = r12.j;
        if (r11 == false) goto L26;
        if (r13 == false) goto L26;
        ConstraintWidget.DimensionBehaviour r14 = ConstraintWidget.DimensionBehaviour.FIXED;
        l(r1, r14, r9.g, r14, r12.g);
    L25:
        r1.a = true;
    L41:
        if (r1.a == false) goto L4;
        f r15 = r1.f.l;
        if (r15 == null) goto L4;
        r15.d(r1.q());
    L26:
        if (r11 == false) goto L34;
        if (r3 == false) goto L34;
        l(r1, ConstraintWidget.DimensionBehaviour.FIXED, r9.g, r6, r12.g);
        if (r10 != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) goto L32;
        f r16 = r1.f.e;
        int r17 = r1.y();
    L31:
        r16.m = r17;
        goto L41
    L32:
        f r18 = r1.f.e;
        int r19 = r1.y();
    L33:
        r18.d(r19);
    L34:
        if (r13 == false) goto L41;
        if (r7 == false) goto L41;
        l(r1, r6, r9.g, ConstraintWidget.DimensionBehaviour.FIXED, r12.g);
        if (r8 != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) goto L39;
        r16 = r1.e.e;
        r17 = r1.U();
        goto L31
    L39:
        r18 = r1.e.e;
        r19 = r1.U();
        goto L33
    L18:
        if (r10 != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) goto L21;
        if (r5 != 1) goto L21;
    L11:
        if (r8 != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) goto L14;
        if (r4 == 1) goto L15;
    L14:
        r7 = false;
        goto L16
    }

    public void n(b.InterfaceC0031b r1) {
        this.g = r1;
    }
}
