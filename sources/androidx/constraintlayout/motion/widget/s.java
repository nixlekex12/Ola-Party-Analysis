package androidx.constraintlayout.motion.widget;

import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.text.DecimalFormat;

/* JADX INFO: loaded from: classes.dex */
public abstract class s {
    private static float k = 6.2831855f;
    protected androidx.constraintlayout.motion.utils.b a;
    protected int b;
    protected int[] c;
    protected float[][] d;
    private int e;
    private String f;
    private float[] g;
    protected boolean h;
    long i;
    float j;

    static class a extends s {
        a() {
        }

        @Override // androidx.constraintlayout.motion.widget.s
        public boolean f(View r7, float r8, long r9, androidx.constraintlayout.motion.widget.e r11) {
            r7.setAlpha(b(r8, r9, r7, r11));
            return this.h;
        }
    }

    static class b extends s {
        String l;
        SparseArray<ConstraintAttribute> m;
        SparseArray<float[]> n;
        float[] o;
        float[] p;

        public b(String r2, SparseArray<ConstraintAttribute> r3) {
            this.n = new SparseArray();
            this.l = r2.split(",")[1];
            this.m = r3;
        }

        @Override // androidx.constraintlayout.motion.widget.s
        public void e(int r1, float r2, float r3, int r4, float r5) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute,...)");
        }

        @Override // androidx.constraintlayout.motion.widget.s
        public boolean f(View r18, float r19, long r20, androidx.constraintlayout.motion.widget.e r22) {
            this.a.e(r19, this.o);
            float[] r4 = this.o;
            float r5 = r4[r4.length - 2];
            float r6 = r4[r4.length - 1];
            long r8 = r20 - this.i;
            if (Float.isNaN(this.j) == false) goto L7;
            float r7 = r22.a(r18, this.l, 0);
            this.j = r7;
            if (Float.isNaN(r7) == false) goto L7;
            this.j = 0.0f;
        L7:
            float r9 = (float) ((((double) this.j) + ((r8 * 1.0E-9d) * ((double) r5))) % 1.0d);
            this.j = r9;
            this.i = r20;
            float r2 = a(r9);
            this.h = false;
            int r3 = 0;
        L8:
            float[] r10 = this.p;
            if (r3 >= r10.length) goto L15;
            boolean r11 = this.h;
            float r12 = this.o[r3];
            if (r12 == 0.0d) goto L13;
            boolean r13 = true;
        L14:
            this.h = r11 | r13;
            r10[r3] = (r12 * r2) + r6;
            r3 = r3 + 1;
            goto L8
        L13:
            r13 = false;
            goto L14
        L15:
            this.m.valueAt(0).i(r18, this.p);
            if (r5 == 0.0f) goto L19;
            this.h = true;
        L19:
            return this.h;
        }

        @Override // androidx.constraintlayout.motion.widget.s
        public void i(int r15) {
            int r0 = this.m.size();
            int r1 = this.m.valueAt(0).f();
            double[] r3 = new double[r0];
            int r4 = r1 + 2;
            this.o = new float[r4];
            this.p = new float[r1];
            double[][] r5 = (double[][]) Array.newInstance(Double.TYPE, new int[]{r0, r4});
            int r6 = 0;
        L3:
            if (r6 >= r0) goto L9;
            int r7 = this.m.keyAt(r6);
            ConstraintAttribute r8 = this.m.valueAt(r6);
            float[] r9 = this.n.valueAt(r6);
            r3[r6] = ((double) r7) * 0.01d;
            r8.e(this.o);
            int r10 = 0;
        L5:
            float[] r11 = this.o;
            if (r10 >= r11.length) goto L8;
            r5[r6][r10] = r11[r10];
            r10 = r10 + 1;
            goto L5
        L8:
            double[] r12 = r5[r6];
            r12[r1] = r9[0];
            r12[r1 + 1] = r9[1];
            r6 = r6 + 1;
            goto L3
        L9:
            this.a = androidx.constraintlayout.motion.utils.b.a(r15, r3, r5);
        }

        public void j(int r3, ConstraintAttribute r4, float r5, int r6, float r7) {
            this.m.append(r3, r4);
            this.n.append(r3, new float[]{r5, r7});
            this.b = Math.max(this.b, r6);
        }
    }

    static class c extends s {
        c() {
        }

        @Override // androidx.constraintlayout.motion.widget.s
        public boolean f(View r7, float r8, long r9, androidx.constraintlayout.motion.widget.e r11) {
            r7.setElevation(b(r8, r9, r7, r11));
            return this.h;
        }
    }

    static class d extends s {
        d() {
        }

        @Override // androidx.constraintlayout.motion.widget.s
        public boolean f(View r1, float r2, long r3, androidx.constraintlayout.motion.widget.e r5) {
            return this.h;
        }

        public boolean j(View r7, androidx.constraintlayout.motion.widget.e r8, float r9, long r10, double r12, double r14) {
            r7.setRotation(b(r9, r10, r7, r8) + ((float) Math.toDegrees(Math.atan2(r14, r12))));
            return this.h;
        }
    }

    static class e extends s {
        boolean l;

        e() {
        }

        @Override // androidx.constraintlayout.motion.widget.s
        public boolean f(View r14, float r15, long r16, androidx.constraintlayout.motion.widget.e r18) {
            if ((r14 instanceof MotionLayout) == false) goto L6;
            ((MotionLayout) r14).setProgress(b(r15, r16, r14, r18));
        L21:
            return this.h;
        L6:
            if (this.l == false) goto L8;
            return false;
        L8:
            Method r1 = null;
            r1 = r14.getClass().getMethod("setProgress", new Class[]{Float.TYPE});     // Catch: NoSuchMethodException -> L11
        L12:
            Method r11 = r1;
            if (r11 == null) goto L21;
            r11.invoke(r14, new Object[]{Float.valueOf(b(r15, r16, r14, r18))});     // Catch: InvocationTargetException -> L16 Throwable -> L18
        L18:
            e = move-exception;
            Log.e("SplineSet", "unable to setProgress", e);
        L11:
            this.l = true;
            goto L12
        }
    }

    static class f extends s {
        f() {
        }

        @Override // androidx.constraintlayout.motion.widget.s
        public boolean f(View r7, float r8, long r9, androidx.constraintlayout.motion.widget.e r11) {
            r7.setRotation(b(r8, r9, r7, r11));
            return this.h;
        }
    }

    static class g extends s {
        g() {
        }

        @Override // androidx.constraintlayout.motion.widget.s
        public boolean f(View r7, float r8, long r9, androidx.constraintlayout.motion.widget.e r11) {
            r7.setRotationX(b(r8, r9, r7, r11));
            return this.h;
        }
    }

    static class h extends s {
        h() {
        }

        @Override // androidx.constraintlayout.motion.widget.s
        public boolean f(View r7, float r8, long r9, androidx.constraintlayout.motion.widget.e r11) {
            r7.setRotationY(b(r8, r9, r7, r11));
            return this.h;
        }
    }

    static class i extends s {
        i() {
        }

        @Override // androidx.constraintlayout.motion.widget.s
        public boolean f(View r7, float r8, long r9, androidx.constraintlayout.motion.widget.e r11) {
            r7.setScaleX(b(r8, r9, r7, r11));
            return this.h;
        }
    }

    static class j extends s {
        j() {
        }

        @Override // androidx.constraintlayout.motion.widget.s
        public boolean f(View r7, float r8, long r9, androidx.constraintlayout.motion.widget.e r11) {
            r7.setScaleY(b(r8, r9, r7, r11));
            return this.h;
        }
    }

    private static class k {
        static void a(int[] r6, float[][] r7, int r8, int r9) {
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

        private static int b(int[] r3, float[][] r4, int r5, int r6) {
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

        private static void c(int[] r2, float[][] r3, int r4, int r5) {
            int r0 = r2[r4];
            r2[r4] = r2[r5];
            r2[r5] = r0;
            float[] r6 = r3[r4];
            r3[r4] = r3[r5];
            r3[r5] = r6;
        }
    }

    static class l extends s {
        l() {
        }

        @Override // androidx.constraintlayout.motion.widget.s
        public boolean f(View r7, float r8, long r9, androidx.constraintlayout.motion.widget.e r11) {
            r7.setTranslationX(b(r8, r9, r7, r11));
            return this.h;
        }
    }

    static class m extends s {
        m() {
        }

        @Override // androidx.constraintlayout.motion.widget.s
        public boolean f(View r7, float r8, long r9, androidx.constraintlayout.motion.widget.e r11) {
            r7.setTranslationY(b(r8, r9, r7, r11));
            return this.h;
        }
    }

    static class n extends s {
        n() {
        }

        @Override // androidx.constraintlayout.motion.widget.s
        public boolean f(View r7, float r8, long r9, androidx.constraintlayout.motion.widget.e r11) {
            r7.setTranslationZ(b(r8, r9, r7, r11));
            return this.h;
        }
    }

    static {
    }

    public s() {
        this.c = new int[10];
        Class r1 = Float.TYPE;
        this.d = (float[][]) Array.newInstance(r1, new int[]{10, 3});
        this.g = new float[3];
        this.j = Float.NaN;
    }

    static s c(String r1, SparseArray<ConstraintAttribute> r2) {
        return new b(r1, r2);
    }

    static s d(String r2, long r3) {
        r2.hashCode();
        byte r1 = -1;
        switch(r2.hashCode()) {
            case -1249320806: goto L50;
            case -1249320805: goto L46;
            case -1225497657: goto L42;
            case -1225497656: goto L38;
            case -1225497655: goto L34;
            case -1001078227: goto L30;
            case -908189618: goto L26;
            case -908189617: goto L22;
            case -40300674: goto L18;
            case -4379043: goto L14;
            case 37232917: goto L10;
            case 92909918: goto L6;
            default: goto L53;
        };
    L53:
        switch(r1) {
            case 0: goto L67;
            case 1: goto L66;
            case 2: goto L65;
            case 3: goto L64;
            case 4: goto L63;
            case 5: goto L62;
            case 6: goto L61;
            case 7: goto L60;
            case 8: goto L59;
            case 9: goto L58;
            case 10: goto L57;
            case 11: goto L56;
            default: goto L54;
        };
    L54:
        return null;
    L56:
        s r4 = new a();
    L68:
        r4.g(r3);
        return r4;
    L57:
        r4 = new d();
        goto L68
    L58:
        r4 = new c();
        goto L68
    L59:
        r4 = new f();
        goto L68
    L60:
        r4 = new j();
        goto L68
    L61:
        r4 = new i();
        goto L68
    L62:
        r4 = new e();
        goto L68
    L63:
        r4 = new n();
        goto L68
    L64:
        r4 = new m();
        goto L68
    L65:
        r4 = new l();
        goto L68
    L66:
        r4 = new h();
        goto L68
    L67:
        r4 = new g();
        goto L68
    L6:
        if (r2.equals("alpha") == false) goto L53;
        r1 = 11;
        goto L53
    L10:
        if (r2.equals("transitionPathRotate") == false) goto L53;
        r1 = 10;
        goto L53
    L14:
        if (r2.equals("elevation") == false) goto L53;
        r1 = 9;
        goto L53
    L18:
        if (r2.equals("rotation") == false) goto L53;
        r1 = 8;
        goto L53
    L22:
        if (r2.equals("scaleY") == false) goto L53;
        r1 = 7;
        goto L53
    L26:
        if (r2.equals("scaleX") == false) goto L53;
        r1 = 6;
        goto L53
    L30:
        if (r2.equals("progress") == false) goto L53;
        r1 = 5;
        goto L53
    L34:
        if (r2.equals("translationZ") == false) goto L53;
        r1 = 4;
        goto L53
    L38:
        if (r2.equals("translationY") == false) goto L53;
        r1 = 3;
        goto L53
    L42:
        if (r2.equals("translationX") == false) goto L53;
        r1 = 2;
        goto L53
    L46:
        if (r2.equals("rotationY") == false) goto L53;
        r1 = 1;
        goto L53
    L50:
        if (r2.equals("rotationX") == false) goto L53;
        r1 = 0;
        goto L53
    }

    protected float a(float r4) {
        switch(this.b) {
            case 1: goto L16;
            case 2: goto L14;
            case 3: goto L13;
            case 4: goto L11;
            case 5: goto L10;
            case 6: goto L6;
            default: goto L5;
        };
    L6:
        float r5 = 1.0f - Math.abs(((r4 * 4.0f) % 4.0f) - 2.0f);
        float r6 = r5 * r5;
    L8:
        return 1.0f - r6;
    L11:
        r6 = ((r4 * 2.0f) + 1.0f) % 2.0f;
        goto L8
    L14:
        r6 = Math.abs(r4);
        goto L8
    L5:
        return (float) Math.sin(r4 * k);
    L10:
        return (float) Math.cos(r4 * k);
    L13:
        return (((r4 * 2.0f) + 1.0f) % 2.0f) - 1.0f;
    L16:
        return Math.signum(r4 * k);
    }

    public float b(float r19, long r20, View r22, androidx.constraintlayout.motion.widget.e r23) {
        this.a.e(r19, this.g);
        float[] r5 = this.g;
        float r7 = r5[1];
        if (r7 != 0.0f) goto L7;
        this.h = false;
        return r5[2];
    L7:
        if (Float.isNaN(this.j) == false) goto L11;
        float r6 = r23.a(r22, this.f, 0);
        this.j = r6;
        if (Float.isNaN(r6) == false) goto L11;
        this.j = 0.0f;
    L11:
        float r8 = (float) ((((double) this.j) + (((r20 - this.i) * 1.0E-9d) * ((double) r7))) % 1.0d);
        this.j = r8;
        r23.b(r22, this.f, 0, r8);
        this.i = r20;
        float r1 = this.g[0];
        float r2 = (a(this.j) * r1) + this.g[2];
        if (r1 != 0.0f) goto L16;
        if (r7 != 0.0f) goto L16;
        boolean r9 = false;
    L17:
        this.h = r9;
        return r2;
    L16:
        r9 = true;
        goto L17
    }

    public void e(int r3, float r4, float r5, int r6, float r7) {
        int[] r0 = this.c;
        int r1 = this.e;
        r0[r1] = r3;
        float[] r8 = this.d[r1];
        r8[0] = r4;
        r8[1] = r5;
        r8[2] = r7;
        this.b = Math.max(this.b, r6);
        this.e++;
    }

    public abstract boolean f(View r1, float r2, long r3, androidx.constraintlayout.motion.widget.e r5);

    protected void g(long r1) {
        this.i = r1;
    }

    public void h(String r1) {
        this.f = r1;
    }

    public void i(int r12) {
        int r0 = this.e;
        if (r0 != 0) goto L6;
        Log.e("SplineSet", "Error no points added to " + this.f);
        return;
    L6:
        k.a(this.c, this.d, 0, r0 - 1);
        int r1 = 1;
        int r2 = 0;
    L7:
        int[] r3 = this.c;
        if (r1 >= r3.length) goto L13;
        if (r3[r1] == r3[r1 - 1]) goto L12;
        r2 = r2 + 1;
    L12:
        r1 = r1 + 1;
        goto L7
    L13:
        if (r2 != 0) goto L15;
        r2 = 1;
    L15:
        double[] r4 = new double[r2];
        double[][] r5 = (double[][]) Array.newInstance(Double.TYPE, new int[]{r2, 3});
        int r6 = 0;
        int r7 = 0;
    L17:
        if (r6 >= this.e) goto L24;
        if (r6 <= 0) goto L22;
        int[] r8 = this.c;
        if (r8[r6] != r8[r6 - 1]) goto L22;
    L23:
        r6 = r6 + 1;
    L22:
        r4[r7] = ((double) this.c[r6]) * 0.01d;
        double[] r9 = r5[r7];
        float[] r10 = this.d[r6];
        r9[0] = r10[0];
        r9[1] = r10[1];
        r9[2] = r10[2];
        r7 = r7 + 1;
        goto L23
    L24:
        this.a = androidx.constraintlayout.motion.utils.b.a(r12, r4, r5);
    }

    public String toString() {
        String r0 = this.f;
        DecimalFormat r1 = new DecimalFormat("##.##");
        int r2 = 0;
    L4:
        if (r2 >= this.e) goto L6;
        r0 = r0 + "[" + this.c[r2] + " , " + r1.format(this.d[r2]) + "] ";
        r2 = r2 + 1;
        goto L4
    L6:
        return r0;
    }
}
