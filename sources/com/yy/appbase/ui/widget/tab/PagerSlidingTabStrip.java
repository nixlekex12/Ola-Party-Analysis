package com.yy.appbase.ui.widget.tab;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageButton;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.w0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public class PagerSlidingTabStrip extends HorizontalScrollView {
    private static final int[] n0 = null;
    private int A;
    private int B;
    private int C;
    private int D;
    private int E;
    private int F;
    private float G;
    private float H;
    private int I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f882J;
    private int K;
    private int L;
    private int M;
    private Typeface N;
    private int O;
    private int P;
    private boolean Q;
    private int R;
    private e S;
    private g T;
    private Locale U;
    private Context V;
    private boolean W;
    private final m a;
    private boolean a0;
    public n b;
    private boolean b0;
    k c;
    private int c0;
    List<Map<String, View>> d;
    private j d0;
    private boolean e0;
    private LinearLayout.LayoutParams f;
    private i f0;
    private LinearLayout.LayoutParams g;
    private i g0;
    private LinearLayout.LayoutParams h;
    private float h0;
    private LinearLayout i;
    private State i0;
    private ViewPager j;
    private l j0;
    private int k;
    LinearLayout.LayoutParams k0;
    private int l;
    LinearLayout.LayoutParams l0;
    private float m;
    private boolean m0;
    private int n;
    private Paint o;
    private Paint p;
    private RectF q;
    private int r;
    private int s;
    private int t;
    private boolean u;
    private boolean v;
    private boolean w;
    private boolean x;
    private int y;
    private int z;

    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = null;
        int currentPosition;

        class a implements Parcelable.Creator<SavedState> {
            a() {
            }

            public SavedState a(Parcel r3) {
                return new SavedState(r3, null);
            }

            public SavedState[] b(int r1) {
                return new SavedState[r1];
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ SavedState createFromParcel(Parcel r1) {
                return a(r1);
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ SavedState[] newArray(int r1) {
                return b(r1);
            }
        }

        static {
            CREATOR = new a();
        }

        private SavedState(Parcel r1) {
            super(r1);
            this.currentPosition = r1.readInt();
        }

        /* synthetic */ SavedState(Parcel r1, a r2) {
            this(r1);
        }

        public SavedState(Parcelable r1) {
            super(r1);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel r1, int r2) {
            super.writeToParcel(r1, r2);
            r1.writeInt(this.currentPosition);
        }
    }

    private static final enum State extends Enum<State> {
        private static final /* synthetic */ State[] $VALUES = null;
        public static final State GOING_LEFT = null;
        public static final State GOING_RIGHT = null;
        public static final State IDLE = null;

        static {
            State r0 = new State("IDLE", 0);
            IDLE = r0;
            State r1 = new State("GOING_LEFT", 1);
            GOING_LEFT = r1;
            State r3 = new State("GOING_RIGHT", 2);
            GOING_RIGHT = r3;
            $VALUES = new State[]{r0, r1, r3};
        }

        private State(String r1, int r2) {
            super(r1, r2);
        }

        public static State valueOf(String r1) {
            return (State) Enum.valueOf(State.class, r1);
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }
    }

    class a implements i {
        final /* synthetic */ PagerSlidingTabStrip a;

        a(PagerSlidingTabStrip r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.widget.tab.PagerSlidingTabStrip.i
        public float a(int r3) {
            return TypedValue.applyDimension(2, 14.0f, this.a.getResources().getDisplayMetrics());
        }
    }

    class b implements i {
        final /* synthetic */ PagerSlidingTabStrip a;

        b(PagerSlidingTabStrip r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.widget.tab.PagerSlidingTabStrip.i
        public float a(int r3) {
            float r4 = PagerSlidingTabStrip.a(this.a, r3).width();
            if (r4 == (-1.0f)) goto L6;
            return r4;
        L6:
            return TypedValue.applyDimension(2, 14.0f, this.a.getResources().getDisplayMetrics());
        }
    }

    class c implements Runnable {
        final /* synthetic */ PagerSlidingTabStrip a;

        c(PagerSlidingTabStrip r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (PagerSlidingTabStrip.p(this.a) != null) goto L5;
            return;
        L5:
            if (PagerSlidingTabStrip.p(this.a).getChildCount() > 1) goto L7;
            return;
        L7:
            if (PagerSlidingTabStrip.p(this.a).getWidth() <= w0.j(com.yy.base.g.b)) goto L12;
            PagerSlidingTabStrip r0 = this.a;
            PagerSlidingTabStrip.w(r0, PagerSlidingTabStrip.p(r0).getChildAt(0), 0, 0);
            PagerSlidingTabStrip r1 = this.a;
            PagerSlidingTabStrip.w(r1, PagerSlidingTabStrip.p(r1).getChildAt(PagerSlidingTabStrip.p(this.a).getChildCount() - 1), 0, 0);
            return;
        }
    }

    class d implements View.OnClickListener {
        final /* synthetic */ int a;
        final /* synthetic */ PagerSlidingTabStrip b;

        d(PagerSlidingTabStrip r1, int r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            int r4 = PagerSlidingTabStrip.x(this.b).getCurrentItem();
            int r0 = this.a;
            if (r4 != r0) goto L8;
            k r5 = this.b.c;
            if (r5 == null) goto L8;
            r5.a(r0);
        L8:
            if (PagerSlidingTabStrip.y(this.b) == null) goto L11;
            PagerSlidingTabStrip.y(this.b).a(this.a, PagerSlidingTabStrip.x(this.b).getCurrentItem());
        L11:
            if (PagerSlidingTabStrip.x(this.b) == null) goto L13;
            PagerSlidingTabStrip.x(this.b).setCurrentItem(this.a, PagerSlidingTabStrip.z(this.b));
        L13:
            PagerSlidingTabStrip.A(this.b, this.a);
            PagerSlidingTabStrip.B(this.b, this.a, 0);
        }
    }

    public interface e {
        void a(int r1, boolean r2, View r3);
    }

    public interface f {
        View a(int r1);
    }

    public interface g {
    }

    public interface h {
        int a(int r1);
    }

    public interface i {
        float a(int r1);
    }

    private static class j implements ViewTreeObserver.OnGlobalLayoutListener {
        private WeakReference<PagerSlidingTabStrip> a;

        public j(PagerSlidingTabStrip r2) {
            this.a = new WeakReference(r2);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        @SuppressLint({"NewApi"})
        public void onGlobalLayout() {
            WeakReference<PagerSlidingTabStrip> r0 = this.a;
            if (r0 == null) goto L8;
            PagerSlidingTabStrip r1 = r0.get();
            if (r1 == null) goto L9;
            r1.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            PagerSlidingTabStrip.C(r1);
            return;
        L9:
            return;
        }
    }

    public interface k {
        void a(int r1);
    }

    public interface l {
        void a(int r1, int r2);
    }

    private class m implements ViewPager.OnPageChangeListener {
        final /* synthetic */ PagerSlidingTabStrip a;

        private m(PagerSlidingTabStrip r1) {
            this.a = r1;
        }

        /* synthetic */ m(PagerSlidingTabStrip r1, a r2) {
            this(r1);
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int r5) {
            if (PagerSlidingTabStrip.l(this.a) == false) goto L6;
            if (r5 != 0) goto L6;
            PagerSlidingTabStrip.k(this.a, true);
            PagerSlidingTabStrip r0 = this.a;
            PagerSlidingTabStrip.B(r0, PagerSlidingTabStrip.x(r0).getCurrentItem(), 0);
            PagerSlidingTabStrip.d(this.a, true);
        L6:
            n r1 = this.a.b;
            if (r1 == null) goto L10;
            r1.onPageScrollStateChanged(r5);
            return;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int r8, float r9, int r10) {
            PagerSlidingTabStrip.A(this.a, r8);
            PagerSlidingTabStrip.b(this.a, r9);
            int r1 = 0;
            if (PagerSlidingTabStrip.c(this.a) == false) goto L38;
            State r0 = PagerSlidingTabStrip.e(this.a);
            State r2 = State.IDLE;
            if (r0 != r2) goto L14;
            if (r9 <= 0.0f) goto L14;
            PagerSlidingTabStrip r3 = this.a;
            PagerSlidingTabStrip.h(r3, PagerSlidingTabStrip.x(r3).getCurrentItem());
            PagerSlidingTabStrip r4 = this.a;
            if (r8 != PagerSlidingTabStrip.g(r4)) goto L11;
            State r5 = State.GOING_RIGHT;
        L12:
            PagerSlidingTabStrip.f(r4, r5);
            goto L14
        L11:
            r5 = State.GOING_LEFT;
        L14:
            if (r8 != PagerSlidingTabStrip.g(this.a)) goto L16;
            boolean r6 = true;
        L17:
            State r7 = PagerSlidingTabStrip.e(this.a);
            State r11 = State.GOING_RIGHT;
            if (r7 != r11) goto L22;
            if (r6 == true) goto L22;
            PagerSlidingTabStrip.f(this.a, State.GOING_LEFT);
        L26:
            if (PagerSlidingTabStrip.i(this.a, r9) == false) goto L28;
            float r12 = 0.0f;
        L29:
            View r13 = PagerSlidingTabStrip.p(this.a).getChildAt(r8);
            View r14 = PagerSlidingTabStrip.p(this.a).getChildAt(r8 + 1);
            if (r12 != 0.0f) goto L33;
            PagerSlidingTabStrip.f(this.a, r2);
        L33:
            if (PagerSlidingTabStrip.j(this.a) == false) goto L35;
            this.a.H(r13, r14, r12, r8);
        L35:
            View r15 = PagerSlidingTabStrip.p(this.a).getChildAt(r8);
            if (r15 != null) goto L40;
        L41:
            PagerSlidingTabStrip.B(this.a, r8, (int) (r1 * r9));
            this.a.invalidate();
            n r16 = this.a.b;
            if (r16 == null) goto L45;
            r16.onPageScrolled(r8, r9, r10);
            return;
        L45:
            return;
        L40:
            r1 = r15.getWidth();
            goto L41
        L28:
            r12 = r9;
        L22:
            if (PagerSlidingTabStrip.e(this.a) != State.GOING_LEFT) goto L26;
            if (r6 == false) goto L26;
            PagerSlidingTabStrip.f(this.a, r11);
            goto L26
        L16:
            r6 = false;
            goto L17
        L38:
            r15 = PagerSlidingTabStrip.p(this.a).getChildAt(r8);
            if (r15 == null) goto L41;
            goto L40
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r8) {
            int r0 = PagerSlidingTabStrip.m(this.a);
            PagerSlidingTabStrip.n(this.a, r8);
            if (PagerSlidingTabStrip.l(this.a) == false) goto L5;
            PagerSlidingTabStrip.o(this.a);
            PagerSlidingTabStrip.k(this.a, false);
        L23:
            n r1 = this.a.b;
            if (r1 == null) goto L30;
            r1.a(r0, r8);
            return;
        L30:
            return;
        L5:
            int r2 = 0;
        L6:
            boolean r4 = true;
            if (r2 > (PagerSlidingTabStrip.q(this.a) - 1)) goto L23;
            View r3 = PagerSlidingTabStrip.p(this.a).getChildAt(r2).findViewById(R.id.tab_content);
            if ((r3 instanceof TextView) == false) goto L16;
            TextView r5 = (TextView) r3;
            PagerSlidingTabStrip r6 = this.a;
            if (r2 != r8) goto L13;
            r5.setTextColor(PagerSlidingTabStrip.r(r6));
            int r7 = PagerSlidingTabStrip.s(this.a);
        L14:
            r5.setTextSize(0, r7);
            goto L16
        L13:
            r5.setTextColor(PagerSlidingTabStrip.t(r6));
            r7 = PagerSlidingTabStrip.u(this.a);
        L16:
            if (PagerSlidingTabStrip.v(this.a) == null) goto L22;
            e r9 = PagerSlidingTabStrip.v(this.a);
            if (r2 == r8) goto L21;
            r4 = false;
        L21:
            r9.a(r2, r4, r3);
        L22:
            r2 = r2 + 1;
            goto L6
        }
    }

    public interface n {
        void a(int r1, int r2);

        void onPageScrollStateChanged(int r1);

        void onPageScrolled(int r1, float r2, int r3);
    }

    static {
        n0 = new int[]{android.R.attr.textSize, android.R.attr.textColor};
    }

    public PagerSlidingTabStrip(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public PagerSlidingTabStrip(Context r13, AttributeSet r14, int r15) {
        super(r13, r14, r15);
        this.a = new m(this, null);
        this.d = new ArrayList();
        this.l = 0;
        this.m = 0.0f;
        this.n = 0;
        this.r = -30464;
        this.s = -8960;
        this.t = -259;
        this.u = false;
        this.v = false;
        this.w = false;
        this.x = false;
        this.z = 3;
        this.A = 0;
        this.B = 12;
        this.C = 16;
        this.D = 5;
        this.E = 1;
        this.F = 4;
        this.G = 2.0f;
        this.H = 2.0f;
        this.f882J = 14;
        this.K = 15;
        this.L = -6710887;
        this.M = -13421773;
        this.N = null;
        this.O = 0;
        this.P = 0;
        this.Q = false;
        this.R = R.drawable.pst_background_tab;
        this.W = false;
        this.a0 = false;
        this.b0 = false;
        this.e0 = true;
        this.f0 = new a(this);
        this.g0 = new b(this);
        this.h0 = 0.2f;
        this.k0 = new LinearLayout.LayoutParams(-2, -1);
        this.l0 = new LinearLayout.LayoutParams(-1, 0, 1.0f);
        this.m0 = false;
        this.V = r13;
        setFillViewport(true);
        setWillNotDraw(false);
        YYLinearLayout r0 = new YYLinearLayout(r13);
        this.i = r0;
        r0.setOrientation(0);
        this.i.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        DisplayMetrics r1 = getResources().getDisplayMetrics();
        this.y = w0.j(r13);
        this.z = (int) TypedValue.applyDimension(1, this.z, r1);
        this.A = (int) TypedValue.applyDimension(1, this.A, r1);
        this.B = (int) TypedValue.applyDimension(1, this.B, r1);
        this.C = (int) TypedValue.applyDimension(1, this.C, r1);
        this.D = (int) TypedValue.applyDimension(1, this.D, r1);
        this.E = (int) TypedValue.applyDimension(1, this.E, r1);
        this.f882J = (int) TypedValue.applyDimension(2, this.f882J, r1);
        this.K = (int) TypedValue.applyDimension(2, this.K, r1);
        this.F = (int) TypedValue.applyDimension(1, this.F, r1);
        this.G = (int) TypedValue.applyDimension(1, this.G, r1);
        this.H = (int) TypedValue.applyDimension(1, this.H, r1);
        TypedArray r2 = r13.obtainStyledAttributes(r14, n0);
        this.f882J = r2.getDimensionPixelSize(0, this.f882J);
        this.K = r2.getDimensionPixelSize(0, this.K);
        this.L = r2.getColor(1, this.L);
        r2.recycle();
        TypedArray r16 = r13.obtainStyledAttributes(r14, new int[]{R.attr.pstsAverageMargin, R.attr.pstsCenterMode, R.attr.pstsDividerColor, R.attr.pstsDividerPadding, R.attr.pstsExpandWrap, R.attr.pstsIndicatorBottomHeight, R.attr.pstsIndicatorColor, R.attr.pstsIndicatorHeight, R.attr.pstsIndicatorPadding, R.attr.pstsLineBottomPadding, R.attr.pstsPressTextSize, R.attr.pstsScrollOffset, R.attr.pstsShouldExpand, R.attr.pstsSmoothScroll, R.attr.pstsTabBackground, R.attr.pstsTabPaddingLeft, R.attr.pstsTabPaddingLeftRight, R.attr.pstsTextAllCaps, R.attr.pstsTextColor, R.attr.pstsTextPressColor, R.attr.pstsTextSize, R.attr.pstsUnderlineColor, R.attr.pstsUnderlineHeight});
        this.r = r16.getColor(6, this.r);
        this.t = r16.getColor(2, this.t);
        this.z = r16.getDimensionPixelSize(7, this.z);
        this.A = r16.getDimensionPixelSize(22, this.A);
        this.B = r16.getDimensionPixelSize(3, this.B);
        this.C = r16.getDimensionPixelSize(16, this.C);
        this.D = r16.getDimensionPixelSize(8, this.D);
        this.R = r16.getResourceId(14, this.R);
        this.v = r16.getBoolean(12, this.v);
        this.w = r16.getBoolean(4, this.w);
        this.x = r16.getBoolean(17, this.x);
        this.u = r16.getBoolean(13, this.u);
        this.f882J = r16.getDimensionPixelSize(20, this.f882J);
        this.K = r16.getDimensionPixelSize(10, this.K);
        this.F = r16.getDimensionPixelSize(9, this.F);
        this.Q = r16.getBoolean(1, false);
        this.L = r16.getColor(18, this.L);
        this.M = r16.getColor(19, this.M);
        this.m0 = r16.getBoolean(0, this.m0);
        r16.recycle();
        this.q = new RectF();
        Paint r17 = new Paint();
        this.o = r17;
        r17.setAntiAlias(true);
        this.o.setStyle(Paint.Style.FILL);
        Paint r18 = new Paint();
        this.p = r18;
        r18.setAntiAlias(true);
        this.p.setStrokeWidth(this.E);
        this.c0 = getPaddingLeft();
        this.g = new LinearLayout.LayoutParams(-2, -1);
        this.h = new LinearLayout.LayoutParams(-1, -1, 1.0f);
        this.f = new LinearLayout.LayoutParams(-1, -1);
        if (this.U != null) goto L6;
        this.U = getResources().getConfiguration().locale;
    L6:
        if (this.Q == false) goto L8;
        this.i.setGravity(17);
    L8:
        addView(this.i);
    }

    static /* synthetic */ int A(PagerSlidingTabStrip r0, int r1) {
        r0.l = r1;
        return r1;
    }

    static /* synthetic */ void B(PagerSlidingTabStrip r0, int r1, int r2) {
        r0.N(r1, r2);
    }

    static /* synthetic */ void C(PagerSlidingTabStrip r0) {
        r0.K();
    }

    private void D(int r6, CharSequence r7) {
        YYTextView r0 = new YYTextView(getContext());
        r0.setText(r7);
        r0.setGravity(17);
        r0.setSingleLine();
        r0.setTextColor(this.L);
        r0.setTextSize(0, this.f882J);
        YYTextView r2 = new YYTextView(getContext());
        r2.setText(r7);
        r2.setGravity(17);
        r2.setSingleLine();
        r2.setTextColor(this.M);
        r2.setTextSize(0, this.K);
        r2.setTypeface(null, 1);
        YYFrameLayout r8 = new YYFrameLayout(this.V);
        r8.addView(r0, 0, this.f);
        r8.addView(r2, 1, this.f);
        HashMap r1 = new HashMap();
        r0.setAlpha(1.0f);
        r1.put("normal", r0);
        r2.setAlpha(0.0f);
        r1.put("selected", r2);
        this.d.add(r6, r1);
        F(r6, r8);
    }

    private void E(int r3, int r4) {
        YYImageButton r0 = new YYImageButton(getContext());
        r0.setImageResource(r4);
        F(r3, r0);
    }

    private void F(int r7, View r8) {
        r8.setFocusable(true);
        r8.setId(R.id.tab_content);
        r8.setOnClickListener(new d(this, r7));
        int r1 = this.C;
        r8.setPadding(r1, 0, r1, 0);
        if (this.m0 == false) goto L9;
        if (r7 != 0) goto L6;
        this.i.addView(new YYView(getContext()), 0, new LinearLayout.LayoutParams(this.C, 0));
    L6:
        int r2 = (r7 * 2) + 1;
        this.i.addView(new YYView(getContext()), r2, this.l0);
        int r4 = r2 + 1;
        this.i.addView(r8, r4, this.k0);
        r8.setTag(Integer.valueOf(r4));
        if (r7 != (this.k - 1)) goto L14;
        this.i.addView(new YYView(getContext()), r2 + 2, this.l0);
        this.i.addView(new YYView(getContext()), r2 + 3, new LinearLayout.LayoutParams(this.C, 0));
    L14:
        BadgeView r0 = new BadgeView(getContext());
        r0.setBadgeGravity(17);
        r0.setTargetView(r8);
        Rect r9 = I(r7);
        r0.g((int) ((r9.width() / 2) + w0.b(6.5f, getContext())), 0, 0, (int) ((r9.height() / 2) + w0.b(5.0f, getContext())));
        return;
    L9:
        r8.setTag(Integer.valueOf(r7));
        LinearLayout r3 = this.i;
        if (this.v == false) goto L12;
        LinearLayout.LayoutParams r5 = this.h;
    L13:
        r3.addView(r8, r7, r5);
        goto L14
    L12:
        r5 = this.g;
        goto L13
    }

    private void G(int r4, CharSequence r5) {
        YYTextView r0 = new YYTextView(getContext());
        r0.setTextSize(0, this.f882J);
        r0.setText(r5);
        r0.setGravity(17);
        r0.setSingleLine();
        F(r4, r0);
    }

    private Rect I(int r3) {
        View r4 = this.i.getChildAt(r3).findViewById(R.id.tab_content);
        if (r4 != null) goto L5;
    L8:
        if (r4 == null) goto L18;
        if ((r4 instanceof FrameLayout) == false) goto L18;
        FrameLayout r5 = (FrameLayout) r4;
        if (r5.getChildAt(0) == null) goto L18;
        if ((r5.getChildAt(0) instanceof TextView) == false) goto L18;
        TextView r6 = (TextView) r5.getChildAt(0);
        return J(r6, r6.toString(), this.f882J);
    L18:
        return new Rect();
    L5:
        if ((r4 instanceof TextView) == false) goto L8;
        TextView r7 = (TextView) r4;
        return J(r7, r7.toString(), this.f882J);
    }

    private Rect J(TextView r3, String r4, int r5) {
        if (r3 != null) goto L4;
    L7:
        Paint r6 = new Paint();
    L8:
        Rect r0 = new Rect();
        r6.setTextSize(r5);
        r6.getTextBounds(r4, 0, r4.length(), r0);
        return r0;
    L4:
        if (r3.getPaint() == null) goto L7;
        r6 = r3.getPaint();
        goto L8
    }

    private void K() {
        int r0 = this.j.getCurrentItem();
        this.l = r0;
        N(r0, 0);
        P();
        this.d0 = null;
    }

    private boolean L(float r5) {
        if (Math.abs(r5) >= 1.0E-4d) goto L5;
        return true;
    L5:
        return false;
    }

    private void N(int r4, int r5) {
        if (this.k != 0) goto L6;
        return;
    L6:
        if (this.m0 == false) goto L8;
        r4 = (r4 * 2) + 2;
    L8:
        View r0 = this.i.getChildAt(r4);
        if (r0 == null) goto L11;
        int r2 = r0.getWidth() / 2;
    L12:
        if (r4 <= 0) goto L17;
        if (r0 == null) goto L15;
        int r1 = r0.getLeft();
    L16:
        int r3 = (r1 + r5) + r2;
    L20:
        if (r4 > 0) goto L23;
        if (r5 > 0) goto L23;
    L28:
        if (r3 == this.P) goto L31;
        this.P = r3;
        smoothScrollTo(r3, 0);
        return;
    L31:
        return;
    L23:
        if (this.b0 == false) goto L25;
        int r6 = this.y;
    L26:
        r3 = r3 - r6;
        goto L28
    L25:
        r6 = this.y / 2;
        goto L26
    L15:
        r1 = 0;
        goto L16
    L17:
        if (r0 == null) goto L19;
        r3 = r0.getLeft();
        goto L20
    L19:
        r3 = 0;
        goto L20
    L11:
        r2 = 0;
        goto L12
    }

    private void O(View r2, int r3, int r4) {
        if (r2 != null) goto L4;
        return;
    L4:
        if ((r2.getParent() instanceof LinearLayout) == false) goto L13;
        LinearLayout.LayoutParams r0 = (LinearLayout.LayoutParams) r2.getLayoutParams();
        if (r0 != null) goto L9;
        r0 = new LinearLayout.LayoutParams(r3, r4);
    L10:
        r2.setLayoutParams(r0);
        return;
    L9:
        r0.width = r3;
        r0.height = r4;
        goto L10
    }

    private void P() {
        if (this.W == false) goto L5;
        R();
        return;
    L5:
        Q();
    }

    private void Q() {
        int r1 = 0;
    L4:
        if (r1 >= this.k) goto L22;
        View r2 = this.i.getChildAt(r1).findViewById(R.id.tab_content);
        r2.setBackgroundResource(this.R);
        if (r1 != this.l) goto L8;
        boolean r3 = true;
    L9:
        e r5 = this.S;
        if (r5 == null) goto L13;
        r5.a(r1, r3, r2);
    L13:
        if ((r2 instanceof TextView) == false) goto L21;
        TextView r4 = (TextView) r2;
        r4.setTypeface(this.N, this.O);
        if (r1 != this.l) goto L17;
        r4.setTextColor(this.M);
        int r6 = this.K;
    L18:
        r4.setTextSize(0, r6);
        if (this.x == false) goto L21;
        r4.setAllCaps(true);
        goto L21
    L17:
        r4.setTextColor(this.L);
        r6 = this.f882J;
    L21:
        r1 = r1 + 1;
        goto L4
    L8:
        r3 = false;
        goto L9
    }

    private void R() {
        int r1 = 0;
    L4:
        if (r1 >= this.k) goto L27;
        if (this.m0 == false) goto L8;
        int r2 = (r1 * 2) + 2;
    L10:
        if (this.i.getChildAt(r2) == null) goto L26;
        if (this.d.isEmpty() == true) goto L26;
        if (r1 != this.n) goto L20;
        View r3 = this.d.get(r1).get("normal");
        View r5 = this.d.get(r1).get("selected");
        r3.setAlpha(0.0f);
        r5.setAlpha(1.0f);
        if ((r3 instanceof TextView) == false) goto L26;
        if ((r5 instanceof TextView) == false) goto L26;
        ((TextView) r3).setTextSize(0, this.f882J);
        TextView r6 = (TextView) r5;
        int r4 = this.K;
    L25:
        r6.setTextSize(0, r4);
        goto L26
    L20:
        View r7 = this.d.get(r1).get("normal");
        View r8 = this.d.get(r1).get("selected");
        r7.setAlpha(1.0f);
        r8.setAlpha(0.0f);
        if ((r7 instanceof TextView) == false) goto L26;
        if ((r8 instanceof TextView) == false) goto L26;
        ((TextView) r7).setTextSize(0, this.f882J);
        r6 = (TextView) r8;
        r4 = this.f882J;
    L26:
        r1 = r1 + 1;
        goto L4
    L8:
        r2 = r1;
        goto L10
    }

    static /* synthetic */ Rect a(PagerSlidingTabStrip r0, int r1) {
        return r0.I(r1);
    }

    static /* synthetic */ float b(PagerSlidingTabStrip r0, float r1) {
        r0.m = r1;
        return r1;
    }

    static /* synthetic */ boolean c(PagerSlidingTabStrip r0) {
        return r0.W;
    }

    static /* synthetic */ boolean d(PagerSlidingTabStrip r0, boolean r1) {
        r0.W = r1;
        return r1;
    }

    static /* synthetic */ State e(PagerSlidingTabStrip r0) {
        return r0.i0;
    }

    static /* synthetic */ State f(PagerSlidingTabStrip r0, State r1) {
        r0.i0 = r1;
        return r1;
    }

    static /* synthetic */ int g(PagerSlidingTabStrip r0) {
        return r0.I;
    }

    static /* synthetic */ int h(PagerSlidingTabStrip r0, int r1) {
        r0.I = r1;
        return r1;
    }

    static /* synthetic */ boolean i(PagerSlidingTabStrip r0, float r1) {
        return r0.L(r1);
    }

    static /* synthetic */ boolean j(PagerSlidingTabStrip r0) {
        return r0.e0;
    }

    static /* synthetic */ boolean k(PagerSlidingTabStrip r0, boolean r1) {
        r0.e0 = r1;
        return r1;
    }

    static /* synthetic */ boolean l(PagerSlidingTabStrip r0) {
        return r0.a0;
    }

    static /* synthetic */ int m(PagerSlidingTabStrip r0) {
        return r0.n;
    }

    static /* synthetic */ int n(PagerSlidingTabStrip r0, int r1) {
        r0.n = r1;
        return r1;
    }

    static /* synthetic */ void o(PagerSlidingTabStrip r0) {
        r0.R();
    }

    static /* synthetic */ LinearLayout p(PagerSlidingTabStrip r0) {
        return r0.i;
    }

    static /* synthetic */ int q(PagerSlidingTabStrip r0) {
        return r0.k;
    }

    static /* synthetic */ int r(PagerSlidingTabStrip r0) {
        return r0.M;
    }

    static /* synthetic */ int s(PagerSlidingTabStrip r0) {
        return r0.K;
    }

    static /* synthetic */ int t(PagerSlidingTabStrip r0) {
        return r0.L;
    }

    static /* synthetic */ int u(PagerSlidingTabStrip r0) {
        return r0.f882J;
    }

    static /* synthetic */ e v(PagerSlidingTabStrip r0) {
        return r0.S;
    }

    static /* synthetic */ void w(PagerSlidingTabStrip r0, View r1, int r2, int r3) {
        r0.O(r1, r2, r3);
    }

    static /* synthetic */ ViewPager x(PagerSlidingTabStrip r0) {
        return r0.j;
    }

    static /* synthetic */ l y(PagerSlidingTabStrip r0) {
        return r0.j0;
    }

    static /* synthetic */ boolean z(PagerSlidingTabStrip r0) {
        return r0.u;
    }

    protected void H(View r6, View r7, float r8, int r9) {
        if (this.i0 == State.IDLE) goto L15;
        int r0 = this.d.size();
        if (r6 == null) goto L9;
        if (r0 == 0) goto L9;
        if (r0 < r9) goto L9;
        this.d.get(r9).get("normal").setAlpha(r8);
        this.d.get(r9).get("selected").setAlpha(1.0f - r8);
    L9:
        if (r7 == null) goto L16;
        if (r0 == 0) goto L17;
        int r10 = r9 + 1;
        if (r0 < r10) goto L18;
        this.d.get(r10).get("normal").setAlpha(1.0f - r8);
        this.d.get(r10).get("selected").setAlpha(r8);
        return;
    L18:
        return;
    L17:
        return;
    L16:
        return;
    }

    public void M() {
        this.i.removeAllViews();
        this.k = this.j.getAdapter().getCount();
        int r0 = 0;
    L4:
        if (r0 >= this.k) goto L17;
        if ((this.j.getAdapter() instanceof h) == false) goto L9;
        E(r0, ((h) this.j.getAdapter()).a(r0));
    L15:
        r0 = r0 + 1;
        goto L4
    L9:
        if ((this.j.getAdapter() instanceof f) == false) goto L12;
        F(r0, ((f) this.j.getAdapter()).a(r0));
        goto L15
    L12:
        if (this.W == false) goto L14;
        D(r0, this.j.getAdapter().getPageTitle(r0));
        goto L15
    L14:
        G(r0, this.j.getAdapter().getPageTitle(r0));
        goto L15
    L17:
        if (this.d0 != null) goto L20;
        this.d0 = new j(this);
        getViewTreeObserver().addOnGlobalLayoutListener(this.d0);
    L20:
        if (this.m0 == false) goto L28;
        post(new c(this));
        return;
    }

    public int getCurrentPosition() {
        ViewPager r0 = this.j;
        if (r0 != null) goto L7;
        return -1;
    L7:
        return r0.getCurrentItem();
    }

    public int getDividerColor() {
        return this.t;
    }

    public int getDividerPadding() {
        return this.B;
    }

    public int getIndicatorColor() {
        return this.r;
    }

    public int getIndicatorHeight() {
        return this.z;
    }

    public int getLineBottomPadding() {
        return this.F;
    }

    public int getPressTextSize() {
        return this.K;
    }

    public int getScrollOffset() {
        return this.y;
    }

    public boolean getShouldExpand() {
        return this.v;
    }

    public int getTabBackground() {
        return this.R;
    }

    public int getTabPaddingLeftRight() {
        return this.C;
    }

    public int getTextColor() {
        return this.L;
    }

    public int getTextSize() {
        return this.f882J;
    }

    public int getUnderlineColor() {
        return this.s;
    }

    public int getUnderlineHeight() {
        return this.A;
    }

    @Override // android.view.View
    protected void onDraw(Canvas r10) {
        super.onDraw(r10);
        if (isInEditMode() == false) goto L5;
        return;
    L5:
        if (this.k == 0) goto L24;
        int r0 = getHeight();
        this.o.setColor(this.s);
        if (this.i.getChildAt(this.l) != null) goto L10;
        this.l = 0;
    L10:
        boolean r1 = this.m0;
        int r2 = this.l;
        if (r1 == false) goto L13;
        r2 = ((r2 * 2) + 1) + 1;
    L13:
        if (r1 == false) goto L15;
        int r3 = r2 + 2;
    L16:
        View r4 = this.i.getChildAt(r2);
        float r5 = r4.getLeft();
        float r6 = r4.getRight();
        float r7 = (((r6 - r5) - this.f0.a(r2)) / 2.0f) - this.D;
        float r8 = r5 + r7;
        float r9 = r6 - r7;
        if (this.m > 0.0f) goto L19;
    L21:
        RectF r11 = this.q;
        int r12 = this.c0;
        r11.left = r8 + r12;
        int r13 = this.F;
        r11.top = (r0 - r13) - this.z;
        r11.right = r9 + r12;
        r11.bottom = r0 - r13;
        r10.drawRoundRect(r11, this.G, this.H, this.o);
        return;
    L19:
        if (this.l >= (this.k - 1)) goto L21;
        View r14 = this.i.getChildAt(r3);
        float r15 = r14.getLeft();
        float r16 = r14.getRight();
        float r17 = (((r16 - r15) - this.f0.a(r3)) / 2.0f) - this.D;
        float r18 = this.m;
        r8 = ((r15 + r17) * r18) + ((1.0f - r18) * r8);
        r9 = ((r16 - r17) * r18) + ((1.0f - r18) * r9);
        goto L21
    L15:
        r3 = r2 + 1;
        goto L16
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public void onRestoreInstanceState(Parcelable r2) {
        SavedState r3 = (SavedState) r2;
        super.onRestoreInstanceState(r3.getSuperState());
        this.l = r3.currentPosition;
        requestLayout();
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState r1 = new SavedState(super.onSaveInstanceState());
        r1.currentPosition = this.l;
        return r1;
    }

    public void setAllCaps(boolean r1) {
        this.x = r1;
    }

    public void setDividerColor(int r1) {
        this.t = r1;
        invalidate();
    }

    public void setDividerColorResource(int r2) {
        this.t = getResources().getColor(r2);
        invalidate();
    }

    public void setDividerPadding(int r1) {
        this.B = r1;
        invalidate();
    }

    public void setFadeEnabled(boolean r1) {
        this.W = r1;
    }

    public void setIndicatorColor(int r1) {
        this.r = r1;
        invalidate();
    }

    public void setIndicatorColorResource(int r2) {
        this.r = getResources().getColor(r2);
        invalidate();
    }

    public void setIndicatorHeight(int r1) {
        this.z = r1;
        invalidate();
    }

    public void setIndicatotLengthFetcher(i r1) {
        this.f0 = r1;
    }

    public void setLineBottomPadding(int r1) {
        this.F = r1;
        invalidate();
    }

    public void setOnClickCallBack(k r1) {
        this.c = r1;
    }

    public void setOnPageChangeListener(n r1) {
        this.b = r1;
    }

    public void setOnTabClickListener(l r1) {
        this.j0 = r1;
    }

    @Override // android.view.View
    public void setPadding(int r1, int r2, int r3, int r4) {
        super.setPadding(r1, r2, r3, r4);
        this.c0 = r1;
    }

    public void setPressTextColor(int r1) {
        this.M = r1;
        P();
    }

    public void setPressTextSize(int r1) {
        this.M = r1;
        Q();
    }

    public void setScrollOffset(int r1) {
        this.y = r1;
        invalidate();
    }

    public void setShouldExpand(boolean r1) {
        this.v = r1;
        requestLayout();
    }

    public void setTabBackground(int r1) {
        this.R = r1;
    }

    public void setTabDecorator(e r1) {
        this.S = r1;
    }

    public void setTabPaddingLeftRight(int r1) {
        this.C = r1;
        Q();
    }

    public void setTabTextColor(int r1) {
        this.L = r1;
    }

    public void setTabUpdateTextDecorator(g r1) {
        this.T = r1;
    }

    public void setTextColor(int r1) {
        this.L = r1;
        P();
    }

    public void setTextColorResource(int r2) {
        this.L = getResources().getColor(r2);
        Q();
    }

    public void setTextSize(int r1) {
        this.f882J = r1;
        P();
    }

    public void setUnderlineColor(int r1) {
        this.s = r1;
        invalidate();
    }

    public void setUnderlineColorResource(int r2) {
        this.s = getResources().getColor(r2);
        invalidate();
    }

    public void setUnderlineHeight(int r1) {
        this.A = r1;
        invalidate();
    }

    public void setUseFadeEffect(boolean r1) {
        this.a0 = r1;
    }

    public void setViewPager(ViewPager r2) {
        this.j = r2;
        if (r2.getAdapter() == null) goto L7;
        r2.setOnPageChangeListener(this.a);
        M();
        return;
    L7:
        throw new IllegalStateException("ViewPager does not have adapter instance.");
    }

    public void setZoomMax(float r1) {
        this.h0 = r1;
    }
}
