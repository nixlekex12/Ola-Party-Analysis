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
public class d extends c {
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
    private float u;
    private float v;

    private static class a {
        private static SparseIntArray a;

        static {
            SparseIntArray r0 = new SparseIntArray();
            a = r0;
            r0.append(0, 1);
            a.append(11, 2);
            a.append(7, 4);
            a.append(8, 5);
            a.append(9, 6);
            a.append(1, 19);
            a.append(2, 20);
            a.append(5, 7);
            a.append(17, 8);
            a.append(16, 9);
            a.append(15, 10);
            a.append(13, 12);
            a.append(12, 13);
            a.append(6, 14);
            a.append(3, 15);
            a.append(4, 16);
            a.append(10, 17);
            a.append(14, 18);
        }

        public static void a(d r5, TypedArray r6) {
            int r0 = r6.getIndexCount();
            int r1 = 0;
        L3:
            if (r1 >= r0) goto L34;
            int r2 = r6.getIndex(r1);
            switch(a.get(r2)) {
                case 1: goto L32;
                case 2: goto L31;
                case 3: goto L6;
                case 4: goto L30;
                case 5: goto L29;
                case 6: goto L28;
                case 7: goto L27;
                case 8: goto L26;
                case 9: goto L25;
                case 10: goto L17;
                case 11: goto L6;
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
            Log.e("KeyAttribute", "unused attribute 0x" + Integer.toHexString(r2) + "   " + a.get(r2));
        L33:
            r1 = r1 + 1;
            goto L3
        L7:
            d.I(r5, r6.getDimension(r2, d.H(r5)));
            goto L33
        L8:
            d.G(r5, r6.getDimension(r2, d.F(r5)));
            goto L33
        L9:
            d.u(r5, r6.getFloat(r2, d.t(r5)));
            goto L33
        L10:
            d.s(r5, r6.getDimension(r2, d.r(r5)));
            goto L33
        L11:
            d.q(r5, r6.getDimension(r2, d.p(r5)));
            goto L33
        L12:
            d.o(r5, r6.getDimension(r2, d.n(r5)));
            goto L33
        L13:
            d.j(r5, r6.getFloat(r2, d.i(r5)));
            goto L33
        L14:
            d.y(r5, r6.getInteger(r2, d.x(r5)));
            goto L33
        L15:
            r5.a = r6.getInt(r2, r5.a);
            goto L33
        L25:
            d.J(r5, r6.getString(r2));
            goto L33
        L26:
            d.m(r5, r6.getFloat(r2, d.l(r5)));
            goto L33
        L27:
            d.A(r5, r6.getFloat(r2, d.z(r5)));
            goto L33
        L28:
            d.E(r5, r6.getFloat(r2, d.D(r5)));
            goto L33
        L29:
            d.C(r5, r6.getFloat(r2, d.B(r5)));
            goto L33
        L30:
            d.w(r5, r6.getFloat(r2, d.v(r5)));
            goto L33
        L31:
            d.k(r5, r6.getDimension(r2, d.h(r5)));
            goto L33
        L32:
            d.g(r5, r6.getFloat(r2, d.f(r5)));
            goto L33
        L17:
            if (MotionLayout.r0 == false) goto L22;
            int r3 = r6.getResourceId(r2, r5.b);
            r5.b = r3;
            if (r3 != (-1)) goto L33;
        L23:
            r5.c = r6.getString(r2);
            goto L33
        L22:
            if (r6.peekValue(r2).type == 3) goto L23;
            r5.b = r6.getResourceId(r2, r5.b);
            goto L33
        }
    }

    public d() {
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
        this.u = Float.NaN;
        this.v = Float.NaN;
        this.d = 1;
        this.e = new HashMap();
    }

    static /* synthetic */ float A(d r0, float r1) {
        r0.q = r1;
        return r1;
    }

    static /* synthetic */ float B(d r0) {
        return r0.l;
    }

    static /* synthetic */ float C(d r0, float r1) {
        r0.l = r1;
        return r1;
    }

    static /* synthetic */ float D(d r0) {
        return r0.m;
    }

    static /* synthetic */ float E(d r0, float r1) {
        r0.m = r1;
        return r1;
    }

    static /* synthetic */ float F(d r0) {
        return r0.n;
    }

    static /* synthetic */ float G(d r0, float r1) {
        r0.n = r1;
        return r1;
    }

    static /* synthetic */ float H(d r0) {
        return r0.o;
    }

    static /* synthetic */ float I(d r0, float r1) {
        r0.o = r1;
        return r1;
    }

    static /* synthetic */ String J(d r0, String r1) {
        r0.g = r1;
        return r1;
    }

    static /* synthetic */ float f(d r0) {
        return r0.i;
    }

    static /* synthetic */ float g(d r0, float r1) {
        r0.i = r1;
        return r1;
    }

    static /* synthetic */ float h(d r0) {
        return r0.j;
    }

    static /* synthetic */ float i(d r0) {
        return r0.r;
    }

    static /* synthetic */ float j(d r0, float r1) {
        r0.r = r1;
        return r1;
    }

    static /* synthetic */ float k(d r0, float r1) {
        r0.j = r1;
        return r1;
    }

    static /* synthetic */ float l(d r0) {
        return r0.p;
    }

    static /* synthetic */ float m(d r0, float r1) {
        r0.p = r1;
        return r1;
    }

    static /* synthetic */ float n(d r0) {
        return r0.s;
    }

    static /* synthetic */ float o(d r0, float r1) {
        r0.s = r1;
        return r1;
    }

    static /* synthetic */ float p(d r0) {
        return r0.t;
    }

    static /* synthetic */ float q(d r0, float r1) {
        r0.t = r1;
        return r1;
    }

    static /* synthetic */ float r(d r0) {
        return r0.u;
    }

    static /* synthetic */ float s(d r0, float r1) {
        r0.u = r1;
        return r1;
    }

    static /* synthetic */ float t(d r0) {
        return r0.v;
    }

    static /* synthetic */ float u(d r0, float r1) {
        r0.v = r1;
        return r1;
    }

    static /* synthetic */ float v(d r0) {
        return r0.k;
    }

    static /* synthetic */ float w(d r0, float r1) {
        r0.k = r1;
        return r1;
    }

    static /* synthetic */ int x(d r0) {
        return r0.h;
    }

    static /* synthetic */ int y(d r0, int r1) {
        r0.h = r1;
        return r1;
    }

    static /* synthetic */ float z(d r0) {
        return r0.q;
    }

    @Override // androidx.constraintlayout.motion.widget.c
    public void a(HashMap<String, r> r7) {
        Iterator<String> r0 = r7.keySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L113;
        String r1 = r0.next();
        r r2 = r7.get(r1);
        byte r4 = 7;
        if (r1.startsWith("CUSTOM") == true) goto L7;
        switch(r1.hashCode()) {
            case -1249320806: goto L65;
            case -1249320805: goto L61;
            case -1225497657: goto L57;
            case -1225497656: goto L53;
            case -1225497655: goto L49;
            case -1001078227: goto L45;
            case -908189618: goto L41;
            case -908189617: goto L38;
            case -760884510: goto L34;
            case -760884509: goto L30;
            case -40300674: goto L26;
            case -4379043: goto L22;
            case 37232917: goto L18;
            case 92909918: goto L14;
            default: goto L12;
        };
    L12:
        r4 = -1;
    L68:
        switch(r4) {
            case 0: goto L111;
            case 1: goto L108;
            case 2: goto L105;
            case 3: goto L102;
            case 4: goto L99;
            case 5: goto L96;
            case 6: goto L93;
            case 7: goto L90;
            case 8: goto L87;
            case 9: goto L84;
            case 10: goto L81;
            case 11: goto L78;
            case 12: goto L75;
            case 13: goto L71;
            default: goto L4;
        };
    L71:
        if (Float.isNaN(this.i) == true) goto L4;
        int r3 = this.a;
        float r5 = this.i;
    L73:
        r2.e(r3, r5);
        goto L4
    L75:
        if (Float.isNaN(this.p) == true) goto L4;
        r3 = this.a;
        r5 = this.p;
        goto L73
    L78:
        if (Float.isNaN(this.j) == true) goto L4;
        r3 = this.a;
        r5 = this.j;
        goto L73
    L81:
        if (Float.isNaN(this.k) == true) goto L4;
        r3 = this.a;
        r5 = this.k;
        goto L73
    L84:
        if (Float.isNaN(this.m) == true) goto L4;
        r3 = this.a;
        r5 = this.o;
        goto L73
    L87:
        if (Float.isNaN(this.l) == true) goto L4;
        r3 = this.a;
        r5 = this.n;
        goto L73
    L90:
        if (Float.isNaN(this.r) == true) goto L4;
        r3 = this.a;
        r5 = this.r;
        goto L73
    L93:
        if (Float.isNaN(this.q) == true) goto L4;
        r3 = this.a;
        r5 = this.q;
        goto L73
    L96:
        if (Float.isNaN(this.v) == true) goto L4;
        r3 = this.a;
        r5 = this.v;
        goto L73
    L99:
        if (Float.isNaN(this.u) == true) goto L4;
        r3 = this.a;
        r5 = this.u;
        goto L73
    L102:
        if (Float.isNaN(this.t) == true) goto L4;
        r3 = this.a;
        r5 = this.t;
        goto L73
    L105:
        if (Float.isNaN(this.s) == true) goto L4;
        r3 = this.a;
        r5 = this.s;
        goto L73
    L108:
        if (Float.isNaN(this.m) == true) goto L4;
        r3 = this.a;
        r5 = this.m;
        goto L73
    L111:
        if (Float.isNaN(this.l) == true) goto L4;
        r3 = this.a;
        r5 = this.l;
        goto L73
    L14:
        if (r1.equals("alpha") == false) goto L12;
        r4 = 13;
        goto L68
    L18:
        if (r1.equals("transitionPathRotate") == false) goto L12;
        r4 = 12;
        goto L68
    L22:
        if (r1.equals("elevation") == false) goto L12;
        r4 = 11;
        goto L68
    L26:
        if (r1.equals("rotation") == false) goto L12;
        r4 = 10;
        goto L68
    L30:
        if (r1.equals("transformPivotY") == false) goto L12;
        r4 = 9;
        goto L68
    L34:
        if (r1.equals("transformPivotX") == false) goto L12;
        r4 = 8;
        goto L68
    L38:
        if (r1.equals("scaleY") == true) goto L68;
    L41:
        if (r1.equals("scaleX") == false) goto L12;
        r4 = 6;
        goto L68
    L45:
        if (r1.equals("progress") == false) goto L12;
        r4 = 5;
        goto L68
    L49:
        if (r1.equals("translationZ") == false) goto L12;
        r4 = 4;
        goto L68
    L53:
        if (r1.equals("translationY") == false) goto L12;
        r4 = 3;
        goto L68
    L57:
        if (r1.equals("translationX") == false) goto L12;
        r4 = 2;
        goto L68
    L61:
        if (r1.equals("rotationY") == false) goto L12;
        r4 = 1;
        goto L68
    L65:
        if (r1.equals("rotationX") == false) goto L12;
        r4 = 0;
        goto L68
    L7:
        String r6 = r1.substring(7);
        ConstraintAttribute r8 = this.e.get(r6);
        if (r8 == null) goto L4;
        ((r.b) r2).i(this.a, r8);
        goto L4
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
        if (Float.isNaN(this.n) == true) goto L21;
        r5.add("transformPivotX");
    L21:
        if (Float.isNaN(this.o) == true) goto L24;
        r5.add("transformPivotY");
    L24:
        if (Float.isNaN(this.s) == true) goto L27;
        r5.add("translationX");
    L27:
        if (Float.isNaN(this.t) == true) goto L30;
        r5.add("translationY");
    L30:
        if (Float.isNaN(this.u) == true) goto L33;
        r5.add("translationZ");
    L33:
        if (Float.isNaN(this.p) == true) goto L36;
        r5.add("transitionPathRotate");
    L36:
        if (Float.isNaN(this.q) == true) goto L39;
        r5.add("scaleX");
    L39:
        if (Float.isNaN(this.r) == true) goto L42;
        r5.add("scaleY");
    L42:
        if (Float.isNaN(this.v) == true) goto L45;
        r5.add("progress");
    L45:
        if (this.e.size() <= 0) goto L50;
        Iterator<String> r0 = this.e.keySet().iterator();
    L48:
        if (r0.hasNext() == false) goto L52;
        r5.add("CUSTOM," + r0.next());
        goto L48
    L52:
        return;
    }

    @Override // androidx.constraintlayout.motion.widget.c
    public void c(Context r2, AttributeSet r3) {
        a.a(this, r2.obtainStyledAttributes(r3, new int[]{R.attr.alpha, R.attr.transformPivotX, R.attr.transformPivotY, R.attr.translationX, R.attr.translationY, R.attr.scaleX, R.attr.scaleY, R.attr.rotation, R.attr.rotationX, R.attr.rotationY, R.attr.translationZ, R.attr.elevation, com.live.party.R.attr.curveFit, com.live.party.R.attr.framePosition, com.live.party.R.attr.motionProgress, com.live.party.R.attr.motionTarget, com.live.party.R.attr.transitionEasing, com.live.party.R.attr.transitionPathRotate}));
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
        if (Float.isNaN(this.n) == true) goto L24;
        r5.put("transformPivotX", Integer.valueOf(this.h));
    L24:
        if (Float.isNaN(this.o) == true) goto L27;
        r5.put("transformPivotY", Integer.valueOf(this.h));
    L27:
        if (Float.isNaN(this.s) == true) goto L30;
        r5.put("translationX", Integer.valueOf(this.h));
    L30:
        if (Float.isNaN(this.t) == true) goto L33;
        r5.put("translationY", Integer.valueOf(this.h));
    L33:
        if (Float.isNaN(this.u) == true) goto L36;
        r5.put("translationZ", Integer.valueOf(this.h));
    L36:
        if (Float.isNaN(this.p) == true) goto L39;
        r5.put("transitionPathRotate", Integer.valueOf(this.h));
    L39:
        if (Float.isNaN(this.q) == true) goto L42;
        r5.put("scaleX", Integer.valueOf(this.h));
    L42:
        if (Float.isNaN(this.r) == true) goto L45;
        r5.put("scaleY", Integer.valueOf(this.h));
    L45:
        if (Float.isNaN(this.v) == true) goto L48;
        r5.put("progress", Integer.valueOf(this.h));
    L48:
        if (this.e.size() <= 0) goto L53;
        Iterator<String> r0 = this.e.keySet().iterator();
    L51:
        if (r0.hasNext() == false) goto L55;
        r5.put("CUSTOM," + r0.next(), Integer.valueOf(this.h));
        goto L51
    L55:
        return;
    }
}
