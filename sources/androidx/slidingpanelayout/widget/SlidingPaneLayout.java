package androidx.slidingpanelayout.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.j;
import androidx.customview.view.AbsSavedState;
import androidx.customview.widget.ViewDragHelper;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class SlidingPaneLayout extends ViewGroup {
    private int a;
    private int b;
    private Drawable c;
    private Drawable d;
    private final int f;
    private boolean g;
    View h;
    float i;
    private float j;
    int k;
    boolean l;
    private int m;
    private float n;
    private float o;
    private d p;
    final ViewDragHelper q;
    boolean r;
    private boolean s;
    private final Rect t;
    final ArrayList<b> u;

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        private static final int[] e = null;
        public float a;
        boolean b;
        boolean c;
        Paint d;

        static {
            e = new int[]{R.attr.layout_weight};
        }

        public LayoutParams() {
            super(-1, -1);
        }

        public LayoutParams(@NonNull Context r2, @Nullable AttributeSet r3) {
            super(r2, r3);
            TypedArray r4 = r2.obtainStyledAttributes(r3, e);
            this.a = r4.getFloat(0, 0.0f);
            r4.recycle();
        }

        public LayoutParams(@NonNull ViewGroup.LayoutParams r1) {
            super(r1);
        }

        public LayoutParams(@NonNull ViewGroup.MarginLayoutParams r1) {
            super(r1);
        }
    }

    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = null;
        boolean isOpen;

        static class a implements Parcelable.ClassLoaderCreator<SavedState> {
            a() {
            }

            public SavedState a(Parcel r3) {
                return new SavedState(r3, null);
            }

            public SavedState b(Parcel r2, ClassLoader r3) {
                return new SavedState(r2, null);
            }

            public SavedState[] c(int r1) {
                return new SavedState[r1];
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ Object createFromParcel(Parcel r1) {
                return a(r1);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public /* bridge */ /* synthetic */ SavedState createFromParcel(Parcel r1, ClassLoader r2) {
                return b(r1, r2);
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ Object[] newArray(int r1) {
                return c(r1);
            }
        }

        static {
            CREATOR = new a();
        }

        SavedState(Parcel r1, ClassLoader r2) {
            super(r1, r2);
            if (r1.readInt() == 0) goto L5;
            boolean r3 = true;
        L6:
            this.isOpen = r3;
            return;
        L5:
            r3 = false;
            goto L6
        }

        SavedState(Parcelable r1) {
            super(r1);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel r1, int r2) {
            super.writeToParcel(r1, r2);
            r1.writeInt(this.isOpen ? 1 : 0);
        }
    }

    class a extends androidx.core.view.a {
        private final Rect a;
        final /* synthetic */ SlidingPaneLayout b;

        a(SlidingPaneLayout r1) {
            this.b = r1;
            this.a = new Rect();
        }

        private void a(j r2, j r3) {
            Rect r0 = this.a;
            r3.m(r0);
            r2.Y(r0);
            r3.n(r0);
            r2.Z(r0);
            r2.H0(r3.O());
            r2.s0(r3.v());
            r2.d0(r3.p());
            r2.h0(r3.r());
            r2.j0(r3.G());
            r2.e0(r3.F());
            r2.l0(r3.H());
            r2.m0(r3.I());
            r2.W(r3.C());
            r2.A0(r3.M());
            r2.p0(r3.J());
            r2.a(r3.k());
            r2.r0(r3.t());
        }

        public boolean b(View r2) {
            return this.b.h(r2);
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityEvent(View r1, AccessibilityEvent r2) {
            super.onInitializeAccessibilityEvent(r1, r2);
            r2.setClassName(SlidingPaneLayout.class.getName());
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(View r4, j r5) {
            j r0 = j.R(r5);
            super.onInitializeAccessibilityNodeInfo(r4, r0);
            a(r5, r0);
            r0.T();
            r5.d0(SlidingPaneLayout.class.getName());
            r5.C0(r4);
            Object r6 = ViewCompat.N(r4);
            if ((r6 instanceof View) == false) goto L5;
            r5.u0((View) r6);
        L5:
            int r7 = this.b.getChildCount();
            int r1 = 0;
        L6:
            if (r1 >= r7) goto L13;
            View r2 = this.b.getChildAt(r1);
            if (b(r2) == true) goto L12;
            if (r2.getVisibility() != 0) goto L12;
            ViewCompat.J0(r2, 1);
            r5.c(r2);
        L12:
            r1 = r1 + 1;
            goto L6
        }

        @Override // androidx.core.view.a
        public boolean onRequestSendAccessibilityEvent(ViewGroup r2, View r3, AccessibilityEvent r4) {
            if (b(r3) == false) goto L5;
            return false;
        L5:
            return super.onRequestSendAccessibilityEvent(r2, r3, r4);
        }
    }

    private class b implements Runnable {
        final View a;
        final /* synthetic */ SlidingPaneLayout b;

        b(SlidingPaneLayout r1, View r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a.getParent() != this.b) goto L5;
            this.a.setLayerType(0, null);
            this.b.g(this.a);
        L5:
            this.b.u.remove(this);
        }
    }

    private class c extends ViewDragHelper.c {
        final /* synthetic */ SlidingPaneLayout a;

        c(SlidingPaneLayout r1) {
            this.a = r1;
        }

        @Override // androidx.customview.widget.ViewDragHelper.c
        public int clampViewPositionHorizontal(View r2, int r3, int r4) {
            LayoutParams r5 = (LayoutParams) this.a.h.getLayoutParams();
            if (this.a.i() == false) goto L5;
            int r6 = this.a.getWidth() - ((this.a.getPaddingRight() + ((ViewGroup.MarginLayoutParams) r5).rightMargin) + this.a.h.getWidth());
            int r7 = r6 - this.a.k;
            return Math.max(Math.min(r3, r6), r7);
        L5:
            int r8 = this.a.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) r5).leftMargin;
            int r9 = this.a.k + r8;
            return Math.min(Math.max(r3, r8), r9);
        }

        @Override // androidx.customview.widget.ViewDragHelper.c
        public int clampViewPositionVertical(View r1, int r2, int r3) {
            return r1.getTop();
        }

        @Override // androidx.customview.widget.ViewDragHelper.c
        public int getViewHorizontalDragRange(View r1) {
            return this.a.k;
        }

        @Override // androidx.customview.widget.ViewDragHelper.c
        public void onEdgeDragStarted(int r2, int r3) {
            SlidingPaneLayout r4 = this.a;
            r4.q.captureChildView(r4.h, r3);
        }

        @Override // androidx.customview.widget.ViewDragHelper.c
        public void onViewCaptured(View r1, int r2) {
            this.a.p();
        }

        @Override // androidx.customview.widget.ViewDragHelper.c
        public void onViewDragStateChanged(int r3) {
            if (this.a.q.getViewDragState() != 0) goto L10;
            SlidingPaneLayout r4 = this.a;
            if (r4.i != 0.0f) goto L7;
            r4.r(r4.h);
            SlidingPaneLayout r5 = this.a;
            r5.d(r5.h);
            SlidingPaneLayout r6 = this.a;
            boolean r0 = false;
        L8:
            r6.r = r0;
            return;
        L7:
            r4.e(r4.h);
            r6 = this.a;
            r0 = true;
            goto L8
        }

        @Override // androidx.customview.widget.ViewDragHelper.c
        public void onViewPositionChanged(View r1, int r2, int r3, int r4, int r5) {
            this.a.l(r2);
            this.a.invalidate();
        }

        @Override // androidx.customview.widget.ViewDragHelper.c
        public void onViewReleased(View r4, float r5, float r6) {
            LayoutParams r7 = (LayoutParams) r4.getLayoutParams();
            if (this.a.i() == false) goto L12;
            int r0 = this.a.getPaddingRight() + ((ViewGroup.MarginLayoutParams) r7).rightMargin;
            if (r5 >= 0.0f) goto L7;
        L10:
            r0 = r0 + this.a.k;
        L11:
            int r8 = this.a.h.getWidth();
            int r9 = (this.a.getWidth() - r0) - r8;
        L18:
            this.a.q.settleCapturedViewAt(r9, r4.getTop());
            this.a.invalidate();
            return;
        L7:
            if (r5 != 0.0f) goto L11;
            if (this.a.i <= 0.5f) goto L11;
        L12:
            int r1 = this.a.getPaddingLeft();
            r9 = ((ViewGroup.MarginLayoutParams) r7).leftMargin + r1;
            if (r5 > 0.0f) goto L17;
            if (r5 != 0.0f) goto L18;
            if (this.a.i <= 0.5f) goto L18;
        L17:
            r9 = r9 + this.a.k;
            goto L18
        }

        @Override // androidx.customview.widget.ViewDragHelper.c
        public boolean tryCaptureView(View r1, int r2) {
            if (this.a.l == false) goto L7;
            return false;
        L7:
            return ((LayoutParams) r1.getLayoutParams()).b;
        }
    }

    public interface d {
        void a(@NonNull View r1);

        void b(@NonNull View r1);

        void c(@NonNull View r1, float r2);
    }

    public SlidingPaneLayout(@NonNull Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, 0);
    }

    public SlidingPaneLayout(@NonNull Context r2, @Nullable AttributeSet r3, int r4) {
        super(r2, r3, r4);
        this.a = -858993460;
        this.s = true;
        this.t = new Rect();
        this.u = new ArrayList();
        float r5 = r2.getResources().getDisplayMetrics().density;
        this.f = (int) ((32.0f * r5) + 0.5f);
        setWillNotDraw(false);
        ViewCompat.x0(this, new a(this));
        ViewCompat.J0(this, 1);
        ViewDragHelper r6 = ViewDragHelper.create(this, 0.5f, new c(this));
        this.q = r6;
        r6.setMinVelocity(r5 * 400.0f);
    }

    private boolean b(View r2, int r3) {
        if (this.s == false) goto L5;
    L8:
        this.r = false;
        return true;
    L5:
        if (q(0.0f, r3) == true) goto L8;
        return false;
    }

    private void c(View r4, float r5, int r6) {
        LayoutParams r0 = (LayoutParams) r4.getLayoutParams();
        if (r5 <= 0.0f) goto L13;
        if (r6 == 0) goto L13;
        int r7 = (((int) ((((-16777216) & r6) >>> 24) * r5)) << 24) | (r6 & 16777215);
        if (r0.d != null) goto L8;
        r0.d = new Paint();
    L8:
        r0.d.setColorFilter(new PorterDuffColorFilter(r7, PorterDuff.Mode.SRC_OVER));
        if (r4.getLayerType() == 2) goto L11;
        r4.setLayerType(2, r0.d);
    L11:
        g(r4);
        return;
    L13:
        if (r4.getLayerType() == 0) goto L20;
        Paint r8 = r0.d;
        if (r8 == null) goto L17;
        r8.setColorFilter(null);
    L17:
        b r9 = new b(this, r4);
        this.u.add(r9);
        ViewCompat.p0(this, r9);
        return;
    }

    private boolean n(View r1, int r2) {
        if (this.s == false) goto L5;
    L9:
        this.r = true;
        return true;
    L5:
        if (q(1.0f, r2) == true) goto L9;
        return false;
    }

    private void o(float r10) {
        boolean r0 = i();
        LayoutParams r1 = (LayoutParams) this.h.getLayoutParams();
        int r3 = 0;
        if (r1.c == false) goto L9;
        if (r0 == false) goto L6;
        int r2 = ((ViewGroup.MarginLayoutParams) r1).rightMargin;
    L7:
        if (r2 > 0) goto L9;
        boolean r4 = true;
    L10:
        int r5 = getChildCount();
    L11:
        if (r3 >= r5) goto L26;
        View r6 = getChildAt(r3);
        if (r6 == this.h) goto L25;
        float r7 = 1.0f - this.j;
        int r8 = this.m;
        this.j = r10;
        int r9 = ((int) (r7 * r8)) - ((int) ((1.0f - r10) * r8));
        if (r0 == false) goto L18;
        r9 = -r9;
    L18:
        r6.offsetLeftAndRight(r9);
        if (r4 == false) goto L25;
        float r11 = this.j;
        if (r0 == false) goto L23;
        float r12 = r11 - 1.0f;
    L24:
        c(r6, r12, this.b);
        goto L25
    L23:
        r12 = 1.0f - r11;
    L25:
        r3 = r3 + 1;
        goto L11
    L26:
        return;
    L6:
        r2 = ((ViewGroup.MarginLayoutParams) r1).leftMargin;
    L9:
        r4 = false;
        goto L10
    }

    private static boolean s(View r0) {
        if (r0.isOpaque() == false) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean a() {
        return b(this.h, 0);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams r2) {
        if ((r2 instanceof LayoutParams) == true) goto L5;
    L7:
        return false;
    L5:
        if (super.checkLayoutParams(r2) == false) goto L7;
        return true;
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.q.continueSettling(true) == true) goto L5;
        return;
    L5:
        if (this.g == true) goto L8;
        this.q.abort();
        return;
    L8:
        ViewCompat.o0(this);
    }

    void d(View r2) {
        d r0 = this.p;
        if (r0 == null) goto L5;
        r0.b(r2);
    L5:
        sendAccessibilityEvent(32);
    }

    @Override // android.view.View
    public void draw(Canvas r8) {
        super.draw(r8);
        if (i() == false) goto L5;
        Drawable r0 = this.d;
    L7:
        if (getChildCount() <= 1) goto L9;
        View r1 = getChildAt(1);
    L10:
        if (r1 == null) goto L19;
        if (r0 == null) goto L20;
        int r2 = r1.getTop();
        int r3 = r1.getBottom();
        int r4 = r0.getIntrinsicWidth();
        if (i() == false) goto L16;
        int r5 = r1.getRight();
        int r6 = r4 + r5;
    L17:
        r0.setBounds(r5, r2, r6, r3);
        r0.draw(r8);
        return;
    L16:
        int r7 = r1.getLeft();
        int r9 = r7 - r4;
        r6 = r7;
        r5 = r9;
        goto L17
    L20:
        return;
    L19:
        return;
    L9:
        r1 = null;
        goto L10
    L5:
        r0 = this.c;
        goto L7
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas r5, View r6, long r7) {
        LayoutParams r0 = (LayoutParams) r6.getLayoutParams();
        int r1 = r5.save();
        if (this.g == true) goto L5;
    L13:
        boolean r8 = super.drawChild(r5, r6, r7);
        r5.restoreToCount(r1);
        return r8;
    L5:
        if (r0.b == true) goto L13;
        if (this.h == null) goto L13;
        r5.getClipBounds(this.t);
        if (i() == false) goto L11;
        Rect r2 = this.t;
        r2.left = Math.max(r2.left, this.h.getRight());
    L12:
        r5.clipRect(this.t);
        goto L13
    L11:
        Rect r3 = this.t;
        r3.right = Math.min(r3.right, this.h.getLeft());
        goto L12
    }

    void e(View r2) {
        d r0 = this.p;
        if (r0 == null) goto L5;
        r0.a(r2);
    L5:
        sendAccessibilityEvent(32);
    }

    void f(View r3) {
        d r0 = this.p;
        if (r0 == null) goto L6;
        r0.c(r3, this.i);
        return;
    }

    void g(View r2) {
        ViewCompat.L0(r2, ((LayoutParams) r2.getLayoutParams()).d);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet r3) {
        return new LayoutParams(getContext(), r3);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams r2) {
        if ((r2 instanceof ViewGroup.MarginLayoutParams) == false) goto L6;
        return new LayoutParams((ViewGroup.MarginLayoutParams) r2);
    L6:
        return new LayoutParams(r2);
    }

    @ColorInt
    public int getCoveredFadeColor() {
        return this.b;
    }

    @Px
    public int getParallaxDistance() {
        return this.m;
    }

    @ColorInt
    public int getSliderFadeColor() {
        return this.a;
    }

    boolean h(View r3) {
        if (r3 != null) goto L5;
        return false;
    L5:
        LayoutParams r4 = (LayoutParams) r3.getLayoutParams();
        if (this.g == true) goto L8;
        return false;
    L8:
        if (r4.c == true) goto L10;
        return false;
    L10:
        if (this.i <= 0.0f) goto L15;
        return true;
    L15:
        return false;
    }

    boolean i() {
        if (ViewCompat.G(this) == 1) goto L7;
        return false;
    L7:
        return true;
    }

    public boolean j() {
        if (this.g == true) goto L5;
    L8:
        return true;
    L5:
        if (this.i == 1.0f) goto L8;
        return false;
    }

    public boolean k() {
        return this.g;
    }

    void l(int r5) {
        if (this.h != null) goto L6;
        this.i = 0.0f;
        return;
    L6:
        boolean r0 = i();
        LayoutParams r1 = (LayoutParams) this.h.getLayoutParams();
        int r2 = this.h.getWidth();
        if (r0 == false) goto L9;
        r5 = (getWidth() - r5) - r2;
    L9:
        if (r0 == false) goto L11;
        int r3 = getPaddingRight();
    L12:
        if (r0 == false) goto L14;
        int r4 = ((ViewGroup.MarginLayoutParams) r1).rightMargin;
    L15:
        float r6 = (r5 - (r3 + r4)) / this.k;
        this.i = r6;
        if (this.m == 0) goto L19;
        o(r6);
    L19:
        if (r1.c == false) goto L21;
        c(this.h, this.i, this.a);
    L21:
        f(this.h);
        return;
    L14:
        r4 = ((ViewGroup.MarginLayoutParams) r1).leftMargin;
        goto L15
    L11:
        r3 = getPaddingLeft();
        goto L12
    }

    public boolean m() {
        return n(this.h, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.s = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.s = true;
        int r0 = this.u.size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        this.u.get(r1).run();
        r1 = r1 + 1;
        goto L3
    L5:
        this.u.clear();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent r7) {
        int r0 = r7.getActionMasked();
        if (this.g == true) goto L11;
        if (r0 != 0) goto L11;
        if (getChildCount() <= 1) goto L11;
        View r1 = getChildAt(1);
        if (r1 == null) goto L11;
        this.r = !this.q.isViewUnder(r1, (int) r7.getX(), (int) r7.getY());
    L11:
        if (this.g == true) goto L13;
    L44:
        this.q.cancel();
        return super.onInterceptTouchEvent(r7);
    L13:
        if (this.l == false) goto L17;
        if (r0 != 0) goto L44;
    L17:
        if (r0 == 3) goto L42;
        if (r0 == 1) goto L42;
        if (r0 != 0) goto L22;
        this.l = false;
        float r2 = r7.getX();
        float r3 = r7.getY();
        this.n = r2;
        this.o = r3;
        if (this.q.isViewUnder(this.h, (int) r2, (int) r3) == true) goto L33;
    L35:
        boolean r4 = false;
    L37:
        if (this.q.shouldInterceptTouchEvent(r7) == true) goto L46;
        if (r4 == true) goto L47;
        return false;
    L47:
        return true;
    L46:
        return true;
    L33:
        if (h(this.h) == false) goto L35;
        r4 = true;
        goto L37
    L22:
        if (r0 != 2) goto L35;
        float r5 = r7.getX();
        float r6 = r7.getY();
        float r8 = Math.abs(r5 - this.n);
        float r9 = Math.abs(r6 - this.o);
        if (r8 <= this.q.getTouchSlop()) goto L35;
        if (r9 <= r8) goto L35;
        this.q.cancel();
        this.l = true;
        return false;
    L42:
        this.q.cancel();
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r19, int r20, int r21, int r22, int r23) {
        boolean r1 = i();
        ViewDragHelper r3 = this.q;
        if (r1 == false) goto L5;
        r3.setEdgeTrackingEnabled(2);
    L6:
        int r4 = r22 - r20;
        if (r1 == false) goto L9;
        int r5 = getPaddingRight();
    L10:
        if (r1 == false) goto L12;
        int r6 = getPaddingLeft();
    L13:
        int r7 = getPaddingTop();
        int r8 = getChildCount();
        if (this.s == true) goto L16;
    L22:
        int r11 = r5;
        int r12 = 0;
    L23:
        if (r12 >= r8) goto L50;
        View r13 = getChildAt(r12);
        if (r13.getVisibility() == 8) goto L48;
        LayoutParams r14 = (LayoutParams) r13.getLayoutParams();
        int r15 = r13.getMeasuredWidth();
        if (r14.b == false) goto L39;
        int r9 = r4 - r6;
        int r10 = (Math.min(r5, r9 - this.f) - r11) - (((ViewGroup.MarginLayoutParams) r14).leftMargin + ((ViewGroup.MarginLayoutParams) r14).rightMargin);
        this.k = r10;
        if (r1 == false) goto L32;
        int r2 = ((ViewGroup.MarginLayoutParams) r14).rightMargin;
    L34:
        if ((((r11 + r2) + r10) + (r15 / 2)) <= r9) goto L36;
        boolean r16 = true;
    L37:
        r14.c = r16;
        int r17 = (int) (r10 * this.i);
        r11 = r11 + (r2 + r17);
        this.i = r17 / r10;
        int r18 = 0;
    L44:
        if (r1 == false) goto L46;
        int r24 = (r4 - r11) + r18;
        int r25 = r24 - r15;
    L47:
        r13.layout(r25, r7, r24, r13.getMeasuredHeight() + r7);
        r5 = r5 + r13.getWidth();
        goto L48
    L46:
        r25 = r11 - r18;
        r24 = r25 + r15;
        goto L47
    L36:
        r16 = false;
        goto L37
    L32:
        r2 = ((ViewGroup.MarginLayoutParams) r14).leftMargin;
        goto L34
    L39:
        if (this.g == false) goto L43;
        int r26 = this.m;
        if (r26 == 0) goto L43;
        r18 = (int) ((1.0f - this.i) * r26);
        r11 = r5;
    L43:
        r11 = r5;
        r18 = 0;
    L48:
        r12 = r12 + 1;
        goto L23
    L50:
        if (this.s == true) goto L52;
    L63:
        this.s = false;
        return;
    L52:
        if (this.g == true) goto L54;
        int r27 = 0;
    L60:
        if (r27 >= r8) goto L62;
        c(getChildAt(r27), 0.0f, this.a);
        r27 = r27 + 1;
    L62:
        r(this.h);
        goto L63
    L54:
        if (this.m == 0) goto L57;
        o(this.i);
    L57:
        if (((LayoutParams) this.h.getLayoutParams()).c == false) goto L62;
        c(this.h, this.i, this.a);
        goto L62
    L16:
        if (this.g == true) goto L18;
    L20:
        float r28 = 0.0f;
    L21:
        this.i = r28;
        goto L22
    L18:
        if (this.r == false) goto L20;
        r28 = 1.0f;
        goto L21
    L12:
        r6 = getPaddingRight();
        goto L13
    L9:
        r5 = getPaddingLeft();
        goto L10
    L5:
        r3.setEdgeTrackingEnabled(1);
        goto L6
    }

    @Override // android.view.View
    protected void onMeasure(int r21, int r22) {
        int r1 = View.MeasureSpec.getMode(r21);
        int r2 = View.MeasureSpec.getSize(r21);
        int r3 = View.MeasureSpec.getMode(r22);
        int r4 = View.MeasureSpec.getSize(r22);
        if (r1 != 1073741824) goto L5;
        if (r3 == 0) goto L14;
    L19:
        boolean r5 = false;
        if (r3 == Integer.MIN_VALUE) goto L24;
        if (r3 == 1073741824) goto L23;
        int r6 = 0;
        int r7 = 0;
    L25:
        int r8 = (r2 - getPaddingLeft()) - getPaddingRight();
        int r9 = getChildCount();
        if (r9 <= 2) goto L28;
        Log.e("SlidingPaneLayout", "onMeasure: More than two child views are not supported.");
    L28:
        this.h = null;
        int r14 = r8;
        int r11 = 0;
        boolean r12 = false;
        float r13 = 0.0f;
    L29:
        int r15 = 8;
        if (r11 >= r9) goto L67;
        View r10 = getChildAt(r11);
        LayoutParams r16 = (LayoutParams) r10.getLayoutParams();
        if (r10.getVisibility() != 8) goto L34;
        r16.c = r5;
    L66:
        r11 = r11 + 1;
        r5 = false;
        goto L29
    L34:
        float r17 = r16.a;
        if (r17 <= 0.0f) goto L39;
        r13 = r13 + r17;
        if (((ViewGroup.MarginLayoutParams) r16).width == 0) goto L66;
    L39:
        int r18 = ((ViewGroup.MarginLayoutParams) r16).leftMargin + ((ViewGroup.MarginLayoutParams) r16).rightMargin;
        int r19 = ((ViewGroup.MarginLayoutParams) r16).width;
        if (r19 != (-2)) goto L42;
        int r110 = View.MeasureSpec.makeMeasureSpec(r8 - r18, Integer.MIN_VALUE);
        float r23 = r13;
        int r111 = Integer.MIN_VALUE;
    L46:
        int r112 = ((ViewGroup.MarginLayoutParams) r16).height;
        if (r112 != (-2)) goto L50;
        int r20 = View.MeasureSpec.makeMeasureSpec(r7, r111);
    L54:
        r10.measure(r110, r20);
        int r24 = r10.getMeasuredWidth();
        int r113 = r10.getMeasuredHeight();
        if (r3 != r111) goto L58;
        if (r113 <= r6) goto L58;
        r6 = Math.min(r113, r7);
    L58:
        r14 = r14 - r24;
        if (r14 >= 0) goto L61;
        boolean r25 = true;
    L62:
        r16.b = r25;
        r12 = r12 | r25;
        if (r25 == false) goto L65;
        this.h = r10;
    L65:
        r13 = r23;
        goto L66
    L61:
        r25 = false;
        goto L62
    L50:
        if (r112 != (-1)) goto L52;
        int r114 = View.MeasureSpec.makeMeasureSpec(r7, 1073741824);
    L53:
        r20 = r114;
        goto L54
    L52:
        r114 = View.MeasureSpec.makeMeasureSpec(r112, 1073741824);
        goto L53
    L42:
        r23 = r13;
        r111 = Integer.MIN_VALUE;
        if (r19 != (-1)) goto L45;
        r110 = View.MeasureSpec.makeMeasureSpec(r8 - r18, 1073741824);
        goto L46
    L45:
        r110 = View.MeasureSpec.makeMeasureSpec(r19, 1073741824);
        goto L46
    L67:
        if (r12 == false) goto L69;
    L70:
        int r26 = r8 - this.f;
        int r27 = 0;
    L71:
        if (r27 >= r9) goto L126;
        View r28 = getChildAt(r27);
        if (r28.getVisibility() != r15) goto L76;
    L74:
        int r115 = r26;
    L125:
        r27 = r27 + 1;
        r26 = r115;
        r15 = 8;
        goto L71
    L76:
        LayoutParams r29 = (LayoutParams) r28.getLayoutParams();
        if (r28.getVisibility() == r15) goto L74;
        if (((ViewGroup.MarginLayoutParams) r29).width == 0) goto L82;
    L84:
        boolean r116 = false;
    L85:
        if (r116 == false) goto L87;
        int r117 = 0;
    L88:
        if (r12 == false) goto L108;
        if (r28 == this.h) goto L108;
        if (((ViewGroup.MarginLayoutParams) r29).width >= 0) goto L74;
        if (r117 <= r26) goto L95;
    L96:
        if (r116 == false) goto L104;
        int r30 = ((ViewGroup.MarginLayoutParams) r29).height;
        if (r30 != (-2)) goto L101;
        int r31 = View.MeasureSpec.makeMeasureSpec(r7, Integer.MIN_VALUE);
        int r118 = 1073741824;
    L106:
        r28.measure(View.MeasureSpec.makeMeasureSpec(r26, r118), r31);
        goto L74
    L101:
        if (r30 != (-1)) goto L103;
        r118 = 1073741824;
        r31 = View.MeasureSpec.makeMeasureSpec(r7, 1073741824);
        goto L106
    L103:
        r118 = 1073741824;
    L105:
        r31 = View.MeasureSpec.makeMeasureSpec(r30, r118);
        goto L106
    L104:
        r118 = 1073741824;
        r30 = r28.getMeasuredHeight();
        goto L105
    L95:
        if (r29.a <= 0.0f) goto L74;
    L108:
        if (r29.a <= 0.0f) goto L74;
        if (((ViewGroup.MarginLayoutParams) r29).width != 0) goto L118;
        int r119 = ((ViewGroup.MarginLayoutParams) r29).height;
        if (r119 != (-2)) goto L115;
        int r120 = View.MeasureSpec.makeMeasureSpec(r7, Integer.MIN_VALUE);
    L120:
        if (r12 == false) goto L124;
        int r32 = r8 - (((ViewGroup.MarginLayoutParams) r29).leftMargin + ((ViewGroup.MarginLayoutParams) r29).rightMargin);
        r115 = r26;
        int r33 = View.MeasureSpec.makeMeasureSpec(r32, 1073741824);
        if (r117 == r32) goto L125;
        r28.measure(r33, r120);
        goto L125
    L124:
        r115 = r26;
        r28.measure(View.MeasureSpec.makeMeasureSpec(r117 + ((int) ((r29.a * Math.max(0, r14)) / r13)), 1073741824), r120);
        goto L125
    L115:
        if (r119 != (-1)) goto L117;
        r120 = View.MeasureSpec.makeMeasureSpec(r7, 1073741824);
        goto L120
    L117:
        int r121 = 1073741824;
    L119:
        r120 = View.MeasureSpec.makeMeasureSpec(r119, r121);
        goto L120
    L118:
        r121 = 1073741824;
        r119 = r28.getMeasuredHeight();
        goto L119
    L87:
        r117 = r28.getMeasuredWidth();
        goto L88
    L82:
        if (r29.a <= 0.0f) goto L84;
        r116 = true;
    L126:
        setMeasuredDimension(r2, (r6 + getPaddingTop()) + getPaddingBottom());
        this.g = r12;
        if (this.q.getViewDragState() == 0) goto L138;
        if (r12 == true) goto L139;
        this.q.abort();
        return;
    L139:
        return;
    L138:
        return;
    L69:
        if (r13 <= 0.0f) goto L126;
    L23:
        r6 = (r4 - getPaddingTop()) - getPaddingBottom();
        r7 = r6;
        goto L25
    L24:
        r7 = (r4 - getPaddingTop()) - getPaddingBottom();
        r6 = 0;
        goto L25
    L14:
        if (isInEditMode() == false) goto L18;
        if (r3 != 0) goto L19;
        r3 = Integer.MIN_VALUE;
        r4 = 300;
        goto L19
    L18:
        throw new IllegalStateException("Height must not be UNSPECIFIED");
    L5:
        if (isInEditMode() == false) goto L11;
        if (r1 == Integer.MIN_VALUE) goto L19;
        if (r1 != 0) goto L19;
        r2 = 300;
        goto L19
    L11:
        throw new IllegalStateException("Width must have an exact value or MATCH_PARENT");
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable r2) {
        if ((r2 instanceof SavedState) == true) goto L6;
        super.onRestoreInstanceState(r2);
        return;
    L6:
        SavedState r3 = (SavedState) r2;
        super.onRestoreInstanceState(r3.getSuperState());
        if (r3.isOpen == false) goto L9;
        m();
    L10:
        this.r = r3.isOpen;
        return;
    L9:
        a();
        goto L10
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState r1 = new SavedState(super.onSaveInstanceState());
        if (k() == false) goto L5;
        boolean r0 = j();
    L6:
        r1.isOpen = r0;
        return r1;
    L5:
        r0 = this.r;
        goto L6
    }

    @Override // android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r1, r2, r3, r4);
        if (r1 == r3) goto L6;
        this.s = true;
        return;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent r6) {
        if (this.g == false) goto L5;
        this.q.processTouchEvent(r6);
        int r0 = r6.getActionMasked();
        if (r0 == 0) goto L17;
        if (r0 == 1) goto L11;
    L18:
        return true;
    L11:
        if (h(this.h) == false) goto L18;
        float r1 = r6.getX();
        float r7 = r6.getY();
        float r2 = r1 - this.n;
        float r3 = r7 - this.o;
        int r4 = this.q.getTouchSlop();
        if (((r2 * r2) + (r3 * r3)) >= (r4 * r4)) goto L18;
        if (this.q.isViewUnder(this.h, (int) r1, (int) r7) == false) goto L18;
        b(this.h, 0);
        goto L18
    L17:
        float r5 = r6.getX();
        float r8 = r6.getY();
        this.n = r5;
        this.o = r8;
        goto L18
    L5:
        return super.onTouchEvent(r6);
    }

    void p() {
        int r0 = getChildCount();
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L8;
        View r3 = getChildAt(r2);
        if (r3.getVisibility() != 4) goto L7;
        r3.setVisibility(0);
    L7:
        r2 = r2 + 1;
        goto L3
    }

    boolean q(float r5, int r6) {
        if (this.g == true) goto L5;
        return false;
    L5:
        boolean r7 = i();
        LayoutParams r1 = (LayoutParams) this.h.getLayoutParams();
        if (r7 == false) goto L8;
        int r8 = getPaddingRight() + ((ViewGroup.MarginLayoutParams) r1).rightMargin;
        int r9 = (int) (getWidth() - ((r8 + (r5 * this.k)) + this.h.getWidth()));
    L9:
        ViewDragHelper r10 = this.q;
        View r2 = this.h;
        if (r10.smoothSlideViewTo(r2, r9, r2.getTop()) == false) goto L13;
        p();
        ViewCompat.o0(this);
        return true;
    L13:
        return false;
    L8:
        r9 = (int) ((getPaddingLeft() + ((ViewGroup.MarginLayoutParams) r1).leftMargin) + (r5 * this.k));
        goto L9
    }

    void r(View r18) {
        View r0 = r18;
        boolean r1 = i();
        if (r1 == false) goto L5;
        int r2 = getWidth() - getPaddingRight();
    L6:
        if (r1 == false) goto L8;
        int r3 = getPaddingLeft();
    L9:
        int r4 = getPaddingTop();
        int r5 = getHeight() - getPaddingBottom();
        if (r0 != null) goto L12;
    L14:
        int r7 = 0;
        int r8 = 0;
        int r9 = 0;
        int r10 = 0;
    L15:
        int r11 = getChildCount();
        int r12 = 0;
    L17:
        if (r12 >= r11) goto L40;
        View r14 = getChildAt(r12);
        if (r14 == r0) goto L45;
        if (r14.getVisibility() == 8) goto L39;
        if (r1 == false) goto L26;
        int r6 = r3;
    L27:
        int r13 = Math.max(r6, r14.getLeft());
        int r15 = Math.max(r4, r14.getTop());
        if (r1 == false) goto L30;
        int r16 = r2;
    L31:
        int r17 = Math.min(r16, r14.getRight());
        int r19 = Math.min(r5, r14.getBottom());
        if (r13 < r7) goto L37;
        if (r15 < r9) goto L37;
        if (r17 > r8) goto L37;
        if (r19 > r10) goto L37;
        int r20 = 4;
    L38:
        r14.setVisibility(r20);
    L37:
        r20 = 0;
        goto L38
    L30:
        r16 = r3;
        goto L31
    L26:
        r6 = r2;
    L39:
        r12 = r12 + 1;
        r0 = r18;
        r1 = r1;
        goto L17
    L45:
        return;
    L40:
        return;
    L12:
        if (s(r18) == false) goto L14;
        r7 = r18.getLeft();
        r8 = r18.getRight();
        r9 = r18.getTop();
        r10 = r18.getBottom();
        goto L15
    L8:
        r3 = getWidth() - getPaddingRight();
        goto L9
    L5:
        r2 = getPaddingLeft();
        goto L6
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View r1, View r2) {
        super.requestChildFocus(r1, r2);
        if (isInTouchMode() == false) goto L5;
        return;
    L5:
        if (this.g == false) goto L7;
        return;
    L7:
        if (r1 != this.h) goto L9;
        boolean r3 = true;
    L10:
        this.r = r3;
        return;
    L9:
        r3 = false;
        goto L10
    }

    public void setCoveredFadeColor(@ColorInt int r1) {
        this.b = r1;
    }

    public void setPanelSlideListener(@Nullable d r1) {
        this.p = r1;
    }

    public void setParallaxDistance(@Px int r1) {
        this.m = r1;
        requestLayout();
    }

    @Deprecated
    public void setShadowDrawable(Drawable r1) {
        setShadowDrawableLeft(r1);
    }

    public void setShadowDrawableLeft(@Nullable Drawable r1) {
        this.c = r1;
    }

    public void setShadowDrawableRight(@Nullable Drawable r1) {
        this.d = r1;
    }

    @Deprecated
    public void setShadowResource(@DrawableRes int r2) {
        setShadowDrawable(getResources().getDrawable(r2));
    }

    public void setShadowResourceLeft(int r2) {
        setShadowDrawableLeft(ContextCompat.getDrawable(getContext(), r2));
    }

    public void setShadowResourceRight(int r2) {
        setShadowDrawableRight(ContextCompat.getDrawable(getContext(), r2));
    }

    public void setSliderFadeColor(@ColorInt int r1) {
        this.a = r1;
    }
}
