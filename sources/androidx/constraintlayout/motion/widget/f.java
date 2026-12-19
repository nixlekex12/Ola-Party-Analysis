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
public class f extends c {
    private String g;
    private int h;
    private int i;
    private float j;
    private float k;
    private float l;
    private int m;
    private float n;
    private float o;
    private float p;
    private float q;
    private float r;
    private float s;
    private float t;
    private float u;
    private float v;
    private float w;
    private float x;

    private static class a {
        private static SparseIntArray a;

        static {
            SparseIntArray r0 = new SparseIntArray();
            a = r0;
            r0.append(13, 1);
            a.append(11, 2);
            a.append(14, 3);
            a.append(10, 4);
            a.append(18, 5);
            a.append(17, 6);
            a.append(16, 7);
            a.append(19, 8);
            a.append(0, 9);
            a.append(9, 10);
            a.append(5, 11);
            a.append(6, 12);
            a.append(7, 13);
            a.append(15, 14);
            a.append(3, 15);
            a.append(4, 16);
            a.append(1, 17);
            a.append(2, 18);
            a.append(8, 19);
            a.append(12, 20);
        }

        static /* synthetic */ void a(f r0, TypedArray r1) {
            b(r0, r1);
        }

        private static void b(f r5, TypedArray r6) {
            int r0 = r6.getIndexCount();
            int r1 = 0;
        L3:
            if (r1 >= r0) goto L40;
            int r2 = r6.getIndex(r1);
            switch(a.get(r2)) {
                case 1: goto L31;
                case 2: goto L29;
                case 3: goto L28;
                case 4: goto L27;
                case 5: goto L26;
                case 6: goto L25;
                case 7: goto L21;
                case 8: goto L19;
                case 9: goto L18;
                case 10: goto L17;
                case 11: goto L16;
                case 12: goto L15;
                case 13: goto L14;
                case 14: goto L13;
                case 15: goto L12;
                case 16: goto L11;
                case 17: goto L10;
                case 18: goto L9;
                case 19: goto L8;
                case 20: goto L7;
                default: goto L6;
            };
        L6:
            Log.e("KeyCycle", "unused attribute 0x" + Integer.toHexString(r2) + "   " + a.get(r2));
        L39:
            r1 = r1 + 1;
            goto L3
        L7:
            f.x(r5, r6.getFloat(r2, f.w(r5)));
            goto L39
        L8:
            f.v(r5, r6.getDimension(r2, f.u(r5)));
            goto L39
        L9:
            f.t(r5, r6.getDimension(r2, f.s(r5)));
            goto L39
        L10:
            f.r(r5, r6.getDimension(r2, f.q(r5)));
            goto L39
        L11:
            f.p(r5, r6.getFloat(r2, f.o(r5)));
            goto L39
        L12:
            f.n(r5, r6.getFloat(r2, f.m(r5)));
            goto L39
        L13:
            f.l(r5, r6.getFloat(r2, f.k(r5)));
            goto L39
        L14:
            f.j(r5, r6.getFloat(r2, f.i(r5)));
            goto L39
        L15:
            f.g(r5, r6.getFloat(r2, f.f(r5)));
            goto L39
        L16:
            f.N(r5, r6.getFloat(r2, f.M(r5)));
            goto L39
        L17:
            f.L(r5, r6.getDimension(r2, f.K(r5)));
            goto L39
        L18:
            f.J(r5, r6.getFloat(r2, f.I(r5)));
            goto L39
        L19:
            f.H(r5, r6.getInt(r2, f.G(r5)));
            goto L39
        L25:
            f.D(r5, r6.getFloat(r2, f.C(r5)));
            goto L39
        L26:
            f.B(r5, r6.getInt(r2, f.A(r5)));
            goto L39
        L27:
            f.z(r5, r6.getInteger(r2, f.y(r5)));
            goto L39
        L28:
            f.h(r5, r6.getString(r2));
            goto L39
        L29:
            r5.a = r6.getInt(r2, r5.a);
            goto L39
        L21:
            if (r6.peekValue(r2).type != 5) goto L23;
            float r3 = r6.getDimension(r2, f.E(r5));
        L24:
            f.F(r5, r3);
            goto L39
        L23:
            r3 = r6.getFloat(r2, f.E(r5));
            goto L24
        L31:
            if (MotionLayout.r0 == false) goto L36;
            int r4 = r6.getResourceId(r2, r5.b);
            r5.b = r4;
            if (r4 != (-1)) goto L39;
        L37:
            r5.c = r6.getString(r2);
            goto L39
        L36:
            if (r6.peekValue(r2).type == 3) goto L37;
            r5.b = r6.getResourceId(r2, r5.b);
            goto L39
        }
    }

    public f() {
        this.i = -1;
        this.j = Float.NaN;
        this.l = Float.NaN;
        this.m = -1;
        this.n = Float.NaN;
        this.o = Float.NaN;
        this.p = Float.NaN;
        this.q = Float.NaN;
        this.r = Float.NaN;
        this.s = Float.NaN;
        this.t = Float.NaN;
        this.u = Float.NaN;
        this.v = Float.NaN;
        this.w = Float.NaN;
        this.x = Float.NaN;
        this.d = 4;
        this.e = new HashMap();
    }

    static /* synthetic */ int A(f r0) {
        return r0.i;
    }

    static /* synthetic */ int B(f r0, int r1) {
        r0.i = r1;
        return r1;
    }

    static /* synthetic */ float C(f r0) {
        return r0.j;
    }

    static /* synthetic */ float D(f r0, float r1) {
        r0.j = r1;
        return r1;
    }

    static /* synthetic */ float E(f r0) {
        return r0.k;
    }

    static /* synthetic */ float F(f r0, float r1) {
        r0.k = r1;
        return r1;
    }

    static /* synthetic */ int G(f r0) {
        return r0.m;
    }

    static /* synthetic */ int H(f r0, int r1) {
        r0.m = r1;
        return r1;
    }

    static /* synthetic */ float I(f r0) {
        return r0.n;
    }

    static /* synthetic */ float J(f r0, float r1) {
        r0.n = r1;
        return r1;
    }

    static /* synthetic */ float K(f r0) {
        return r0.o;
    }

    static /* synthetic */ float L(f r0, float r1) {
        r0.o = r1;
        return r1;
    }

    static /* synthetic */ float M(f r0) {
        return r0.p;
    }

    static /* synthetic */ float N(f r0, float r1) {
        r0.p = r1;
        return r1;
    }

    static /* synthetic */ float f(f r0) {
        return r0.r;
    }

    static /* synthetic */ float g(f r0, float r1) {
        r0.r = r1;
        return r1;
    }

    static /* synthetic */ String h(f r0, String r1) {
        r0.g = r1;
        return r1;
    }

    static /* synthetic */ float i(f r0) {
        return r0.s;
    }

    static /* synthetic */ float j(f r0, float r1) {
        r0.s = r1;
        return r1;
    }

    static /* synthetic */ float k(f r0) {
        return r0.q;
    }

    static /* synthetic */ float l(f r0, float r1) {
        r0.q = r1;
        return r1;
    }

    static /* synthetic */ float m(f r0) {
        return r0.t;
    }

    static /* synthetic */ float n(f r0, float r1) {
        r0.t = r1;
        return r1;
    }

    static /* synthetic */ float o(f r0) {
        return r0.u;
    }

    static /* synthetic */ float p(f r0, float r1) {
        r0.u = r1;
        return r1;
    }

    static /* synthetic */ float q(f r0) {
        return r0.v;
    }

    static /* synthetic */ float r(f r0, float r1) {
        r0.v = r1;
        return r1;
    }

    static /* synthetic */ float s(f r0) {
        return r0.w;
    }

    static /* synthetic */ float t(f r0, float r1) {
        r0.w = r1;
        return r1;
    }

    static /* synthetic */ float u(f r0) {
        return r0.x;
    }

    static /* synthetic */ float v(f r0, float r1) {
        r0.x = r1;
        return r1;
    }

    static /* synthetic */ float w(f r0) {
        return r0.l;
    }

    static /* synthetic */ float x(f r0, float r1) {
        r0.l = r1;
        return r1;
    }

    static /* synthetic */ int y(f r0) {
        return r0.h;
    }

    static /* synthetic */ int z(f r0, int r1) {
        r0.h = r1;
        return r1;
    }

    public void O(HashMap<String, g> r21) {
        Iterator<String> r2 = r21.keySet().iterator();
    L4:
        if (r2.hasNext() == false) goto L15;
        String r3 = r2.next();
        if (r3.startsWith("CUSTOM") == true) goto L7;
        float r19 = P(r3);
        if (Float.isNaN(r19) == true) goto L4;
        r21.get(r3).d(this.a, this.i, this.m, this.j, this.k, r19);
        goto L4
    L7:
        String r4 = r3.substring(7);
        ConstraintAttribute r12 = this.e.get(r4);
        if (r12 == null) goto L4;
        if (r12.c() != ConstraintAttribute.AttributeType.FLOAT_TYPE) goto L4;
        r21.get(r3).e(this.a, this.i, this.m, this.j, this.k, r12.d(), r12);
        goto L4
    }

    public float P(String r3) {
        r3.hashCode();
        byte r1 = -1;
        switch(r3.hashCode()) {
            case -1249320806: goto L54;
            case -1249320805: goto L50;
            case -1225497657: goto L46;
            case -1225497656: goto L42;
            case -1225497655: goto L38;
            case -1001078227: goto L34;
            case -908189618: goto L30;
            case -908189617: goto L26;
            case -40300674: goto L22;
            case -4379043: goto L18;
            case 37232917: goto L14;
            case 92909918: goto L10;
            case 156108012: goto L6;
            default: goto L57;
        };
    L57:
        switch(r1) {
            case 0: goto L85;
            case 1: goto L83;
            case 2: goto L81;
            case 3: goto L79;
            case 4: goto L77;
            case 5: goto L75;
            case 6: goto L73;
            case 7: goto L71;
            case 8: goto L69;
            case 9: goto L67;
            case 10: goto L65;
            case 11: goto L63;
            case 12: goto L61;
            default: goto L58;
        };
    L58:
        return Float.NaN;
    L61:
        return this.k;
    L63:
        return this.n;
    L65:
        return this.q;
    L67:
        return this.o;
    L69:
        return this.p;
    L71:
        return this.u;
    L73:
        return this.t;
    L75:
        return this.l;
    L77:
        return this.x;
    L79:
        return this.w;
    L81:
        return this.v;
    L83:
        return this.s;
    L85:
        return this.r;
    L6:
        if (r3.equals("waveOffset") == false) goto L57;
        r1 = 12;
        goto L57
    L10:
        if (r3.equals("alpha") == false) goto L57;
        r1 = 11;
        goto L57
    L14:
        if (r3.equals("transitionPathRotate") == false) goto L57;
        r1 = 10;
        goto L57
    L18:
        if (r3.equals("elevation") == false) goto L57;
        r1 = 9;
        goto L57
    L22:
        if (r3.equals("rotation") == false) goto L57;
        r1 = 8;
        goto L57
    L26:
        if (r3.equals("scaleY") == false) goto L57;
        r1 = 7;
        goto L57
    L30:
        if (r3.equals("scaleX") == false) goto L57;
        r1 = 6;
        goto L57
    L34:
        if (r3.equals("progress") == false) goto L57;
        r1 = 5;
        goto L57
    L38:
        if (r3.equals("translationZ") == false) goto L57;
        r1 = 4;
        goto L57
    L42:
        if (r3.equals("translationY") == false) goto L57;
        r1 = 3;
        goto L57
    L46:
        if (r3.equals("translationX") == false) goto L57;
        r1 = 2;
        goto L57
    L50:
        if (r3.equals("rotationY") == false) goto L57;
        r1 = 1;
        goto L57
    L54:
        if (r3.equals("rotationX") == false) goto L57;
        r1 = 0;
        goto L57
    }

    @Override // androidx.constraintlayout.motion.widget.c
    public void a(HashMap<String, r> r7) {
        androidx.constraintlayout.motion.widget.a.e("KeyCycle", "add " + r7.size() + " values", 2);
        Iterator<String> r0 = r7.keySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L76;
        String r1 = r0.next();
        r r3 = r7.get(r1);
        r1.hashCode();
        byte r4 = -1;
        switch(r1.hashCode()) {
            case -1249320806: goto L57;
            case -1249320805: goto L53;
            case -1225497657: goto L49;
            case -1225497656: goto L45;
            case -1225497655: goto L41;
            case -1001078227: goto L37;
            case -908189618: goto L33;
            case -908189617: goto L29;
            case -40300674: goto L25;
            case -4379043: goto L21;
            case 37232917: goto L17;
            case 92909918: goto L13;
            case 156108012: goto L9;
            default: goto L60;
        };
    L60:
        switch(r4) {
            case 0: goto L75;
            case 1: goto L74;
            case 2: goto L73;
            case 3: goto L72;
            case 4: goto L71;
            case 5: goto L70;
            case 6: goto L69;
            case 7: goto L68;
            case 8: goto L67;
            case 9: goto L66;
            case 10: goto L65;
            case 11: goto L63;
            case 12: goto L62;
            default: goto L4;
        };
    L62:
        int r2 = this.a;
        float r5 = this.k;
    L64:
        r3.e(r2, r5);
        goto L4
    L63:
        r2 = this.a;
        r5 = this.n;
        goto L64
    L65:
        r2 = this.a;
        r5 = this.q;
        goto L64
    L66:
        r2 = this.a;
        r5 = this.o;
        goto L64
    L67:
        r2 = this.a;
        r5 = this.p;
        goto L64
    L68:
        r2 = this.a;
        r5 = this.u;
        goto L64
    L69:
        r2 = this.a;
        r5 = this.t;
        goto L64
    L70:
        r2 = this.a;
        r5 = this.l;
        goto L64
    L71:
        r2 = this.a;
        r5 = this.x;
        goto L64
    L72:
        r2 = this.a;
        r5 = this.w;
        goto L64
    L73:
        r2 = this.a;
        r5 = this.v;
        goto L64
    L74:
        r2 = this.a;
        r5 = this.s;
        goto L64
    L75:
        r2 = this.a;
        r5 = this.r;
        goto L64
    L9:
        if (r1.equals("waveOffset") == false) goto L60;
        r4 = 12;
        goto L60
    L13:
        if (r1.equals("alpha") == false) goto L60;
        r4 = 11;
        goto L60
    L17:
        if (r1.equals("transitionPathRotate") == false) goto L60;
        r4 = 10;
        goto L60
    L21:
        if (r1.equals("elevation") == false) goto L60;
        r4 = 9;
        goto L60
    L25:
        if (r1.equals("rotation") == false) goto L60;
        r4 = 8;
        goto L60
    L29:
        if (r1.equals("scaleY") == false) goto L60;
        r4 = 7;
        goto L60
    L33:
        if (r1.equals("scaleX") == false) goto L60;
        r4 = 6;
        goto L60
    L37:
        if (r1.equals("progress") == false) goto L60;
        r4 = 5;
        goto L60
    L41:
        if (r1.equals("translationZ") == false) goto L60;
        r4 = 4;
        goto L60
    L45:
        if (r1.equals("translationY") == false) goto L60;
        r4 = 3;
        goto L60
    L49:
        if (r1.equals("translationX") == false) goto L60;
        r4 = 2;
        goto L60
    L53:
        if (r1.equals("rotationY") == false) goto L60;
        r4 = 1;
        goto L60
    L57:
        if (r1.equals("rotationX") == false) goto L60;
        r4 = 0;
        goto L60
    }

    @Override // androidx.constraintlayout.motion.widget.c
    public void b(HashSet<String> r5) {
        if (Float.isNaN(this.n) == true) goto L6;
        r5.add("alpha");
    L6:
        if (Float.isNaN(this.o) == true) goto L9;
        r5.add("elevation");
    L9:
        if (Float.isNaN(this.p) == true) goto L12;
        r5.add("rotation");
    L12:
        if (Float.isNaN(this.r) == true) goto L15;
        r5.add("rotationX");
    L15:
        if (Float.isNaN(this.s) == true) goto L18;
        r5.add("rotationY");
    L18:
        if (Float.isNaN(this.t) == true) goto L21;
        r5.add("scaleX");
    L21:
        if (Float.isNaN(this.u) == true) goto L24;
        r5.add("scaleY");
    L24:
        if (Float.isNaN(this.q) == true) goto L27;
        r5.add("transitionPathRotate");
    L27:
        if (Float.isNaN(this.v) == true) goto L30;
        r5.add("translationX");
    L30:
        if (Float.isNaN(this.w) == true) goto L33;
        r5.add("translationY");
    L33:
        if (Float.isNaN(this.x) == true) goto L36;
        r5.add("translationZ");
    L36:
        if (this.e.size() <= 0) goto L41;
        Iterator<String> r0 = this.e.keySet().iterator();
    L39:
        if (r0.hasNext() == false) goto L43;
        r5.add("CUSTOM," + r0.next());
        goto L39
    L43:
        return;
    }

    @Override // androidx.constraintlayout.motion.widget.c
    public void c(Context r2, AttributeSet r3) {
        a.a(this, r2.obtainStyledAttributes(r3, new int[]{R.attr.alpha, R.attr.translationX, R.attr.translationY, R.attr.scaleX, R.attr.scaleY, R.attr.rotation, R.attr.rotationX, R.attr.rotationY, R.attr.translationZ, R.attr.elevation, com.live.party.R.attr.curveFit, com.live.party.R.attr.framePosition, com.live.party.R.attr.motionProgress, com.live.party.R.attr.motionTarget, com.live.party.R.attr.transitionEasing, com.live.party.R.attr.transitionPathRotate, com.live.party.R.attr.waveOffset, com.live.party.R.attr.wavePeriod, com.live.party.R.attr.waveShape, com.live.party.R.attr.waveVariesBy}));
    }
}
