package androidx.appcompat.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.live.party.R;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"UnknownNullness"})
@RestrictTo
public class ActionBarOverlayLayout extends ViewGroup implements i1, androidx.core.view.s0, androidx.core.view.q0, androidx.core.view.r0 {
    static final int[] G = null;
    private OverScroller A;
    ViewPropertyAnimator B;
    final AnimatorListenerAdapter C;
    private final Runnable D;
    private final Runnable E;
    private final androidx.core.view.t0 F;
    private int a;
    private int b;
    private ContentFrameLayout c;
    ActionBarContainer d;
    private j1 f;
    private Drawable g;
    private boolean h;
    private boolean i;
    private boolean j;
    private boolean k;
    boolean l;
    private int m;
    private int n;
    private final Rect o;
    private final Rect p;
    private final Rect q;
    private final Rect r;
    private final Rect s;
    private final Rect t;
    private final Rect u;

    @NonNull
    private WindowInsetsCompat v;

    @NonNull
    private WindowInsetsCompat w;

    @NonNull
    private WindowInsetsCompat x;

    @NonNull
    private WindowInsetsCompat y;
    private d z;

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public LayoutParams(int r1, int r2) {
            super(r1, r2);
        }

        public LayoutParams(Context r1, AttributeSet r2) {
            super(r1, r2);
        }

        public LayoutParams(ViewGroup.LayoutParams r1) {
            super(r1);
        }
    }

    class a extends AnimatorListenerAdapter {
        final /* synthetic */ ActionBarOverlayLayout a;

        a(ActionBarOverlayLayout r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator r2) {
            ActionBarOverlayLayout r3 = this.a;
            r3.B = null;
            r3.l = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r2) {
            ActionBarOverlayLayout r3 = this.a;
            r3.B = null;
            r3.l = false;
        }
    }

    class b implements Runnable {
        final /* synthetic */ ActionBarOverlayLayout a;

        b(ActionBarOverlayLayout r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.o();
            ActionBarOverlayLayout r0 = this.a;
            r0.B = r0.d.animate().translationY(0.0f).setListener(this.a.C);
        }
    }

    class c implements Runnable {
        final /* synthetic */ ActionBarOverlayLayout a;

        c(ActionBarOverlayLayout r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.o();
            ActionBarOverlayLayout r0 = this.a;
            r0.B = r0.d.animate().translationY(-this.a.d.getHeight()).setListener(this.a.C);
        }
    }

    public interface d {
        void a();

        void b();

        void c();

        void d();

        void e(boolean r1);

        void onWindowVisibilityChanged(int r1);
    }

    static {
        G = new int[]{R.attr.actionBarSize, android.R.attr.windowContentOverlay};
    }

    public ActionBarOverlayLayout(@NonNull Context r1, @Nullable AttributeSet r2) {
        super(r1, r2);
        this.o = new Rect();
        this.p = new Rect();
        this.q = new Rect();
        this.r = new Rect();
        this.s = new Rect();
        this.t = new Rect();
        this.u = new Rect();
        WindowInsetsCompat r3 = WindowInsetsCompat.b;
        this.v = r3;
        this.w = r3;
        this.x = r3;
        this.y = r3;
        this.C = new a(this);
        this.D = new b(this);
        this.E = new c(this);
        p(r1);
        this.F = new androidx.core.view.t0(this);
    }

    private void j() {
        o();
        this.E.run();
    }

    private boolean k(@NonNull View r3, @NonNull Rect r4, boolean r5, boolean r6, boolean r7, boolean r8) {
        LayoutParams r9 = (LayoutParams) r3.getLayoutParams();
        if (r5 == false) goto L7;
        int r10 = ((ViewGroup.MarginLayoutParams) r9).leftMargin;
        int r1 = r4.left;
        if (r10 == r1) goto L7;
        ((ViewGroup.MarginLayoutParams) r9).leftMargin = r1;
        boolean r11 = true;
    L8:
        if (r6 == false) goto L12;
        int r12 = ((ViewGroup.MarginLayoutParams) r9).topMargin;
        int r2 = r4.top;
        if (r12 == r2) goto L12;
        ((ViewGroup.MarginLayoutParams) r9).topMargin = r2;
        r11 = true;
    L12:
        if (r8 == false) goto L16;
        int r13 = ((ViewGroup.MarginLayoutParams) r9).rightMargin;
        int r14 = r4.right;
        if (r13 == r14) goto L16;
        ((ViewGroup.MarginLayoutParams) r9).rightMargin = r14;
        r11 = true;
    L16:
        if (r7 == false) goto L21;
        int r15 = ((ViewGroup.MarginLayoutParams) r9).bottomMargin;
        int r16 = r4.bottom;
        if (r15 == r16) goto L21;
        ((ViewGroup.MarginLayoutParams) r9).bottomMargin = r16;
        return true;
    L21:
        return r11;
    L7:
        r11 = false;
        goto L8
    }

    /* JADX WARN: Multi-variable type inference failed */
    private j1 n(View r4) {
        if ((r4 instanceof j1) == false) goto L7;
        return (j1) r4;
    L7:
        if ((r4 instanceof Toolbar) == false) goto L11;
        return ((Toolbar) r4).getWrapper();
    L11:
        throw new IllegalStateException("Can't make a decor toolbar out of " + r4.getClass().getSimpleName());
    }

    private void p(Context r5) {
        TypedArray r0 = getContext().getTheme().obtainStyledAttributes(G);
        boolean r1 = false;
        this.a = r0.getDimensionPixelSize(0, 0);
        Drawable r3 = r0.getDrawable(1);
        this.g = r3;
        if (r3 != null) goto L5;
        boolean r4 = true;
    L6:
        setWillNotDraw(r4);
        r0.recycle();
        if (r5.getApplicationInfo().targetSdkVersion >= 19) goto L9;
        r1 = true;
    L9:
        this.h = r1;
        this.A = new OverScroller(r5);
        return;
    L5:
        r4 = false;
        goto L6
    }

    private void r() {
        o();
        postDelayed(this.E, 600);
    }

    private void s() {
        o();
        postDelayed(this.D, 600);
    }

    private void u() {
        o();
        this.D.run();
    }

    private boolean v(float r10) {
        this.A.fling(0, 0, 0, (int) r10, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (this.A.getFinalY() <= this.d.getHeight()) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // androidx.appcompat.widget.i1
    public boolean a() {
        t();
        return this.f.a();
    }

    @Override // androidx.appcompat.widget.i1
    public boolean b() {
        t();
        return this.f.b();
    }

    @Override // androidx.appcompat.widget.i1
    public boolean c() {
        t();
        return this.f.c();
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams r1) {
        return r1 instanceof LayoutParams;
    }

    @Override // androidx.appcompat.widget.i1
    public boolean d() {
        t();
        return this.f.d();
    }

    @Override // android.view.View
    public void draw(Canvas r6) {
        super.draw(r6);
        if (this.g != null) goto L5;
        return;
    L5:
        if (this.h == false) goto L7;
        return;
    L7:
        if (this.d.getVisibility() != 0) goto L9;
        int r0 = (int) ((this.d.getBottom() + this.d.getTranslationY()) + 0.5f);
    L10:
        this.g.setBounds(0, r0, getWidth(), this.g.getIntrinsicHeight() + r0);
        this.g.draw(r6);
        return;
    L9:
        r0 = 0;
        goto L10
    }

    @Override // androidx.appcompat.widget.i1
    public void e(Menu r2, androidx.appcompat.view.menu.l.a r3) {
        t();
        this.f.e(r2, r3);
    }

    @Override // androidx.appcompat.widget.i1
    public void f() {
        t();
        this.f.f();
    }

    @Override // android.view.View
    protected boolean fitSystemWindows(Rect r1) {
        return super.fitSystemWindows(r1);
    }

    @Override // androidx.appcompat.widget.i1
    public boolean g() {
        t();
        return this.f.g();
    }

    @Override // android.view.ViewGroup
    protected /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return l();
    }

    @Override // android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(AttributeSet r1) {
        return m(r1);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams r2) {
        return new LayoutParams(r2);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer r0 = this.d;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return -((int) r0.getTranslationY());
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.F.a();
    }

    public CharSequence getTitle() {
        t();
        return this.f.getTitle();
    }

    @Override // androidx.appcompat.widget.i1
    public void h(int r2) {
        t();
        if (r2 != 2) goto L5;
        this.f.k();
        return;
    L5:
        if (r2 != 5) goto L7;
        this.f.o();
        return;
    L7:
        if (r2 != 109) goto L15;
        setOverlayMode(true);
        return;
    }

    @Override // androidx.appcompat.widget.i1
    public void i() {
        t();
        this.f.m();
    }

    protected LayoutParams l() {
        return new LayoutParams(-1, -1);
    }

    public LayoutParams m(AttributeSet r3) {
        return new LayoutParams(getContext(), r3);
    }

    void o() {
        removeCallbacks(this.D);
        removeCallbacks(this.E);
        ViewPropertyAnimator r0 = this.B;
        if (r0 == null) goto L6;
        r0.cancel();
        return;
    }

    @Override // android.view.View
    @RequiresApi
    public WindowInsets onApplyWindowInsets(@NonNull WindowInsets r8) {
        t();
        WindowInsetsCompat r9 = WindowInsetsCompat.x(r8, this);
        Rect r2 = new Rect(r9.j(), r9.l(), r9.k(), r9.i());
        boolean r0 = k(this.d, r2, true, true, false, true);
        ViewCompat.i(this, r9, this.o);
        Rect r1 = this.o;
        WindowInsetsCompat r3 = r9.n(r1.left, r1.top, r1.right, r1.bottom);
        this.v = r3;
        boolean r4 = true;
        if (this.w.equals(r3) == true) goto L6;
        this.w = this.v;
        r0 = true;
    L6:
        if (this.p.equals(this.o) == true) goto L8;
        this.p.set(this.o);
    L9:
        if (r4 == false) goto L12;
        requestLayout();
    L12:
        return r9.a().c().b().v();
    L8:
        r4 = r0;
        goto L9
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration r1) {
        super.onConfigurationChanged(r1);
        p(getContext());
        ViewCompat.u0(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        o();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r5, int r6, int r7, int r8, int r9) {
        int r10 = getChildCount();
        int r11 = getPaddingLeft();
        int r12 = getPaddingTop();
        int r13 = 0;
    L3:
        if (r13 >= r10) goto L8;
        View r14 = getChildAt(r13);
        if (r14.getVisibility() == 8) goto L7;
        LayoutParams r0 = (LayoutParams) r14.getLayoutParams();
        int r1 = r14.getMeasuredWidth();
        int r2 = r14.getMeasuredHeight();
        int r3 = ((ViewGroup.MarginLayoutParams) r0).leftMargin + r11;
        int r4 = ((ViewGroup.MarginLayoutParams) r0).topMargin + r12;
        r14.layout(r3, r4, r1 + r3, r2 + r4);
    L7:
        r13 = r13 + 1;
        goto L3
    }

    @Override // android.view.View
    protected void onMeasure(int r12, int r13) {
        t();
        measureChildWithMargins(this.d, r12, 0, r13, 0);
        LayoutParams r0 = (LayoutParams) this.d.getLayoutParams();
        int r1 = Math.max(0, (this.d.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) r0).leftMargin) + ((ViewGroup.MarginLayoutParams) r0).rightMargin);
        int r2 = Math.max(0, (this.d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) r0).topMargin) + ((ViewGroup.MarginLayoutParams) r0).bottomMargin);
        int r3 = View.combineMeasuredStates(0, this.d.getMeasuredState());
        if ((ViewCompat.U(this) & 256) == 0) goto L5;
        boolean r4 = true;
    L6:
        if (r4 == false) goto L13;
        int r5 = this.a;
        if (this.j == true) goto L10;
    L16:
        this.q.set(this.o);
        WindowInsetsCompat r6 = this.v;
        this.x = r6;
        if (this.i == true) goto L20;
        if (r4 == true) goto L20;
        Rect r7 = this.q;
        r7.top += r5;
        r7.bottom += 0;
        WindowInsetsCompat r8 = r6.n(0, r5, 0, 0);
    L21:
        this.x = r8;
        k(this.c, this.q, true, true, true, true);
        if (this.y.equals(this.x) == true) goto L24;
        WindowInsetsCompat r9 = this.x;
        this.y = r9;
        ViewCompat.j(this.c, r9);
    L24:
        measureChildWithMargins(this.c, r12, 0, r13, 0);
        LayoutParams r10 = (LayoutParams) this.c.getLayoutParams();
        int r11 = Math.max(r1, (this.c.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) r10).leftMargin) + ((ViewGroup.MarginLayoutParams) r10).rightMargin);
        int r14 = Math.max(r2, (this.c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) r10).topMargin) + ((ViewGroup.MarginLayoutParams) r10).bottomMargin);
        int r15 = View.combineMeasuredStates(r3, this.c.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(r11 + (getPaddingLeft() + getPaddingRight()), getSuggestedMinimumWidth()), r12, r15), View.resolveSizeAndState(Math.max(r14 + (getPaddingTop() + getPaddingBottom()), getSuggestedMinimumHeight()), r13, r15 << 16));
        return;
    L20:
        r8 = new WindowInsetsCompat.b(this.x).c(androidx.core.graphics.e.b(r6.j(), this.x.l() + r5, this.x.k(), this.x.i() + 0)).a();
        goto L21
    L10:
        if (this.d.getTabContainer() == null) goto L16;
        r5 = r5 + this.a;
        goto L16
    L13:
        if (this.d.getVisibility() == 8) goto L15;
        r5 = this.d.getMeasuredHeight();
        goto L16
    L15:
        r5 = 0;
        goto L16
    L5:
        r4 = false;
        goto L6
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View r1, float r2, float r3, boolean r4) {
        if (this.k == false) goto L12;
        if (r4 == true) goto L7;
        return false;
    L7:
        if (v(r3) == false) goto L9;
        j();
    L10:
        this.l = true;
        return true;
    L9:
        u();
        goto L10
    L12:
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View r1, float r2, float r3) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View r1, int r2, int r3, int[] r4) {
    }

    @Override // androidx.core.view.q0
    public void onNestedPreScroll(View r1, int r2, int r3, int[] r4, int r5) {
        if (r5 != 0) goto L5;
        onNestedPreScroll(r1, r2, r3, r4);
        return;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View r1, int r2, int r3, int r4, int r5) {
        int r6 = this.m + r3;
        this.m = r6;
        setActionBarHideOffset(r6);
    }

    @Override // androidx.core.view.q0
    public void onNestedScroll(View r1, int r2, int r3, int r4, int r5, int r6) {
        if (r6 != 0) goto L5;
        onNestedScroll(r1, r2, r3, r4, r5);
        return;
    }

    @Override // androidx.core.view.r0
    public void onNestedScroll(View r1, int r2, int r3, int r4, int r5, int r6, int[] r7) {
        onNestedScroll(r1, r2, r3, r4, r5, r6);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View r2, View r3, int r4) {
        this.F.b(r2, r3, r4);
        this.m = getActionBarHideOffset();
        o();
        d r5 = this.z;
        if (r5 == null) goto L6;
        r5.d();
        return;
    }

    @Override // androidx.core.view.q0
    public void onNestedScrollAccepted(View r1, View r2, int r3, int r4) {
        if (r4 != 0) goto L5;
        onNestedScrollAccepted(r1, r2, r3);
        return;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.s0
    public boolean onStartNestedScroll(View r1, View r2, int r3) {
        if ((r3 & 2) != 0) goto L5;
        return false;
    L5:
        if (this.d.getVisibility() == 0) goto L8;
        return false;
    L8:
        return this.k;
    }

    @Override // androidx.core.view.q0
    public boolean onStartNestedScroll(View r1, View r2, int r3, int r4) {
        if (r4 == 0) goto L4;
    L6:
        return false;
    L4:
        if (onStartNestedScroll(r1, r2, r3) == false) goto L6;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View r2) {
        if (this.k == true) goto L5;
    L10:
        d r3 = this.z;
        if (r3 == null) goto L14;
        r3.b();
        return;
    L14:
        return;
    L5:
        if (this.l == true) goto L10;
        if (this.m > this.d.getHeight()) goto L9;
        s();
        goto L10
    L9:
        r();
        goto L10
    }

    @Override // androidx.core.view.q0
    public void onStopNestedScroll(View r1, int r2) {
        if (r2 != 0) goto L5;
        onStopNestedScroll(r1);
        return;
    }

    @Override // android.view.View
    @Deprecated
    public void onWindowSystemUiVisibilityChanged(int r5) {
        super.onWindowSystemUiVisibilityChanged(r5);
        t();
        int r0 = this.n ^ r5;
        this.n = r5;
        boolean r2 = false;
        if ((r5 & 4) != 0) goto L5;
        boolean r1 = true;
    L7:
        if ((r5 & 256) == 0) goto L9;
        r2 = true;
    L9:
        d r6 = this.z;
        if (r6 == null) goto L18;
        r6.e(!r2);
        if (r1 == true) goto L16;
        if (r2 == false) goto L16;
        this.z.c();
    L16:
        this.z.a();
    L18:
        if ((r0 & 256) != 0) goto L20;
        return;
    L20:
        if (this.z == null) goto L24;
        ViewCompat.u0(this);
        return;
    L24:
        return;
    L5:
        r1 = false;
        goto L7
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int r2) {
        super.onWindowVisibilityChanged(r2);
        this.b = r2;
        d r0 = this.z;
        if (r0 == null) goto L6;
        r0.onWindowVisibilityChanged(r2);
        return;
    }

    public boolean q() {
        return this.i;
    }

    public void setActionBarHideOffset(int r2) {
        o();
        this.d.setTranslationY(-Math.max(0, Math.min(r2, this.d.getHeight())));
    }

    public void setActionBarVisibilityCallback(d r2) {
        this.z = r2;
        if (getWindowToken() == null) goto L8;
        this.z.onWindowVisibilityChanged(this.b);
        int r3 = this.n;
        if (r3 == 0) goto L9;
        onWindowSystemUiVisibilityChanged(r3);
        ViewCompat.u0(this);
        return;
    L9:
        return;
    }

    public void setHasNonEmbeddedTabs(boolean r1) {
        this.j = r1;
    }

    public void setHideOnContentScrollEnabled(boolean r2) {
        if (r2 == this.k) goto L8;
        this.k = r2;
        if (r2 == true) goto L9;
        o();
        setActionBarHideOffset(0);
        return;
    L9:
        return;
    }

    public void setIcon(int r2) {
        t();
        this.f.setIcon(r2);
    }

    public void setIcon(Drawable r2) {
        t();
        this.f.setIcon(r2);
    }

    public void setLogo(int r2) {
        t();
        this.f.v(r2);
    }

    public void setOverlayMode(boolean r2) {
        this.i = r2;
        if (r2 == true) goto L5;
    L7:
        boolean r3 = false;
    L8:
        this.h = r3;
        return;
    L5:
        if (getContext().getApplicationInfo().targetSdkVersion >= 19) goto L7;
        r3 = true;
        goto L8
    }

    public void setShowingForActionMode(boolean r1) {
    }

    public void setUiOptions(int r1) {
    }

    @Override // androidx.appcompat.widget.i1
    public void setWindowCallback(Window.Callback r2) {
        t();
        this.f.setWindowCallback(r2);
    }

    @Override // androidx.appcompat.widget.i1
    public void setWindowTitle(CharSequence r2) {
        t();
        this.f.setWindowTitle(r2);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    void t() {
        if (this.c != null) goto L6;
        this.c = (ContentFrameLayout) findViewById(R.id.action_bar_activity_content);
        this.d = (ActionBarContainer) findViewById(R.id.action_bar_container);
        this.f = n(findViewById(R.id.action_bar));
        return;
    }
}
