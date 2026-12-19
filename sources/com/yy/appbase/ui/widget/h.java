package com.yy.appbase.ui.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.weight.bubble.BubbleStyle;
import com.yy.weight.bubble.BubbleTextView;
import java.util.Arrays;
import org.jetbrains.annotations.NotNull;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes5.dex */
public class h extends YYRelativeLayout implements View.OnClickListener {

    @NonNull
    private final String a;

    @IntRange
    private final long b;
    boolean c;

    @Nullable
    private final f d;
    private final d f;
    private final d g;
    private View h;
    private SVGAImageView i;
    private RectF j;
    private Paint k;
    private Path l;
    private Path m;

    @Nullable
    private String n;

    @Nullable
    private BubbleStyle o;
    private int p;
    private int q;

    @Nullable
    private g r;
    private int s;
    private float t;
    private float u;
    private int v;
    private View.OnAttachStateChangeListener w;
    private Runnable x;

    class a implements Runnable {
        final /* synthetic */ h a;

        a(h r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (h.U(this.a) == null) goto L5;
            h.U(this.a).d();
        L5:
            h.V(this.a);
        }
    }

    class b implements View.OnAttachStateChangeListener {
        final /* synthetic */ h a;

        b(h r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(b r0, View r1) {
            r0.b(r1);
        }

        private /* synthetic */ void b(View r2) {
            if (r2 == h.W(this.a)) goto L5;
            return;
        L5:
            if (h.W(this.a) != null) goto L7;
            return;
        L7:
            if (h.W(this.a).getParent() == null) goto L9;
            return;
        L9:
            if (this.a.getParent() != null) goto L11;
            return;
        L11:
            if (this.a.getVisibility() == 0) goto L13;
            return;
        L13:
            if (h.U(this.a) == null) goto L15;
            h.U(this.a).d();
        L15:
            h.V(this.a);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View r1) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(final View r4) {
            m.l("FingerGuideView", "startGuide onViewDetachedFromWindow v %s, mHighLightView %s", new Object[]{r4, h.W(this.a)});
            u.X(new i(this, r4), 2000);
        }
    }

    class c extends AnimatorListenerAdapter {
        final /* synthetic */ h a;

        c(h r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r2) {
            super.onAnimationEnd(r2);
            h.X(this.a).I();
            this.a.setVisibility(8);
            if ((this.a.getParent() instanceof ViewGroup) == false) goto L6;
            ((ViewGroup) this.a.getParent()).removeView(this.a);
        L6:
            if (h.U(this.a) == null) goto L9;
            h.U(this.a).b();
            return;
        }
    }

    public static class d {
        private int a;
        private int b;
        private int c;
        private int d;

        public d() {
        }

        static /* synthetic */ int a(d r0) {
            return r0.a;
        }

        static /* synthetic */ int b(d r0) {
            return r0.b;
        }

        static /* synthetic */ int c(d r0) {
            return r0.c;
        }

        static /* synthetic */ int d(d r0) {
            return r0.d;
        }

        static /* synthetic */ void e(d r0, int r1) {
            r0.j(r1);
        }

        private void j(int r1) {
            this.a = r1;
            this.b = r1;
            this.c = r1;
            this.d = r1;
        }

        public int f() {
            return this.d;
        }

        public int g() {
            return this.a;
        }

        public int h() {
            return this.c;
        }

        public int i() {
            return this.b;
        }

        public void k(int r1) {
            this.b = r1;
        }
    }

    public static final class e {

        @NonNull
        private String a;
        private long b;

        @Nullable
        private f c;

        @NonNull
        private final Context d;
        private d e;
        private d f;
        private boolean g;
        private String h;
        private int i;
        private BubbleStyle j;

        @ColorInt
        private int k;
        private d l;
        private int m;
        private g n;
        private int o;
        private float p;
        private float q;
        private int r;

        private e(@NotNull Context r3) {
            this.a = "home_game_guide_b.svga";
            this.b = 5000;
            this.k = Color.parseColor("#00CB68");
            this.m = 0;
            this.n = null;
            this.o = 0;
            this.p = 1.0f;
            this.q = 1.0f;
            this.r = 0;
            this.d = r3;
            this.e = new d();
            this.f = new d();
        }

        /* synthetic */ e(Context r1, a r2) {
            this(r1);
        }

        static /* synthetic */ int a(e r0) {
            return r0.i;
        }

        static /* synthetic */ BubbleStyle b(e r0) {
            return r0.j;
        }

        static /* synthetic */ int c(e r0) {
            return r0.m;
        }

        static /* synthetic */ g d(e r0) {
            return r0.n;
        }

        static /* synthetic */ int e(e r0) {
            return r0.o;
        }

        static /* synthetic */ float f(e r0) {
            return r0.p;
        }

        static /* synthetic */ float g(e r0) {
            return r0.q;
        }

        static /* synthetic */ int h(e r0) {
            return r0.r;
        }

        static /* synthetic */ int i(e r0) {
            return r0.k;
        }

        static /* synthetic */ d j(e r0) {
            return r0.l;
        }

        static /* synthetic */ d k(e r0) {
            return r0.f;
        }

        static /* synthetic */ d l(e r0) {
            return r0.e;
        }

        static /* synthetic */ String m(e r0) {
            return r0.a;
        }

        static /* synthetic */ long n(e r2) {
            return r2.b;
        }

        static /* synthetic */ boolean o(e r0) {
            return r0.g;
        }

        static /* synthetic */ f p(e r0) {
            return r0.c;
        }

        static /* synthetic */ String q(e r0) {
            return r0.h;
        }

        public e A(float r1) {
            this.q = r1;
            return this;
        }

        public e B(int r2) {
            this.e.k(r2);
            return this;
        }

        public e C(boolean r1) {
            this.g = r1;
            return this;
        }

        public e r(BubbleStyle r1) {
            this.j = r1;
            return this;
        }

        public h s() {
            return new h(this.d, this, null);
        }

        public e t(f r1) {
            this.c = r1;
            return this;
        }

        public e u(int r2) {
            d.e(this.f, r2);
            return this;
        }

        public e v(int r1) {
            this.m = r1;
            return this;
        }

        public e w(long r1) {
            this.b = r1;
            return this;
        }

        public e x(String r1) {
            this.a = r1;
            return this;
        }

        public e y(g r1) {
            this.n = r1;
            return this;
        }

        public e z(float r1) {
            this.p = r1;
            return this;
        }
    }

    public interface f {
        void a();

        void b();

        void c(View r1);

        void d();
    }

    public static class g {
        private int a;
        private int b;

        public g(int r1, int r2) {
            this.a = r1;
            this.b = r2;
        }

        static /* synthetic */ int a(g r0) {
            return r0.b;
        }

        static /* synthetic */ int b(g r0) {
            return r0.a;
        }
    }

    private h(Context r4, e r5) {
        super(r4);
        this.t = 1.0f;
        this.u = 1.0f;
        this.x = new a(this);
        createView(r4);
        this.g = e.k(r5);
        this.f = e.l(r5);
        this.a = e.m(r5);
        this.b = e.n(r5);
        this.c = e.o(r5);
        this.d = e.p(r5);
        this.n = e.q(r5);
        this.p = e.a(r5);
        this.o = e.b(r5);
        this.q = e.c(r5);
        this.r = e.d(r5);
        this.s = e.e(r5);
        this.t = e.f(r5);
        this.u = e.g(r5);
        this.v = e.h(r5);
        if (r.e(e.q(r5)) == true) goto L11;
        if (this.o != null) goto L11;
        BubbleTextView r6 = (BubbleTextView) findViewById(R.id.bubbleTextView);
        r6.setFillColor(e.i(r5));
        r6.setText(this.n);
        int r0 = this.p;
        if (r0 == 0) goto L9;
        r6.setTextColor(r0);
    L9:
        this.o = r6;
    L11:
        if ((this.o instanceof View) == true) goto L13;
        return;
    L13:
        if (e.j(r5) == null) goto L17;
        d r7 = e.j(r5);
        com.yy.weight.e.c((RelativeLayout.LayoutParams) ((View) this.o).getLayoutParams(), d.a(r7), d.b(r7), d.c(r7), d.d(r7));
        return;
    }

    /* synthetic */ h(Context r1, e r2, a r3) {
        this(r1, r2);
    }

    public static /* synthetic */ void S(h r0) {
        r0.d0();
    }

    public static /* synthetic */ void T(h r0, int r1, int r2) {
        r0.f0(r1, r2);
    }

    static /* synthetic */ f U(h r0) {
        return r0.d;
    }

    static /* synthetic */ void V(h r0) {
        r0.b0();
    }

    static /* synthetic */ View W(h r0) {
        return r0.h;
    }

    static /* synthetic */ SVGAImageView X(h r0) {
        return r0.i;
    }

    private RelativeLayout.LayoutParams Y(boolean r4, int r5, int r6) {
        RelativeLayout.LayoutParams r0 = (RelativeLayout.LayoutParams) this.i.getLayoutParams();
        if (r4 == false) goto L5;
        r0.topMargin = (((int) this.j.top) - getTop()) - w0.d(46.0f);
        r0.addRule(21);
        r0.rightMargin = w0.d(12.0f);
        r0.width = w0.d(120.0f);
        r0.height = w0.d(140.0f);
    L17:
        com.yy.base.env.l.F();
        return r0;
    L5:
        int r7 = (((int) this.j.top) - getTop()) + w0.d(24.0f);
        g r1 = this.r;
        int r2 = 0;
        if (r1 == null) goto L8;
        int r3 = g.a(r1);
    L9:
        r0.topMargin = r7 + r3;
        g r8 = this.r;
        if (r8 == null) goto L12;
        r2 = g.b(r8);
    L12:
        r0.setMarginStart(r2 + ((int) this.j.left));
        int r9 = this.v;
        if (r9 == 0) goto L15;
        float r10 = this.u;
        r0.width = (int) (r9 * r10);
        float r11 = r9 * r10;
    L16:
        r0.height = (int) r11;
        this.i.setRotation(this.s);
        goto L17
    L15:
        float r12 = r5;
        float r13 = this.u;
        r0.width = (int) (r12 * r13);
        r11 = r6 * r13;
        goto L16
    L8:
        r3 = 0;
        goto L9
    }

    private void b0() {
        m.l("FingerGuideView", "hideGuide", new Object[0]);
        View r0 = this.h;
        if (r0 == null) goto L7;
        View.OnAttachStateChangeListener r1 = this.w;
        if (r1 == null) goto L7;
        r0.removeOnAttachStateChangeListener(r1);
        this.w = null;
    L7:
        ObjectAnimator r2 = com.yy.base.ani.g.b(this, "alpha", new float[]{1.0f, 0.0f});
        r2.setDuration(200);
        r2.start();
        r2.addListener(new c(this));
    }

    private boolean c0(View r5) {
        Rect r1 = new Rect();     // Catch: Exception -> L11
        if (r5.getGlobalVisibleRect(r1) == true) goto L6;
    L13:
        return false;
    L6:
        if (r1.width() < r5.getMeasuredWidth()) goto L9;
        if (r1.height() < r5.getMeasuredHeight()) goto L9;
        return false;
    L9:
        return true;
    L11:
        e = move-exception;
        e.printStackTrace();
        goto L13
    }

    private void createView(Context r2) {
        View.inflate(r2, R.layout.common_guide_view, this);
        this.i = (SVGAImageView) findViewById(R.id.guideSvga);
        setOnClickListener(this);
        this.i.setOnClickListener(this);
    }

    private /* synthetic */ void d0() {
        Object r0 = this.o;
        if ((r0 instanceof View) == false) goto L6;
        View r1 = (View) r0;
        r1.setVisibility(0);
        r1.invalidate();
        return;
    }

    private /* synthetic */ void f0(int r3, int r4) {
        this.i.setLayoutParams(Y(this.c, r3, (int) (r4 * this.t)));
        if (r.e(this.a) == true) goto L5;
        com.yy.framework.core.ui.svga.i.m(this.i, this.a, true);
    L5:
        h0();
    }

    public static e g0(Context r2) {
        return new e(r2, null);
    }

    private void h0() {
        post(new com.yy.appbase.ui.widget.g(this));
    }

    public void Z() {
        if (getVisibility() != 0) goto L6;
        u.Z(this.x);
        u.X(this.x, this.b);
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas r8) {
        if (this.k != null) goto L5;
    L11:
        super.dispatchDraw(r8);
        return;
    L5:
        if (this.j == null) goto L11;
        this.l.rewind();
        this.m.rewind();
        this.m.addRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), Path.Direction.CW);
        int r0 = this.q;
        if (r0 <= 0) goto L9;
        this.l.addRoundRect(this.j, r0, r0, Path.Direction.CW);
    L10:
        this.l.op(this.m, Path.Op.REVERSE_DIFFERENCE);
        r8.drawPath(this.l, this.k);
        goto L11
    L9:
        this.l.addRect(this.j, Path.Direction.CW);
        goto L10
    }

    public BubbleStyle getBubbleStyle() {
        return this.o;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public boolean i0(View r8) {
        return j0(r8, this.g.g(), this.g.i(), this.g.h(), this.g.f());
    }

    public boolean j0(View r10, int r11, int r12, int r13, int r14) {
        if (c0(r10) == false) goto L6;
        m.l("FingerGuideView", "startGuide highLightView isCover return", new Object[0]);
        return false;
    L6:
        View r0 = this.h;
        if (r0 == null) goto L11;
        View.OnAttachStateChangeListener r3 = this.w;
        if (r3 == null) goto L11;
        r0.removeOnAttachStateChangeListener(r3);
    L11:
        this.h = r10;
        b r1 = new b(this);
        this.w = r1;
        this.h.addOnAttachStateChangeListener(r1);
        int[] r4 = new int[2];
        r10.getLocationInWindow(r4);
        int[] r5 = new int[2];
        getLocationInWindow(r5);
        m.l("FingerGuideView", "startGuide location highLightView: %s, guide view: %s, space: %d,%d,%d,%d", new Object[]{Arrays.toString(r4), Arrays.toString(r5), Integer.valueOf(r11), Integer.valueOf(r12), Integer.valueOf(r13), Integer.valueOf(r14)});
        int r6 = (Math.max(0, (r4[0] - r5[0]) - r11) + this.f.g()) - this.f.h();
        int r7 = (Math.max(0, (r4[1] - r5[1]) - r12) + this.f.i()) - this.f.f();
        final int r8 = (r10.getWidth() + r11) + r13;
        final int r15 = (r10.getHeight() + r12) + r14;
        RectF r16 = new RectF(r6, r7, r6 + r8, r7 + r15);
        m.l("FingerGuideView", "startGuide mAnimRect mAnimRect %s, newRect %s", new Object[]{this.j, r16});
        if (r16.equals(this.j) == false) goto L15;
        m.l("FingerGuideView", "startGuide animRect 没变化，不刷新", new Object[0]);
        return true;
    L15:
        this.j = r16;
        Paint r17 = new Paint();
        this.k = r17;
        r17.setAntiAlias(true);
        this.k.setColor(Color.argb(TJ.FLAG_FORCESSE3, 0, 0, 0));
        this.k.setStyle(Paint.Style.FILL);
        this.l = new Path();
        this.m = new Path();
        setAlpha(1.0f);
        setVisibility(0);
        post(new com.yy.appbase.ui.widget.f(this, r8, r15));
        Z();
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r2) {
        if (r2 != this) goto L7;
        u.Z(this.x);
        b0();
        f r3 = this.d;
        if (r3 == null) goto L12;
        r3.a();
        return;
    L12:
        return;
    L7:
        if (r2 != this.i) goto L14;
        u.Z(this.x);
        b0();
        f r4 = this.d;
        if (r4 == null) goto L15;
        r4.c(this.h);
        return;
    L15:
        return;
    }
}
