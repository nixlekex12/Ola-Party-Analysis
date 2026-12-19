package androidx.constraintlayout.motion.widget;

import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.text.DecimalFormat;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class r {
    protected androidx.constraintlayout.motion.utils.b a;
    protected int[] b;
    protected float[] c;
    private int d;
    private String e;

    static class a extends r {
        a() {
        }

        @Override // androidx.constraintlayout.motion.widget.r
        public void f(View r1, float r2) {
            r1.setAlpha(a(r2));
        }
    }

    static class b extends r {
        String f;
        SparseArray<ConstraintAttribute> g;
        float[] h;

        public b(String r2, SparseArray<ConstraintAttribute> r3) {
            this.f = r2.split(",")[1];
            this.g = r3;
        }

        @Override // androidx.constraintlayout.motion.widget.r
        public void e(int r1, float r2) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute)");
        }

        @Override // androidx.constraintlayout.motion.widget.r
        public void f(View r4, float r5) {
            this.a.e(r5, this.h);
            this.g.valueAt(0).i(r4, this.h);
        }

        @Override // androidx.constraintlayout.motion.widget.r
        public void h(int r12) {
            int r0 = this.g.size();
            int r1 = this.g.valueAt(0).f();
            double[] r3 = new double[r0];
            this.h = new float[r1];
            double[][] r2 = (double[][]) Array.newInstance(Double.TYPE, new int[]{r0, r1});
            int r4 = 0;
        L3:
            if (r4 >= r0) goto L9;
            int r5 = this.g.keyAt(r4);
            ConstraintAttribute r6 = this.g.valueAt(r4);
            r3[r4] = ((double) r5) * 0.01d;
            r6.e(this.h);
            int r7 = 0;
        L5:
            float[] r8 = this.h;
            if (r7 >= r8.length) goto L8;
            r2[r4][r7] = r8[r7];
            r7 = r7 + 1;
            goto L5
        L8:
            r4 = r4 + 1;
            goto L3
        L9:
            this.a = androidx.constraintlayout.motion.utils.b.a(r12, r3, r2);
        }

        public void i(int r2, ConstraintAttribute r3) {
            this.g.append(r2, r3);
        }
    }

    static class c extends r {
        c() {
        }

        @Override // androidx.constraintlayout.motion.widget.r
        public void f(View r1, float r2) {
            r1.setElevation(a(r2));
        }
    }

    static class d extends r {
        d() {
        }

        @Override // androidx.constraintlayout.motion.widget.r
        public void f(View r1, float r2) {
        }

        public void i(View r1, float r2, double r3, double r5) {
            r1.setRotation(a(r2) + ((float) Math.toDegrees(Math.atan2(r5, r3))));
        }
    }

    static class e extends r {
        e() {
        }

        @Override // androidx.constraintlayout.motion.widget.r
        public void f(View r1, float r2) {
            r1.setPivotX(a(r2));
        }
    }

    static class f extends r {
        f() {
        }

        @Override // androidx.constraintlayout.motion.widget.r
        public void f(View r1, float r2) {
            r1.setPivotY(a(r2));
        }
    }

    static class g extends r {
        boolean f;

        g() {
        }

        @Override // androidx.constraintlayout.motion.widget.r
        public void f(View r10, float r11) {
            if ((r10 instanceof MotionLayout) == false) goto L6;
            ((MotionLayout) r10).setProgress(a(r11));
            return;
        L6:
            if (this.f == false) goto L8;
            return;
        L8:
            Method r2 = null;
            r2 = r10.getClass().getMethod("setProgress", new Class[]{Float.TYPE});     // Catch: NoSuchMethodException -> L11
        L12:
            if (r2 == null) goto L25;
            r2.invoke(r10, new Object[]{Float.valueOf(a(r11))});     // Catch: Throwable -> L15 IllegalAccessException -> L17
            return;
        L15:
            e = move-exception;
            Log.e("SplineSet", "unable to setProgress", e);
            return;
        L25:
            return;
        L11:
            this.f = true;
            goto L12
        }
    }

    static class h extends r {
        h() {
        }

        @Override // androidx.constraintlayout.motion.widget.r
        public void f(View r1, float r2) {
            r1.setRotation(a(r2));
        }
    }

    static class i extends r {
        i() {
        }

        @Override // androidx.constraintlayout.motion.widget.r
        public void f(View r1, float r2) {
            r1.setRotationX(a(r2));
        }
    }

    static class j extends r {
        j() {
        }

        @Override // androidx.constraintlayout.motion.widget.r
        public void f(View r1, float r2) {
            r1.setRotationY(a(r2));
        }
    }

    static class k extends r {
        k() {
        }

        @Override // androidx.constraintlayout.motion.widget.r
        public void f(View r1, float r2) {
            r1.setScaleX(a(r2));
        }
    }

    static class l extends r {
        l() {
        }

        @Override // androidx.constraintlayout.motion.widget.r
        public void f(View r1, float r2) {
            r1.setScaleY(a(r2));
        }
    }

    private static class m {
        static void a(int[] r6, float[] r7, int r8, int r9) {
            int[] r0 = new int[r6.length + 10];
            r0[0] = r9;
            r0[1] = r8;
            int r10 = 2;
        L3:
            if (r10 <= 0) goto L7;
            int r11 = r10 - 1;
            int r1 = r0[r11];
            r10 = r11 - 1;
            int r2 = r0[r10];
            if (r1 >= r2) goto L3;
            int r3 = b(r6, r7, r1, r2);
            int r4 = r10 + 1;
            r0[r10] = r3 - 1;
            int r12 = r4 + 1;
            r0[r4] = r1;
            int r5 = r12 + 1;
            r0[r12] = r2;
            r10 = r5 + 1;
            r0[r5] = r3 + 1;
            goto L3
        }

        private static int b(int[] r3, float[] r4, int r5, int r6) {
            int r0 = r3[r6];
            int r1 = r5;
        L3:
            if (r5 >= r6) goto L8;
            if (r3[r5] > r0) goto L7;
            c(r3, r4, r1, r5);
            r1 = r1 + 1;
        L7:
            r5 = r5 + 1;
            goto L3
        L8:
            c(r3, r4, r1, r6);
            return r1;
        }

        private static void c(int[] r2, float[] r3, int r4, int r5) {
            int r0 = r2[r4];
            r2[r4] = r2[r5];
            r2[r5] = r0;
            float r6 = r3[r4];
            r3[r4] = r3[r5];
            r3[r5] = r6;
        }
    }

    static class n extends r {
        n() {
        }

        @Override // androidx.constraintlayout.motion.widget.r
        public void f(View r1, float r2) {
            r1.setTranslationX(a(r2));
        }
    }

    static class o extends r {
        o() {
        }

        @Override // androidx.constraintlayout.motion.widget.r
        public void f(View r1, float r2) {
            r1.setTranslationY(a(r2));
        }
    }

    static class p extends r {
        p() {
        }

        @Override // androidx.constraintlayout.motion.widget.r
        public void f(View r1, float r2) {
            r1.setTranslationZ(a(r2));
        }
    }

    public r() {
        this.b = new int[10];
        this.c = new float[10];
    }

    static r c(String r1, SparseArray<ConstraintAttribute> r2) {
        return new b(r1, r2);
    }

    static r d(String r2) {
        r2.hashCode();
        byte r1 = -1;
        switch(r2.hashCode()) {
            case -1249320806: goto L66;
            case -1249320805: goto L62;
            case -1225497657: goto L58;
            case -1225497656: goto L54;
            case -1225497655: goto L50;
            case -1001078227: goto L46;
            case -908189618: goto L42;
            case -908189617: goto L38;
            case -797520672: goto L34;
            case -760884510: goto L30;
            case -760884509: goto L26;
            case -40300674: goto L22;
            case -4379043: goto L18;
            case 37232917: goto L14;
            case 92909918: goto L10;
            case 156108012: goto L6;
            default: goto L69;
        };
    L69:
        switch(r1) {
            case 0: goto L103;
            case 1: goto L101;
            case 2: goto L99;
            case 3: goto L97;
            case 4: goto L95;
            case 5: goto L93;
            case 6: goto L91;
            case 7: goto L89;
            case 8: goto L87;
            case 9: goto L85;
            case 10: goto L83;
            case 11: goto L81;
            case 12: goto L79;
            case 13: goto L77;
            case 14: goto L75;
            case 15: goto L73;
            default: goto L70;
        };
    L70:
        return null;
    L73:
        return new a();
    L75:
        return new a();
    L77:
        return new d();
    L79:
        return new c();
    L81:
        return new h();
    L83:
        return new f();
    L85:
        return new e();
    L87:
        return new a();
    L89:
        return new l();
    L91:
        return new k();
    L93:
        return new g();
    L95:
        return new p();
    L97:
        return new o();
    L99:
        return new n();
    L101:
        return new j();
    L103:
        return new i();
    L6:
        if (r2.equals("waveOffset") == false) goto L69;
        r1 = 15;
        goto L69
    L10:
        if (r2.equals("alpha") == false) goto L69;
        r1 = 14;
        goto L69
    L14:
        if (r2.equals("transitionPathRotate") == false) goto L69;
        r1 = 13;
        goto L69
    L18:
        if (r2.equals("elevation") == false) goto L69;
        r1 = 12;
        goto L69
    L22:
        if (r2.equals("rotation") == false) goto L69;
        r1 = 11;
        goto L69
    L26:
        if (r2.equals("transformPivotY") == false) goto L69;
        r1 = 10;
        goto L69
    L30:
        if (r2.equals("transformPivotX") == false) goto L69;
        r1 = 9;
        goto L69
    L34:
        if (r2.equals("waveVariesBy") == false) goto L69;
        r1 = 8;
        goto L69
    L38:
        if (r2.equals("scaleY") == false) goto L69;
        r1 = 7;
        goto L69
    L42:
        if (r2.equals("scaleX") == false) goto L69;
        r1 = 6;
        goto L69
    L46:
        if (r2.equals("progress") == false) goto L69;
        r1 = 5;
        goto L69
    L50:
        if (r2.equals("translationZ") == false) goto L69;
        r1 = 4;
        goto L69
    L54:
        if (r2.equals("translationY") == false) goto L69;
        r1 = 3;
        goto L69
    L58:
        if (r2.equals("translationX") == false) goto L69;
        r1 = 2;
        goto L69
    L62:
        if (r2.equals("rotationY") == false) goto L69;
        r1 = 1;
        goto L69
    L66:
        if (r2.equals("rotationX") == false) goto L69;
        r1 = 0;
        goto L69
    }

    public float a(float r4) {
        return (float) this.a.c(r4, 0);
    }

    public float b(float r4) {
        return (float) this.a.f(r4, 0);
    }

    public void e(int r4, float r5) {
        int[] r0 = this.b;
        if (r0.length >= (this.d + 1)) goto L5;
        this.b = Arrays.copyOf(r0, r0.length * 2);
        float[] r1 = this.c;
        this.c = Arrays.copyOf(r1, r1.length * 2);
    L5:
        int[] r2 = this.b;
        int r3 = this.d;
        r2[r3] = r4;
        this.c[r3] = r5;
        this.d = r3 + 1;
    }

    public abstract void f(View r1, float r2);

    public void g(String r1) {
        this.e = r1;
    }

    public void h(int r10) {
        int r0 = this.d;
        if (r0 != 0) goto L5;
        return;
    L5:
        m.a(this.b, this.c, 0, r0 - 1);
        int r1 = 1;
        int r2 = 1;
    L7:
        if (r1 >= this.d) goto L12;
        int[] r3 = this.b;
        if (r3[r1 - 1] == r3[r1]) goto L11;
        r2 = r2 + 1;
    L11:
        r1 = r1 + 1;
        goto L7
    L12:
        double[] r4 = new double[r2];
        double[][] r5 = (double[][]) Array.newInstance(Double.TYPE, new int[]{r2, 1});
        int r6 = 0;
        int r7 = 0;
    L14:
        if (r6 >= this.d) goto L21;
        if (r6 <= 0) goto L19;
        int[] r8 = this.b;
        if (r8[r6] != r8[r6 - 1]) goto L19;
    L20:
        r6 = r6 + 1;
    L19:
        r4[r7] = ((double) this.b[r6]) * 0.01d;
        r5[r7][0] = this.c[r6];
        r7 = r7 + 1;
        goto L20
    L21:
        this.a = androidx.constraintlayout.motion.utils.b.a(r10, r4, r5);
    }

    public String toString() {
        String r0 = this.e;
        DecimalFormat r1 = new DecimalFormat("##.##");
        int r2 = 0;
    L4:
        if (r2 >= this.d) goto L6;
        r0 = r0 + "[" + this.b[r2] + " , " + r1.format(this.c[r2]) + "] ";
        r2 = r2 + 1;
        goto L4
    L6:
        return r0;
    }
}
