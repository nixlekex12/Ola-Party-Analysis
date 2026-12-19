package com.yy.weight;

import android.animation.Animator;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Checkable;
import com.live.party.R;
import com.yy.base.ani.h;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes10.dex */
public class SwitchButton extends YYView implements Checkable {
    private static int h0;
    private static int i0;
    private int A;
    private int B;
    private float C;
    private float D;
    private float E;
    private float F;
    private float G;
    private float H;
    private Paint I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private Paint f1017J;
    private e K;
    private e L;
    private e M;
    private RectF N;
    private int O;
    private ValueAnimator P;
    private final ArgbEvaluator Q;
    private boolean R;
    private boolean S;
    private boolean T;
    private boolean U;
    private boolean V;
    private boolean W;
    private boolean a0;
    private d b0;
    private long c0;
    private Runnable d0;
    private ValueAnimator.AnimatorUpdateListener e0;
    private long f;
    private boolean f0;
    private int g;
    private Animator.AnimatorListener g0;
    private int h;
    private int i;
    private float j;
    private float k;
    private float l;
    private float m;
    private float n;
    private float o;
    private float p;
    private float q;
    private float r;
    private float s;
    private int t;
    private int u;
    private int v;
    private int w;
    private int x;
    private int y;
    private float z;

    class a implements Runnable {
        final /* synthetic */ SwitchButton a;

        a(SwitchButton r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SwitchButton.r(this.a) == true) goto L6;
            SwitchButton.s(this.a);
            return;
        }
    }

    class b implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ SwitchButton a;

        b(SwitchButton r1) {
            this.a = r1;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator r6) {
            float r7 = ((Float) r6.getAnimatedValue()).floatValue();
            int r0 = SwitchButton.c(this.a);
            if (r0 != 1) goto L5;
            e r1 = SwitchButton.n(this.a);
            r1.c = ((Integer) SwitchButton.d(this.a).evaluate(r7, Integer.valueOf(SwitchButton.e(this.a).c), Integer.valueOf(SwitchButton.b(this.a).c))).intValue();
            e r2 = SwitchButton.n(this.a);
            r2.d = SwitchButton.e(this.a).d + ((SwitchButton.b(this.a).d - SwitchButton.e(this.a).d) * r7);
            if (SwitchButton.c(this.a) == 1) goto L11;
            e r3 = SwitchButton.n(this.a);
            r3.a = SwitchButton.e(this.a).a + ((SwitchButton.b(this.a).a - SwitchButton.e(this.a).a) * r7);
        L11:
            e r4 = SwitchButton.n(this.a);
            r4.b = ((Integer) SwitchButton.d(this.a).evaluate(r7, Integer.valueOf(SwitchButton.e(this.a).b), Integer.valueOf(SwitchButton.b(this.a).b))).intValue();
        L12:
            this.a.postInvalidate();
            return;
        L5:
            if (r0 != 5) goto L12;
            e r5 = SwitchButton.n(this.a);
            r5.a = SwitchButton.e(this.a).a + ((SwitchButton.b(this.a).a - SwitchButton.e(this.a).a) * r7);
            float r8 = (SwitchButton.n(this.a).a - SwitchButton.g(this.a)) / (SwitchButton.f(this.a) - SwitchButton.g(this.a));
            e r9 = SwitchButton.n(this.a);
            r9.b = ((Integer) SwitchButton.d(this.a).evaluate(r8, Integer.valueOf(SwitchButton.l(this.a)), Integer.valueOf(SwitchButton.i(this.a)))).intValue();
            e r10 = SwitchButton.n(this.a);
            r10.d = SwitchButton.m(this.a) * r8;
            e r11 = SwitchButton.n(this.a);
            r11.c = ((Integer) SwitchButton.d(this.a).evaluate(r8, 0, Integer.valueOf(SwitchButton.h(this.a)))).intValue();
            goto L12
        }
    }

    class c implements Animator.AnimatorListener {
        final /* synthetic */ SwitchButton a;

        c(SwitchButton r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r4) {
            int r5 = SwitchButton.c(this.a);
            if (r5 != 1) goto L5;
            SwitchButton.o(this.a, 2);
            SwitchButton.n(this.a).c = 0;
            e r6 = SwitchButton.n(this.a);
            r6.d = SwitchButton.m(this.a);
        L15:
            this.a.postInvalidate();
            return;
        L5:
            if (r5 != 3) goto L7;
            SwitchButton.o(this.a, 0);
            goto L15
        L7:
            if (r5 != 4) goto L9;
        L12:
            SwitchButton.o(this.a, 0);
            this.a.postInvalidate();
            SwitchButton r7 = this.a;
            SwitchButton.q(r7, SwitchButton.j(r7));
            return;
        L9:
            if (r5 != 5) goto L18;
            SwitchButton r8 = this.a;
            SwitchButton.p(r8, true ^ SwitchButton.k(r8));
            goto L12
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator r1) {
        }
    }

    public interface d {
        void a(SwitchButton r1, boolean r2, boolean r3);
    }

    private static class e {
        float a;
        int b;
        int c;
        float d;

        e() {
        }

        static /* bridge */ /* synthetic */ void a(e r0, e r1) {
            r0.b(r1);
        }

        private void b(e r2) {
            this.a = r2.a;
            this.b = r2.b;
            this.c = r2.c;
            this.d = r2.d;
        }
    }

    static {
        h0 = v(58.0f);
        i0 = v(36.0f);
        if (com.yy.base.g.m.equals("com.party.infun") == false) goto L6;
        h0 = v(50.0f);
        i0 = v(30.0f);
        return;
    }

    public SwitchButton(Context r3) {
        super(r3);
        this.N = new RectF();
        this.O = 0;
        this.Q = new ArgbEvaluator();
        this.V = false;
        this.W = false;
        this.a0 = false;
        this.d0 = new a(this);
        this.e0 = new b(this);
        this.g0 = new c(this);
        D(r3, null);
    }

    public SwitchButton(Context r3, AttributeSet r4) {
        super(r3, r4);
        this.N = new RectF();
        this.O = 0;
        this.Q = new ArgbEvaluator();
        this.V = false;
        this.W = false;
        this.a0 = false;
        this.d0 = new a(this);
        this.e0 = new b(this);
        this.g0 = new c(this);
        D(r3, r4);
    }

    public SwitchButton(Context r2, AttributeSet r3, int r4) {
        super(r2, r3, r4);
        this.N = new RectF();
        this.O = 0;
        this.Q = new ArgbEvaluator();
        this.V = false;
        this.W = false;
        this.a0 = false;
        this.d0 = new a(this);
        this.e0 = new b(this);
        this.g0 = new c(this);
        D(r2, r3);
    }

    private void A(Canvas r9, float r10, float r11, float r12, float r13, float r14, Paint r15) {
        r9.drawRoundRect(r10, r11, r12, r13, r14, r14, r15);
    }

    private void B(Canvas r9) {
        C(r9, this.A, this.B, this.p - this.C, this.s, this.D, this.f1017J);
    }

    private void D(Context r9, AttributeSet r10) {
        if (r10 == null) goto L5;
        TypedArray r11 = r9.obtainStyledAttributes(r10, new int[]{R.attr.sb_background, R.attr.sb_border_width, R.attr.sb_button_color, R.attr.sb_checked, R.attr.sb_checked_color, R.attr.sb_checkline_color, R.attr.sb_checkline_width, R.attr.sb_effect_duration, R.attr.sb_enable_effect, R.attr.sb_shadow_color, R.attr.sb_shadow_effect, R.attr.sb_shadow_offset, R.attr.sb_shadow_radius, R.attr.sb_show_indicator, R.attr.sb_uncheck_color, R.attr.sb_uncheckcircle_color, R.attr.sb_uncheckcircle_radius, R.attr.sb_uncheckcircle_width});
    L6:
        this.T = I(r11, 10, true);
        this.A = J(r11, 15, -5592406);
        this.B = M(r11, 17, v(1.5f));
        this.C = u(10.0f);
        this.D = L(r11, 16, u(4.0f));
        this.E = u(4.0f);
        this.F = u(4.0f);
        this.g = M(r11, 12, v(2.5f));
        this.h = M(r11, 11, v(1.5f));
        this.i = J(r11, 9, 855638016);
        this.u = J(r11, 14, -2236963);
        this.v = J(r11, 4, -11414681);
        this.w = M(r11, 1, v(1.0f));
        this.x = J(r11, 5, -1);
        this.y = M(r11, 6, v(1.0f));
        this.z = u(6.0f);
        int r2 = J(r11, 2, -1);
        int r4 = K(r11, 7, 300);
        this.R = I(r11, 3, false);
        this.U = I(r11, 13, true);
        this.t = J(r11, 0, -1);
        this.S = I(r11, 8, true);
        if (r11 == null) goto L9;
        r11.recycle();
    L9:
        this.f1017J = new Paint(1);
        Paint r12 = new Paint(1);
        this.I = r12;
        r12.setColor(r2);
        if (this.T == false) goto L12;
        this.I.setShadowLayer(this.g, 0.0f, this.h, this.i);
    L12:
        this.K = new e();
        this.L = new e();
        this.M = new e();
        ValueAnimator r13 = h.ofFloat(new float[]{0.0f, 1.0f});
        this.P = r13;
        r13.setDuration(r4);
        this.P.setRepeatCount(0);
        this.P.addUpdateListener(this.e0);
        this.P.addListener(this.g0);
        com.yy.base.ani.a.c(this.P, this, "SwitchButton");
        super.setClickable(true);
        setPadding(0, 0, 0, 0);
        setLayerType(1, null);
        return;
    L5:
        r11 = null;
        goto L6
    }

    private boolean E() {
        if (this.O != 2) goto L5;
        return true;
    L5:
        return false;
    }

    private boolean F() {
        long r0 = System.currentTimeMillis();
        if ((r0 - this.f) >= 500) goto L5;
        boolean r2 = true;
    L6:
        this.f = r0;
        return r2;
    L5:
        r2 = false;
        goto L6
    }

    private boolean G() {
        if (this.O == 0) goto L5;
        return true;
    L5:
        return false;
    }

    private boolean H() {
        int r0 = this.O;
        if (r0 != 1) goto L5;
        return true;
    L5:
        if (r0 == 3) goto L10;
        return false;
    L10:
        return true;
    }

    private static boolean I(TypedArray r0, int r1, boolean r2) {
        if (r0 != null) goto L5;
        return r2;
    L5:
        return r0.getBoolean(r1, r2);
    }

    private static int J(TypedArray r0, int r1, int r2) {
        if (r0 != null) goto L5;
        return r2;
    L5:
        return r0.getColor(r1, r2);
    }

    private static int K(TypedArray r0, int r1, int r2) {
        if (r0 != null) goto L5;
        return r2;
    L5:
        return r0.getInt(r1, r2);
    }

    private static float L(TypedArray r0, int r1, float r2) {
        if (r0 != null) goto L5;
        return r2;
    L5:
        return r0.getDimension(r1, r2);
    }

    private static int M(TypedArray r0, int r1, int r2) {
        if (r0 != null) goto L5;
        return r2;
    L5:
        return r0.getDimensionPixelOffset(r1, r2);
    }

    private void N() {
        if (E() == true) goto L7;
        if (H() == true) goto L7;
        return;
    L7:
        if (this.P.isRunning() == false) goto L9;
        this.P.cancel();
    L9:
        this.O = 3;
        e.a(this.L, this.K);
        if (isChecked() == false) goto L12;
        setCheckedViewState(this.M);
    L13:
        this.P.start();
        return;
    L12:
        setUncheckViewState(this.M);
        goto L13
    }

    private void O() {
        if (G() == false) goto L6;
        return;
    L6:
        if (this.V == true) goto L9;
        return;
    L9:
        if (this.P.isRunning() == false) goto L11;
        this.P.cancel();
    L11:
        this.O = 1;
        e.a(this.L, this.K);
        e.a(this.M, this.K);
        if (isChecked() == false) goto L14;
        e r0 = this.M;
        int r1 = this.v;
        r0.b = r1;
        r0.a = this.H;
        r0.c = r1;
    L15:
        this.P.start();
        return;
    L14:
        e r2 = this.M;
        r2.b = this.u;
        r2.a = this.G;
        r2.d = this.j;
        goto L15
    }

    private void P() {
        if (this.P.isRunning() == false) goto L5;
        this.P.cancel();
    L5:
        this.O = 4;
        e.a(this.L, this.K);
        if (isChecked() == false) goto L8;
        setCheckedViewState(this.M);
    L9:
        this.P.start();
        return;
    L8:
        setUncheckViewState(this.M);
        goto L9
    }

    private void R(boolean r2, boolean r3, boolean r4) {
        if (isEnabled() == true) goto L6;
        return;
    L6:
        if (this.a0 == true) goto L35;
        if (this.W == true) goto L14;
        this.R = !this.R;
        if (r3 == false) goto L36;
        t(r4);
        return;
    L36:
        return;
    L14:
        if (this.P.isRunning() == false) goto L16;
        this.P.cancel();
    L16:
        this.f0 = r4;
        if (this.S == false) goto L26;
        if (r2 == false) goto L26;
        this.O = 5;
        e.a(this.L, this.K);
        if (isChecked() == false) goto L23;
        setUncheckViewState(this.M);
    L24:
        this.P.start();
        return;
    L23:
        setCheckedViewState(this.M);
    L26:
        this.R = !this.R;
        if (isChecked() == false) goto L29;
        setCheckedViewState(this.K);
    L30:
        postInvalidate();
        if (r3 == false) goto L37;
        t(r4);
        return;
    L37:
        return;
    L29:
        setUncheckViewState(this.K);
        goto L30
    L35:
        throw new RuntimeException("should NOT switch the state in method: [onCheckedChanged]!");
    }

    static /* bridge */ /* synthetic */ e b(SwitchButton r0) {
        return r0.M;
    }

    static /* bridge */ /* synthetic */ int c(SwitchButton r0) {
        return r0.O;
    }

    static /* bridge */ /* synthetic */ ArgbEvaluator d(SwitchButton r0) {
        return r0.Q;
    }

    static /* bridge */ /* synthetic */ e e(SwitchButton r0) {
        return r0.L;
    }

    static /* bridge */ /* synthetic */ float f(SwitchButton r0) {
        return r0.H;
    }

    static /* bridge */ /* synthetic */ float g(SwitchButton r0) {
        return r0.G;
    }

    static /* bridge */ /* synthetic */ int h(SwitchButton r0) {
        return r0.x;
    }

    static /* bridge */ /* synthetic */ int i(SwitchButton r0) {
        return r0.v;
    }

    static /* bridge */ /* synthetic */ boolean j(SwitchButton r0) {
        return r0.f0;
    }

    static /* bridge */ /* synthetic */ boolean k(SwitchButton r0) {
        return r0.R;
    }

    static /* bridge */ /* synthetic */ int l(SwitchButton r0) {
        return r0.u;
    }

    static /* bridge */ /* synthetic */ float m(SwitchButton r0) {
        return r0.j;
    }

    static /* bridge */ /* synthetic */ e n(SwitchButton r0) {
        return r0.K;
    }

    static /* bridge */ /* synthetic */ void o(SwitchButton r0, int r1) {
        r0.O = r1;
    }

    static /* bridge */ /* synthetic */ void p(SwitchButton r0, boolean r1) {
        r0.R = r1;
    }

    static /* bridge */ /* synthetic */ void q(SwitchButton r0, boolean r1) {
        r0.t(r1);
    }

    static /* bridge */ /* synthetic */ boolean r(SwitchButton r0) {
        return r0.G();
    }

    static /* bridge */ /* synthetic */ void s(SwitchButton r0) {
        r0.O();
    }

    private void setCheckedViewState(e r2) {
        r2.d = this.j;
        r2.b = this.v;
        r2.c = this.x;
        r2.a = this.H;
    }

    private void setUncheckViewState(e r2) {
        r2.d = 0.0f;
        r2.b = this.u;
        r2.c = 0;
        r2.a = this.G;
    }

    private void t(boolean r3) {
        d r0 = this.b0;
        if (r0 == null) goto L5;
        this.a0 = true;
        r0.a(this, isChecked(), r3);
    L5:
        this.a0 = false;
    }

    private static float u(float r2) {
        return TypedValue.applyDimension(1, r2, Resources.getSystem().getDisplayMetrics());
    }

    private static int v(float r0) {
        return (int) u(r0);
    }

    private void w(Canvas r10, float r11, float r12, float r13, float r14, float r15, float r16, Paint r17) {
        r10.drawArc(r11, r12, r13, r14, r15, r16, true, r17);
    }

    private void x(Canvas r3, float r4, float r5) {
        r3.drawCircle(r4, r5, this.k, this.I);
        this.f1017J.setStyle(Paint.Style.STROKE);
        this.f1017J.setStrokeWidth(1.0f);
        this.f1017J.setColor(-2236963);
        r3.drawCircle(r4, r5, this.k, this.f1017J);
    }

    protected void C(Canvas r2, int r3, float r4, float r5, float r6, float r7, Paint r8) {
        r8.setStyle(Paint.Style.STROKE);
        r8.setColor(r3);
        r8.setStrokeWidth(r4);
        r2.drawCircle(r5, r6, r7, r8);
    }

    public void Q(boolean r3) {
        R(r3, true, false);
    }

    @Override // com.yy.base.memoryrecycle.views.YYView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.R;
    }

    @Override // android.view.View
    protected void onDraw(Canvas r14) {
        super.onDraw(r14);
        this.f1017J.setStrokeWidth(this.w);
        this.f1017J.setStyle(Paint.Style.FILL);
        this.f1017J.setColor(this.t);
        A(r14, this.n, this.o, this.p, this.q, this.j, this.f1017J);
        this.f1017J.setStyle(Paint.Style.STROKE);
        this.f1017J.setColor(this.u);
        A(r14, this.n, this.o, this.p, this.q, this.j, this.f1017J);
        if (this.U == false) goto L5;
        B(r14);
    L5:
        float r0 = this.K.d * 0.5f;
        this.f1017J.setStyle(Paint.Style.STROKE);
        this.f1017J.setColor(this.K.b);
        this.f1017J.setStrokeWidth(this.w + (r0 * 2.0f));
        A(r14, this.n + r0, this.o + r0, this.p - r0, this.q - r0, this.j, this.f1017J);
        this.f1017J.setStyle(Paint.Style.FILL);
        this.f1017J.setStrokeWidth(1.0f);
        float r6 = this.n;
        float r7 = this.o;
        float r1 = this.j;
        w(r14, r6, r7, r6 + (r1 * 2.0f), r7 + (r1 * 2.0f), 90.0f, 180.0f, this.f1017J);
        float r2 = this.n;
        float r3 = this.j;
        float r8 = this.o;
        r14.drawRect(r2 + r3, r8, this.K.a, r8 + (r3 * 2.0f), this.f1017J);
        if (this.U == false) goto L8;
        y(r14);
    L8:
        x(r14, this.K.a, this.s);
    }

    @Override // android.view.View
    protected void onMeasure(int r5, int r6) {
        int r0 = View.MeasureSpec.getMode(r5);
        int r1 = View.MeasureSpec.getMode(r6);
        if (r0 == 0) goto L5;
        if (r0 == Integer.MIN_VALUE) goto L5;
    L6:
        if (r1 == 0) goto L8;
        if (r1 == Integer.MIN_VALUE) goto L8;
    L9:
        super.onMeasure(r5, r6);
        return;
    L8:
        r6 = View.MeasureSpec.makeMeasureSpec(i0, 1073741824);
    L5:
        r5 = View.MeasureSpec.makeMeasureSpec(h0, 1073741824);
        goto L6
    }

    @Override // android.view.View
    protected void onSizeChanged(int r3, int r4, int r5, int r6) {
        super.onSizeChanged(r3, r4, r5, r6);
        float r7 = Math.max(this.g + this.h, this.w);
        float r8 = r4 - r7;
        float r9 = r8 - r7;
        this.l = r9;
        float r10 = r3 - r7;
        this.m = r10 - r7;
        float r11 = r9 * 0.5f;
        this.j = r11;
        this.k = r11 - this.w;
        this.n = r7;
        this.o = r7;
        this.p = r10;
        this.q = r8;
        this.r = (r7 + r10) * 0.5f;
        this.s = (r8 + r7) * 0.5f;
        this.G = r7 + r11;
        this.H = r10 - r11;
        if (isChecked() == false) goto L5;
        setCheckedViewState(this.K);
    L6:
        this.W = true;
        postInvalidate();
        return;
    L5:
        setUncheckViewState(this.K);
        goto L6
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent r10) {
        boolean r1 = false;
        if (isEnabled() == true) goto L5;
        return false;
    L5:
        int r0 = r10.getActionMasked();
        if (r0 != 0) goto L8;
        this.V = true;
        this.c0 = System.currentTimeMillis();
        removeCallbacks(this.d0);
        postDelayed(this.d0, 100);
    L43:
        return true;
    L8:
        if (r0 != 1) goto L10;
        this.V = false;
        removeCallbacks(this.d0);
        if ((System.currentTimeMillis() - this.c0) > 300) goto L31;
        if (F() == true) goto L43;
        R(true, true, true);
        goto L43
    L31:
        if (E() == false) goto L40;
        if (Math.max(0.0f, Math.min(1.0f, r10.getX() / getWidth())) <= 0.5f) goto L36;
        r1 = true;
    L36:
        if (r1 == isChecked()) goto L18;
        this.R = r1;
        P();
    L18:
        N();
        goto L43
    L40:
        if (H() == false) goto L43;
    L10:
        if (r0 != 2) goto L12;
        float r11 = r10.getX();
        if (H() == false) goto L23;
        float r12 = Math.max(0.0f, Math.min(1.0f, r11 / getWidth()));
        e r2 = this.K;
        float r3 = this.G;
        r2.a = r3 + ((this.H - r3) * r12);
        goto L43
    L23:
        if (E() == false) goto L43;
        float r13 = Math.max(0.0f, Math.min(1.0f, r11 / getWidth()));
        e r4 = this.K;
        float r5 = this.G;
        r4.a = r5 + ((this.H - r5) * r13);
        r4.b = ((Integer) this.Q.evaluate(r13, Integer.valueOf(this.u), Integer.valueOf(this.v))).intValue();
        postInvalidate();
        goto L43
    L12:
        if (r0 != 3) goto L43;
        this.V = false;
        removeCallbacks(this.d0);
        if (H() == true) goto L18;
        if (E() == false) goto L43;
        goto L18
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean r2) {
        if (r2 != isChecked()) goto L6;
        postInvalidate();
        return;
    L6:
        R(this.S, false, false);
    }

    public void setEnableEffect(boolean r1) {
        this.S = r1;
    }

    public void setOnCheckedChangeListener(d r1) {
        this.b0 = r1;
    }

    @Override // android.view.View
    public final void setOnClickListener(View.OnClickListener r1) {
    }

    @Override // android.view.View
    public final void setOnLongClickListener(View.OnLongClickListener r1) {
    }

    @Override // android.view.View
    public final void setPadding(int r1, int r2, int r3, int r4) {
        super.setPadding(0, 0, 0, 0);
    }

    public void setShadowEffect(boolean r5) {
        if (this.T != r5) goto L5;
        return;
    L5:
        this.T = r5;
        if (r5 == false) goto L8;
        this.I.setShadowLayer(this.g, 0.0f, this.h, this.i);
        return;
    L8:
        this.I.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
    }

    @Override // android.widget.Checkable
    public void toggle() {
        Q(true);
    }

    protected void y(Canvas r11) {
        int r3 = this.K.c;
        float r4 = this.y;
        float r0 = this.n;
        float r1 = this.j;
        float r5 = (r0 + r1) - this.E;
        float r2 = this.s;
        float r6 = this.z;
        z(r11, r3, r4, r5, r2 - r6, (r0 + r1) - this.F, r2 + r6, this.f1017J);
    }

    protected void z(Canvas r7, int r8, float r9, float r10, float r11, float r12, float r13, Paint r14) {
        r14.setStyle(Paint.Style.STROKE);
        r14.setColor(r8);
        r14.setStrokeWidth(r9);
        r7.drawLine(r10, r11, r12, r13, r14);
    }
}
