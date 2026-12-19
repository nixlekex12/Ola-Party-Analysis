package com.handmark.pulltorefresh.library;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.DataSource;
import com.inmobi.commons.core.configs.CrashConfig;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public abstract class PullToRefreshBase<T extends View> extends YYLinearLayout {
    private static boolean H;
    private i<T> A;
    private PullToRefreshBase<T>.n B;
    private l C;
    private com.handmark.pulltorefresh.library.d D;
    protected int E;
    private long F;
    private Runnable G;
    public boolean a;
    protected h b;
    T c;
    String d;
    private int f;
    private float g;
    private float h;
    private float i;
    private float j;
    private boolean k;
    private State l;
    private Mode m;
    private Mode n;
    private RelativeLayout o;
    private boolean p;
    private boolean q;
    private boolean r;
    private boolean s;
    private boolean t;
    private Interpolator u;
    private AnimationStyle v;
    private com.handmark.pulltorefresh.library.internal.d w;
    private com.handmark.pulltorefresh.library.internal.d x;
    private k<T> y;
    private j<T> z;

    public static final enum AnimationStyle extends Enum<AnimationStyle> {
        private static final /* synthetic */ AnimationStyle[] $VALUES = null;
        public static final AnimationStyle FLIP = null;
        public static final AnimationStyle ROTATE = null;

        static {
            AnimationStyle r0 = new AnimationStyle("ROTATE", 0);
            ROTATE = r0;
            AnimationStyle r1 = new AnimationStyle("FLIP", 1);
            FLIP = r1;
            $VALUES = new AnimationStyle[]{r0, r1};
        }

        private AnimationStyle(String r1, int r2) {
            super(r1, r2);
        }

        static AnimationStyle getDefault() {
            return ROTATE;
        }

        static AnimationStyle mapIntToValue(int r1) {
            if (r1 == 1) goto L7;
            return ROTATE;
        L7:
            return FLIP;
        }

        public static AnimationStyle valueOf(String r1) {
            return (AnimationStyle) Enum.valueOf(AnimationStyle.class, r1);
        }

        public static AnimationStyle[] values() {
            return (AnimationStyle[]) $VALUES.clone();
        }

        com.handmark.pulltorefresh.library.internal.d createLoadingLayout(Context r3, Mode r4, Orientation r5, TypedArray r6) {
            int r0 = f.d[ordinal()];
            if (r0 == 1) goto L11;
            if (r0 == 2) goto L9;
            return new com.handmark.pulltorefresh.library.internal.b(r3, r4, r5, r6);
        L9:
            return new com.handmark.pulltorefresh.library.internal.b(r3, r4, r5, r6);
        L11:
            return new com.handmark.pulltorefresh.library.internal.e(r3, r4, r5, r6);
        }
    }

    public static final enum Mode extends Enum<Mode> {
        private static final /* synthetic */ Mode[] $VALUES = null;
        public static final Mode BOTH = null;
        public static final Mode DISABLED = null;
        public static final Mode MANUAL_REFRESH_ONLY = null;
        public static Mode PULL_DOWN_TO_REFRESH;
        public static final Mode PULL_FROM_END = null;
        public static final Mode PULL_FROM_START = null;
        public static Mode PULL_UP_TO_REFRESH;
        private int mIntValue;

        static {
            Mode r0 = new Mode("DISABLED", 0, 0);
            DISABLED = r0;
            Mode r1 = new Mode("PULL_FROM_START", 1, 1);
            PULL_FROM_START = r1;
            Mode r3 = new Mode("PULL_FROM_END", 2, 2);
            PULL_FROM_END = r3;
            Mode r5 = new Mode("BOTH", 3, 3);
            BOTH = r5;
            Mode r7 = new Mode("MANUAL_REFRESH_ONLY", 4, 4);
            MANUAL_REFRESH_ONLY = r7;
            $VALUES = new Mode[]{r0, r1, r3, r5, r7};
            PULL_DOWN_TO_REFRESH = r1;
            PULL_UP_TO_REFRESH = r3;
        }

        private Mode(String r1, int r2, int r3) {
            super(r1, r2);
            this.mIntValue = r3;
        }

        static Mode getDefault() {
            return PULL_FROM_START;
        }

        static Mode mapIntToValue(int r5) {
            Mode[] r0 = values();
            int r1 = r0.length;
            int r2 = 0;
        L3:
            if (r2 >= r1) goto L9;
            Mode r3 = r0[r2];
            if (r5 == r3.getIntValue()) goto L6;
            r2 = r2 + 1;
            goto L3
        L6:
            return r3;
        L9:
            return getDefault();
        }

        public static Mode valueOf(String r1) {
            return (Mode) Enum.valueOf(Mode.class, r1);
        }

        public static Mode[] values() {
            return (Mode[]) $VALUES.clone();
        }

        int getIntValue() {
            return this.mIntValue;
        }

        boolean permitsPullToRefresh() {
            if (this != DISABLED) goto L5;
        L7:
            return false;
        L5:
            if (this == MANUAL_REFRESH_ONLY) goto L7;
            return true;
        }

        public boolean showFooterLoadingLayout() {
            if (this != PULL_FROM_END) goto L5;
        L10:
            return true;
        L5:
            if (this == BOTH) goto L10;
            if (this == MANUAL_REFRESH_ONLY) goto L10;
            return false;
        }

        public boolean showHeaderLoadingLayout() {
            if (this != PULL_FROM_START) goto L5;
        L8:
            return true;
        L5:
            if (this == BOTH) goto L8;
            return false;
        }
    }

    public static final enum Orientation extends Enum<Orientation> {
        private static final /* synthetic */ Orientation[] $VALUES = null;
        public static final Orientation HORIZONTAL = null;
        public static final Orientation VERTICAL = null;

        static {
            Orientation r0 = new Orientation("VERTICAL", 0);
            VERTICAL = r0;
            Orientation r1 = new Orientation("HORIZONTAL", 1);
            HORIZONTAL = r1;
            $VALUES = new Orientation[]{r0, r1};
        }

        private Orientation(String r1, int r2) {
            super(r1, r2);
        }

        public static Orientation valueOf(String r1) {
            return (Orientation) Enum.valueOf(Orientation.class, r1);
        }

        public static Orientation[] values() {
            return (Orientation[]) $VALUES.clone();
        }
    }

    public static final enum State extends Enum<State> {
        private static final /* synthetic */ State[] $VALUES = null;
        public static final State MANUAL_REFRESHING = null;
        public static final State OVERPULLED = null;
        public static final State OVERSCROLLING = null;
        public static final State PULL_TO_REFRESH = null;
        public static final State REFRESHING = null;
        public static final State RELEASE_TO_REFRESH = null;
        public static final State RESET = null;
        private int mIntValue;

        static {
            State r0 = new State("RESET", 0, 0);
            RESET = r0;
            State r1 = new State("PULL_TO_REFRESH", 1, 1);
            PULL_TO_REFRESH = r1;
            State r3 = new State("RELEASE_TO_REFRESH", 2, 2);
            RELEASE_TO_REFRESH = r3;
            State r5 = new State("REFRESHING", 3, 8);
            REFRESHING = r5;
            State r7 = new State("MANUAL_REFRESHING", 4, 9);
            MANUAL_REFRESHING = r7;
            State r9 = new State("OVERSCROLLING", 5, 16);
            OVERSCROLLING = r9;
            State r11 = new State("OVERPULLED", 6, 17);
            OVERPULLED = r11;
            $VALUES = new State[]{r0, r1, r3, r5, r7, r9, r11};
        }

        private State(String r1, int r2, int r3) {
            super(r1, r2);
            this.mIntValue = r3;
        }

        static State mapIntToValue(int r5) {
            State[] r0 = values();
            int r1 = r0.length;
            int r2 = 0;
        L3:
            if (r2 >= r1) goto L9;
            State r3 = r0[r2];
            if (r5 == r3.getIntValue()) goto L6;
            r2 = r2 + 1;
            goto L3
        L6:
            return r3;
        L9:
            return RESET;
        }

        public static State valueOf(String r1) {
            return (State) Enum.valueOf(State.class, r1);
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        int getIntValue() {
            return this.mIntValue;
        }
    }

    class a implements Runnable {
        final /* synthetic */ PullToRefreshBase a;

        a(PullToRefreshBase r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.b0();
        }
    }

    class b implements m {
        final /* synthetic */ PullToRefreshBase a;

        b(PullToRefreshBase r1) {
            this.a = r1;
        }

        @Override // com.handmark.pulltorefresh.library.PullToRefreshBase.m
        public void a() {
            h r0 = this.a.b;
            if (r0 == null) goto L6;
            r0.a();
            return;
        }
    }

    class c implements m {
        final /* synthetic */ PullToRefreshBase a;

        c(PullToRefreshBase r1) {
            this.a = r1;
        }

        @Override // com.handmark.pulltorefresh.library.PullToRefreshBase.m
        public void a() {
            PullToRefreshBase.r(this.a);
        }
    }

    class d implements Runnable {
        final /* synthetic */ PullToRefreshBase a;

        d(PullToRefreshBase r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.requestLayout();
        }
    }

    class e implements com.hiyo.hgimage.api.g<Bitmap> {
        final /* synthetic */ WeakReference a;
        final /* synthetic */ PullToRefreshBase b;

        e(PullToRefreshBase r1, WeakReference r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NonNull Exception r1) {
        }

        /* JADX INFO: renamed from: onResourceReady, reason: avoid collision after fix types in other method */
        public void onResourceReady2(@Nullable Bitmap r2, boolean r3, @Nullable DataSource r4) {
            com.handmark.pulltorefresh.library.internal.d r5 = (com.handmark.pulltorefresh.library.internal.d) this.a.get();
            if (r5 == null) goto L6;
            r5.setBackgroundDrawable(new BitmapDrawable(r5.getResources(), r2));
            return;
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(@Nullable Bitmap r1, boolean r2, @Nullable DataSource r3) {
            onResourceReady2(r1, r2, r3);
        }
    }

    static /* synthetic */ class f {
        static final /* synthetic */ int[] a = null;
        static final /* synthetic */ int[] b = null;
        static final /* synthetic */ int[] c = null;
        static final /* synthetic */ int[] d = null;

        static {
            int[] r0 = new int[AnimationStyle.values().length];
            d = r0;
            r0[AnimationStyle.ROTATE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L25
        L58:
            d[AnimationStyle.FLIP.ordinal()] = 2;     // Catch: NoSuchFieldError -> L26
        L6:
            int[] r2 = new int[Mode.values().length];
            c = r2;
            r2[Mode.PULL_FROM_END.ordinal()] = 1;     // Catch: NoSuchFieldError -> L27
        L64:
            c[Mode.PULL_FROM_START.ordinal()] = 2;     // Catch: NoSuchFieldError -> L28
        L68:
            c[Mode.MANUAL_REFRESH_ONLY.ordinal()] = 3;     // Catch: NoSuchFieldError -> L29
        L40:
            c[Mode.BOTH.ordinal()] = 4;     // Catch: NoSuchFieldError -> L30
        L13:
            int[] r4 = new int[State.values().length];
            b = r4;
            r4[State.RESET.ordinal()] = 1;     // Catch: NoSuchFieldError -> L31
        L48:
            b[State.PULL_TO_REFRESH.ordinal()] = 2;     // Catch: NoSuchFieldError -> L32
        L54:
            b[State.RELEASE_TO_REFRESH.ordinal()] = 3;     // Catch: NoSuchFieldError -> L33
        L56:
            b[State.REFRESHING.ordinal()] = 4;     // Catch: NoSuchFieldError -> L34
        L46:
            b[State.MANUAL_REFRESHING.ordinal()] = 5;     // Catch: NoSuchFieldError -> L35
        L52:
            b[State.OVERSCROLLING.ordinal()] = 6;     // Catch: NoSuchFieldError -> L36
        L60:
            b[State.OVERPULLED.ordinal()] = 7;     // Catch: NoSuchFieldError -> L37
        L21:
            int[] r3 = new int[Orientation.values().length];
            a = r3;
            r3[Orientation.HORIZONTAL.ordinal()] = 1;     // Catch: NoSuchFieldError -> L38
        L66:
            a[Orientation.VERTICAL.ordinal()] = 2;     // Catch: NoSuchFieldError -> L39
            return;
        }
    }

    public interface g {
        void a();
    }

    public interface h {
        void a();
    }

    public interface i<V extends View> {
        void a(PullToRefreshBase<V> r1, State r2, Mode r3);
    }

    public interface j<V extends View> {
        void a(PullToRefreshBase<V> r1);

        void b(PullToRefreshBase<V> r1);
    }

    public interface k<V extends View> {
        void onRefresh(PullToRefreshBase<V> r1);
    }

    public interface l {
        void a();

        void b();
    }

    public interface m {
        void a();
    }

    final class n implements Runnable {
        private final Interpolator a;
        private final int b;
        private final int c;
        private final long d;
        private m f;
        private boolean g;
        private long h;
        private int i;
        final /* synthetic */ PullToRefreshBase j;

        n(PullToRefreshBase r3, int r4, int r5, long r6, m r8) {
            this.j = r3;
            this.g = true;
            this.h = -1;
            this.i = -1;
            this.c = r4;
            this.b = r5;
            this.a = PullToRefreshBase.s(r3);
            this.d = r6;
            this.f = r8;
        }

        public void a() {
            this.g = false;
            this.j.removeCallbacks(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            long r0 = this.h;
            long r1 = System.currentTimeMillis();
            if (r0 != (-1)) goto L5;
            this.h = r1;
        L7:
            if (this.g == true) goto L9;
        L11:
            m r2 = this.f;
            if (r2 == null) goto L16;
            r2.a();
            return;
        L16:
            return;
        L9:
            if (this.b == this.i) goto L11;
            com.handmark.pulltorefresh.library.internal.g.a(this.j, this);
            return;
        L5:
            int r3 = this.c - Math.round((this.c - this.b) * this.a.getInterpolation(Math.max(Math.min(((r1 - this.h) * 1000) / this.d, 1000), 0) / 1000.0f));
            this.i = r3;
            this.j.setHeaderScroll(r3);
            goto L7
        }
    }

    static {
    }

    public PullToRefreshBase(Context r3, AttributeSet r4) {
        super(r3, r4);
        this.l = State.RESET;
        this.m = Mode.getDefault();
        this.p = true;
        this.q = false;
        this.r = true;
        this.s = true;
        this.t = true;
        this.v = AnimationStyle.getDefault();
        this.E = -657931;
        this.G = new a(this);
        K(r3, r4);
    }

    private void B() {
        if (this.y == null) goto L5;
        this.F = System.currentTimeMillis();
        this.y.onRefresh(this);
        return;
    L5:
        j<T> r0 = this.z;
        if (r0 == null) goto L15;
        Mode r1 = this.n;
        if (r1 != Mode.PULL_FROM_START) goto L11;
        r0.a(this);
        return;
    L11:
        if (r1 != Mode.PULL_FROM_END) goto L17;
        r0.b(this);
        return;
    L17:
        return;
    }

    private void K(Context r6, AttributeSet r7) {
        if (f.a[getPullToRefreshScrollDirection().ordinal()] == 1) goto L5;
        setOrientation(1);
    L6:
        setGravity(17);
        this.f = ViewConfiguration.get(r6).getScaledTouchSlop();
        TypedArray r0 = r6.obtainStyledAttributes(r7, new int[]{R.attr.ptrAdapterViewBackground, R.attr.ptrAnimationStyle, R.attr.ptrDrawable, R.attr.ptrDrawableBottom, R.attr.ptrDrawableEnd, R.attr.ptrDrawableStart, R.attr.ptrDrawableTop, R.attr.ptrHeaderBackground, R.attr.ptrHeaderSubTextColor, R.attr.ptrHeaderTextAppearance, R.attr.ptrHeaderTextColor, R.attr.ptrListViewExtrasEnabled, R.attr.ptrMode, R.attr.ptrOverScroll, R.attr.ptrRefreshableViewBackground, R.attr.ptrRotateDrawableWhilePulling, R.attr.ptrScrollingWhileRefreshingEnabled, R.attr.ptrShowIndicator, R.attr.ptrSubHeaderTextAppearance});
        if (r0.hasValue(12) == false) goto L10;
        this.m = Mode.mapIntToValue(r0.getInteger(12, 0));
    L10:
        if (r0.hasValue(1) == false) goto L12;
        this.v = AnimationStyle.mapIntToValue(r0.getInteger(1, 0));
    L12:
        T r8 = (T) E(r6, r7);
        this.c = r8;
        u(r6, r8);
        this.w = C(r6, Mode.PULL_FROM_START, r0);
        this.x = C(r6, Mode.PULL_FROM_END, r0);
        if (r0.hasValue(14) == false) goto L18;
        Drawable r9 = r0.getDrawable(14);
        if (r9 == null) goto L23;
    L21:
        this.c.setBackgroundDrawable(r9);
    L23:
        if (r0.hasValue(13) == false) goto L26;
        this.s = r0.getBoolean(13, true);
    L26:
        if (r0.hasValue(16) == false) goto L29;
        this.q = r0.getBoolean(16, false);
    L29:
        if (r0.hasValue(7) == false) goto L31;
        int r10 = r0.getColor(7, this.E);
        this.E = r10;
        this.w.setBackgroundColor(r10);
        com.yy.base.logger.m.d("SUNTEST", "mHeaderBackgroundColor:" + this.E, new Object[0]);
    L31:
        J(r0);
        r0.recycle();
        w0();
        return;
    L18:
        if (r0.hasValue(0) == false) goto L23;
        com.handmark.pulltorefresh.library.internal.f.a("ptrAdapterViewBackground", "ptrRefreshableViewBackground");
        r9 = r0.getDrawable(0);
        if (r9 == null) goto L23;
    L5:
        setOrientation(0);
        goto L6
    }

    private void f0(boolean r2) {
        this.w.mc(r2);
        this.x.mc(r2);
    }

    private void g0() {
        if (f.a[getPullToRefreshScrollDirection().ordinal()] == 1) goto L5;
        float r0 = this.j;
        float r2 = this.h;
    L6:
        int[] r3 = f.c;
        float r1 = r0 - r2;
        if (r3[this.n.ordinal()] == 1) goto L9;
        int r4 = Math.round(Math.min(r1, 0.0f) / 2.0f);
        int r5 = getHeaderSize();
    L10:
        setHeaderScroll(r4);
        if (r4 != 0) goto L13;
        return;
    L13:
        if (T() == true) goto L41;
        float r6 = r5;
        float r7 = Math.abs(r4) / r6;
        if (r3[this.n.ordinal()] == 1) goto L17;
        com.handmark.pulltorefresh.library.internal.d r8 = this.w;
    L18:
        r8.jc(r7);
        State r9 = this.l;
        State r10 = State.PULL_TO_REFRESH;
        if (r9 != r10) goto L21;
    L23:
        State r11 = this.l;
        if (r11 == r10) goto L28;
        if (r11 == State.OVERPULLED) goto L28;
    L33:
        if (this.l == State.RELEASE_TO_REFRESH) goto L35;
        return;
    L35:
        if (Math.abs(r4) > (r6 * 2.0f)) goto L37;
        return;
    L37:
        if (this.a == false) goto L46;
        m0(State.OVERPULLED, new boolean[0]);
        return;
    L46:
        return;
    L28:
        if (r5 >= Math.abs(r4)) goto L33;
        if (Math.abs(r4) >= (r6 * 2.0f)) goto L33;
        m0(State.RELEASE_TO_REFRESH, new boolean[0]);
        return;
    L21:
        if (r5 < Math.abs(r4)) goto L23;
        m0(r10, new boolean[0]);
        return;
    L17:
        r8 = this.x;
        goto L18
    L41:
        return;
    L9:
        r4 = Math.round(Math.max(r1, 0.0f) / 2.0f);
        r5 = getFooterSize();
        goto L10
    L5:
        r0 = this.i;
        r2 = this.g;
        goto L6
    }

    private LinearLayout.LayoutParams getLoadingLayoutLayoutParams() {
        if (f.a[getPullToRefreshScrollDirection().ordinal()] == 1) goto L7;
        return new LinearLayout.LayoutParams(-1, -2);
    L7:
        return new LinearLayout.LayoutParams(-2, -1);
    }

    private int getMaximumPullScroll() {
        if (f.a[getPullToRefreshScrollDirection().ordinal()] == 1) goto L7;
        return getHeight();
    L7:
        return getWidth();
    }

    static /* synthetic */ void r(PullToRefreshBase r0) {
        r0.B();
    }

    private void r0(int r8, long r9) {
        s0(r8, r9, 0, null);
    }

    static /* synthetic */ Interpolator s(PullToRefreshBase r0) {
        return r0.u;
    }

    private void s0(int r9, long r10, long r12, m r14) {
        PullToRefreshBase<T>.n r0 = this.B;
        if (r0 == null) goto L6;
        r0.a();
    L6:
        if (f.a[getPullToRefreshScrollDirection().ordinal()] == 1) goto L8;
        int r1 = getScrollY();
    L9:
        int r3 = r1;
        if (r3 != r9) goto L12;
        return;
    L12:
        if (this.u != null) goto L14;
        this.u = new DecelerateInterpolator();
    L14:
        PullToRefreshBase<T>.n r2 = new n(this, r3, r9, r10, r14);
        this.B = r2;
        if (r12 <= 0) goto L17;
        postDelayed(r2, r12);
        return;
    L17:
        post(r2);
        return;
    L8:
        r1 = getScrollX();
        goto L9
    }

    private void u(Context r2, T r3) {
        YYRelativeLayout r0 = new YYRelativeLayout(r2);
        this.o = r0;
        r0.addView(r3, -1, -1);
        A(this.o, new LinearLayout.LayoutParams(-1, -1));
    }

    protected final void A(View r2, ViewGroup.LayoutParams r3) {
        super.addView(r2, -1, r3);
    }

    protected com.handmark.pulltorefresh.library.internal.d C(Context r3, Mode r4, TypedArray r5) {
        com.handmark.pulltorefresh.library.internal.d r6 = this.v.createLoadingLayout(r3, r4, getPullToRefreshScrollDirection(), r5);
        r6.setVisibility(4);
        return r6;
    }

    protected com.handmark.pulltorefresh.library.b D(boolean r2, boolean r3) {
        com.handmark.pulltorefresh.library.b r0 = new com.handmark.pulltorefresh.library.b();
        if (r2 == true) goto L5;
    L7:
        if (r3 == true) goto L9;
    L11:
        return r0;
    L9:
        if (this.m.showFooterLoadingLayout() == false) goto L11;
        r0.a(this.x);
        goto L11
    L5:
        if (this.m.showHeaderLoadingLayout() == false) goto L7;
        r0.a(this.w);
        goto L7
    }

    protected abstract T E(Context r1, AttributeSet r2);

    protected final void F() {
        this.t = false;
    }

    public final com.handmark.pulltorefresh.library.a H(boolean r1, boolean r2) {
        return D(r1, r2);
    }

    protected void J(TypedArray r1) {
    }

    public final boolean L() {
        return this.m.permitsPullToRefresh();
    }

    public final boolean M() {
        if (this.s == true) goto L5;
    L7:
        return false;
    L5:
        if (com.handmark.pulltorefresh.library.c.a(this.c) == false) goto L7;
        return true;
    }

    protected boolean N() {
        int r0 = f.c[this.m.ordinal()];
        if (r0 == 1) goto L19;
        if (r0 == 2) goto L17;
        if (r0 == 4) goto L10;
        return false;
    L10:
        if (O() == false) goto L12;
        return true;
    L12:
        if (P() == true) goto L21;
        return false;
    L21:
        return true;
    L17:
        return P();
    L19:
        return O();
    }

    protected abstract boolean O();

    protected abstract boolean P();

    public final boolean T() {
        State r0 = this.l;
        if (r0 != State.REFRESHING) goto L5;
    L8:
        return true;
    L5:
        if (r0 == State.MANUAL_REFRESHING) goto L8;
        return false;
    }

    protected void U() {
        this.w.pc(this.a);
        this.x.pc(this.a);
        com.handmark.pulltorefresh.library.d r0 = this.D;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.a == false) goto L9;
        r0.a();
        return;
    }

    protected void V(Bundle r1) {
    }

    protected void X(Bundle r1) {
    }

    protected void Y() {
        int r0 = f.c[this.n.ordinal()];
        if (r0 != 1) goto L5;
        this.x.qc(this.a);
        return;
    L5:
        if (r0 != 2) goto L14;
        v0();
        this.w.qc(this.a);
        l r1 = this.C;
        if (r1 == null) goto L12;
        r1.b();
        return;
    L12:
        return;
    }

    @Override // android.view.ViewGroup
    public void addView(View r3, int r4, ViewGroup.LayoutParams r5) {
        View r0 = getRefreshableView();
        if ((r0 instanceof ViewGroup) == false) goto L7;
        ((ViewGroup) r0).addView(r3, r4, r5);
        return;
    L7:
        throw new UnsupportedOperationException("Refreshable View is not a ViewGroup so can't addView");
    }

    public final void b0() {
        if (T() == false) goto L9;
        long r0 = System.currentTimeMillis() - this.F;
        if (r0 < 1000) goto L7;
        m0(State.RESET, new boolean[0]);
        return;
    L7:
        postDelayed(this.G, r0);
        return;
    }

    protected void c0(boolean r3) {
        if (this.m.showHeaderLoadingLayout() == false) goto L6;
        this.w.uc(this.a);
    L6:
        if (this.m.showFooterLoadingLayout() == false) goto L8;
        this.x.uc(this.a);
    L8:
        if (r3 == true) goto L10;
        B();
        return;
    L10:
        if (this.p == false) goto L18;
        c r4 = new c(this);
        int r0 = f.c[this.n.ordinal()];
        if (r0 != 1) goto L14;
    L16:
        int r1 = getFooterSize();
    L17:
        u0(r1, r4);
        return;
    L14:
        if (r0 == 3) goto L16;
        r1 = -getHeaderSize();
        goto L17
    L18:
        o0(0);
    }

    protected void d0() {
        int r0 = f.c[this.n.ordinal()];
        if (r0 != 1) goto L5;
        com.handmark.pulltorefresh.library.internal.d r1 = this.x;
    L9:
        r1.wc(this.a);
        return;
    L5:
        if (r0 != 2) goto L11;
        r1 = this.w;
        goto L9
    }

    protected void e0() {
        this.k = false;
        this.t = true;
        this.w.Ac(this.a);
        this.w.xc();
        this.x.Ac(this.a);
        o0(0);
        l r0 = this.C;
        if (r0 == null) goto L6;
        r0.a();
        return;
    }

    public final Mode getCurrentMode() {
        return this.n;
    }

    public final boolean getFilterTouchEvents() {
        return this.r;
    }

    protected final com.handmark.pulltorefresh.library.internal.d getFooterLayout() {
        return this.x;
    }

    protected final int getFooterSize() {
        return this.x.getContentSize();
    }

    protected final com.handmark.pulltorefresh.library.internal.d getHeaderLayout() {
        return this.w;
    }

    protected final int getHeaderSize() {
        return this.w.getContentSize();
    }

    public final com.handmark.pulltorefresh.library.a getLoadingLayoutProxy() {
        return H(true, true);
    }

    public final Mode getMode() {
        return this.m;
    }

    public abstract Orientation getPullToRefreshScrollDirection();

    protected int getPullToRefreshScrollDuration() {
        return CrashConfig.DEFAULT_MAX_NO_OF_LINES;
    }

    protected int getPullToRefreshScrollDurationLonger() {
        return 325;
    }

    public final T getRefreshableView() {
        return this.c;
    }

    protected RelativeLayout getRefreshableViewWrapper() {
        return this.o;
    }

    public final boolean getShowViewWhileRefreshing() {
        return this.p;
    }

    public final State getState() {
        return this.l;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    protected final void h0() {
        int r0 = getMaximumPullScroll();
        int r1 = getPaddingLeft();
        int r2 = getPaddingTop();
        int r3 = getPaddingRight();
        int r4 = getPaddingBottom();
        v0();
        int r5 = f.a[getPullToRefreshScrollDirection().ordinal()];
        if (r5 == 1) goto L16;
        if (r5 == 2) goto L8;
    L23:
        setPadding(r1, r2, r3, r4);
        return;
    L8:
        if (this.m.showHeaderLoadingLayout() == false) goto L10;
        this.w.setHeight(r0);
        r2 = -r0;
    L12:
        if (this.m.showFooterLoadingLayout() == false) goto L14;
        this.x.setHeight(r0);
        r4 = -r0;
        goto L23
    L14:
        r4 = 0;
        goto L23
    L10:
        r2 = 0;
        goto L12
    L16:
        if (this.m.showHeaderLoadingLayout() == false) goto L18;
        this.w.setWidth(r0);
        r1 = -r0;
    L20:
        if (this.m.showFooterLoadingLayout() == false) goto L22;
        this.x.setWidth(r0);
        r3 = -r0;
        goto L23
    L22:
        r3 = 0;
        goto L23
    L18:
        r1 = 0;
        goto L20
    }

    protected final void j0(int r4, int r5) {
        LinearLayout.LayoutParams r0 = (LinearLayout.LayoutParams) this.o.getLayoutParams();
        int r1 = f.a[getPullToRefreshScrollDirection().ordinal()];
        if (r1 == 1) goto L11;
        if (r1 == 2) goto L8;
        return;
    L8:
        if (r0.height == r5) goto L15;
        r0.height = r5;
    L13:
        this.o.requestLayout();
        return;
    L15:
        return;
    L11:
        if (r0.width == r4) goto L16;
        r0.width = r4;
        goto L13
    }

    public void k0(m r3) {
        m0(State.OVERPULLED, new boolean[0]);
        u0(-getHeight(), r3);
    }

    public void l0(CharSequence r2, Mode r3) {
        H(r3.showHeaderLoadingLayout(), r3.showFooterLoadingLayout()).setReleaseLabel(r2);
    }

    final void m0(State r2, boolean... r3) {
        if (H == true) goto L5;
    L7:
        this.l = r2;
        f0(this.a);
        int r4 = f.b[this.l.ordinal()];
        if (r4 != 1) goto L10;
        e0();
    L25:
        i<T> r5 = this.A;
        if (r5 == null) goto L29;
        r5.a(this, this.l, this.n);
        return;
    L29:
        return;
    L10:
        if (r4 != 2) goto L12;
        Y();
        goto L25
    L12:
        if (r4 != 3) goto L14;
        d0();
        goto L25
    L14:
        if (r4 != 4) goto L16;
    L21:
        c0(r3[0]);
        goto L25
    L16:
        if (r4 == 5) goto L21;
        if (r4 != 7) goto L25;
        U();
        goto L25
    L5:
        if (com.yy.base.g.f == false) goto L7;
        com.yy.base.logger.m.o();
        goto L7
    }

    public final void o0(int r3) {
        r0(r3, getPullToRefreshScrollDuration());
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent r9) {
        if (H == false) goto L8;
        if (com.yy.base.g.f == false) goto L8;
        com.yy.base.logger.m.o();
    L8:
        if (L() == true) goto L10;
        return false;
    L10:
        int r0 = r9.getAction();
        if (r0 != 3) goto L13;
    L69:
        this.k = false;
        return false;
    L13:
        if (r0 == 1) goto L69;
        if (r0 != 0) goto L17;
    L19:
        if (r0 == 0) goto L65;
        if (r0 != 2) goto L68;
        if (this.q == true) goto L29;
        if (T() == false) goto L29;
        return true;
    L29:
        if (N() == false) goto L68;
        float r1 = r9.getY();
        float r10 = r9.getX();
        if (f.a[getPullToRefreshScrollDirection().ordinal()] == 1) goto L33;
        float r3 = r1 - this.h;
        float r4 = r10 - this.g;
    L34:
        float r5 = Math.abs(r3);
        if (H == false) goto L40;
        if (com.yy.base.g.f == false) goto L40;
        com.yy.base.logger.m.l("PullToRefresh", "diff=" + r3 + ", oppositeDiff=" + r4, new Object[0]);
    L40:
        if (r5 <= this.f) goto L68;
        if (this.r == false) goto L46;
        if (r5 <= Math.abs(r4)) goto L68;
    L46:
        if (this.m.showHeaderLoadingLayout() == false) goto L56;
        if (r3 < 1.0f) goto L56;
        if (P() == false) goto L56;
        this.h = r1;
        this.g = r10;
        this.k = true;
        if (this.m != Mode.BOTH) goto L68;
        Mode r11 = Mode.PULL_FROM_START;
    L54:
        this.n = r11;
    L56:
        if (this.m.showFooterLoadingLayout() == false) goto L68;
        if (r3 > (-1.0f)) goto L68;
        if (O() == false) goto L68;
        this.h = r1;
        this.g = r10;
        this.k = true;
        if (this.m != Mode.BOTH) goto L68;
        r11 = Mode.PULL_FROM_END;
        goto L54
    L33:
        r3 = r10 - this.g;
        r4 = r1 - this.h;
    L68:
        return this.k;
    L65:
        if (N() == false) goto L68;
        float r2 = r9.getY();
        this.j = r2;
        this.h = r2;
        float r12 = r9.getX();
        this.i = r12;
        this.g = r12;
        this.k = false;
        goto L68
    L17:
        if (this.k == false) goto L19;
        return true;
    }

    @Override // android.view.View
    protected final void onRestoreInstanceState(Parcelable r5) {
        if ((r5 instanceof Bundle) == false) goto L11;
        Bundle r6 = (Bundle) r5;
        setMode(Mode.mapIntToValue(r6.getInt("ptr_mode", 0)));
        this.n = Mode.mapIntToValue(r6.getInt("ptr_current_mode", 0));
        this.q = r6.getBoolean("ptr_disable_scrolling", false);
        this.p = r6.getBoolean("ptr_show_refreshing_view", true);
        super.onRestoreInstanceState(r6.getParcelable("ptr_super"));
        State r0 = State.mapIntToValue(r6.getInt("ptr_state", 0));
        if (r0 != State.REFRESHING) goto L7;
    L8:
        m0(r0, new boolean[]{true});
    L9:
        V(r6);
        return;
    L7:
        if (r0 != State.MANUAL_REFRESHING) goto L9;
    L11:
        super.onRestoreInstanceState(r5);
    }

    @Override // android.view.View
    protected final Parcelable onSaveInstanceState() {
        Bundle r0 = new Bundle();
        X(r0);
        r0.putInt("ptr_state", this.l.getIntValue());
        r0.putInt("ptr_mode", this.m.getIntValue());
        r0.putInt("ptr_current_mode", this.n.getIntValue());
        r0.putBoolean("ptr_disable_scrolling", this.q);
        r0.putBoolean("ptr_show_refreshing_view", this.p);
        r0.putParcelable("ptr_super", super.onSaveInstanceState());
        return r0;
    }

    @Override // android.view.View
    protected final void onSizeChanged(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r1, r2, r3, r4);
        h0();
        j0(r1, r2);
        post(new d(this));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent r5) {
        if (H == false) goto L8;
        if (com.yy.base.g.f == false) goto L8;
        com.yy.base.logger.m.o();
    L8:
        if (L() == true) goto L11;
        return false;
    L11:
        if (this.q == true) goto L16;
        if (T() == false) goto L16;
        return true;
    L16:
        if (r5.getAction() == 0) goto L18;
    L20:
        int r0 = r5.getAction();
        if (r0 == 0) goto L53;
        if (r0 == 1) goto L33;
        if (r0 == 2) goto L29;
        if (r0 == 3) goto L33;
    L56:
        return false;
    L29:
        if (this.k == false) goto L56;
        this.h = r5.getY();
        this.g = r5.getX();
        g0();
        return true;
    L33:
        if (this.k == false) goto L56;
        this.k = false;
        State r6 = this.l;
        if (r6 != State.OVERPULLED) goto L39;
        k0(new b(this));
        return true;
    L39:
        if (r6 != State.RELEASE_TO_REFRESH) goto L47;
        if (this.y == null) goto L43;
    L44:
        m0(State.REFRESHING, new boolean[]{true});
        return true;
    L43:
        if (this.z != null) goto L44;
    L47:
        if (T() == false) goto L50;
        o0(0);
        return true;
    L50:
        m0(State.RESET, new boolean[0]);
        return true;
    L53:
        if (N() == false) goto L56;
        float r1 = r5.getY();
        this.j = r1;
        this.h = r1;
        float r7 = r5.getX();
        this.i = r7;
        this.g = r7;
        return true;
    L18:
        if (r5.getEdgeFlags() == 0) goto L20;
        return false;
    }

    public void setDisableScrollingWhileRefreshing(boolean r1) {
        setScrollingWhileRefreshingEnabled(!r1);
    }

    public final void setFilterTouchEvents(boolean r1) {
        this.r = r1;
    }

    public void setGoUpstairs(boolean r4) {
        com.yy.base.logger.m.l("PullToRefresh", "setGoUpstairs : " + r4, new Object[0]);
        this.a = r4;
    }

    protected final void setHeaderScroll(int r4) {
        if (this.t == false) goto L9;
        if (r4 >= 0) goto L6;
        this.w.setVisibility(0);
        this.w.setMtranslatey(r4);
        goto L9
    L6:
        if (r4 <= 0) goto L8;
        this.x.setVisibility(0);
        goto L9
    L8:
        this.w.setVisibility(4);
        this.x.setVisibility(4);
    L9:
        int r0 = f.a[getPullToRefreshScrollDirection().ordinal()];
        if (r0 != 1) goto L12;
        scrollTo(r4, 0);
        return;
    L12:
        if (r0 != 2) goto L18;
        scrollTo(0, r4);
        return;
    }

    public void setLastUpdatedLabel(CharSequence r2) {
        getLoadingLayoutProxy().setLastUpdatedLabel(r2);
    }

    public void setLoadingDrawable(Drawable r2) {
        getLoadingLayoutProxy().setLoadingDrawable(r2);
    }

    @Override // android.view.View
    public void setLongClickable(boolean r2) {
        getRefreshableView().setLongClickable(r2);
    }

    public final void setMode(Mode r2) {
        if (r2 == this.m) goto L6;
        this.m = r2;
        w0();
        return;
    }

    public void setOnOverPulledScrollFinishedListener(h r1) {
        this.b = r1;
    }

    public void setOnPullEventListener(i<T> r1) {
        this.A = r1;
    }

    public final void setOnRefreshListener(j<T> r1) {
        this.z = r1;
        this.y = null;
    }

    public final void setOnRefreshListener(k<T> r1) {
        this.y = r1;
        this.z = null;
    }

    public final void setOnShowTopLine(l r1) {
        this.C = r1;
    }

    public void setPullLabel(CharSequence r2) {
        getLoadingLayoutProxy().setPullLabel(r2);
    }

    public void setPullListener(com.handmark.pulltorefresh.library.d r1) {
        this.D = r1;
    }

    public final void setPullToRefreshEnabled(boolean r1) {
        if (r1 == false) goto L4;
        Mode r2 = Mode.getDefault();
    L5:
        setMode(r2);
        return;
    L4:
        r2 = Mode.DISABLED;
        goto L5
    }

    public final void setPullToRefreshOverScrollEnabled(boolean r1) {
        this.s = r1;
    }

    public final void setRefreshing(boolean r4) {
        if (T() == true) goto L6;
        m0(State.MANUAL_REFRESHING, new boolean[]{r4});
        return;
    }

    public void setRefreshingLabel(CharSequence r2) {
        getLoadingLayoutProxy().setRefreshingLabel(r2);
    }

    public void setReleaseLabel(CharSequence r2) {
        l0(r2, Mode.BOTH);
    }

    public void setScrollAnimationInterpolator(Interpolator r1) {
        this.u = r1;
    }

    public final void setScrollingWhileRefreshingEnabled(boolean r1) {
        this.q = r1;
    }

    public final void setShowViewWhileRefreshing(boolean r1) {
        this.p = r1;
    }

    public void setSpecialBgURL(String r1) {
        this.d = r1;
    }

    protected final void u0(int r9, m r10) {
        s0(r9, getPullToRefreshScrollDuration(), 0, r10);
    }

    void v0() {
        if (TextUtils.isEmpty(this.d) == true) goto L5;
        WeakReference r0 = new WeakReference(this.w);
        com.yy.base.imageloader.g.H(getContext(), this.d, new e(this, r0));
        return;
    L5:
        this.w.setBackgroundColor(this.E);
    }

    protected void w0() {
        LinearLayout.LayoutParams r0 = getLoadingLayoutLayoutParams();
        if (this != this.w.getParent()) goto L6;
        removeView(this.w);
    L6:
        if (this.m.showHeaderLoadingLayout() == false) goto L9;
        z(this.w, 0, r0);
    L9:
        if (this != this.x.getParent()) goto L12;
        removeView(this.x);
    L12:
        if (this.m.showFooterLoadingLayout() == false) goto L14;
        A(this.x, r0);
    L14:
        h0();
        Mode r1 = this.m;
        if (r1 != Mode.BOTH) goto L18;
        r1 = Mode.PULL_FROM_START;
    L18:
        this.n = r1;
    }

    protected final void z(View r1, int r2, ViewGroup.LayoutParams r3) {
        super.addView(r1, r2, r3);
    }
}
