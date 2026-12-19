package androidx.core.widget;

import android.content.res.Resources;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements View.OnTouchListener {
    private static final int s = 0;
    final C0051a a;
    private final Interpolator b;
    final View c;
    private Runnable d;
    private float[] f;
    private float[] g;
    private int h;
    private int i;
    private float[] j;
    private float[] k;
    private float[] l;
    private boolean m;
    boolean n;
    boolean o;
    boolean p;
    private boolean q;
    private boolean r;

    /* JADX INFO: renamed from: androidx.core.widget.a$a, reason: collision with other inner class name */
    private static class C0051a {
        private int a;
        private int b;
        private float c;
        private float d;
        private long e;
        private long f;
        private int g;
        private int h;
        private long i;
        private float j;
        private int k;

        C0051a() {
            this.e = Long.MIN_VALUE;
            this.i = -1;
        }

        private float e(long r10) {
            long r0 = this.e;
            if (r10 >= r0) goto L5;
            return 0.0f;
        L5:
            long r3 = this.i;
            if (r3 < 0) goto L13;
            if (r10 < r3) goto L13;
            float r1 = this.j;
            return (1.0f - r1) + (r1 * a.e((r10 - r3) / this.k, 0.0f, 1.0f));
        L13:
            return a.e((r10 - r0) / this.a, 0.0f, 1.0f) * 0.5f;
        }

        private float g(float r3) {
            return (((-4.0f) * r3) * r3) + (r3 * 4.0f);
        }

        public void a() {
            if (this.f == 0) goto L7;
            long r0 = AnimationUtils.currentAnimationTimeMillis();
            float r2 = g(e(r0));
            long r3 = r0 - this.f;
            this.f = r0;
            float r1 = r3 * r2;
            this.g = (int) (this.c * r1);
            this.h = (int) (r1 * this.d);
            return;
        L7:
            throw new RuntimeException("Cannot compute scroll delta before calling start()");
        }

        public int b() {
            return this.g;
        }

        public int c() {
            return this.h;
        }

        public int d() {
            float r0 = this.c;
            return (int) (r0 / Math.abs(r0));
        }

        public int f() {
            float r0 = this.d;
            return (int) (r0 / Math.abs(r0));
        }

        public boolean h() {
            if (this.i > 0) goto L5;
        L7:
            return false;
        L5:
            if (AnimationUtils.currentAnimationTimeMillis() <= (this.i + ((long) this.k))) goto L7;
            return true;
        }

        public void i() {
            long r0 = AnimationUtils.currentAnimationTimeMillis();
            this.k = a.f((int) (r0 - this.e), 0, this.b);
            this.j = e(r0);
            this.i = r0;
        }

        public void j(int r1) {
            this.b = r1;
        }

        public void k(int r1) {
            this.a = r1;
        }

        public void l(float r1, float r2) {
            this.c = r1;
            this.d = r2;
        }

        public void m() {
            long r0 = AnimationUtils.currentAnimationTimeMillis();
            this.e = r0;
            this.i = -1;
            this.f = r0;
            this.j = 0.5f;
            this.g = 0;
            this.h = 0;
        }
    }

    private class b implements Runnable {
        final /* synthetic */ a a;

        b(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            a r0 = this.a;
            if (r0.p == true) goto L6;
            return;
        L6:
            if (r0.n == false) goto L8;
            r0.n = false;
            r0.a.m();
        L8:
            C0051a r1 = this.a.a;
            if (r1.h() == false) goto L11;
        L18:
            this.a.p = false;
            return;
        L11:
            if (this.a.u() == false) goto L18;
            a r2 = this.a;
            if (r2.o == false) goto L16;
            r2.o = false;
            r2.c();
        L16:
            r1.a();
            int r3 = r1.b();
            int r4 = r1.c();
            this.a.j(r3, r4);
            ViewCompat.p0(this.a.c, this);
        }
    }

    static {
        s = ViewConfiguration.getTapTimeout();
    }

    public a(@NonNull View r4) {
        this.a = new C0051a();
        this.b = new AccelerateInterpolator();
        this.f = new float[]{0.0f, 0.0f};
        this.g = new float[]{Float.MAX_VALUE, Float.MAX_VALUE};
        this.j = new float[]{0.0f, 0.0f};
        this.k = new float[]{0.0f, 0.0f};
        this.l = new float[]{Float.MAX_VALUE, Float.MAX_VALUE};
        this.c = r4;
        float r5 = Resources.getSystem().getDisplayMetrics().density;
        float r0 = (int) ((1575.0f * r5) + 0.5f);
        o(r0, r0);
        float r6 = (int) ((r5 * 315.0f) + 0.5f);
        p(r6, r6);
        l(1);
        n(Float.MAX_VALUE, Float.MAX_VALUE);
        s(0.2f, 0.2f);
        t(1.0f, 1.0f);
        k(s);
        r(500);
        q(500);
    }

    private float d(int r4, float r5, float r6, float r7) {
        float r8 = h(this.f[r4], r6, this.g[r4], r5);
        if (r8 != 0.0f) goto L5;
        return 0.0f;
    L5:
        float r9 = this.j[r4];
        float r1 = this.k[r4];
        float r10 = this.l[r4];
        float r11 = r9 * r7;
        if (r8 <= 0.0f) goto L10;
        return e(r8 * r11, r1, r10);
    L10:
        return -e((-r8) * r11, r1, r10);
    }

    static float e(float r1, float r2, float r3) {
        if (r1 <= r3) goto L6;
        return r3;
    L6:
        if (r1 >= r2) goto L8;
        return r2;
    L8:
        return r1;
    }

    static int f(int r0, int r1, int r2) {
        if (r0 <= r2) goto L4;
        return r2;
    L4:
        if (r0 >= r1) goto L6;
        return r1;
    L6:
        return r0;
    }

    private float g(float r6, float r7) {
        if (r7 != 0.0f) goto L5;
        return 0.0f;
    L5:
        int r1 = this.h;
        if (r1 == 0) goto L16;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L12;
    L25:
        return 0.0f;
    L12:
        if (r6 >= 0.0f) goto L25;
        return r6 / (-r7);
    L16:
        if (r6 >= r7) goto L25;
        if (r6 < 0.0f) goto L22;
        return 1.0f - (r6 / r7);
    L22:
        if (this.p == false) goto L25;
        if (r1 != 1) goto L25;
        return 1.0f;
    }

    private float h(float r2, float r3, float r4, float r5) {
        float r6 = e(r2 * r3, 0.0f, r4);
        float r7 = g(r5, r6);
        float r8 = g(r3 - r5, r6) - r7;
        if (r8 >= 0.0f) goto L6;
        float r9 = -this.b.getInterpolation(-r8);
    L9:
        return e(r9, -1.0f, 1.0f);
    L6:
        if (r8 <= 0.0f) goto L10;
        r9 = this.b.getInterpolation(r8);
        goto L9
    L10:
        return 0.0f;
    }

    private void i() {
        if (this.n == false) goto L5;
        this.p = false;
        return;
    L5:
        this.a.i();
    }

    private void v() {
        if (this.d != null) goto L5;
        this.d = new b(this);
    L5:
        this.p = true;
        this.n = true;
        if (this.m == true) goto L10;
        int r1 = this.i;
        if (r1 <= 0) goto L10;
        ViewCompat.q0(this.c, this.d, r1);
    L11:
        this.m = true;
        return;
    L10:
        this.d.run();
        goto L11
    }

    public abstract boolean a(int r1);

    public abstract boolean b(int r1);

    void c() {
        long r2 = SystemClock.uptimeMillis();
        MotionEvent r0 = MotionEvent.obtain(r2, r2, 3, 0.0f, 0.0f, 0);
        this.c.onTouchEvent(r0);
        r0.recycle();
    }

    public abstract void j(int r1, int r2);

    @NonNull
    public a k(int r1) {
        this.i = r1;
        return this;
    }

    @NonNull
    public a l(int r1) {
        this.h = r1;
        return this;
    }

    public a m(boolean r2) {
        if (this.q == false) goto L6;
        if (r2 == true) goto L6;
        i();
    L6:
        this.q = r2;
        return this;
    }

    @NonNull
    public a n(float r3, float r4) {
        float[] r0 = this.g;
        r0[0] = r3;
        r0[1] = r4;
        return this;
    }

    @NonNull
    public a o(float r4, float r5) {
        float[] r0 = this.l;
        r0[0] = r4 / 1000.0f;
        r0[1] = r5 / 1000.0f;
        return this;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View r6, MotionEvent r7) {
        if (this.q == true) goto L5;
        return false;
    L5:
        int r0 = r7.getActionMasked();
        if (r0 == 0) goto L14;
        if (r0 != 1) goto L9;
    L13:
        i();
    L21:
        if (this.r == true) goto L23;
        return false;
    L23:
        if (this.p == false) goto L27;
        return true;
    L27:
        return false;
    L9:
        if (r0 != 2) goto L11;
    L15:
        this.a.l(d(0, r7.getX(), r6.getWidth(), this.c.getWidth()), d(1, r7.getY(), r6.getHeight(), this.c.getHeight()));
        if (this.p == true) goto L21;
        if (u() == false) goto L21;
        v();
        goto L21
    L11:
        if (r0 == 3) goto L13;
    L14:
        this.o = true;
        this.m = false;
        goto L15
    }

    @NonNull
    public a p(float r4, float r5) {
        float[] r0 = this.k;
        r0[0] = r4 / 1000.0f;
        r0[1] = r5 / 1000.0f;
        return this;
    }

    @NonNull
    public a q(int r2) {
        this.a.j(r2);
        return this;
    }

    @NonNull
    public a r(int r2) {
        this.a.k(r2);
        return this;
    }

    @NonNull
    public a s(float r3, float r4) {
        float[] r0 = this.f;
        r0[0] = r3;
        r0[1] = r4;
        return this;
    }

    @NonNull
    public a t(float r4, float r5) {
        float[] r0 = this.j;
        r0[0] = r4 / 1000.0f;
        r0[1] = r5 / 1000.0f;
        return this;
    }

    boolean u() {
        C0051a r0 = this.a;
        int r1 = r0.f();
        int r2 = r0.d();
        if (r1 != 0) goto L5;
    L6:
        if (r2 != 0) goto L8;
    L10:
        return false;
    L8:
        if (a(r2) == false) goto L10;
    L9:
        return true;
    L5:
        if (b(r1) == true) goto L9;
        goto L6
    }
}
