package androidx.constraintlayout.motion.widget;

import android.util.Log;
import android.view.View;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
class m implements Comparable<m> {
    static String[] D;
    int A;
    double[] B;
    double[] C;
    private float a;
    int b;
    int c;
    private boolean d;
    private float f;
    private float g;
    private float h;
    public float i;
    private float j;
    private float k;
    private float l;
    private float m;
    private float n;
    private float o;
    private float p;
    private androidx.constraintlayout.motion.utils.c q;
    private int r;
    private float s;
    private float t;
    private float u;
    private float v;
    private float w;
    private float x;
    private float y;
    LinkedHashMap<String, ConstraintAttribute> z;

    static {
        D = new String[]{"position", "x", "y", "width", "height", "pathRotate"};
    }

    public m() {
        this.a = 1.0f;
        this.j = 1.0f;
        this.k = 1.0f;
        this.l = Float.NaN;
        this.m = Float.NaN;
        this.x = Float.NaN;
        this.y = Float.NaN;
        this.z = new LinkedHashMap();
        this.A = 0;
        this.B = new double[18];
        this.C = new double[18];
    }

    private boolean e(float r4, float r5) {
        if (Float.isNaN(r4) == true) goto L13;
        if (Float.isNaN(r5) == true) goto L13;
        if (Math.abs(r4 - r5) > 1.0E-6f) goto L17;
        return false;
    L17:
        return true;
    L13:
        if (Float.isNaN(r4) != Float.isNaN(r5)) goto L18;
        return false;
    L18:
        return true;
    }

    public void a(HashMap<String, r> r8, int r9) {
        Iterator<String> r0 = r8.keySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L135;
        String r1 = r0.next();
        r r2 = r8.get(r1);
        r1.hashCode();
        byte r3 = -1;
        switch(r1.hashCode()) {
            case -1249320806: goto L61;
            case -1249320805: goto L57;
            case -1225497657: goto L53;
            case -1225497656: goto L49;
            case -1225497655: goto L45;
            case -1001078227: goto L41;
            case -908189618: goto L37;
            case -908189617: goto L33;
            case -760884510: goto L29;
            case -760884509: goto L25;
            case -40300674: goto L21;
            case -4379043: goto L17;
            case 37232917: goto L13;
            case 92909918: goto L9;
            default: goto L64;
        };
    L64:
        float r4 = 1.0f;
        float r6 = 0.0f;
        switch(r3) {
            case 0: goto L132;
            case 1: goto L128;
            case 2: goto L124;
            case 3: goto L120;
            case 4: goto L116;
            case 5: goto L112;
            case 6: goto L108;
            case 7: goto L104;
            case 8: goto L100;
            case 9: goto L96;
            case 10: goto L92;
            case 11: goto L87;
            case 12: goto L83;
            case 13: goto L78;
            default: goto L67;
        };
    L78:
        if (Float.isNaN(this.a) == true) goto L81;
        r4 = this.a;
    L81:
        r2.e(r9, r4);
        goto L4
    L83:
        if (Float.isNaN(this.x) == true) goto L90;
        r6 = this.x;
    L90:
        r2.e(r9, r6);
        goto L4
    L87:
        if (Float.isNaN(this.f) == true) goto L90;
        r6 = this.f;
        goto L90
    L92:
        if (Float.isNaN(this.g) == true) goto L90;
        r6 = this.g;
        goto L90
    L96:
        if (Float.isNaN(this.m) == true) goto L90;
        r6 = this.m;
        goto L90
    L100:
        if (Float.isNaN(this.l) == true) goto L90;
        r6 = this.l;
        goto L90
    L104:
        if (Float.isNaN(this.k) == true) goto L81;
        r4 = this.k;
        goto L81
    L108:
        if (Float.isNaN(this.j) == true) goto L81;
        r4 = this.j;
        goto L81
    L112:
        if (Float.isNaN(this.y) == true) goto L90;
        r6 = this.y;
        goto L90
    L116:
        if (Float.isNaN(this.p) == true) goto L90;
        r6 = this.p;
        goto L90
    L120:
        if (Float.isNaN(this.o) == true) goto L90;
        r6 = this.o;
        goto L90
    L124:
        if (Float.isNaN(this.n) == true) goto L90;
        r6 = this.n;
        goto L90
    L128:
        if (Float.isNaN(this.i) == true) goto L90;
        r6 = this.i;
        goto L90
    L132:
        if (Float.isNaN(this.h) == true) goto L90;
        r6 = this.h;
        goto L90
    L67:
        if (r1.startsWith("CUSTOM") == false) goto L76;
        String r5 = r1.split(",")[1];
        if (this.z.containsKey(r5) == false) goto L75;
        ConstraintAttribute r7 = this.z.get(r5);
        if ((r2 instanceof r.b) == true) goto L72;
        String r10 = r1 + " splineSet not a CustomSet frame = " + r9 + ", value" + r7.d() + r2;
    L74:
        Log.e("MotionPaths", r10);
        goto L4
    L72:
        ((r.b) r2).i(r9, r7);
        goto L4
    L75:
        r10 = "UNKNOWN customName " + r5;
        goto L74
    L76:
        r10 = "UNKNOWN spline " + r1;
        goto L74
    L9:
        if (r1.equals("alpha") == false) goto L64;
        r3 = 13;
        goto L64
    L13:
        if (r1.equals("transitionPathRotate") == false) goto L64;
        r3 = 12;
        goto L64
    L17:
        if (r1.equals("elevation") == false) goto L64;
        r3 = 11;
        goto L64
    L21:
        if (r1.equals("rotation") == false) goto L64;
        r3 = 10;
        goto L64
    L25:
        if (r1.equals("transformPivotY") == false) goto L64;
        r3 = 9;
        goto L64
    L29:
        if (r1.equals("transformPivotX") == false) goto L64;
        r3 = 8;
        goto L64
    L33:
        if (r1.equals("scaleY") == false) goto L64;
        r3 = 7;
        goto L64
    L37:
        if (r1.equals("scaleX") == false) goto L64;
        r3 = 6;
        goto L64
    L41:
        if (r1.equals("progress") == false) goto L64;
        r3 = 5;
        goto L64
    L45:
        if (r1.equals("translationZ") == false) goto L64;
        r3 = 4;
        goto L64
    L49:
        if (r1.equals("translationY") == false) goto L64;
        r3 = 3;
        goto L64
    L53:
        if (r1.equals("translationX") == false) goto L64;
        r3 = 2;
        goto L64
    L57:
        if (r1.equals("rotationY") == false) goto L64;
        r3 = 1;
        goto L64
    L61:
        if (r1.equals("rotationX") == false) goto L64;
        r3 = 0;
        goto L64
    }

    public void b(View r2) {
        this.c = r2.getVisibility();
        if (r2.getVisibility() == 0) goto L5;
        float r0 = 0.0f;
    L6:
        this.a = r0;
        this.d = false;
        this.f = r2.getElevation();
        this.g = r2.getRotation();
        this.h = r2.getRotationX();
        this.i = r2.getRotationY();
        this.j = r2.getScaleX();
        this.k = r2.getScaleY();
        this.l = r2.getPivotX();
        this.m = r2.getPivotY();
        this.n = r2.getTranslationX();
        this.o = r2.getTranslationY();
        this.p = r2.getTranslationZ();
        return;
    L5:
        r0 = r2.getAlpha();
        goto L6
    }

    public void c(androidx.constraintlayout.widget.b.a r6) {
        androidx.constraintlayout.widget.b.d r0 = r6.b;
        int r1 = r0.c;
        this.b = r1;
        int r2 = r0.b;
        this.c = r2;
        if (r2 == 0) goto L6;
        if (r1 != 0) goto L6;
        float r3 = 0.0f;
    L7:
        this.a = r3;
        androidx.constraintlayout.widget.b.e r4 = r6.e;
        this.d = r4.l;
        this.f = r4.m;
        this.g = r4.b;
        this.h = r4.c;
        this.i = r4.d;
        this.j = r4.e;
        this.k = r4.f;
        this.l = r4.g;
        this.m = r4.h;
        this.n = r4.i;
        this.o = r4.j;
        this.p = r4.k;
        this.q = androidx.constraintlayout.motion.utils.c.c(r6.c.c);
        androidx.constraintlayout.widget.b.c r5 = r6.c;
        this.x = r5.g;
        this.r = r5.e;
        this.y = r6.b.e;
        Iterator<String> r7 = r6.f.keySet().iterator();
    L9:
        if (r7.hasNext() == false) goto L13;
        String r8 = r7.next();
        ConstraintAttribute r9 = r6.f.get(r8);
        if (r9.c() == ConstraintAttribute.AttributeType.STRING_TYPE) goto L9;
        this.z.put(r8, r9);
        goto L9
    L13:
        return;
    L6:
        r3 = r0.d;
        goto L7
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(m r1) {
        return d(r1);
    }

    public int d(m r2) {
        return Float.compare(this.s, r2.s);
    }

    void f(m r5, HashSet<String> r6) {
        if (e(this.a, r5.a) == false) goto L6;
        r6.add("alpha");
    L6:
        if (e(this.f, r5.f) == false) goto L8;
        r6.add("elevation");
    L8:
        int r0 = this.c;
        int r2 = r5.c;
        if (r0 == r2) goto L16;
        if (this.b != 0) goto L16;
        if (r0 == 0) goto L14;
        if (r2 != 0) goto L16;
    L14:
        r6.add("alpha");
    L16:
        if (e(this.g, r5.g) == false) goto L19;
        r6.add("rotation");
    L19:
        if (Float.isNaN(this.x) == true) goto L21;
    L22:
        r6.add("transitionPathRotate");
    L24:
        if (Float.isNaN(this.y) == true) goto L26;
    L27:
        r6.add("progress");
    L29:
        if (e(this.h, r5.h) == false) goto L32;
        r6.add("rotationX");
    L32:
        if (e(this.i, r5.i) == false) goto L35;
        r6.add("rotationY");
    L35:
        if (e(this.l, r5.l) == false) goto L38;
        r6.add("transformPivotX");
    L38:
        if (e(this.m, r5.m) == false) goto L41;
        r6.add("transformPivotY");
    L41:
        if (e(this.j, r5.j) == false) goto L44;
        r6.add("scaleX");
    L44:
        if (e(this.k, r5.k) == false) goto L47;
        r6.add("scaleY");
    L47:
        if (e(this.n, r5.n) == false) goto L50;
        r6.add("translationX");
    L50:
        if (e(this.o, r5.o) == false) goto L53;
        r6.add("translationY");
    L53:
        if (e(this.p, r5.p) == false) goto L56;
        r6.add("translationZ");
        return;
    L56:
        return;
    L26:
        if (Float.isNaN(r5.y) == true) goto L29;
    L21:
        if (Float.isNaN(r5.x) == true) goto L24;
        goto L22
    }

    void g(float r1, float r2, float r3, float r4) {
        this.t = r1;
        this.u = r2;
        this.v = r3;
        this.w = r4;
    }

    public void h(View r5) {
        g(r5.getX(), r5.getY(), r5.getWidth(), r5.getHeight());
        b(r5);
    }

    public void i(ConstraintWidget r4, androidx.constraintlayout.widget.b r5, int r6) {
        g(r4.V(), r4.W(), r4.U(), r4.y());
        c(r5.y(r6));
    }
}
