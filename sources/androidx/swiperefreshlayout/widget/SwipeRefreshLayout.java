package androidx.swiperefreshlayout.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Transformation;
import android.widget.ListView;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.o0;
import androidx.core.view.p0;
import androidx.core.view.s0;
import androidx.core.view.t0;
import androidx.core.widget.m;

/* JADX INFO: loaded from: classes.dex */
public class SwipeRefreshLayout extends ViewGroup implements s0, o0 {
    private static final String P = null;
    private static final int[] Q = null;
    int A;
    int B;
    CircularProgressDrawable C;
    private Animation D;
    private Animation E;
    private Animation F;
    private Animation G;
    private Animation H;
    boolean I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f814J;
    boolean K;
    private i L;
    private Animation.AnimationListener M;
    private final Animation N;
    private final Animation O;
    private View a;
    j b;
    boolean c;
    private int d;
    private float f;
    private float g;
    private final t0 h;
    private final p0 i;
    private final int[] j;
    private final int[] k;
    private boolean l;
    private int m;
    int n;
    private float o;
    private float p;
    private boolean q;
    private int r;
    boolean s;
    private boolean t;
    private final DecelerateInterpolator u;
    androidx.swiperefreshlayout.widget.a v;
    private int w;
    protected int x;
    float y;
    protected int z;

    class a implements Animation.AnimationListener {
        final /* synthetic */ SwipeRefreshLayout a;

        a(SwipeRefreshLayout r1) {
            this.a = r1;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation r2) {
            SwipeRefreshLayout r3 = this.a;
            if (r3.c == false) goto L10;
            r3.C.setAlpha(255);
            this.a.C.start();
            SwipeRefreshLayout r4 = this.a;
            if (r4.I == false) goto L9;
            j r5 = r4.b;
            if (r5 == null) goto L9;
            r5.i();
        L9:
            SwipeRefreshLayout r6 = this.a;
            r6.n = r6.v.getTop();
            return;
        L10:
            r3.k();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation r1) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation r1) {
        }
    }

    class b extends Animation {
        final /* synthetic */ SwipeRefreshLayout a;

        b(SwipeRefreshLayout r1) {
            this.a = r1;
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float r1, Transformation r2) {
            this.a.setAnimationProgress(r1);
        }
    }

    class c extends Animation {
        final /* synthetic */ SwipeRefreshLayout a;

        c(SwipeRefreshLayout r1) {
            this.a = r1;
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float r2, Transformation r3) {
            this.a.setAnimationProgress(1.0f - r2);
        }
    }

    class d extends Animation {
        final /* synthetic */ int a;
        final /* synthetic */ int b;
        final /* synthetic */ SwipeRefreshLayout c;

        d(SwipeRefreshLayout r1, int r2, int r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float r4, Transformation r5) {
            CircularProgressDrawable r6 = this.c.C;
            int r0 = this.a;
            r6.setAlpha((int) (r0 + ((this.b - r0) * r4)));
        }
    }

    class e implements Animation.AnimationListener {
        final /* synthetic */ SwipeRefreshLayout a;

        e(SwipeRefreshLayout r1) {
            this.a = r1;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation r2) {
            SwipeRefreshLayout r3 = this.a;
            if (r3.s == true) goto L6;
            r3.q(null);
            return;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation r1) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation r1) {
        }
    }

    class f extends Animation {
        final /* synthetic */ SwipeRefreshLayout a;

        f(SwipeRefreshLayout r1) {
            this.a = r1;
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float r3, Transformation r4) {
            SwipeRefreshLayout r5 = this.a;
            if (r5.K == true) goto L5;
            int r0 = r5.A - Math.abs(r5.z);
        L6:
            SwipeRefreshLayout r6 = this.a;
            int r1 = r6.x;
            this.a.setTargetOffsetTopAndBottom((r1 + ((int) ((r0 - r1) * r3))) - r6.v.getTop());
            this.a.C.e(1.0f - r3);
            return;
        L5:
            r0 = r5.A;
            goto L6
        }
    }

    class g extends Animation {
        final /* synthetic */ SwipeRefreshLayout a;

        g(SwipeRefreshLayout r1) {
            this.a = r1;
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float r1, Transformation r2) {
            this.a.i(r1);
        }
    }

    class h extends Animation {
        final /* synthetic */ SwipeRefreshLayout a;

        h(SwipeRefreshLayout r1) {
            this.a = r1;
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float r3, Transformation r4) {
            SwipeRefreshLayout r5 = this.a;
            float r0 = r5.y;
            r5.setAnimationProgress(r0 + ((-r0) * r3));
            this.a.i(r3);
        }
    }

    public interface i {
        boolean a(@NonNull SwipeRefreshLayout r1, @Nullable View r2);
    }

    public interface j {
        void i();
    }

    static {
        P = SwipeRefreshLayout.class.getSimpleName();
        Q = new int[]{R.attr.enabled};
    }

    public SwipeRefreshLayout(@NonNull Context r5, @Nullable AttributeSet r6) {
        super(r5, r6);
        this.f = -1.0f;
        this.j = new int[2];
        this.k = new int[2];
        this.r = -1;
        this.w = -1;
        this.M = new a(this);
        this.N = new f(this);
        this.O = new g(this);
        this.d = ViewConfiguration.get(r5).getScaledTouchSlop();
        this.m = getResources().getInteger(R.integer.config_mediumAnimTime);
        setWillNotDraw(false);
        this.u = new DecelerateInterpolator(2.0f);
        DisplayMetrics r1 = getResources().getDisplayMetrics();
        this.f814J = (int) (r1.density * 40.0f);
        d();
        setChildrenDrawingOrderEnabled(true);
        int r2 = (int) (r1.density * 64.0f);
        this.A = r2;
        this.f = r2;
        this.h = new t0(this);
        this.i = new p0(this);
        setNestedScrollingEnabled(true);
        int r3 = -this.f814J;
        this.n = r3;
        this.z = r3;
        i(1.0f);
        TypedArray r7 = r5.obtainStyledAttributes(r6, Q);
        setEnabled(r7.getBoolean(0, true));
        r7.recycle();
    }

    private void a(int r3, Animation.AnimationListener r4) {
        this.x = r3;
        this.N.reset();
        this.N.setDuration(200);
        this.N.setInterpolator(this.u);
        if (r4 == null) goto L5;
        this.v.b(r4);
    L5:
        this.v.clearAnimation();
        this.v.startAnimation(this.N);
    }

    private void b(int r3, Animation.AnimationListener r4) {
        if (this.s == false) goto L5;
        r(r3, r4);
        return;
    L5:
        this.x = r3;
        this.O.reset();
        this.O.setDuration(200);
        this.O.setInterpolator(this.u);
        if (r4 == null) goto L8;
        this.v.b(r4);
    L8:
        this.v.clearAnimation();
        this.v.startAnimation(this.O);
    }

    private void d() {
        this.v = new androidx.swiperefreshlayout.widget.a(getContext(), -328966);
        CircularProgressDrawable r0 = new CircularProgressDrawable(getContext());
        this.C = r0;
        r0.l(1);
        this.v.setImageDrawable(this.C);
        this.v.setVisibility(8);
        addView(this.v);
    }

    private void e() {
        if (this.a != null) goto L11;
        int r0 = 0;
    L6:
        if (r0 >= getChildCount()) goto L15;
        View r1 = getChildAt(r0);
        if (r1.equals(this.v) == false) goto L9;
        r0 = r0 + 1;
        goto L6
    L9:
        this.a = r1;
        return;
    L15:
        return;
    }

    private void f(float r3) {
        if (r3 <= this.f) goto L5;
        l(true, true);
        return;
    L5:
        this.c = false;
        this.C.j(0.0f, 0.0f);
        e r0 = null;
        if (this.s == true) goto L8;
        r0 = new e(this);
    L8:
        b(this.n, r0);
        this.C.d(false);
    }

    private boolean g(Animation r2) {
        if (r2 != null) goto L4;
    L8:
        return false;
    L4:
        if (r2.hasStarted() == false) goto L8;
        if (r2.hasEnded() == true) goto L8;
        return true;
    }

    private void h(float r12) {
        this.C.d(true);
        float r0 = Math.min(1.0f, Math.abs(r12 / this.f));
        float r2 = (((float) Math.max(((double) r0) - 0.4d, 0.0d)) * 5.0f) / 3.0f;
        float r3 = Math.abs(r12) - this.f;
        int r4 = this.B;
        if (r4 <= 0) goto L6;
    L4:
        float r5 = r4;
        double r7 = Math.max(0.0f, Math.min(r3, r5 * 2.0f) / r5) / 4.0f;
        float r6 = ((float) (r7 - Math.pow(r7, 2.0d))) * 2.0f;
        int r8 = this.z + ((int) ((r5 * r0) + ((r5 * r6) * 2.0f)));
        if (this.v.getVisibility() == 0) goto L13;
        this.v.setVisibility(0);
    L13:
        if (this.s == true) goto L16;
        this.v.setScaleX(1.0f);
        this.v.setScaleY(1.0f);
    L16:
        if (this.s == false) goto L19;
        setAnimationProgress(Math.min(1.0f, r12 / this.f));
    L19:
        if (r12 >= this.f) goto L26;
        if (this.C.getAlpha() > 76) goto L23;
    L30:
        this.C.j(0.0f, Math.min(0.8f, r2 * 0.8f));
        this.C.e(Math.min(1.0f, r2));
        this.C.g((((r2 * 0.4f) - 0.25f) + (r6 * 2.0f)) * 0.5f);
        setTargetOffsetTopAndBottom(r8 - this.n);
        return;
    L23:
        if (g(this.F) == true) goto L30;
        p();
        goto L30
    L26:
        if (this.C.getAlpha() >= 255) goto L30;
        if (g(this.G) == true) goto L30;
        o();
        goto L30
    L6:
        if (this.K == false) goto L8;
        r4 = this.A - this.z;
        goto L4
    L8:
        r4 = this.A;
        goto L4
    }

    private void j(MotionEvent r4) {
        int r0 = r4.getActionIndex();
        if (r4.getPointerId(r0) != this.r) goto L9;
        if (r0 != 0) goto L6;
        int r1 = 1;
    L7:
        this.r = r4.getPointerId(r1);
        return;
    L6:
        r1 = 0;
        goto L7
    }

    private void l(boolean r2, boolean r3) {
        if (this.c == r2) goto L9;
        this.I = r3;
        e();
        this.c = r2;
        if (r2 == false) goto L7;
        a(this.n, this.M);
        return;
    L7:
        q(this.M);
        return;
    }

    private Animation m(int r2, int r3) {
        d r0 = new d(this, r2, r3);
        r0.setDuration(300);
        this.v.b(null);
        this.v.clearAnimation();
        this.v.startAnimation(r0);
        return r0;
    }

    private void n(float r4) {
        float r0 = this.p;
        float r5 = r4 - r0;
        int r1 = this.d;
        if (r5 > r1) goto L5;
        return;
    L5:
        if (this.q == true) goto L9;
        this.o = r0 + r1;
        this.q = true;
        this.C.setAlpha(76);
        return;
    }

    private void o() {
        this.G = m(this.C.getAlpha(), 255);
    }

    private void p() {
        this.F = m(this.C.getAlpha(), 76);
    }

    private void r(int r3, Animation.AnimationListener r4) {
        this.x = r3;
        this.y = this.v.getScaleX();
        h r5 = new h(this);
        this.H = r5;
        r5.setDuration(150);
        if (r4 == null) goto L5;
        this.v.b(r4);
    L5:
        this.v.clearAnimation();
        this.v.startAnimation(this.H);
    }

    private void s(Animation.AnimationListener r4) {
        this.v.setVisibility(0);
        this.C.setAlpha(255);
        b r0 = new b(this);
        this.D = r0;
        r0.setDuration(this.m);
        if (r4 == null) goto L5;
        this.v.b(r4);
    L5:
        this.v.clearAnimation();
        this.v.startAnimation(this.D);
    }

    private void setColorViewAlpha(int r2) {
        this.v.getBackground().setAlpha(r2);
        this.C.setAlpha(r2);
    }

    public boolean c() {
        i r0 = this.L;
        if (r0 != null) goto L5;
        View r1 = this.a;
        if ((r1 instanceof ListView) == false) goto L11;
        return m.a((ListView) r1, -1);
    L11:
        return r1.canScrollVertically(-1);
    L5:
        return r0.a(this, this.a);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float r2, float r3, boolean r4) {
        return this.i.a(r2, r3, r4);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float r2, float r3) {
        return this.i.b(r2, r3);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int r2, int r3, int[] r4, int[] r5) {
        return this.i.c(r2, r3, r4, r5);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int r7, int r8, int r9, int r10, int[] r11) {
        return this.i.f(r7, r8, r9, r10, r11);
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int r2, int r3) {
        int r0 = this.w;
        if (r0 >= 0) goto L6;
        return r3;
    L6:
        if (r3 != (r2 - 1)) goto L8;
        return r0;
    L8:
        if (r3 >= r0) goto L10;
        return r3;
    L10:
        return r3 + 1;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.h.a();
    }

    public int getProgressCircleDiameter() {
        return this.f814J;
    }

    public int getProgressViewEndOffset() {
        return this.A;
    }

    public int getProgressViewStartOffset() {
        return this.z;
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return this.i.k();
    }

    void i(float r3) {
        int r0 = this.x;
        setTargetOffsetTopAndBottom((r0 + ((int) ((this.z - r0) * r3))) - this.v.getTop());
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.i.m();
    }

    void k() {
        this.v.clearAnimation();
        this.C.stop();
        this.v.setVisibility(8);
        setColorViewAlpha(255);
        if (this.s == false) goto L5;
        setAnimationProgress(0.0f);
    L6:
        this.n = this.v.getTop();
        return;
    L5:
        setTargetOffsetTopAndBottom(this.z - this.n);
        goto L6
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        k();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent r5) {
        e();
        int r0 = r5.getActionMasked();
        if (this.t == false) goto L7;
        if (r0 != 0) goto L7;
        this.t = false;
    L7:
        if (isEnabled() == true) goto L9;
    L43:
        return false;
    L9:
        if (this.t == true) goto L43;
        if (c() == true) goto L43;
        if (this.c == true) goto L43;
        if (this.l == true) goto L43;
        if (r0 != 0) goto L19;
        setTargetOffsetTopAndBottom(this.z - this.v.getTop());
        int r1 = r5.getPointerId(0);
        this.r = r1;
        this.q = false;
        int r2 = r5.findPointerIndex(r1);
        if (r2 >= 0) goto L40;
        return false;
    L40:
        this.p = r5.getY(r2);
    L42:
        return this.q;
    L19:
        if (r0 != 1) goto L21;
    L36:
        this.q = false;
        this.r = -1;
        goto L42
    L21:
        if (r0 != 2) goto L23;
        int r3 = this.r;
        if (r3 != (-1)) goto L32;
        Log.e(P, "Got ACTION_MOVE event but don't have an active pointer id.");
        return false;
    L32:
        int r4 = r5.findPointerIndex(r3);
        if (r4 >= 0) goto L35;
        return false;
    L35:
        n(r5.getY(r4));
        goto L42
    L23:
        if (r0 == 3) goto L36;
        if (r0 != 6) goto L42;
        j(r5);
        goto L42
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r3, int r4, int r5, int r6, int r7) {
        int r8 = getMeasuredWidth();
        int r9 = getMeasuredHeight();
        if (getChildCount() != 0) goto L6;
        return;
    L6:
        if (this.a != null) goto L8;
        e();
    L8:
        View r10 = this.a;
        if (r10 != null) goto L11;
        return;
    L11:
        int r11 = getPaddingLeft();
        int r12 = getPaddingTop();
        int r0 = (r8 - getPaddingLeft()) - getPaddingRight();
        r10.layout(r11, r12, r0 + r11, ((r9 - getPaddingTop()) - getPaddingBottom()) + r12);
        int r13 = this.v.getMeasuredWidth();
        int r14 = this.v.getMeasuredHeight();
        int r15 = r8 / 2;
        int r16 = r13 / 2;
        int r1 = this.n;
        this.v.layout(r15 - r16, r1, r15 + r16, r14 + r1);
    }

    @Override // android.view.View
    public void onMeasure(int r4, int r5) {
        super.onMeasure(r4, r5);
        if (this.a != null) goto L5;
        e();
    L5:
        View r6 = this.a;
        if (r6 != null) goto L8;
        return;
    L8:
        r6.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824));
        this.v.measure(View.MeasureSpec.makeMeasureSpec(this.f814J, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f814J, 1073741824));
        this.w = -1;
        int r7 = 0;
    L10:
        if (r7 >= getChildCount()) goto L18;
        if (getChildAt(r7) == this.v) goto L13;
        r7 = r7 + 1;
        goto L10
    L13:
        this.w = r7;
        return;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View r1, float r2, float r3, boolean r4) {
        return dispatchNestedFling(r2, r3, r4);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View r1, float r2, float r3) {
        return dispatchNestedPreFling(r2, r3);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View r5, int r6, int r7, int[] r8) {
        if (r7 <= 0) goto L12;
        float r1 = this.g;
        if (r1 <= 0.0f) goto L12;
        float r2 = r7;
        if (r2 <= r1) goto L9;
        r8[1] = r7 - ((int) r1);
        this.g = 0.0f;
    L10:
        h(this.g);
        goto L12
    L9:
        this.g = r1 - r2;
        r8[1] = r7;
    L12:
        if (this.K == false) goto L19;
        if (r7 <= 0) goto L19;
        if (this.g != 0.0f) goto L19;
        if (Math.abs(r7 - r8[1]) <= 0) goto L19;
        this.v.setVisibility(8);
    L19:
        int[] r9 = this.j;
        if (dispatchNestedPreScroll(r6 - r8[0], r7 - r8[1], r9, null) == false) goto L23;
        r8[0] = r8[0] + r9[0];
        r8[1] = r8[1] + r9[1];
        return;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View r7, int r8, int r9, int r10, int r11) {
        dispatchNestedScroll(r8, r9, r10, r11, this.k);
        int r12 = r11 + this.k[1];
        if (r12 < 0) goto L5;
        return;
    L5:
        if (c() == true) goto L9;
        float r13 = this.g + Math.abs(r12);
        this.g = r13;
        h(r13);
        return;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View r2, View r3, int r4) {
        this.h.b(r2, r3, r4);
        startNestedScroll(r4 & 2);
        this.g = 0.0f;
        this.l = true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.s0
    public boolean onStartNestedScroll(View r1, View r2, int r3) {
        if (isEnabled() == true) goto L5;
    L11:
        return false;
    L5:
        if (this.t == true) goto L11;
        if (this.c == true) goto L11;
        if ((r3 & 2) == 0) goto L11;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View r3) {
        this.h.d(r3);
        this.l = false;
        float r4 = this.g;
        if (r4 <= 0.0f) goto L5;
        f(r4);
        this.g = 0.0f;
    L5:
        stopNestedScroll();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent r6) {
        int r0 = r6.getActionMasked();
        if (this.t == false) goto L7;
        if (r0 != 0) goto L7;
        this.t = false;
    L7:
        if (isEnabled() == true) goto L9;
    L58:
        return false;
    L9:
        if (this.t == true) goto L58;
        if (c() == true) goto L58;
        if (this.c == true) goto L58;
        if (this.l == true) goto L58;
        if (r0 != 0) goto L20;
        this.r = r6.getPointerId(0);
        this.q = false;
    L57:
        return true;
    L20:
        if (r0 != 1) goto L22;
        int r1 = r6.findPointerIndex(this.r);
        if (r1 >= 0) goto L52;
        Log.e(P, "Got ACTION_UP event but don't have an active pointer id.");
        return false;
    L52:
        if (this.q == false) goto L54;
        float r7 = (r6.getY(r1) - this.o) * 0.5f;
        this.q = false;
        f(r7);
    L54:
        this.r = -1;
        return false;
    L22:
        if (r0 != 2) goto L24;
        int r2 = r6.findPointerIndex(this.r);
        if (r2 >= 0) goto L41;
        Log.e(P, "Got ACTION_MOVE event but have an invalid active pointer id.");
        return false;
    L41:
        float r8 = r6.getY(r2);
        n(r8);
        if (this.q == false) goto L57;
        float r9 = (r8 - this.o) * 0.5f;
        if (r9 <= 0.0f) goto L46;
        h(r9);
        goto L57
    L46:
        return false;
    L24:
        if (r0 != 3) goto L26;
        return false;
    L26:
        if (r0 != 5) goto L28;
        int r3 = r6.getActionIndex();
        if (r3 >= 0) goto L35;
        Log.e(P, "Got ACTION_POINTER_DOWN event but have an invalid action index.");
        return false;
    L35:
        this.r = r6.getPointerId(r3);
        goto L57
    L28:
        if (r0 != 6) goto L57;
        j(r6);
        goto L57
    }

    void q(Animation.AnimationListener r4) {
        c r0 = new c(this);
        this.E = r0;
        r0.setDuration(150);
        this.v.b(r4);
        this.v.clearAnimation();
        this.v.startAnimation(this.E);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean r2) {
        View r0 = this.a;
        if (r0 != null) goto L5;
    L7:
        super.requestDisallowInterceptTouchEvent(r2);
        return;
    L5:
        if (ViewCompat.c0(r0) == true) goto L7;
    }

    void setAnimationProgress(float r2) {
        this.v.setScaleX(r2);
        this.v.setScaleY(r2);
    }

    @Deprecated
    public void setColorScheme(@ColorRes int... r1) {
        setColorSchemeResources(r1);
    }

    public void setColorSchemeColors(@ColorInt int... r2) {
        e();
        this.C.f(r2);
    }

    public void setColorSchemeResources(@ColorRes int... r5) {
        Context r0 = getContext();
        int[] r1 = new int[r5.length];
        int r2 = 0;
    L4:
        if (r2 >= r5.length) goto L6;
        r1[r2] = ContextCompat.getColor(r0, r5[r2]);
        r2 = r2 + 1;
        goto L4
    L6:
        setColorSchemeColors(r1);
    }

    public void setDistanceToTriggerSync(int r1) {
        this.f = r1;
    }

    @Override // android.view.View
    public void setEnabled(boolean r1) {
        super.setEnabled(r1);
        if (r1 == true) goto L6;
        k();
        return;
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean r2) {
        this.i.n(r2);
    }

    public void setOnChildScrollUpCallback(@Nullable i r1) {
        this.L = r1;
    }

    public void setOnRefreshListener(@Nullable j r1) {
        this.b = r1;
    }

    @Deprecated
    public void setProgressBackgroundColor(int r1) {
        setProgressBackgroundColorSchemeResource(r1);
    }

    public void setProgressBackgroundColorSchemeColor(@ColorInt int r2) {
        this.v.setBackgroundColor(r2);
    }

    public void setProgressBackgroundColorSchemeResource(@ColorRes int r2) {
        setProgressBackgroundColorSchemeColor(ContextCompat.getColor(getContext(), r2));
    }

    public void setRefreshing(boolean r3) {
        if (r3 == true) goto L5;
    L11:
        l(r3, false);
        return;
    L5:
        if (this.c == r3) goto L11;
        this.c = r3;
        if (this.K == true) goto L9;
        int r4 = this.A + this.z;
    L10:
        setTargetOffsetTopAndBottom(r4 - this.n);
        this.I = false;
        s(this.M);
        return;
    L9:
        r4 = this.A;
        goto L10
    }

    public void setSize(int r3) {
        if (r3 != 0) goto L4;
    L6:
        DisplayMetrics r0 = getResources().getDisplayMetrics();
        if (r3 != 0) goto L9;
        float r1 = 56.0f;
    L10:
        this.f814J = (int) (r0.density * r1);
        this.v.setImageDrawable(null);
        this.C.l(r3);
        this.v.setImageDrawable(this.C);
        return;
    L9:
        r1 = 40.0f;
        goto L10
    L4:
        if (r3 == 1) goto L6;
    }

    public void setSlingshotDistance(@Px int r1) {
        this.B = r1;
    }

    void setTargetOffsetTopAndBottom(int r2) {
        this.v.bringToFront();
        ViewCompat.i0(this.v, r2);
        this.n = this.v.getTop();
    }

    @Override // android.view.View
    public boolean startNestedScroll(int r2) {
        return this.i.p(r2);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        this.i.r();
    }
}
