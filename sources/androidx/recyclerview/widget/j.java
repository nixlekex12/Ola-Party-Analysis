package androidx.recyclerview.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.ViewCompat;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: loaded from: classes.dex */
@VisibleForTesting
class j extends RecyclerView.l implements RecyclerView.p {
    private static final int[] E = null;
    private static final int[] F = null;
    final ValueAnimator A;
    int B;
    private final Runnable C;
    private final RecyclerView.q D;
    private final int a;
    private final int b;
    final StateListDrawable c;
    final Drawable d;
    private final int f;
    private final int g;
    private final StateListDrawable h;
    private final Drawable i;
    private final int j;
    private final int k;

    @VisibleForTesting
    int l;

    @VisibleForTesting
    int m;

    @VisibleForTesting
    float n;

    @VisibleForTesting
    int o;

    @VisibleForTesting
    int p;

    @VisibleForTesting
    float q;
    private int r;
    private int s;
    private RecyclerView t;
    private boolean u;
    private boolean v;
    private int w;
    private int x;
    private final int[] y;
    private final int[] z;

    class a implements Runnable {
        final /* synthetic */ j a;

        a(j r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.j(500);
        }
    }

    class b extends RecyclerView.q {
        final /* synthetic */ j a;

        b(j r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrolled(RecyclerView r1, int r2, int r3) {
            this.a.u(r1.computeHorizontalScrollOffset(), r1.computeVerticalScrollOffset());
        }
    }

    private class c extends AnimatorListenerAdapter {
        private boolean a;
        final /* synthetic */ j b;

        c(j r1) {
            this.b = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator r1) {
            this.a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r3) {
            if (this.a == false) goto L7;
            this.a = false;
            return;
        L7:
            if (((Float) this.b.A.getAnimatedValue()).floatValue() != 0.0f) goto L9;
            j r4 = this.b;
            r4.B = 0;
            r4.r(0);
            return;
        L9:
            j r5 = this.b;
            r5.B = 2;
            r5.o();
        }
    }

    private class d implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ j a;

        d(j r1) {
            this.a = r1;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator r2) {
            int r3 = (int) (((Float) r2.getAnimatedValue()).floatValue() * 255.0f);
            this.a.c.setAlpha(r3);
            this.a.d.setAlpha(r3);
            this.a.o();
        }
    }

    static {
        E = new int[]{R.attr.state_pressed};
        F = new int[0];
    }

    j(RecyclerView r3, StateListDrawable r4, Drawable r5, StateListDrawable r6, Drawable r7, int r8, int r9, int r10) {
        this.y = new int[2];
        this.z = new int[2];
        ValueAnimator r0 = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        this.A = r0;
        this.B = 0;
        this.C = new a(this);
        this.D = new b(this);
        this.c = r4;
        this.d = r5;
        this.h = r6;
        this.i = r7;
        this.f = Math.max(r8, r4.getIntrinsicWidth());
        this.g = Math.max(r8, r5.getIntrinsicWidth());
        this.j = Math.max(r8, r6.getIntrinsicWidth());
        this.k = Math.max(r8, r7.getIntrinsicWidth());
        this.a = r9;
        this.b = r10;
        r4.setAlpha(255);
        r5.setAlpha(255);
        r0.addListener(new c(this));
        r0.addUpdateListener(new d(this));
        b(r3);
    }

    private void d() {
        this.t.removeCallbacks(this.C);
    }

    private void e() {
        this.t.removeItemDecoration(this);
        this.t.removeOnItemTouchListener(this);
        this.t.removeOnScrollListener(this.D);
        d();
    }

    private void f(Canvas r7) {
        int r0 = this.s;
        int r1 = this.j;
        int r2 = r0 - r1;
        int r3 = this.p;
        int r4 = this.o;
        int r5 = r3 - (r4 / 2);
        this.h.setBounds(0, 0, r4, r1);
        this.i.setBounds(0, 0, this.r, this.k);
        r7.translate(0.0f, r2);
        this.i.draw(r7);
        r7.translate(r5, 0.0f);
        this.h.draw(r7);
        r7.translate(-r5, -r2);
    }

    private void g(Canvas r7) {
        int r0 = this.r;
        int r1 = this.f;
        int r2 = r0 - r1;
        int r3 = this.m;
        int r4 = this.l;
        int r5 = r3 - (r4 / 2);
        this.c.setBounds(0, 0, r1, r4);
        this.d.setBounds(0, 0, this.g, this.s);
        if (l() == false) goto L5;
        this.d.draw(r7);
        r7.translate(this.f, r5);
        r7.scale(-1.0f, 1.0f);
        this.c.draw(r7);
        r7.scale(-1.0f, 1.0f);
        r2 = this.f;
    L6:
        r7.translate(-r2, -r5);
        return;
    L5:
        r7.translate(r2, 0.0f);
        this.d.draw(r7);
        r7.translate(0.0f, r5);
        this.c.draw(r7);
        goto L6
    }

    private int[] h() {
        int[] r0 = this.z;
        int r1 = this.b;
        r0[0] = r1;
        r0[1] = this.r - r1;
        return r0;
    }

    private int[] i() {
        int[] r0 = this.y;
        int r1 = this.b;
        r0[0] = r1;
        r0[1] = this.s - r1;
        return r0;
    }

    private void k(float r9) {
        int[] r3 = h();
        float r10 = Math.max(r3[0], Math.min(r3[1], r9));
        if (Math.abs(this.p - r10) >= 2.0f) goto L5;
        return;
    L5:
        int r0 = q(this.q, r10, r3, this.t.computeHorizontalScrollRange(), this.t.computeHorizontalScrollOffset(), this.r);
        if (r0 == 0) goto L8;
        this.t.scrollBy(r0, 0);
    L8:
        this.q = r10;
    }

    private boolean l() {
        if (ViewCompat.G(this.t) == 1) goto L7;
        return false;
    L7:
        return true;
    }

    private void p(int r5) {
        d();
        this.t.postDelayed(this.C, r5);
    }

    private int q(float r3, float r4, int[] r5, int r6, int r7, int r8) {
        int r0 = r5[1] - r5[0];
        if (r0 != 0) goto L5;
        return 0;
    L5:
        int r9 = r6 - r8;
        int r10 = (int) (((r4 - r3) / r0) * r9);
        int r11 = r7 + r10;
        if (r11 >= r9) goto L9;
        if (r11 < 0) goto L9;
        return r10;
    L9:
        return 0;
    }

    private void s() {
        this.t.addItemDecoration(this);
        this.t.addOnItemTouchListener(this);
        this.t.addOnScrollListener(this.D);
    }

    private void v(float r9) {
        int[] r3 = i();
        float r10 = Math.max(r3[0], Math.min(r3[1], r9));
        if (Math.abs(this.m - r10) >= 2.0f) goto L5;
        return;
    L5:
        int r0 = q(this.n, r10, r3, this.t.computeVerticalScrollRange(), this.t.computeVerticalScrollOffset(), this.s);
        if (r0 == 0) goto L8;
        this.t.scrollBy(0, r0);
    L8:
        this.n = r10;
    }

    public void b(@Nullable RecyclerView r2) {
        RecyclerView r0 = this.t;
        if (r0 != r2) goto L5;
        return;
    L5:
        if (r0 == null) goto L7;
        e();
    L7:
        this.t = r2;
        if (r2 == null) goto L11;
        s();
        return;
    }

    @VisibleForTesting
    void j(int r6) {
        int r0 = this.B;
        if (r0 == 1) goto L6;
        if (r0 != 2) goto L9;
    L7:
        this.B = 3;
        ValueAnimator r1 = this.A;
        r1.setFloatValues(new float[]{((Float) r1.getAnimatedValue()).floatValue(), 0.0f});
        this.A.setDuration(r6);
        this.A.start();
        return;
    L9:
        return;
    L6:
        this.A.cancel();
        goto L7
    }

    @VisibleForTesting
    boolean m(float r3, float r4) {
        if (r4 < (this.s - this.j)) goto L9;
        int r5 = this.p;
        int r0 = this.o;
        if (r3 < (r5 - (r0 / 2))) goto L9;
        if (r3 > (r5 + (r0 / 2))) goto L9;
        return true;
    L9:
        return false;
    }

    @VisibleForTesting
    boolean n(float r3, float r4) {
        if (l() == false) goto L8;
        if (r3 <= this.f) goto L9;
    L14:
        return false;
    L9:
        int r5 = this.m;
        int r0 = this.l;
        if (r4 < (r5 - (r0 / 2))) goto L14;
        if (r4 > (r5 + (r0 / 2))) goto L14;
        return true;
    L8:
        if (r3 < (this.r - this.f)) goto L14;
        goto L9
    }

    void o() {
        this.t.invalidate();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void onDrawOver(Canvas r1, RecyclerView r2, RecyclerView.x r3) {
        if (this.r == this.t.getWidth()) goto L5;
    L16:
        this.r = this.t.getWidth();
        this.s = this.t.getHeight();
        r(0);
        return;
    L5:
        if (this.s != this.t.getHeight()) goto L16;
        if (this.B != 0) goto L10;
        return;
    L10:
        if (this.u == false) goto L13;
        g(r1);
    L13:
        if (this.v == false) goto L19;
        f(r1);
        return;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean onInterceptTouchEvent(@NonNull RecyclerView r6, @NonNull MotionEvent r7) {
        int r8 = this.w;
        if (r8 != 1) goto L13;
        boolean r9 = n(r7.getX(), r7.getY());
        boolean r3 = m(r7.getX(), r7.getY());
        if (r7.getAction() != 0) goto L16;
        if (r9 == true) goto L8;
        if (r3 == true) goto L8;
        return false;
    L8:
        if (r3 == false) goto L10;
        this.x = 1;
        this.q = (int) r7.getX();
    L12:
        r(2);
    L14:
        return true;
    L10:
        if (r9 == false) goto L12;
        this.x = 2;
        this.n = (int) r7.getY();
        goto L12
    L16:
        return false;
    L13:
        if (r8 == 2) goto L14;
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void onRequestDisallowInterceptTouchEvent(boolean r1) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void onTouchEvent(@NonNull RecyclerView r5, @NonNull MotionEvent r6) {
        if (this.w != 0) goto L6;
        return;
    L6:
        if (r6.getAction() != 0) goto L16;
        boolean r7 = n(r6.getX(), r6.getY());
        boolean r2 = m(r6.getX(), r6.getY());
        if (r7 == true) goto L10;
        if (r2 == true) goto L10;
        return;
    L10:
        if (r2 == false) goto L12;
        this.x = 1;
        this.q = (int) r6.getX();
    L14:
        r(2);
        return;
    L12:
        if (r7 == false) goto L14;
        this.x = 2;
        this.n = (int) r6.getY();
        goto L14
    L16:
        if (r6.getAction() != 1) goto L21;
        if (this.w != 2) goto L21;
        this.n = 0.0f;
        this.q = 0.0f;
        r(1);
        this.x = 0;
        return;
    L21:
        if (r6.getAction() == 2) goto L23;
        return;
    L23:
        if (this.w != 2) goto L35;
        t();
        if (this.x != 1) goto L28;
        k(r6.getX());
    L28:
        if (this.x != 2) goto L36;
        v(r6.getY());
        return;
    L36:
        return;
    }

    void r(int r4) {
        if (r4 == 2) goto L5;
    L7:
        if (r4 != 0) goto L9;
        o();
    L11:
        if (this.w != 2) goto L15;
        if (r4 == 2) goto L15;
        this.c.setState(F);
        int r0 = 1200;
    L17:
        p(r0);
    L18:
        this.w = r4;
        return;
    L15:
        if (r4 != 1) goto L18;
        r0 = ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED;
        goto L17
    L9:
        t();
        goto L11
    L5:
        if (this.w == 2) goto L7;
        this.c.setState(E);
        d();
        goto L7
    }

    public void t() {
        int r0 = this.B;
        if (r0 != 0) goto L5;
    L8:
        this.B = 1;
        ValueAnimator r1 = this.A;
        r1.setFloatValues(new float[]{((Float) r1.getAnimatedValue()).floatValue(), 1.0f});
        this.A.setDuration(500);
        this.A.setStartDelay(0);
        this.A.start();
        return;
    L5:
        if (r0 != 3) goto L10;
        this.A.cancel();
        goto L8
    }

    void u(int r9, int r10) {
        int r0 = this.t.computeVerticalScrollRange();
        int r1 = this.s;
        if ((r0 - r1) > 0) goto L5;
    L7:
        boolean r2 = false;
    L8:
        this.u = r2;
        int r3 = this.t.computeHorizontalScrollRange();
        int r5 = this.r;
        if ((r3 - r5) > 0) goto L11;
    L13:
        boolean r6 = false;
    L14:
        this.v = r6;
        boolean r7 = this.u;
        if (r7 == true) goto L22;
        if (r6 == true) goto L22;
        if (this.w == 0) goto L32;
        r(0);
        return;
    L32:
        return;
    L22:
        if (r7 == false) goto L25;
        float r8 = r1;
        this.m = (int) ((r8 * (r10 + (r8 / 2.0f))) / r0);
        this.l = Math.min(r1, (r1 * r1) / r0);
    L25:
        if (this.v == false) goto L27;
        float r11 = r5;
        this.p = (int) ((r11 * (r9 + (r11 / 2.0f))) / r3);
        this.o = Math.min(r5, (r5 * r5) / r3);
    L27:
        int r12 = this.w;
        if (r12 == 0) goto L30;
        if (r12 == 1) goto L30;
        return;
    L30:
        r(1);
        return;
    L11:
        if (r5 < this.a) goto L13;
        r6 = true;
        goto L14
    L5:
        if (r1 < this.a) goto L7;
        r2 = true;
        goto L8
    }
}
