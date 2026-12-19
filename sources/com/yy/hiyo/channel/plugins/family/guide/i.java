package com.yy.hiyo.channel.plugins.family.guide;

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
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import java.util.Arrays;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public class i extends YYRelativeLayout implements View.OnClickListener {

    @NonNull
    private final String a;

    @IntRange
    private final long b;
    boolean c;

    @Nullable
    private final g d;
    private final e f;
    private final e g;
    private View h;
    private FrameLayout i;
    private RectF j;
    private Paint k;
    private Path l;
    private Path m;

    @Nullable
    private View n;
    private int o;
    private int p;
    private float q;
    private float r;
    private int s;
    public boolean t;
    private View.OnAttachStateChangeListener u;
    private View.OnLayoutChangeListener v;
    private final Runnable w;

    class a implements Runnable {
        final /* synthetic */ i a;

        a(i r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (i.V(this.a) == null) goto L5;
            i.V(this.a).d();
        L5:
            i.W(this.a);
        }
    }

    class b implements View.OnLayoutChangeListener {
        final /* synthetic */ View a;
        final /* synthetic */ int b;
        final /* synthetic */ int c;
        final /* synthetic */ int d;
        final /* synthetic */ int f;
        final /* synthetic */ i g;

        b(i r1, View r2, int r3, int r4, int r5, int r6) {
            this.g = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.f = r6;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
            i.X(this.g, this.a, this.b, this.c, this.d, this.f);
        }
    }

    class c implements View.OnAttachStateChangeListener {
        final /* synthetic */ i a;

        c(i r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(c r0, View r1) {
            r0.b(r1);
        }

        private /* synthetic */ void b(View r2) {
            if (r2 == i.Y(this.a)) goto L5;
            return;
        L5:
            if (i.Y(this.a) != null) goto L7;
            return;
        L7:
            if (i.Y(this.a).getParent() == null) goto L9;
            return;
        L9:
            if (this.a.getParent() != null) goto L11;
            return;
        L11:
            if (this.a.getVisibility() == 0) goto L13;
            return;
        L13:
            if (i.V(this.a) == null) goto L15;
            i.V(this.a).d();
        L15:
            i.W(this.a);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View r1) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(final View r4) {
            m.l("FingerGuideView", "startGuide onViewDetachedFromWindow v %s, mHighLightView %s", new Object[]{r4, i.Y(this.a)});
            u.X(new j(this, r4), 2000);
        }
    }

    class d extends AnimatorListenerAdapter {
        final /* synthetic */ i a;

        d(i r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r2) {
            super.onAnimationEnd(r2);
            this.a.setVisibility(8);
            if ((this.a.getParent() instanceof ViewGroup) == false) goto L6;
            ((ViewGroup) this.a.getParent()).removeView(this.a);
        L6:
            if (i.V(this.a) == null) goto L9;
            i.V(this.a).b();
            return;
        }
    }

    public static class e {
        private int a;
        private int b;
        private int c;
        private int d;

        public e() {
        }

        static /* synthetic */ int a(e r0) {
            return r0.a;
        }

        static /* synthetic */ int b(e r0) {
            return r0.b;
        }

        static /* synthetic */ int c(e r0) {
            return r0.c;
        }

        static /* synthetic */ int d(e r0) {
            return r0.d;
        }

        public int e() {
            return this.d;
        }

        public int f() {
            return this.a;
        }

        public int g() {
            return this.c;
        }

        public int h() {
            return this.b;
        }
    }

    public static final class f {

        @NonNull
        private String a;
        private long b;

        @Nullable
        private g c;

        @NonNull
        private final Context d;
        private e e;
        private e f;
        private boolean g;
        private View h;

        @ColorInt
        private int i;
        private e j;
        private int k;
        private int l;
        private float m;
        private float n;
        private int o;

        private f(@NotNull Context r3) {
            this.a = "home_game_guide_b.svga";
            this.b = 5000;
            this.i = Color.parseColor("#00CB68");
            this.k = 0;
            this.l = 0;
            this.m = 1.0f;
            this.n = 1.0f;
            this.o = 0;
            this.d = r3;
            this.e = new e();
            this.f = new e();
        }

        /* synthetic */ f(Context r1, a r2) {
            this(r1);
        }

        static /* synthetic */ int a(f r0) {
            return r0.k;
        }

        static /* synthetic */ h b(f r0) {
            r0.getClass();
            return null;
        }

        static /* synthetic */ int c(f r0) {
            return r0.l;
        }

        static /* synthetic */ float d(f r0) {
            return r0.m;
        }

        static /* synthetic */ float e(f r0) {
            return r0.n;
        }

        static /* synthetic */ int f(f r0) {
            return r0.o;
        }

        static /* synthetic */ e g(f r0) {
            return r0.j;
        }

        static /* synthetic */ e h(f r0) {
            return r0.f;
        }

        static /* synthetic */ e i(f r0) {
            return r0.e;
        }

        static /* synthetic */ String j(f r0) {
            return r0.a;
        }

        static /* synthetic */ long k(f r2) {
            return r2.b;
        }

        static /* synthetic */ boolean l(f r0) {
            return r0.g;
        }

        static /* synthetic */ g m(f r0) {
            return r0.c;
        }

        static /* synthetic */ View n(f r0) {
            return r0.h;
        }

        public f o(View r1) {
            this.h = r1;
            return this;
        }

        public i p() {
            return new i(this.d, this, null);
        }

        public f q(long r1) {
            this.b = r1;
            return this;
        }
    }

    public interface g {
        void a();

        void b();

        void c(View r1);

        void d();
    }

    public static class h {
    }

    private i(Context r4, f r5) {
        super(r4);
        this.q = 1.0f;
        this.r = 1.0f;
        this.w = new a(this);
        createView(r4);
        this.g = f.h(r5);
        this.f = f.i(r5);
        this.a = f.j(r5);
        this.b = f.k(r5);
        this.c = f.l(r5);
        this.d = f.m(r5);
        this.n = f.n(r5);
        this.o = f.a(r5);
        f.b(r5);
        this.p = f.c(r5);
        this.q = f.d(r5);
        this.r = f.e(r5);
        this.s = f.f(r5);
        ((FrameLayout) findViewById(R.id.guideBubbleContainer)).addView(this.n);
        if ((this.n instanceof View) == true) goto L5;
        return;
    L5:
        if (f.g(r5) == null) goto L9;
        e r6 = f.g(r5);
        com.yy.weight.e.c((RelativeLayout.LayoutParams) this.n.getLayoutParams(), e.a(r6), e.b(r6), e.c(r6), e.d(r6));
        return;
    }

    /* synthetic */ i(Context r1, f r2, a r3) {
        this(r1, r2);
    }

    public static /* synthetic */ void S(i r0) {
        r0.g0();
    }

    public static /* synthetic */ void T(i r0) {
        r0.f0();
    }

    public static /* synthetic */ void U(i r0) {
        r0.h0();
    }

    static /* synthetic */ g V(i r0) {
        return r0.d;
    }

    static /* synthetic */ void W(i r0) {
        r0.c0();
    }

    static /* synthetic */ boolean X(i r0, View r1, int r2, int r3, int r4, int r5) {
        return r0.m0(r1, r2, r3, r4, r5);
    }

    static /* synthetic */ View Y(i r0) {
        return r0.h;
    }

    private void c0() {
        m.l("FingerGuideView", "hideGuide", new Object[0]);
        View r0 = this.h;
        if (r0 == null) goto L7;
        View.OnAttachStateChangeListener r1 = this.u;
        if (r1 == null) goto L7;
        r0.removeOnAttachStateChangeListener(r1);
        this.u = null;
    L7:
        View r2 = this.h;
        if (r2 == null) goto L12;
        View.OnLayoutChangeListener r3 = this.v;
        if (r3 == null) goto L12;
        r2.removeOnLayoutChangeListener(r3);
    L12:
        ObjectAnimator r4 = com.yy.base.ani.g.b(this, "alpha", new float[]{1.0f, 0.0f});
        r4.setDuration(200);
        r4.start();
        r4.addListener(new d(this));
        u.Y(this.w);
    }

    private void createView(Context r2) {
        View.inflate(r2, R.layout.family_common_guide_view, this);
        this.i = (FrameLayout) findViewById(R.id.guideSvga);
        setOnClickListener(this);
        this.i.setOnClickListener(this);
    }

    private boolean d0(View r5) {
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

    private /* synthetic */ void f0() {
        m.l("FingerGuideView", "onDetachedFromWindow, remove onLayoutChangeListener, mHighLightViewAttachStateChangeListener", new Object[0]);
        View r0 = this.h;
        if (r0 == null) goto L11;
        View.OnLayoutChangeListener r1 = this.v;
        if (r1 == null) goto L7;
        r0.removeOnLayoutChangeListener(r1);
    L7:
        View.OnAttachStateChangeListener r2 = this.u;
        if (r2 == null) goto L12;
        this.h.removeOnAttachStateChangeListener(r2);
        return;
    L12:
        return;
    }

    private /* synthetic */ void g0() {
        View r0 = findViewById(R.id.guideBubbleContainer);
        if (this.n == null) goto L7;
        if (r0 == null) goto L8;
        r0.setVisibility(0);
        View r1 = this.n;
        r1.setVisibility(0);
        r1.invalidate();
        return;
    L8:
        return;
    }

    private /* synthetic */ void h0() {
        RelativeLayout.LayoutParams r0 = (RelativeLayout.LayoutParams) this.i.getLayoutParams();
        RectF r1 = this.j;
        r0.setMargins((int) r1.left, (int) r1.top, 0, 0);
        r0.width = (int) this.j.width();
        r0.height = (int) this.j.height();
        this.i.setLayoutParams(r0);
        r.e(this.a);
        j0();
    }

    public static f i0(Context r2) {
        return new f(r2, null);
    }

    private void j0() {
        post(new com.yy.hiyo.channel.plugins.family.guide.h(this));
    }

    private boolean m0(View r9, int r10, int r11, int r12, int r13) {
        int[] r1 = new int[2];
        r9.getLocationInWindow(r1);
        int[] r2 = new int[2];
        getLocationInWindow(r2);
        m.l("FingerGuideView", "startGuide location highLightView: %s, guide view: %s, space: %d,%d,%d,%d", new Object[]{Arrays.toString(r1), Arrays.toString(r2), Integer.valueOf(r10), Integer.valueOf(r11), Integer.valueOf(r12), Integer.valueOf(r13)});
        int r3 = (Math.max(0, (r1[0] - r2[0]) - r10) + this.f.f()) - this.f.g();
        int r4 = (Math.max(0, (r1[1] - r2[1]) - r11) + this.f.h()) - this.f.e();
        RectF r14 = new RectF(r3, r4, r3 + ((r9.getWidth() + r10) + r12), r4 + ((r9.getHeight() + r11) + r13));
        m.l("FingerGuideView", "startGuide mAnimRect mAnimRect %s, newRect %s", new Object[]{this.j, r14});
        if (r14.equals(this.j) == false) goto L6;
        m.l("FingerGuideView", "startGuide animRect 没变化，不刷新", new Object[0]);
        return true;
    L6:
        this.j = r14;
        Paint r15 = new Paint();
        this.k = r15;
        r15.setAntiAlias(true);
        this.k.setColor(Color.argb(76, 0, 0, 0));
        this.k.setStyle(Paint.Style.FILL);
        this.l = new Path();
        this.m = new Path();
        setAlpha(1.0f);
        setVisibility(0);
        post(new com.yy.hiyo.channel.plugins.family.guide.g(this));
        Z();
        return false;
    }

    public void Z() {
        if (getVisibility() != 0) goto L6;
        u.Z(this.w);
        u.X(this.w, this.b);
        return;
    }

    public void b0() {
        c0();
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
        int r0 = this.o;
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

    public View getHoldView() {
        return this.i;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public boolean k0(View r9, int r10, int r11, int r12, int r13) {
        if (d0(r9) == false) goto L6;
        m.l("FingerGuideView", "startGuide highLightView isCover return", new Object[0]);
        return false;
    L6:
        View r0 = this.h;
        if (r0 == null) goto L11;
        View.OnAttachStateChangeListener r1 = this.u;
        if (r1 == null) goto L11;
        r0.removeOnAttachStateChangeListener(r1);
    L11:
        View r2 = this.h;
        if (r2 == null) goto L14;
        r2.removeOnLayoutChangeListener(this.v);
    L14:
        if (r9 == null) goto L16;
        r9.removeOnLayoutChangeListener(this.v);
    L16:
        this.h = r9;
        b r3 = new b(this, r9, r10, r11, r12, r13);
        this.v = r3;
        r9.addOnLayoutChangeListener(r3);
        c r4 = new c(this);
        this.u = r4;
        this.h.addOnAttachStateChangeListener(r4);
        m0(r9, r10, r11, r12, r13);
        return true;
    }

    public void n0(int r1) {
        this.o = r1;
        invalidate();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r2) {
        if (r2 != this) goto L10;
        if (this.t == false) goto L6;
        u.Z(this.w);
        c0();
    L6:
        g r3 = this.d;
        if (r3 == null) goto L18;
        r3.a();
        return;
    L18:
        return;
    L10:
        if (r2 == this.i) goto L12;
        return;
    L12:
        if (this.t == false) goto L14;
        u.Z(this.w);
        c0();
    L14:
        g r4 = this.d;
        if (r4 == null) goto L21;
        r4.c(this.h);
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        u.Y(this.w);
        u.W(new com.yy.hiyo.channel.plugins.family.guide.f(this));
    }
}
