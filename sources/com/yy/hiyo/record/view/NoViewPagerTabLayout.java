package com.yy.hiyo.record.view;

import android.R;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.yy.base.ani.h;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.e0;
import com.yy.framework.core.ui.MsgView;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes9.dex */
public class NoViewPagerTabLayout extends HorizontalScrollView {
    private float A;
    private int B;
    private boolean C;
    private int D;
    private float E;
    private int F;
    private int G;
    private float H;
    private float I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private float f995J;
    private int K;
    private int L;
    private float M;
    private float N;
    private boolean O;
    private int P;
    private boolean Q;
    private boolean R;
    private int S;
    private int T;
    private int U;
    private boolean V;
    private ValueAnimator W;
    private Context a;
    private ValueAnimator a0;
    private ArrayList<String> b;
    private int b0;
    private LinearLayout c;
    private int c0;
    private int d;
    private int d0;
    private GradientDrawable e0;
    private float f;
    private float f0;
    private int g;
    private Paint g0;
    private com.yy.weight.tablayout.c h;
    private SparseArray<Boolean> h0;
    private Rect i;
    private com.yy.weight.tablayout.e i0;
    private Rect j;
    private GradientDrawable k;
    private Paint l;
    private Paint m;
    private Paint n;
    private Path o;
    private int p;
    private boolean q;
    private float r;
    private float s;
    private int t;
    private float u;
    private float v;
    private float w;
    private float x;
    private float y;
    private float z;

    class a implements View.OnClickListener {
        final /* synthetic */ NoViewPagerTabLayout a;

        a(NoViewPagerTabLayout r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            int r4 = NoViewPagerTabLayout.a(this.a).indexOfChild(r3);
            if (r4 != (-1)) goto L5;
            return;
        L5:
            if (r4 == NoViewPagerTabLayout.b(this.a)) goto L16;
            if (NoViewPagerTabLayout.c(this.a) != null) goto L9;
        L12:
            NoViewPagerTabLayout.d(this.a, r4);
            if (NoViewPagerTabLayout.c(this.a) == null) goto L20;
            NoViewPagerTabLayout.c(this.a).o4(r4);
            return;
        L20:
            return;
        L9:
            if (NoViewPagerTabLayout.c(this.a).M0(r4) == false) goto L12;
            m.w("NoViewPagerTabLayout", "interceptClick %s", new Object[]{Integer.valueOf(r4)});
            return;
        L16:
            if (NoViewPagerTabLayout.c(this.a) == null) goto L22;
            NoViewPagerTabLayout.c(this.a).H7(r4);
            return;
        }
    }

    class b implements ViewTreeObserver.OnPreDrawListener {
        final /* synthetic */ NoViewPagerTabLayout a;

        b(NoViewPagerTabLayout r1) {
            this.a = r1;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            NoViewPagerTabLayout.a(this.a).getViewTreeObserver().removeOnPreDrawListener(this);
            NoViewPagerTabLayout.e(this.a);
            return true;
        }
    }

    class c implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ ValueAnimator a;
        final /* synthetic */ int b;
        final /* synthetic */ NoViewPagerTabLayout c;

        class a implements Runnable {
            final /* synthetic */ ValueAnimator a;
            final /* synthetic */ c b;

            a(c r1, ValueAnimator r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.b.a.isRunning() == true) goto L5;
                return;
            L5:
                if (this.a.isStarted() == false) goto L9;
                c r0 = this.b;
                NoViewPagerTabLayout.f(r0.c, r0.b, ((Float) this.a.getAnimatedValue()).floatValue());
                return;
            }
        }

        c(NoViewPagerTabLayout r1, ValueAnimator r2, int r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator r2) {
            u.W(new a(this, r2));
        }
    }

    class d implements Animator.AnimatorListener {
        final /* synthetic */ int a;
        final /* synthetic */ NoViewPagerTabLayout b;

        d(NoViewPagerTabLayout r1, int r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator r3) {
            m.l("peterTest", "onAnimationCancel= ", new Object[0]);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r3) {
            NoViewPagerTabLayout.f(this.b, this.a, 0.0f);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator r3) {
            m.l("peterTest", "animaonAnimationStarttion= ", new Object[0]);
        }
    }

    class e implements ViewTreeObserver.OnPreDrawListener {
        final /* synthetic */ View a;
        final /* synthetic */ int b;
        final /* synthetic */ float c;
        final /* synthetic */ float d;
        final /* synthetic */ boolean f;
        final /* synthetic */ NoViewPagerTabLayout g;

        e(NoViewPagerTabLayout r1, View r2, int r3, float r4, float r5, boolean r6) {
            this.g = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.f = r6;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            NoViewPagerTabLayout.a(this.g).getViewTreeObserver().removeOnPreDrawListener(this);
            int r3 = this.a.getHeight();
            int r4 = this.a.getWidth();
            NoViewPagerTabLayout.g(this.g, this.a, r3, r4, this.b, this.c, this.d, this.f);
            return true;
        }
    }

    public NoViewPagerTabLayout(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public NoViewPagerTabLayout(Context r7, AttributeSet r8, int r9) {
        super(r7, r8, r9);
        this.i = new Rect();
        this.j = new Rect();
        this.k = new GradientDrawable();
        this.l = new Paint(1);
        this.m = new Paint(1);
        this.n = new Paint(1);
        this.o = new Path();
        this.p = 0;
        this.r = k(-1.0f);
        this.s = k(20.0f);
        this.t = Color.parseColor("#ffffff");
        this.u = k(2.0f);
        this.B = 80;
        this.D = Color.parseColor("#ffffff");
        this.F = 80;
        this.G = Color.parseColor("#ffffff");
        this.I = k(12.0f);
        this.f995J = v(14.0f);
        this.K = Color.parseColor("#ffffff");
        this.L = Color.parseColor("#AAffffff");
        this.P = 0;
        this.S = -1;
        this.W = h.ofFloat(new float[]{0.01f, 0.99f}).setDuration(150);
        this.a0 = h.ofFloat(new float[]{0.99f, 0.01f}).setDuration(150);
        this.b0 = 0;
        this.c0 = -1;
        this.g0 = new Paint(1);
        this.h0 = new SparseArray();
        setFillViewport(true);
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
        this.a = r7;
        YYLinearLayout r2 = new YYLinearLayout(r7);
        this.c = r2;
        addView(r2, new LinearLayout.LayoutParams(-1, -1));
        q(r7, r8);
        if (this.R == false) goto L5;
        this.c.setGravity(1);
    L5:
        if (r8 == null) goto L13;
        String r1 = r8.getAttributeValue("http://schemas.android.com/apk/res/android", "layout_height");
        if (r1.equals("-1") == true) goto L13;
        if (r1.equals("-2") == true) goto L13;
        TypedArray r10 = r7.obtainStyledAttributes(r8, new int[]{R.attr.layout_height});
        this.U = r10.getDimensionPixelSize(0, -2);
        r10.recycle();
    L13:
        com.yy.base.ani.a.c(this.W, this, "");
        com.yy.base.ani.a.c(this.a0, this, "");
    }

    static /* synthetic */ LinearLayout a(NoViewPagerTabLayout r0) {
        return r0.c;
    }

    static /* synthetic */ int b(NoViewPagerTabLayout r0) {
        return r0.d;
    }

    static /* synthetic */ com.yy.weight.tablayout.e c(NoViewPagerTabLayout r0) {
        return r0.i0;
    }

    static /* synthetic */ void d(NoViewPagerTabLayout r0, int r1) {
        r0.m(r1);
    }

    static /* synthetic */ void e(NoViewPagerTabLayout r0) {
        r0.s();
    }

    static /* synthetic */ void f(NoViewPagerTabLayout r0, int r1, float r2) {
        r0.l(r1, r2);
    }

    static /* synthetic */ void g(NoViewPagerTabLayout r0, View r1, int r2, int r3, int r4, float r5, float r6, boolean r7) {
        r0.r(r1, r2, r3, r4, r5, r6, r7);
    }

    private void h(int r4, String r5, View r6) {
        TextView r0 = (TextView) r6.findViewById(com.live.party.R.id.tv_tab_title);
        if (r0 == null) goto L6;
        if (r5 == null) goto L6;
        r0.setText(r5);
    L6:
        r6.setOnClickListener(new a(this));
        if (this.r <= 0.0f) goto L10;
        LinearLayout.LayoutParams r7 = new LinearLayout.LayoutParams((int) this.r, -1);
    L13:
        this.c.addView(r6, r4, r7);
        return;
    L10:
        if (this.q == false) goto L12;
        r7 = new LinearLayout.LayoutParams(0, -1, 1.0f);
        goto L13
    L12:
        r7 = new LinearLayout.LayoutParams(-2, -1);
        goto L13
    }

    private void i() {
        View r0 = this.c.getChildAt(this.d);
        float r1 = r0.getLeft();
        float r2 = r0.getRight();
        if (this.p == 0) goto L5;
    L7:
        int r3 = this.d;
        if (r3 >= (this.g - 1)) goto L14;
        View r4 = this.c.getChildAt(r3 + 1);
        float r7 = r4.getLeft();
        float r8 = r4.getRight();
        float r9 = this.f;
        r1 = r1 + ((r7 - r1) * r9);
        r2 = r2 + (r9 * (r8 - r2));
        if (this.p != 0) goto L14;
        if (this.C == false) goto L14;
        TextView r5 = (TextView) r4.findViewById(com.live.party.R.id.tv_tab_title);
        this.g0.setTextSize(n(false));
        float r10 = ((r8 - r7) - this.g0.measureText(r5.getText().toString())) / 2.0f;
        float r6 = this.f0;
        this.f0 = r6 + (this.f * (r10 - r6));
    L14:
        Rect r11 = this.i;
        int r12 = (int) r1;
        r11.left = r12;
        int r13 = (int) r2;
        r11.right = r13;
        if (this.p == 0) goto L17;
    L19:
        Rect r14 = this.j;
        r14.left = r12;
        r14.right = r13;
        if (this.v < 0.0f) goto L34;
        float r15 = r0.getLeft() + ((r0.getWidth() - this.v) / 2.0f);
        int r16 = this.d;
        if (r16 >= (this.g - 1)) goto L25;
        r15 = r15 + (this.f * ((r0.getWidth() / 2) + (this.c.getChildAt(r16 + 1).getWidth() / 2)));
    L25:
        Rect r17 = this.i;
        int r18 = (int) r15;
        r17.left = r18;
        r17.right = (int) (r18 + this.v);
        if (this.O == false) goto L33;
        float r19 = Math.abs(this.f);
        if (r19 > 0.5f) goto L30;
        float r20 = this.v;
        float r21 = (2.0f * r20) * r19;
    L31:
        int r22 = (int) (r20 + r21);
        Rect r23 = this.i;
        r23.right = r23.left + r22;
        return;
    L30:
        r20 = this.v;
        r21 = (2.0f * r20) * (1.0f - r19);
        goto L31
    L33:
        return;
    L34:
        return;
    L17:
        if (this.C == false) goto L19;
        float r24 = this.f0;
        r11.left = (int) ((r1 + r24) - 1.0f);
        r11.right = (int) ((r2 - r24) - 1.0f);
        goto L19
    L5:
        if (this.C == false) goto L7;
        TextView r25 = (TextView) r0.findViewById(com.live.party.R.id.tv_tab_title);
        this.g0.setTextSize(n(true));
        this.f0 = ((r2 - r1) - this.g0.measureText(r25.getText().toString())) / 2.0f;
        goto L7
    }

    private View j() {
        return LayoutInflater.from(getContext()).inflate(com.live.party.R.layout.sliding_tablayout_layout_tab, null);
    }

    private void l(int r4, float r5) {
        if (this.b0 == 0) goto L5;
    L11:
        this.d = r4;
        if (e0.f() == false) goto L14;
        float r0 = r5;
    L15:
        this.f = r0;
        w(r4, r5);
        s();
        invalidate();
        if (r5 != 0.0f) goto L19;
        x(r4);
        this.b0 = 0;
        this.c0 = -1;
        return;
    L19:
        return;
    L14:
        r0 = -r5;
        goto L15
    L5:
        if (r5 <= 0.0f) goto L11;
        int r1 = this.d;
        if (r4 < r1) goto L9;
        int r2 = 1;
    L10:
        this.b0 = r2;
        this.d0 = r1;
        goto L11
    L9:
        r2 = 2;
        goto L10
    }

    private void m(int r5) {
        if (this.b0 != 0) goto L5;
        this.c0 = r5;
    L5:
        int r0 = Math.min(r5, this.d);
        if (Math.abs(r5 - this.d) > 1) goto L8;
    L11:
        m.l("peterTest", "fakeonPageScrolled " + r0 + " " + r5, new Object[0]);
        if (r5 <= this.d) goto L14;
        ValueAnimator r1 = this.W;
    L15:
        r1.removeAllUpdateListeners();
        r1.removeAllListeners();
        r1.setInterpolator(new AccelerateDecelerateInterpolator());
        r1.addUpdateListener(new c(this, r1, r0));
        r1.addListener(new d(this, r5));
        r1.start();
        return;
    L14:
        r1 = this.a0;
        goto L15
    L8:
        if (r5 <= this.d) goto L10;
        r0 = r5 - 1;
        goto L11
    L10:
        r0 = r5 + 1;
        goto L11
    }

    private void q(Context r10, AttributeSet r11) {
        if (r11 != null) goto L4;
        return;
    L4:
        TypedArray r12 = r10.obtainStyledAttributes(r11, new int[]{com.live.party.R.attr.tl_divider_color, com.live.party.R.attr.tl_divider_padding, com.live.party.R.attr.tl_divider_width, com.live.party.R.attr.tl_indicator_color, com.live.party.R.attr.tl_indicator_corner_radius, com.live.party.R.attr.tl_indicator_gravity, com.live.party.R.attr.tl_indicator_height, com.live.party.R.attr.tl_indicator_margin_bottom, com.live.party.R.attr.tl_indicator_margin_left, com.live.party.R.attr.tl_indicator_margin_right, com.live.party.R.attr.tl_indicator_margin_top, com.live.party.R.attr.tl_indicator_style, com.live.party.R.attr.tl_indicator_width, com.live.party.R.attr.tl_indicator_width_equal_title, com.live.party.R.attr.tl_tab_centerHorizontal, com.live.party.R.attr.tl_tab_ellipsize, com.live.party.R.attr.tl_tab_padding, com.live.party.R.attr.tl_tab_space_equal, com.live.party.R.attr.tl_tab_start_padding, com.live.party.R.attr.tl_tab_textSize_anim, com.live.party.R.attr.tl_tab_width, com.live.party.R.attr.tl_textAllCaps, com.live.party.R.attr.tl_textBold, com.live.party.R.attr.tl_textMargin, com.live.party.R.attr.tl_textMarginBottom, com.live.party.R.attr.tl_textMarginEnd, com.live.party.R.attr.tl_textMarginStart, com.live.party.R.attr.tl_textMarginTop, com.live.party.R.attr.tl_textPaddingBottom, com.live.party.R.attr.tl_textPaddingEnd, com.live.party.R.attr.tl_textPaddingStart, com.live.party.R.attr.tl_textPaddingTop, com.live.party.R.attr.tl_textSelectBackground, com.live.party.R.attr.tl_textSelectColor, com.live.party.R.attr.tl_textSelectSize, com.live.party.R.attr.tl_textUnselectBackground, com.live.party.R.attr.tl_textUnselectColor, com.live.party.R.attr.tl_textUnselectSize, com.live.party.R.attr.tl_text_roboto_bold, com.live.party.R.attr.tl_textsize, com.live.party.R.attr.tl_underline_color, com.live.party.R.attr.tl_underline_gravity, com.live.party.R.attr.tl_underline_height});
        int r13 = r12.getInt(11, 0);
        this.p = r13;
        if (r13 != 2) goto L7;
        String r14 = "#4B6A87";
    L8:
        this.t = r12.getColor(3, Color.parseColor(r14));
        int r1 = this.p;
        if (r1 != 1) goto L11;
        float r2 = 4.0f;
    L15:
        this.u = r12.getDimension(6, k(r2));
        if (this.p != 1) goto L18;
        float r3 = 10.0f;
    L19:
        this.v = r12.getDimension(12, k(r3));
        if (this.p != 2) goto L22;
        float r4 = -1.0f;
    L23:
        this.w = r12.getDimension(4, k(r4));
        this.x = r12.getDimension(8, k(0.0f));
        float r8 = 7.0f;
        if (this.p != 2) goto L26;
        float r5 = 7.0f;
    L27:
        this.y = r12.getDimension(10, k(r5));
        this.z = r12.getDimension(9, k(0.0f));
        if (this.p == 2) goto L31;
        r8 = 0.0f;
    L31:
        this.A = r12.getDimension(7, k(r8));
        this.B = r12.getInt(5, 80);
        this.C = r12.getBoolean(13, false);
        this.D = r12.getColor(40, Color.parseColor("#ffffff"));
        this.E = r12.getDimension(42, k(0.0f));
        this.F = r12.getInt(41, 80);
        this.G = r12.getColor(0, Color.parseColor("#ffffff"));
        this.H = r12.getDimension(2, k(0.0f));
        this.I = r12.getDimension(1, k(12.0f));
        this.f995J = r12.getDimension(39, v(14.0f));
        this.M = r12.getDimension(34, 0.0f);
        this.N = r12.getDimension(37, 0.0f);
        this.O = r12.getBoolean(19, false);
        this.K = r12.getColor(33, Color.parseColor("#ffffff"));
        this.L = r12.getColor(36, Color.parseColor("#AAffffff"));
        this.P = r12.getInt(22, 0);
        this.Q = r12.getBoolean(21, false);
        this.R = r12.getBoolean(14, false);
        this.q = r12.getBoolean(17, false);
        this.r = r12.getDimension(20, k(-1.0f));
        this.S = r12.getInt(15, -1);
        if (this.q == false) goto L34;
    L37:
        int r0 = k(0.0f);
    L38:
        this.s = r12.getDimension(16, r0);
        r12.recycle();
        return;
    L34:
        if (this.r > 0.0f) goto L37;
        r0 = k(20.0f);
        goto L38
    L26:
        r5 = 0.0f;
        goto L27
    L22:
        r4 = 0.0f;
        goto L23
    L18:
        r3 = -1.0f;
        goto L19
    L11:
        if (r1 != 2) goto L13;
        int r6 = -1;
    L14:
        r2 = r6;
        goto L15
    L13:
        r6 = 2;
        goto L14
    L7:
        r14 = "#ffffff";
        goto L8
    }

    private void r(View r3, int r4, int r5, int r6, float r7, float r8, boolean r9) {
        if (r6 == this.d) goto L6;
        if (r9 == true) goto L6;
        return;
    L6:
        TextView r10 = (TextView) r3.findViewById(com.live.party.R.id.tv_tab_title);
        MsgView r11 = (MsgView) r3.findViewById(com.live.party.R.id.rtv_msg_tip);
        r11.setOnlyBackgrounp(true);
        if (this.e0 != null) goto L9;
        GradientDrawable r0 = new GradientDrawable();
        this.e0 = r0;
        r0.setShape(1);
        this.e0.setColor(Color.parseColor("#ffc102"));
    L9:
        r11.setBackground(this.e0);
        if (r11.getVisibility() == 0) goto L12;
        r11.setVisibility(0);
    L12:
        int r12 = (int) (k(16.0f) * r7);
        this.g0.setTextSize(r8);
        float r13 = this.g0.measureText(r10.getText().toString());
        float r14 = this.g0.descent() - this.g0.ascent();
        ViewGroup.MarginLayoutParams r15 = (ViewGroup.MarginLayoutParams) r11.getLayoutParams();
        float r16 = r5;
        int r17 = (int) ((r16 - ((r16 - r13) / 2.0f)) - (r12 * 0.75f));
        r15.leftMargin = r17;
        r15.setMarginStart(r17);
        r15.topMargin = (int) ((r4 - r14) / 2.0f);
        r15.width = r12;
        r15.height = r12;
        r11.setLayoutParams(r15);
    }

    private void s() {
        if (this.g > 0) goto L5;
        return;
    L5:
        if (this.c.getChildAt(this.d) == null) goto L17;
        int r0 = (int) (this.f * this.c.getChildAt(this.d).getWidth());
        int r1 = this.c.getChildAt(this.d).getLeft() + r0;
        if (this.d > 0) goto L10;
        if (r0 > 0) goto L10;
    L12:
        if (r1 == this.T) goto L16;
        this.T = r1;
        scrollTo(r1, 0);
        return;
    L16:
        return;
    L10:
        int r2 = r1 - ((getWidth() / 2) - getPaddingLeft());
        i();
        Rect r3 = this.j;
        r1 = r2 + ((r3.right - r3.left) / 2);
        goto L12
    }

    private void t(int r4) {
        u(r4, 1.0f, this.M, false);
    }

    private void u(int r10, float r11, float r12, boolean r13) {
        if (this.O == true) goto L5;
        return;
    L5:
        View r3 = this.c.getChildAt(r10);
        if (r3 != null) goto L8;
        return;
    L8:
        int r0 = r3.getHeight();
        int r4 = r3.getWidth();
        if (r0 == 0) goto L13;
        if (r4 == 0) goto L13;
        r(r3, r0, r4, r10, r11, r12, r13);
        return;
    L13:
        this.c.getViewTreeObserver().addOnPreDrawListener(new e(this, r3, r10, r11, r12, r13));
    }

    private void w(int r18, float r19) {
        float r2 = this.M;
        if (r2 <= 0.0f) goto L117;
        float r4 = this.N;
        if (r4 > 0.0f) goto L7;
        return;
    L7:
        if (r4 == r2) goto L122;
        int r5 = this.b0;
        if (r5 != 0) goto L12;
        return;
    L12:
        float r3 = r2 - r4;
        if (r5 != 1) goto L66;
        int r6 = this.c0;
        if (r6 < 0) goto L21;
        if (Math.abs(r6 - r18) <= 1) goto L19;
        return;
    L19:
        int r7 = this.c0;
    L24:
        int r13 = this.d0;
        if (r13 == (r18 - 1)) goto L27;
        if (r13 != r18) goto L36;
    L38:
        float r14 = r19;
    L39:
        View r15 = this.c.getChildAt(this.d0);
        if (r15 == null) goto L52;
        TextView r16 = (TextView) r15.findViewById(com.live.party.R.id.tv_tab_title);
        float r17 = this.M - (r3 * r14);
        r16.setTextSize(0, r17);
        if (this.P != 1) goto L48;
        if (r14 >= 0.6f) goto L46;
        r16.setTextColor(this.K);
        r16.getPaint().setFakeBoldText(true);
        goto L48
    L46:
        r16.setTextColor(this.L);
        r16.getPaint().setFakeBoldText(false);
    L48:
        if (r14 >= 0.15f) goto L50;
        u(this.d0, 1.0f - r14, r17, true);
        goto L52
    L50:
        o(this.d0);
    L52:
        if (r7 != this.d0) goto L54;
        return;
    L54:
        View r8 = this.c.getChildAt(r7);
        if (r8 == null) goto L68;
        TextView r9 = (TextView) r8.findViewById(com.live.party.R.id.tv_tab_title);
        float r110 = this.N + (r3 * r14);
        r9.setTextSize(0, r110);
        if (this.P != 1) goto L63;
        if (r14 <= 0.3f) goto L61;
        r9.getPaint().setFakeBoldText(true);
        r9.setTextColor(this.K);
        goto L63
    L61:
        r9.setTextColor(this.L);
        r9.getPaint().setFakeBoldText(false);
    L63:
        if (r14 <= 0.85f) goto L65;
        u(r7, r14, r110, true);
        goto L68
    L65:
        o(r7);
    L68:
        if (this.b0 != 2) goto L119;
        int r10 = this.c0;
        if (r10 >= 0) goto L72;
        int r11 = r18;
    L76:
        int r12 = this.d0;
        if (r12 != r18) goto L82;
        if (r14 != 0.0f) goto L88;
        r14 = 1.0f;
    L88:
        View r1 = this.c.getChildAt(this.d0);
        if (r1 == null) goto L101;
        TextView r20 = (TextView) r1.findViewById(com.live.party.R.id.tv_tab_title);
        float r21 = this.M - ((1.0f - r14) * r3);
        r20.setTextSize(0, r21);
        if (this.P != 1) goto L97;
        if (r14 <= 0.3f) goto L95;
        r20.getPaint().setFakeBoldText(true);
        r20.setTextColor(this.K);
        goto L97
    L95:
        r20.setTextColor(this.L);
        r20.getPaint().setFakeBoldText(false);
    L97:
        if (r14 <= 0.85f) goto L99;
        u(this.d0, r14, r21, true);
        goto L101
    L99:
        o(this.d0);
    L101:
        if (r11 != this.d0) goto L103;
        return;
    L103:
        View r22 = this.c.getChildAt(r11);
        if (r22 == null) goto L120;
        TextView r23 = (TextView) r22.findViewById(com.live.party.R.id.tv_tab_title);
        float r111 = 1.0f - r14;
        float r24 = this.N + (r3 * r111);
        r23.setTextSize(0, r24);
        if (this.P != 1) goto L113;
        if (r14 >= 0.6f) goto L110;
        r23.getPaint().setFakeBoldText(true);
        int r25 = this.K;
    L111:
        r23.setTextColor(r25);
        goto L113
    L110:
        r23.getPaint().setFakeBoldText(false);
        r25 = this.L;
    L113:
        if (r14 >= 0.15f) goto L115;
        u(r11, r111, r24, true);
        return;
    L115:
        o(r11);
        return;
    L120:
        return;
    L82:
        if ((r12 - r18) == 1) goto L88;
        View r26 = this.c.getChildAt(r12);
        if (r26 == null) goto L87;
        TextView r27 = (TextView) r26.findViewById(com.live.party.R.id.tv_tab_title);
        r27.setTextSize(0, this.N);
        r27.setTextColor(this.L);
        r27.getPaint().setFakeBoldText(false);
        o(this.d0);
    L87:
        this.d0 = r18 + 1;
        goto L88
    L72:
        if (Math.abs(r10 - r18) < 1) goto L74;
        return;
    L74:
        r11 = this.c0;
        goto L76
    L119:
        return;
    L36:
        if (r19 != 0.0f) goto L38;
    L28:
        r14 = 1.0f;
        goto L39
    L27:
        if (r19 == 0.0f) goto L28;
        View r112 = this.c.getChildAt(r13);
        if (r112 == null) goto L32;
        TextView r113 = (TextView) r112.findViewById(com.live.party.R.id.tv_tab_title);
        r113.setTextSize(0, this.N);
        r113.setTextColor(this.L);
        r113.getPaint().setFakeBoldText(false);
        o(this.d0);
    L32:
        this.d0 = r18;
        goto L38
    L21:
        if (r19 != 0.0f) goto L23;
        r7 = r18;
        goto L24
    L23:
        r7 = r18 + 1;
        goto L24
    L66:
        r14 = r19;
        goto L68
    L122:
        return;
    }

    private void y() {
        if (com.yy.appbase.util.u.j(this) == false) goto L5;
        return;
    L5:
        int r1 = 0;
    L7:
        if (r1 >= this.g) goto L52;
        View r2 = this.c.getChildAt(r1);
        TextView r3 = (TextView) r2.findViewById(com.live.party.R.id.tv_tab_title);
        if (r3 == null) goto L51;
        if (r1 != this.d) goto L13;
        int r4 = this.K;
    L14:
        r3.setTextColor(r4);
        if (r1 != this.d) goto L17;
        boolean r5 = true;
    L18:
        r3.setTextSize(0, n(r5));
        float r6 = this.s;
        r3.setPadding((int) r6, 0, (int) r6, 0);
        if (this.S != 0) goto L21;
        TextUtils.TruncateAt r7 = null;
    L22:
        r3.setEllipsize(r7);
        if (this.Q == false) goto L25;
        r3.setText(r3.getText().toString().toUpperCase());
    L25:
        int r8 = this.P;
        if (r8 != 2) goto L28;
        r3.setTypeface(Typeface.DEFAULT_BOLD);
    L31:
        if (this.P != 1) goto L36;
        if (r1 != this.d) goto L36;
        r3.getPaint().setFakeBoldText(true);
    L36:
        if (r1 != this.d) goto L45;
        if (r2.getWidth() != 0) goto L40;
    L43:
        this.c.getViewTreeObserver().addOnPreDrawListener(new b(this));
        goto L45
    L40:
        if (getWidth() == 0) goto L43;
        s();
    L45:
        if (this.O == false) goto L51;
        if (r1 != this.d) goto L49;
        t(r1);
        float r9 = this.M;
    L50:
        r3.setTextSize(0, r9);
        goto L51
    L49:
        o(r1);
        r9 = this.N;
        goto L50
    L28:
        if (r8 != 0) goto L31;
        r3.getPaint().setFakeBoldText(false);
        goto L31
    L21:
        r7 = TextUtils.TruncateAt.END;
        goto L22
    L17:
        r5 = false;
        goto L18
    L13:
        r4 = this.L;
    L51:
        r1 = r1 + 1;
        goto L7
    }

    public int getCurrentTab() {
        return this.d;
    }

    public int getDividerColor() {
        return this.G;
    }

    public float getDividerPadding() {
        return this.I;
    }

    public float getDividerWidth() {
        return this.H;
    }

    public int getIndicatorColor() {
        return this.t;
    }

    public float getIndicatorCornerRadius() {
        return this.w;
    }

    public float getIndicatorHeight() {
        return this.u;
    }

    public float getIndicatorMarginBottom() {
        return this.A;
    }

    public float getIndicatorMarginLeft() {
        return this.x;
    }

    public float getIndicatorMarginRight() {
        return this.z;
    }

    public float getIndicatorMarginTop() {
        return this.y;
    }

    public int getIndicatorStyle() {
        return this.p;
    }

    public float getIndicatorWidth() {
        return this.v;
    }

    public int getTabCount() {
        return this.g;
    }

    public float getTabPadding() {
        return this.s;
    }

    public float getTabWidth() {
        return this.r;
    }

    public int getTextBold() {
        return this.P;
    }

    public int getTextSelectColor() {
        return this.K;
    }

    public int getTextUnselectColor() {
        return this.L;
    }

    public int getUnderlineColor() {
        return this.D;
    }

    public float getUnderlineHeight() {
        return this.E;
    }

    protected int k(float r2) {
        if (this.a != null) goto L6;
        this.a = g.b;
    L6:
        return (int) ((r2 * this.a.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public float n(boolean r4) {
        float r0 = this.N;
        if (r0 <= 0.0f) goto L10;
        float r2 = this.M;
        if (r2 <= 0.0f) goto L10;
        if (r4 == false) goto L8;
        return r2;
    L8:
        return r0;
    L10:
        return this.f995J;
    }

    public void o(int r2) {
        int r0 = this.g;
        if (r2 < r0) goto L5;
        r2 = r0 - 1;
    L5:
        MsgView r3 = (MsgView) this.c.getChildAt(r2).findViewById(com.live.party.R.id.rtv_msg_tip);
        if (r3 == null) goto L9;
        r3.setVisibility(8);
        return;
    }

    @Override // android.view.View
    protected void onDraw(Canvas r12) {
        super.onDraw(r12);
        if (isInEditMode() == false) goto L5;
        return;
    L5:
        if (this.g <= 0) goto L51;
        int r6 = getHeight();
        int r7 = getPaddingLeft();
        float r0 = this.H;
        if (r0 <= 0.0f) goto L14;
        this.m.setStrokeWidth(r0);
        this.m.setColor(this.G);
        int r10 = 0;
    L11:
        if (r10 >= (this.g - 1)) goto L14;
        View r1 = this.c.getChildAt(r10);
        r12.drawLine(r1.getRight() + r7, this.I, r1.getRight() + r7, r6 - this.I, this.m);
        r10 = r10 + 1;
    L14:
        if (this.E <= 0.0f) goto L20;
        this.l.setColor(this.D);
        float r2 = r7;
        if (this.F != 80) goto L18;
        float r4 = r6;
        float r3 = r4 - this.E;
        float r5 = this.c.getWidth() + r7;
    L19:
        r12.drawRect(r2, r3, r5, r4, this.l);
        goto L20
    L18:
        r3 = 0.0f;
        r5 = this.c.getWidth() + r7;
        r4 = this.E;
    L20:
        i();
        int r8 = this.p;
        if (r8 == 1) goto L23;
        if (r8 != 2) goto L38;
        if (this.u >= 0.0f) goto L29;
        this.u = (r6 - this.y) - this.A;
    L29:
        float r9 = this.u;
        if (r9 <= 0.0f) goto L49;
        float r11 = this.w;
        if (r11 >= 0.0f) goto L34;
    L35:
        this.w = r9 / 2.0f;
    L36:
        this.k.setColor(this.t);
        GradientDrawable r13 = this.k;
        int r14 = ((int) this.x) + r7;
        Rect r15 = this.i;
        int r16 = r14 + r15.left;
        float r17 = this.y;
        r13.setBounds(r16, (int) r17, (int) ((r7 + r15.right) - this.z), (int) (r17 + this.u));
    L43:
        this.k.setCornerRadius(this.w);
        this.k.draw(r12);
        return;
    L34:
        if (r11 <= (r9 / 2.0f)) goto L36;
    L49:
        return;
    L38:
        if (this.u <= 0.0f) goto L50;
        this.k.setColor(this.t);
        if (this.B != 80) goto L42;
        GradientDrawable r18 = this.k;
        int r19 = ((int) this.x) + r7;
        Rect r20 = this.i;
        int r21 = r19 + r20.left;
        int r22 = r6 - ((int) this.u);
        float r23 = this.A;
        r18.setBounds(r21, r22 - ((int) r23), (r7 + r20.right) - ((int) this.z), r6 - ((int) r23));
        goto L43
    L42:
        GradientDrawable r24 = this.k;
        int r25 = ((int) this.x) + r7;
        Rect r26 = this.i;
        int r27 = r25 + r26.left;
        float r28 = this.y;
        r24.setBounds(r27, (int) r28, (r7 + r26.right) - ((int) this.z), ((int) this.u) + ((int) r28));
        goto L43
    L50:
        return;
    L23:
        if (this.u <= 0.0f) goto L47;
        this.n.setColor(this.t);
        this.o.reset();
        float r29 = r6;
        this.o.moveTo(this.i.left + r7, r29);
        Path r30 = this.o;
        Rect r31 = this.i;
        r30.lineTo(((r31.left / 2) + r7) + (r31.right / 2), r29 - this.u);
        this.o.lineTo(r7 + this.i.right, r29);
        this.o.close();
        r12.drawPath(this.o, this.n);
        return;
    L47:
        return;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    protected void onRestoreInstanceState(Parcelable r2) {
        if ((r2 instanceof Bundle) == false) goto L9;
        Bundle r3 = (Bundle) r2;
        this.d = r3.getInt("mCurrentTab");
        r2 = r3.getParcelable("instanceState");
        if (this.d == 0) goto L9;
        if (this.c.getChildCount() <= 0) goto L9;
        x(this.d);
        s();
    L9:
        super.onRestoreInstanceState(r2);
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    protected Parcelable onSaveInstanceState() {
        Bundle r0 = new Bundle();
        r0.putParcelable("instanceState", super.onSaveInstanceState());
        r0.putInt("mCurrentTab", this.d);
        return r0;
    }

    public void p() {
        this.c.removeAllViews();
        this.g = this.b.size();
        int r0 = 0;
    L4:
        if (r0 >= this.g) goto L6;
        View r1 = j();
        h(r0, this.b.get(r0).toString(), r1);
        r0 = r0 + 1;
        goto L4
    L6:
        y();
    }

    public void setCurrentTab(int r1) {
        this.d = r1;
        y();
    }

    public void setDividerColor(int r1) {
        this.G = r1;
        invalidate();
    }

    public void setDividerPadding(float r1) {
        this.I = k(r1);
        invalidate();
    }

    public void setDividerWidth(float r1) {
        this.H = k(r1);
        invalidate();
    }

    public void setIndicatorColor(int r1) {
        this.t = r1;
        invalidate();
    }

    public void setIndicatorCornerRadius(float r1) {
        this.w = r1;
        invalidate();
    }

    public void setIndicatorGravity(int r1) {
        this.B = r1;
        invalidate();
    }

    public void setIndicatorHeight(float r1) {
        this.u = r1;
        invalidate();
    }

    public void setIndicatorStyle(int r1) {
        this.p = r1;
        invalidate();
    }

    public void setIndicatorWidth(float r1) {
        this.v = r1;
        invalidate();
    }

    public void setIndicatorWidthEqualTitle(boolean r1) {
        this.C = r1;
        invalidate();
    }

    public void setOnTabPositionChangedListener(com.yy.weight.tablayout.c r1) {
        this.h = r1;
    }

    public void setOnTabSelectListener(com.yy.weight.tablayout.e r1) {
        this.i0 = r1;
    }

    public void setSelfTitles(String[] r2) {
        ArrayList<String> r0 = new ArrayList();
        this.b = r0;
        Collections.addAll(r0, r2);
        this.d = 0;
        p();
    }

    public void setSnapOnTabClick(boolean r1) {
        this.V = r1;
    }

    public void setTabCenterHorizontal(boolean r2) {
        this.R = r2;
        if (r2 == false) goto L6;
        this.c.setGravity(1);
        return;
    }

    public void setTabPadding(float r1) {
        this.s = k(r1);
        y();
    }

    public void setTabSpaceEqual(boolean r1) {
        this.q = r1;
        y();
    }

    public void setTabWidth(float r1) {
        this.r = k(r1);
        y();
    }

    public void setTextAllCaps(boolean r1) {
        this.Q = r1;
        y();
    }

    public void setTextBold(int r1) {
        this.P = r1;
        y();
    }

    public void setTextSelectColor(int r1) {
        this.K = r1;
        y();
    }

    public void setTextUnselectColor(int r1) {
        this.L = r1;
        y();
    }

    public void setTextsize(float r1) {
        this.f995J = r1;
        y();
    }

    public void setUnderlineColor(int r1) {
        this.D = r1;
        invalidate();
    }

    public void setUnderlineGravity(int r1) {
        this.F = r1;
        invalidate();
    }

    public void setUnderlineHeight(float r1) {
        this.E = k(r1);
        invalidate();
    }

    protected int v(float r2) {
        if (this.a != null) goto L6;
        this.a = g.b;
    L6:
        return (int) ((r2 * this.a.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    public void x(int r8) {
        int r1 = 0;
    L4:
        if (r1 >= this.g) goto L35;
        View r2 = this.c.getChildAt(r1);
        if (r2 == null) goto L34;
        if (r1 != r8) goto L11;
        boolean r4 = true;
    L12:
        TextView r3 = (TextView) r2.findViewById(com.live.party.R.id.tv_tab_title);
        if (r3 == null) goto L34;
        if (r4 == false) goto L16;
        int r5 = this.K;
    L17:
        r3.setTextColor(r5);
        if (this.P != 1) goto L20;
        r3.getPaint().setFakeBoldText(r4);
    L20:
        float r6 = this.M;
        if (r6 == 0.0f) goto L28;
        float r7 = this.N;
        if (r7 == 0.0f) goto L28;
        if (r4 == true) goto L29;
        r6 = r7;
    L29:
        r3.setTextSize(0, r6);
        if (this.O == false) goto L34;
        if (r4 == false) goto L33;
        t(r1);
        goto L34
    L33:
        o(r1);
    L28:
        r6 = this.f995J;
        goto L29
    L16:
        r5 = this.L;
        goto L17
    L11:
        r4 = false;
    L34:
        r1 = r1 + 1;
        goto L4
    L35:
        com.yy.weight.tablayout.c r0 = this.h;
        if (r0 == null) goto L45;
        r0.a(r8);
        return;
    }
}
