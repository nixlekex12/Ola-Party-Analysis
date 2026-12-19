package com.yy.weight.rangebar;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.annotation.InterpolatorRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.a0;
import androidx.appcompat.widget.b0;
import androidx.appcompat.widget.c0;
import androidx.appcompat.widget.l;
import androidx.appcompat.widget.n;
import androidx.appcompat.widget.o;
import androidx.appcompat.widget.p;
import androidx.appcompat.widget.q;
import androidx.appcompat.widget.r;
import androidx.appcompat.widget.s;
import androidx.appcompat.widget.t;
import androidx.appcompat.widget.u;
import androidx.appcompat.widget.v;
import androidx.appcompat.widget.w;
import androidx.appcompat.widget.x;
import androidx.appcompat.widget.y;
import androidx.appcompat.widget.z;
import com.live.party.R;
import com.yy.base.ani.h;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes10.dex */
public class RangeProgressBar extends YYView {
    private static final DecelerateInterpolator O = null;
    private boolean A;
    private boolean B;
    private float C;
    private float D;
    boolean E;
    private boolean F;
    private final ArrayList<b> G;
    private Drawable H;
    private Rect I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f1019J;
    protected int K;
    protected int L;
    protected int M;
    protected int N;
    protected int f;
    protected int g;
    protected int h;
    int i;
    int j;
    int k;
    int l;
    private int m;
    private int n;
    private int o;
    private int p;
    protected boolean q;
    private Drawable r;
    private Drawable s;
    private a t;
    int u;
    private boolean v;
    private Interpolator w;
    private c x;
    private long y;
    private boolean z;

    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = null;
        int endValue;
        int startValue;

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

        private SavedState(Parcel r2) {
            super(r2);
            this.startValue = r2.readInt();
            this.endValue = r2.readInt();
        }

        /* synthetic */ SavedState(Parcel r1, f r2) {
            this(r1);
        }

        SavedState(Parcelable r1) {
            super(r1);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel r1, int r2) {
            super.writeToParcel(r1, r2);
            r1.writeInt(this.startValue);
            r1.writeInt(this.endValue);
        }
    }

    private static class a {
        ColorStateList a;
        PorterDuff.Mode b;
        boolean c;
        boolean d;
        ColorStateList e;
        PorterDuff.Mode f;
        boolean g;
        boolean h;

        private a() {
        }

        /* synthetic */ a(d r1) {
            this();
        }
    }

    private static class b {
        private static final androidx.core.util.g<b> f = null;
        public int a;
        public int b;
        public int c;
        public boolean d;
        public boolean e;

        static {
            f = new androidx.core.util.g(24);
        }

        private b() {
        }

        public static b a(int r1, int r2, int r3, boolean r4, boolean r5) {
            b r0 = f.a();
            if (r0 != null) goto L5;
            r0 = new b();
        L5:
            r0.a = r1;
            r0.b = r2;
            r0.c = r3;
            r0.d = r4;
            r0.e = r5;
            return r0;
        }

        public void b() {
            f.b(this);
        }
    }

    private class c implements Runnable {
        final /* synthetic */ RangeProgressBar a;

        private c(RangeProgressBar r1) {
            this.a = r1;
        }

        /* synthetic */ c(RangeProgressBar r1, e r2) {
            this(r1);
        }

        @Override // java.lang.Runnable
        public void run() {
            RangeProgressBar r0 = this.a;
            monitor-enter(r0);
            int r1 = RangeProgressBar.c(this.a).size();     // Catch: Throwable -> L10
            int r3 = 0;
        L5:
            if (r3 >= r1) goto L7;
            b r4 = (b) RangeProgressBar.c(this.a).get(r3);     // Catch: Throwable -> L10
            RangeProgressBar.e(this.a, r4.a, r4.b, r4.c, r4.d, true, r4.e);     // Catch: Throwable -> L10
            r4.b();     // Catch: Throwable -> L10
            r3 = r3 + 1;     // Catch: Throwable -> L10
            goto L5
        L7:
            RangeProgressBar.c(this.a).clear();     // Catch: Throwable -> L10
            RangeProgressBar.d(this.a, false);     // Catch: Throwable -> L10
            monitor-exit(r0);     // Catch: Throwable -> L10
            return;
        L10:
            th = move-exception;
            throw th;
        }
    }

    static {
        O = new DecelerateInterpolator();
    }

    public RangeProgressBar(Context r2, AttributeSet r3) {
        this(r2, r3, R.attr.sephiroth_rangeProgressBarStyle);
    }

    public RangeProgressBar(Context r5, AttributeSet r6, int r7) {
        super(r5, r6, r7);
        this.G = new ArrayList();
        this.y = Thread.currentThread().getId();
        l();
        TypedArray r8 = r5.obtainStyledAttributes(r6, new int[]{android.R.attr.maxWidth, android.R.attr.maxHeight, android.R.attr.max, android.R.attr.progressDrawable, android.R.attr.minWidth, android.R.attr.minHeight, android.R.attr.interpolator, android.R.attr.progressTint, android.R.attr.progressTintMode, android.R.attr.progressBackgroundTint, android.R.attr.progressBackgroundTintMode, R.attr.range_progress_endMinValue, R.attr.range_progress_endValue, R.attr.range_progress_offset, R.attr.range_progress_startEnd_minDiff, R.attr.range_progress_startMaxValue, R.attr.range_progress_startValue}, r7, 0);
        this.v = true;
        Drawable r0 = r8.getDrawable(3);
        if (r0 != null) goto L5;
    L8:
        this.i = r8.getDimensionPixelSize(4, this.i);
        this.j = r8.getDimensionPixelSize(0, this.j);
        this.k = r8.getDimensionPixelSize(5, this.k);
        this.l = r8.getDimensionPixelSize(1, this.l);
        this.f = r8.getInteger(14, 0);
        this.m = r8.getDimensionPixelSize(13, 0);
        this.h = r8.getInteger(11, -1);
        this.g = r8.getInteger(15, -1);
        int r1 = r8.getResourceId(6, android.R.anim.linear_interpolator);
        if (r1 <= 0) goto L11;
        t(r5, r1);
    L11:
        setMax(r8.getInteger(2, this.p));
        this.v = false;
        d r2 = null;
        if (r8.hasValue(8) == false) goto L18;
        if (this.t != null) goto L16;
        this.t = new a(r2);
    L16:
        a r3 = this.t;
        r3.b = com.yy.weight.rangebar.a.a(r8.getInt(8, -1), null);
        this.t.d = true;
    L18:
        if (r8.hasValue(7) == false) goto L24;
        if (this.t != null) goto L22;
        this.t = new a(r2);
    L22:
        a r4 = this.t;
        r4.a = r8.getColorStateList(7);
        this.t.c = true;
    L24:
        if (r8.hasValue(10) == false) goto L30;
        if (this.t != null) goto L28;
        this.t = new a(r2);
    L28:
        a r9 = this.t;
        r9.f = com.yy.weight.rangebar.a.a(r8.getInt(10, -1), null);
        this.t.h = true;
    L30:
        if (r8.hasValue(9) == true) goto L32;
    L35:
        int r10 = r8.getInteger(16, this.o);
        int r11 = r8.getInteger(12, this.n);
        r8.recycle();
        h();
        if (getImportantForAccessibility() != 0) goto L38;
        setImportantForAccessibility(1);
    L38:
        w(this.g, this.h);
        s(r10, r11);
        this.q = true;
        return;
    L32:
        if (this.t != null) goto L34;
        this.t = new a(r2);
    L34:
        a r12 = this.t;
        r12.e = r8.getColorStateList(9);
        this.t.g = true;
        goto L35
    L5:
        if (o(r0) == false) goto L7;
        setProgressDrawableTiled(r0);
        goto L8
    L7:
        setProgressDrawable(r0);
        goto L8
    }

    private void A(int r4, int r5) {
        this.M = getPaddingLeft();
        this.N = getPaddingRight();
        this.L = getPaddingTop();
        int r0 = getPaddingBottom();
        this.K = r0;
        int r6 = r4 - (this.N + this.M);
        int r7 = r5 - (this.L + r0);
        this.H = null;
        this.I = null;
        this.f1019J = r6;
        Drawable r1 = this.r;
        if (r1 == null) goto L6;
        r1.setBounds(0, 0, r6, r7);
        Drawable r8 = ((LayerDrawable) this.r).findDrawableByLayerId(android.R.id.progress);
        this.H = r8;
        this.I = r8.getBounds();
        return;
    }

    private void B() {
        int[] r0 = getDrawableState();
        Drawable r1 = this.r;
        if (r1 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L11;
        invalidate();
        return;
    L11:
        return;
    L5:
        if (r1.isStateful() == false) goto L7;
        r2 = r1.setState(r0);
        goto L8
    }

    public static /* synthetic */ void b(RangeProgressBar r0, ValueAnimator r1, ValueAnimator r2, ValueAnimator r3) {
        r0.n(r1, r2, r3);
    }

    static /* bridge */ /* synthetic */ ArrayList c(RangeProgressBar r0) {
        return r0.G;
    }

    static /* bridge */ /* synthetic */ void d(RangeProgressBar r0, boolean r1) {
        r0.B = r1;
    }

    static /* bridge */ /* synthetic */ void e(RangeProgressBar r0, int r1, int r2, int r3, boolean r4, boolean r5, boolean r6) {
        r0.i(r1, r2, r3, r4, r5, r6);
    }

    private void f() {
        a r0 = this.t;
        if (r0.c == false) goto L5;
    L6:
        Drawable r1 = k(android.R.id.progress, true);
        if (r1 == null) goto L19;
        a r2 = this.t;
        if (r2.c == false) goto L11;
        androidx.core.graphics.drawable.a.o(r1, r2.a);
    L11:
        a r3 = this.t;
        if (r3.d == false) goto L15;
        androidx.core.graphics.drawable.a.p(r1, r3.b);
    L15:
        if (r1.isStateful() == false) goto L20;
        r1.setState(getDrawableState());
        return;
    L20:
        return;
    L19:
        return;
    L5:
        if (r0.d == true) goto L6;
    }

    private void g() {
        a r0 = this.t;
        if (r0.g == false) goto L5;
    L6:
        Drawable r1 = k(android.R.id.background, false);
        if (r1 == null) goto L19;
        a r2 = this.t;
        if (r2.g == false) goto L11;
        androidx.core.graphics.drawable.a.o(r1, r2.e);
    L11:
        a r3 = this.t;
        if (r3.h == false) goto L15;
        androidx.core.graphics.drawable.a.p(r1, r3.f);
    L15:
        if (r1.isStateful() == false) goto L20;
        r1.setState(getDrawableState());
        return;
    L20:
        return;
    L19:
        return;
    L5:
        if (r0.h == true) goto L6;
    }

    private void h() {
        if (this.r != null) goto L5;
        return;
    L5:
        if (this.t == null) goto L9;
        f();
        g();
        return;
    }

    private synchronized void i(int r9, int r10, int r11, boolean r12, boolean r13, boolean r14) {
        monitor-enter(this);
        m.l("RangeProgressBar", "doRefreshProgress(%d, %d, %b, %b)", new Object[]{Integer.valueOf(r10), Integer.valueOf(r11), Boolean.valueOf(r12), Boolean.valueOf(r14)});     // Catch: Throwable -> L16
        int r0 = this.p;     // Catch: Throwable -> L16
        float r1 = 0.0f;
        if (r0 <= 0) goto L6;
        float r2 = r10 / r0;     // Catch: Throwable -> L16
    L7:
        if (r0 <= 0) goto L9;
        r1 = r11 / r0;     // Catch: Throwable -> L16
    L9:
        if (r14 == false) goto L11;
        final ValueAnimator r15 = h.ofFloat(new float[]{this.C, r2});     // Catch: Throwable -> L16
        final ValueAnimator r16 = h.ofFloat(new float[]{this.D, r1});     // Catch: Throwable -> L16
        com.yy.base.ani.a.c(r15, this, "RangeProgressbar");     // Catch: Throwable -> L16
        com.yy.base.ani.a.c(r16, this, "RangeProgressbar");     // Catch: Throwable -> L16
        r16.addUpdateListener(new com.yy.weight.rangebar.c(this, r15, r16));     // Catch: Throwable -> L16
        AnimatorSet r3 = com.yy.base.ani.f.a();     // Catch: Throwable -> L16
        com.yy.base.ani.a.c(r3, this, "");     // Catch: Throwable -> L16
        r3.playTogether(new Animator[]{r15, r16});     // Catch: Throwable -> L16
        r3.setDuration(80);     // Catch: Throwable -> L16
        r3.setInterpolator(O);     // Catch: Throwable -> L16
        r3.start();     // Catch: Throwable -> L16
    L12:
        if (r13 == false) goto L14;
        p(r12, r10, r11);     // Catch: Throwable -> L16
    L14:
        monitor-exit(this);
        return;
    L11:
        x(r9, r2, r1);     // Catch: Throwable -> L16
        goto L12
    L6:
        r2 = 0.0f;
    L16:
        th = move-exception;
        throw th;
    }

    @Nullable
    private Drawable k(int r4, boolean r5) {
        Drawable r0 = this.r;
        Drawable r1 = null;
        if (r0 == null) goto L11;
        this.r = r0.mutate();
        if ((r0 instanceof LayerDrawable) == false) goto L7;
        r1 = ((LayerDrawable) r0).findDrawableByLayerId(r4);
    L7:
        if (r5 == false) goto L11;
        if (r1 != null) goto L11;
        return r0;
    L11:
        return r1;
    }

    private void l() {
        this.p = 100;
        this.n = 100;
        this.o = 0;
        this.i = 24;
        this.j = 48;
        this.k = 24;
        this.l = 48;
    }

    private /* synthetic */ void n(ValueAnimator r1, ValueAnimator r2, ValueAnimator r3) {
        x(android.R.id.progress, ((Float) r1.getAnimatedValue()).floatValue(), ((Float) r2.getAnimatedValue()).floatValue());
    }

    private static boolean o(Drawable r4) {
        if ((r4 instanceof LayerDrawable) == false) goto L13;
        LayerDrawable r5 = (LayerDrawable) r4;
        int r0 = r5.getNumberOfLayers();
        int r2 = 0;
    L5:
        if (r2 >= r0) goto L11;
        if (o(r5.getDrawable(r2)) == true) goto L8;
        r2 = r2 + 1;
        goto L5
    L8:
        return true;
    L11:
        return false;
    L13:
        if ((r4 instanceof StateListDrawable) == false) goto L16;
        return false;
    L16:
        return r4 instanceof BitmapDrawable;
    }

    private synchronized void r(int r9, int r10, int r11, boolean r12, boolean r13) {
        monitor-enter(this);
    L16:
        th = move-exception;
        throw th;
    L4:
        if (this.y != Thread.currentThread().getId()) goto L7;
        i(r9, r10, r11, r12, true, r13);     // Catch: Throwable -> L16
    L14:
        monitor-exit(this);
        return;
    L7:
        if (this.x != null) goto L9;
        this.x = new c(this, null);     // Catch: Throwable -> L16
    L9:
        b r0 = b.a(r9, r10, r11, r12, r13);     // Catch: Throwable -> L16
        this.G.add(r0);     // Catch: Throwable -> L16
        if (this.A == false) goto L14;
        if (this.B == true) goto L14;
        removeCallbacks(this.x);     // Catch: Throwable -> L16
        post(this.x);     // Catch: Throwable -> L16
        this.B = true;     // Catch: Throwable -> L16
        goto L14
    }

    private void x(int r4, float r5, float r6) {
        m.l("RangeProgressBar", "setVisualProgress(%g, %g)", new Object[]{Float.valueOf(r5), Float.valueOf(r6)});
        this.C = r5;
        this.D = r6;
        invalidate();
        q(r4, r5, r6);
    }

    private void y(Drawable r3) {
        Drawable r0 = this.s;
        this.s = r3;
        if (r0 != r3) goto L5;
        return;
    L5:
        if (r0 == null) goto L7;
        r0.setVisible(false, false);
    L7:
        Drawable r1 = this.s;
        if (r1 != null) goto L10;
        return;
    L10:
        if (getWindowVisibility() == 0) goto L12;
    L14:
        boolean r2 = false;
    L15:
        r1.setVisible(r2, false);
        return;
    L12:
        if (isShown() == false) goto L14;
        r2 = true;
        goto L15
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r8v2, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r8v5, types: [android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable] */
    private Drawable z(Drawable r8, boolean r9) {
        if ((r8 instanceof LayerDrawable) == false) goto L22;
        LayerDrawable r10 = (LayerDrawable) r8;
        int r11 = r10.getNumberOfLayers();
        Drawable[] r0 = new Drawable[r11];
        int r2 = 0;
        int r3 = 0;
    L5:
        if (r3 >= r11) goto L14;
        int r4 = r10.getId(r3);
        Drawable r5 = r10.getDrawable(r3);
        if (r4 != 16908301) goto L9;
    L12:
        boolean r6 = true;
    L13:
        r0[r3] = z(r5, r6);
        r3 = r3 + 1;
        goto L5
    L9:
        if (r4 == 16908303) goto L12;
        r6 = false;
        goto L13
    L14:
        LayerDrawable r1 = new LayerDrawable(r0);
    L15:
        if (r2 >= r11) goto L20;
        r1.setId(r2, r10.getId(r2));
        if (Build.VERSION.SDK_INT < 23) goto L19;
        c0.a(r1, r2, l.a(r10, r2));
        n.a(r1, r2, androidx.appcompat.widget.m.a(r10, r2));
        p.a(r1, r2, o.a(r10, r2));
        r.a(r1, r2, q.a(r10, r2));
        t.a(r1, r2, s.a(r10, r2));
        v.a(r1, r2, u.a(r10, r2));
        x.a(r1, r2, w.a(r10, r2));
        z.a(r1, r2, y.a(r10, r2));
        b0.a(r1, r2, a0.a(r10, r2));
    L19:
        r2 = r2 + 1;
        goto L15
    L20:
        return r1;
    L22:
        if ((r8 instanceof StateListDrawable) == true) goto L33;
        if ((r8 instanceof BitmapDrawable) == false) goto L31;
        r8 = (BitmapDrawable) r8.getConstantState().newDrawable(getResources());
        r8.setTileModeXY(Shader.TileMode.REPEAT, Shader.TileMode.CLAMP);
        if (this.u > 0) goto L28;
        this.u = r8.getIntrinsicWidth();
    L28:
        if (r9 == false) goto L31;
        return new ClipDrawable(r8, 8388611, 1);
    L31:
        return r8;
    L33:
        throw new RuntimeException("StateListDrawable not supported");
    }

    @Override // android.view.View
    public void drawableHotspotChanged(float r2, float r3) {
        super.drawableHotspotChanged(r2, r3);
        Drawable r0 = this.r;
        if (r0 == null) goto L6;
        androidx.core.graphics.drawable.a.k(r0, r2, r3);
        return;
    }

    @Override // android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        B();
    }

    @Override // android.view.View
    public CharSequence getAccessibilityClassName() {
        return RangeProgressBar.class.getName();
    }

    Drawable getCurrentDrawable() {
        return this.s;
    }

    public Interpolator getInterpolator() {
        return this.w;
    }

    public synchronized int getMax() {
        monitor-enter(this);
        int r0 = this.p;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public int getMinMapStepSize() {
        return this.f;
    }

    @Nullable
    public ColorStateList getProgressBackgroundTintList() {
        a r0 = this.t;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.e;
    }

    @Nullable
    public PorterDuff.Mode getProgressBackgroundTintMode() {
        a r0 = this.t;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.f;
    }

    public Drawable getProgressDrawable() {
        return this.r;
    }

    public int getProgressEnd() {
        return this.n;
    }

    public int getProgressEndMinValue() {
        int r0 = this.h;
        if (r0 == (-1)) goto L6;
        return r0;
    L6:
        return getProgressStart() + this.f;
    }

    public int getProgressOffset() {
        return this.m;
    }

    public int getProgressStart() {
        return this.o;
    }

    public int getProgressStartMaxValue() {
        int r0 = this.g;
        if (r0 == (-1)) goto L6;
        return r0;
    L6:
        return getProgressEnd() - this.f;
    }

    @Nullable
    public ColorStateList getProgressTintList() {
        a r0 = this.t;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.a;
    }

    @Nullable
    public PorterDuff.Mode getProgressTintMode() {
        a r0 = this.t;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.b;
    }

    @Override // com.yy.base.memoryrecycle.views.YYView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@NonNull Drawable r6) {
        if (this.z == false) goto L5;
        return;
    L5:
        if (verifyDrawable(r6) == false) goto L7;
        Rect r7 = r6.getBounds();
        int r0 = getScrollX() + getPaddingLeft();
        int r1 = getScrollY() + getPaddingTop();
        invalidate(r7.left + r0, r7.top + r1, r7.right + r0, r7.bottom + r1);
        return;
    L7:
        super.invalidateDrawable(r6);
    }

    void j(Canvas r9) {
        Drawable r0 = this.r;
        if (r0 == null) goto L15;
        int r1 = r9.save();
        if (m() == true) goto L7;
    L9:
        r9.translate(this.M, this.L);
    L10:
        Rect r2 = this.I;
        if (r2 == null) goto L13;
        int r3 = this.f1019J;
        int r4 = this.m;
        float r5 = r3 - r4;
        this.H.setBounds((int) (this.C * r5), r2.top, r4 + ((int) (this.D * r5)), r2.bottom);
    L13:
        r0.draw(r9);
        r9.restoreToCount(r1);
        return;
    L7:
        if (this.E == false) goto L9;
        r9.translate(getWidth() - this.N, this.L);
        r9.scale(-1.0f, 1.0f);
        goto L10
    }

    @Override // android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable r0 = this.r;
        if (r0 == null) goto L6;
        r0.jumpToCurrentState();
        return;
    }

    protected boolean m() {
        if (getLayoutDirection() == 1) goto L7;
        return false;
    L7:
        return true;
    }

    @Override // com.yy.base.memoryrecycle.views.YYView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        monitor-enter(this);
        int r0 = this.G.size();     // Catch: Throwable -> L11
        int r1 = 0;
    L5:
        if (r1 >= r0) goto L7;
        b r2 = this.G.get(r1);     // Catch: Throwable -> L11
        i(r2.a, r2.b, r2.c, r2.d, true, r2.e);     // Catch: Throwable -> L11
        r2.b();     // Catch: Throwable -> L11
        r1 = r1 + 1;     // Catch: Throwable -> L11
        goto L5
    L7:
        this.G.clear();     // Catch: Throwable -> L11
        monitor-exit(this);     // Catch: Throwable -> L11
        this.A = true;
        return;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.base.memoryrecycle.views.YYView, android.view.View
    protected void onDetachedFromWindow() {
        c r0 = this.x;
        if (r0 == null) goto L5;
        removeCallbacks(r0);
        this.B = false;
    L5:
        super.onDetachedFromWindow();
        this.A = false;
    }

    @Override // android.view.View
    protected synchronized void onDraw(Canvas r1) {
        monitor-enter(this);
        super.onDraw(r1);     // Catch: Throwable -> L6
        j(r1);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // android.view.View
    protected synchronized void onMeasure(int r6, int r7) {
        monitor-enter(this);
        Drawable r0 = this.s;     // Catch: Throwable -> L10
        if (r0 == null) goto L6;
        int r2 = Math.max(this.i, Math.min(this.j, r0.getIntrinsicWidth()));     // Catch: Throwable -> L10
        int r1 = Math.max(this.k, Math.min(this.l, r0.getIntrinsicHeight()));     // Catch: Throwable -> L10
    L7:
        B();     // Catch: Throwable -> L10
        int r3 = r2 + (getPaddingLeft() + getPaddingRight());     // Catch: Throwable -> L10
        int r4 = r1 + (getPaddingTop() + getPaddingBottom());     // Catch: Throwable -> L10
        setMeasuredDimension(View.resolveSizeAndState(r3, r6, 0), View.resolveSizeAndState(r4, r7, 0));     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L6:
        r1 = 0;
        r2 = 0;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable r2) {
        SavedState r3 = (SavedState) r2;
        super.onRestoreInstanceState(r3.getSuperState());
        u(r3.startValue, r3.endValue);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState r1 = new SavedState(super.onSaveInstanceState());
        r1.startValue = this.o;
        r1.endValue = this.n;
        return r1;
    }

    @Override // android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        A(r1, r2);
    }

    @Override // android.view.View
    public void onVisibilityAggregated(boolean r3) {
        super.onVisibilityAggregated(r3);
        if (r3 == this.F) goto L8;
        this.F = r3;
        Drawable r0 = this.s;
        if (r0 == null) goto L9;
        r0.setVisible(r3, false);
        return;
    L9:
        return;
    }

    public void p(boolean r1, int r2, int r3) {
    }

    @Override // android.view.View
    public void postInvalidate() {
        if (this.v == true) goto L6;
        super.postInvalidate();
        return;
    }

    public void q(int r1, float r2, float r3) {
    }

    protected void s(int r1, int r2) {
        u(r1, r2);
    }

    public void setInterpolator(Interpolator r1) {
        this.w = r1;
    }

    public synchronized void setMax(int r7) {
        monitor-enter(this);
        m.l("RangeProgressBar", "setMax(%d)", new Object[]{Integer.valueOf(r7)});     // Catch: Throwable -> L14
        if (r7 >= 0) goto L7;
        r7 = 0;
    L7:
        if (r7 == this.p) goto L12;
        this.p = r7;     // Catch: Throwable -> L14
        postInvalidate();     // Catch: Throwable -> L14
        if (this.n <= r7) goto L11;
        this.n = r7;     // Catch: Throwable -> L14
    L11:
        r(android.R.id.progress, this.o, this.n, false, false);     // Catch: Throwable -> L14
    L12:
        monitor-exit(this);
        return;
    L14:
        th = move-exception;
        throw th;
    }

    public void setMinMaxStepSize(int r4) {
        m.l("RangeProgressBar", "setMinMaxStepSize(%d)", new Object[]{Integer.valueOf(r4)});
        if (r4 > this.p) goto L9;
        if (r4 == 0) goto L6;
        this.h = -1;
        this.g = -1;
    L6:
        this.f = r4;
        return;
    L9:
        throw new IllegalArgumentException("value cannot be greater than max value");
    }

    public void setProgressBackgroundTintList(@Nullable ColorStateList r3) {
        if (this.t != null) goto L5;
        this.t = new a(null);
    L5:
        a r0 = this.t;
        r0.e = r3;
        r0.g = true;
        if (this.r == null) goto L9;
        g();
        return;
    }

    public void setProgressBackgroundTintMode(@Nullable PorterDuff.Mode r3) {
        if (this.t != null) goto L5;
        this.t = new a(null);
    L5:
        a r0 = this.t;
        r0.f = r3;
        r0.h = true;
        if (this.r == null) goto L9;
        g();
        return;
    }

    public void setProgressDrawable(Drawable r9) {
        Drawable r0 = this.r;
        if (r0 == r9) goto L17;
        if (r0 == null) goto L6;
        r0.setCallback(null);
        unscheduleDrawable(this.r);
    L6:
        this.r = r9;
        if (r9 == null) goto L15;
        r9.setCallback(this);
        androidx.core.graphics.drawable.a.m(r9, getLayoutDirection());
        if (r9.isStateful() == false) goto L11;
        r9.setState(getDrawableState());
    L11:
        int r1 = r9.getMinimumHeight();
        if (this.l >= r1) goto L14;
        this.l = r1;
        requestLayout();
    L14:
        h();
    L15:
        y(r9);
        postInvalidate();
        A(getWidth(), getHeight());
        B();
        i(android.R.id.progress, this.o, this.n, false, false, false);
        return;
    }

    public void setProgressDrawableTiled(Drawable r2) {
        if (r2 == null) goto L4;
        r2 = z(r2, false);
    L4:
        setProgressDrawable(r2);
    }

    public void setProgressOffset(int r4) {
        m.l("RangeProgressBar", "setProgressOffset(%d)", new Object[]{Integer.valueOf(r4)});
        this.m = r4;
    }

    public void setProgressTintList(@Nullable ColorStateList r3) {
        if (this.t != null) goto L5;
        this.t = new a(null);
    L5:
        a r0 = this.t;
        r0.a = r3;
        r0.c = true;
        if (this.r == null) goto L9;
        f();
        return;
    }

    public void setProgressTintMode(@Nullable PorterDuff.Mode r3) {
        if (this.t != null) goto L5;
        this.t = new a(null);
    L5:
        a r0 = this.t;
        r0.b = r3;
        r0.d = true;
        if (this.r == null) goto L9;
        f();
        return;
    }

    public void t(Context r1, @InterpolatorRes int r2) {
        setInterpolator(AnimationUtils.loadInterpolator(r1, r2));
    }

    public synchronized void u(int r7, int r8) {
        monitor-enter(this);
        m.l("RangeProgressBar", "setProgress(%d, %d)", new Object[]{Integer.valueOf(r7), Integer.valueOf(r8)});     // Catch: Throwable -> L6
        v(r7, r8, false, false);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    synchronized boolean v(int r9, int r10, boolean r11, boolean r12) {
        monitor-enter(this);
        m.l("RangeProgressBar", "setProgressInternal(%d, %d)", new Object[]{Integer.valueOf(r9), Integer.valueOf(r10)});     // Catch: Throwable -> L12
        int r3 = com.yy.weight.rangebar.b.b(r9, 0, com.yy.weight.rangebar.b.b(r10, 0, this.p));     // Catch: Throwable -> L12
        int r4 = com.yy.weight.rangebar.b.b(r10, r3, this.p);     // Catch: Throwable -> L12
        if (r3 == this.o) goto L6;
    L9:
        this.n = r4;     // Catch: Throwable -> L12
        this.o = r3;     // Catch: Throwable -> L12
        r(android.R.id.progress, r3, r4, r11, r12);     // Catch: Throwable -> L12
        monitor-exit(this);
        return true;
    L6:
        if (r4 != this.n) goto L9;
        monitor-exit(this);
        return false;
    L12:
        th = move-exception;
        throw th;
    }

    @Override // android.view.View
    protected boolean verifyDrawable(@NonNull Drawable r2) {
        if (r2 != this.r) goto L5;
    L8:
        return true;
    L5:
        if (super.verifyDrawable(r2) == true) goto L8;
        return false;
    }

    public void w(int r5, int r6) {
        m.l("RangeProgressBar", "setProgressStartEndBoundaries(%d, %d)", new Object[]{Integer.valueOf(r5), Integer.valueOf(r6)});
        if (r5 > r6) goto L15;
        if (r5 > this.p) goto L13;
        if (r5 != (-1)) goto L9;
        if (r6 != (-1)) goto L9;
    L10:
        this.g = r5;
        this.h = r6;
        return;
    L9:
        this.f = 0;
        goto L10
    L13:
        throw new IllegalArgumentException("startMax cannot be greater max value");
    L15:
        throw new IllegalArgumentException("startMax cannot be greater than endMin");
    }
}
