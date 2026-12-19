package androidx.constraintlayout.motion.widget;

import android.annotation.TargetApi;
import android.util.Log;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintAttribute;
import com.huawei.hms.api.ConnectionResult;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {
    private androidx.constraintlayout.motion.utils.b a;
    private d b;
    protected ConstraintAttribute c;
    private String d;
    private int e;
    public int f;
    ArrayList<p> g;

    class a implements Comparator<p> {
        final /* synthetic */ g a;

        a(g r1) {
            this.a = r1;
        }

        public int a(p r1, p r2) {
            return Integer.compare(r1.a, r2.a);
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(p r1, p r2) {
            return a(r1, r2);
        }
    }

    static class b extends g {
        b() {
        }

        @Override // androidx.constraintlayout.motion.widget.g
        public void f(View r1, float r2) {
            r1.setAlpha(a(r2));
        }
    }

    static class c extends g {
        float[] h;

        c() {
            this.h = new float[1];
        }

        @Override // androidx.constraintlayout.motion.widget.g
        public void f(View r3, float r4) {
            this.h[0] = a(r4);
            this.c.i(r3, this.h);
        }
    }

    static class d {
        private final int a;
        androidx.constraintlayout.motion.utils.f b;
        float[] c;
        double[] d;
        float[] e;
        float[] f;
        float[] g;
        int h;
        androidx.constraintlayout.motion.utils.b i;
        double[] j;
        double[] k;
        float l;
        public HashMap<String, ConstraintAttribute> m;

        d(int r2, int r3, int r4) {
            this.b = new androidx.constraintlayout.motion.utils.f();
            this.m = new HashMap();
            this.h = r2;
            this.a = r3;
            this.b.g(r2);
            this.c = new float[r4];
            this.d = new double[r4];
            this.e = new float[r4];
            this.f = new float[r4];
            this.g = new float[r4];
        }

        public double a(float r10) {
            androidx.constraintlayout.motion.utils.b r0 = this.i;
            if (r0 == null) goto L5;
            double r3 = r10;
            r0.g(r3, this.k);
            this.i.d(r3, this.j);
        L6:
            double r4 = r10;
            double r5 = this.b.e(r4);
            double r6 = this.b.d(r4);
            double[] r11 = this.k;
            return (r11[0] + (r5 * r11[1])) + (r6 * this.j[1]);
        L5:
            double[] r1 = this.k;
            r1[0] = 0.0d;
            r1[1] = 0.0d;
            goto L6
        }

        public double b(float r7) {
            androidx.constraintlayout.motion.utils.b r0 = this.i;
            if (r0 == null) goto L5;
            r0.d(r7, this.j);
        L7:
            return this.j[0] + (this.b.e(r7) * this.j[1]);
        L5:
            double[] r1 = this.j;
            r1[0] = this.f[0];
            r1[1] = this.c[0];
            goto L7
        }

        public void c(int r6, int r7, float r8, float r9, float r10) {
            this.d[r6] = ((double) r7) / 100.0d;
            this.e[r6] = r8;
            this.f[r6] = r9;
            this.c[r6] = r10;
        }

        public void d(float r9) {
            this.l = r9;
            double[][] r10 = (double[][]) Array.newInstance(Double.TYPE, new int[]{this.d.length, 2});
            float[] r1 = this.c;
            this.j = new double[r1.length + 1];
            this.k = new double[r1.length + 1];
            if (this.d[0] <= 0.0d) goto L5;
            this.b.a(0.0d, this.e[0]);
        L5:
            double[] r2 = this.d;
            int r3 = r2.length - 1;
            if (r2[r3] >= 1.0d) goto L8;
            this.b.a(1.0d, this.e[r3]);
        L8:
            int r4 = 0;
        L10:
            if (r4 >= r10.length) goto L16;
            r10[r4][0] = this.f[r4];
            int r5 = 0;
        L12:
            float[] r6 = this.c;
            if (r5 >= r6.length) goto L15;
            r10[r5][1] = r6[r5];
            r5 = r5 + 1;
            goto L12
        L15:
            this.b.a(this.d[r4], this.e[r4]);
            r4 = r4 + 1;
            goto L10
        L16:
            this.b.f();
            double[] r7 = this.d;
            if (r7.length <= 1) goto L19;
            androidx.constraintlayout.motion.utils.b r11 = androidx.constraintlayout.motion.utils.b.a(0, r7, r10);
        L20:
            this.i = r11;
            return;
        L19:
            r11 = null;
            goto L20
        }
    }

    static class e extends g {
        e() {
        }

        @Override // androidx.constraintlayout.motion.widget.g
        public void f(View r1, float r2) {
            r1.setElevation(a(r2));
        }
    }

    static class f extends g {
        f() {
        }

        @Override // androidx.constraintlayout.motion.widget.g
        public void f(View r1, float r2) {
        }

        public void j(View r1, float r2, double r3, double r5) {
            r1.setRotation(a(r2) + ((float) Math.toDegrees(Math.atan2(r5, r3))));
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.motion.widget.g$g, reason: collision with other inner class name */
    static class C0030g extends g {
        boolean h;

        C0030g() {
        }

        @Override // androidx.constraintlayout.motion.widget.g
        public void f(View r10, float r11) {
            if ((r10 instanceof MotionLayout) == false) goto L6;
            ((MotionLayout) r10).setProgress(a(r11));
            return;
        L6:
            if (this.h == false) goto L8;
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
            Log.e("KeyCycleOscillator", "unable to setProgress", e);
            return;
        L25:
            return;
        L11:
            this.h = true;
            goto L12
        }
    }

    static class h extends g {
        h() {
        }

        @Override // androidx.constraintlayout.motion.widget.g
        public void f(View r1, float r2) {
            r1.setRotation(a(r2));
        }
    }

    static class i extends g {
        i() {
        }

        @Override // androidx.constraintlayout.motion.widget.g
        public void f(View r1, float r2) {
            r1.setRotationX(a(r2));
        }
    }

    static class j extends g {
        j() {
        }

        @Override // androidx.constraintlayout.motion.widget.g
        public void f(View r1, float r2) {
            r1.setRotationY(a(r2));
        }
    }

    static class k extends g {
        k() {
        }

        @Override // androidx.constraintlayout.motion.widget.g
        public void f(View r1, float r2) {
            r1.setScaleX(a(r2));
        }
    }

    static class l extends g {
        l() {
        }

        @Override // androidx.constraintlayout.motion.widget.g
        public void f(View r1, float r2) {
            r1.setScaleY(a(r2));
        }
    }

    static class m extends g {
        m() {
        }

        @Override // androidx.constraintlayout.motion.widget.g
        public void f(View r1, float r2) {
            r1.setTranslationX(a(r2));
        }
    }

    static class n extends g {
        n() {
        }

        @Override // androidx.constraintlayout.motion.widget.g
        public void f(View r1, float r2) {
            r1.setTranslationY(a(r2));
        }
    }

    static class o extends g {
        o() {
        }

        @Override // androidx.constraintlayout.motion.widget.g
        public void f(View r1, float r2) {
            r1.setTranslationZ(a(r2));
        }
    }

    static class p {
        int a;
        float b;
        float c;
        float d;

        public p(int r1, float r2, float r3, float r4) {
            this.a = r1;
            this.b = r4;
            this.c = r3;
            this.d = r2;
        }
    }

    public g() {
        this.g = new ArrayList();
    }

    static g c(String r2) {
        if (r2.startsWith("CUSTOM") == true) goto L5;
        byte r0 = -1;
        switch(r2.hashCode()) {
            case -1249320806: goto L62;
            case -1249320805: goto L58;
            case -1225497657: goto L54;
            case -1225497656: goto L50;
            case -1225497655: goto L46;
            case -1001078227: goto L42;
            case -908189618: goto L38;
            case -908189617: goto L34;
            case -797520672: goto L30;
            case -40300674: goto L26;
            case -4379043: goto L22;
            case 37232917: goto L18;
            case 92909918: goto L14;
            case 156108012: goto L10;
            default: goto L65;
        };
    L65:
        switch(r0) {
            case 0: goto L95;
            case 1: goto L93;
            case 2: goto L91;
            case 3: goto L89;
            case 4: goto L87;
            case 5: goto L85;
            case 6: goto L83;
            case 7: goto L81;
            case 8: goto L79;
            case 9: goto L77;
            case 10: goto L75;
            case 11: goto L73;
            case 12: goto L71;
            case 13: goto L69;
            default: goto L66;
        };
    L66:
        return null;
    L69:
        return new b();
    L71:
        return new b();
    L73:
        return new f();
    L75:
        return new e();
    L77:
        return new h();
    L79:
        return new b();
    L81:
        return new l();
    L83:
        return new k();
    L85:
        return new C0030g();
    L87:
        return new o();
    L89:
        return new n();
    L91:
        return new m();
    L93:
        return new j();
    L95:
        return new i();
    L10:
        if (r2.equals("waveOffset") == false) goto L65;
        r0 = 13;
        goto L65
    L14:
        if (r2.equals("alpha") == false) goto L65;
        r0 = 12;
        goto L65
    L18:
        if (r2.equals("transitionPathRotate") == false) goto L65;
        r0 = 11;
        goto L65
    L22:
        if (r2.equals("elevation") == false) goto L65;
        r0 = 10;
        goto L65
    L26:
        if (r2.equals("rotation") == false) goto L65;
        r0 = 9;
        goto L65
    L30:
        if (r2.equals("waveVariesBy") == false) goto L65;
        r0 = 8;
        goto L65
    L34:
        if (r2.equals("scaleY") == false) goto L65;
        r0 = 7;
        goto L65
    L38:
        if (r2.equals("scaleX") == false) goto L65;
        r0 = 6;
        goto L65
    L42:
        if (r2.equals("progress") == false) goto L65;
        r0 = 5;
        goto L65
    L46:
        if (r2.equals("translationZ") == false) goto L65;
        r0 = 4;
        goto L65
    L50:
        if (r2.equals("translationY") == false) goto L65;
        r0 = 3;
        goto L65
    L54:
        if (r2.equals("translationX") == false) goto L65;
        r0 = 2;
        goto L65
    L58:
        if (r2.equals("rotationY") == false) goto L65;
        r0 = 1;
        goto L65
    L62:
        if (r2.equals("rotationX") == false) goto L65;
        r0 = 0;
        goto L65
    L5:
        return new c();
    }

    public float a(float r3) {
        return (float) this.b.b(r3);
    }

    public float b(float r3) {
        return (float) this.b.a(r3);
    }

    public void d(int r3, int r4, int r5, float r6, float r7, float r8) {
        this.g.add(new p(r3, r6, r7, r8));
        if (r5 == (-1)) goto L5;
        this.f = r5;
    L5:
        this.e = r4;
    }

    public void e(int r3, int r4, int r5, float r6, float r7, float r8, ConstraintAttribute r9) {
        this.g.add(new p(r3, r6, r7, r8));
        if (r5 == (-1)) goto L5;
        this.f = r5;
    L5:
        this.e = r4;
        this.c = r9;
    }

    public abstract void f(View r1, float r2);

    public void g(String r1) {
        this.d = r1;
    }

    @TargetApi(ConnectionResult.SERVICE_MISSING_PERMISSION)
    public void h(float r15) {
        int r0 = this.g.size();
        if (r0 != 0) goto L5;
        return;
    L5:
        Collections.sort(this.g, new a(this));
        double[] r1 = new double[r0];
        double[][] r3 = (double[][]) Array.newInstance(Double.TYPE, new int[]{r0, 2});
        this.b = new d(this.e, this.f, r0);
        Iterator<p> r2 = this.g.iterator();
        int r11 = 0;
    L7:
        if (r2.hasNext() == false) goto L9;
        p r5 = r2.next();
        float r8 = r5.d;
        r1[r11] = ((double) r8) * 0.01d;
        double[] r6 = r3[r11];
        float r10 = r5.b;
        r6[0] = r10;
        float r9 = r5.c;
        r6[1] = r9;
        this.b.c(r11, r5.a, r8, r9, r10);
        r11 = r11 + 1;
        goto L7
    L9:
        this.b.d(r15);
        this.a = androidx.constraintlayout.motion.utils.b.a(0, r1, r3);
    }

    public boolean i() {
        if (this.f == 1) goto L7;
        return false;
    L7:
        return true;
    }

    public String toString() {
        String r0 = this.d;
        DecimalFormat r1 = new DecimalFormat("##.##");
        Iterator<p> r2 = this.g.iterator();
    L4:
        if (r2.hasNext() == false) goto L6;
        p r3 = r2.next();
        r0 = r0 + "[" + r3.a + " , " + r1.format(r3.b) + "] ";
        goto L4
    L6:
        return r0;
    }
}
