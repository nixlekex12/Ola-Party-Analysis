package androidx.constraintlayout.motion.widget;

import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class n {
    private l[] A;
    private int B;
    View a;
    int b;
    String c;
    private int d;
    private p e;
    private p f;
    private m g;
    private m h;
    private androidx.constraintlayout.motion.utils.b[] i;
    private androidx.constraintlayout.motion.utils.b j;
    float k;
    float l;
    float m;
    private int[] n;
    private double[] o;
    private double[] p;
    private String[] q;
    private int[] r;
    private int s;
    private float[] t;
    private ArrayList<p> u;
    private float[] v;
    private ArrayList<c> w;
    private HashMap<String, s> x;
    private HashMap<String, r> y;
    private HashMap<String, g> z;

    n(View r2) {
        this.d = -1;
        this.e = new p();
        this.f = new p();
        this.g = new m();
        this.h = new m();
        this.k = Float.NaN;
        this.l = 0.0f;
        this.m = 1.0f;
        this.s = 4;
        this.t = new float[4];
        this.u = new ArrayList();
        this.v = new float[1];
        this.w = new ArrayList();
        this.B = c.f;
        u(r2);
    }

    private float f(float r11, float[] r12) {
        float r0 = 0.0f;
        float r1 = 1.0f;
        if (r12 == null) goto L5;
        r12[0] = 1.0f;
    L15:
        androidx.constraintlayout.motion.utils.c r3 = this.e.a;
        float r4 = Float.NaN;
        Iterator<p> r5 = this.u.iterator();
    L17:
        if (r5.hasNext() == false) goto L26;
        p r6 = r5.next();
        androidx.constraintlayout.motion.utils.c r7 = r6.a;
        if (r7 == null) goto L17;
        float r8 = r6.c;
        if (r8 < r11) goto L22;
        if (Float.isNaN(r4) == false) goto L17;
        r4 = r6.c;
        goto L17
    L22:
        r3 = r7;
        r0 = r8;
        goto L17
    L26:
        if (r3 != null) goto L28;
    L34:
        return r11;
    L28:
        if (Float.isNaN(r4) == true) goto L31;
        r1 = r4;
    L31:
        float r2 = r1 - r0;
        double r9 = (r11 - r0) / r2;
        r11 = (((float) r3.a(r9)) * r2) + r0;
        if (r12 == null) goto L34;
        r12[0] = (float) r3.b(r9);
        goto L34
    L5:
        float r10 = this.m;
        if (r10 == 1.0d) goto L15;
        float r13 = this.l;
        if (r11 >= r13) goto L11;
        r11 = 0.0f;
    L11:
        if (r11 <= r13) goto L15;
        if (r11 >= 1.0d) goto L15;
        r11 = (r11 - r13) * r10;
        goto L15
    }

    private float m() {
        float[] r1 = new float[2];
        float r2 = 1.0f / 99;
        double r4 = 0.0d;
        double r8 = 0.0d;
        int r10 = 0;
        float r11 = 0.0f;
    L4:
        if (r10 >= 100) goto L27;
        float r12 = r10 * r2;
        double r13 = r12;
        androidx.constraintlayout.motion.utils.c r15 = this.e.a;
        float r16 = Float.NaN;
        Iterator<p> r3 = this.u.iterator();
        float r17 = 0.0f;
    L7:
        if (r3.hasNext() == false) goto L17;
        p r6 = r3.next();
        androidx.constraintlayout.motion.utils.c r7 = r6.a;
        float r19 = r2;
        if (r7 == null) goto L16;
        float r5 = r6.c;
        if (r5 >= r12) goto L14;
        r17 = r5;
        r15 = r7;
        goto L16
    L14:
        if (Float.isNaN(r16) == false) goto L16;
        r16 = r6.c;
    L16:
        r2 = r19;
        goto L7
    L17:
        float r110 = r2;
        if (r15 != null) goto L20;
    L23:
        this.i[0].d(r13, this.o);
        this.e.f(this.n, this.o, r1, 0);
        if (r10 <= 0) goto L26;
        r11 = (float) (((double) r11) + Math.hypot(r8 - ((double) r1[1]), r4 - ((double) r1[0])));
    L26:
        r4 = r1[0];
        r8 = r1[1];
        r10 = r10 + 1;
        r2 = r110;
        goto L4
    L20:
        if (Float.isNaN(r16) == false) goto L22;
        r16 = 1.0f;
    L22:
        float r18 = r16 - r17;
        r13 = (((float) r15.a((r12 - r17) / r18)) * r18) + r17;
        goto L23
    L27:
        return r11;
    }

    private void n(p r4) {
        int r0 = Collections.binarySearch(this.u, r4);
        if (r0 != 0) goto L5;
        Log.e("MotionController", " KeyPath positon \"" + r4.d + "\" outside of range");
    L5:
        this.u.add((-r0) - 1, r4);
    }

    private void p(p r5) {
        r5.s((int) this.a.getX(), (int) this.a.getY(), this.a.getWidth(), this.a.getHeight());
    }

    void a(c r2) {
        this.w.add(r2);
    }

    void b(ArrayList<c> r2) {
        this.w.addAll(r2);
    }

    int c(float[] r8, int[] r9) {
        if (r8 == null) goto L16;
        double[] r1 = this.i[0].h();
        if (r9 == null) goto L10;
        Iterator<p> r2 = this.u.iterator();
        int r3 = 0;
    L8:
        if (r2.hasNext() == false) goto L10;
        r9[r3] = r2.next().n;
        r3 = r3 + 1;
    L10:
        int r10 = 0;
        int r4 = 0;
    L12:
        if (r10 >= r1.length) goto L15;
        this.i[0].d(r1[r10], this.o);
        this.e.f(this.n, this.o, r8, r4);
        r4 = r4 + 2;
        r10 = r10 + 1;
        goto L12
    L15:
        return r4 / 2;
    L16:
        return 0;
    }

    void d(float[] r22, int r23) {
        int r2 = r23;
        float r4 = 1.0f;
        float r3 = 1.0f / (r2 - 1);
        HashMap<String, r> r5 = this.y;
        g r7 = null;
        if (r5 != null) goto L5;
        r r6 = null;
    L6:
        HashMap<String, r> r8 = this.y;
        if (r8 != null) goto L9;
        r r9 = null;
    L10:
        HashMap<String, g> r10 = this.z;
        if (r10 != null) goto L13;
        g r11 = null;
    L14:
        HashMap<String, g> r12 = this.z;
        if (r12 == null) goto L18;
        r7 = r12.get("translationY");
    L18:
        int r13 = 0;
    L19:
        if (r13 >= r2) goto L64;
        float r14 = r13 * r3;
        float r15 = this.m;
        if (r15 == r4) goto L30;
        float r16 = this.l;
        if (r14 >= r16) goto L26;
        r14 = 0.0f;
    L26:
        if (r14 <= r16) goto L30;
        r r17 = r6;
        if (r14 >= 1.0d) goto L31;
        r14 = (r14 - r16) * r15;
    L31:
        double r18 = r14;
        androidx.constraintlayout.motion.utils.c r19 = this.e.a;
        float r110 = Float.NaN;
        Iterator<p> r111 = this.u.iterator();
        float r112 = 0.0f;
    L33:
        if (r111.hasNext() == false) goto L43;
        p r113 = r111.next();
        androidx.constraintlayout.motion.utils.c r20 = r113.a;
        if (r20 == null) goto L33;
        float r21 = r113.c;
        if (r21 >= r14) goto L40;
        r112 = r21;
        r19 = r20;
        goto L33
    L40:
        if (Float.isNaN(r110) == false) goto L33;
        r110 = r113.c;
        goto L33
    L43:
        if (r19 != null) goto L45;
    L48:
        this.i[0].d(r18, this.o);
        androidx.constraintlayout.motion.utils.b r24 = this.j;
        if (r24 == null) goto L53;
        double[] r114 = this.o;
        if (r114.length <= 0) goto L53;
        r24.d(r18, r114);
    L53:
        int r115 = r13 * 2;
        this.e.f(this.n, this.o, r22, r115);
        if (r11 == null) goto L56;
        r22[r115] = r22[r115] + r11.a(r14);
    L58:
        r6 = r17;
    L59:
        if (r7 == null) goto L61;
        int r116 = r115 + 1;
        r22[r116] = r22[r116] + r7.a(r14);
    L63:
        r13 = r13 + 1;
        r2 = r23;
        r4 = 1.0f;
        goto L19
    L61:
        if (r9 == null) goto L63;
        int r117 = r115 + 1;
        r22[r117] = r22[r117] + r9.a(r14);
        goto L63
    L56:
        if (r17 == null) goto L58;
        r6 = r17;
        r22[r115] = r22[r115] + r6.a(r14);
        goto L59
    L45:
        if (Float.isNaN(r110) == false) goto L47;
        r110 = 1.0f;
    L47:
        float r118 = r110 - r112;
        r18 = (((float) r19.a((r14 - r112) / r118)) * r118) + r112;
    L30:
        r17 = r6;
        goto L31
    L64:
        return;
    L13:
        r11 = r10.get("translationX");
        goto L14
    L9:
        r9 = r8.get("translationY");
        goto L10
    L5:
        r6 = r5.get("translationX");
        goto L6
    }

    void e(float r4, float[] r5, int r6) {
        this.i[0].d(f(r4, null), this.o);
        this.e.i(this.n, this.o, r5, r6);
    }

    void g(float r12, float r13, float r14, float[] r15) {
        float r16 = f(r12, this.v);
        androidx.constraintlayout.motion.utils.b[] r0 = this.i;
        int r1 = 0;
        if (r0 == null) goto L16;
        double r2 = r16;
        r0[0].g(r2, this.p);
        this.i[0].d(r2, this.o);
        float r17 = this.v[0];
    L5:
        double[] r9 = this.p;
        if (r1 >= r9.length) goto L8;
        r9[r1] = r9[r1] * ((double) r17);
        r1 = r1 + 1;
        goto L5
    L8:
        androidx.constraintlayout.motion.utils.b r18 = this.j;
        if (r18 == null) goto L14;
        double[] r3 = this.o;
        if (r3.length <= 0) goto L19;
        r18.d(r2, r3);
        this.j.g(r2, this.p);
        this.e.t(r13, r14, r15, this.n, this.p, this.o);
        return;
    L19:
        return;
    L14:
        this.e.t(r13, r14, r15, this.n, r9, this.o);
        return;
    L16:
        p r19 = this.f;
        float r4 = r19.f;
        p r5 = this.e;
        float r6 = r4 - r5.f;
        float r7 = r19.g - r5.g;
        float r8 = (r19.h - r5.h) + r6;
        float r110 = (r19.i - r5.i) + r7;
        r15[0] = (r6 * (1.0f - r13)) + (r8 * r13);
        r15[1] = (r7 * (1.0f - r14)) + (r110 * r14);
    }

    public int h() {
        int r0 = this.e.b;
        Iterator<p> r1 = this.u.iterator();
    L4:
        if (r1.hasNext() == false) goto L7;
        r0 = Math.max(r0, r1.next().b);
        goto L4
    L7:
        return Math.max(r0, this.f.b);
    }

    float i() {
        return this.f.f;
    }

    float j() {
        return this.f.g;
    }

    p k(int r2) {
        return this.u.get(r2);
    }

    void l(float r19, int r20, int r21, float r22, float r23, float[] r24) {
        float r1 = f(r19, this.v);
        HashMap<String, r> r2 = this.y;
        g r4 = null;
        if (r2 != null) goto L5;
        r r3 = null;
    L6:
        HashMap<String, r> r5 = this.y;
        if (r5 != null) goto L9;
        r r6 = null;
    L10:
        HashMap<String, r> r7 = this.y;
        if (r7 != null) goto L13;
        r r8 = null;
    L14:
        HashMap<String, r> r9 = this.y;
        if (r9 != null) goto L17;
        r r10 = null;
    L18:
        HashMap<String, r> r11 = this.y;
        if (r11 != null) goto L21;
        r r12 = null;
    L22:
        HashMap<String, g> r13 = this.z;
        if (r13 != null) goto L25;
        g r14 = null;
    L26:
        HashMap<String, g> r15 = this.z;
        if (r15 != null) goto L29;
        g r16 = null;
    L30:
        HashMap<String, g> r17 = this.z;
        if (r17 != null) goto L33;
        g r18 = null;
    L34:
        HashMap<String, g> r110 = this.z;
        if (r110 != null) goto L37;
        g r111 = null;
    L38:
        HashMap<String, g> r112 = this.z;
        if (r112 == null) goto L42;
        r4 = r112.get("scaleY");
    L42:
        androidx.constraintlayout.motion.utils.h r113 = new androidx.constraintlayout.motion.utils.h();
        r113.b();
        r113.d(r8, r1);
        r113.h(r3, r6, r1);
        r113.f(r10, r12, r1);
        r113.c(r18, r1);
        r113.g(r14, r16, r1);
        r113.e(r111, r4, r1);
        androidx.constraintlayout.motion.utils.b r114 = this.j;
        if (r114 == null) goto L49;
        double[] r25 = this.o;
        if (r25.length <= 0) goto L47;
        double r26 = r1;
        r114.d(r26, r25);
        this.j.g(r26, this.p);
        this.e.t(r22, r23, r24, this.n, this.p, this.o);
    L47:
        r113.a(r22, r23, r20, r21, r24);
        return;
    L49:
        int r115 = 0;
        if (this.i == null) goto L57;
        double r27 = f(r1, this.v);
        this.i[0].g(r27, this.p);
        this.i[0].d(r27, this.o);
        float r28 = this.v[0];
    L52:
        double[] r29 = this.p;
        if (r115 >= r29.length) goto L55;
        r29[r115] = r29[r115] * ((double) r28);
        r115 = r115 + 1;
        goto L52
    L55:
        this.e.t(r22, r23, r24, this.n, r29, this.o);
        r113.a(r22, r23, r20, r21, r24);
        return;
    L57:
        p r116 = this.f;
        float r117 = r116.f;
        p r118 = this.e;
        float r119 = r117 - r118.f;
        g r120 = r4;
        float r0 = r116.g - r118.g;
        g r121 = r111;
        float r30 = (r116.h - r118.h) + r119;
        float r122 = (r116.i - r118.i) + r0;
        r24[0] = (r119 * (1.0f - r22)) + (r30 * r22);
        r24[1] = (r0 * (1.0f - r23)) + (r122 * r23);
        r113.b();
        r113.d(r8, r1);
        r113.h(r3, r6, r1);
        r113.f(r10, r12, r1);
        r113.c(r18, r1);
        r113.g(r14, r16, r1);
        r113.e(r121, r120, r1);
        r113.a(r22, r23, r20, r21, r24);
        return;
    L37:
        r111 = r110.get("scaleX");
        goto L38
    L33:
        r18 = r17.get("rotation");
        goto L34
    L29:
        r16 = r15.get("translationY");
        goto L30
    L25:
        r14 = r13.get("translationX");
        goto L26
    L21:
        r12 = r11.get("scaleY");
        goto L22
    L17:
        r10 = r9.get("scaleX");
        goto L18
    L13:
        r8 = r7.get("rotation");
        goto L14
    L9:
        r6 = r5.get("translationY");
        goto L10
    L5:
        r3 = r2.get("translationX");
        goto L6
    }

    boolean o(View r23, float r24, long r25, e r27) {
        float r12 = f(r24, null);
        HashMap<String, r> r2 = this.y;
        if (r2 == null) goto L8;
        Iterator<r> r3 = r2.values().iterator();
    L6:
        if (r3.hasNext() == false) goto L8;
        r3.next().f(r23, r12);
    L8:
        HashMap<String, s> r4 = this.x;
        if (r4 == null) goto L18;
        Iterator<s> r7 = r4.values().iterator();
        s.d r8 = null;
        boolean r9 = false;
    L12:
        if (r7.hasNext() == false) goto L17;
        s r1 = r7.next();
        if ((r1 instanceof s.d) == true) goto L15;
        r9 = r9 | r1.f(r23, r12, r25, r27);
        goto L12
    L15:
        r8 = (s.d) r1;
        goto L12
    L17:
        boolean r14 = r9;
    L19:
        androidx.constraintlayout.motion.utils.b[] r5 = this.i;
        if (r5 == null) goto L58;
        double r10 = r12;
        r5[0].d(r10, this.o);
        this.i[0].g(r10, this.p);
        androidx.constraintlayout.motion.utils.b r6 = this.j;
        if (r6 == null) goto L26;
        double[] r11 = this.o;
        if (r11.length <= 0) goto L26;
        r6.d(r10, r11);
        this.j.g(r10, this.p);
    L26:
        this.e.u(r23, this.n, this.o, this.p, null);
        HashMap<String, r> r13 = this.y;
        if (r13 == null) goto L34;
        Iterator<r> r16 = r13.values().iterator();
    L30:
        if (r16.hasNext() == false) goto L34;
        r r15 = r16.next();
        if ((r15 instanceof r.d) == false) goto L30;
        double[] r17 = this.p;
        ((r.d) r15).i(r23, r12, r17[0], r17[1]);
    L34:
        if (r8 == null) goto L37;
        double[] r18 = this.p;
        r14 = r8.j(r23, r27, r12, r25, r18[0], r18[1]) | r14;
    L37:
        int r19 = 1;
    L38:
        androidx.constraintlayout.motion.utils.b[] r20 = this.i;
        if (r19 >= r20.length) goto L41;
        r20[r19].e(r10, this.t);
        this.e.m.get(this.q[r19 - 1]).i(r23, this.t);
        r19 = r19 + 1;
        goto L38
    L41:
        m r21 = this.g;
        if (r21.b != 0) goto L53;
        if (r12 > 0.0f) goto L47;
    L45:
        r23.setVisibility(r21.c);
        goto L53
    L47:
        if (r12 < 1.0f) goto L50;
        r21 = this.h;
        goto L45
    L50:
        if (this.h.c == r21.c) goto L53;
        r23.setVisibility(0);
    L53:
        if (this.A == null) goto L64;
        int r22 = 0;
    L55:
        l[] r26 = this.A;
        if (r22 >= r26.length) goto L64;
        r26[r22].r(r12, r23);
        r22 = r22 + 1;
    L64:
        HashMap<String, g> r28 = this.z;
        if (r28 == null) goto L73;
        Iterator<g> r29 = r28.values().iterator();
    L68:
        if (r29.hasNext() == false) goto L73;
        g r30 = r29.next();
        if ((r30 instanceof g.f) == true) goto L71;
        r30.f(r23, r12);
        goto L68
    L71:
        double[] r31 = this.p;
        ((g.f) r30).j(r23, r12, r31[0], r31[1]);
    L73:
        return r14;
    L58:
        p r32 = this.e;
        float r33 = r32.f;
        p r34 = this.f;
        float r35 = r33 + ((r34.f - r33) * r12);
        float r36 = r32.g;
        float r37 = r36 + ((r34.g - r36) * r12);
        float r38 = r32.h;
        float r39 = r34.h;
        float r40 = r32.i;
        float r41 = r34.i;
        float r42 = r35 + 0.5f;
        int r110 = (int) r42;
        float r43 = r37 + 0.5f;
        int r44 = (int) r43;
        int r45 = (int) (r42 + (((r39 - r38) * r12) + r38));
        int r46 = (int) (r43 + (((r41 - r40) * r12) + r40));
        int r47 = r45 - r110;
        int r48 = r46 - r44;
        if (r39 == r38) goto L61;
    L62:
        r23.measure(View.MeasureSpec.makeMeasureSpec(r47, 1073741824), View.MeasureSpec.makeMeasureSpec(r48, 1073741824));
    L63:
        r23.layout(r110, r44, r45, r46);
        goto L64
    L61:
        if (r41 == r40) goto L63;
    L18:
        r8 = null;
        r14 = false;
        goto L19
    }

    void q(ConstraintWidget r6, androidx.constraintlayout.widget.b r7) {
        p r0 = this.f;
        r0.c = 1.0f;
        r0.d = 1.0f;
        p(r0);
        this.f.s(r6.V(), r6.W(), r6.U(), r6.y());
        this.f.a(r7.y(this.b));
        this.h.i(r6, r7, this.b);
    }

    public void r(int r1) {
        this.B = r1;
    }

    void s(View r6) {
        p r0 = this.e;
        r0.c = 0.0f;
        r0.d = 0.0f;
        r0.s(r6.getX(), r6.getY(), r6.getWidth(), r6.getHeight());
        this.g.h(r6);
    }

    void t(ConstraintWidget r6, androidx.constraintlayout.widget.b r7) {
        p r0 = this.e;
        r0.c = 0.0f;
        r0.d = 0.0f;
        p(r0);
        this.e.s(r6.V(), r6.W(), r6.U(), r6.y());
        androidx.constraintlayout.widget.b.a r1 = r7.y(this.b);
        this.e.a(r1);
        this.k = r1.c.f;
        this.g.i(r6, r7, this.b);
    }

    public String toString() {
        return " start: x: " + this.e.f + " y: " + this.e.g + " end: x: " + this.f.f + " y: " + this.f.g;
    }

    public void u(View r2) {
        this.a = r2;
        this.b = r2.getId();
        ViewGroup.LayoutParams r3 = r2.getLayoutParams();
        if ((r3 instanceof ConstraintLayout.LayoutParams) == false) goto L6;
        this.c = ((ConstraintLayout.LayoutParams) r3).a();
        return;
    }

    public void v(int r17, int r18, float r19, long r20) {
        new HashSet();
        HashSet<String> r1 = new HashSet();
        HashSet<String> r2 = new HashSet();
        HashSet<String> r3 = new HashSet();
        HashMap<String, Integer> r4 = new HashMap();
        int r5 = this.B;
        if (r5 == c.f) goto L5;
        this.e.l = r5;
    L5:
        this.g.f(this.h, r2);
        ArrayList<c> r6 = this.w;
        if (r6 == null) goto L27;
        Iterator<c> r7 = r6.iterator();
        ArrayList r8 = null;
    L9:
        if (r7.hasNext() == false) goto L28;
        c r9 = r7.next();
        if ((r9 instanceof i) == true) goto L12;
        if ((r9 instanceof f) == true) goto L17;
        if ((r9 instanceof k) == true) goto L20;
        if ((r9 instanceof l) == true) goto L23;
        r9.e(r4);
        r9.b(r2);
        goto L9
    L23:
        if (r8 != null) goto L25;
        r8 = new ArrayList();
    L25:
        r8.add((l) r9);
        goto L9
    L20:
        r9.b(r1);
        goto L9
    L17:
        r9.b(r3);
        goto L9
    L12:
        i r10 = (i) r9;
        n(new p(r17, r18, r10, this.e, this.f));
        int r11 = r10.g;
        if (r11 == c.f) goto L9;
        this.d = r11;
    L28:
        char r12 = 0;
        if (r8 == null) goto L31;
        this.A = (l[]) r8.toArray(new l[0]);
    L31:
        char r13 = 1;
        if (r2.isEmpty() == true) goto L69;
        this.y = new HashMap();
        Iterator<String> r14 = r2.iterator();
    L35:
        if (r14.hasNext() == false) goto L52;
        String r15 = r14.next();
        if (r15.startsWith("CUSTOM,") == false) goto L48;
        SparseArray r16 = new SparseArray();
        String r110 = r15.split(",")[1];
        Iterator<c> r111 = this.w.iterator();
    L40:
        if (r111.hasNext() == false) goto L47;
        c r112 = r111.next();
        HashMap<String, ConstraintAttribute> r21 = r112.e;
        if (r21 == null) goto L40;
        ConstraintAttribute r22 = r21.get(r110);
        if (r22 == null) goto L40;
        r16.append(r112.a, r22);
        goto L40
    L47:
        r r23 = r.c(r15, r16);
    L49:
        if (r23 == null) goto L35;
        r23.g(r15);
        this.y.put(r15, r23);
        goto L35
    L48:
        r23 = r.d(r15);
        goto L49
    L52:
        ArrayList<c> r24 = this.w;
        if (r24 == null) goto L60;
        Iterator<c> r25 = r24.iterator();
    L56:
        if (r25.hasNext() == false) goto L60;
        c r26 = r25.next();
        if ((r26 instanceof d) == false) goto L56;
        r26.a(this.y);
    L60:
        this.g.a(this.y, 0);
        this.h.a(this.y, 100);
        Iterator<String> r27 = this.y.keySet().iterator();
    L62:
        if (r27.hasNext() == false) goto L69;
        String r28 = r27.next();
        if (r4.containsKey(r28) == false) goto L66;
        int r113 = r4.get(r28).intValue();
    L67:
        this.y.get(r28).h(r113);
        goto L62
    L66:
        r113 = 0;
    L69:
        if (r1.isEmpty() == false) goto L71;
    L111:
        int r29 = 2;
        int r30 = this.u.size() + 2;
        p[] r31 = new p[r30];
        r31[0] = this.e;
        r31[r30 - 1] = this.f;
        if (this.u.size() > 0) goto L114;
    L116:
        Iterator<p> r32 = this.u.iterator();
        int r33 = 1;
    L118:
        if (r32.hasNext() == false) goto L120;
        r31[r33] = r32.next();
        r33 = r33 + 1;
        goto L118
    L120:
        HashSet r34 = new HashSet();
        Iterator<String> r114 = this.f.m.keySet().iterator();
    L122:
        if (r114.hasNext() == false) goto L128;
        String r115 = r114.next();
        if (this.e.m.containsKey(r115) == false) goto L122;
        if (r2.contains("CUSTOM," + r115) == true) goto L122;
        r34.add(r115);
        goto L122
    L128:
        String[] r35 = (String[]) r34.toArray(new String[0]);
        this.q = r35;
        this.r = new int[r35.length];
        int r36 = 0;
    L129:
        String[] r37 = this.q;
        if (r36 >= r37.length) goto L139;
        String r38 = r37[r36];
        this.r[r36] = 0;
        int r39 = 0;
    L132:
        if (r39 >= r30) goto L137;
        if (r31[r39].m.containsKey(r38) == true) goto L135;
        r39 = r39 + 1;
        goto L132
    L135:
        int[] r116 = this.r;
        r116[r36] = r116[r36] + r31[r39].m.get(r38).f();
    L137:
        r36 = r36 + 1;
        goto L129
    L139:
        if (r31[0].l == c.f) goto L141;
        boolean r40 = true;
    L142:
        int r41 = 18 + r37.length;
        boolean[] r42 = new boolean[r41];
        int r43 = 1;
    L143:
        if (r43 >= r30) goto L145;
        r31[r43].d(r31[r43 - 1], r42, this.q, r40);
        r43 = r43 + 1;
        goto L143
    L145:
        int r44 = 1;
        int r45 = 0;
    L146:
        if (r44 >= r41) goto L151;
        if (r42[r44] == false) goto L150;
        r45 = r45 + 1;
    L150:
        r44 = r44 + 1;
        goto L146
    L151:
        int[] r46 = new int[r45];
        this.n = r46;
        this.o = new double[r46.length];
        this.p = new double[r46.length];
        int r47 = 1;
        int r48 = 0;
    L152:
        if (r47 >= r41) goto L157;
        if (r42[r47] == false) goto L156;
        this.n[r48] = r47;
        r48 = r48 + 1;
    L156:
        r47 = r47 + 1;
        goto L152
    L157:
        double[][] r49 = (double[][]) Array.newInstance(Double.TYPE, new int[]{r30, this.n.length});
        double[] r50 = new double[r30];
        int r51 = 0;
    L158:
        if (r51 >= r30) goto L160;
        r31[r51].e(r49[r51], this.n);
        r50[r51] = r31[r51].c;
        r51 = r51 + 1;
        goto L158
    L160:
        int r52 = 0;
    L161:
        int[] r53 = this.n;
        if (r52 >= r53.length) goto L169;
        if (r53[r52] >= p.q.length) goto L168;
        String r54 = p.q[this.n[r52]] + " [";
        int r117 = 0;
    L166:
        if (r117 >= r30) goto L168;
        r54 = r54 + r49[r117][r52];
        r117 = r117 + 1;
    L168:
        r52 = r52 + 1;
        goto L161
    L169:
        this.i = new androidx.constraintlayout.motion.utils.b[this.q.length + 1];
        int r55 = 0;
    L170:
        String[] r56 = this.q;
        if (r55 >= r56.length) goto L181;
        String r57 = r56[r55];
        int r118 = 0;
        double[] r119 = null;
        int r120 = 0;
        double[][] r121 = null;
    L173:
        if (r118 >= r30) goto L180;
        if (r31[r118].o(r57) == false) goto L179;
        if (r121 != null) goto L178;
        r119 = new double[r30];
        int[] r122 = new int[r29];
        r122[r13] = r31[r118].h(r57);
        r122[r12] = r30;
        r121 = (double[][]) Array.newInstance(Double.TYPE, r122);
    L178:
        p r123 = r31[r118];
        r119[r120] = r123.c;
        r123.g(r57, r121[r120], 0);
        r120 = r120 + 1;
    L179:
        r118 = r118 + 1;
        r29 = 2;
        r12 = 0;
        r13 = 1;
        goto L173
    L180:
        r55 = r55 + 1;
        this.i[r55] = androidx.constraintlayout.motion.utils.b.a(this.d, Arrays.copyOf(r119, r120), (double[][]) Arrays.copyOf(r121, r120));
        r29 = 2;
        r12 = 0;
        r13 = 1;
        goto L170
    L181:
        this.i[0] = androidx.constraintlayout.motion.utils.b.a(this.d, r50, r49);
        if (r31[0].l == c.f) goto L187;
        int[] r58 = new int[r30];
        double[] r59 = new double[r30];
        double[][] r60 = (double[][]) Array.newInstance(Double.TYPE, new int[]{r30, 2});
        int r61 = 0;
    L184:
        if (r61 >= r30) goto L186;
        p r62 = r31[r61];
        r58[r61] = r62.l;
        r59[r61] = r62.c;
        double[] r63 = r60[r61];
        r63[0] = r62.f;
        r63[1] = r62.g;
        r61 = r61 + 1;
        goto L184
    L186:
        this.j = androidx.constraintlayout.motion.utils.b.b(r58, r59, r60);
    L187:
        float r64 = Float.NaN;
        this.z = new HashMap();
        if (this.w == null) goto L211;
        Iterator<String> r65 = r3.iterator();
    L191:
        if (r65.hasNext() == false) goto L201;
        String r66 = r65.next();
        g r67 = g.c(r66);
        if (r67 == null) goto L191;
        if (r67.i() == true) goto L198;
    L200:
        r67.g(r66);
        this.z.put(r66, r67);
        goto L191
    L198:
        if (Float.isNaN(r64) == false) goto L200;
        r64 = m();
        goto L200
    L201:
        Iterator<c> r68 = this.w.iterator();
    L203:
        if (r68.hasNext() == false) goto L207;
        c r69 = r68.next();
        if ((r69 instanceof f) == false) goto L203;
        ((f) r69).O(this.z);
        goto L203
    L207:
        Iterator<g> r70 = this.z.values().iterator();
    L209:
        if (r70.hasNext() == false) goto L310;
        r70.next().h(r64);
        goto L209
    L310:
        return;
    L211:
        return;
    L141:
        r40 = false;
        goto L142
    L114:
        if (this.d != (-1)) goto L116;
        this.d = 0;
        goto L116
    L71:
        if (this.x != null) goto L73;
        this.x = new HashMap();
    L73:
        Iterator<String> r71 = r1.iterator();
    L75:
        if (r71.hasNext() == false) goto L95;
        String r72 = r71.next();
        if (this.x.containsKey(r72) == true) goto L75;
        if (r72.startsWith("CUSTOM,") == false) goto L91;
        SparseArray r73 = new SparseArray();
        String r124 = r72.split(",")[1];
        Iterator<c> r125 = this.w.iterator();
    L83:
        if (r125.hasNext() == false) goto L90;
        c r126 = r125.next();
        HashMap<String, ConstraintAttribute> r127 = r126.e;
        if (r127 == null) goto L83;
        ConstraintAttribute r128 = r127.get(r124);
        if (r128 == null) goto L83;
        r73.append(r126.a, r128);
        goto L83
    L90:
        s r74 = s.c(r72, r73);
    L92:
        if (r74 == null) goto L75;
        r74.h(r72);
        this.x.put(r72, r74);
        goto L75
    L91:
        r74 = s.d(r72, r20);
        goto L92
    L95:
        ArrayList<c> r75 = this.w;
        if (r75 == null) goto L103;
        Iterator<c> r76 = r75.iterator();
    L99:
        if (r76.hasNext() == false) goto L103;
        c r77 = r76.next();
        if ((r77 instanceof k) == false) goto L99;
        ((k) r77).M(this.x);
    L103:
        Iterator<String> r78 = this.x.keySet().iterator();
    L105:
        if (r78.hasNext() == false) goto L111;
        String r79 = r78.next();
        if (r4.containsKey(r79) == false) goto L109;
        int r80 = r4.get(r79).intValue();
    L110:
        this.x.get(r79).i(r80);
        goto L105
    L109:
        r80 = 0;
        goto L110
    L27:
        r8 = null;
        goto L28
    }
}
