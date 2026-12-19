package com.liaoinstan.springview.widget;

import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.OverScroller;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.base.g;

/* JADX INFO: loaded from: classes4.dex */
public class SpringView extends ViewGroup {
    private float A;
    private float B;
    private boolean C;
    private int D;
    private boolean E;
    private int F;
    private a G;
    private a H;
    private Context a;
    private LayoutInflater b;
    private OverScroller c;
    private Handler d;
    private com.liaoinstan.springview.widget.a f;
    private b g;
    private boolean h;
    private boolean i;
    private boolean j;
    private boolean k;
    private int l;
    private int m;
    private int n;
    private int o;
    private float p;
    private float q;
    private float r;
    private boolean s;
    private View t;
    private View u;
    private View v;
    private int w;
    private int x;
    private boolean y;
    private int z;

    public static final enum Type extends Enum<Type> {
        private static final /* synthetic */ Type[] $VALUES = null;
        public static final Type DRAG = null;
        public static final Type FOLLOW = null;
        public static final Type OVERLAP = null;
        public static final Type SCROLL = null;

        static {
            Type r0 = new Type("OVERLAP", 0);
            OVERLAP = r0;
            Type r1 = new Type("FOLLOW", 1);
            FOLLOW = r1;
            Type r3 = new Type("DRAG", 2);
            DRAG = r3;
            Type r5 = new Type("SCROLL", 3);
            SCROLL = r5;
            $VALUES = new Type[]{r0, r1, r3, r5};
        }

        private Type(String r1, int r2) {
            super(r1, r2);
        }

        public static Type valueOf(String r1) {
            return (Type) Enum.valueOf(Type.class, r1);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }
    }

    public interface a {
        int a(View r1);

        int b(View r1);

        View c(LayoutInflater r1, ViewGroup r2);

        void d(boolean r1);

        void e();

        float f();

        int g(View r1);
    }

    public interface b {
        void i();
    }

    public SpringView(Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, 0);
    }

    public SpringView(Context r2, @Nullable AttributeSet r3, int r4) {
        super(r2, r3, r4);
        this.d = new Handler();
        this.f = new com.liaoinstan.springview.widget.a();
        this.h = false;
        this.i = false;
        this.j = true;
        this.k = false;
        this.m = 600;
        this.s = false;
        this.y = false;
        this.z = 0;
        this.F = -1;
        this.a = r2;
        this.z = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.b = LayoutInflater.from(r2);
        this.c = new OverScroller(r2);
        if (g.e <= 1) goto L5;
        int r5 = 500;
    L6:
        this.l = r5;
        return;
    L5:
        r5 = 300;
        goto L6
    }

    private void a(a r2) {
        this.H = r2;
        View r0 = this.t;
        if (r0 == null) goto L5;
        removeView(r0);
    L5:
        View r3 = r2.c(this.b, this);
        if ((r3 instanceof SpringView) == false) goto L8;
        r3 = getChildAt(getChildCount() - 1);
    L9:
        this.t = r3;
        return;
    L8:
        addView(r3);
        goto L9
    }

    private void b() {
        com.liaoinstan.springview.widget.a r0 = this.f;
        int r1 = r0.e;
        if (r1 == 1) goto L7;
        if (r1 == 3) goto L7;
    L11:
        if (r1 != 1) goto L13;
        this.k = false;
    L13:
        r0.e = 0;
        return;
    L7:
        if (this.H == null) goto L11;
        if (r0.a != 2) goto L11;
        r0.a = 0;
        goto L11
    }

    private void c() {
        if (l() == false) goto L6;
        this.g.i();
        return;
    }

    private void d() {
        e();
    }

    private void e() {
        if (getScrollY() < 0) goto L5;
        return;
    L5:
        if (getScrollY() <= (-10)) goto L15;
        a r0 = this.H;
        if (r0 == null) goto L16;
        int r1 = this.f.a;
        if (r1 != 0) goto L11;
    L12:
        r0.e();
        this.f.a = 2;
        return;
    L11:
        if (r1 == 1) goto L12;
        return;
    L16:
        return;
    }

    private void f() {
        if (l() == false) goto L12;
        com.liaoinstan.springview.widget.a r0 = this.f;
        r0.e = 1;
        a r2 = this.H;
        if (r2 == null) goto L13;
        int r1 = r0.a;
        if (r1 != 0) goto L9;
    L10:
        r2.d(false);
        this.f.a = 1;
        return;
    L9:
        if (r1 == 2) goto L10;
        return;
    L13:
        return;
    }

    private void h() {
        if (this.c.isFinished() == true) goto L6;
        this.c.forceFinished(true);
    L6:
        if (this.A <= 0.0f) goto L12;
        a r0 = this.H;
        if (r0 == null) goto L12;
        if (r0.f() <= 0.0f) goto L12;
        float r1 = this.H.f();
    L14:
        if (this.A <= 0.0f) goto L16;
        int r2 = this.m + getScrollY();
    L17:
        scrollBy(0, -((int) (((r2 / this.m) * this.A) / r1)));
        d();
        return;
    L16:
        r2 = this.m - getScrollY();
    L12:
        r1 = 2.0f;
        goto L14
    }

    private boolean j() {
        if (getScrollY() > (-30)) goto L5;
    L7:
        return false;
    L5:
        if (getScrollY() >= 30) goto L7;
        return true;
    }

    private boolean k(MotionEvent r4) {
        if (this.u != null) goto L6;
        return false;
    L6:
        if (this.D == 0) goto L8;
    L14:
        boolean r5 = i();
        if (this.j == true) goto L21;
        if (r5 == false) goto L21;
        if (this.A <= 0.0f) goto L21;
        return false;
    L21:
        if (this.t == null) goto L31;
        if (r5 == false) goto L31;
        if (Math.abs(this.r) <= this.z) goto L31;
        if (this.A <= 0.0f) goto L28;
        return true;
    L28:
        if (getScrollY() >= (-20)) goto L31;
        return true;
    L31:
        return false;
    L8:
        if (getScrollY() >= 0) goto L14;
        if (r4.getY() >= (-getScrollY())) goto L14;
        if (this.E == true) goto L14;
        return false;
    }

    private boolean l() {
        if (getScrollY() >= 0) goto L5;
        return true;
    L5:
        return false;
    }

    private boolean n() {
        if ((-getScrollY()) <= this.n) goto L5;
        return true;
    L5:
        return false;
    }

    private void o() {
        this.f.f = 0;
        this.s = false;
        this.c.startScroll(0, getScrollY(), 0, -getScrollY(), this.l);
        invalidate();
    }

    private void p() {
        this.f.f = 1;
        this.s = false;
        if (getScrollY() >= 0) goto L6;
        this.c.startScroll(0, getScrollY(), 0, (-getScrollY()) - this.o, this.l);
        invalidate();
        return;
    }

    private void q() {
        if (this.g != null) goto L6;
    L4:
        o();
        return;
    L6:
        if (l() == false) goto L19;
        float r0 = this.r;
        if (r0 <= 0.0f) goto L14;
        if (n() == false) goto L12;
        f();
    L16:
        p();
        return;
    L12:
        this.f.e = 3;
        goto L4
    L14:
        if (Math.abs(r0) <= this.n) goto L16;
    }

    private void r(Boolean r2) {
        View r0 = this.t;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r2.booleanValue() == false) goto L7;
        int r3 = 0;
    L8:
        r0.setVisibility(r3);
        return;
    L7:
        r3 = 4;
        goto L8
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.c.computeScrollOffset() == false) goto L6;
        scrollTo(0, this.c.getCurrY());
        d();
        invalidate();
    L6:
        if (this.i == false) goto L8;
        return;
    L8:
        if (this.c.isFinished() == false) goto L25;
        com.liaoinstan.springview.widget.a r0 = this.f;
        int r1 = r0.f;
        if (r1 == 0) goto L12;
        if (r1 != 1) goto L19;
        if (r0.c == true) goto L28;
        r0.c = true;
        c();
        return;
    L28:
        return;
    L19:
        if (r1 == 2) goto L21;
        return;
    L21:
        if (r0.d == true) goto L31;
        r0.d = true;
        o();
        return;
    L31:
        return;
    L12:
        if (r0.b == true) goto L26;
        r0.b = true;
        b();
        return;
    L26:
        return;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent r6) {
        g(r6);
        int r0 = r6.getAction();
        boolean r1 = true;
        if (r0 == 0) goto L18;
        if (r0 != 1) goto L6;
    L17:
        this.i = false;
    L26:
        return super.dispatchTouchEvent(r6);
    L6:
        if (r0 == 2) goto L9;
        if (r0 == 3) goto L17;
    L9:
        i();
        this.r += this.A;
        this.i = true;
        boolean r2 = k(r6);
        this.C = r2;
        if (r2 == false) goto L26;
        if (this.s == true) goto L26;
        if (this.E == false) goto L26;
        this.s = true;
        r6.setAction(3);
        MotionEvent r3 = MotionEvent.obtain(r6);
        dispatchTouchEvent(r6);
        r3.setAction(0);
        return dispatchTouchEvent(r3);
    L18:
        com.liaoinstan.springview.widget.a r4 = this.f;
        r4.b = false;
        r4.c = false;
        r4.d = false;
        float r5 = r6.getY();
        this.C = false;
        if (l() == true) goto L21;
    L24:
        this.E = r1;
        goto L26
    L21:
        if (r5 >= (-getScrollY())) goto L24;
        r1 = false;
        goto L24
    }

    public void g(MotionEvent r6) {
        int r0 = r6.getActionMasked();
        int r1 = 0;
        if (r0 != 0) goto L5;
        this.D = r0;
        int r2 = r6.getActionIndex();
        float r3 = r6.getX(r2);
        float r4 = r6.getY(r2);
        this.q = r3;
    L26:
        this.p = r4;
        int r7 = r6.getPointerId(r1);
    L27:
        this.F = r7;
        return;
    L5:
        if (r0 != 1) goto L7;
    L24:
        r7 = -1;
        goto L27
    L7:
        if (r0 != 2) goto L9;
        int r5 = r6.findPointerIndex(this.F);
        float r8 = r6.getX(r5);
        float r9 = r6.getY(r5);
        this.B = r8 - this.q;
        this.A = r9 - this.p;
        this.p = r9;
        this.q = r8;
        return;
    L9:
        if (r0 == 3) goto L24;
        if (r0 != 5) goto L13;
        this.D = r0;
        int r10 = r6.getActionIndex();
        if (r6.getPointerId(r10) == this.F) goto L30;
        this.q = r6.getX(r10);
        this.p = r6.getY(r10);
        r7 = r6.getPointerId(r10);
        goto L27
    L30:
        return;
    L13:
        if (r0 != 6) goto L32;
        int r11 = r6.getActionIndex();
        if (r6.getPointerId(r11) != this.F) goto L29;
        if (r11 != 0) goto L19;
        r1 = 1;
    L19:
        this.q = r6.getX(r1);
        r4 = r6.getY(r1);
        goto L26
    L29:
        return;
    }

    public a getHeader() {
        return this.H;
    }

    public boolean i() {
        View r0 = this.v;
        if (r0 != null) goto L5;
    L10:
        return true;
    L5:
        if (r0.canScrollVertically(-1) == false) goto L10;
        if (m(this.v) == true) goto L10;
        return false;
    }

    public boolean m(View r2) {
        if ((r2 instanceof RecyclerView) == false) goto L10;
        RecyclerView r3 = (RecyclerView) r2;
        if ((r3.getLayoutManager() instanceof LinearLayoutManager) == true) goto L7;
        return false;
    L7:
        if (((LinearLayoutManager) r3.getLayoutManager()).findFirstCompletelyVisibleItemPosition() != 0) goto L13;
        return true;
    L13:
        return false;
    L10:
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        onFinishInflate();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        if (this.y == false) goto L5;
        return;
    L5:
        this.y = true;
        View r1 = getChildAt(0);
        if (r1 != null) goto L8;
        return;
    L8:
        setPadding(0, 0, 0, 0);
        if (com.liaoinstan.springview.widget.b.b(r1) == false) goto L11;
        this.u = r1;
        this.v = r1;
    L16:
        this.w = this.v.getPaddingTop();
        this.x = this.v.getPaddingBottom();
        super.onFinishInflate();
        return;
    L11:
        View r0 = com.liaoinstan.springview.widget.b.a(r1);
        if (r0 == null) goto L14;
        this.v = r0;
    L15:
        this.u = r1;
        goto L16
    L14:
        this.v = r1;
        goto L15
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent r1) {
        super.onInterceptTouchEvent(r1);
        return this.C;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
        if (this.u == null) goto L11;
        View r6 = this.t;
        if (r6 == null) goto L7;
        r6.layout(0, -r6.getMeasuredHeight(), getWidth(), 0);
    L7:
        View r7 = this.u;
        r7.layout(0, 0, r7.getMeasuredWidth(), this.u.getMeasuredHeight());
        View r8 = this.t;
        if (r8 == null) goto L12;
        r8.bringToFront();
        return;
    L12:
        return;
    }

    @Override // android.view.View
    protected void onMeasure(int r7, int r8) {
        if (getChildCount() <= 0) goto L8;
        int r0 = 0;
    L6:
        if (r0 >= getChildCount()) goto L8;
        View r2 = getChildAt(r0);
        r2.forceLayout();
        measureChild(r2, r7, r8);
        r0 = r0 + 1;
    L8:
        a r1 = this.H;
        if (r1 == null) goto L20;
        int r3 = r1.a(this.t);
        if (r3 <= 0) goto L13;
        this.m = r3;
    L13:
        int r4 = this.H.b(this.t);
        if (r4 > 0) goto L17;
        r4 = this.t.getMeasuredHeight();
    L17:
        this.n = r4;
        int r5 = this.H.g(this.t);
        if (r5 > 0) goto L24;
    L23:
        r5 = this.n;
    L24:
        this.o = r5;
        View r6 = this.v;
        r6.setPadding(r6.getPaddingLeft(), this.w, this.v.getPaddingRight(), this.x);
        ((ViewGroup) this.v).setClipToPadding(false);
        setMeasuredDimension(r7, r8);
        return;
    L20:
        View r9 = this.t;
        if (r9 == null) goto L23;
        this.n = r9.getMeasuredHeight();
        goto L23
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent r6) {
        if (this.u != null) goto L5;
        return false;
    L5:
        int r0 = r6.getAction();
        if (r0 != 0) goto L8;
        performClick();
    L27:
        return false;
    L8:
        if (r0 != 1) goto L10;
    L25:
        this.h = true;
        this.f.g = false;
        q();
        this.r = 0.0f;
        this.A = 0.0f;
        goto L27
    L10:
        if (r0 == 2) goto L15;
        if (r0 == 3) goto L25;
    L15:
        if (this.C == false) goto L21;
        this.h = false;
        if (l() == false) goto L19;
        r(Boolean.TRUE);
    L19:
        h();
        this.s = true;
        goto L27
    L21:
        if (this.A == 0.0f) goto L27;
        if (j() == false) goto L27;
        o();
        r6.setAction(0);
        dispatchTouchEvent(r6);
        this.s = false;
        goto L27
    }

    @Override // android.view.View
    public boolean performClick() {
        return super.performClick();
    }

    public void setHeader(a r2) {
        if (this.H != null) goto L5;
    L7:
        a(r2);
        return;
    L5:
        if (l() == false) goto L7;
        this.G = r2;
        o();
    }

    public void setListener(b r1) {
        this.g = r1;
    }
}
