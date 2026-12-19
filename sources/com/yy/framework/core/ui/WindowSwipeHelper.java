package com.yy.framework.core.ui;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.Scroller;

/* JADX INFO: loaded from: classes5.dex */
public class WindowSwipeHelper {
    private static final int I = 0;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private static final Interpolator f891J = null;
    private float A;
    private int[] B;
    private int C;
    private GradientDrawable D;
    private Drawable E;
    private float F;
    private Drawable G;
    private int H;
    private final String a;
    private View b;
    private g0 c;
    private View d;
    private View e;
    private Scroller f;
    private VelocityTracker g;
    private Handler h;
    private int i;
    private int j;
    private int k;
    private int l;
    private int m;
    private int n;
    private int o;
    private int p;
    private float q;
    private float r;
    private float s;
    private boolean t;
    private boolean u;
    private boolean v;
    private boolean w;
    private boolean x;
    private boolean y;
    private SwipeEffect z;

    private static final enum SwipeEffect extends Enum<SwipeEffect> {
        private static final /* synthetic */ SwipeEffect[] $VALUES = null;
        public static final SwipeEffect SCROLL_WINDOW = null;
        public static final SwipeEffect SHOW_INDICATOR = null;

        static {
            SwipeEffect r0 = new SwipeEffect("SCROLL_WINDOW", 0);
            SCROLL_WINDOW = r0;
            SwipeEffect r1 = new SwipeEffect("SHOW_INDICATOR", 1);
            SHOW_INDICATOR = r1;
            $VALUES = new SwipeEffect[]{r0, r1};
        }

        private SwipeEffect(String r1, int r2) {
            super(r1, r2);
        }

        public static SwipeEffect valueOf(String r1) {
            return (SwipeEffect) Enum.valueOf(SwipeEffect.class, r1);
        }

        public static SwipeEffect[] values() {
            return (SwipeEffect[]) $VALUES.clone();
        }
    }

    class a implements Interpolator {
        a() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float r3) {
            float r4 = r3 - 1.0f;
            return ((((r4 * r4) * r4) * r4) * r4) + 1.0f;
        }
    }

    class b implements Runnable {
        final /* synthetic */ WindowSwipeHelper a;

        b(WindowSwipeHelper r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            g0 r0 = WindowSwipeHelper.a(this.a);
            if (WindowSwipeHelper.b(this.a) != SwipeEffect.SHOW_INDICATOR) goto L5;
            boolean r1 = true;
        L6:
            r0.onWindowExitEvent(r1);
            return;
        L5:
            r1 = false;
            goto L6
        }
    }

    public interface c {
        boolean a();
    }

    static {
        I = com.hgrouter.utils.b.a(8);
        f891J = new a();
    }

    public WindowSwipeHelper(View r4, g0 r5) {
        this.a = "WindowSwipeHelper-" + hashCode();
        this.i = 0;
        this.k = 450;
        this.t = false;
        this.u = false;
        this.v = false;
        this.w = false;
        this.x = false;
        this.y = false;
        this.B = new int[]{335544320, 0};
        this.H = 1;
        this.b = r4;
        this.c = r5;
        this.h = new Handler(Looper.getMainLooper());
        ViewConfiguration r6 = ViewConfiguration.get(r4.getContext());
        float r1 = r4.getContext().getResources().getDisplayMetrics().density;
        this.j = r6.getScaledTouchSlop();
        this.m = (int) (400.0f * r1);
        this.n = r6.getScaledMaximumFlingVelocity();
        int r7 = (int) (25.0f * r1);
        this.o = r7;
        this.p = (int) (r1 * 2.0f);
        this.f = new Scroller(r4.getContext(), f891J);
        this.z = SwipeEffect.SCROLL_WINDOW;
        this.C = r7;
        GradientDrawable r8 = new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, this.B);
        this.D = r8;
        r8.setGradientType(0);
        this.E = new ColorDrawable(335544320);
    }

    static /* bridge */ /* synthetic */ g0 a(WindowSwipeHelper r0) {
        return r0.c;
    }

    static /* bridge */ /* synthetic */ SwipeEffect b(WindowSwipeHelper r0) {
        return r0.z;
    }

    private int c(int r4) {
        float r0 = this.k;
        float r1 = this.b.getMeasuredWidth();
        if (r1 <= 0.0f) goto L6;
        r0 = Math.min((((Math.abs(r4) / r1) + 1.0f) * this.k) / 2.0f, 600.0f);
    L6:
        return (int) r0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean d(View r7, boolean r8, int r9, int r10) {
        if (this.l == 0) goto L6;
        this.l = 0;
    L6:
        if (r8 == false) goto L23;
        this.e = r7;
        if ((r7 instanceof c) == false) goto L12;
        this.w = true;
        boolean r11 = ((c) r7).a();
        this.x = r11;
        return r11;
    L12:
        if ((r7 instanceof c0) == false) goto L19;
        this.w = true;
        if (((c0) r7).G1() == true) goto L17;
        this.l++;
    L17:
        if (this.l <= 0) goto L23;
        return false;
    L19:
        this.w = false;
        int r2 = this.l + r7.getScrollX();
        this.l = r2;
        if (r2 <= 0) goto L23;
        return false;
    L23:
        if ((r7 instanceof ViewGroup) == false) goto L38;
        ViewGroup r12 = (ViewGroup) r7;
        int r13 = r9 + r7.getScrollX();
        int r14 = r10 + r7.getScrollY();
        int r15 = r12.getChildCount();
        Rect r3 = new Rect();
        int r16 = r15 - 1;
    L25:
        if (r16 < 0) goto L37;
        View r4 = r12.getChildAt(r16);
        r4.getHitRect(r3);
        if (r3.contains(r13, r14) == false) goto L36;
        d(r4, true, r13 - r4.getLeft(), r14 - r4.getTop());
        if (this.w == false) goto L34;
        if (this.x == true) goto L34;
        return false;
    L34:
        if (this.l <= 0) goto L36;
        return false;
    L36:
        r16 = r16 - 1;
        goto L25
    L37:
        return true;
    L38:
        if (r8 == true) goto L40;
        return false;
    L40:
        if (this.l > 0) goto L49;
        return true;
    L49:
        return false;
    }

    private void e(int r4, int r5) {
        View r0 = this.d;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getVisibility() == 8) goto L7;
        return;
    L7:
        if (r4 == this.d.getMeasuredWidth()) goto L9;
    L10:
        this.d.measure(View.MeasureSpec.makeMeasureSpec(r4, 1073741824), View.MeasureSpec.makeMeasureSpec(r5, 1073741824));
        this.d.layout(0, 0, r4, r5);
        this.d.invalidate();
        return;
    L9:
        if (r5 != this.d.getMeasuredHeight()) goto L10;
    }

    private void h(Canvas r6, Rect r7) {
        int r8 = this.b.getScrollX();
        if (r8 >= 0) goto L12;
        int r0 = (int) ((1.0f - this.A) * 255.0f);
        int r1 = this.b.getMeasuredHeight();
        if (r0 >= 0) goto L8;
        r0 = 0;
    L8:
        if (this.d == null) goto L10;
        r6.save();
        r6.translate(r8, 0.0f);
        int r9 = -r8;
        r6.clipRect(0, 0, r9, r1);
        this.d.draw(r6);
        this.E.setAlpha(r0);
        this.E.setBounds(0, 0, r9, r1);
        this.E.draw(r6);
        r6.restore();
    L10:
        this.D.setAlpha(r0);
        this.D.setBounds(-this.C, 0, 0, r1);
        this.D.draw(r6);
        return;
    }

    private void i(Canvas r8) {
        int r0 = this.i;
        int r1 = 0;
        if (r0 != 1) goto L9;
        int r2 = this.G.getIntrinsicWidth();
        int r3 = this.G.getIntrinsicHeight();
        int r4 = (int) ((-(1.0f - (this.F * 2.0f))) * r2);
        if (r4 > 0) goto L8;
        r1 = r4;
    L8:
        int r5 = (this.b.getMeasuredHeight() - r3) / 2;
        this.G.setBounds(r1, r5, r2 + r1, r3 + r5);
        this.G.draw(r8);
        return;
    L9:
        if (r0 == 2) goto L11;
        return;
    L11:
        if (this.f.computeScrollOffset() == false) goto L17;
        int r6 = this.G.getIntrinsicWidth();
        int r7 = this.G.getIntrinsicHeight();
        int r9 = this.f.getCurrX();
        if (r9 > 0) goto L16;
        r1 = r9;
    L16:
        int r10 = (this.b.getMeasuredHeight() - r7) / 2;
        this.G.setBounds(r1, r10, r6 + r1, r7 + r10);
        this.G.draw(r8);
        this.b.postInvalidate();
        return;
    L17:
        n();
    }

    private void j() {
        if (this.e == null) goto L6;
        MotionEvent r0 = MotionEvent.obtain(0, 0, 3, 0.0f, 0.0f, 0);
        this.e.dispatchTouchEvent(r0);
        return;
    }

    private void k() {
        this.y = false;
        if (this.z != SwipeEffect.SCROLL_WINDOW) goto L8;
        View r0 = this.c.onGetViewBehind(this.b);
        this.d = r0;
        View r1 = this.b;
        if (r0 != r1) goto L7;
        this.d = null;
        return;
    L7:
        e(r1.getMeasuredWidth(), this.b.getMeasuredHeight());
        return;
    L8:
        this.F = 0.0f;
    }

    private void l(int r3) {
        if (this.H == 1) goto L5;
        this.c.onDrag(r3);
        return;
    L5:
        if (this.z != SwipeEffect.SCROLL_WINDOW) goto L8;
        if (r3 == 0) goto L9;
        this.b.scrollBy(r3, 0);
    L9:
        this.b.invalidate();
        return;
    L8:
        this.F = Math.abs(this.s - this.q) / this.b.getMeasuredWidth();
        goto L9
    }

    private void m(float r3, int r4, boolean r5) {
        this.e = null;
        this.t = false;
        this.u = false;
        if (this.z == SwipeEffect.SCROLL_WINDOW) goto L5;
        w(r3, r4, r5);
        return;
    L5:
        if (this.H != 1) goto L7;
        v(r3, r4, r5);
        return;
    L7:
        this.c.dealWithNewPage(r3, r4);
    }

    private void n() {
        this.i = 0;
        if (this.f.isFinished() == true) goto L6;
        this.f.abortAnimation();
    L6:
        if (this.y == false) goto L9;
        this.h.post(new b(this));
        return;
    }

    private void v(float r10, int r11, boolean r12) {
        int r1 = 0;
        boolean r2 = true;
        if (r12 == false) goto L5;
    L14:
        this.y = !r2;
        int r4 = this.b.getScrollX();
        if (r2 == true) goto L19;
        r1 = -this.b.getMeasuredWidth();
    L19:
        if (this.f.isFinished() == true) goto L21;
        return;
    L21:
        int r6 = r1 - r4;
        int r8 = c(r6);
        this.i = 2;
        this.f.startScroll(r4, 0, r6, 0, r8);
        this.b.invalidate();
        return;
    L5:
        if (Math.abs(r10) <= this.o) goto L12;
        if (Math.abs(r11) <= this.m) goto L12;
        if (r11 < 0) goto L14;
    L10:
        r2 = false;
    L12:
        if (Math.abs(this.b.getScrollX()) <= (this.b.getMeasuredWidth() / 2)) goto L14;
        goto L14
    }

    private void w(float r9, int r10, boolean r11) {
        int r0 = 0;
        boolean r1 = true;
        if (r11 == false) goto L5;
    L14:
        this.y = !r1;
        int r12 = this.G.getIntrinsicWidth();
        int r3 = (int) ((-(1.0f - (this.F * 2.0f))) * r12);
        if (r1 == false) goto L18;
        r0 = -r12;
    L18:
        if (this.f.isFinished() == true) goto L20;
        return;
    L20:
        int r5 = r0 - r3;
        if (r1 == false) goto L23;
        int r7 = c(r5);
    L24:
        this.i = 2;
        this.f.startScroll(r3, 0, r5, 0, r7);
        this.b.invalidate();
        return;
    L23:
        r7 = 50;
        goto L24
    L5:
        if (Math.abs(r9) <= this.o) goto L12;
        if (Math.abs(r10) <= this.m) goto L12;
        if (r10 < 0) goto L14;
    L10:
        r1 = false;
    L12:
        if (this.F <= 0.5f) goto L14;
        goto L14
    }

    public void f() {
        if (this.z == SwipeEffect.SCROLL_WINDOW) goto L5;
        return;
    L5:
        if (this.f.computeScrollOffset() == false) goto L8;
        this.b.scrollTo(this.f.getCurrX(), this.f.getCurrY());
        this.b.postInvalidate();
        return;
    L8:
        if (this.i != 2) goto L13;
        n();
        return;
    }

    public void g(Canvas r3, Rect r4) {
        if (this.z != SwipeEffect.SCROLL_WINDOW) goto L5;
        h(r3, r4);
        return;
    L5:
        i(r3);
    }

    public boolean o(MotionEvent r12) {
        int r0 = r12.getAction();
        if (r0 != 3) goto L5;
    L70:
        this.t = false;
        this.u = false;
        VelocityTracker r13 = this.g;
        if (r13 == null) goto L73;
        r13.recycle();
        this.g = null;
    L73:
        return false;
    L5:
        if (r0 == 1) goto L70;
        if (r0 != 0) goto L9;
    L14:
        float r3 = r12.getX();
        float r4 = r12.getY();
        if (r0 == 0) goto L46;
        if (r0 != 2) goto L63;
        this.s = r3;
        float r1 = r3 - this.q;
        float r6 = Math.abs(r1);
        float r7 = Math.abs(r4 - this.r);
        int r8 = this.H;
        if (r8 == 1) goto L21;
    L22:
        if (r8 == 0) goto L24;
    L39:
        if (r8 == 1) goto L41;
    L42:
        if (r8 != 0) goto L63;
        if (r1 <= 0.0f) goto L63;
    L38:
        this.u = true;
        goto L63
    L41:
        if (r1 < 0.0f) goto L38;
    L24:
        if (r1 >= 0.0f) goto L39;
    L26:
        if (d(this.b, false, (int) r3, (int) r4) == false) goto L38;
        if (this.v == false) goto L30;
        int r2 = this.j;
    L32:
        if (r6 <= r2) goto L37;
        if ((r6 * 0.75f) <= r7) goto L37;
        k();
        this.t = true;
        this.i = 1;
    L37:
        if (r7 <= this.j) goto L63;
    L30:
        r2 = this.j * 2;
        goto L32
    L21:
        if (r1 > 0.0f) goto L26;
    L63:
        if (this.t == false) goto L66;
        j();
    L66:
        if (this.g != null) goto L68;
        this.g = VelocityTracker.obtain();
    L68:
        this.g.addMovement(r12);
        return this.t;
    L46:
        this.q = r3;
        this.r = r4;
        this.s = r3;
        if (r3 >= I) goto L49;
        this.v = true;
    L51:
        if (this.i != 2) goto L60;
        this.f.computeScrollOffset();
        if (Math.abs(this.f.getFinalX() - this.f.getCurrX()) > this.p) goto L55;
        n();
        return false;
    L55:
        if (this.f.isFinished() == true) goto L57;
        this.f.abortAnimation();
    L57:
        this.t = true;
        this.i = 1;
    L61:
        this.u = false;
        goto L63
    L60:
        this.t = false;
        goto L61
    L49:
        this.v = false;
        goto L51
    L9:
        if (this.t == false) goto L12;
        return true;
    L12:
        if (this.u == false) goto L14;
        return false;
    }

    public void p(int r1, int r2, int r3, int r4) {
        if (this.z != SwipeEffect.SCROLL_WINDOW) goto L6;
        this.A = Math.abs(r1) / this.b.getMeasuredWidth();
        return;
    }

    public void q(int r1, int r2, int r3, int r4) {
        if (this.z != SwipeEffect.SCROLL_WINDOW) goto L6;
        e(r1, r2);
        return;
    }

    public boolean r(MotionEvent r8) {
        if (r8.getAction() != 0) goto L8;
        if (r8.getEdgeFlags() == 0) goto L8;
        return false;
    L8:
        if (this.g != null) goto L10;
        this.g = VelocityTracker.obtain();
    L10:
        this.g.addMovement(r8);
        int r0 = r8.getAction();
        float r2 = r8.getX();
        float r9 = r8.getY();
        if (r0 == 0) goto L50;
        if (r0 == 1) goto L47;
        if (r0 == 2) goto L23;
        if (r0 == 3) goto L20;
    L56:
        return true;
    L20:
        if (this.t == false) goto L56;
        float r3 = r2 - this.q;
        this.g.computeCurrentVelocity(1000, this.n);
        m(r3, (int) this.g.getXVelocity(), true);
        goto L56
    L23:
        if (this.t == true) goto L36;
        float r1 = r2 - this.q;
        float r5 = Math.abs(r1);
        float r10 = Math.abs(r9 - this.r);
        if (this.v == false) goto L27;
        float r4 = this.j;
    L29:
        if (r1 <= 0.0f) goto L36;
        if (r5 <= r4) goto L36;
        if ((r5 * 0.75f) <= r10) goto L36;
        this.s = r2;
        this.t = true;
        this.i = 1;
        k();
        goto L36
    L27:
        r4 = this.j * 2;
    L36:
        if (this.t == false) goto L56;
        float r11 = this.s - r2;
        this.s = r2;
        float r6 = this.b.getScrollX();
        float r7 = r6 + r11;
        float r12 = -this.b.getMeasuredWidth();
        if (this.H == 1) goto L40;
    L45:
        l((int) r11);
        goto L56
    L40:
        if (r7 <= 0.0f) goto L43;
        r11 = 0.0f - r6;
        goto L45
    L43:
        if (r7 >= r12) goto L45;
        r11 = r12 - r6;
        goto L45
    L47:
        if (this.t == false) goto L56;
        float r13 = r2 - this.q;
        this.g.computeCurrentVelocity(1000, this.n);
        m(r13, (int) this.g.getXVelocity(), false);
        goto L56
    L50:
        if (this.f.isFinished() == true) goto L52;
        this.f.abortAnimation();
    L52:
        this.q = r2;
        this.r = r9;
        this.s = r2;
        if (r2 >= I) goto L55;
        this.v = true;
        goto L56
    L55:
        this.v = false;
        goto L56
    }

    public void s(int r3) {
        if (r3 == 0) goto L5;
        k();
        this.b.scrollBy(r3, 0);
        this.b.invalidate();
        return;
    }

    public void t(boolean r1) {
        if (r1 == false) goto L4;
        int r2 = 0;
    L5:
        this.H = r2;
        return;
    L4:
        r2 = 1;
        goto L5
    }

    public void u(float r11, int r12) {
        int r1 = 0;
        boolean r3 = true;
        if (Math.abs(r11) <= com.hgrouter.utils.b.a(5)) goto L10;
        if (Math.abs(r12) <= (this.m / 2)) goto L10;
        if (r12 < 0) goto L12;
    L8:
        r3 = false;
    L12:
        this.y = !r3;
        int r5 = this.b.getScrollX();
        if (r3 == true) goto L17;
        r1 = -com.hgrouter.utils.b.b();
    L17:
        if (this.f.isFinished() == true) goto L19;
        return;
    L19:
        int r7 = r1 - r5;
        int r9 = c(r7);
        this.i = 2;
        this.f.startScroll(r5, 0, r7, 0, r9);
        this.b.invalidate();
        return;
    L10:
        if (Math.abs(this.b.getScrollX()) <= ((com.hgrouter.utils.b.b() * 2) / 3)) goto L12;
        goto L12
    }
}
