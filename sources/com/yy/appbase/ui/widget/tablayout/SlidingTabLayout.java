package com.yy.appbase.ui.widget.tablayout;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.live.party.R;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.e0;
import com.yy.base.utils.i;
import com.yy.framework.core.ui.MsgView;
import com.yy.hiyo.x2c.X2CUtils;
import com.yy.weight.tablayout.e;
import com.yy.weight.viewpager.YYViewPager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes5.dex */
public class SlidingTabLayout extends HorizontalScrollView implements ViewPager.OnPageChangeListener {
    private float A;
    private float B;
    private float C;
    private int D;
    private boolean E;
    private int F;
    private float G;
    private int H;
    private int I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private float f883J;
    private float K;
    private float L;
    private int M;
    private int N;
    private float O;
    private float P;
    private boolean Q;
    private int R;
    private boolean S;
    private boolean T;
    private int U;
    private float V;
    private int W;
    private Context a;
    private boolean a0;
    private ViewPager b;
    private int b0;
    private ArrayList<d> c;
    private int c0;
    private ArrayList<String> d;
    private Rect d0;
    private Rect e0;
    private LinearLayout f;
    private int f0;
    private int g;
    private int g0;
    private float h;
    private int h0;
    private com.yy.weight.tablayout.c i;
    private GradientDrawable i0;
    private Rect j;
    private float j0;
    private Rect k;
    private Paint k0;
    private GradientDrawable l;
    private e l0;
    private Paint m;
    private Paint n;
    private Paint o;
    private Path p;
    private int q;
    private boolean r;
    private boolean s;
    private float t;
    private float u;
    private int v;
    private float w;
    private float x;
    private float y;
    private float z;

    class a implements View.OnClickListener {
        final /* synthetic */ SlidingTabLayout a;

        a(SlidingTabLayout r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            if (SlidingTabLayout.a(this.a) != null) goto L6;
            m.d("SlidingTabLayout", "tabView click mViewPager = null", new Object[0]);
            return;
        L6:
            int r4 = SlidingTabLayout.b(this.a).indexOfChild(r3);
            if (r4 != (-1)) goto L9;
            return;
        L9:
            if (SlidingTabLayout.a(this.a).getCurrentItem() == r4) goto L18;
            if (SlidingTabLayout.c(this.a) == false) goto L13;
            SlidingTabLayout.a(this.a).setCurrentItem(r4, false);
        L15:
            if (SlidingTabLayout.d(this.a) == null) goto L22;
            SlidingTabLayout.d(this.a).o4(r4);
            return;
        L22:
            return;
        L13:
            SlidingTabLayout.a(this.a).setCurrentItem(r4);
            goto L15
        L18:
            if (SlidingTabLayout.d(this.a) == null) goto L24;
            SlidingTabLayout.d(this.a).H7(r4);
            return;
        }
    }

    class b implements ViewTreeObserver.OnPreDrawListener {
        final /* synthetic */ View a;
        final /* synthetic */ d b;
        final /* synthetic */ int c;
        final /* synthetic */ float d;
        final /* synthetic */ float f;
        final /* synthetic */ boolean g;
        final /* synthetic */ SlidingTabLayout h;

        b(SlidingTabLayout r1, View r2, d r3, int r4, float r5, float r6, boolean r7) {
            this.h = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.f = r6;
            this.g = r7;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            SlidingTabLayout.b(this.h).getViewTreeObserver().removeOnPreDrawListener(this);
            int r3 = this.a.getHeight();
            int r4 = this.a.getWidth();
            SlidingTabLayout.f(this.h, this.b, r3, r4, this.c, this.d, this.f, this.g);
            return true;
        }
    }

    private static class c implements ViewTreeObserver.OnPreDrawListener {
        private WeakReference<SlidingTabLayout> a;

        public c(SlidingTabLayout r2) {
            this.a = new WeakReference(r2);
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            WeakReference<SlidingTabLayout> r0 = this.a;
            if (r0 != null) goto L5;
        L7:
            return true;
        L5:
            if (r0.get() == null) goto L7;
            SlidingTabLayout r1 = this.a.get();
            SlidingTabLayout.b(r1).getViewTreeObserver().removeOnPreDrawListener(this);
            SlidingTabLayout.e(r1);
            goto L7
        }
    }

    private class d {
        public ViewGroup a;
        public TextView b;
        public MsgView c;
        public View d;
        public int e;
        public CharSequence f;
        final /* synthetic */ SlidingTabLayout g;

        private d(SlidingTabLayout r1) {
            this.g = r1;
        }

        /* synthetic */ d(SlidingTabLayout r1, a r2) {
            this(r1);
        }
    }

    public SlidingTabLayout(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public SlidingTabLayout(Context r5, AttributeSet r6, int r7) {
        super(r5, r6, r7);
        this.c = new ArrayList(0);
        this.j = new Rect();
        this.k = new Rect();
        this.l = new GradientDrawable();
        this.m = new Paint(1);
        this.n = new Paint(1);
        this.o = new Paint(1);
        this.p = new Path();
        this.q = 0;
        this.t = -1.0f;
        this.u = i(20.0f);
        this.v = i.e("#ffffff");
        this.w = i(2.0f);
        this.D = 80;
        this.F = i.e("#ffffff");
        this.H = 80;
        this.I = i.e("#ffffff");
        this.K = i(12.0f);
        this.L = B(14.0f);
        this.M = i.e("#ffffff");
        this.N = i.e("#AAffffff");
        this.R = 0;
        this.U = -1;
        this.V = 0.0f;
        this.d0 = new Rect();
        this.e0 = new Rect();
        this.f0 = 0;
        this.g0 = -1;
        this.k0 = new Paint(1);
        setFillViewport(true);
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
        this.a = r5;
        YYLinearLayout r2 = new YYLinearLayout(r5);
        this.f = r2;
        r2.setClipChildren(false);
        this.f.setClipToPadding(false);
        addView(this.f, new LinearLayout.LayoutParams(-1, -1));
        s(r5, r6);
        if (this.T == false) goto L6;
        this.f.setGravity(1);
        return;
    }

    private void C(int r13, float r14) {
        float r0 = this.O;
        if (r0 <= 0.0f) goto L115;
        float r2 = this.P;
        if (r2 > 0.0f) goto L7;
        return;
    L7:
        if (r2 == r0) goto L120;
        int r3 = this.f0;
        if (r3 != 0) goto L12;
        return;
    L12:
        float r1 = r0 - r2;
        if (r3 != 1) goto L66;
        int r4 = this.g0;
        if (r4 < 0) goto L21;
        if (Math.abs(r4 - r13) <= 1) goto L19;
        return;
    L19:
        int r5 = this.g0;
    L24:
        int r8 = this.h0;
        if (r8 == (r13 - 1)) goto L27;
        if (r8 != r13) goto L36;
    L38:
        d r9 = k(this.h0);
        if (r9 == null) goto L51;
        TextView r10 = r9.b;
        float r11 = this.O - (r1 * r14);
        r10.setTextSize(0, r11);
        if (this.R != 1) goto L47;
        if (r14 >= 0.6f) goto L45;
        r10.setTextColor(this.M);
        r10.getPaint().setFakeBoldText(true);
        goto L47
    L45:
        r10.setTextColor(this.N);
        r10.getPaint().setFakeBoldText(false);
    L47:
        if (r14 >= 0.15f) goto L49;
        y(this.h0, 1.0f - r14, r11, true);
        goto L51
    L49:
        n(this.h0);
    L51:
        if (r5 != this.h0) goto L53;
        return;
    L53:
        d r12 = k(r5);
        if (r12 == null) goto L66;
        TextView r15 = r12.b;
        float r16 = this.P + (r1 * r14);
        r15.setTextSize(0, r16);
        if (this.R != 1) goto L62;
        if (r14 <= 0.6f) goto L60;
        r15.getPaint().setFakeBoldText(true);
        r15.setTextColor(this.M);
        goto L62
    L60:
        r15.setTextColor(this.N);
        r15.getPaint().setFakeBoldText(false);
    L62:
        if (r14 <= 0.85f) goto L64;
        y(r5, r14, r16, true);
        goto L66
    L64:
        n(r5);
        goto L66
    L36:
        if (r14 != 0.0f) goto L38;
    L28:
        r14 = 1.0f;
        goto L38
    L27:
        if (r14 == 0.0f) goto L28;
        d r17 = k(r8);
        if (r17 == null) goto L32;
        TextView r18 = r17.b;
        r18.setTextSize(0, this.P);
        r18.setTextColor(this.N);
        r18.getPaint().setFakeBoldText(false);
        n(this.h0);
    L32:
        this.h0 = r13;
        goto L38
    L21:
        if (r14 != 0.0f) goto L23;
        r5 = r13;
        goto L24
    L23:
        r5 = r13 + 1;
    L66:
        if (this.f0 != 2) goto L117;
        int r6 = this.g0;
        if (r6 >= 0) goto L70;
        int r7 = r13;
    L74:
        int r19 = this.h0;
        if (r19 != r13) goto L80;
        if (r14 != 0.0f) goto L86;
        r14 = 1.0f;
    L86:
        d r110 = k(this.h0);
        if (r110 == null) goto L99;
        TextView r111 = r110.b;
        float r20 = this.O - ((1.0f - r14) * r1);
        r111.setTextSize(0, r20);
        if (this.R != 1) goto L95;
        if (r14 <= 0.3f) goto L93;
        r111.getPaint().setFakeBoldText(true);
        r111.setTextColor(this.M);
        goto L95
    L93:
        r111.setTextColor(this.N);
        r111.getPaint().setFakeBoldText(false);
    L95:
        if (r14 <= 0.85f) goto L97;
        y(this.h0, r14, r20, true);
        goto L99
    L97:
        n(this.h0);
    L99:
        if (r7 != this.h0) goto L101;
        return;
    L101:
        d r112 = k(r7);
        if (r112 == null) goto L118;
        TextView r113 = r112.b;
        float r21 = 1.0f - r14;
        float r22 = this.P + (r1 * r21);
        r113.setTextSize(0, r22);
        if (this.R != 1) goto L111;
        if (r14 >= 0.3f) goto L108;
        r113.getPaint().setFakeBoldText(true);
        int r23 = this.M;
    L109:
        r113.setTextColor(r23);
        goto L111
    L108:
        r113.getPaint().setFakeBoldText(false);
        r23 = this.N;
    L111:
        if (r14 >= 0.15f) goto L113;
        y(r7, r21, r22, true);
        return;
    L113:
        n(r7);
        return;
    L118:
        return;
    L80:
        if ((r19 - r13) == 1) goto L86;
        d r24 = k(r19);
        if (r24 == null) goto L85;
        TextView r25 = r24.b;
        r25.setTextSize(0, this.P);
        r25.setTextColor(this.N);
        r25.getPaint().setFakeBoldText(false);
        n(this.h0);
    L85:
        this.h0 = r13 + 1;
        goto L86
    L70:
        if (Math.abs(r6 - r13) < 1) goto L72;
        return;
    L72:
        r7 = this.g0;
        goto L74
    L117:
        return;
    L120:
        return;
    }

    private void E() {
        int r1 = 0;
    L4:
        if (r1 >= this.c.size()) goto L64;
        d r2 = this.c.get(r1);
        if (r1 != this.g) goto L8;
        boolean r3 = true;
    L9:
        TextView r5 = r2.b;
        ViewGroup r6 = r2.a;
        if (r6 == null) goto L63;
        if (r5 == null) goto L63;
        if (r3 == false) goto L14;
        int r7 = this.M;
    L15:
        r5.setTextColor(r7);
        r5.setTextSize(0, l(r3));
        if (r3 == false) goto L18;
        int r8 = this.b0;
    L19:
        r5.setBackgroundResource(r8);
        int r9 = (int) this.u;
        int r10 = (int) this.V;
        if (r10 != 0) goto L22;
        r10 = r9;
    L22:
        if (r1 != 0) goto L25;
    L28:
        r6.setPaddingRelative(r10, r6.getPaddingTop(), r9, r6.getPaddingBottom());
        Rect r11 = this.d0;
        r5.setPaddingRelative(r11.left, r11.top, r11.right, r11.bottom);
        ViewGroup.LayoutParams r12 = r5.getLayoutParams();
        if ((r12 instanceof ViewGroup.MarginLayoutParams) == false) goto L32;
        ViewGroup.MarginLayoutParams r13 = (ViewGroup.MarginLayoutParams) r12;
        r13.setMarginStart(this.e0.left);
        r13.setMarginEnd(this.e0.right);
        Rect r14 = this.e0;
        r13.bottomMargin = r14.bottom;
        r13.topMargin = r14.top;
        r5.setLayoutParams(r12);
    L32:
        if (this.U != 0) goto L34;
        TextUtils.TruncateAt r15 = null;
    L35:
        r5.setEllipsize(r15);
        if (this.S == false) goto L38;
        r5.setText(r5.getText().toString().toUpperCase());
    L38:
        int r16 = this.R;
        if (r16 != 2) goto L41;
        r5.setTypeface(Typeface.DEFAULT_BOLD);
    L44:
        if (this.s == false) goto L47;
        r5.setTypeface(Typeface.create("sans-serif-medium", 0));
    L47:
        if (this.R != 1) goto L50;
        if (r3 == false) goto L50;
        r5.getPaint().setFakeBoldText(true);
    L50:
        if (r3 == false) goto L59;
        if (r2.a.getWidth() != 0) goto L54;
    L57:
        this.f.getViewTreeObserver().addOnPreDrawListener(new c(this));
        goto L59
    L54:
        if (getWidth() == 0) goto L57;
        u();
    L59:
        if (this.Q == false) goto L63;
        if (r3 == false) goto L62;
        x(r1);
        goto L63
    L62:
        n(r1);
        goto L63
    L41:
        if (r16 != 0) goto L44;
        r5.getPaint().setFakeBoldText(false);
        goto L44
    L34:
        r15 = TextUtils.TruncateAt.END;
        goto L35
    L25:
        if (r1 != (this.c.size() - 1)) goto L27;
        r9 = 0;
    L27:
        r10 = 0;
        goto L28
    L18:
        r8 = this.c0;
        goto L19
    L14:
        r7 = this.N;
    L63:
        r1 = r1 + 1;
        goto L4
    L8:
        r3 = false;
        goto L9
    }

    static /* synthetic */ ViewPager a(SlidingTabLayout r0) {
        return r0.b;
    }

    static /* synthetic */ LinearLayout b(SlidingTabLayout r0) {
        return r0.f;
    }

    static /* synthetic */ boolean c(SlidingTabLayout r0) {
        return r0.a0;
    }

    static /* synthetic */ e d(SlidingTabLayout r0) {
        return r0.l0;
    }

    static /* synthetic */ void e(SlidingTabLayout r0) {
        r0.u();
    }

    static /* synthetic */ void f(SlidingTabLayout r0, d r1, int r2, int r3, int r4, float r5, float r6, boolean r7) {
        r0.t(r1, r2, r3, r4, r5, r6, r7);
    }

    private void g() {
        d r0 = k(this.g);
        if (r0 != null) goto L5;
        ViewGroup r1 = null;
    L6:
        if (r1 != null) goto L8;
        return;
    L8:
        float r2 = r1.getLeft();
        float r3 = r1.getRight();
        if (this.q != 0) goto L14;
        if (this.E == false) goto L14;
        TextView r4 = r0.b;
        this.k0.setTextSize(l(true));
        this.j0 = ((r3 - r2) - this.k0.measureText(r4.getText().toString())) / 2.0f;
    L14:
        if (this.g >= (this.c.size() - 1)) goto L20;
        d r5 = this.c.get(this.g + 1);
        ViewGroup r6 = r5.a;
        float r7 = r6.getLeft();
        float r8 = r6.getRight();
        float r9 = this.h;
        r2 = r2 + ((r7 - r2) * r9);
        r3 = r3 + (r9 * (r8 - r3));
        if (this.q != 0) goto L20;
        if (this.E == false) goto L20;
        TextView r10 = r5.b;
        this.k0.setTextSize(l(false));
        float r11 = ((r8 - r7) - this.k0.measureText(r10.getText().toString())) / 2.0f;
        float r12 = this.j0;
        this.j0 = r12 + (this.h * (r11 - r12));
    L20:
        Rect r13 = this.j;
        int r14 = (int) r2;
        r13.left = r14;
        int r15 = (int) r3;
        r13.right = r15;
        if (this.q == 0) goto L23;
    L25:
        Rect r16 = this.k;
        r16.left = r14;
        r16.right = r15;
        if (this.x < 0.0f) goto L40;
        float r17 = r1.getLeft() + ((r1.getWidth() - this.x) / 2.0f);
        if (this.g >= (this.c.size() - 1)) goto L31;
        r17 = r17 + ((this.h * (r1.getWidth() + this.c.get(this.g + 1).a.getWidth())) / 2.0f);
    L31:
        Rect r18 = this.j;
        int r19 = (int) r17;
        r18.left = r19;
        r18.right = (int) (r19 + this.x);
        if (this.Q == false) goto L39;
        float r20 = Math.abs(this.h);
        if (r20 > 0.5f) goto L36;
        float r21 = this.x;
        float r22 = (2.0f * r21) * r20;
    L37:
        int r23 = (int) (r21 + r22);
        Rect r24 = this.j;
        r24.right = r24.left + r23;
        return;
    L36:
        r21 = this.x;
        r22 = (2.0f * r21) * (1.0f - r20);
        goto L37
    L39:
        return;
    L40:
        return;
    L23:
        if (this.E == false) goto L25;
        float r25 = this.j0;
        r13.left = (int) ((r2 + r25) - 1.0f);
        r13.right = (int) ((r3 - r25) - 1.0f);
        goto L25
    L5:
        r1 = r0.a;
        goto L6
    }

    private d h(int r6, CharSequence r7) {
        ViewGroup r0 = (ViewGroup) X2CUtils.inflate(getContext(), R.layout.sliding_tablayout_layout_tab, null);
        d r1 = new d(this, null);
        r1.a = r0;
        r1.b = (TextView) r0.findViewById(R.id.tv_tab_title);
        r1.c = (MsgView) r0.findViewById(R.id.rtv_msg_tip);
        r1.d = r0.findViewById(R.id.view_red_point);
        r1.e = r6;
        r1.f = r7;
        TextView r2 = r1.b;
        if (r2 == null) goto L5;
        r2.setText(r7);
    L5:
        TextView r8 = r1.b;
        if (r8 == null) goto L8;
        r8.setAllCaps(this.S);
    L8:
        r0.setOnClickListener(new a(this));
        if (this.t <= 0.0f) goto L12;
        LinearLayout.LayoutParams r9 = new LinearLayout.LayoutParams((int) this.t, -1);
    L15:
        this.f.addView(r0, r6, r9);
        return r1;
    L12:
        if (this.r == false) goto L14;
        r9 = new LinearLayout.LayoutParams(0, -1, 1.0f);
        goto L15
    L14:
        r9 = new LinearLayout.LayoutParams(-2, -1);
        goto L15
    }

    private d k(int r2) {
        if (r2 >= 0) goto L4;
        return null;
    L4:
        if (r2 < this.c.size()) goto L7;
        return null;
    L7:
        return this.c.get(r2);
    }

    private void s(Context r10, AttributeSet r11) {
        if (r11 != null) goto L4;
        return;
    L4:
        TypedArray r12 = r10.obtainStyledAttributes(r11, new int[]{R.attr.tl_divider_color, R.attr.tl_divider_padding, R.attr.tl_divider_width, R.attr.tl_indicator_color, R.attr.tl_indicator_corner_radius, R.attr.tl_indicator_gravity, R.attr.tl_indicator_height, R.attr.tl_indicator_margin_bottom, R.attr.tl_indicator_margin_left, R.attr.tl_indicator_margin_right, R.attr.tl_indicator_margin_top, R.attr.tl_indicator_style, R.attr.tl_indicator_width, R.attr.tl_indicator_width_equal_title, R.attr.tl_tab_centerHorizontal, R.attr.tl_tab_ellipsize, R.attr.tl_tab_padding, R.attr.tl_tab_space_equal, R.attr.tl_tab_start_padding, R.attr.tl_tab_textSize_anim, R.attr.tl_tab_width, R.attr.tl_textAllCaps, R.attr.tl_textBold, R.attr.tl_textMargin, R.attr.tl_textMarginBottom, R.attr.tl_textMarginEnd, R.attr.tl_textMarginStart, R.attr.tl_textMarginTop, R.attr.tl_textPaddingBottom, R.attr.tl_textPaddingEnd, R.attr.tl_textPaddingStart, R.attr.tl_textPaddingTop, R.attr.tl_textSelectBackground, R.attr.tl_textSelectColor, R.attr.tl_textSelectSize, R.attr.tl_textUnselectBackground, R.attr.tl_textUnselectColor, R.attr.tl_textUnselectSize, R.attr.tl_text_roboto_bold, R.attr.tl_textsize, R.attr.tl_underline_color, R.attr.tl_underline_gravity, R.attr.tl_underline_height});
        int r13 = r12.getInt(11, 0);
        this.q = r13;
        if (r13 != 2) goto L7;
        String r14 = "#4B6A87";
    L8:
        this.v = r12.getColor(3, i.e(r14));
        int r1 = this.q;
        if (r1 != 1) goto L11;
        float r2 = 4.0f;
    L15:
        this.w = r12.getDimension(6, i(r2));
        if (this.q != 1) goto L18;
        float r3 = 10.0f;
    L19:
        this.x = r12.getDimension(12, i(r3));
        if (this.q != 2) goto L22;
        float r4 = -1.0f;
    L23:
        this.y = r12.getDimension(4, i(r4));
        this.z = r12.getDimension(8, 0.0f);
        float r8 = 7.0f;
        if (this.q != 2) goto L26;
        float r5 = 7.0f;
    L27:
        this.A = r12.getDimension(10, i(r5));
        this.B = r12.getDimension(9, 0.0f);
        if (this.q == 2) goto L31;
        r8 = 0.0f;
    L31:
        this.C = r12.getDimension(7, i(r8));
        this.D = r12.getInt(5, 80);
        this.E = r12.getBoolean(13, false);
        this.F = r12.getColor(40, i.e("#ffffff"));
        this.G = r12.getDimension(42, 0.0f);
        this.H = r12.getInt(41, 80);
        this.I = r12.getColor(0, i.e("#ffffff"));
        this.f883J = r12.getDimension(2, 0.0f);
        this.K = r12.getDimension(1, i(12.0f));
        this.L = r12.getDimension(39, B(14.0f));
        this.O = r12.getDimension(34, 0.0f);
        this.P = r12.getDimension(37, 0.0f);
        this.b0 = r12.getResourceId(32, 0);
        this.c0 = r12.getResourceId(35, 0);
        this.Q = r12.getBoolean(19, false);
        this.M = r12.getColor(33, i.e("#ffffff"));
        this.N = r12.getColor(36, i.e("#AAffffff"));
        this.R = r12.getInt(22, 0);
        this.S = r12.getBoolean(21, false);
        this.T = r12.getBoolean(14, false);
        this.d0.left = r12.getDimensionPixelSize(30, 0);
        this.d0.right = r12.getDimensionPixelSize(29, 0);
        this.d0.top = r12.getDimensionPixelSize(31, 0);
        this.d0.bottom = r12.getDimensionPixelSize(28, 0);
        this.e0.left = r12.getDimensionPixelSize(26, 0);
        this.e0.right = r12.getDimensionPixelSize(25, 0);
        this.e0.top = r12.getDimensionPixelSize(27, 0);
        this.e0.bottom = r12.getDimensionPixelSize(24, 0);
        this.r = r12.getBoolean(17, false);
        this.s = r12.getBoolean(38, false);
        this.t = r12.getDimension(20, -1.0f);
        this.U = r12.getInt(15, -1);
        if (this.r == false) goto L34;
    L37:
        float r0 = 0.0f;
    L38:
        this.u = r12.getDimension(16, r0);
        float r15 = r12.getDimension(18, i(15.0f));
        this.V = r15;
        if (r15 > 0.0f) goto L41;
        this.V = this.u;
    L41:
        r12.recycle();
        return;
    L34:
        if (this.t > 0.0f) goto L37;
        r0 = i(20.0f);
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

    private void t(d r3, int r4, int r5, int r6, float r7, float r8, boolean r9) {
        if (r6 == this.g) goto L6;
        if (r9 == true) goto L6;
        return;
    L6:
        TextView r10 = r3.b;
        MsgView r11 = r3.c;
        r11.setOnlyBackgrounp(true);
        if (this.i0 != null) goto L9;
        GradientDrawable r0 = new GradientDrawable();
        this.i0 = r0;
        r0.setShape(1);
        this.i0.setColor(i.e("#ffc102"));
    L9:
        r11.setBackground(this.i0);
        if (r11.getVisibility() == 0) goto L12;
        r11.setVisibility(0);
    L12:
        int r12 = (int) (i(16.0f) * r7);
        this.k0.setTextSize(r8);
        float r13 = this.k0.measureText(r10.getText().toString());
        float r14 = this.k0.descent() - this.k0.ascent();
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

    private void u() {
        d r0 = k(this.g);
        if (r0 != null) goto L6;
        return;
    L6:
        if (this.g != 0) goto L8;
        int r1 = this.f.getPaddingStart();
    L9:
        int r3 = ((int) (this.h * r0.a.getWidth())) + r1;
        int r2 = r0.a.getLeft() + r3;
        if (this.g > 0) goto L12;
        if (r3 > 0) goto L12;
    L14:
        if (r2 == this.W) goto L17;
        this.W = r2;
        scrollTo(r2, 0);
        return;
    L17:
        return;
    L12:
        int r4 = r2 - ((getWidth() / 2) - getPaddingLeft());
        g();
        Rect r5 = this.k;
        r2 = r4 + ((r5.right - r5.left) / 2);
        goto L14
    L8:
        r1 = 0;
        goto L9
    }

    private void x(int r4) {
        y(r4, 1.0f, this.O, false);
    }

    private void y(int r11, float r12, float r13, boolean r14) {
        if (this.Q == true) goto L5;
        return;
    L5:
        d r4 = k(r11);
        if (r4 != null) goto L8;
        return;
    L8:
        ViewGroup r3 = r4.a;
        if (r3 != null) goto L11;
        return;
    L11:
        int r0 = r3.getHeight();
        int r5 = r3.getWidth();
        if (r0 == 0) goto L16;
        if (r5 == 0) goto L16;
        t(r4, r0, r5, r11, r12, r13, r14);
        return;
    L16:
        this.f.getViewTreeObserver().addOnPreDrawListener(new b(this, r3, r4, r11, r12, r13, r14));
    }

    public void A(int r2) {
        if (r2 < this.c.size()) goto L5;
        r2 = this.c.size() - 1;
    L5:
        d r3 = k(r2);
        if (r3 != null) goto L8;
        View r4 = null;
    L9:
        if (r4 == null) goto L12;
        r4.setVisibility(0);
        return;
    L12:
        return;
    L8:
        r4 = r3.d;
        goto L9
    }

    protected int B(float r3) {
        if (isInEditMode() == false) goto L8;
        float r0 = 160.0f;
    L6:
        return (int) ((r3 * r0) + 0.5f);
    L8:
        if (this.a != null) goto L10;
        this.a = g.b;
    L10:
        r0 = this.a.getResources().getDisplayMetrics().scaledDensity;
        goto L6
    }

    public void D(int r8) {
        int r1 = 0;
    L4:
        if (r1 >= this.c.size()) goto L36;
        d r2 = this.c.get(r1);
        if (r1 != r8) goto L8;
        boolean r4 = true;
    L9:
        TextView r3 = r2.b;
        if (r3 == null) goto L35;
        if (r4 == false) goto L13;
        int r5 = this.M;
    L14:
        r3.setTextColor(r5);
        if (this.R != 1) goto L17;
        r3.getPaint().setFakeBoldText(r4);
    L17:
        float r6 = this.O;
        if (r6 == 0.0f) goto L25;
        float r7 = this.P;
        if (r7 == 0.0f) goto L25;
        if (r4 == true) goto L26;
        r6 = r7;
    L26:
        r3.setTextSize(0, r6);
        if (r4 == false) goto L29;
        int r9 = this.b0;
    L30:
        r3.setBackgroundResource(r9);
        if (this.Q == false) goto L35;
        if (r4 == false) goto L34;
        x(r1);
        goto L35
    L34:
        n(r1);
        goto L35
    L29:
        r9 = this.c0;
    L25:
        r6 = this.L;
        goto L26
    L13:
        r5 = this.N;
    L35:
        r1 = r1 + 1;
        goto L4
    L8:
        r4 = false;
        goto L9
    L36:
        com.yy.weight.tablayout.c r0 = this.i;
        if (r0 == null) goto L45;
        r0.a(r8);
        return;
    }

    public int getCurrentTab() {
        return this.g;
    }

    public int getDividerColor() {
        return this.I;
    }

    public float getDividerPadding() {
        return this.K;
    }

    public float getDividerWidth() {
        return this.f883J;
    }

    public int getIndicatorColor() {
        return this.v;
    }

    public float getIndicatorCornerRadius() {
        return this.y;
    }

    public float getIndicatorHeight() {
        return this.w;
    }

    public float getIndicatorMarginBottom() {
        return this.C;
    }

    public float getIndicatorMarginLeft() {
        return this.z;
    }

    public float getIndicatorMarginRight() {
        return this.B;
    }

    public float getIndicatorMarginTop() {
        return this.A;
    }

    public int getIndicatorStyle() {
        return this.q;
    }

    public float getIndicatorWidth() {
        return this.x;
    }

    public int getTabCount() {
        return this.c.size();
    }

    public float getTabPadding() {
        return this.u;
    }

    public float getTabStartPadding() {
        return this.V;
    }

    public float getTabWidth() {
        return this.t;
    }

    public int getTextBold() {
        return this.R;
    }

    public int getTextSelectColor() {
        return this.M;
    }

    public int getTextUnselectColor() {
        return this.N;
    }

    public int getUnderlineColor() {
        return this.F;
    }

    public float getUnderlineHeight() {
        return this.G;
    }

    protected int i(float r3) {
        if (isInEditMode() == false) goto L8;
        float r0 = 160.0f;
    L6:
        return (int) ((r3 * r0) + 0.5f);
    L8:
        if (this.a != null) goto L10;
        this.a = g.b;
    L10:
        r0 = this.a.getResources().getDisplayMetrics().density;
        goto L6
    }

    public MsgView j(int r2) {
        if (r2 < this.c.size()) goto L5;
        r2 = this.c.size() - 1;
    L5:
        d r3 = k(r2);
        if (r3 != null) goto L9;
        return null;
    L9:
        return r3.c;
    }

    public float l(boolean r4) {
        float r0 = this.P;
        if (r0 <= 0.0f) goto L10;
        float r2 = this.O;
        if (r2 <= 0.0f) goto L10;
        if (r4 == false) goto L8;
        return r2;
    L8:
        return r0;
    L10:
        return this.L;
    }

    public TextView m(int r1) {
        d r2 = k(r1);
        if (r2 != null) goto L6;
        return null;
    L6:
        return r2.b;
    }

    public void n(int r2) {
        if (r2 < this.c.size()) goto L5;
        r2 = this.c.size() - 1;
    L5:
        d r3 = k(r2);
        if (r3 != null) goto L8;
        MsgView r4 = null;
    L9:
        if (r4 == null) goto L12;
        r4.setVisibility(8);
        return;
    L12:
        return;
    L8:
        r4 = r3.c;
        goto L9
    }

    public void o(int r2) {
        if (r2 < this.c.size()) goto L5;
        r2 = this.c.size() - 1;
    L5:
        d r3 = k(r2);
        if (r3 != null) goto L8;
        View r4 = null;
    L9:
        if (r4 == null) goto L12;
        r4.setVisibility(8);
        return;
    L12:
        return;
    L8:
        r4 = r3.d;
        goto L9
    }

    @Override // android.view.View
    protected void onDraw(Canvas r12) {
        super.onDraw(r12);
        if (isInEditMode() == false) goto L5;
        return;
    L5:
        if (this.c.size() <= 0) goto L51;
        int r6 = getHeight();
        int r7 = getPaddingLeft();
        float r0 = this.f883J;
        if (r0 <= 0.0f) goto L14;
        this.n.setStrokeWidth(r0);
        this.n.setColor(this.I);
        int r10 = 0;
    L11:
        if (r10 >= (this.c.size() - 1)) goto L14;
        ViewGroup r1 = this.c.get(r10).a;
        r12.drawLine(r1.getRight() + r7, this.K, r1.getRight() + r7, r6 - this.K, this.n);
        r10 = r10 + 1;
    L14:
        if (this.G <= 0.0f) goto L20;
        this.m.setColor(this.F);
        float r2 = r7;
        if (this.H != 80) goto L18;
        float r4 = r6;
        float r3 = r4 - this.G;
        float r5 = this.f.getWidth() + r7;
    L19:
        r12.drawRect(r2, r3, r5, r4, this.m);
        goto L20
    L18:
        r3 = 0.0f;
        r5 = this.f.getWidth() + r7;
        r4 = this.G;
    L20:
        g();
        int r8 = this.q;
        if (r8 == 1) goto L23;
        if (r8 != 2) goto L38;
        if (this.w >= 0.0f) goto L29;
        this.w = (r6 - this.A) - this.C;
    L29:
        float r9 = this.w;
        if (r9 <= 0.0f) goto L49;
        float r11 = this.y;
        if (r11 >= 0.0f) goto L34;
    L35:
        this.y = r9 / 2.0f;
    L36:
        this.l.setColor(this.v);
        GradientDrawable r13 = this.l;
        int r14 = ((int) this.z) + r7;
        Rect r15 = this.j;
        int r16 = r14 + r15.left;
        float r17 = this.A;
        r13.setBounds(r16, (int) r17, (int) ((r7 + r15.right) - this.B), (int) (r17 + this.w));
    L43:
        this.l.setCornerRadius(this.y);
        this.l.draw(r12);
        return;
    L34:
        if (r11 <= (r9 / 2.0f)) goto L36;
    L49:
        return;
    L38:
        if (this.w <= 0.0f) goto L50;
        this.l.setColor(this.v);
        if (this.D != 80) goto L42;
        GradientDrawable r18 = this.l;
        int r19 = ((int) this.z) + r7;
        Rect r20 = this.j;
        int r21 = r19 + r20.left;
        int r22 = r6 - ((int) this.w);
        float r23 = this.C;
        r18.setBounds(r21, r22 - ((int) r23), (r7 + r20.right) - ((int) this.B), r6 - ((int) r23));
        goto L43
    L42:
        GradientDrawable r24 = this.l;
        int r25 = ((int) this.z) + r7;
        Rect r26 = this.j;
        int r27 = r25 + r26.left;
        float r28 = this.A;
        r24.setBounds(r27, (int) r28, (r7 + r26.right) - ((int) this.B), ((int) this.w) + ((int) r28));
        goto L43
    L50:
        return;
    L23:
        if (this.w <= 0.0f) goto L47;
        this.o.setColor(this.v);
        this.p.reset();
        float r29 = r6;
        this.p.moveTo(this.j.left + r7, r29);
        Path r30 = this.p;
        Rect r31 = this.j;
        r30.lineTo(((r31.left + r31.right) / 2) + r7, r29 - this.w);
        this.p.lineTo(r7 + this.j.right, r29);
        this.p.close();
        r12.drawPath(this.p, this.o);
        return;
    L47:
        return;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int r1) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int r3, float r4, int r5) {
        if (this.f0 == 0) goto L5;
    L11:
        this.g = r3;
        if (e0.f() == false) goto L14;
        float r6 = r4;
    L15:
        this.h = r6;
        C(r3, r4);
        u();
        invalidate();
        if (r4 != 0.0f) goto L19;
        D(r3);
        this.f0 = 0;
        this.g0 = -1;
        return;
    L19:
        return;
    L14:
        r6 = -r4;
        goto L15
    L5:
        if (r4 <= 0.0f) goto L11;
        int r7 = this.g;
        if (r3 < r7) goto L9;
        int r1 = 1;
    L10:
        this.f0 = r1;
        this.h0 = r7;
        goto L11
    L9:
        r1 = 2;
        goto L10
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int r2) {
        if (this.f0 != 0) goto L6;
        this.g0 = r2;
        return;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    protected void onRestoreInstanceState(Parcelable r2) {
        if ((r2 instanceof Bundle) == false) goto L9;
        Bundle r3 = (Bundle) r2;
        this.g = r3.getInt("mCurrentTab");
        r2 = r3.getParcelable("instanceState");
        if (this.g == 0) goto L9;
        if (this.f.getChildCount() <= 0) goto L9;
        D(this.g);
        u();
    L9:
        super.onRestoreInstanceState(r2);
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    protected Parcelable onSaveInstanceState() {
        Bundle r0 = new Bundle();
        r0.putParcelable("instanceState", super.onSaveInstanceState());
        r0.putInt("mCurrentTab", this.g);
        return r0;
    }

    public boolean p(int r3) {
        if (r3 < this.c.size()) goto L5;
        r3 = this.c.size() - 1;
    L5:
        d r4 = k(r3);
        if (r4 != null) goto L8;
        View r5 = null;
    L10:
        if (r5 != null) goto L12;
        return false;
    L12:
        if (r5.getVisibility() == 0) goto L17;
        return false;
    L17:
        return true;
    L8:
        r5 = r4.d;
        goto L10
    }

    public boolean q() {
        return this.r;
    }

    public void r() {
        this.f.removeAllViews();
        this.c.clear();
        ViewPager r0 = this.b;
        int r1 = 0;
        if (r0 != null) goto L5;
    L19:
        m.d("SlidingTabLayout", "notifyDataSetChanged mViewPager = null", new Object[0]);
        return;
    L5:
        if (r0.getAdapter() == null) goto L19;
        ArrayList<String> r2 = this.d;
        if (r2 != null) goto L10;
        int r3 = this.b.getAdapter().getCount();
    L11:
        if (r1 >= r3) goto L17;
        ArrayList<String> r4 = this.d;
        if (r4 != null) goto L15;
        String r5 = this.b.getAdapter().getPageTitle(r1);
    L16:
        d r6 = h(r1, r5);
        this.c.add(r6);
        r1 = r1 + 1;
        goto L11
    L15:
        r5 = r4.get(r1);
        goto L16
    L17:
        E();
        return;
    L10:
        r3 = r2.size();
        goto L11
    }

    public void setCurrentTab(int r3) {
        ViewPager r0 = this.b;
        if (r0 != null) goto L6;
        m.d("SlidingTabLayout", "setCurrentTab mViewPager = null", new Object[0]);
        return;
    L6:
        this.g = r3;
        r0.setCurrentItem(r3);
    }

    public void setDividerColor(int r1) {
        this.I = r1;
        invalidate();
    }

    public void setDividerPadding(float r1) {
        this.K = i(r1);
        invalidate();
    }

    public void setDividerWidth(float r1) {
        this.f883J = i(r1);
        invalidate();
    }

    public void setIndicatorColor(int r1) {
        this.v = r1;
        invalidate();
    }

    public void setIndicatorCornerRadius(float r1) {
        this.y = r1;
        invalidate();
    }

    public void setIndicatorGravity(int r1) {
        this.D = r1;
        invalidate();
    }

    public void setIndicatorHeight(float r1) {
        this.w = r1;
        invalidate();
    }

    public void setIndicatorMarginBottom(float r1) {
        this.C = r1;
        invalidate();
    }

    public void setIndicatorMarginLeft(float r1) {
        this.z = r1;
        invalidate();
    }

    public void setIndicatorMarginRight(float r1) {
        this.B = r1;
        invalidate();
    }

    public void setIndicatorMarginTop(float r1) {
        this.A = r1;
        invalidate();
    }

    public void setIndicatorStyle(int r1) {
        this.q = r1;
        invalidate();
    }

    public void setIndicatorWidth(float r1) {
        this.x = r1;
        invalidate();
    }

    public void setIndicatorWidthEqualTitle(boolean r1) {
        this.E = r1;
        invalidate();
    }

    public void setOnTabPositionChangedListener(com.yy.weight.tablayout.c r1) {
        this.i = r1;
    }

    public void setOnTabSelectListener(e r1) {
        this.l0 = r1;
    }

    public void setSnapOnTabClick(boolean r1) {
        this.a0 = r1;
    }

    public void setTabCenterHorizontal(boolean r2) {
        this.T = r2;
        if (r2 == false) goto L6;
        this.f.setGravity(1);
        return;
    }

    public void setTabPadding(float r1) {
        this.u = r1;
        E();
    }

    public void setTabSpaceEqual(boolean r1) {
        this.r = r1;
        E();
    }

    public void setTabStartPadding(float r1) {
        this.V = r1;
        E();
    }

    public void setTabWidth(float r1) {
        this.t = i(r1);
        E();
    }

    public void setTextAllCaps(boolean r1) {
        this.S = r1;
        E();
    }

    public void setTextBold(int r1) {
        this.R = r1;
        E();
    }

    public void setTextFont(FontUtils.FontType r4) {
        int r0 = 0;
    L4:
        if (r0 >= this.c.size()) goto L9;
        TextView r1 = this.c.get(r0).b;
        if (r1 == null) goto L8;
        r1.setTypeface(FontUtils.b(r4));
    L8:
        r0 = r0 + 1;
        goto L4
    }

    public void setTextMarginBottom(int r2) {
        this.e0.bottom = r2;
        E();
    }

    public void setTextMarginEnd(int r2) {
        this.e0.right = r2;
        E();
    }

    public void setTextMarginStart(int r2) {
        this.e0.left = r2;
        E();
    }

    public void setTextMarginTop(int r2) {
        this.e0.top = r2;
        E();
    }

    public void setTextPaddingBottom(int r2) {
        this.d0.bottom = r2;
        E();
    }

    public void setTextPaddingEnd(int r2) {
        this.d0.right = r2;
        E();
    }

    public void setTextPaddingStart(int r2) {
        this.d0.left = r2;
        E();
    }

    public void setTextPaddingTop(int r2) {
        this.d0.top = r2;
        E();
    }

    public void setTextSelectBackground(int r1) {
        this.b0 = r1;
        E();
    }

    public void setTextSelectColor(int r1) {
        this.M = r1;
        E();
    }

    public void setTextSelectSize(float r1) {
        this.O = r1;
        E();
    }

    public void setTextSize(float r1) {
        this.L = r1;
        E();
    }

    public void setTextUnSelectSize(float r1) {
        this.P = r1;
        E();
    }

    public void setTextUnselectBackground(int r1) {
        this.c0 = r1;
        E();
    }

    public void setTextUnselectColor(int r1) {
        this.N = r1;
        E();
    }

    public void setUnderlineColor(int r1) {
        this.F = r1;
        invalidate();
    }

    public void setUnderlineGravity(int r1) {
        this.H = r1;
        invalidate();
    }

    public void setUnderlineHeight(float r1) {
        this.G = i(r1);
        invalidate();
    }

    public void setViewPager(ViewPager r2) {
        if (r2 == null) goto L8;
        if (r2.getAdapter() == null) goto L8;
        this.b = r2;
        r2.removeOnPageChangeListener(this);
        this.b.addOnPageChangeListener(this);
        this.g = 0;
        r();
        return;
    L8:
        throw new IllegalStateException("ViewPager or ViewPager adapter can not be NULL !");
    }

    public void v(int r2, boolean r3) {
        ViewPager r0 = this.b;
        if (r0 != null) goto L6;
        m.d("SlidingTabLayout", "setCurrentTab mViewPager = null", new Object[0]);
        return;
    L6:
        this.g = r2;
        r0.setCurrentItem(r2, r3);
    }

    public void w(YYViewPager r3, String[] r4) {
        if (r3 == null) goto L17;
        if (r3.getAdapter() == null) goto L17;
        if (r4 == null) goto L15;
        if (r4.length == 0) goto L15;
        if (r4.length != r3.getAdapter().getCount()) goto L13;
        this.b = r3;
        ArrayList<String> r5 = new ArrayList(r4.length);
        this.d = r5;
        Collections.addAll(r5, r4);
        this.b.removeOnPageChangeListener(this);
        this.b.addOnPageChangeListener(this);
        r();
        return;
    L13:
        throw new IllegalStateException("Titles length must be the same as the page count !");
    L15:
        throw new IllegalStateException("Titles can not be EMPTY !");
    L17:
        throw new IllegalStateException("ViewPager or ViewPager adapter can not be NULL !");
    }

    public void z(int r2, int r3) {
        if (r3 > 0) goto L5;
        A(r2);
        return;
    L5:
        if (r2 < this.c.size()) goto L7;
        r2 = this.c.size() - 1;
    L7:
        d r4 = k(r2);
        if (r4 != null) goto L10;
        MsgView r5 = null;
    L11:
        if (r5 != null) goto L13;
        return;
    L13:
        if (r5.getVisibility() == 0) goto L22;
        r5.setVisibility(0);
        if (r3 <= 0) goto L17;
        String r6 = String.valueOf(r3);
    L18:
        r5.setText(r6);
        return;
    L17:
        r6 = "";
        goto L18
    L22:
        return;
    L10:
        r5 = r4.c;
        goto L11
    }
}
