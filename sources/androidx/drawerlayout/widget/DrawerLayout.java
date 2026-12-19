package androidx.drawerlayout.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.j;
import androidx.core.view.r;
import androidx.customview.view.AbsSavedState;
import androidx.customview.widget.ViewDragHelper;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DrawerLayout extends ViewGroup {
    static final boolean CAN_HIDE_DESCENDANTS = false;
    static final int[] LAYOUT_ATTRS = null;
    private static final boolean SET_DRAWER_SHADOW_FROM_ELEVATION = false;
    private static final int[] THEME_ATTRS = null;
    private final c mChildAccessibilityDelegate;
    private Rect mChildHitRect;
    private Matrix mChildInvertedMatrix;
    private boolean mChildrenCanceledTouch;
    private boolean mDisallowInterceptRequested;
    private boolean mDrawStatusBarBackground;
    private float mDrawerElevation;
    private int mDrawerState;
    private boolean mFirstLayout;
    private boolean mInLayout;
    private float mInitialMotionX;
    private float mInitialMotionY;
    private Object mLastInsets;
    private final ViewDragCallback mLeftCallback;
    private final ViewDragHelper mLeftDragger;

    @Nullable
    private d mListener;
    private List<d> mListeners;
    private int mLockModeEnd;
    private int mLockModeLeft;
    private int mLockModeRight;
    private int mLockModeStart;
    private int mMinDrawerMargin;
    private final ArrayList<View> mNonDrawerViews;
    private final ViewDragCallback mRightCallback;
    private final ViewDragHelper mRightDragger;
    private int mScrimColor;
    private float mScrimOpacity;
    private Paint mScrimPaint;
    private Drawable mShadowEnd;
    private Drawable mShadowLeft;
    private Drawable mShadowLeftResolved;
    private Drawable mShadowRight;
    private Drawable mShadowRightResolved;
    private Drawable mShadowStart;
    private Drawable mStatusBarBackground;
    private CharSequence mTitleLeft;
    private CharSequence mTitleRight;

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public int a;
        float b;
        boolean c;
        int d;

        public LayoutParams(int r1, int r2) {
            super(r1, r2);
        }

        public LayoutParams(@NonNull Context r2, @Nullable AttributeSet r3) {
            super(r2, r3);
            TypedArray r4 = r2.obtainStyledAttributes(r3, DrawerLayout.LAYOUT_ATTRS);
            this.a = r4.getInt(0, 0);
            r4.recycle();
        }

        public LayoutParams(@NonNull ViewGroup.LayoutParams r1) {
            super(r1);
        }

        public LayoutParams(@NonNull ViewGroup.MarginLayoutParams r1) {
            super(r1);
        }

        public LayoutParams(@NonNull LayoutParams r1) {
            super(r1);
            this.a = r1.a;
        }
    }

    protected static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = null;
        int lockModeEnd;
        int lockModeLeft;
        int lockModeRight;
        int lockModeStart;
        int openDrawerGravity;

        static class a implements Parcelable.ClassLoaderCreator<SavedState> {
            a() {
            }

            public SavedState a(Parcel r3) {
                return new SavedState(r3, null);
            }

            public SavedState b(Parcel r2, ClassLoader r3) {
                return new SavedState(r2, r3);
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

        public SavedState(@NonNull Parcel r1, @Nullable ClassLoader r2) {
            super(r1, r2);
            this.openDrawerGravity = r1.readInt();
            this.lockModeLeft = r1.readInt();
            this.lockModeRight = r1.readInt();
            this.lockModeStart = r1.readInt();
            this.lockModeEnd = r1.readInt();
        }

        public SavedState(@NonNull Parcelable r1) {
            super(r1);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel r1, int r2) {
            super.writeToParcel(r1, r2);
            r1.writeInt(this.openDrawerGravity);
            r1.writeInt(this.lockModeLeft);
            r1.writeInt(this.lockModeRight);
            r1.writeInt(this.lockModeStart);
            r1.writeInt(this.lockModeEnd);
        }
    }

    private class ViewDragCallback extends ViewDragHelper.c {
        private final int mAbsGravity;
        private ViewDragHelper mDragger;
        private final Runnable mPeekRunnable;
        final /* synthetic */ DrawerLayout this$0;

        class a implements Runnable {
            final /* synthetic */ ViewDragCallback a;

            a(ViewDragCallback r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.peekDrawer();
            }
        }

        ViewDragCallback(DrawerLayout r1, int r2) {
            this.this$0 = r1;
            this.mPeekRunnable = new a(this);
            this.mAbsGravity = r2;
        }

        private void closeOtherDrawer() {
            int r1 = 3;
            if (this.mAbsGravity != 3) goto L5;
            r1 = 5;
        L5:
            View r0 = this.this$0.findDrawerWithGravity(r1);
            if (r0 == null) goto L9;
            this.this$0.closeDrawer(r0);
            return;
        }

        @Override // androidx.customview.widget.ViewDragHelper.c
        public int clampViewPositionHorizontal(View r2, int r3, int r4) {
            if (this.this$0.checkDrawerViewAbsoluteGravity(r2, 3) == false) goto L7;
            int r5 = -r2.getWidth();
            int r6 = 0;
        L6:
            return Math.max(r5, Math.min(r3, r6));
        L7:
            r6 = this.this$0.getWidth();
            r5 = r6 - r2.getWidth();
            goto L6
        }

        @Override // androidx.customview.widget.ViewDragHelper.c
        public int clampViewPositionVertical(View r1, int r2, int r3) {
            return r1.getTop();
        }

        @Override // androidx.customview.widget.ViewDragHelper.c
        public int getViewHorizontalDragRange(View r2) {
            if (this.this$0.isDrawerView(r2) == true) goto L7;
            return 0;
        L7:
            return r2.getWidth();
        }

        @Override // androidx.customview.widget.ViewDragHelper.c
        public void onEdgeDragStarted(int r2, int r3) {
            if ((r2 & 1) != 1) goto L5;
            DrawerLayout r4 = this.this$0;
            int r0 = 3;
        L6:
            View r5 = r4.findDrawerWithGravity(r0);
            if (r5 != null) goto L9;
            return;
        L9:
            if (this.this$0.getDrawerLockMode(r5) != 0) goto L13;
            this.mDragger.captureChildView(r5, r3);
            return;
        L13:
            return;
        L5:
            r4 = this.this$0;
            r0 = 5;
            goto L6
        }

        @Override // androidx.customview.widget.ViewDragHelper.c
        public boolean onEdgeLock(int r1) {
            return false;
        }

        @Override // androidx.customview.widget.ViewDragHelper.c
        public void onEdgeTouched(int r3, int r4) {
            this.this$0.postDelayed(this.mPeekRunnable, 160);
        }

        @Override // androidx.customview.widget.ViewDragHelper.c
        public void onViewCaptured(View r1, int r2) {
            ((LayoutParams) r1.getLayoutParams()).c = false;
            closeOtherDrawer();
        }

        @Override // androidx.customview.widget.ViewDragHelper.c
        public void onViewDragStateChanged(int r4) {
            this.this$0.updateDrawerState(this.mAbsGravity, r4, this.mDragger.getCapturedView());
        }

        @Override // androidx.customview.widget.ViewDragHelper.c
        public void onViewPositionChanged(View r1, int r2, int r3, int r4, int r5) {
            int r6 = r1.getWidth();
            if (this.this$0.checkDrawerViewAbsoluteGravity(r1, 3) == false) goto L5;
            float r7 = r2 + r6;
        L6:
            float r8 = r7 / r6;
            this.this$0.setDrawerViewOffset(r1, r8);
            if (r8 != 0.0f) goto L9;
            int r9 = 4;
        L10:
            r1.setVisibility(r9);
            this.this$0.invalidate();
            return;
        L9:
            r9 = 0;
            goto L10
        L5:
            r7 = this.this$0.getWidth() - r2;
            goto L6
        }

        @Override // androidx.customview.widget.ViewDragHelper.c
        public void onViewReleased(View r6, float r7, float r8) {
            float r9 = this.this$0.getDrawerViewOffset(r6);
            int r0 = r6.getWidth();
            if (this.this$0.checkDrawerViewAbsoluteGravity(r6, 3) == true) goto L5;
            int r1 = this.this$0.getWidth();
            if (r7 >= 0.0f) goto L15;
        L18:
            r1 = r1 - r0;
        L19:
            int r10 = r1;
        L20:
            this.mDragger.settleCapturedViewAt(r10, r6.getTop());
            this.this$0.invalidate();
            return;
        L15:
            if (r7 != 0.0f) goto L19;
            if (r9 <= 0.5f) goto L19;
        L5:
            if (r7 > 0.0f) goto L11;
            if (r7 == 0.0f) goto L8;
        L10:
            r10 = -r0;
            goto L20
        L8:
            if (r9 <= 0.5f) goto L10;
        L11:
            r10 = 0;
            goto L20
        }

        void peekDrawer() {
            int r0 = this.mDragger.getEdgeSize();
            int r3 = 0;
            if (this.mAbsGravity != 3) goto L5;
            boolean r1 = true;
        L6:
            if (r1 == false) goto L11;
            View r4 = this.this$0.findDrawerWithGravity(3);
            if (r4 == null) goto L10;
            r3 = -r4.getWidth();
        L10:
            int r5 = r3 + r0;
        L12:
            if (r4 == null) goto L23;
            if (r1 == true) goto L15;
        L16:
            if (r1 == false) goto L18;
            return;
        L18:
            if (r4.getLeft() > r5) goto L20;
            return;
        L20:
            if (this.this$0.getDrawerLockMode(r4) != 0) goto L26;
            LayoutParams r2 = (LayoutParams) r4.getLayoutParams();
            this.mDragger.smoothSlideViewTo(r4, r5, r4.getTop());
            r2.c = true;
            this.this$0.invalidate();
            closeOtherDrawer();
            this.this$0.cancelChildViewTouch();
            return;
        L26:
            return;
        L15:
            if (r4.getLeft() < r5) goto L20;
        L23:
            return;
        L11:
            r4 = this.this$0.findDrawerWithGravity(5);
            r5 = this.this$0.getWidth() - r0;
            goto L12
        L5:
            r1 = false;
            goto L6
        }

        public void removeCallbacks() {
            this.this$0.removeCallbacks(this.mPeekRunnable);
        }

        public void setDragger(ViewDragHelper r1) {
            this.mDragger = r1;
        }

        @Override // androidx.customview.widget.ViewDragHelper.c
        public boolean tryCaptureView(View r2, int r3) {
            if (this.this$0.isDrawerView(r2) == true) goto L5;
        L9:
            return false;
        L5:
            if (this.this$0.checkDrawerViewAbsoluteGravity(r2, this.mAbsGravity) == false) goto L9;
            if (this.this$0.getDrawerLockMode(r2) != 0) goto L9;
            return true;
        }
    }

    class a implements View.OnApplyWindowInsetsListener {
        final /* synthetic */ DrawerLayout a;

        a(DrawerLayout r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnApplyWindowInsetsListener
        public WindowInsets onApplyWindowInsets(View r2, WindowInsets r3) {
            DrawerLayout r4 = (DrawerLayout) r2;
            if (r3.getSystemWindowInsetTop() <= 0) goto L5;
            boolean r0 = true;
        L6:
            r4.setChildInsets(r3, r0);
            return r3.consumeSystemWindowInsets();
        L5:
            r0 = false;
            goto L6
        }
    }

    class b extends androidx.core.view.a {
        private final Rect a;
        final /* synthetic */ DrawerLayout b;

        b(DrawerLayout r1) {
            this.b = r1;
            this.a = new Rect();
        }

        private void a(j r5, ViewGroup r6) {
            int r0 = r6.getChildCount();
            int r1 = 0;
        L3:
            if (r1 >= r0) goto L8;
            View r2 = r6.getChildAt(r1);
            if (DrawerLayout.includeChildForAccessibility(r2) == false) goto L7;
            r5.c(r2);
        L7:
            r1 = r1 + 1;
            goto L3
        }

        private void b(j r2, j r3) {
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
        }

        @Override // androidx.core.view.a
        public boolean dispatchPopulateAccessibilityEvent(View r3, AccessibilityEvent r4) {
            if (r4.getEventType() != 32) goto L12;
            List<CharSequence> r5 = r4.getText();
            View r6 = this.b.findVisibleDrawer();
            if (r6 == null) goto L13;
            int r7 = this.b.getDrawerViewAbsoluteGravity(r6);
            CharSequence r8 = this.b.getDrawerTitle(r7);
            if (r8 == null) goto L14;
            r5.add(r8);
            return true;
        L14:
            return true;
        L13:
            return true;
        L12:
            return super.dispatchPopulateAccessibilityEvent(r3, r4);
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityEvent(View r1, AccessibilityEvent r2) {
            super.onInitializeAccessibilityEvent(r1, r2);
            r2.setClassName(DrawerLayout.class.getName());
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(View r4, j r5) {
            if (DrawerLayout.CAN_HIDE_DESCENDANTS == false) goto L5;
            super.onInitializeAccessibilityNodeInfo(r4, r5);
        L9:
            r5.d0(DrawerLayout.class.getName());
            r5.l0(false);
            r5.m0(false);
            r5.U(j.a.e);
            r5.U(j.a.f);
            return;
        L5:
            j r0 = j.R(r5);
            super.onInitializeAccessibilityNodeInfo(r4, r0);
            r5.C0(r4);
            Object r1 = ViewCompat.N(r4);
            if ((r1 instanceof View) == false) goto L8;
            r5.u0((View) r1);
        L8:
            b(r5, r0);
            r0.T();
            a(r5, (ViewGroup) r4);
            goto L9
        }

        @Override // androidx.core.view.a
        public boolean onRequestSendAccessibilityEvent(ViewGroup r2, View r3, AccessibilityEvent r4) {
            if (DrawerLayout.CAN_HIDE_DESCENDANTS == true) goto L10;
            if (DrawerLayout.includeChildForAccessibility(r3) == true) goto L10;
            return false;
        L10:
            return super.onRequestSendAccessibilityEvent(r2, r3, r4);
        }
    }

    static final class c extends androidx.core.view.a {
        c() {
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(View r1, j r2) {
            super.onInitializeAccessibilityNodeInfo(r1, r2);
            if (DrawerLayout.includeChildForAccessibility(r1) == true) goto L6;
            r2.u0(null);
            return;
        }
    }

    public interface d {
        void a(@NonNull View r1);

        void b(@NonNull View r1);

        void c(int r1);

        void d(@NonNull View r1, float r2);
    }

    public static abstract class e implements d {
        public e() {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.d
        public void a(View r1) {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.d
        public void b(View r1) {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.d
        public void c(int r1) {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.d
        public void d(View r1, float r2) {
        }
    }

    static {
        THEME_ATTRS = new int[]{R.attr.colorPrimaryDark};
        LAYOUT_ATTRS = new int[]{R.attr.layout_gravity};
        CAN_HIDE_DESCENDANTS = true;
        SET_DRAWER_SHADOW_FROM_ELEVATION = true;
    }

    public DrawerLayout(@NonNull Context r2) {
        this(r2, null);
    }

    public DrawerLayout(@NonNull Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, 0);
    }

    public DrawerLayout(@NonNull Context r6, @Nullable AttributeSet r7, int r8) {
        super(r6, r7, r8);
        this.mChildAccessibilityDelegate = new c();
        this.mScrimColor = -1728053248;
        this.mScrimPaint = new Paint();
        this.mFirstLayout = true;
        this.mLockModeLeft = 3;
        this.mLockModeRight = 3;
        this.mLockModeStart = 3;
        this.mLockModeEnd = 3;
        this.mShadowStart = null;
        this.mShadowEnd = null;
        this.mShadowLeft = null;
        this.mShadowRight = null;
        setDescendantFocusability(262144);
        float r0 = getResources().getDisplayMetrics().density;
        this.mMinDrawerMargin = (int) ((64.0f * r0) + 0.5f);
        float r1 = 400.0f * r0;
        ViewDragCallback r2 = new ViewDragCallback(this, 3);
        this.mLeftCallback = r2;
        ViewDragCallback r9 = new ViewDragCallback(this, 5);
        this.mRightCallback = r9;
        ViewDragHelper r4 = ViewDragHelper.create(this, 1.0f, r2);
        this.mLeftDragger = r4;
        r4.setEdgeTrackingEnabled(1);
        r4.setMinVelocity(r1);
        r2.setDragger(r4);
        ViewDragHelper r3 = ViewDragHelper.create(this, 1.0f, r9);
        this.mRightDragger = r3;
        r3.setEdgeTrackingEnabled(2);
        r3.setMinVelocity(r1);
        r9.setDragger(r3);
        setFocusableInTouchMode(true);
        ViewCompat.J0(this, 1);
        ViewCompat.x0(this, new b(this));
        setMotionEventSplittingEnabled(false);
        if (ViewCompat.D(this) == false) goto L10;
        setOnApplyWindowInsetsListener(new a(this));
        setSystemUiVisibility(1280);
        TypedArray r10 = r6.obtainStyledAttributes(THEME_ATTRS);
        this.mStatusBarBackground = r10.getDrawable(0);     // Catch: Throwable -> L7
        r10.recycle();
    L7:
        th = move-exception;
        r10.recycle();
        throw th;
    L10:
        this.mDrawerElevation = r0 * 10.0f;
        this.mNonDrawerViews = new ArrayList();
    }

    private boolean dispatchTransformedGenericPointerEvent(MotionEvent r4, View r5) {
        if (r5.getMatrix().isIdentity() == true) goto L5;
        MotionEvent r6 = getTransformedMotionEvent(r4, r5);
        boolean r7 = r5.dispatchGenericMotionEvent(r6);
        r6.recycle();
        return r7;
    L5:
        float r0 = getScrollX() - r5.getLeft();
        float r1 = getScrollY() - r5.getTop();
        r4.offsetLocation(r0, r1);
        boolean r8 = r5.dispatchGenericMotionEvent(r4);
        r4.offsetLocation(-r0, -r1);
        return r8;
    }

    private MotionEvent getTransformedMotionEvent(MotionEvent r4, View r5) {
        float r0 = getScrollX() - r5.getLeft();
        float r1 = getScrollY() - r5.getTop();
        MotionEvent r6 = MotionEvent.obtain(r4);
        r6.offsetLocation(r0, r1);
        Matrix r7 = r5.getMatrix();
        if (r7.isIdentity() == false) goto L5;
    L8:
        return r6;
    L5:
        if (this.mChildInvertedMatrix != null) goto L7;
        this.mChildInvertedMatrix = new Matrix();
    L7:
        r7.invert(this.mChildInvertedMatrix);
        r6.transform(this.mChildInvertedMatrix);
        goto L8
    }

    static String gravityToString(int r2) {
        if ((r2 & 3) != 3) goto L7;
        return "LEFT";
    L7:
        if ((r2 & 5) != 5) goto L11;
        return "RIGHT";
    L11:
        return Integer.toHexString(r2);
    }

    private static boolean hasOpaqueBackground(View r2) {
        Drawable r3 = r2.getBackground();
        if (r3 != null) goto L5;
        return false;
    L5:
        if (r3.getOpacity() != (-1)) goto L9;
        return true;
    L9:
        return false;
    }

    private boolean hasPeekingDrawer() {
        int r0 = getChildCount();
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L9;
        if (((LayoutParams) getChildAt(r2).getLayoutParams()).c == true) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    private boolean hasVisibleDrawer() {
        if (findVisibleDrawer() == null) goto L5;
        return true;
    L5:
        return false;
    }

    static boolean includeChildForAccessibility(View r2) {
        if (ViewCompat.E(r2) != 4) goto L5;
    L7:
        return false;
    L5:
        if (ViewCompat.E(r2) == 2) goto L7;
        return true;
    }

    private boolean isInBoundsOfChild(float r2, float r3, View r4) {
        if (this.mChildHitRect != null) goto L5;
        this.mChildHitRect = new Rect();
    L5:
        r4.getHitRect(this.mChildHitRect);
        return this.mChildHitRect.contains((int) r2, (int) r3);
    }

    private boolean mirror(Drawable r2, int r3) {
        if (r2 != null) goto L4;
        return false;
    L4:
        if (androidx.core.graphics.drawable.a.h(r2) == false) goto L10;
        androidx.core.graphics.drawable.a.m(r2, r3);
        return true;
    L10:
        return false;
    }

    private Drawable resolveLeftShadow() {
        int r0 = ViewCompat.G(this);
        if (r0 != 0) goto L8;
        Drawable r1 = this.mShadowStart;
        if (r1 == null) goto L13;
        mirror(r1, r0);
        return this.mShadowStart;
    L13:
        return this.mShadowLeft;
    L8:
        Drawable r2 = this.mShadowEnd;
        if (r2 == null) goto L13;
        mirror(r2, r0);
        return this.mShadowEnd;
    }

    private Drawable resolveRightShadow() {
        int r0 = ViewCompat.G(this);
        if (r0 != 0) goto L8;
        Drawable r1 = this.mShadowEnd;
        if (r1 == null) goto L13;
        mirror(r1, r0);
        return this.mShadowEnd;
    L13:
        return this.mShadowRight;
    L8:
        Drawable r2 = this.mShadowStart;
        if (r2 == null) goto L13;
        mirror(r2, r0);
        return this.mShadowStart;
    }

    private void resolveShadowDrawables() {
        if (SET_DRAWER_SHADOW_FROM_ELEVATION == false) goto L5;
        return;
    L5:
        this.mShadowLeftResolved = resolveLeftShadow();
        this.mShadowRightResolved = resolveRightShadow();
    }

    private void updateChildrenImportantForAccessibility(View r5, boolean r6) {
        int r0 = getChildCount();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L13;
        View r2 = getChildAt(r1);
        if (r6 == false) goto L7;
    L8:
        if (r6 == false) goto L11;
        if (r2 != r5) goto L11;
    L10:
        int r3 = 1;
    L12:
        ViewCompat.J0(r2, r3);
        r1 = r1 + 1;
    L11:
        r3 = 4;
        goto L12
    L7:
        if (isDrawerView(r2) == false) goto L10;
    }

    public void addDrawerListener(@NonNull d r2) {
        if (r2 != null) goto L5;
        return;
    L5:
        if (this.mListeners != null) goto L7;
        this.mListeners = new ArrayList();
    L7:
        this.mListeners.add(r2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> r7, int r8, int r9) {
        if (getDescendantFocusability() != 393216) goto L5;
        return;
    L5:
        int r0 = getChildCount();
        int r1 = 0;
        int r2 = 0;
        boolean r3 = false;
    L6:
        if (r2 >= r0) goto L14;
        View r4 = getChildAt(r2);
        if (isDrawerView(r4) == true) goto L10;
        this.mNonDrawerViews.add(r4);
    L13:
        r2 = r2 + 1;
        goto L6
    L10:
        if (isDrawerOpen(r4) == false) goto L13;
        r4.addFocusables(r7, r8, r9);
        r3 = true;
        goto L13
    L14:
        if (r3 == true) goto L21;
        int r5 = this.mNonDrawerViews.size();
    L16:
        if (r1 >= r5) goto L21;
        View r6 = this.mNonDrawerViews.get(r1);
        if (r6.getVisibility() != 0) goto L20;
        r6.addFocusables(r7, r8, r9);
    L20:
        r1 = r1 + 1;
    L21:
        this.mNonDrawerViews.clear();
    }

    @Override // android.view.ViewGroup
    public void addView(View r1, int r2, ViewGroup.LayoutParams r3) {
        super.addView(r1, r2, r3);
        if (findOpenDrawer() == null) goto L5;
    L8:
        int r4 = 4;
    L9:
        ViewCompat.J0(r1, r4);
        if (CAN_HIDE_DESCENDANTS == true) goto L13;
        ViewCompat.x0(r1, this.mChildAccessibilityDelegate);
        return;
    L13:
        return;
    L5:
        if (isDrawerView(r1) == true) goto L8;
        r4 = 1;
        goto L9
    }

    void cancelChildViewTouch() {
        if (this.mChildrenCanceledTouch == true) goto L10;
        long r3 = SystemClock.uptimeMillis();
        MotionEvent r0 = MotionEvent.obtain(r3, r3, 3, 0.0f, 0.0f, 0);
        int r1 = getChildCount();
        int r2 = 0;
    L5:
        if (r2 >= r1) goto L7;
        getChildAt(r2).dispatchTouchEvent(r0);
        r2 = r2 + 1;
        goto L5
    L7:
        r0.recycle();
        this.mChildrenCanceledTouch = true;
        return;
    }

    boolean checkDrawerViewAbsoluteGravity(View r1, int r2) {
        if ((getDrawerViewAbsoluteGravity(r1) & r2) != r2) goto L5;
        return true;
    L5:
        return false;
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

    public void closeDrawer(int r2) {
        closeDrawer(r2, true);
    }

    public void closeDrawer(int r3, boolean r4) {
        View r0 = findDrawerWithGravity(r3);
        if (r0 == null) goto L7;
        closeDrawer(r0, r4);
        return;
    L7:
        throw new IllegalArgumentException("No drawer view found with gravity " + gravityToString(r3));
    }

    public void closeDrawer(@NonNull View r2) {
        closeDrawer(r2, true);
    }

    public void closeDrawer(@NonNull View r5, boolean r6) {
        if (isDrawerView(r5) == false) goto L18;
        LayoutParams r0 = (LayoutParams) r5.getLayoutParams();
        if (this.mFirstLayout == false) goto L8;
        r0.b = 0.0f;
        r0.d = 0;
    L15:
        invalidate();
        return;
    L8:
        if (r6 == false) goto L14;
        r0.d |= 4;
        if (checkDrawerViewAbsoluteGravity(r5, 3) == false) goto L12;
        ViewDragHelper r7 = this.mLeftDragger;
        int r1 = -r5.getWidth();
    L13:
        r7.smoothSlideViewTo(r5, r1, r5.getTop());
        goto L15
    L12:
        r7 = this.mRightDragger;
        r1 = getWidth();
        goto L13
    L14:
        moveDrawerToOffset(r5, 0.0f);
        updateDrawerState(r0.a, 0, r5);
        r5.setVisibility(4);
        goto L15
    L18:
        throw new IllegalArgumentException("View " + r5 + " is not a sliding drawer");
    }

    public void closeDrawers() {
        closeDrawers(false);
    }

    void closeDrawers(boolean r10) {
        int r0 = getChildCount();
        int r2 = 0;
        boolean r3 = false;
    L3:
        if (r2 >= r0) goto L16;
        View r4 = getChildAt(r2);
        LayoutParams r5 = (LayoutParams) r4.getLayoutParams();
        if (isDrawerView(r4) == false) goto L15;
        if (r10 == true) goto L8;
    L10:
        int r6 = r4.getWidth();
        if (checkDrawerViewAbsoluteGravity(r4, 3) == false) goto L13;
        boolean r7 = this.mLeftDragger.smoothSlideViewTo(r4, -r6, r4.getTop());
    L14:
        r3 = r3 | r7;
        r5.c = false;
        goto L15
    L13:
        r7 = this.mRightDragger.smoothSlideViewTo(r4, getWidth(), r4.getTop());
        goto L14
    L8:
        if (r5.c == true) goto L10;
    L15:
        r2 = r2 + 1;
        goto L3
    L16:
        this.mLeftCallback.removeCallbacks();
        this.mRightCallback.removeCallbacks();
        if (r3 == false) goto L24;
        invalidate();
        return;
    }

    @Override // android.view.View
    public void computeScroll() {
        int r0 = getChildCount();
        float r1 = 0.0f;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L5;
        r1 = Math.max(r1, ((LayoutParams) getChildAt(r2).getLayoutParams()).b);
        r2 = r2 + 1;
        goto L3
    L5:
        this.mScrimOpacity = r1;
        boolean r3 = this.mLeftDragger.continueSettling(true);
        boolean r4 = this.mRightDragger.continueSettling(true);
        if (r3 == true) goto L8;
        if (r4 == true) goto L8;
        return;
    L8:
        ViewCompat.o0(this);
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent r7) {
        if ((r7.getSource() & 2) == 0) goto L25;
        if (r7.getAction() == 10) goto L25;
        if (this.mScrimOpacity <= 0.0f) goto L25;
        int r0 = getChildCount();
        if (r0 == 0) goto L22;
        float r1 = r7.getX();
        float r2 = r7.getY();
        int r3 = r0 - 1;
    L12:
        if (r3 < 0) goto L31;
        View r4 = getChildAt(r3);
        if (isInBoundsOfChild(r1, r2, r4) == false) goto L21;
        if (isContentView(r4) == true) goto L21;
        if (dispatchTransformedGenericPointerEvent(r7, r4) == false) goto L21;
        return true;
    L21:
        r3 = r3 - 1;
        goto L12
    L31:
        return false;
    L22:
        return false;
    L25:
        return super.dispatchGenericMotionEvent(r7);
    }

    void dispatchOnDrawerClosed(View r4) {
        LayoutParams r0 = (LayoutParams) r4.getLayoutParams();
        if ((r0.d & 1) != 1) goto L16;
        r0.d = 0;
        List<d> r1 = this.mListeners;
        if (r1 == null) goto L9;
        int r2 = r1.size() - 1;
    L7:
        if (r2 < 0) goto L9;
        this.mListeners.get(r2).b(r4);
        r2 = r2 - 1;
    L9:
        updateChildrenImportantForAccessibility(r4, false);
        if (hasWindowFocus() == false) goto L17;
        View r5 = getRootView();
        if (r5 == null) goto L18;
        r5.sendAccessibilityEvent(32);
        return;
    L18:
        return;
    L17:
        return;
    }

    void dispatchOnDrawerOpened(View r4) {
        LayoutParams r0 = (LayoutParams) r4.getLayoutParams();
        if ((r0.d & 1) != 0) goto L14;
        r0.d = 1;
        List<d> r1 = this.mListeners;
        if (r1 == null) goto L9;
        int r2 = r1.size() - 1;
    L7:
        if (r2 < 0) goto L9;
        this.mListeners.get(r2).a(r4);
        r2 = r2 - 1;
    L9:
        updateChildrenImportantForAccessibility(r4, true);
        if (hasWindowFocus() == false) goto L15;
        sendAccessibilityEvent(32);
        return;
    L15:
        return;
    }

    void dispatchOnDrawerSlide(View r3, float r4) {
        List<d> r0 = this.mListeners;
        if (r0 == null) goto L7;
        int r1 = r0.size() - 1;
    L5:
        if (r1 < 0) goto L9;
        this.mListeners.get(r1).d(r3, r4);
        r1 = r1 - 1;
        goto L5
    L9:
        return;
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas r15, View r16, long r17) {
        int r3 = getHeight();
        boolean r4 = isContentView(r16);
        int r5 = getWidth();
        int r6 = r15.save();
        int r8 = 0;
        if (r4 == false) goto L27;
        int r9 = getChildCount();
        int r10 = 0;
        int r11 = 0;
    L5:
        if (r10 >= r9) goto L26;
        View r12 = getChildAt(r10);
        if (r12 == r16) goto L25;
        if (r12.getVisibility() != 0) goto L25;
        if (hasOpaqueBackground(r12) == false) goto L25;
        if (isDrawerView(r12) == false) goto L25;
        if (r12.getHeight() < r3) goto L25;
        if (checkDrawerViewAbsoluteGravity(r12, 3) == false) goto L22;
        int r13 = r12.getRight();
        if (r13 <= r11) goto L25;
        r11 = r13;
        goto L25
    L22:
        int r14 = r12.getLeft();
        if (r14 >= r5) goto L25;
        r5 = r14;
    L25:
        r10 = r10 + 1;
        goto L5
    L26:
        r15.clipRect(r11, 0, r5, getHeight());
        r8 = r11;
    L27:
        boolean r18 = super.drawChild(r15, r16, r17);
        r15.restoreToCount(r6);
        float r7 = this.mScrimOpacity;
        if (r7 <= 0.0f) goto L32;
        if (r4 == false) goto L32;
        int r2 = this.mScrimColor;
        this.mScrimPaint.setColor((r2 & 16777215) | (((int) ((((-16777216) & r2) >>> 24) * r7)) << 24));
        r15.drawRect(r8, 0.0f, r5, getHeight(), this.mScrimPaint);
    L42:
        return r18;
    L32:
        if (this.mShadowLeftResolved == null) goto L38;
        if (checkDrawerViewAbsoluteGravity(r16, 3) == false) goto L38;
        int r19 = this.mShadowLeftResolved.getIntrinsicWidth();
        int r20 = r16.getRight();
        float r21 = Math.max(0.0f, Math.min(r20 / this.mLeftDragger.getEdgeSize(), 1.0f));
        this.mShadowLeftResolved.setBounds(r20, r16.getTop(), r19 + r20, r16.getBottom());
        this.mShadowLeftResolved.setAlpha((int) (r21 * 255.0f));
        Drawable r22 = this.mShadowLeftResolved;
    L36:
        r22.draw(r15);
    L38:
        if (this.mShadowRightResolved == null) goto L42;
        if (checkDrawerViewAbsoluteGravity(r16, 5) == false) goto L42;
        int r23 = this.mShadowRightResolved.getIntrinsicWidth();
        int r24 = r16.getLeft();
        float r25 = Math.max(0.0f, Math.min((getWidth() - r24) / this.mRightDragger.getEdgeSize(), 1.0f));
        this.mShadowRightResolved.setBounds(r24 - r23, r16.getTop(), r24, r16.getBottom());
        this.mShadowRightResolved.setAlpha((int) (r25 * 255.0f));
        r22 = this.mShadowRightResolved;
        goto L36
    }

    View findDrawerWithGravity(int r5) {
        int r6 = r.b(r5, ViewCompat.G(this)) & 7;
        int r0 = getChildCount();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L8;
        View r2 = getChildAt(r1);
        if ((getDrawerViewAbsoluteGravity(r2) & 7) == r6) goto L6;
        r1 = r1 + 1;
        goto L3
    L6:
        return r2;
    L8:
        return null;
    }

    View findOpenDrawer() {
        int r0 = getChildCount();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L8;
        View r2 = getChildAt(r1);
        if ((((LayoutParams) r2.getLayoutParams()).d & 1) == 1) goto L6;
        r1 = r1 + 1;
        goto L3
    L6:
        return r2;
    L8:
        return null;
    }

    View findVisibleDrawer() {
        int r0 = getChildCount();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L10;
        View r2 = getChildAt(r1);
        if (isDrawerView(r2) == false) goto L9;
        if (isDrawerVisible(r2) == false) goto L9;
        return r2;
    L9:
        r1 = r1 + 1;
        goto L3
    L10:
        return null;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet r3) {
        return new LayoutParams(getContext(), r3);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams r2) {
        if ((r2 instanceof LayoutParams) == false) goto L6;
        return new LayoutParams((LayoutParams) r2);
    L6:
        if ((r2 instanceof ViewGroup.MarginLayoutParams) == false) goto L9;
        return new LayoutParams((ViewGroup.MarginLayoutParams) r2);
    L9:
        return new LayoutParams(r2);
    }

    public float getDrawerElevation() {
        if (SET_DRAWER_SHADOW_FROM_ELEVATION == true) goto L5;
        return 0.0f;
    L5:
        return this.mDrawerElevation;
    }

    public int getDrawerLockMode(int r4) {
        int r0 = ViewCompat.G(this);
        if (r4 != 3) goto L5;
        int r5 = this.mLockModeLeft;
        if (r5 == 3) goto L38;
        return r5;
    L38:
        if (r0 != 0) goto L40;
        int r6 = this.mLockModeStart;
    L41:
        if (r6 == 3) goto L47;
        return r6;
    L47:
        return 0;
    L40:
        r6 = this.mLockModeEnd;
        goto L41
    L5:
        if (r4 != 5) goto L7;
        int r7 = this.mLockModeRight;
        if (r7 == 3) goto L30;
        return r7;
    L30:
        if (r0 != 0) goto L32;
        int r8 = this.mLockModeEnd;
    L33:
        if (r8 == 3) goto L46;
        return r8;
    L46:
        return 0;
    L32:
        r8 = this.mLockModeStart;
        goto L33
    L7:
        if (r4 != 8388611) goto L9;
        int r9 = this.mLockModeStart;
        if (r9 == 3) goto L22;
        return r9;
    L22:
        if (r0 != 0) goto L24;
        int r10 = this.mLockModeLeft;
    L25:
        if (r10 == 3) goto L45;
        return r10;
    L45:
        return 0;
    L24:
        r10 = this.mLockModeRight;
        goto L25
    L9:
        if (r4 != 8388613) goto L48;
        int r11 = this.mLockModeEnd;
        if (r11 == 3) goto L14;
        return r11;
    L14:
        if (r0 != 0) goto L16;
        int r12 = this.mLockModeRight;
    L17:
        if (r12 == 3) goto L43;
        return r12;
    L43:
        return 0;
    L16:
        r12 = this.mLockModeLeft;
        goto L17
    L48:
        return 0;
    }

    public int getDrawerLockMode(@NonNull View r4) {
        if (isDrawerView(r4) == false) goto L7;
        return getDrawerLockMode(((LayoutParams) r4.getLayoutParams()).a);
    L7:
        throw new IllegalArgumentException("View " + r4 + " is not a drawer");
    }

    @Nullable
    public CharSequence getDrawerTitle(int r2) {
        int r3 = r.b(r2, ViewCompat.G(this));
        if (r3 != 3) goto L7;
        return this.mTitleLeft;
    L7:
        if (r3 == 5) goto L9;
        return null;
    L9:
        return this.mTitleRight;
    }

    int getDrawerViewAbsoluteGravity(View r2) {
        return r.b(((LayoutParams) r2.getLayoutParams()).a, ViewCompat.G(this));
    }

    float getDrawerViewOffset(View r1) {
        return ((LayoutParams) r1.getLayoutParams()).b;
    }

    @Nullable
    public Drawable getStatusBarBackgroundDrawable() {
        return this.mStatusBarBackground;
    }

    boolean isContentView(View r1) {
        if (((LayoutParams) r1.getLayoutParams()).a != 0) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isDrawerOpen(int r1) {
        View r2 = findDrawerWithGravity(r1);
        if (r2 != null) goto L5;
        return false;
    L5:
        return isDrawerOpen(r2);
    }

    public boolean isDrawerOpen(@NonNull View r4) {
        if (isDrawerView(r4) == false) goto L10;
        if ((((LayoutParams) r4.getLayoutParams()).d & 1) == 1) goto L11;
        return false;
    L11:
        return true;
    L10:
        throw new IllegalArgumentException("View " + r4 + " is not a drawer");
    }

    boolean isDrawerView(View r3) {
        int r4 = r.b(((LayoutParams) r3.getLayoutParams()).a, ViewCompat.G(r3));
        if ((r4 & 3) == 0) goto L6;
        return true;
    L6:
        if ((r4 & 5) == 0) goto L8;
        return true;
    L8:
        return false;
    }

    public boolean isDrawerVisible(int r1) {
        View r2 = findDrawerWithGravity(r1);
        if (r2 != null) goto L5;
        return false;
    L5:
        return isDrawerVisible(r2);
    }

    public boolean isDrawerVisible(@NonNull View r4) {
        if (isDrawerView(r4) == false) goto L10;
        if (((LayoutParams) r4.getLayoutParams()).b <= 0.0f) goto L7;
        return true;
    L7:
        return false;
    L10:
        throw new IllegalArgumentException("View " + r4 + " is not a drawer");
    }

    void moveDrawerToOffset(View r3, float r4) {
        float r0 = getDrawerViewOffset(r3);
        float r1 = r3.getWidth();
        int r2 = ((int) (r1 * r4)) - ((int) (r0 * r1));
        if (checkDrawerViewAbsoluteGravity(r3, 3) == true) goto L6;
        r2 = -r2;
    L6:
        r3.offsetLeftAndRight(r2);
        setDrawerViewOffset(r3, r4);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mFirstLayout = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mFirstLayout = true;
    }

    @Override // android.view.View
    public void onDraw(Canvas r5) {
        super.onDraw(r5);
        if (this.mDrawStatusBarBackground == true) goto L5;
        return;
    L5:
        if (this.mStatusBarBackground == null) goto L14;
        Object r0 = this.mLastInsets;
        if (r0 == null) goto L9;
        int r1 = ((WindowInsets) r0).getSystemWindowInsetTop();
    L10:
        if (r1 <= 0) goto L15;
        this.mStatusBarBackground.setBounds(0, 0, getWidth(), r1);
        this.mStatusBarBackground.draw(r5);
        return;
    L15:
        return;
    L9:
        r1 = 0;
        goto L10
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent r7) {
        int r0 = r7.getActionMasked();
        boolean r1 = this.mLeftDragger.shouldInterceptTouchEvent(r7) | this.mRightDragger.shouldInterceptTouchEvent(r7);
        if (r0 == 0) goto L14;
        if (r0 != 1) goto L6;
    L12:
        closeDrawers(true);
        this.mDisallowInterceptRequested = false;
        this.mChildrenCanceledTouch = false;
    L13:
        boolean r8 = false;
    L23:
        if (r1 == true) goto L32;
        if (r8 == false) goto L26;
        return true;
    L26:
        if (hasPeekingDrawer() == false) goto L28;
        return true;
    L28:
        if (this.mChildrenCanceledTouch == true) goto L35;
        return false;
    L35:
        return true;
    L32:
        return true;
    L6:
        if (r0 == 2) goto L10;
        if (r0 == 3) goto L12;
    L10:
        if (this.mLeftDragger.checkTouchSlop(3) == false) goto L13;
        this.mLeftCallback.removeCallbacks();
        this.mRightCallback.removeCallbacks();
        goto L13
    L14:
        float r2 = r7.getX();
        float r9 = r7.getY();
        this.mInitialMotionX = r2;
        this.mInitialMotionY = r9;
        if (this.mScrimOpacity <= 0.0f) goto L21;
        View r10 = this.mLeftDragger.findTopChildUnder((int) r2, (int) r9);
        if (r10 == null) goto L21;
        if (isContentView(r10) == false) goto L21;
        r8 = true;
    L22:
        this.mDisallowInterceptRequested = false;
        this.mChildrenCanceledTouch = false;
    L21:
        r8 = false;
        goto L22
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int r2, KeyEvent r3) {
        if (r2 != 4) goto L9;
        if (hasVisibleDrawer() == false) goto L9;
        r3.startTracking();
        return true;
    L9:
        return super.onKeyDown(r2, r3);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int r2, KeyEvent r3) {
        if (r2 != 4) goto L14;
        View r4 = findVisibleDrawer();
        if (r4 != null) goto L7;
    L9:
        if (r4 == null) goto L11;
        return true;
    L11:
        return false;
    L7:
        if (getDrawerLockMode(r4) != 0) goto L9;
        closeDrawers();
        goto L9
    L14:
        return super.onKeyUp(r2, r3);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        this.mInLayout = true;
        int r2 = r20 - r18;
        int r3 = getChildCount();
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L42;
        View r6 = getChildAt(r5);
        if (r6.getVisibility() == 8) goto L41;
        LayoutParams r7 = (LayoutParams) r6.getLayoutParams();
        if (isContentView(r6) == false) goto L10;
        int r8 = ((ViewGroup.MarginLayoutParams) r7).leftMargin;
        r6.layout(r8, ((ViewGroup.MarginLayoutParams) r7).topMargin, r6.getMeasuredWidth() + r8, ((ViewGroup.MarginLayoutParams) r7).topMargin + r6.getMeasuredHeight());
        goto L41
    L10:
        int r9 = r6.getMeasuredWidth();
        int r10 = r6.getMeasuredHeight();
        if (checkDrawerViewAbsoluteGravity(r6, 3) == false) goto L13;
        float r11 = r9;
        int r12 = (-r9) + ((int) (r7.b * r11));
        float r13 = (r9 + r12) / r11;
    L15:
        if (r13 == r7.b) goto L17;
        boolean r14 = true;
    L18:
        int r15 = r7.a & 112;
        if (r15 != 16) goto L21;
        int r16 = r21 - r19;
        int r110 = (r16 - r10) / 2;
        int r111 = ((ViewGroup.MarginLayoutParams) r7).topMargin;
        if (r110 >= r111) goto L28;
        r110 = r111;
    L31:
        r6.layout(r12, r110, r9 + r12, r10 + r110);
    L32:
        if (r14 == false) goto L35;
        setDrawerViewOffset(r6, r13);
    L35:
        if (r7.b <= 0.0f) goto L37;
        int r1 = 0;
    L39:
        if (r6.getVisibility() == r1) goto L41;
        r6.setVisibility(r1);
        goto L41
    L37:
        r1 = 4;
        goto L39
    L28:
        int r112 = r110 + r10;
        int r4 = ((ViewGroup.MarginLayoutParams) r7).bottomMargin;
        if (r112 <= (r16 - r4)) goto L31;
        r110 = (r16 - r4) - r10;
        goto L31
    L21:
        if (r15 == 80) goto L24;
        int r113 = ((ViewGroup.MarginLayoutParams) r7).topMargin;
        int r22 = r9 + r12;
        int r23 = r10 + r113;
    L23:
        r6.layout(r12, r113, r22, r23);
        goto L32
    L24:
        int r24 = r21 - r19;
        r113 = (r24 - ((ViewGroup.MarginLayoutParams) r7).bottomMargin) - r6.getMeasuredHeight();
        r22 = r9 + r12;
        r23 = r24 - ((ViewGroup.MarginLayoutParams) r7).bottomMargin;
        goto L23
    L17:
        r14 = false;
        goto L18
    L13:
        float r114 = r9;
        int r115 = r2 - ((int) (r7.b * r114));
        r13 = (r2 - r115) / r114;
        r12 = r115;
    L41:
        r5 = r5 + 1;
        goto L3
    L42:
        this.mInLayout = false;
        this.mFirstLayout = false;
    }

    @Override // android.view.View
    @SuppressLint({"WrongConstant"})
    protected void onMeasure(int r18, int r19) {
        int r1 = View.MeasureSpec.getMode(r18);
        int r2 = View.MeasureSpec.getMode(r19);
        int r3 = View.MeasureSpec.getSize(r18);
        int r4 = View.MeasureSpec.getSize(r19);
        if (r1 != 1073741824) goto L6;
        if (r2 != 1073741824) goto L6;
    L16:
        setMeasuredDimension(r3, r4);
        int r5 = 0;
        if (this.mLastInsets != null) goto L19;
    L21:
        boolean r6 = false;
    L22:
        int r7 = ViewCompat.G(this);
        int r8 = getChildCount();
        int r9 = 0;
        boolean r10 = false;
        boolean r11 = false;
    L23:
        if (r9 >= r8) goto L71;
        View r12 = getChildAt(r9);
        if (r12.getVisibility() == 8) goto L68;
        LayoutParams r13 = (LayoutParams) r12.getLayoutParams();
        if (r6 == false) goto L43;
        int r15 = r.b(r13.a, r7);
        boolean r16 = ViewCompat.D(r12);
        WindowInsets r14 = (WindowInsets) this.mLastInsets;
        if (r16 == false) goto L37;
        if (r15 != 3) goto L33;
        r14 = r14.replaceSystemWindowInsets(r14.getSystemWindowInsetLeft(), r14.getSystemWindowInsetTop(), r5, r14.getSystemWindowInsetBottom());
    L35:
        r12.dispatchApplyWindowInsets(r14);
        goto L43
    L33:
        if (r15 != 5) goto L35;
        r14 = r14.replaceSystemWindowInsets(r5, r14.getSystemWindowInsetTop(), r14.getSystemWindowInsetRight(), r14.getSystemWindowInsetBottom());
        goto L35
    L37:
        if (r15 != 3) goto L39;
        r14 = r14.replaceSystemWindowInsets(r14.getSystemWindowInsetLeft(), r14.getSystemWindowInsetTop(), r5, r14.getSystemWindowInsetBottom());
    L41:
        ((ViewGroup.MarginLayoutParams) r13).leftMargin = r14.getSystemWindowInsetLeft();
        ((ViewGroup.MarginLayoutParams) r13).topMargin = r14.getSystemWindowInsetTop();
        ((ViewGroup.MarginLayoutParams) r13).rightMargin = r14.getSystemWindowInsetRight();
        ((ViewGroup.MarginLayoutParams) r13).bottomMargin = r14.getSystemWindowInsetBottom();
        goto L43
    L39:
        if (r15 != 5) goto L41;
        r14 = r14.replaceSystemWindowInsets(r5, r14.getSystemWindowInsetTop(), r14.getSystemWindowInsetRight(), r14.getSystemWindowInsetBottom());
    L43:
        if (isContentView(r12) == false) goto L47;
        r12.measure(View.MeasureSpec.makeMeasureSpec((r3 - ((ViewGroup.MarginLayoutParams) r13).leftMargin) - ((ViewGroup.MarginLayoutParams) r13).rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec((r4 - ((ViewGroup.MarginLayoutParams) r13).topMargin) - ((ViewGroup.MarginLayoutParams) r13).bottomMargin, 1073741824));
        goto L68
    L47:
        if (isDrawerView(r12) == false) goto L70;
        if (SET_DRAWER_SHADOW_FROM_ELEVATION == false) goto L53;
        float r17 = ViewCompat.A(r12);
        float r110 = this.mDrawerElevation;
        if (r17 == r110) goto L53;
        ViewCompat.G0(r12, r110);
    L53:
        int r20 = getDrawerViewAbsoluteGravity(r12) & 7;
        if (r20 != 3) goto L56;
        boolean r111 = true;
    L57:
        if (r111 == false) goto L59;
        if (r10 == false) goto L59;
    L63:
        throw new IllegalStateException("Child drawer has absolute gravity " + gravityToString(r20) + " but this DrawerLayout already has a drawer view along that edge");
    L59:
        if (r111 == true) goto L64;
        if (r11 == true) goto L63;
    L64:
        if (r111 == false) goto L66;
        r10 = true;
    L67:
        r12.measure(ViewGroup.getChildMeasureSpec(r18, (this.mMinDrawerMargin + ((ViewGroup.MarginLayoutParams) r13).leftMargin) + ((ViewGroup.MarginLayoutParams) r13).rightMargin, ((ViewGroup.MarginLayoutParams) r13).width), ViewGroup.getChildMeasureSpec(r19, ((ViewGroup.MarginLayoutParams) r13).topMargin + ((ViewGroup.MarginLayoutParams) r13).bottomMargin, ((ViewGroup.MarginLayoutParams) r13).height));
        goto L68
    L66:
        r11 = true;
        goto L67
    L56:
        r111 = false;
        goto L57
    L70:
        throw new IllegalStateException("Child " + r12 + " at index " + r9 + " does not have a valid layout_gravity - must be Gravity.LEFT, Gravity.RIGHT or Gravity.NO_GRAVITY");
    L68:
        r9 = r9 + 1;
        r5 = 0;
        goto L23
    L71:
        return;
    L19:
        if (ViewCompat.D(this) == false) goto L21;
        r6 = true;
    L6:
        if (isInEditMode() == false) goto L73;
        if (r1 == Integer.MIN_VALUE) goto L12;
        if (r1 != 0) goto L12;
        r3 = 300;
    L12:
        if (r2 == Integer.MIN_VALUE) goto L16;
        if (r2 != 0) goto L16;
        r4 = 300;
        goto L16
    L73:
        throw new IllegalArgumentException("DrawerLayout must be measured with MeasureSpec.EXACTLY.");
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable r4) {
        if ((r4 instanceof SavedState) == true) goto L6;
        super.onRestoreInstanceState(r4);
        return;
    L6:
        SavedState r5 = (SavedState) r4;
        super.onRestoreInstanceState(r5.getSuperState());
        int r0 = r5.openDrawerGravity;
        if (r0 == 0) goto L11;
        View r1 = findDrawerWithGravity(r0);
        if (r1 == null) goto L11;
        openDrawer(r1);
    L11:
        int r2 = r5.lockModeLeft;
        if (r2 == 3) goto L14;
        setDrawerLockMode(r2, 3);
    L14:
        int r3 = r5.lockModeRight;
        if (r3 == 3) goto L17;
        setDrawerLockMode(r3, 5);
    L17:
        int r6 = r5.lockModeStart;
        if (r6 == 3) goto L20;
        setDrawerLockMode(r6, 8388611);
    L20:
        int r7 = r5.lockModeEnd;
        if (r7 == 3) goto L24;
        setDrawerLockMode(r7, 8388613);
        return;
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int r1) {
        resolveShadowDrawables();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState r1 = new SavedState(super.onSaveInstanceState());
        int r0 = getChildCount();
        int r3 = 0;
    L3:
        if (r3 >= r0) goto L17;
        LayoutParams r4 = (LayoutParams) getChildAt(r3).getLayoutParams();
        int r5 = r4.d;
        boolean r6 = true;
        if (r5 != 1) goto L7;
        boolean r7 = true;
    L9:
        if (r5 == 2) goto L12;
        r6 = false;
    L12:
        if (r7 == true) goto L16;
        if (r6 == true) goto L16;
        r3 = r3 + 1;
    L16:
        r1.openDrawerGravity = r4.a;
        goto L17
    L7:
        r7 = false;
    L17:
        r1.lockModeLeft = this.mLockModeLeft;
        r1.lockModeRight = this.mLockModeRight;
        r1.lockModeStart = this.mLockModeStart;
        r1.lockModeEnd = this.mLockModeEnd;
        return r1;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent r7) {
        this.mLeftDragger.processTouchEvent(r7);
        this.mRightDragger.processTouchEvent(r7);
        int r0 = r7.getAction() & 255;
        if (r0 == 0) goto L23;
        if (r0 != 1) goto L6;
        float r1 = r7.getX();
        float r8 = r7.getY();
        View r3 = this.mLeftDragger.findTopChildUnder((int) r1, (int) r8);
        if (r3 != null) goto L12;
    L21:
        boolean r9 = true;
    L22:
        closeDrawers(r9);
        this.mDisallowInterceptRequested = false;
    L25:
        return true;
    L12:
        if (isContentView(r3) == false) goto L21;
        float r2 = r1 - this.mInitialMotionX;
        float r10 = r8 - this.mInitialMotionY;
        int r4 = this.mLeftDragger.getTouchSlop();
        if (((r2 * r2) + (r10 * r10)) >= (r4 * r4)) goto L21;
        View r11 = findOpenDrawer();
        if (r11 == null) goto L21;
        if (getDrawerLockMode(r11) == 2) goto L21;
        r9 = false;
        goto L22
    L6:
        if (r0 != 3) goto L25;
        closeDrawers(true);
    L24:
        this.mDisallowInterceptRequested = false;
        this.mChildrenCanceledTouch = false;
        goto L25
    L23:
        float r5 = r7.getX();
        float r12 = r7.getY();
        this.mInitialMotionX = r5;
        this.mInitialMotionY = r12;
        goto L24
    }

    public void openDrawer(int r2) {
        openDrawer(r2, true);
    }

    public void openDrawer(int r3, boolean r4) {
        View r0 = findDrawerWithGravity(r3);
        if (r0 == null) goto L7;
        openDrawer(r0, r4);
        return;
    L7:
        throw new IllegalArgumentException("No drawer view found with gravity " + gravityToString(r3));
    }

    public void openDrawer(@NonNull View r2) {
        openDrawer(r2, true);
    }

    public void openDrawer(@NonNull View r4, boolean r5) {
        if (isDrawerView(r4) == false) goto L17;
        LayoutParams r0 = (LayoutParams) r4.getLayoutParams();
        if (this.mFirstLayout == false) goto L8;
        r0.b = 1.0f;
        r0.d = 1;
        updateChildrenImportantForAccessibility(r4, true);
    L14:
        invalidate();
        return;
    L8:
        if (r5 == false) goto L13;
        r0.d |= 2;
        if (checkDrawerViewAbsoluteGravity(r4, 3) == false) goto L12;
        this.mLeftDragger.smoothSlideViewTo(r4, 0, r4.getTop());
        goto L14
    L12:
        this.mRightDragger.smoothSlideViewTo(r4, getWidth() - r4.getWidth(), r4.getTop());
        goto L14
    L13:
        moveDrawerToOffset(r4, 1.0f);
        updateDrawerState(r0.a, 0, r4);
        r4.setVisibility(0);
        goto L14
    L17:
        throw new IllegalArgumentException("View " + r4 + " is not a sliding drawer");
    }

    public void removeDrawerListener(@NonNull d r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        List<d> r0 = this.mListeners;
        if (r0 != null) goto L7;
        return;
    L7:
        r0.remove(r2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean r1) {
        super.requestDisallowInterceptTouchEvent(r1);
        this.mDisallowInterceptRequested = r1;
        if (r1 == false) goto L6;
        closeDrawers(true);
        return;
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.mInLayout == true) goto L6;
        super.requestLayout();
        return;
    }

    @RestrictTo
    public void setChildInsets(Object r1, boolean r2) {
        this.mLastInsets = r1;
        this.mDrawStatusBarBackground = r2;
        if (r2 == false) goto L5;
    L7:
        boolean r3 = false;
    L8:
        setWillNotDraw(r3);
        requestLayout();
        return;
    L5:
        if (getBackground() != null) goto L7;
        r3 = true;
        goto L8
    }

    public void setDrawerElevation(float r3) {
        this.mDrawerElevation = r3;
        int r4 = 0;
    L4:
        if (r4 >= getChildCount()) goto L9;
        View r0 = getChildAt(r4);
        if (isDrawerView(r0) == false) goto L8;
        ViewCompat.G0(r0, this.mDrawerElevation);
    L8:
        r4 = r4 + 1;
        goto L4
    }

    @Deprecated
    public void setDrawerListener(d r2) {
        d r0 = this.mListener;
        if (r0 == null) goto L5;
        removeDrawerListener(r0);
    L5:
        if (r2 == null) goto L7;
        addDrawerListener(r2);
    L7:
        this.mListener = r2;
    }

    public void setDrawerLockMode(int r2) {
        setDrawerLockMode(r2, 3);
        setDrawerLockMode(r2, 5);
    }

    public void setDrawerLockMode(int r4, int r5) {
        int r0 = r.b(r5, ViewCompat.G(this));
        if (r5 != 3) goto L5;
        this.mLockModeLeft = r4;
    L15:
        if (r4 == 0) goto L21;
        if (r0 != 3) goto L18;
        ViewDragHelper r6 = this.mLeftDragger;
    L19:
        r6.cancel();
        goto L21
    L18:
        r6 = this.mRightDragger;
    L21:
        if (r4 != 1) goto L23;
        View r7 = findDrawerWithGravity(r0);
        if (r7 == null) goto L34;
        closeDrawer(r7);
        return;
    L34:
        return;
    L23:
        if (r4 != 2) goto L35;
        View r8 = findDrawerWithGravity(r0);
        if (r8 == null) goto L32;
        openDrawer(r8);
        return;
    L32:
        return;
    L35:
        return;
    L5:
        if (r5 != 5) goto L7;
        this.mLockModeRight = r4;
        goto L15
    L7:
        if (r5 != 8388611) goto L9;
        this.mLockModeStart = r4;
        goto L15
    L9:
        if (r5 != 8388613) goto L15;
        this.mLockModeEnd = r4;
        goto L15
    }

    public void setDrawerLockMode(int r3, @NonNull View r4) {
        if (isDrawerView(r4) == false) goto L7;
        setDrawerLockMode(r3, ((LayoutParams) r4.getLayoutParams()).a);
        return;
    L7:
        throw new IllegalArgumentException("View " + r4 + " is not a drawer with appropriate layout_gravity");
    }

    public void setDrawerShadow(@DrawableRes int r2, int r3) {
        setDrawerShadow(ContextCompat.getDrawable(getContext(), r2), r3);
    }

    public void setDrawerShadow(Drawable r3, int r4) {
        if (SET_DRAWER_SHADOW_FROM_ELEVATION == false) goto L6;
        return;
    L6:
        if ((r4 & 8388611) != 8388611) goto L9;
        this.mShadowStart = r3;
    L17:
        resolveShadowDrawables();
        invalidate();
        return;
    L9:
        if ((r4 & 8388613) != 8388613) goto L12;
        this.mShadowEnd = r3;
        goto L17
    L12:
        if ((r4 & 3) != 3) goto L15;
        this.mShadowLeft = r3;
        goto L17
    L15:
        if ((r4 & 5) != 5) goto L19;
        this.mShadowRight = r3;
        goto L17
    }

    public void setDrawerTitle(int r2, @Nullable CharSequence r3) {
        int r4 = r.b(r2, ViewCompat.G(this));
        if (r4 != 3) goto L6;
        this.mTitleLeft = r3;
        return;
    L6:
        if (r4 != 5) goto L10;
        this.mTitleRight = r3;
        return;
    }

    void setDrawerViewOffset(View r3, float r4) {
        LayoutParams r0 = (LayoutParams) r3.getLayoutParams();
        if (r4 != r0.b) goto L5;
        return;
    L5:
        r0.b = r4;
        dispatchOnDrawerSlide(r3, r4);
    }

    public void setScrimColor(@ColorInt int r1) {
        this.mScrimColor = r1;
        invalidate();
    }

    public void setStatusBarBackground(int r2) {
        if (r2 == 0) goto L4;
        Drawable r3 = ContextCompat.getDrawable(getContext(), r2);
    L5:
        this.mStatusBarBackground = r3;
        invalidate();
        return;
    L4:
        r3 = null;
        goto L5
    }

    public void setStatusBarBackground(@Nullable Drawable r1) {
        this.mStatusBarBackground = r1;
        invalidate();
    }

    public void setStatusBarBackgroundColor(@ColorInt int r2) {
        this.mStatusBarBackground = new ColorDrawable(r2);
        invalidate();
    }

    void updateDrawerState(int r4, int r5, View r6) {
        int r7 = this.mLeftDragger.getViewDragState();
        int r0 = this.mRightDragger.getViewDragState();
        int r1 = 2;
        if (r7 == 1) goto L10;
        if (r0 == 1) goto L10;
        if (r7 == 2) goto L11;
        if (r0 == 2) goto L11;
        r1 = 0;
    L11:
        if (r6 == null) goto L20;
        if (r5 != 0) goto L20;
        float r8 = ((LayoutParams) r6.getLayoutParams()).b;
        if (r8 != 0.0f) goto L17;
        dispatchOnDrawerClosed(r6);
        goto L20
    L17:
        if (r8 != 1.0f) goto L20;
        dispatchOnDrawerOpened(r6);
    L20:
        if (r1 == this.mDrawerState) goto L26;
        this.mDrawerState = r1;
        List<d> r9 = this.mListeners;
        if (r9 == null) goto L28;
        int r10 = r9.size() - 1;
    L24:
        if (r10 < 0) goto L29;
        this.mListeners.get(r10).c(r1);
        r10 = r10 - 1;
        goto L24
    L29:
        return;
    L28:
        return;
    L26:
        return;
    L10:
        r1 = 1;
        goto L11
    }
}
