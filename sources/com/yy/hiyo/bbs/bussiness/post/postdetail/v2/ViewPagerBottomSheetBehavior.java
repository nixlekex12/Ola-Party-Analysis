package com.yy.hiyo.bbs.bussiness.post.postdetail.v2;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.AbsSavedState;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.customview.widget.ViewDragHelper;
import androidx.viewpager.widget.ViewPager;
import com.yy.weight.viewpager.YYViewPager;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public class ViewPagerBottomSheetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {
    private static final float HIDE_FRICTION = 0.1f;
    private static final float HIDE_THRESHOLD = 0.5f;
    public static final int PEEK_HEIGHT_AUTO = -1;
    public static final int STATE_COLLAPSED = 4;
    public static final int STATE_DRAGGING = 1;
    public static final int STATE_EXPANDED = 3;
    public static final int STATE_HIDDEN = 5;
    public static final int STATE_SETTLING = 2;
    int mActivePointerId;
    private d mCallback;
    private final ViewDragHelper.c mDragCallback;
    boolean mHideable;
    private boolean mIgnoreEvents;
    private int mInitialY;
    int mMaxOffset;
    private float mMaximumVelocity;
    int mMinOffset;
    private float mMinimumVelocity;
    private boolean mNestedScrolled;
    WeakReference<View> mNestedScrollingChildRef;
    int mParentHeight;
    private int mPeekHeight;
    private boolean mPeekHeightAuto;
    private int mPeekHeightMin;
    private boolean mSkipCollapsed;
    int mState;
    boolean mTouchingScrollingChild;
    private VelocityTracker mVelocityTracker;
    ViewDragHelper mViewDragHelper;
    WeakReference<V> mViewRef;
    private ViewPager.SimpleOnPageChangeListener pageChangeListener;

    protected static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = null;
        final int state;

        class a implements Parcelable.ClassLoaderCreator<SavedState> {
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

        public SavedState(Parcel r2) {
            this(r2, null);
        }

        public SavedState(Parcel r1, ClassLoader r2) {
            super(r1, r2);
            this.state = r1.readInt();
        }

        public SavedState(Parcelable r1, int r2) {
            super(r1);
            this.state = r2;
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel r1, int r2) {
            super.writeToParcel(r1, r2);
            r1.writeInt(this.state);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface State {
    }

    class a extends ViewPager.SimpleOnPageChangeListener {
        final /* synthetic */ ViewPagerBottomSheetBehavior a;

        a(ViewPagerBottomSheetBehavior r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(a r0) {
            r0.b();
        }

        private /* synthetic */ void b() {
            this.a.invalidateScrollingChild();
        }

        @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int r2) {
            if (r2 != 0) goto L7;
            V r3 = this.a.mViewRef.get();
            if (r3 == null) goto L8;
            r3.post(new m(this));
            return;
        L8:
            return;
        }
    }

    class b implements Runnable {
        final /* synthetic */ View a;
        final /* synthetic */ int b;
        final /* synthetic */ ViewPagerBottomSheetBehavior c;

        b(ViewPagerBottomSheetBehavior r1, View r2, int r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.c.startSettlingAnimation(this.a, this.b);
        }
    }

    class c extends ViewDragHelper.c {
        final /* synthetic */ ViewPagerBottomSheetBehavior a;

        c(ViewPagerBottomSheetBehavior r1) {
            this.a = r1;
        }

        @Override // androidx.customview.widget.ViewDragHelper.c
        public int clampViewPositionHorizontal(View r1, int r2, int r3) {
            return r1.getLeft();
        }

        @Override // androidx.customview.widget.ViewDragHelper.c
        public int clampViewPositionVertical(View r2, int r3, int r4) {
            ViewPagerBottomSheetBehavior r5 = this.a;
            int r6 = r5.mMinOffset;
            if (r5.mHideable == false) goto L5;
            int r7 = r5.mParentHeight;
        L7:
            return androidx.core.math.a.b(r3, r6, r7);
        L5:
            r7 = r5.mMaxOffset;
            goto L7
        }

        @Override // androidx.customview.widget.ViewDragHelper.c
        public int getViewVerticalDragRange(View r2) {
            ViewPagerBottomSheetBehavior r3 = this.a;
            if (r3.mHideable == false) goto L7;
            int r0 = r3.mParentHeight;
        L6:
            return r0 - r3.mMinOffset;
        L7:
            r0 = r3.mMaxOffset;
            goto L6
        }

        @Override // androidx.customview.widget.ViewDragHelper.c
        public void onViewDragStateChanged(int r2) {
            if (r2 != 1) goto L6;
            this.a.setStateInternal(1);
            return;
        }

        @Override // androidx.customview.widget.ViewDragHelper.c
        public void onViewPositionChanged(View r1, int r2, int r3, int r4, int r5) {
            this.a.dispatchOnSlide(r3);
        }

        @Override // androidx.customview.widget.ViewDragHelper.c
        public void onViewReleased(View r6, float r7, float r8) {
            int r0 = 4;
            if (r8 < 0.0f) goto L5;
        L9:
            ViewPagerBottomSheetBehavior r3 = this.a;
            if (r3.mHideable == false) goto L15;
            if (r3.shouldHide(r6, r8) == false) goto L15;
            int r9 = this.a.mParentHeight;
            r0 = 5;
        L26:
            if (this.a.mViewDragHelper.settleCapturedViewAt(r6.getLeft(), r9) == false) goto L28;
            this.a.setStateInternal(2);
            ViewCompat.p0(r6, new e(this.a, r6, r0));
            return;
        L28:
            this.a.setStateInternal(r0);
            return;
        L15:
            if (r8 > 0.0f) goto L17;
        L21:
            int r10 = r6.getTop();
            if (Math.abs(r10 - this.a.mMinOffset) < Math.abs(r10 - this.a.mMaxOffset)) goto L8;
        L24:
            r9 = this.a.mMaxOffset;
        L8:
            r9 = this.a.mMinOffset;
            r0 = 3;
            goto L26
        L17:
            if (Math.abs(r8) <= ViewPagerBottomSheetBehavior.access$000(this.a)) goto L21;
            if (Math.abs(r8) <= Math.abs(r7)) goto L21;
        L5:
            if (Math.abs(r8) <= ViewPagerBottomSheetBehavior.access$000(this.a)) goto L9;
            if (Math.abs(r8) <= Math.abs(r7)) goto L9;
            goto L8
        }

        @Override // androidx.customview.widget.ViewDragHelper.c
        public boolean tryCaptureView(View r6, int r7) {
            ViewPagerBottomSheetBehavior r0 = this.a;
            int r1 = r0.mState;
            if (r1 != 1) goto L6;
            return false;
        L6:
            if (r0.mTouchingScrollingChild == false) goto L9;
            return false;
        L9:
            if (r1 == 3) goto L11;
        L17:
            WeakReference<V> r8 = this.a.mViewRef;
            if (r8 != null) goto L20;
        L22:
            return false;
        L20:
            if (r8.get() != r6) goto L22;
            return true;
        L11:
            if (r0.mActivePointerId != r7) goto L17;
            View r9 = r0.mNestedScrollingChildRef.get();
            if (r9 == null) goto L17;
            if (r9.canScrollVertically(-1) == false) goto L17;
            return false;
        }
    }

    public static abstract class d {
        public d() {
        }

        public abstract void a(@NonNull View r1, float r2);

        public abstract void b(@NonNull View r1, int r2);
    }

    private class e implements Runnable {
        private final View a;
        private final int b;
        final /* synthetic */ ViewPagerBottomSheetBehavior c;

        e(ViewPagerBottomSheetBehavior r1, View r2, int r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewDragHelper r0 = this.c.mViewDragHelper;
            if (r0 != null) goto L5;
        L7:
            this.c.setStateInternal(this.b);
            return;
        L5:
            if (r0.continueSettling(true) == false) goto L7;
            ViewCompat.p0(this.a, this);
        }
    }

    public ViewPagerBottomSheetBehavior() {
        this.mState = 4;
        this.pageChangeListener = new a(this);
        this.mDragCallback = new c(this);
    }

    public ViewPagerBottomSheetBehavior(Context r4, AttributeSet r5) {
        super(r4, r5);
        this.mState = 4;
        this.pageChangeListener = new a(this);
        this.mDragCallback = new c(this);
        TypedArray r6 = r4.obtainStyledAttributes(r5, new int[]{R.attr.elevation, com.live.party.R.attr.backgroundTint, com.live.party.R.attr.behavior_draggable, com.live.party.R.attr.behavior_expandedOffset, com.live.party.R.attr.behavior_fitToContents, com.live.party.R.attr.behavior_halfExpandedRatio, com.live.party.R.attr.behavior_hideable, com.live.party.R.attr.behavior_peekHeight, com.live.party.R.attr.behavior_saveFlags, com.live.party.R.attr.behavior_skipCollapsed, com.live.party.R.attr.gestureInsetBottomIgnored, com.live.party.R.attr.shapeAppearance, com.live.party.R.attr.shapeAppearanceOverlay});
        TypedValue r1 = r6.peekValue(7);
        if (r1 == null) goto L7;
        int r2 = r1.data;
        if (r2 != (-1)) goto L7;
        setPeekHeight(r2);
    L8:
        setHideable(r6.getBoolean(6, false));
        setSkipCollapsed(r6.getBoolean(9, false));
        r6.recycle();
        ViewConfiguration r7 = ViewConfiguration.get(r4);
        this.mMaximumVelocity = r7.getScaledMaximumFlingVelocity();
        this.mMinimumVelocity = r7.getScaledMinimumFlingVelocity();
        return;
    L7:
        setPeekHeight(r6.getDimensionPixelSize(7, -1));
        goto L8
    }

    static /* synthetic */ float access$000(ViewPagerBottomSheetBehavior r0) {
        return r0.mMinimumVelocity;
    }

    private void configViewPager(View r3) {
        if ((r3 instanceof ViewGroup) == true) goto L6;
        return;
    L6:
        if ((r3 instanceof YYViewPager) == false) goto L8;
        YYViewPager r0 = (YYViewPager) r3;
        r0.removeOnPageChangeListener(this.pageChangeListener);
        r0.addOnPageChangeListener(this.pageChangeListener);
    L8:
        ViewGroup r4 = (ViewGroup) r3;
        int r1 = 0;
    L10:
        if (r1 >= r4.getChildCount()) goto L12;
        configViewPager(r4.getChildAt(r1));
        r1 = r1 + 1;
        goto L10
    }

    public static <V extends View> ViewPagerBottomSheetBehavior<V> from(V r1) {
        ViewGroup.LayoutParams r2 = r1.getLayoutParams();
        if ((r2 instanceof CoordinatorLayout.d) == false) goto L11;
        CoordinatorLayout.Behavior r3 = ((CoordinatorLayout.d) r2).f();
        if ((r3 instanceof ViewPagerBottomSheetBehavior) == false) goto L9;
        return (ViewPagerBottomSheetBehavior) r3;
    L9:
        throw new IllegalArgumentException("The view is not associated with ViewPagerBottomSheetBehavior");
    L11:
        throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
    }

    private float getYVelocity() {
        this.mVelocityTracker.computeCurrentVelocity(1000, this.mMaximumVelocity);
        return this.mVelocityTracker.getYVelocity(this.mActivePointerId);
    }

    private void reset() {
        this.mActivePointerId = -1;
        VelocityTracker r0 = this.mVelocityTracker;
        if (r0 == null) goto L6;
        r0.recycle();
        this.mVelocityTracker = null;
        return;
    }

    void dispatchOnSlide(int r5) {
        V r0 = this.mViewRef.get();
        if (r0 == null) goto L12;
        d r1 = this.mCallback;
        if (r1 == null) goto L13;
        int r2 = this.mMaxOffset;
        if (r5 <= r2) goto L9;
        float r6 = r2 - r5;
        float r3 = this.mParentHeight - r2;
    L10:
        r1.a(r0, r6 / r3);
        return;
    L9:
        r6 = r2 - r5;
        r3 = r2 - this.mMinOffset;
        goto L10
    L13:
        return;
    }

    @VisibleForTesting
    View findScrollingChild(View r4) {
        if (r4 != null) goto L4;
        return r4;
    L4:
        if (ViewCompat.c0(r4) == false) goto L7;
        return r4;
    L7:
        if ((r4 instanceof YYViewPager) == false) goto L12;
        YYViewPager r5 = (YYViewPager) r4;
        View r6 = findScrollingChild(r5.g(r5.getCurrentItem()));
        if (r6 == null) goto L19;
        return r6;
    L19:
        return null;
    L12:
        if ((r4 instanceof ViewGroup) == false) goto L19;
        ViewGroup r7 = (ViewGroup) r4;
        int r0 = 0;
        int r1 = r7.getChildCount();
    L14:
        if (r0 >= r1) goto L19;
        View r2 = findScrollingChild(r7.getChildAt(r0));
        if (r2 != null) goto L17;
        r0 = r0 + 1;
        goto L14
    L17:
        return r2;
    }

    public final int getPeekHeight() {
        if (this.mPeekHeightAuto == false) goto L6;
        return -1;
    L6:
        return this.mPeekHeight;
    }

    @VisibleForTesting
    int getPeekHeightMin() {
        return this.mPeekHeightMin;
    }

    public boolean getSkipCollapsed() {
        return this.mSkipCollapsed;
    }

    public final int getState() {
        return this.mState;
    }

    void invalidateScrollingChild() {
        this.mNestedScrollingChildRef = new WeakReference(findScrollingChild(this.mViewRef.get()));
    }

    public boolean isHideable() {
        return this.mHideable;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onInterceptTouchEvent(CoordinatorLayout r8, V r9, MotionEvent r10) {
        if (r9.isShown() == true) goto L6;
        this.mIgnoreEvents = true;
        return false;
    L6:
        int r0 = r10.getActionMasked();
        if (r0 != 0) goto L10;
        reset();
    L10:
        if (this.mVelocityTracker != null) goto L12;
        this.mVelocityTracker = VelocityTracker.obtain();
    L12:
        this.mVelocityTracker.addMovement(r10);
        if (r0 == 0) goto L22;
        if (r0 != 1) goto L16;
    L18:
        this.mTouchingScrollingChild = false;
        this.mActivePointerId = -1;
        if (this.mIgnoreEvents == false) goto L38;
        this.mIgnoreEvents = false;
        return false;
    L38:
        if (this.mIgnoreEvents == false) goto L40;
    L42:
        View r11 = this.mNestedScrollingChildRef.get();
        if (r0 != 2) goto L55;
        if (r11 != null) goto L46;
        return false;
    L46:
        if (this.mIgnoreEvents == false) goto L48;
        return false;
    L48:
        if (this.mState != 1) goto L50;
        return false;
    L50:
        if (r8.isPointInChildBounds(r11, (int) r10.getX(), (int) r10.getY()) == false) goto L52;
        return false;
    L52:
        if (Math.abs(this.mInitialY - r10.getY()) <= this.mViewDragHelper.getTouchSlop()) goto L60;
        return true;
    L60:
        return false;
    L55:
        return false;
    L40:
        if (this.mViewDragHelper.shouldInterceptTouchEvent(r10) == false) goto L42;
        return true;
    L16:
        if (r0 == 3) goto L18;
    L22:
        int r4 = (int) r10.getX();
        this.mInitialY = (int) r10.getY();
        WeakReference<View> r5 = this.mNestedScrollingChildRef;
        if (r5 == null) goto L25;
        View r6 = r5.get();
    L26:
        if (r6 == null) goto L31;
        if (r8.isPointInChildBounds(r6, r4, this.mInitialY) == false) goto L31;
        this.mActivePointerId = r10.getPointerId(r10.getActionIndex());
        this.mTouchingScrollingChild = true;
    L31:
        if (this.mActivePointerId == (-1)) goto L33;
    L35:
        boolean r12 = false;
    L36:
        this.mIgnoreEvents = r12;
        goto L38
    L33:
        if (r8.isPointInChildBounds(r9, r4, this.mInitialY) == true) goto L35;
        r12 = true;
        goto L36
    L25:
        r6 = null;
        goto L26
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onLayoutChild(CoordinatorLayout r6, V r7, int r8) {
        if (ViewCompat.D(r6) == true) goto L5;
    L7:
        int r0 = r7.getTop();
        r6.onLayoutChild(r7, r8);
        this.mParentHeight = r6.getHeight();
        if (this.mPeekHeightAuto == true) goto L10;
        int r9 = this.mPeekHeight;
    L14:
        int r2 = Math.max(0, this.mParentHeight - r7.getHeight());
        this.mMinOffset = r2;
        int r10 = Math.max(this.mParentHeight - r9, r2);
        this.mMaxOffset = r10;
        int r3 = this.mState;
        if (r3 != 3) goto L19;
        r10 = this.mMinOffset;
    L17:
        ViewCompat.i0(r7, r10);
    L31:
        if (this.mViewDragHelper != null) goto L33;
        this.mViewDragHelper = ViewDragHelper.create(r6, this.mDragCallback);
    L33:
        this.mViewRef = new WeakReference(r7);
        configViewPager(r7);
        this.mNestedScrollingChildRef = new WeakReference(findScrollingChild(r7));
        return true;
    L19:
        if (this.mHideable == false) goto L24;
        if (r3 != 5) goto L24;
        r10 = this.mParentHeight;
    L24:
        if (r3 == 4) goto L17;
        if (r3 != 1) goto L28;
    L29:
        ViewCompat.i0(r7, r0 - r7.getTop());
        goto L31
    L28:
        if (r3 != 2) goto L31;
    L10:
        if (this.mPeekHeightMin != 0) goto L12;
        this.mPeekHeightMin = r6.getResources().getDimensionPixelSize(com.live.party.R.dimen.design_bottom_sheet_peek_height_min);
    L12:
        r9 = Math.max(this.mPeekHeightMin, this.mParentHeight - ((r6.getWidth() * 9) / 16));
        goto L14
    L5:
        if (ViewCompat.D(r7) == true) goto L7;
        ViewCompat.H0(r7, true);
        goto L7
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onNestedPreFling(CoordinatorLayout r3, V r4, View r5, float r6, float r7) {
        if (r5 == this.mNestedScrollingChildRef.get()) goto L5;
    L9:
        return false;
    L5:
        if (this.mState == 3) goto L7;
    L8:
        return true;
    L7:
        if (super.onNestedPreFling(r3, r4, r5, r6, r7) == false) goto L9;
        goto L8
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onNestedPreScroll(CoordinatorLayout r3, V r4, View r5, int r6, int r7, int[] r8) {
        int r9 = r4.getTop();
        int r10 = r9 - r7;
        if (r7 <= 0) goto L10;
        int r11 = this.mMinOffset;
        if (r10 >= r11) goto L8;
        int r12 = r9 - r11;
        r8[1] = r12;
        ViewCompat.i0(r4, -r12);
        int r13 = 3;
    L7:
        setStateInternal(r13);
    L20:
        dispatchOnSlide(r4.getTop());
        this.mNestedScrolled = true;
        return;
    L8:
        r8[1] = r7;
    L9:
        ViewCompat.i0(r4, -r7);
        setStateInternal(1);
        goto L20
    L10:
        if (r7 >= 0) goto L20;
        if (r5.canScrollVertically(-1) == true) goto L20;
        int r14 = this.mMaxOffset;
        if (r10 > r14) goto L16;
    L19:
        r8[1] = r7;
        goto L9
    L16:
        if (this.mHideable == true) goto L19;
        int r15 = r9 - r14;
        r8[1] = r15;
        ViewCompat.i0(r4, -r15);
        r13 = 4;
        goto L7
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onRestoreInstanceState(CoordinatorLayout r2, V r3, Parcelable r4) {
        SavedState r5 = (SavedState) r4;
        super.onRestoreInstanceState(r2, r3, r5.getSuperState());
        int r6 = r5.state;
        if (r6 != 1) goto L5;
    L6:
        r6 = 4;
    L7:
        this.mState = r6;
        return;
    L5:
        if (r6 != 2) goto L7;
        goto L6
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public Parcelable onSaveInstanceState(CoordinatorLayout r2, V r3) {
        return new SavedState(super.onSaveInstanceState(r2, r3), this.mState);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onStartNestedScroll(CoordinatorLayout r1, V r2, View r3, View r4, int r5) {
        this.mNestedScrolled = false;
        if ((r5 & 2) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onStopNestedScroll(CoordinatorLayout r6, V r7, View r8) {
        int r0 = 3;
        if (r7.getTop() != this.mMinOffset) goto L6;
        setStateInternal(3);
        return;
    L6:
        this.mVelocityTracker.computeCurrentVelocity(1000, this.mMaximumVelocity);
        float r9 = this.mVelocityTracker.getXVelocity(this.mActivePointerId);
        float r10 = this.mVelocityTracker.getYVelocity(this.mActivePointerId);
        if (r10 >= 0.0f) goto L14;
        if (Math.abs(r10) <= this.mMinimumVelocity) goto L14;
        if (Math.abs(r10) <= Math.abs(r9)) goto L14;
    L12:
        int r11 = this.mMinOffset;
    L30:
        if (this.mViewDragHelper.smoothSlideViewTo(r7, r7.getLeft(), r11) == false) goto L32;
        setStateInternal(2);
        ViewCompat.p0(r7, new e(this, r7, r0));
    L33:
        this.mNestedScrolled = false;
        return;
    L32:
        setStateInternal(r0);
    L14:
        if (this.mHideable == false) goto L19;
        if (shouldHide(r7, r10) == false) goto L19;
        r11 = this.mParentHeight;
        r0 = 5;
    L19:
        if (r10 > 0.0f) goto L21;
    L25:
        int r12 = r7.getTop();
        if (Math.abs(r12 - this.mMinOffset) < Math.abs(r12 - this.mMaxOffset)) goto L12;
    L28:
        r11 = this.mMaxOffset;
        r0 = 4;
        goto L30
    L21:
        if (Math.abs(r10) <= this.mMinimumVelocity) goto L25;
        if (Math.abs(r10) <= Math.abs(r9)) goto L25;
        goto L25
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onTouchEvent(CoordinatorLayout r3, V r4, MotionEvent r5) {
        if (r4.isShown() == true) goto L6;
        return false;
    L6:
        int r6 = r5.getActionMasked();
        if (this.mState != 1) goto L10;
        if (r6 != 0) goto L10;
        return true;
    L10:
        ViewDragHelper r0 = this.mViewDragHelper;
        if (r0 == null) goto L13;
        r0.processTouchEvent(r5);
    L13:
        if (r6 != 0) goto L16;
        reset();
    L16:
        if (this.mVelocityTracker != null) goto L18;
        this.mVelocityTracker = VelocityTracker.obtain();
    L18:
        this.mVelocityTracker.addMovement(r5);
        if (r6 != 2) goto L26;
        if (this.mIgnoreEvents == true) goto L26;
        if (Math.abs(this.mInitialY - r5.getY()) <= this.mViewDragHelper.getTouchSlop()) goto L26;
        this.mViewDragHelper.captureChildView(r4, r5.getPointerId(r5.getActionIndex()));
    L26:
        return !this.mIgnoreEvents;
    }

    public void setBottomSheetCallback(d r1) {
        this.mCallback = r1;
    }

    public void setHideable(boolean r1) {
        this.mHideable = r1;
    }

    public final void setPeekHeight(int r4) {
        boolean r0 = true;
        if (r4 != (-1)) goto L8;
        if (this.mPeekHeightAuto == true) goto L12;
        this.mPeekHeightAuto = true;
    L14:
        if (r0 == true) goto L16;
        return;
    L16:
        if (this.mState != 4) goto L24;
        WeakReference<V> r5 = this.mViewRef;
        if (r5 == null) goto L25;
        V r6 = r5.get();
        if (r6 == null) goto L26;
        r6.requestLayout();
        return;
    L26:
        return;
    L25:
        return;
    L24:
        return;
    L12:
        r0 = false;
        goto L14
    L8:
        if (this.mPeekHeightAuto == false) goto L10;
    L13:
        this.mPeekHeightAuto = false;
        this.mPeekHeight = Math.max(0, r4);
        this.mMaxOffset = this.mParentHeight - r4;
        goto L14
    L10:
        if (this.mPeekHeight == r4) goto L12;
        goto L12
    }

    public void setSkipCollapsed(boolean r1) {
        this.mSkipCollapsed = r1;
    }

    public final void setState(int r3) {
        if (r3 != this.mState) goto L5;
        return;
    L5:
        WeakReference<V> r0 = this.mViewRef;
        if (r0 == null) goto L8;
        V r1 = r0.get();
        if (r1 != null) goto L20;
        return;
    L20:
        ViewParent r2 = r1.getParent();
        if (r2 != null) goto L23;
    L27:
        startSettlingAnimation(r1, r3);
        return;
    L23:
        if (r2.isLayoutRequested() == false) goto L27;
        if (ViewCompat.a0(r1) == false) goto L27;
        r1.post(new b(this, r1, r3));
        return;
    L8:
        if (r3 != 4) goto L10;
    L15:
        this.mState = r3;
        return;
    L10:
        if (r3 == 3) goto L15;
        if (this.mHideable == true) goto L14;
        return;
    L14:
        if (r3 == 5) goto L15;
    }

    void setStateInternal(int r3) {
        if (this.mState != r3) goto L5;
        return;
    L5:
        this.mState = r3;
        V r0 = this.mViewRef.get();
        if (r0 == null) goto L11;
        d r1 = this.mCallback;
        if (r1 == null) goto L12;
        r1.b(r0, r3);
        return;
    L12:
        return;
    }

    boolean shouldHide(View r5, float r6) {
        if (this.mSkipCollapsed == false) goto L6;
        return true;
    L6:
        if (r5.getTop() >= this.mMaxOffset) goto L9;
        return false;
    L9:
        if ((Math.abs((r5.getTop() + (r6 * HIDE_FRICTION)) - this.mMaxOffset) / this.mPeekHeight) > HIDE_THRESHOLD) goto L13;
        return false;
    L13:
        return true;
    }

    void startSettlingAnimation(View r4, int r5) {
        if (r5 != 4) goto L6;
        int r0 = this.mMaxOffset;
    L14:
        if (this.mViewDragHelper.smoothSlideViewTo(r4, r4.getLeft(), r0) == false) goto L16;
        setStateInternal(2);
        ViewCompat.p0(r4, new e(this, r4, r5));
        return;
    L16:
        setStateInternal(r5);
        return;
    L6:
        if (r5 != 3) goto L9;
        r0 = this.mMinOffset;
        goto L14
    L9:
        if (this.mHideable == false) goto L19;
        if (r5 != 5) goto L19;
        r0 = this.mParentHeight;
    L19:
        throw new IllegalArgumentException("Illegal state argument: " + r5);
    }
}
