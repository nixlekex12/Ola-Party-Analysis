package androidx.swiperefreshlayout.widget;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.core.util.h;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public class CircularProgressDrawable extends Drawable implements Animatable {
    private static final Interpolator h = null;
    private static final Interpolator i = null;
    private static final int[] j = null;
    private final c a;
    private float b;
    private Resources c;
    private Animator d;
    float f;
    boolean g;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface ProgressDrawableSize {
    }

    class a implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ c a;
        final /* synthetic */ CircularProgressDrawable b;

        a(CircularProgressDrawable r1, c r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator r4) {
            float r5 = ((Float) r4.getAnimatedValue()).floatValue();
            this.b.n(r5, this.a);
            this.b.b(r5, this.a, false);
            this.b.invalidateSelf();
        }
    }

    class b implements Animator.AnimatorListener {
        final /* synthetic */ c a;
        final /* synthetic */ CircularProgressDrawable b;

        b(CircularProgressDrawable r1, c r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator r5) {
            this.b.b(1.0f, this.a, true);
            this.a.A();
            this.a.l();
            CircularProgressDrawable r0 = this.b;
            if (r0.g == false) goto L5;
            r0.g = false;
            r5.cancel();
            r5.setDuration(1332);
            r5.start();
            this.a.x(false);
            return;
        L5:
            r0.f += 1.0f;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator r2) {
            this.b.f = 0.0f;
        }
    }

    private static class c {
        final RectF a;
        final Paint b;
        final Paint c;
        final Paint d;
        float e;
        float f;
        float g;
        float h;
        int[] i;
        int j;
        float k;
        float l;
        float m;
        boolean n;
        Path o;
        float p;
        float q;
        int r;
        int s;
        int t;
        int u;

        c() {
            this.a = new RectF();
            Paint r0 = new Paint();
            this.b = r0;
            Paint r1 = new Paint();
            this.c = r1;
            Paint r2 = new Paint();
            this.d = r2;
            this.e = 0.0f;
            this.f = 0.0f;
            this.g = 0.0f;
            this.h = 5.0f;
            this.p = 1.0f;
            this.t = 255;
            r0.setStrokeCap(Paint.Cap.SQUARE);
            r0.setAntiAlias(true);
            r0.setStyle(Paint.Style.STROKE);
            r1.setStyle(Paint.Style.FILL);
            r1.setAntiAlias(true);
            r2.setColor(0);
        }

        void A() {
            this.k = this.e;
            this.l = this.f;
            this.m = this.g;
        }

        void a(Canvas r9, Rect r10) {
            RectF r6 = this.a;
            float r0 = this.q;
            float r1 = (this.h / 2.0f) + r0;
            if (r0 > 0.0f) goto L5;
            r1 = (Math.min(r10.width(), r10.height()) / 2.0f) - Math.max((this.r * this.p) / 2.0f, this.h / 2.0f);
        L5:
            r6.set(r10.centerX() - r1, r10.centerY() - r1, r10.centerX() + r1, r10.centerY() + r1);
            float r11 = this.e;
            float r2 = this.g;
            float r12 = (r11 + r2) * 360.0f;
            float r7 = ((this.f + r2) * 360.0f) - r12;
            this.b.setColor(this.u);
            this.b.setAlpha(this.t);
            float r3 = this.h / 2.0f;
            r6.inset(r3, r3);
            r9.drawCircle(r6.centerX(), r6.centerY(), r6.width() / 2.0f, this.d);
            float r4 = -r3;
            r6.inset(r4, r4);
            r9.drawArc(r6, r12, r7, false, this.b);
            b(r9, r12, r7, r6);
        }

        void b(Canvas r8, float r9, float r10, RectF r11) {
            if (this.n == false) goto L10;
            Path r0 = this.o;
            if (r0 != null) goto L7;
            Path r1 = new Path();
            this.o = r1;
            r1.setFillType(Path.FillType.EVEN_ODD);
        L8:
            float r2 = Math.min(r11.width(), r11.height()) / 2.0f;
            float r3 = (this.r * this.p) / 2.0f;
            this.o.moveTo(0.0f, 0.0f);
            this.o.lineTo(this.r * this.p, 0.0f);
            Path r4 = this.o;
            float r5 = this.r;
            float r6 = this.p;
            r4.lineTo((r5 * r6) / 2.0f, this.s * r6);
            this.o.offset((r2 + r11.centerX()) - r3, r11.centerY() + (this.h / 2.0f));
            this.o.close();
            this.c.setColor(this.u);
            this.c.setAlpha(this.t);
            r8.save();
            r8.rotate(r9 + r10, r11.centerX(), r11.centerY());
            r8.drawPath(this.o, this.c);
            r8.restore();
            return;
        L7:
            r0.reset();
            goto L8
        }

        int c() {
            return this.t;
        }

        float d() {
            return this.f;
        }

        int e() {
            return this.i[f()];
        }

        int f() {
            return (this.j + 1) % this.i.length;
        }

        float g() {
            return this.e;
        }

        int h() {
            return this.i[this.j];
        }

        float i() {
            return this.l;
        }

        float j() {
            return this.m;
        }

        float k() {
            return this.k;
        }

        void l() {
            t(f());
        }

        void m() {
            this.k = 0.0f;
            this.l = 0.0f;
            this.m = 0.0f;
            y(0.0f);
            v(0.0f);
            w(0.0f);
        }

        void n(int r1) {
            this.t = r1;
        }

        void o(float r1, float r2) {
            this.r = (int) r1;
            this.s = (int) r2;
        }

        void p(float r2) {
            if (r2 == this.p) goto L6;
            this.p = r2;
            return;
        }

        void q(float r1) {
            this.q = r1;
        }

        void r(int r1) {
            this.u = r1;
        }

        void s(ColorFilter r2) {
            this.b.setColorFilter(r2);
        }

        void t(int r2) {
            this.j = r2;
            this.u = this.i[r2];
        }

        void u(@NonNull int[] r1) {
            this.i = r1;
            t(0);
        }

        void v(float r1) {
            this.f = r1;
        }

        void w(float r1) {
            this.g = r1;
        }

        void x(boolean r2) {
            if (this.n == r2) goto L6;
            this.n = r2;
            return;
        }

        void y(float r1) {
            this.e = r1;
        }

        void z(float r2) {
            this.h = r2;
            this.b.setStrokeWidth(r2);
        }
    }

    static {
        h = new LinearInterpolator();
        i = new androidx.interpolator.view.animation.b();
        j = new int[]{-16777216};
    }

    public CircularProgressDrawable(@NonNull Context r2) {
        this.c = ((Context) h.g(r2)).getResources();
        c r3 = new c();
        this.a = r3;
        r3.u(j);
        k(2.5f);
        m();
    }

    private void a(float r5, c r6) {
        n(r5, r6);
        float r0 = (float) (Math.floor(r6.j() / 0.8f) + 1.0d);
        r6.y(r6.k() + (((r6.i() - 0.01f) - r6.k()) * r5));
        r6.v(r6.i());
        r6.w(r6.j() + ((r0 - r6.j()) * r5));
    }

    private int c(float r7, int r8, int r9) {
        int r0 = (r8 >> 24) & 255;
        int r1 = (r8 >> 16) & 255;
        int r2 = (r8 >> 8) & 255;
        int r10 = r8 & 255;
        return ((((r0 + ((int) ((((r9 >> 24) & 255) - r0) * r7))) << 24) | ((r1 + ((int) ((((r9 >> 16) & 255) - r1) * r7))) << 16)) | ((r2 + ((int) ((((r9 >> 8) & 255) - r2) * r7))) << 8)) | (r10 + ((int) (r7 * ((r9 & 255) - r10))));
    }

    private void h(float r1) {
        this.b = r1;
    }

    private void i(float r3, float r4, float r5, float r6) {
        c r0 = this.a;
        float r1 = this.c.getDisplayMetrics().density;
        r0.z(r4 * r1);
        r0.q(r3 * r1);
        r0.t(0);
        r0.o(r5 * r1, r6 * r1);
    }

    private void m() {
        c r0 = this.a;
        ValueAnimator r1 = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        r1.addUpdateListener(new a(this, r0));
        r1.setRepeatCount(-1);
        r1.setRepeatMode(1);
        r1.setInterpolator(h);
        r1.addListener(new b(this, r0));
        this.d = r1;
    }

    void b(float r8, c r9, boolean r10) {
        if (this.g == false) goto L6;
        a(r8, r9);
        return;
    L6:
        if (r8 != 1.0f) goto L8;
        if (r10 == true) goto L8;
        return;
    L8:
        float r11 = r9.j();
        if (r8 >= 0.5f) goto L11;
        float r3 = r9.k();
        Interpolator r4 = i;
        float r0 = ((r4.getInterpolation(r8 / 0.5f) * 0.79f) + 0.01f) + r3;
    L12:
        float r12 = r11 + (0.20999998f * r8);
        float r13 = (r8 + this.f) * 216.0f;
        r9.y(r3);
        r9.v(r0);
        r9.w(r12);
        h(r13);
        return;
    L11:
        float r5 = r9.k() + 0.79f;
        Interpolator r6 = i;
        r3 = r5 - (((1.0f - r6.getInterpolation((r8 - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
        r0 = r5;
        goto L12
    }

    public void d(boolean r2) {
        this.a.x(r2);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas r5) {
        Rect r0 = getBounds();
        r5.save();
        r5.rotate(this.b, r0.exactCenterX(), r0.exactCenterY());
        this.a.a(r5, r0);
        r5.restore();
    }

    public void e(float r2) {
        this.a.p(r2);
        invalidateSelf();
    }

    public void f(@NonNull int... r2) {
        this.a.u(r2);
        this.a.t(0);
        invalidateSelf();
    }

    public void g(float r2) {
        this.a.w(r2);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.a.c();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.d.isRunning();
    }

    public void j(float r2, float r3) {
        this.a.y(r2);
        this.a.v(r3);
        invalidateSelf();
    }

    public void k(float r2) {
        this.a.z(r2);
        invalidateSelf();
    }

    public void l(int r4) {
        if (r4 != 0) goto L4;
        float r5 = 11.0f;
        float r0 = 3.0f;
        float r1 = 12.0f;
        float r2 = 6.0f;
    L5:
        i(r5, r0, r1, r2);
        invalidateSelf();
        return;
    L4:
        r5 = 7.5f;
        r0 = 2.5f;
        r1 = 10.0f;
        r2 = 5.0f;
        goto L5
    }

    void n(float r3, c r4) {
        if (r3 <= 0.75f) goto L5;
        int r5 = c((r3 - 0.75f) / 0.25f, r4.h(), r4.e());
    L6:
        r4.r(r5);
        return;
    L5:
        r5 = r4.h();
        goto L6
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int r2) {
        this.a.n(r2);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter r2) {
        this.a.s(r2);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.d.cancel();
        this.a.A();
        if (this.a.d() == this.a.g()) goto L5;
        this.g = true;
        Animator r0 = this.d;
        long r1 = 666;
    L6:
        r0.setDuration(r1);
        this.d.start();
        return;
    L5:
        this.a.t(0);
        this.a.m();
        r0 = this.d;
        r1 = 1332;
        goto L6
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.d.cancel();
        h(0.0f);
        this.a.x(false);
        this.a.t(0);
        this.a.m();
        invalidateSelf();
    }
}
