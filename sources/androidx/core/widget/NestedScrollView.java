package androidx.core.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import android.widget.ScrollView;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.ViewCompat;
import androidx.core.view.c1;
import androidx.core.view.n0;
import androidx.core.view.o0;
import androidx.core.view.p0;
import androidx.core.view.r0;
import androidx.core.view.t0;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class NestedScrollView extends FrameLayout implements r0, o0, c1 {
    private static final float C = 0.0f;
    private static final a D = null;
    private static final int[] E = null;
    private float A;
    private c B;
    private final float a;
    private long b;
    private final Rect c;
    private OverScroller d;

    @NonNull
    @RestrictTo
    @VisibleForTesting
    public EdgeEffect f;

    @NonNull
    @RestrictTo
    @VisibleForTesting
    public EdgeEffect g;
    private int h;
    private boolean i;
    private boolean j;
    private View k;
    private boolean l;
    private VelocityTracker m;
    private boolean n;
    private boolean o;
    private int p;
    private int q;
    private int r;
    private int s;
    private final int[] t;
    private final int[] u;
    private int v;
    private int w;
    private SavedState x;
    private final t0 y;
    private final p0 z;

    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = null;
        public int scrollPosition;

        class a implements Parcelable.Creator<SavedState> {
            a() {
            }

            public SavedState a(Parcel r2) {
                return new SavedState(r2);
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

        SavedState(Parcel r1) {
            super(r1);
            this.scrollPosition = r1.readInt();
        }

        SavedState(Parcelable r1) {
            super(r1);
        }

        @NonNull
        public String toString() {
            return "HorizontalScrollView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " scrollPosition=" + this.scrollPosition + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel r1, int r2) {
            super.writeToParcel(r1, r2);
            r1.writeInt(this.scrollPosition);
        }
    }

    static class a extends androidx.core.view.a {
        a() {
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityEvent(View r2, AccessibilityEvent r3) {
            super.onInitializeAccessibilityEvent(r2, r3);
            NestedScrollView r4 = (NestedScrollView) r2;
            r3.setClassName(ScrollView.class.getName());
            if (r4.getScrollRange() <= 0) goto L5;
            boolean r0 = true;
        L6:
            r3.setScrollable(r0);
            r3.setScrollX(r4.getScrollX());
            r3.setScrollY(r4.getScrollY());
            androidx.core.view.accessibility.l.d(r3, r4.getScrollX());
            androidx.core.view.accessibility.l.e(r3, r4.getScrollRange());
            return;
        L5:
            r0 = false;
            goto L6
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(View r3, androidx.core.view.accessibility.j r4) {
            super.onInitializeAccessibilityNodeInfo(r3, r4);
            NestedScrollView r5 = (NestedScrollView) r3;
            r4.d0(ScrollView.class.getName());
            if (r5.isEnabled() == false) goto L13;
            int r0 = r5.getScrollRange();
            if (r0 <= 0) goto L14;
            r4.z0(true);
            if (r5.getScrollY() <= 0) goto L10;
            r4.b(androidx.core.view.accessibility.j.a.r);
            r4.b(androidx.core.view.accessibility.j.a.C);
        L10:
            if (r5.getScrollY() >= r0) goto L15;
            r4.b(androidx.core.view.accessibility.j.a.q);
            r4.b(androidx.core.view.accessibility.j.a.E);
            return;
        L15:
            return;
        L14:
            return;
        }

        @Override // androidx.core.view.a
        public boolean performAccessibilityAction(View r5, int r6, Bundle r7) {
            if (super.performAccessibilityAction(r5, r6, r7) == false) goto L5;
            return true;
        L5:
            NestedScrollView r8 = (NestedScrollView) r5;
            if (r8.isEnabled() == true) goto L8;
            return false;
        L8:
            int r9 = r8.getHeight();
            Rect r2 = new Rect();
            if (r8.getMatrix().isIdentity() == false) goto L14;
            if (r8.getGlobalVisibleRect(r2) == false) goto L14;
            r9 = r2.height();
        L14:
            if (r6 != 4096) goto L16;
        L27:
            int r10 = (r9 - r8.getPaddingBottom()) - r8.getPaddingTop();
            int r11 = Math.min(r8.getScrollY() + r10, r8.getScrollRange());
            if (r11 == r8.getScrollY()) goto L31;
            r8.N(0, r11, true);
            return true;
        L31:
            return false;
        L16:
            if (r6 != 8192) goto L18;
        L22:
            int r12 = (r9 - r8.getPaddingBottom()) - r8.getPaddingTop();
            int r13 = Math.max(r8.getScrollY() - r12, 0);
            if (r13 == r8.getScrollY()) goto L26;
            r8.N(0, r13, true);
            return true;
        L26:
            return false;
        L18:
            if (r6 == 16908344) goto L22;
            if (r6 == 16908346) goto L27;
            return false;
        }
    }

    @RequiresApi
    static class b {
        @DoNotInline
        static boolean a(ViewGroup r0) {
            return r0.getClipToPadding();
        }
    }

    public interface c {
        void a(@NonNull NestedScrollView r1, int r2, int r3, int r4, int r5);
    }

    static {
        C = (float) (Math.log(0.78d) / Math.log(0.9d));
        D = new a();
        E = new int[]{R.attr.fillViewport};
    }

    public NestedScrollView(@NonNull Context r2) {
        this(r2, null);
    }

    public NestedScrollView(@NonNull Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, com.live.party.R.attr.nestedScrollViewStyle);
    }

    public NestedScrollView(@NonNull Context r5, @Nullable AttributeSet r6, int r7) {
        super(r5, r6, r7);
        this.c = new Rect();
        this.i = true;
        this.j = false;
        this.k = null;
        this.l = false;
        this.o = true;
        this.s = -1;
        this.t = new int[2];
        this.u = new int[2];
        this.f = h.a(r5, r6);
        this.g = h.a(r5, r6);
        this.a = ((r5.getResources().getDisplayMetrics().density * 160.0f) * 386.0878f) * 0.84f;
        u();
        TypedArray r8 = r5.obtainStyledAttributes(r6, E, r7, 0);
        setFillViewport(r8.getBoolean(0, false));
        r8.recycle();
        this.y = new t0(this);
        this.z = new p0(this);
        setNestedScrollingEnabled(true);
        ViewCompat.x0(this, D);
    }

    private void A(MotionEvent r4) {
        int r0 = r4.getActionIndex();
        if (r4.getPointerId(r0) != this.s) goto L11;
        if (r0 != 0) goto L6;
        int r1 = 1;
    L7:
        this.h = (int) r4.getY(r1);
        this.s = r4.getPointerId(r1);
        VelocityTracker r5 = this.m;
        if (r5 == null) goto L12;
        r5.clear();
        return;
    L12:
        return;
    L6:
        r1 = 0;
        goto L7
    }

    private void D() {
        VelocityTracker r0 = this.m;
        if (r0 == null) goto L6;
        r0.recycle();
        this.m = null;
        return;
    }

    private int E(int r4, float r5) {
        float r6 = r5 / getWidth();
        float r7 = r4 / getHeight();
        float r1 = 0.0f;
        if (h.d(this.f) == 0.0f) goto L10;
        float r8 = -h.i(this.f, -r7, r6);
        if (h.d(this.f) != 0.0f) goto L8;
        EdgeEffect r9 = this.f;
    L7:
        r9.onRelease();
    L8:
        r1 = r8;
    L14:
        int r10 = Math.round(r1 * getHeight());
        if (r10 == 0) goto L17;
        invalidate();
    L17:
        return r10;
    L10:
        if (h.d(this.g) == 0.0f) goto L14;
        r8 = h.i(this.g, r7, 1.0f - r6);
        if (h.d(this.g) != 0.0f) goto L8;
        r9 = this.g;
        goto L7
    }

    private void F(boolean r2) {
        if (r2 == false) goto L5;
        O(2, 1);
    L6:
        this.w = getScrollY();
        ViewCompat.o0(this);
        return;
    L5:
        Q(1);
        goto L6
    }

    private boolean G(int r7, int r8, int r9) {
        int r0 = getHeight();
        int r1 = getScrollY();
        int r2 = r0 + r1;
        boolean r3 = false;
        if (r7 != 33) goto L5;
        boolean r4 = true;
    L6:
        View r5 = n(r4, r8, r9);
        if (r5 != null) goto L9;
        r5 = this;
    L9:
        if (r8 < r1) goto L12;
        if (r9 > r2) goto L12;
    L17:
        if (r5 == findFocus()) goto L19;
        r5.requestFocus(r7);
    L19:
        return r3;
    L12:
        if (r4 == false) goto L14;
        int r10 = r8 - r1;
    L15:
        j(r10);
        r3 = true;
        goto L17
    L14:
        r10 = r9 - r2;
        goto L15
    L5:
        r4 = false;
        goto L6
    }

    private void H(View r2) {
        r2.getDrawingRect(this.c);
        offsetDescendantRectToMyCoords(r2, this.c);
        int r3 = f(this.c);
        if (r3 == 0) goto L6;
        scrollBy(0, r3);
        return;
    }

    private boolean I(Rect r3, boolean r4) {
        int r5 = f(r3);
        if (r5 == 0) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L10;
        if (r4 == false) goto L9;
        scrollBy(0, r5);
        goto L10
    L9:
        K(0, r5);
    L10:
        return r1;
    L5:
        r1 = false;
        goto L6
    }

    private boolean J(@NonNull EdgeEffect r3, int r4) {
        if (r4 <= 0) goto L6;
        return true;
    L6:
        if (q(-r4) < (h.d(r3) * getHeight())) goto L10;
        return false;
    L10:
        return true;
    }

    private void L(int r9, int r10, int r11, boolean r12) {
        if (getChildCount() != 0) goto L6;
        return;
    L6:
        if ((AnimationUtils.currentAnimationTimeMillis() - this.b) <= 250) goto L9;
        View r0 = getChildAt(0);
        FrameLayout.LayoutParams r1 = (FrameLayout.LayoutParams) r0.getLayoutParams();
        int r2 = (r0.getHeight() + r1.topMargin) + r1.bottomMargin;
        int r3 = (getHeight() - getPaddingTop()) - getPaddingBottom();
        int r4 = getScrollY();
        int r13 = r10 + r4;
        int r6 = Math.max(0, Math.min(r13, Math.max(0, r2 - r3))) - r4;
        this.d.startScroll(getScrollX(), r4, 0, r6, r11);
        F(r12);
    L12:
        this.b = AnimationUtils.currentAnimationTimeMillis();
        return;
    L9:
        if (this.d.isFinished() == true) goto L11;
        a();
    L11:
        scrollBy(r9, r10);
        goto L12
    }

    private boolean P(MotionEvent r6) {
        if (h.d(this.f) == 0.0f) goto L5;
        h.i(this.f, 0.0f, r6.getX() / getWidth());
        boolean r0 = true;
    L7:
        if (h.d(this.g) == 0.0f) goto L10;
        h.i(this.g, 0.0f, 1.0f - (r6.getX() / getWidth()));
        return true;
    L10:
        return r0;
    L5:
        r0 = false;
        goto L7
    }

    private void a() {
        this.d.abortAnimation();
        Q(1);
    }

    private boolean c() {
        int r0 = getOverScrollMode();
        if (r0 == 0) goto L10;
        if (r0 == 1) goto L6;
    L8:
        return false;
    L6:
        if (getScrollRange() <= 0) goto L8;
        return true;
    L10:
        return true;
    }

    private boolean d() {
        if (getChildCount() <= 0) goto L8;
        View r0 = getChildAt(0);
        FrameLayout.LayoutParams r2 = (FrameLayout.LayoutParams) r0.getLayoutParams();
        if (((r0.getHeight() + r2.topMargin) + r2.bottomMargin) <= ((getHeight() - getPaddingTop()) - getPaddingBottom())) goto L9;
        return true;
    L9:
        return false;
    L8:
        return false;
    }

    private static int e(int r1, int r2, int r3) {
        if (r2 >= r3) goto L10;
        if (r1 >= 0) goto L6;
        return 0;
    L6:
        if ((r2 + r1) > r3) goto L8;
        return r1;
    L8:
        return r3 - r2;
    L10:
        return 0;
    }

    private float getVerticalScrollFactorCompat() {
        if (this.A != 0.0f) goto L10;
        TypedValue r0 = new TypedValue();
        Context r1 = getContext();
        if (r1.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, r0, true) == false) goto L8;
        this.A = r0.getDimension(r1.getResources().getDisplayMetrics());
        goto L10
    L8:
        throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
    L10:
        return this.A;
    }

    private void j(int r3) {
        if (r3 != 0) goto L4;
        return;
    L4:
        if (this.o == false) goto L6;
        K(0, r3);
        return;
    L6:
        scrollBy(0, r3);
    }

    private boolean k(int r3) {
        if (h.d(this.f) == 0.0f) goto L11;
        if (J(this.f, r3) == false) goto L8;
        EdgeEffect r0 = this.f;
    L7:
        r0.onAbsorb(r3);
    L15:
        return true;
    L8:
        r3 = -r3;
    L9:
        o(r3);
        goto L15
    L11:
        if (h.d(this.g) == 0.0f) goto L16;
        r3 = -r3;
        if (J(this.g, r3) == false) goto L9;
        r0 = this.g;
        goto L7
    L16:
        return false;
    }

    private void l() {
        this.l = false;
        D();
        Q(0);
        this.f.onRelease();
        this.g.onRelease();
    }

    private View n(boolean r13, int r14, int r15) {
        ArrayList<View> r0 = getFocusables(2);
        int r1 = r0.size();
        View r3 = null;
        int r4 = 0;
        boolean r5 = false;
    L3:
        if (r4 >= r1) goto L30;
        View r6 = r0.get(r4);
        int r7 = r6.getTop();
        int r8 = r6.getBottom();
        if (r14 >= r8) goto L29;
        if (r7 >= r15) goto L29;
        if (r14 >= r7) goto L10;
        if (r8 >= r15) goto L10;
        boolean r10 = true;
    L11:
        if (r3 != null) goto L13;
        r3 = r6;
        r5 = r10;
        goto L29
    L13:
        if (r13 == true) goto L15;
    L16:
        if (r13 == false) goto L18;
    L20:
        boolean r9 = false;
    L21:
        if (r5 == false) goto L25;
        if (r10 == false) goto L29;
        if (r9 == false) goto L29;
    L28:
        r3 = r6;
        goto L29
    L25:
        if (r10 == false) goto L27;
        r3 = r6;
        r5 = true;
        goto L29
    L27:
        if (r9 == false) goto L29;
    L18:
        if (r8 <= r3.getBottom()) goto L20;
    L19:
        r9 = true;
        goto L21
    L15:
        if (r7 < r3.getTop()) goto L19;
    L10:
        r10 = false;
    L29:
        r4 = r4 + 1;
        goto L3
    L30:
        return r3;
    }

    private float q(int r9) {
        double r2 = Math.log((Math.abs(r9) * 0.35f) / (this.a * 0.015f));
        float r10 = C;
        return (float) (((double) (this.a * 0.015f)) * Math.exp((r10 / (((double) r10) - 1.0d)) * r2));
    }

    private boolean s(int r5, int r6) {
        if (getChildCount() <= 0) goto L14;
        int r0 = getScrollY();
        View r2 = getChildAt(0);
        if (r6 >= (r2.getTop() - r0)) goto L7;
        return false;
    L7:
        if (r6 < (r2.getBottom() - r0)) goto L9;
        return false;
    L9:
        if (r5 >= r2.getLeft()) goto L11;
        return false;
    L11:
        if (r5 >= r2.getRight()) goto L18;
        return true;
    L18:
        return false;
    L14:
        return false;
    }

    private void t() {
        VelocityTracker r0 = this.m;
        if (r0 != null) goto L5;
        this.m = VelocityTracker.obtain();
        return;
    L5:
        r0.clear();
    }

    private void u() {
        this.d = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration r0 = ViewConfiguration.get(getContext());
        this.p = r0.getScaledTouchSlop();
        this.q = r0.getScaledMinimumFlingVelocity();
        this.r = r0.getScaledMaximumFlingVelocity();
    }

    private void v() {
        if (this.m != null) goto L6;
        this.m = VelocityTracker.obtain();
        return;
    }

    private boolean w(View r3) {
        return !y(r3, 0, getHeight());
    }

    private static boolean x(View r2, View r3) {
        if (r2 != r3) goto L5;
        return true;
    L5:
        Object r4 = r2.getParent();
        if ((r4 instanceof ViewGroup) == true) goto L8;
    L10:
        return false;
    L8:
        if (x((View) r4, r3) == false) goto L10;
        return true;
    }

    private boolean y(View r2, int r3, int r4) {
        r2.getDrawingRect(this.c);
        offsetDescendantRectToMyCoords(r2, this.c);
        if ((this.c.bottom + r3) >= getScrollY()) goto L5;
    L7:
        return false;
    L5:
        if ((this.c.top - r3) > (getScrollY() + r4)) goto L7;
        return true;
    }

    private void z(int r11, int r12, @Nullable int[] r13) {
        int r0 = getScrollY();
        scrollBy(0, r11);
        int r4 = getScrollY() - r0;
        if (r13 == null) goto L5;
        r13[1] = r13[1] + r4;
    L5:
        p0 r2 = this.z;
        r2.e(0, r4, 0, r11 - r4, null, r12, r13);
    }

    boolean B(int r13, int r14, int r15, int r16, int r17, int r18, int r19, int r20, boolean r21) {
        int r1 = getOverScrollMode();
        if (computeHorizontalScrollRange() <= computeHorizontalScrollExtent()) goto L5;
        boolean r2 = true;
    L7:
        if (computeVerticalScrollRange() <= computeVerticalScrollExtent()) goto L9;
        boolean r3 = true;
    L10:
        if (r1 == 0) goto L15;
        if (r1 != 1) goto L14;
        if (r2 == true) goto L15;
    L14:
        boolean r4 = false;
    L16:
        if (r1 == 0) goto L21;
        if (r1 != 1) goto L20;
        if (r3 == true) goto L21;
    L20:
        boolean r5 = false;
    L22:
        int r6 = r15 + r13;
        if (r4 == true) goto L25;
        int r7 = 0;
    L26:
        int r8 = r16 + r14;
        if (r5 == true) goto L29;
        int r9 = 0;
    L30:
        int r10 = -r7;
        int r11 = r7 + r17;
        int r12 = -r9;
        int r22 = r9 + r18;
        if (r6 <= r11) goto L34;
        r6 = r11;
    L33:
        boolean r23 = true;
    L37:
        if (r8 <= r22) goto L40;
        r8 = r22;
    L39:
        boolean r24 = true;
    L43:
        if (r24 == true) goto L45;
    L47:
        onOverScrolled(r6, r8, r23, r24);
        if (r23 == true) goto L50;
        if (r24 == true) goto L50;
        return false;
    L50:
        return true;
    L45:
        if (r(1) == true) goto L47;
        int r110 = r6;
        int r111 = r8;
        this.d.springBack(r110, r111, 0, 0, 0, getScrollRange());
        goto L47
    L40:
        if (r8 >= r12) goto L42;
        r8 = r12;
        goto L39
    L42:
        r24 = false;
        goto L43
    L34:
        if (r6 >= r10) goto L36;
        r6 = r10;
        goto L33
    L36:
        r23 = false;
        goto L37
    L29:
        r9 = r20;
        goto L30
    L25:
        r7 = r19;
    L21:
        r5 = true;
    L15:
        r4 = true;
        goto L16
    L9:
        r3 = false;
        goto L10
    L5:
        r2 = false;
        goto L7
    }

    public boolean C(int r5) {
        if (r5 != 130) goto L5;
        boolean r2 = true;
    L6:
        int r3 = getHeight();
        if (r2 == false) goto L13;
        Rect r1 = this.c;
        r1.top = getScrollY() + r3;
        int r4 = getChildCount();
        if (r4 <= 0) goto L16;
        View r0 = getChildAt(r4 - 1);
        FrameLayout.LayoutParams r6 = (FrameLayout.LayoutParams) r0.getLayoutParams();
        int r7 = (r0.getBottom() + r6.bottomMargin) + getPaddingBottom();
        Rect r8 = this.c;
        if ((r8.top + r3) <= r7) goto L16;
        r8.top = r7 - r3;
    L16:
        Rect r9 = this.c;
        int r10 = r9.top;
        int r11 = r3 + r10;
        r9.bottom = r11;
        return G(r5, r10, r11);
    L13:
        Rect r12 = this.c;
        r12.top = getScrollY() - r3;
        Rect r13 = this.c;
        if (r13.top >= 0) goto L16;
        r13.top = 0;
        goto L16
    L5:
        r2 = false;
        goto L6
    }

    public final void K(int r3, int r4) {
        L(r3, r4, 250, false);
    }

    void M(int r2, int r3, int r4, boolean r5) {
        L(r2 - getScrollX(), r3 - getScrollY(), r4, r5);
    }

    void N(int r2, int r3, boolean r4) {
        M(r2, r3, 250, r4);
    }

    public boolean O(int r2, int r3) {
        return this.z.q(r2, r3);
    }

    public void Q(int r2) {
        this.z.s(r2);
    }

    @Override // android.view.ViewGroup
    public void addView(@NonNull View r2) {
        if (getChildCount() > 0) goto L7;
        super.addView(r2);
        return;
    L7:
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup
    public void addView(View r2, int r3) {
        if (getChildCount() > 0) goto L7;
        super.addView(r2, r3);
        return;
    L7:
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup
    public void addView(View r2, int r3, ViewGroup.LayoutParams r4) {
        if (getChildCount() > 0) goto L7;
        super.addView(r2, r3, r4);
        return;
    L7:
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View r2, ViewGroup.LayoutParams r3) {
        if (getChildCount() > 0) goto L7;
        super.addView(r2, r3);
        return;
    L7:
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    public boolean b(int r8) {
        View r0 = findFocus();
        if (r0 != this) goto L5;
        r0 = null;
    L5:
        View r1 = FocusFinder.getInstance().findNextFocus(this, r0, r8);
        int r2 = getMaxScrollAmount();
        if (r1 == null) goto L11;
        if (y(r1, r2, getHeight()) == false) goto L11;
        r1.getDrawingRect(this.c);
        offsetDescendantRectToMyCoords(r1, this.c);
        j(f(this.c));
        r1.requestFocus(r8);
    L25:
        if (r0 != null) goto L27;
        return true;
    L27:
        if (r0.isFocused() == true) goto L29;
        return true;
    L29:
        if (w(r0) == false) goto L35;
        int r9 = getDescendantFocusability();
        setDescendantFocusability(131072);
        requestFocus();
        setDescendantFocusability(r9);
        return true;
    L35:
        return true;
    L11:
        if (r8 == 33) goto L13;
    L15:
        if (r8 == 130) goto L17;
    L19:
        if (r2 != 0) goto L21;
        return false;
    L21:
        if (r8 == 130) goto L24;
        r2 = -r2;
    L24:
        j(r2);
        goto L25
    L17:
        if (getChildCount() <= 0) goto L19;
        View r3 = getChildAt(0);
        FrameLayout.LayoutParams r5 = (FrameLayout.LayoutParams) r3.getLayoutParams();
        r2 = Math.min((r3.getBottom() + r5.bottomMargin) - ((getScrollY() + getHeight()) - getPaddingBottom()), r2);
        goto L19
    L13:
        if (getScrollY() >= r2) goto L15;
        r2 = getScrollY();
        goto L19
    }

    @Override // android.view.View
    @RestrictTo
    public int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override // android.view.View
    @RestrictTo
    public int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override // android.view.View
    @RestrictTo
    public int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.d.isFinished() == false) goto L5;
        return;
    L5:
        this.d.computeScrollOffset();
        int r0 = this.d.getCurrY();
        int r6 = g(r0 - this.w);
        this.w = r0;
        int[] r3 = this.u;
        boolean r12 = false;
        r3[1] = 0;
        h(0, r6, r3, null, 1);
        int r13 = r6 - this.u[1];
        int r14 = getScrollRange();
        if (r13 == 0) goto L8;
        int r15 = getScrollY();
        B(0, r13, getScrollX(), r15, 0, r14, 0, 0, false);
        int r2 = getScrollY() - r15;
        int r16 = r13 - r2;
        int[] r7 = this.u;
        r7[1] = 0;
        i(0, r2, 0, r16, this.t, 1, r7);
        r13 = r16 - this.u[1];
    L8:
        if (r13 == 0) goto L25;
        int r1 = getOverScrollMode();
        if (r1 == 0) goto L13;
        if (r1 != 1) goto L14;
        if (r14 > 0) goto L13;
    L14:
        if (r12 == false) goto L23;
        if (r13 >= 0) goto L20;
        if (this.f.isFinished() == false) goto L23;
        EdgeEffect r4 = this.f;
    L22:
        r4.onAbsorb((int) this.d.getCurrVelocity());
        goto L23
    L20:
        if (this.g.isFinished() == false) goto L23;
        r4 = this.g;
    L23:
        a();
    L13:
        r12 = true;
    L25:
        if (this.d.isFinished() == true) goto L27;
        ViewCompat.o0(this);
        return;
    L27:
        Q(1);
    }

    @Override // android.view.View
    @RestrictTo
    public int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // android.view.View
    @RestrictTo
    public int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    @Override // android.view.View
    @RestrictTo
    public int computeVerticalScrollRange() {
        int r0 = getChildCount();
        int r1 = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (r0 != 0) goto L5;
        return r1;
    L5:
        View r2 = getChildAt(0);
        FrameLayout.LayoutParams r3 = (FrameLayout.LayoutParams) r2.getLayoutParams();
        int r4 = r2.getBottom() + r3.bottomMargin;
        int r5 = getScrollY();
        int r6 = Math.max(0, r4 - r1);
        if (r5 < 0) goto L11;
        if (r5 > r6) goto L10;
        return r4;
    L10:
        return r4 + (r5 - r6);
    L11:
        return r4 - r5;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent r2) {
        if (super.dispatchKeyEvent(r2) == false) goto L5;
    L8:
        return true;
    L5:
        if (m(r2) == true) goto L8;
        return false;
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float r2, float r3, boolean r4) {
        return this.z.a(r2, r3, r4);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float r2, float r3) {
        return this.z.b(r2, r3);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int r7, int r8, @Nullable int[] r9, @Nullable int[] r10) {
        return h(r7, r8, r9, r10, 0);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int r7, int r8, int r9, int r10, @Nullable int[] r11) {
        return this.z.f(r7, r8, r9, r10, r11);
    }

    @Override // android.view.View
    public void draw(@NonNull Canvas r10) {
        super.draw(r10);
        int r0 = getScrollY();
        int r2 = 0;
        if (this.f.isFinished() == true) goto L16;
        int r1 = r10.save();
        int r3 = getWidth();
        int r4 = getHeight();
        int r5 = Math.min(0, r0);
        if (b.a(this) == false) goto L7;
        r3 = r3 - (getPaddingLeft() + getPaddingRight());
        int r6 = getPaddingLeft() + 0;
    L9:
        if (b.a(this) == false) goto L11;
        r4 = r4 - (getPaddingTop() + getPaddingBottom());
        r5 = r5 + getPaddingTop();
    L11:
        r10.translate(r6, r5);
        this.f.setSize(r3, r4);
        if (this.f.draw(r10) == false) goto L14;
        ViewCompat.o0(this);
    L14:
        r10.restoreToCount(r1);
        goto L16
    L7:
        r6 = 0;
    L16:
        if (this.g.isFinished() == true) goto L28;
        int r7 = r10.save();
        int r8 = getWidth();
        int r9 = getHeight();
        int r11 = Math.max(getScrollRange(), r0) + r9;
        if (b.a(this) == false) goto L21;
        r8 = r8 - (getPaddingLeft() + getPaddingRight());
        r2 = 0 + getPaddingLeft();
    L21:
        if (b.a(this) == false) goto L23;
        r9 = r9 - (getPaddingTop() + getPaddingBottom());
        r11 = r11 - getPaddingBottom();
    L23:
        r10.translate(r2 - r8, r11);
        r10.rotate(180.0f, r8, 0.0f);
        this.g.setSize(r8, r9);
        if (this.g.draw(r10) == false) goto L26;
        ViewCompat.o0(this);
    L26:
        r10.restoreToCount(r7);
        return;
    }

    protected int f(Rect r11) {
        if (getChildCount() != 0) goto L5;
        return 0;
    L5:
        int r0 = getHeight();
        int r2 = getScrollY();
        int r3 = r2 + r0;
        int r4 = getVerticalFadingEdgeLength();
        if (r11.top <= 0) goto L8;
        r2 = r2 + r4;
    L8:
        View r5 = getChildAt(0);
        FrameLayout.LayoutParams r6 = (FrameLayout.LayoutParams) r5.getLayoutParams();
        if (r11.bottom >= ((r5.getHeight() + r6.topMargin) + r6.bottomMargin)) goto L11;
        int r7 = r3 - r4;
    L12:
        int r8 = r11.bottom;
        if (r8 <= r7) goto L22;
        if (r11.top <= r2) goto L22;
        if (r11.height() <= r0) goto L19;
        int r12 = r11.top - r2;
    L30:
        return Math.min(r12 + 0, (r5.getBottom() + r6.bottomMargin) - r3);
    L19:
        r12 = r11.bottom - r7;
    L22:
        if (r11.top >= r2) goto L31;
        if (r8 < r7) goto L25;
        return 0;
    L25:
        if (r11.height() <= r0) goto L27;
        int r1 = 0 - (r7 - r11.bottom);
    L29:
        return Math.max(r1, -getScrollY());
    L27:
        r1 = 0 - (r2 - r11.top);
        goto L29
    L31:
        return 0;
    L11:
        r7 = r3;
        goto L12
    }

    int g(int r6) {
        int r0 = getHeight();
        if (r6 > 0) goto L5;
    L11:
        if (r6 < 0) goto L13;
        return r6;
    L13:
        if (h.d(this.g) == 0.0f) goto L20;
        float r1 = r0;
        int r2 = Math.round((r1 / 4.0f) * h.i(this.g, (r6 * 4.0f) / r1, 0.5f));
        if (r2 == r6) goto L18;
        this.g.finish();
    L18:
        return r6 - r2;
    L20:
        return r6;
    L5:
        if (h.d(this.f) == 0.0f) goto L11;
        int r3 = Math.round(((-r0) / 4.0f) * h.i(this.f, ((-r6) * 4.0f) / r0, 0.5f));
        if (r3 == r6) goto L10;
        this.f.finish();
    L10:
        return r6 - r3;
    }

    @Override // android.view.View
    protected float getBottomFadingEdgeStrength() {
        if (getChildCount() != 0) goto L6;
        return 0.0f;
    L6:
        View r0 = getChildAt(0);
        FrameLayout.LayoutParams r1 = (FrameLayout.LayoutParams) r0.getLayoutParams();
        int r2 = getVerticalFadingEdgeLength();
        int r3 = ((r0.getBottom() + r1.bottomMargin) - getScrollY()) - (getHeight() - getPaddingBottom());
        if (r3 < r2) goto L9;
        return 1.0f;
    L9:
        return r3 / r2;
    }

    public int getMaxScrollAmount() {
        return (int) (getHeight() * 0.5f);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.y.a();
    }

    int getScrollRange() {
        if (getChildCount() <= 0) goto L6;
        View r0 = getChildAt(0);
        FrameLayout.LayoutParams r2 = (FrameLayout.LayoutParams) r0.getLayoutParams();
        return Math.max(0, ((r0.getHeight() + r2.topMargin) + r2.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    L6:
        return 0;
    }

    @Override // android.view.View
    protected float getTopFadingEdgeStrength() {
        if (getChildCount() != 0) goto L6;
        return 0.0f;
    L6:
        int r0 = getVerticalFadingEdgeLength();
        int r1 = getScrollY();
        if (r1 < r0) goto L9;
        return 1.0f;
    L9:
        return r1 / r0;
    }

    public boolean h(int r7, int r8, @Nullable int[] r9, @Nullable int[] r10, int r11) {
        return this.z.d(r7, r8, r9, r10, r11);
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return r(0);
    }

    public void i(int r9, int r10, int r11, int r12, @Nullable int[] r13, int r14, @NonNull int[] r15) {
        this.z.e(r9, r10, r11, r12, r13, r14, r15);
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.z.m();
    }

    public boolean m(@NonNull KeyEvent r6) {
        this.c.setEmpty();
        int r2 = 130;
        if (d() == true) goto L19;
        if (isFocused() == true) goto L7;
        return false;
    L7:
        if (r6.getKeyCode() == 4) goto L41;
        View r7 = findFocus();
        if (r7 != this) goto L11;
        r7 = null;
    L11:
        View r8 = FocusFinder.getInstance().findNextFocus(this, r7, 130);
        if (r8 == null) goto L42;
        if (r8 != this) goto L15;
        return false;
    L15:
        if (r8.requestFocus(130) == false) goto L44;
        return true;
    L44:
        return false;
    L42:
        return false;
    L41:
        return false;
    L19:
        if (r6.getAction() != 0) goto L45;
        int r0 = r6.getKeyCode();
        if (r0 == 19) goto L36;
        if (r0 == 20) goto L32;
        if (r0 == 62) goto L28;
        return false;
    L28:
        if (r6.isShiftPressed() == false) goto L30;
        r2 = 33;
    L30:
        C(r2);
        return false;
    L32:
        if (r6.isAltPressed() == true) goto L48;
        return b(130);
    L48:
        return p(130);
    L36:
        if (r6.isAltPressed() == true) goto L39;
        return b(33);
    L39:
        return p(33);
    L45:
        return false;
    }

    @Override // android.view.ViewGroup
    protected void measureChild(@NonNull View r3, int r4, int r5) {
        ViewGroup.LayoutParams r6 = r3.getLayoutParams();
        r3.measure(ViewGroup.getChildMeasureSpec(r4, getPaddingLeft() + getPaddingRight(), r6.width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.ViewGroup
    protected void measureChildWithMargins(View r2, int r3, int r4, int r5, int r6) {
        ViewGroup.MarginLayoutParams r7 = (ViewGroup.MarginLayoutParams) r2.getLayoutParams();
        r2.measure(ViewGroup.getChildMeasureSpec(r3, (((getPaddingLeft() + getPaddingRight()) + r7.leftMargin) + r7.rightMargin) + r4, r7.width), View.MeasureSpec.makeMeasureSpec(r7.topMargin + r7.bottomMargin, 0));
    }

    public void o(int r13) {
        if (getChildCount() <= 0) goto L6;
        this.d.fling(getScrollX(), getScrollY(), 0, r13, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
        F(true);
        return;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.j = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public boolean onGenericMotionEvent(@NonNull MotionEvent r9) {
        int r1 = 0;
        if (r9.getAction() == 8) goto L5;
    L42:
        return false;
    L5:
        if (this.l == true) goto L42;
        if (n0.g(r9, 2) == false) goto L11;
        int r0 = 9;
    L9:
        float r2 = r9.getAxisValue(r0);
    L15:
        if (r2 == 0.0f) goto L42;
        int r3 = (int) (r2 * getVerticalScrollFactorCompat());
        int r4 = getScrollRange();
        int r5 = getScrollY();
        int r6 = r5 - r3;
        if (r6 < 0) goto L19;
        if (r6 > r4) goto L28;
        r1 = r6;
    L37:
        boolean r10 = 0;
    L38:
        if (r1 == r5) goto L41;
        super.scrollTo(getScrollX(), r1);
        return true;
    L41:
        return r10;
    L28:
        if (c() == true) goto L30;
    L32:
        boolean r11 = false;
    L33:
        if (r11 == false) goto L35;
        h.i(this.g, (r6 - r4) / getHeight(), 0.5f);
        this.g.onRelease();
        invalidate();
        r1 = 1;
    L35:
        r10 = r1;
        r1 = r4;
        goto L38
    L30:
        if (n0.g(r9, 8194) == true) goto L32;
        r11 = true;
        goto L33
    L19:
        if (c() == true) goto L21;
    L23:
        boolean r12 = false;
    L24:
        if (r12 == false) goto L37;
        h.i(this.f, (-r6) / getHeight(), 0.5f);
        this.f.onRelease();
        invalidate();
        r10 = 1;
        goto L38
    L21:
        if (n0.g(r9, 8194) == true) goto L23;
        r12 = true;
        goto L24
    L11:
        if (n0.g(r9, 4194304) == false) goto L13;
        r0 = 26;
        goto L9
    L13:
        r2 = 0.0f;
        goto L15
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(@NonNull MotionEvent r12) {
        int r0 = r12.getAction();
        boolean r2 = true;
        if (r0 == 2) goto L5;
    L7:
        int r1 = r0 & 255;
        if (r1 != 0) goto L10;
        int r3 = (int) r12.getY();
        if (s((int) r12.getX(), r3) == false) goto L38;
        this.h = r3;
        this.s = r12.getPointerId(0);
        t();
        this.m.addMovement(r12);
        this.d.computeScrollOffset();
        if (P(r12) == false) goto L47;
    L50:
        this.l = r2;
        O(2, 0);
    L52:
        return this.l;
    L47:
        if (this.d.isFinished() == false) goto L50;
        r2 = false;
        goto L50
    L38:
        if (P(r12) == false) goto L40;
    L43:
        this.l = r2;
        D();
        goto L52
    L40:
        if (this.d.isFinished() == false) goto L43;
        r2 = false;
        goto L43
    L10:
        if (r1 == 1) goto L31;
        if (r1 != 2) goto L13;
        int r4 = this.s;
        if (r4 == (-1)) goto L52;
        int r5 = r12.findPointerIndex(r4);
        if (r5 != (-1)) goto L24;
        Log.e("NestedScrollView", "Invalid pointerId=" + r4 + " in onInterceptTouchEvent");
        goto L52
    L24:
        int r6 = (int) r12.getY(r5);
        if (Math.abs(r6 - this.h) <= this.p) goto L52;
        if ((2 & getNestedScrollAxes()) != 0) goto L52;
        this.l = true;
        this.h = r6;
        v();
        this.m.addMovement(r12);
        this.v = 0;
        ViewParent r13 = getParent();
        if (r13 == null) goto L52;
        r13.requestDisallowInterceptTouchEvent(true);
        goto L52
    L13:
        if (r1 == 3) goto L31;
        if (r1 != 6) goto L52;
        A(r12);
    L31:
        this.l = false;
        this.s = -1;
        D();
        if (this.d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange()) == false) goto L34;
        ViewCompat.o0(this);
    L34:
        Q(0);
        goto L52
    L5:
        if (this.l == false) goto L7;
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r2, int r3, int r4, int r5, int r6) {
        super.onLayout(r2, r3, r4, r5, r6);
        int r7 = 0;
        this.i = false;
        View r8 = this.k;
        if (r8 != null) goto L5;
    L7:
        this.k = null;
        if (this.j == false) goto L10;
    L18:
        scrollTo(getScrollX(), getScrollY());
        this.j = true;
        return;
    L10:
        if (this.x == null) goto L13;
        scrollTo(getScrollX(), this.x.scrollPosition);
        this.x = null;
    L13:
        if (getChildCount() <= 0) goto L15;
        View r9 = getChildAt(0);
        FrameLayout.LayoutParams r10 = (FrameLayout.LayoutParams) r9.getLayoutParams();
        r7 = (r9.getMeasuredHeight() + r10.topMargin) + r10.bottomMargin;
    L15:
        int r11 = ((r6 - r4) - getPaddingTop()) - getPaddingBottom();
        int r12 = getScrollY();
        int r13 = e(r12, r11, r7);
        if (r13 == r12) goto L18;
        scrollTo(getScrollX(), r13);
        goto L18
    L5:
        if (x(r8, this) == false) goto L7;
        H(this.k);
        goto L7
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int r5, int r6) {
        super.onMeasure(r5, r6);
        if (this.n == true) goto L6;
        return;
    L6:
        if (View.MeasureSpec.getMode(r6) != 0) goto L9;
        return;
    L9:
        if (getChildCount() <= 0) goto L14;
        View r7 = getChildAt(0);
        FrameLayout.LayoutParams r0 = (FrameLayout.LayoutParams) r7.getLayoutParams();
        int r1 = r7.getMeasuredHeight();
        int r2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - r0.topMargin) - r0.bottomMargin;
        if (r1 >= r2) goto L15;
        r7.measure(ViewGroup.getChildMeasureSpec(r5, ((getPaddingLeft() + getPaddingRight()) + r0.leftMargin) + r0.rightMargin, r0.width), View.MeasureSpec.makeMeasureSpec(r2, 1073741824));
        return;
    L15:
        return;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(@NonNull View r1, float r2, float r3, boolean r4) {
        if (r4 == true) goto L5;
        dispatchNestedFling(0.0f, r3, true);
        o((int) r3);
        return true;
    L5:
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(@NonNull View r1, float r2, float r3) {
        return dispatchNestedPreFling(r2, r3);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(@NonNull View r7, int r8, int r9, @NonNull int[] r10) {
        onNestedPreScroll(r7, r8, r9, r10, 0);
    }

    @Override // androidx.core.view.q0
    public void onNestedPreScroll(@NonNull View r7, int r8, int r9, @NonNull int[] r10, int r11) {
        h(r8, r9, r10, null, r11);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(@NonNull View r1, int r2, int r3, int r4, int r5) {
        z(r5, 0, null);
    }

    @Override // androidx.core.view.q0
    public void onNestedScroll(@NonNull View r1, int r2, int r3, int r4, int r5, int r6) {
        z(r5, r6, null);
    }

    @Override // androidx.core.view.r0
    public void onNestedScroll(@NonNull View r1, int r2, int r3, int r4, int r5, int r6, @NonNull int[] r7) {
        z(r5, r6, r7);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(@NonNull View r2, @NonNull View r3, int r4) {
        onNestedScrollAccepted(r2, r3, r4, 0);
    }

    @Override // androidx.core.view.q0
    public void onNestedScrollAccepted(@NonNull View r2, @NonNull View r3, int r4, int r5) {
        this.y.c(r2, r3, r4, r5);
        O(2, r5);
    }

    @Override // android.view.View
    protected void onOverScrolled(int r1, int r2, boolean r3, boolean r4) {
        super.scrollTo(r1, r2);
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int r4, Rect r5) {
        if (r4 != 2) goto L6;
        r4 = 130;
    L8:
        FocusFinder r0 = FocusFinder.getInstance();
        if (r5 != null) goto L11;
        View r1 = r0.findNextFocus(this, null, r4);
    L13:
        if (r1 != null) goto L16;
        return false;
    L16:
        if (w(r1) == false) goto L19;
        return false;
    L19:
        return r1.requestFocus(r4, r5);
    L11:
        r1 = r0.findNextFocusFromRect(this, r5, r4);
        goto L13
    L6:
        if (r4 != 1) goto L8;
        r4 = 33;
        goto L8
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable r2) {
        if ((r2 instanceof SavedState) == true) goto L6;
        super.onRestoreInstanceState(r2);
        return;
    L6:
        SavedState r3 = (SavedState) r2;
        super.onRestoreInstanceState(r3.getSuperState());
        this.x = r3;
        requestLayout();
    }

    @Override // android.view.View
    @NonNull
    protected Parcelable onSaveInstanceState() {
        SavedState r1 = new SavedState(super.onSaveInstanceState());
        r1.scrollPosition = getScrollY();
        return r1;
    }

    @Override // android.view.View
    protected void onScrollChanged(int r7, int r8, int r9, int r10) {
        super.onScrollChanged(r7, r8, r9, r10);
        c r0 = this.B;
        if (r0 == null) goto L6;
        r0.a(this, r7, r8, r9, r10);
        return;
    }

    @Override // android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r1, r2, r3, r4);
        View r5 = findFocus();
        if (r5 == null) goto L10;
        if (this != r5) goto L7;
        return;
    L7:
        if (y(r5, 0, r4) == false) goto L11;
        r5.getDrawingRect(this.c);
        offsetDescendantRectToMyCoords(r5, this.c);
        j(f(this.c));
        return;
    L11:
        return;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.s0
    public boolean onStartNestedScroll(@NonNull View r2, @NonNull View r3, int r4) {
        return onStartNestedScroll(r2, r3, r4, 0);
    }

    @Override // androidx.core.view.q0
    public boolean onStartNestedScroll(@NonNull View r1, @NonNull View r2, int r3, int r4) {
        if ((r3 & 2) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(@NonNull View r2) {
        onStopNestedScroll(r2, 0);
    }

    @Override // androidx.core.view.q0
    public void onStopNestedScroll(@NonNull View r2, int r3) {
        this.y.e(r2, r3);
        Q(r3);
    }

    @Override // android.view.View
    public boolean onTouchEvent(@NonNull MotionEvent r24) {
        v();
        int r0 = r24.getActionMasked();
        boolean r12 = false;
        if (r0 != 0) goto L5;
        this.v = 0;
    L5:
        MotionEvent r13 = MotionEvent.obtain(r24);
        r13.offsetLocation(0.0f, this.v);
        if (r0 == 0) goto L91;
        if (r0 == 1) goto L80;
        if (r0 != 2) goto L11;
        int r15 = r24.findPointerIndex(this.s);
        if (r15 != (-1)) goto L30;
        Log.e("NestedScrollView", "Invalid pointerId=" + this.s + " in onTouchEvent");
    L102:
        VelocityTracker r1 = this.m;
        if (r1 == null) goto L105;
        r1.addMovement(r13);
    L105:
        r13.recycle();
        return true;
    L30:
        int r6 = (int) r24.getY(r15);
        int r2 = this.h - r6;
        int r3 = r2 - E(r2, r24.getX(r15));
        if (this.l == false) goto L33;
    L41:
        int r7 = r3;
        if (this.l == false) goto L102;
        if (h(0, r7, this.u, this.t, 0) == false) goto L46;
        r7 = r7 - this.u[1];
        this.v += this.t[1];
    L46:
        int r16 = r7;
        this.h = r6 - this.t[1];
        int r17 = getScrollY();
        int r9 = getScrollRange();
        int r4 = getOverScrollMode();
        if (r4 == 0) goto L52;
        if (r4 != 1) goto L51;
        if (r9 > 0) goto L52;
    L51:
        boolean r18 = false;
    L54:
        if (B(0, r16, 0, getScrollY(), 0, r9, 0, 0, true) == true) goto L56;
    L58:
        boolean r8 = false;
    L59:
        int r5 = getScrollY() - r17;
        int[] r10 = this.u;
        r10[1] = 0;
        i(0, r5, 0, r16 - r5, this.t, 0, r10);
        int r11 = this.h;
        int r14 = this.t[1];
        this.h = r11 - r14;
        this.v += r14;
        if (r18 == false) goto L77;
        int r19 = r16 - this.u[1];
        int r20 = r17 + r19;
        if (r20 >= 0) goto L68;
        h.i(this.f, (-r19) / getHeight(), r24.getX(r15) / getWidth());
        if (this.g.isFinished() == true) goto L73;
        EdgeEffect r21 = this.g;
    L66:
        r21.onRelease();
    L73:
        if (this.f.isFinished() == true) goto L75;
    L76:
        ViewCompat.o0(this);
    L78:
        if (r12 == false) goto L102;
        this.m.clear();
        goto L102
    L75:
        if (this.g.isFinished() == true) goto L77;
    L68:
        if (r20 <= r9) goto L73;
        h.i(this.g, r19 / getHeight(), 1.0f - (r24.getX(r15) / getWidth()));
        if (this.f.isFinished() == true) goto L73;
        r21 = this.f;
    L77:
        r12 = r8;
        goto L78
    L56:
        if (r(0) == true) goto L58;
        r8 = true;
    L52:
        r18 = true;
        goto L54
    L33:
        if (Math.abs(r3) <= this.p) goto L41;
        ViewParent r22 = getParent();
        if (r22 == null) goto L37;
        r22.requestDisallowInterceptTouchEvent(true);
    L37:
        this.l = true;
        int r23 = this.p;
        if (r3 <= 0) goto L40;
        r3 = r3 - r23;
        goto L41
    L40:
        r3 = r3 + r23;
        goto L41
    L11:
        if (r0 == 3) goto L20;
        if (r0 != 5) goto L15;
        int r25 = r24.getActionIndex();
        this.h = (int) r24.getY(r25);
        this.s = r24.getPointerId(r25);
        goto L102
    L15:
        if (r0 != 6) goto L102;
        A(r24);
        this.h = (int) r24.getY(r24.findPointerIndex(this.s));
        goto L102
    L20:
        if (this.l == true) goto L22;
    L26:
        this.s = -1;
        l();
        goto L102
    L22:
        if (getChildCount() <= 0) goto L26;
        if (this.d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange()) == false) goto L26;
    L25:
        ViewCompat.o0(this);
        goto L26
    L80:
        VelocityTracker r26 = this.m;
        r26.computeCurrentVelocity(1000, this.r);
        int r27 = (int) r26.getYVelocity(this.s);
        if (Math.abs(r27) < this.q) goto L88;
        if (k(r27) == true) goto L26;
        int r28 = -r27;
        float r29 = r28;
        if (dispatchNestedPreFling(0.0f, r29) == true) goto L26;
        dispatchNestedFling(0.0f, r29, true);
        o(r28);
        goto L26
    L88:
        if (this.d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange()) == false) goto L26;
    L91:
        if (getChildCount() != 0) goto L94;
        return false;
    L94:
        if (this.l == false) goto L99;
        ViewParent r30 = getParent();
        if (r30 == null) goto L99;
        r30.requestDisallowInterceptTouchEvent(true);
    L99:
        if (this.d.isFinished() == true) goto L101;
        a();
    L101:
        this.h = (int) r24.getY();
        this.s = r24.getPointerId(0);
        O(2, 0);
        goto L102
    }

    public boolean p(int r6) {
        if (r6 != 130) goto L5;
        boolean r2 = true;
    L6:
        int r3 = getHeight();
        Rect r4 = this.c;
        r4.top = 0;
        r4.bottom = r3;
        if (r2 == false) goto L11;
        int r1 = getChildCount();
        if (r1 <= 0) goto L11;
        View r0 = getChildAt(r1 - 1);
        FrameLayout.LayoutParams r5 = (FrameLayout.LayoutParams) r0.getLayoutParams();
        Rect r7 = this.c;
        r7.bottom = (r0.getBottom() + r5.bottomMargin) + getPaddingBottom();
        Rect r8 = this.c;
        r8.top = r8.bottom - r3;
    L11:
        Rect r9 = this.c;
        return G(r6, r9.top, r9.bottom);
    L5:
        r2 = false;
        goto L6
    }

    public boolean r(int r2) {
        return this.z.l(r2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View r2, View r3) {
        if (this.i == true) goto L5;
        H(r3);
    L6:
        super.requestChildFocus(r2, r3);
        return;
    L5:
        this.k = r3;
        goto L6
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(@NonNull View r3, Rect r4, boolean r5) {
        r4.offset(r3.getLeft() - r3.getScrollX(), r3.getTop() - r3.getScrollY());
        return I(r4, r5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean r1) {
        if (r1 == false) goto L4;
        D();
    L4:
        super.requestDisallowInterceptTouchEvent(r1);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        this.i = true;
        super.requestLayout();
    }

    @Override // android.view.View
    public void scrollTo(int r7, int r8) {
        if (getChildCount() <= 0) goto L10;
        View r0 = getChildAt(0);
        FrameLayout.LayoutParams r1 = (FrameLayout.LayoutParams) r0.getLayoutParams();
        int r2 = (getWidth() - getPaddingLeft()) - getPaddingRight();
        int r3 = (r0.getWidth() + r1.leftMargin) + r1.rightMargin;
        int r4 = (getHeight() - getPaddingTop()) - getPaddingBottom();
        int r5 = (r0.getHeight() + r1.topMargin) + r1.bottomMargin;
        int r9 = e(r7, r2, r3);
        int r10 = e(r8, r4, r5);
        if (r9 == getScrollX()) goto L7;
    L8:
        super.scrollTo(r9, r10);
        return;
    L7:
        if (r10 != getScrollY()) goto L8;
        return;
    }

    public void setFillViewport(boolean r2) {
        if (r2 == this.n) goto L6;
        this.n = r2;
        requestLayout();
        return;
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean r2) {
        this.z.n(r2);
    }

    public void setOnScrollChangeListener(@Nullable c r1) {
        this.B = r1;
    }

    public void setSmoothScrollingEnabled(boolean r1) {
        this.o = r1;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // android.view.View
    public boolean startNestedScroll(int r2) {
        return O(r2, 0);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        Q(0);
    }
}
