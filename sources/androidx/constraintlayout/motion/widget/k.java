package androidx.constraintlayout.motion.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class k extends c {
    private String g;
    private int h;
    private float i;
    private float j;
    private float k;
    private float l;
    private float m;
    private float n;
    private float o;
    private float p;
    private float q;
    private float r;
    private float s;
    private float t;
    private int u;
    private float v;
    private float w;

    private static class a {
        private static SparseIntArray a;

        static {
            SparseIntArray r0 = new SparseIntArray();
            a = r0;
            r0.append(0, 1);
            a.append(9, 2);
            a.append(5, 4);
            a.append(6, 5);
            a.append(7, 6);
            a.append(3, 7);
            a.append(15, 8);
            a.append(14, 9);
            a.append(13, 10);
            a.append(11, 12);
            a.append(10, 13);
            a.append(4, 14);
            a.append(1, 15);
            a.append(2, 16);
            a.append(8, 17);
            a.append(12, 18);
            a.append(18, 20);
            a.append(17, 21);
            a.append(19, 19);
        }

        public static void a(k r5, TypedArray r6) {
            int r0 = r6.getIndexCount();
            int r1 = 0;
        L3:
            if (r1 >= r0) goto L39;
            int r2 = r6.getIndex(r1);
            switch(a.get(r2)) {
                case 1: goto L37;
                case 2: goto L36;
                case 3: goto L6;
                case 4: goto L35;
                case 5: goto L34;
                case 6: goto L33;
                case 7: goto L32;
                case 8: goto L31;
                case 9: goto L30;
                case 10: goto L22;
                case 11: goto L6;
                case 12: goto L20;
                case 13: goto L19;
                case 14: goto L18;
                case 15: goto L17;
                case 16: goto L16;
                case 17: goto L15;
                case 18: goto L14;
                case 19: goto L13;
                case 20: goto L12;
                case 21: goto L8;
                default: goto L6;
            };
        L6:
            Log.e("KeyTimeCycle", "unused attribute 0x" + Integer.toHexString(r2) + "   " + a.get(r2));
        L38:
            r1 = r1 + 1;
            goto L3
        L12:
            k.D(r5, r6.getFloat(r2, k.C(r5)));
            goto L38
        L13:
            k.B(r5, r6.getInt(r2, k.A(r5)));
            goto L38
        L14:
            k.v(r5, r6.getFloat(r2, k.u(r5)));
            goto L38
        L15:
            k.t(r5, r6.getDimension(r2, k.s(r5)));
            goto L38
        L16:
            k.r(r5, r6.getDimension(r2, k.q(r5)));
            goto L38
        L17:
            k.p(r5, r6.getDimension(r2, k.o(r5)));
            goto L38
        L18:
            k.l(r5, r6.getFloat(r2, k.k(r5)));
            goto L38
        L19:
            k.z(r5, r6.getInteger(r2, k.y(r5)));
            goto L38
        L20:
            r5.a = r6.getInt(r2, r5.a);
            goto L38
        L30:
            k.i(r5, r6.getString(r2));
            goto L38
        L31:
            k.n(r5, r6.getFloat(r2, k.m(r5)));
            goto L38
        L32:
            k.H(r5, r6.getFloat(r2, k.G(r5)));
            goto L38
        L33:
            k.L(r5, r6.getFloat(r2, k.K(r5)));
            goto L38
        L34:
            k.J(r5, r6.getFloat(r2, k.I(r5)));
            goto L38
        L35:
            k.x(r5, r6.getFloat(r2, k.w(r5)));
            goto L38
        L36:
            k.j(r5, r6.getDimension(r2, k.h(r5)));
            goto L38
        L37:
            k.g(r5, r6.getFloat(r2, k.f(r5)));
            goto L38
        L8:
            if (r6.peekValue(r2).type != 5) goto L10;
            float r3 = r6.getDimension(r2, k.E(r5));
        L11:
            k.F(r5, r3);
            goto L38
        L10:
            r3 = r6.getFloat(r2, k.E(r5));
            goto L11
        L22:
            if (MotionLayout.r0 == false) goto L27;
            int r4 = r6.getResourceId(r2, r5.b);
            r5.b = r4;
            if (r4 != (-1)) goto L38;
        L28:
            r5.c = r6.getString(r2);
            goto L38
        L27:
            if (r6.peekValue(r2).type == 3) goto L28;
            r5.b = r6.getResourceId(r2, r5.b);
            goto L38
        }
    }

    public k() {
        this.h = -1;
        this.i = Float.NaN;
        this.j = Float.NaN;
        this.k = Float.NaN;
        this.l = Float.NaN;
        this.m = Float.NaN;
        this.n = Float.NaN;
        this.o = Float.NaN;
        this.p = Float.NaN;
        this.q = Float.NaN;
        this.r = Float.NaN;
        this.s = Float.NaN;
        this.t = Float.NaN;
        this.v = Float.NaN;
        this.d = 3;
        this.e = new HashMap();
    }

    static /* synthetic */ int A(k r0) {
        return r0.u;
    }

    static /* synthetic */ int B(k r0, int r1) {
        r0.u = r1;
        return r1;
    }

    static /* synthetic */ float C(k r0) {
        return r0.v;
    }

    static /* synthetic */ float D(k r0, float r1) {
        r0.v = r1;
        return r1;
    }

    static /* synthetic */ float E(k r0) {
        return r0.w;
    }

    static /* synthetic */ float F(k r0, float r1) {
        r0.w = r1;
        return r1;
    }

    static /* synthetic */ float G(k r0) {
        return r0.o;
    }

    static /* synthetic */ float H(k r0, float r1) {
        r0.o = r1;
        return r1;
    }

    static /* synthetic */ float I(k r0) {
        return r0.l;
    }

    static /* synthetic */ float J(k r0, float r1) {
        r0.l = r1;
        return r1;
    }

    static /* synthetic */ float K(k r0) {
        return r0.m;
    }

    static /* synthetic */ float L(k r0, float r1) {
        r0.m = r1;
        return r1;
    }

    static /* synthetic */ float f(k r0) {
        return r0.i;
    }

    static /* synthetic */ float g(k r0, float r1) {
        r0.i = r1;
        return r1;
    }

    static /* synthetic */ float h(k r0) {
        return r0.j;
    }

    static /* synthetic */ String i(k r0, String r1) {
        r0.g = r1;
        return r1;
    }

    static /* synthetic */ float j(k r0, float r1) {
        r0.j = r1;
        return r1;
    }

    static /* synthetic */ float k(k r0) {
        return r0.p;
    }

    static /* synthetic */ float l(k r0, float r1) {
        r0.p = r1;
        return r1;
    }

    static /* synthetic */ float m(k r0) {
        return r0.n;
    }

    static /* synthetic */ float n(k r0, float r1) {
        r0.n = r1;
        return r1;
    }

    static /* synthetic */ float o(k r0) {
        return r0.q;
    }

    static /* synthetic */ float p(k r0, float r1) {
        r0.q = r1;
        return r1;
    }

    static /* synthetic */ float q(k r0) {
        return r0.r;
    }

    static /* synthetic */ float r(k r0, float r1) {
        r0.r = r1;
        return r1;
    }

    static /* synthetic */ float s(k r0) {
        return r0.s;
    }

    static /* synthetic */ float t(k r0, float r1) {
        r0.s = r1;
        return r1;
    }

    static /* synthetic */ float u(k r0) {
        return r0.t;
    }

    static /* synthetic */ float v(k r0, float r1) {
        r0.t = r1;
        return r1;
    }

    static /* synthetic */ float w(k r0) {
        return r0.k;
    }

    static /* synthetic */ float x(k r0, float r1) {
        r0.k = r1;
        return r1;
    }

    static /* synthetic */ int y(k r0) {
        return r0.h;
    }

    static /* synthetic */ int z(k r0, int r1) {
        r0.h = r1;
        return r1;
    }

    public void M(HashMap<String, s> r11) {
        Iterator<String> r0 = r11.keySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L99;
        String r1 = r0.next();
        s r3 = r11.get(r1);
        byte r4 = 7;
        if (r1.startsWith("CUSTOM") == true) goto L7;
        switch(r1.hashCode()) {
            case -1249320806: goto L57;
            case -1249320805: goto L53;
            case -1225497657: goto L49;
            case -1225497656: goto L45;
            case -1225497655: goto L41;
            case -1001078227: goto L37;
            case -908189618: goto L33;
            case -908189617: goto L30;
            case -40300674: goto L26;
            case -4379043: goto L22;
            case 37232917: goto L18;
            case 92909918: goto L14;
            default: goto L12;
        };
    L12:
        r4 = -1;
    L60:
        switch(r4) {
            case 0: goto L97;
            case 1: goto L94;
            case 2: goto L91;
            case 3: goto L88;
            case 4: goto L85;
            case 5: goto L82;
            case 6: goto L79;
            case 7: goto L76;
            case 8: goto L73;
            case 9: goto L70;
            case 10: goto L67;
            case 11: goto L63;
            default: goto L61;
        };
    L63:
        if (Float.isNaN(this.i) == true) goto L4;
        int r5 = this.a;
        float r6 = this.i;
    L65:
        r3.e(r5, r6, this.v, this.u, this.w);
        goto L4
    L67:
        if (Float.isNaN(this.n) == true) goto L4;
        r5 = this.a;
        r6 = this.n;
        goto L65
    L70:
        if (Float.isNaN(this.j) == true) goto L4;
        r5 = this.a;
        r6 = this.j;
        goto L65
    L73:
        if (Float.isNaN(this.k) == true) goto L4;
        r5 = this.a;
        r6 = this.k;
        goto L65
    L76:
        if (Float.isNaN(this.p) == true) goto L4;
        r5 = this.a;
        r6 = this.p;
        goto L65
    L79:
        if (Float.isNaN(this.o) == true) goto L4;
        r5 = this.a;
        r6 = this.o;
        goto L65
    L82:
        if (Float.isNaN(this.t) == true) goto L4;
        r5 = this.a;
        r6 = this.t;
        goto L65
    L85:
        if (Float.isNaN(this.s) == true) goto L4;
        r5 = this.a;
        r6 = this.s;
        goto L65
    L88:
        if (Float.isNaN(this.r) == true) goto L4;
        r5 = this.a;
        r6 = this.r;
        goto L65
    L91:
        if (Float.isNaN(this.q) == true) goto L4;
        r5 = this.a;
        r6 = this.q;
        goto L65
    L94:
        if (Float.isNaN(this.m) == true) goto L4;
        r5 = this.a;
        r6 = this.m;
        goto L65
    L97:
        if (Float.isNaN(this.l) == true) goto L4;
        r5 = this.a;
        r6 = this.l;
        goto L65
    L61:
        Log.e("KeyTimeCycles", "UNKNOWN addValues \"" + r1 + "\"");
        goto L4
    L14:
        if (r1.equals("alpha") == false) goto L12;
        r4 = 11;
        goto L60
    L18:
        if (r1.equals("transitionPathRotate") == false) goto L12;
        r4 = 10;
        goto L60
    L22:
        if (r1.equals("elevation") == false) goto L12;
        r4 = 9;
        goto L60
    L26:
        if (r1.equals("rotation") == false) goto L12;
        r4 = 8;
        goto L60
    L30:
        if (r1.equals("scaleY") == true) goto L60;
    L33:
        if (r1.equals("scaleX") == false) goto L12;
        r4 = 6;
        goto L60
    L37:
        if (r1.equals("progress") == false) goto L12;
        r4 = 5;
        goto L60
    L41:
        if (r1.equals("translationZ") == false) goto L12;
        r4 = 4;
        goto L60
    L45:
        if (r1.equals("translationY") == false) goto L12;
        r4 = 3;
        goto L60
    L49:
        if (r1.equals("translationX") == false) goto L12;
        r4 = 2;
        goto L60
    L53:
        if (r1.equals("rotationY") == false) goto L12;
        r4 = 1;
        goto L60
    L57:
        if (r1.equals("rotationX") == false) goto L12;
        r4 = 0;
        goto L60
    L7:
        ConstraintAttribute r7 = this.e.get(r1.substring(7));
        if (r7 == null) goto L4;
        ((s.b) r3).j(this.a, r7, this.v, this.u, this.w);
        goto L4
    }

    @Override // androidx.constraintlayout.motion.widget.c
    public void a(HashMap<String, r> r2) {
        throw new IllegalArgumentException(" KeyTimeCycles do not support SplineSet");
    }

    @Override // androidx.constraintlayout.motion.widget.c
    public void b(HashSet<String> r5) {
        if (Float.isNaN(this.i) == true) goto L6;
        r5.add("alpha");
    L6:
        if (Float.isNaN(this.j) == true) goto L9;
        r5.add("elevation");
    L9:
        if (Float.isNaN(this.k) == true) goto L12;
        r5.add("rotation");
    L12:
        if (Float.isNaN(this.l) == true) goto L15;
        r5.add("rotationX");
    L15:
        if (Float.isNaN(this.m) == true) goto L18;
        r5.add("rotationY");
    L18:
        if (Float.isNaN(this.q) == true) goto L21;
        r5.add("translationX");
    L21:
        if (Float.isNaN(this.r) == true) goto L24;
        r5.add("translationY");
    L24:
        if (Float.isNaN(this.s) == true) goto L27;
        r5.add("translationZ");
    L27:
        if (Float.isNaN(this.n) == true) goto L30;
        r5.add("transitionPathRotate");
    L30:
        if (Float.isNaN(this.o) == true) goto L33;
        r5.add("scaleX");
    L33:
        if (Float.isNaN(this.p) == true) goto L36;
        r5.add("scaleY");
    L36:
        if (Float.isNaN(this.t) == true) goto L39;
        r5.add("progress");
    L39:
        if (this.e.size() <= 0) goto L44;
        Iterator<String> r0 = this.e.keySet().iterator();
    L42:
        if (r0.hasNext() == false) goto L46;
        r5.add("CUSTOM," + r0.next());
        goto L42
    L46:
        return;
    }

    @Override // androidx.constraintlayout.motion.widget.c
    public void c(Context r2, AttributeSet r3) {
        a.a(this, r2.obtainStyledAttributes(r3, new int[]{R.attr.alpha, R.attr.translationX, R.attr.translationY, R.attr.scaleX, R.attr.scaleY, R.attr.rotation, R.attr.rotationX, R.attr.rotationY, R.attr.translationZ, R.attr.elevation, com.live.party.R.attr.curveFit, com.live.party.R.attr.framePosition, com.live.party.R.attr.motionProgress, com.live.party.R.attr.motionTarget, com.live.party.R.attr.transitionEasing, com.live.party.R.attr.transitionPathRotate, com.live.party.R.attr.waveDecay, com.live.party.R.attr.waveOffset, com.live.party.R.attr.wavePeriod, com.live.party.R.attr.waveShape}));
    }

    @Override // androidx.constraintlayout.motion.widget.c
    public void e(HashMap<String, Integer> r5) {
        if (this.h != (-1)) goto L6;
        return;
    L6:
        if (Float.isNaN(this.i) == true) goto L9;
        r5.put("alpha", Integer.valueOf(this.h));
    L9:
        if (Float.isNaN(this.j) == true) goto L12;
        r5.put("elevation", Integer.valueOf(this.h));
    L12:
        if (Float.isNaN(this.k) == true) goto L15;
        r5.put("rotation", Integer.valueOf(this.h));
    L15:
        if (Float.isNaN(this.l) == true) goto L18;
        r5.put("rotationX", Integer.valueOf(this.h));
    L18:
        if (Float.isNaN(this.m) == true) goto L21;
        r5.put("rotationY", Integer.valueOf(this.h));
    L21:
        if (Float.isNaN(this.q) == true) goto L24;
        r5.put("translationX", Integer.valueOf(this.h));
    L24:
        if (Float.isNaN(this.r) == true) goto L27;
        r5.put("translationY", Integer.valueOf(this.h));
    L27:
        if (Float.isNaN(this.s) == true) goto L30;
        r5.put("translationZ", Integer.valueOf(this.h));
    L30:
        if (Float.isNaN(this.n) == true) goto L33;
        r5.put("transitionPathRotate", Integer.valueOf(this.h));
    L33:
        if (Float.isNaN(this.o) == true) goto L36;
        r5.put("scaleX", Integer.valueOf(this.h));
    L36:
        if (Float.isNaN(this.o) == true) goto L39;
        r5.put("scaleY", Integer.valueOf(this.h));
    L39:
        if (Float.isNaN(this.t) == true) goto L42;
        r5.put("progress", Integer.valueOf(this.h));
    L42:
        if (this.e.size() <= 0) goto L47;
        Iterator<String> r0 = this.e.keySet().iterator();
    L45:
        if (r0.hasNext() == false) goto L49;
        r5.put("CUSTOM," + r0.next(), Integer.valueOf(this.h));
        goto L45
    L49:
        return;
    }
}
