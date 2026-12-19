package com.yy.weight.bubble;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import com.live.party.R;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w0;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes10.dex */
class f implements BubbleStyle {
    private float A;
    private int B;
    private View.OnLayoutChangeListener C;
    private int[] D;
    private Rect E;
    private Rect F;
    private View a;
    private com.yy.weight.bubble.a b;
    private com.yy.weight.bubble.b c;
    private BubbleStyle.ArrowDirection d;
    private BubbleStyle.ArrowDirection f;
    private BubbleStyle.ArrowPosPolicy g;
    private WeakReference<View> h;
    private int i;
    private float j;
    private float k;
    private float l;
    private float m;
    private float n;
    private float o;
    private float p;
    private int q;
    private int r;
    private int s;
    private int t;
    private int u;
    private int v;
    private float w;
    private float x;
    private boolean y;
    private boolean z;

    class a implements View.OnLayoutChangeListener {
        final /* synthetic */ f a;

        a(f r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
            this.a.A();
        }
    }

    class b implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ int b;
        final /* synthetic */ int c;
        final /* synthetic */ int d;
        final /* synthetic */ f f;

        b(f r1, int r2, int r3, int r4, int r5) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // java.lang.Runnable
        public void run() {
            f.c(this.f).x6(this.a, this.b, this.c, this.d);
        }
    }

    static /* synthetic */ class c {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[BubbleStyle.ArrowDirection.values().length];
            a = r0;
            r0[BubbleStyle.ArrowDirection.Left.ordinal()] = 1;     // Catch: NoSuchFieldError -> L10
        L16:
            a[BubbleStyle.ArrowDirection.Up.ordinal()] = 2;     // Catch: NoSuchFieldError -> L11
        L20:
            a[BubbleStyle.ArrowDirection.Right.ordinal()] = 3;     // Catch: NoSuchFieldError -> L12
        L26:
            a[BubbleStyle.ArrowDirection.Down.ordinal()] = 4;     // Catch: NoSuchFieldError -> L13
        L18:
            a[BubbleStyle.ArrowDirection.Auto.ordinal()] = 5;     // Catch: NoSuchFieldError -> L14
        L22:
            a[BubbleStyle.ArrowDirection.None.ordinal()] = 6;     // Catch: NoSuchFieldError -> L15
            return;
        }
    }

    f() {
        this.c = new com.yy.weight.bubble.b();
        this.d = BubbleStyle.ArrowDirection.Auto;
        this.f = BubbleStyle.ArrowDirection.None;
        this.g = BubbleStyle.ArrowPosPolicy.TargetCenter;
        this.h = null;
        this.i = 0;
        this.j = w0.d(6.0f);
        this.k = w0.d(10.0f);
        this.l = 0.0f;
        this.m = 0.0f;
        this.n = 0.0f;
        this.o = 0.0f;
        this.p = 0.0f;
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.t = 0;
        this.u = -872415232;
        this.v = -1;
        this.w = 0.0f;
        this.x = 0.0f;
        this.y = false;
        this.z = false;
        this.A = -1.0f;
        this.B = 1720223880;
        this.C = new a(this);
        this.D = new int[2];
        this.E = new Rect();
        this.F = new Rect();
    }

    private void D(final View r3) {
        WeakReference<View> r0 = this.h;
        if (r0 == null) goto L9;
        final View r1 = r0.get();
        if (r1 != r3) goto L7;
        return;
    L7:
        if (r1 == null) goto L9;
        u.W(new d(this, r1));
    L9:
        if (r3 == null) goto L11;
        WeakReference<View> r2 = new WeakReference(r3);
    L12:
        this.h = r2;
        if (r3 == null) goto L16;
        r3.post(new e(this, r3));
        return;
    L16:
        return;
    L11:
        r2 = null;
        goto L12
    }

    public static /* synthetic */ void a(f r0, View r1) {
        r0.y(r1);
    }

    public static /* synthetic */ void b(f r0, View r1) {
        r0.z(r1);
    }

    static /* bridge */ /* synthetic */ com.yy.weight.bubble.a c(f r0) {
        return r0.b;
    }

    private View d(int r4) {
        if (r4 != 0) goto L5;
        return null;
    L5:
        View r1 = this.a;
    L7:
        if ((r1.getParent() instanceof View) == false) goto L11;
        r1 = (View) r1.getParent();
        View r2 = r1.findViewById(r4);
        if (r2 == null) goto L7;
        return r2;
    L11:
        return null;
    }

    private static BubbleStyle.ArrowDirection k(Rect r4, Rect r5) {
        if (r4.intersects(r5.left, r5.top, r5.right, r5.bottom) == true) goto L23;
        Point r0 = new Point(r4.centerX() - r5.centerX(), r4.centerY() - r5.centerY());
        if (Math.abs(r0.x) >= ((r4.width() / 2) + (r5.width() / 2))) goto L14;
        int r6 = r0.y;
        if (r6 < 0) goto L9;
        if (r6 <= 0) goto L23;
        return BubbleStyle.ArrowDirection.Up;
    L9:
        return BubbleStyle.ArrowDirection.Down;
    L14:
        if (Math.abs(r0.y) >= ((r4.height() / 2) + (r5.height() / 2))) goto L23;
        int r7 = r0.x;
        if (r7 < 0) goto L18;
        if (r7 <= 0) goto L23;
        return BubbleStyle.ArrowDirection.Left;
    L18:
        return BubbleStyle.ArrowDirection.Right;
    L23:
        return BubbleStyle.ArrowDirection.None;
    }

    private /* synthetic */ void y(View r2) {
        r2.removeOnLayoutChangeListener(this.C);
    }

    private /* synthetic */ void z(View r2) {
        r2.addOnLayoutChangeListener(this.C);
    }

    public void A() {
        K(this.a.getWidth(), this.a.getHeight(), true);
    }

    public void B(float r1) {
        this.j = r1;
    }

    public void C(int r1) {
        this.i = r1;
        D(null);
    }

    public void E(float r1) {
        this.k = r1;
    }

    public void F(int r1) {
        this.v = r1;
    }

    public void G(float r1) {
        this.w = r1;
    }

    public void H(float r1, float r2, float r3, float r4) {
        this.m = r1;
        this.n = r2;
        this.p = r3;
        this.o = r4;
    }

    public void I(float r1) {
        this.x = r1;
    }

    public void J(boolean r1) {
        this.z = r1;
    }

    void K(int r9, int r10, boolean r11) {
        if (this.z == false) goto L5;
        return;
    L5:
        View r0 = i();
        if (r0 != null) goto L10;
        int r1 = this.i;
        if (r1 == 0) goto L10;
        r0 = d(r1);
        D(r0);
    L10:
        this.f = this.d;
        int r2 = 0;
        if (r0 == null) goto L16;
        r0.getLocationOnScreen(this.D);
        Rect r3 = this.E;
        int[] r4 = this.D;
        int r5 = r4[0];
        r3.set(r5, r4[1], r0.getWidth() + r5, this.D[1] + r0.getHeight());
        this.a.getLocationOnScreen(this.D);
        Rect r6 = this.F;
        int[] r7 = this.D;
        int r8 = r7[0];
        int r12 = r7[1];
        r6.set(r8, r12, r8 + r9, r12 + r10);
        if (this.f != BubbleStyle.ArrowDirection.Auto) goto L15;
        this.f = k(this.F, this.E);
    L15:
        r2 = this.E.centerX() - this.F.centerX();
        int r13 = this.E.centerY() - this.F.centerY();
    L17:
        setPadding(this.a.getPaddingLeft(), this.a.getPaddingTop(), this.a.getPaddingRight(), this.a.getPaddingBottom());
        if (r11 == false) goto L21;
        this.c.n(r9, r10);
        this.c.w(this.m, this.n, this.p, this.o);
        this.c.x(this.u);
        this.c.v(this.w);
        this.c.y(this.x);
        this.c.u(this.v);
        this.c.o(this.f);
        this.c.r(this.g);
        this.c.s(r2, r13);
        this.c.q(this.l);
        this.c.p(this.j);
        this.c.t(this.k);
        this.c.B(this.A);
        this.c.A(this.B);
        this.c.H();
        this.a.setBackground(this.c);
        return;
    L21:
        return;
    L16:
        r13 = 0;
        goto L17
    }

    public BubbleStyle.ArrowDirection e() {
        return this.d;
    }

    public float f() {
        return this.j;
    }

    public float g() {
        return this.l;
    }

    public BubbleStyle.ArrowPosPolicy h() {
        return this.g;
    }

    public View i() {
        WeakReference<View> r0 = this.h;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.get();
    }

    public float j() {
        return this.k;
    }

    public int l() {
        return this.v;
    }

    public float m() {
        return this.w;
    }

    public float n() {
        return this.o;
    }

    public float o() {
        return this.p;
    }

    public float p() {
        return this.m;
    }

    public float q() {
        return this.n;
    }

    public int r() {
        return this.u;
    }

    public float s() {
        return this.x;
    }

    @Override // com.yy.weight.bubble.BubbleStyle
    public void setArrowDirection(BubbleStyle.ArrowDirection r1) {
        this.d = r1;
    }

    @Override // com.yy.weight.bubble.BubbleStyle
    public void setArrowPosDelta(float r1) {
        this.l = r1;
    }

    @Override // com.yy.weight.bubble.BubbleStyle
    public void setArrowPosPolicy(BubbleStyle.ArrowPosPolicy r1) {
        this.g = r1;
    }

    @Override // com.yy.weight.bubble.BubbleStyle
    public void setArrowTo(View r2) {
        if (r2 == null) goto L4;
        int r0 = r2.getId();
    L5:
        this.i = r0;
        D(r2);
        return;
    L4:
        r0 = 0;
        goto L5
    }

    @Override // com.yy.weight.bubble.BubbleStyle
    public void setCornerRadius(float r1) {
        H(r1, r1, r1, r1);
    }

    @Override // com.yy.weight.bubble.BubbleStyle
    public void setFillColor(int r1) {
        this.u = r1;
    }

    @Override // com.yy.weight.bubble.BubbleStyle
    public void setPadding(int r8, int r9, int r10, int r11) {
        if (this.b != null) goto L5;
        return;
    L5:
        this.t = 0;
        this.s = 0;
        this.r = 0;
        this.q = 0;
        int r0 = c.a[this.f.ordinal()];
        if (r0 != 1) goto L8;
        this.q = (int) (this.q + this.j);
    L18:
        int r3 = r8 + this.q;
        int r4 = r9 + this.r;
        int r5 = r10 + this.s;
        int r6 = r11 + this.t;
        if (r3 == this.b.getSuperPaddingLeft()) goto L21;
    L26:
        this.a.post(new b(this, r3, r4, r5, r6));
        return;
    L21:
        if (r4 != this.b.getSuperPaddingTop()) goto L26;
        if (r5 != this.b.getSuperPaddingRight()) goto L26;
        if (r6 != this.b.getSuperPaddingBottom()) goto L26;
        return;
    L8:
        if (r0 != 2) goto L10;
        this.r = (int) (this.r + this.j);
        goto L18
    L10:
        if (r0 != 3) goto L12;
        this.s = (int) (this.s + this.j);
        goto L18
    L12:
        if (r0 != 4) goto L18;
        this.t = (int) (this.t + this.j);
        goto L18
    }

    public int t() {
        return this.b.getSuperPaddingBottom() - this.t;
    }

    public int u() {
        return this.b.getSuperPaddingLeft() - this.q;
    }

    public int v() {
        return this.b.getSuperPaddingRight() - this.s;
    }

    public int w() {
        return this.b.getSuperPaddingTop() - this.r;
    }

    /* JADX WARN: Multi-variable type inference failed */
    void x(View r4, Context r5, AttributeSet r6) {
        this.a = r4;
        this.b = (com.yy.weight.bubble.a) r4;
        if (r6 == null) goto L6;
        TypedArray r7 = r5.obtainStyledAttributes(r6, new int[]{R.attr.bb_arrowDirection, R.attr.bb_arrowHeight, R.attr.bb_arrowPosDelta, R.attr.bb_arrowPosPolicy, R.attr.bb_arrowTo, R.attr.bb_arrowWidth, R.attr.bb_borderColor, R.attr.bb_borderWidth, R.attr.bb_cornerBottomLeftRadius, R.attr.bb_cornerBottomRightRadius, R.attr.bb_cornerRadius, R.attr.bb_cornerTopLeftRadius, R.attr.bb_cornerTopRightRadius, R.attr.bb_fillColor, R.attr.bb_fillPadding, R.attr.bb_isRoomListTag, R.attr.bb_shadowColor, R.attr.bb_shadowRadius});
        this.d = BubbleStyle.ArrowDirection.valueOf(r7.getInt(0, BubbleStyle.ArrowDirection.Auto.getValue()));
        this.j = r7.getDimension(1, this.j);
        this.k = r7.getDimension(5, this.k);
        this.g = BubbleStyle.ArrowPosPolicy.valueOf(r7.getInt(3, BubbleStyle.ArrowPosPolicy.TargetCenter.getValue()));
        this.l = r7.getDimension(2, 0.0f);
        this.i = r7.getResourceId(4, 0);
        float r8 = r7.getDimension(10, w0.d(4.0f));
        this.p = r8;
        this.o = r8;
        this.n = r8;
        this.m = r8;
        float r9 = r7.getDimension(11, r8);
        this.m = r9;
        this.n = r7.getDimension(12, r9);
        this.o = r7.getDimension(8, this.m);
        this.p = r7.getDimension(9, this.m);
        this.u = r7.getColor(13, -872415232);
        this.x = r7.getDimension(14, 0.0f);
        this.v = r7.getColor(6, -1);
        this.w = r7.getDimension(7, 0.0f);
        this.y = r7.getBoolean(15, false);
        this.A = r7.getDimension(17, this.A);
        this.B = r7.getColor(16, this.B);
        this.c.z(this.y);
        r7.recycle();
    L6:
        if (this.A <= 0.0f) goto L8;
        this.a.setLayerType(1, null);
    L8:
        K(this.a.getWidth(), this.a.getHeight(), false);
    }
}
