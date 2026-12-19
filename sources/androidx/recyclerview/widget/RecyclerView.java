package androidx.recyclerview.widget;

import android.R;
import android.animation.LayoutTransition;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Observable;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.core.view.c1;
import androidx.core.view.n0;
import androidx.core.view.o0;
import androidx.core.view.p0;
import androidx.core.view.y2;
import androidx.customview.view.AbsSavedState;
import com.facebook.ads.AdError;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import okio.Segment;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public class RecyclerView extends ViewGroup implements c1, o0 {
    static final boolean ALLOW_SIZE_IN_UNSPECIFIED_SPEC = false;
    static final boolean ALLOW_THREAD_GAP_WORK = false;
    private static final boolean FORCE_ABS_FOCUS_SEARCH_DIRECTION = false;
    static final boolean FORCE_INVALIDATE_DISPLAY_LIST = false;
    private static final boolean IGNORE_DETACHED_FOCUSED_CHILD = false;
    private static final Class<?>[] LAYOUT_MANAGER_CONSTRUCTOR_SIGNATURE = null;
    private static final int[] NESTED_SCROLLING_ATTRS = null;
    static final boolean POST_UPDATES_ON_ANIMATION = false;
    static final Interpolator sQuinticInterpolator = null;
    androidx.recyclerview.widget.w mAccessibilityDelegate;
    private final AccessibilityManager mAccessibilityManager;
    Adapter mAdapter;
    androidx.recyclerview.widget.a mAdapterHelper;
    boolean mAdapterUpdateDuringMeasure;
    private EdgeEffect mBottomGlow;
    private j mChildDrawingOrderCallback;
    androidx.recyclerview.widget.f mChildHelper;
    boolean mClipToPadding;
    boolean mDataSetHasChangedAfterLayout;
    boolean mDispatchItemsChangedEvent;
    private int mDispatchScrollCounter;
    private int mEatenAccessibilityChangeFlags;

    @NonNull
    private EdgeEffectFactory mEdgeEffectFactory;
    boolean mEnableFastScroller;

    @VisibleForTesting
    boolean mFirstLayoutComplete;
    androidx.recyclerview.widget.k mGapWorker;
    boolean mHasFixedSize;
    private boolean mIgnoreMotionEventTillDown;
    private int mInitialTouchX;
    private int mInitialTouchY;
    private int mInterceptRequestLayoutDepth;
    private p mInterceptingOnItemTouchListener;
    boolean mIsAttached;
    ItemAnimator mItemAnimator;
    private ItemAnimator.b mItemAnimatorListener;
    private Runnable mItemAnimatorRunner;
    final ArrayList<l> mItemDecorations;
    boolean mItemsAddedOrRemoved;
    boolean mItemsChanged;
    private int mLastAutoMeasureNonExactMeasuredHeight;
    private int mLastAutoMeasureNonExactMeasuredWidth;
    private boolean mLastAutoMeasureSkippedDueToExact;
    private int mLastTouchX;
    private int mLastTouchY;

    @VisibleForTesting
    m mLayout;
    private int mLayoutOrScrollCounter;
    boolean mLayoutSuppressed;
    boolean mLayoutWasDefered;
    private EdgeEffect mLeftGlow;
    private final int mMaxFlingVelocity;
    private final int mMinFlingVelocity;
    private final int[] mMinMaxLayoutPositions;
    private final int[] mNestedOffsets;
    private final u mObserver;
    private List<n> mOnChildAttachStateListeners;
    private o mOnFlingListener;
    private final ArrayList<p> mOnItemTouchListeners;

    @VisibleForTesting
    final List<a0> mPendingAccessibilityImportanceChange;
    SavedState mPendingSavedState;
    boolean mPostedAnimatorRunner;
    androidx.recyclerview.widget.k.b mPrefetchRegistry;
    private boolean mPreserveFocusAfterLayout;
    final s mRecycler;
    t mRecyclerListener;
    final List<t> mRecyclerListeners;
    final int[] mReusableIntPair;
    private EdgeEffect mRightGlow;
    private float mScaledHorizontalScrollFactor;
    private float mScaledVerticalScrollFactor;
    private q mScrollListener;
    private List<q> mScrollListeners;
    private final int[] mScrollOffset;
    private int mScrollPointerId;
    private int mScrollState;
    private p0 mScrollingChildHelper;
    final x mState;
    final Rect mTempRect;
    private final Rect mTempRect2;
    final RectF mTempRectF;
    private EdgeEffect mTopGlow;
    private int mTouchSlop;
    final Runnable mUpdateChildViewsRunnable;
    private VelocityTracker mVelocityTracker;
    final z mViewFlinger;
    private final androidx.recyclerview.widget.a0.b mViewInfoProcessCallback;
    final androidx.recyclerview.widget.a0 mViewInfoStore;

    public static abstract class Adapter<VH extends a0> {
        private boolean mHasStableIds;
        private final h mObservable;
        private StateRestorationPolicy mStateRestorationPolicy;

        public static final enum StateRestorationPolicy extends Enum<StateRestorationPolicy> {
            private static final /* synthetic */ StateRestorationPolicy[] $VALUES = null;
            public static final StateRestorationPolicy ALLOW = null;
            public static final StateRestorationPolicy PREVENT = null;
            public static final StateRestorationPolicy PREVENT_WHEN_EMPTY = null;

            static {
                StateRestorationPolicy r0 = new StateRestorationPolicy("ALLOW", 0);
                ALLOW = r0;
                StateRestorationPolicy r1 = new StateRestorationPolicy("PREVENT_WHEN_EMPTY", 1);
                PREVENT_WHEN_EMPTY = r1;
                StateRestorationPolicy r3 = new StateRestorationPolicy("PREVENT", 2);
                PREVENT = r3;
                $VALUES = new StateRestorationPolicy[]{r0, r1, r3};
            }

            private StateRestorationPolicy(String r1, int r2) {
                super(r1, r2);
            }

            public static StateRestorationPolicy valueOf(String r1) {
                return (StateRestorationPolicy) Enum.valueOf(StateRestorationPolicy.class, r1);
            }

            public static StateRestorationPolicy[] values() {
                return (StateRestorationPolicy[]) $VALUES.clone();
            }
        }

        public Adapter() {
            this.mObservable = new h();
            this.mHasStableIds = false;
            this.mStateRestorationPolicy = StateRestorationPolicy.ALLOW;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void bindViewHolder(@NonNull VH r5, int r6) {
            if (r5.mBindingAdapter != null) goto L5;
            boolean r0 = true;
        L6:
            if (r0 == false) goto L11;
            r5.mPosition = r6;
            if (hasStableIds() == false) goto L10;
            r5.mItemId = getItemId(r6);
        L10:
            r5.setFlags(1, 519);
            androidx.core.os.o.a("RV OnBindView");
        L11:
            r5.mBindingAdapter = this;
            onBindViewHolder(r5, r6, r5.getUnmodifiedPayloads());
            if (r0 == false) goto L18;
            r5.clearPayload();
            ViewGroup.LayoutParams r7 = r5.itemView.getLayoutParams();
            if ((r7 instanceof LayoutParams) == false) goto L16;
            ((LayoutParams) r7).mInsetsDirty = true;
        L16:
            androidx.core.os.o.b();
            return;
        L18:
            return;
        L5:
            r0 = false;
            goto L6
        }

        boolean canRestoreState() {
            int r0 = g.a[this.mStateRestorationPolicy.ordinal()];
            if (r0 != 1) goto L5;
            return false;
        L5:
            if (r0 == 2) goto L8;
            return true;
        L8:
            if (getItemCount() <= 0) goto L12;
            return true;
        L12:
            return false;
        }

        @NonNull
        public final VH createViewHolder(@NonNull ViewGroup r2, int r3) {
            androidx.core.os.o.a("RV CreateView");     // Catch: Throwable -> L9
            VH r4 = (VH) onCreateViewHolder(r2, r3);
            if (r4.itemView.getParent() != null) goto L8;
            r4.mItemViewType = r3;     // Catch: Throwable -> L9
            androidx.core.os.o.b();
            return r4;
        L8:
            throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");     // Catch: Throwable -> L9
        L9:
            th = move-exception;
            androidx.core.os.o.b();
            throw th;
        }

        public int findRelativeAdapterPositionIn(@NonNull Adapter<? extends a0> r1, @NonNull a0 r2, int r3) {
            if (r1 != this) goto L4;
            return r3;
        L4:
            return -1;
        }

        public abstract int getItemCount();

        public long getItemId(int r3) {
            return -1;
        }

        public int getItemViewType(int r1) {
            return 0;
        }

        @NonNull
        public final StateRestorationPolicy getStateRestorationPolicy() {
            return this.mStateRestorationPolicy;
        }

        public final boolean hasObservers() {
            return this.mObservable.a();
        }

        public final boolean hasStableIds() {
            return this.mHasStableIds;
        }

        public final void notifyDataSetChanged() {
            this.mObservable.b();
        }

        public final void notifyItemChanged(int r3) {
            this.mObservable.d(r3, 1);
        }

        public final void notifyItemChanged(int r3, @Nullable Object r4) {
            this.mObservable.e(r3, 1, r4);
        }

        public final void notifyItemInserted(int r3) {
            this.mObservable.f(r3, 1);
        }

        public final void notifyItemMoved(int r2, int r3) {
            this.mObservable.c(r2, r3);
        }

        public final void notifyItemRangeChanged(int r2, int r3) {
            this.mObservable.d(r2, r3);
        }

        public final void notifyItemRangeChanged(int r2, int r3, @Nullable Object r4) {
            this.mObservable.e(r2, r3, r4);
        }

        public final void notifyItemRangeInserted(int r2, int r3) {
            this.mObservable.f(r2, r3);
        }

        public final void notifyItemRangeRemoved(int r2, int r3) {
            this.mObservable.g(r2, r3);
        }

        public final void notifyItemRemoved(int r3) {
            this.mObservable.g(r3, 1);
        }

        public void onAttachedToRecyclerView(@NonNull RecyclerView r1) {
        }

        public abstract void onBindViewHolder(@NonNull VH r1, int r2);

        public void onBindViewHolder(@NonNull VH r1, int r2, @NonNull List<Object> r3) {
            onBindViewHolder(r1, r2);
        }

        @NonNull
        public abstract VH onCreateViewHolder(@NonNull ViewGroup r1, int r2);

        public void onDetachedFromRecyclerView(@NonNull RecyclerView r1) {
        }

        public boolean onFailedToRecycleView(@NonNull VH r1) {
            return false;
        }

        public void onViewAttachedToWindow(@NonNull VH r1) {
        }

        public void onViewDetachedFromWindow(@NonNull VH r1) {
        }

        public void onViewRecycled(@NonNull VH r1) {
        }

        public void registerAdapterDataObserver(@NonNull i r2) {
            this.mObservable.registerObserver(r2);
        }

        public void setHasStableIds(boolean r2) {
            if (hasObservers() == true) goto L7;
            this.mHasStableIds = r2;
            return;
        L7:
            throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
        }

        public void setStateRestorationPolicy(@NonNull StateRestorationPolicy r1) {
            this.mStateRestorationPolicy = r1;
            this.mObservable.h();
        }

        public void unregisterAdapterDataObserver(@NonNull i r2) {
            this.mObservable.unregisterObserver(r2);
        }
    }

    public static class EdgeEffectFactory {

        @Retention(RetentionPolicy.SOURCE)
        public @interface EdgeDirection {
        }

        public EdgeEffectFactory() {
        }

        @NonNull
        protected EdgeEffect a(@NonNull RecyclerView r1, int r2) {
            return new EdgeEffect(r1.getContext());
        }
    }

    public static abstract class ItemAnimator {
        private long mAddDuration;
        private long mChangeDuration;
        private ArrayList<a> mFinishedListeners;
        private b mListener;
        private long mMoveDuration;
        private long mRemoveDuration;

        @Retention(RetentionPolicy.SOURCE)
        public @interface AdapterChanges {
        }

        public interface a {
            void a();
        }

        interface b {
            void a(@NonNull a0 r1);
        }

        public static class c {
            public int a;
            public int b;
            public int c;
            public int d;

            public c() {
            }

            @NonNull
            public c a(@NonNull a0 r2) {
                return b(r2, 0);
            }

            @NonNull
            public c b(@NonNull a0 r1, int r2) {
                View r3 = r1.itemView;
                this.a = r3.getLeft();
                this.b = r3.getTop();
                this.c = r3.getRight();
                this.d = r3.getBottom();
                return this;
            }
        }

        public ItemAnimator() {
            this.mFinishedListeners = new ArrayList();
            this.mAddDuration = 120;
            this.mRemoveDuration = 120;
            this.mMoveDuration = 250;
            this.mChangeDuration = 250;
        }

        static int buildAdapterChangeFlagsForAnimations(a0 r3) {
            int r0 = r3.mFlags & 14;
            if (r3.isInvalid() == false) goto L7;
            return 4;
        L7:
            if ((r0 & 4) != 0) goto L14;
            int r1 = r3.getOldPosition();
            int r4 = r3.getAbsoluteAdapterPosition();
            if (r1 == (-1)) goto L15;
            if (r4 == (-1)) goto L16;
            if (r1 != r4) goto L13;
            return r0;
        L13:
            return r0 | 2048;
        L16:
            return r0;
        L15:
            return r0;
        L14:
            return r0;
        }

        public abstract boolean animateAppearance(@NonNull a0 r1, @Nullable c r2, @NonNull c r3);

        public abstract boolean animateChange(@NonNull a0 r1, @NonNull a0 r2, @NonNull c r3, @NonNull c r4);

        public abstract boolean animateDisappearance(@NonNull a0 r1, @NonNull c r2, @Nullable c r3);

        public abstract boolean animatePersistence(@NonNull a0 r1, @NonNull c r2, @NonNull c r3);

        public boolean canReuseUpdatedViewHolder(@NonNull a0 r1) {
            return true;
        }

        public boolean canReuseUpdatedViewHolder(@NonNull a0 r1, @NonNull List<Object> r2) {
            return canReuseUpdatedViewHolder(r1);
        }

        public final void dispatchAnimationFinished(@NonNull a0 r2) {
            onAnimationFinished(r2);
            b r0 = this.mListener;
            if (r0 == null) goto L6;
            r0.a(r2);
            return;
        }

        public final void dispatchAnimationStarted(@NonNull a0 r1) {
            onAnimationStarted(r1);
        }

        public final void dispatchAnimationsFinished() {
            int r0 = this.mFinishedListeners.size();
            int r1 = 0;
        L3:
            if (r1 >= r0) goto L5;
            this.mFinishedListeners.get(r1).a();
            r1 = r1 + 1;
            goto L3
        L5:
            this.mFinishedListeners.clear();
        }

        public abstract void endAnimation(@NonNull a0 r1);

        public abstract void endAnimations();

        public long getAddDuration() {
            return this.mAddDuration;
        }

        public long getChangeDuration() {
            return this.mChangeDuration;
        }

        public long getMoveDuration() {
            return this.mMoveDuration;
        }

        public long getRemoveDuration() {
            return this.mRemoveDuration;
        }

        public abstract boolean isRunning();

        public final boolean isRunning(@Nullable a r3) {
            boolean r0 = isRunning();
            if (r3 == null) goto L7;
            if (r0 == true) goto L6;
            r3.a();
            goto L7
        L6:
            this.mFinishedListeners.add(r3);
        L7:
            return r0;
        }

        @NonNull
        public c obtainHolderInfo() {
            return new c();
        }

        public void onAnimationFinished(@NonNull a0 r1) {
        }

        public void onAnimationStarted(@NonNull a0 r1) {
        }

        @NonNull
        public c recordPostLayoutInformation(@NonNull x r1, @NonNull a0 r2) {
            return obtainHolderInfo().a(r2);
        }

        @NonNull
        public c recordPreLayoutInformation(@NonNull x r1, @NonNull a0 r2, int r3, @NonNull List<Object> r4) {
            return obtainHolderInfo().a(r2);
        }

        public abstract void runPendingAnimations();

        public void setAddDuration(long r1) {
            this.mAddDuration = r1;
        }

        public void setChangeDuration(long r1) {
            this.mChangeDuration = r1;
        }

        void setListener(b r1) {
            this.mListener = r1;
        }

        public void setMoveDuration(long r1) {
            this.mMoveDuration = r1;
        }

        public void setRemoveDuration(long r1) {
            this.mRemoveDuration = r1;
        }
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        final Rect mDecorInsets;
        boolean mInsetsDirty;
        boolean mPendingInvalidate;
        a0 mViewHolder;

        public LayoutParams(int r1, int r2) {
            super(r1, r2);
            this.mDecorInsets = new Rect();
            this.mInsetsDirty = true;
            this.mPendingInvalidate = false;
        }

        public LayoutParams(Context r1, AttributeSet r2) {
            super(r1, r2);
            this.mDecorInsets = new Rect();
            this.mInsetsDirty = true;
            this.mPendingInvalidate = false;
        }

        public LayoutParams(ViewGroup.LayoutParams r1) {
            super(r1);
            this.mDecorInsets = new Rect();
            this.mInsetsDirty = true;
            this.mPendingInvalidate = false;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams r1) {
            super(r1);
            this.mDecorInsets = new Rect();
            this.mInsetsDirty = true;
            this.mPendingInvalidate = false;
        }

        public LayoutParams(LayoutParams r1) {
            super(r1);
            this.mDecorInsets = new Rect();
            this.mInsetsDirty = true;
            this.mPendingInvalidate = false;
        }

        public int getAbsoluteAdapterPosition() {
            return this.mViewHolder.getAbsoluteAdapterPosition();
        }

        public int getBindingAdapterPosition() {
            return this.mViewHolder.getBindingAdapterPosition();
        }

        @Deprecated
        public int getViewAdapterPosition() {
            return this.mViewHolder.getBindingAdapterPosition();
        }

        public int getViewLayoutPosition() {
            return this.mViewHolder.getLayoutPosition();
        }

        @Deprecated
        public int getViewPosition() {
            return this.mViewHolder.getPosition();
        }

        public boolean isItemChanged() {
            return this.mViewHolder.isUpdated();
        }

        public boolean isItemRemoved() {
            return this.mViewHolder.isRemoved();
        }

        public boolean isViewInvalid() {
            return this.mViewHolder.isInvalid();
        }

        public boolean viewNeedsUpdate() {
            return this.mViewHolder.needsUpdate();
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface Orientation {
    }

    @RestrictTo
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = null;
        Parcelable mLayoutState;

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

        SavedState(Parcel r1, ClassLoader r2) {
            super(r1, r2);
            if (r2 != null) goto L6;
            r2 = m.class.getClassLoader();
        L6:
            this.mLayoutState = r1.readParcelable(r2);
        }

        SavedState(Parcelable r1) {
            super(r1);
        }

        void copyFrom(SavedState r1) {
            this.mLayoutState = r1.mLayoutState;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel r2, int r3) {
            super.writeToParcel(r2, r3);
            r2.writeParcelable(this.mLayoutState, 0);
        }
    }

    class a implements Runnable {
        final /* synthetic */ RecyclerView a;

        a(RecyclerView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            RecyclerView r0 = this.a;
            if (r0.mFirstLayoutComplete == true) goto L5;
            return;
        L5:
            if (r0.isLayoutRequested() == true) goto L18;
            RecyclerView r1 = this.a;
            if (r1.mIsAttached == true) goto L12;
            r1.requestLayout();
            return;
        L12:
            if (r1.mLayoutSuppressed == false) goto L15;
            r1.mLayoutWasDefered = true;
            return;
        L15:
            r1.consumePendingUpdateOperations();
            return;
        }
    }

    public static abstract class a0 {
        private static final List<Object> FULLUPDATE_PAYLOADS = null;

        @NonNull
        public final View itemView;
        Adapter<? extends a0> mBindingAdapter;
        int mFlags;
        boolean mInChangeScrap;
        private int mIsRecyclableCount;
        long mItemId;
        int mItemViewType;
        WeakReference<RecyclerView> mNestedRecyclerView;
        int mOldPosition;
        RecyclerView mOwnerRecyclerView;
        List<Object> mPayloads;

        @VisibleForTesting
        int mPendingAccessibilityState;
        int mPosition;
        int mPreLayoutPosition;
        s mScrapContainer;
        a0 mShadowedHolder;
        a0 mShadowingHolder;
        List<Object> mUnmodifiedPayloads;
        private int mWasImportantForAccessibilityBeforeHidden;

        static {
            FULLUPDATE_PAYLOADS = Collections.emptyList();
        }

        public a0(@NonNull View r4) {
            this.mPosition = -1;
            this.mOldPosition = -1;
            this.mItemId = -1;
            this.mItemViewType = -1;
            this.mPreLayoutPosition = -1;
            this.mPendingAccessibilityState = -1;
            if (r4 == null) goto L7;
            this.itemView = r4;
            return;
        L7:
            throw new IllegalArgumentException("itemView may not be null");
        }

        private void createPayloadsIfNeeded() {
            if (this.mPayloads != null) goto L6;
            ArrayList r0 = new ArrayList();
            this.mPayloads = r0;
            this.mUnmodifiedPayloads = Collections.unmodifiableList(r0);
            return;
        }

        void addChangePayload(Object r3) {
            if (r3 != null) goto L6;
            addFlags(Segment.SHARE_MINIMUM);
            return;
        L6:
            if ((1024 & this.mFlags) != 0) goto L10;
            createPayloadsIfNeeded();
            this.mPayloads.add(r3);
            return;
        }

        void addFlags(int r2) {
            this.mFlags = r2 | this.mFlags;
        }

        void clearOldPosition() {
            this.mOldPosition = -1;
            this.mPreLayoutPosition = -1;
        }

        void clearPayload() {
            List<Object> r0 = this.mPayloads;
            if (r0 == null) goto L5;
            r0.clear();
        L5:
            this.mFlags &= -1025;
        }

        void clearReturnedFromScrapFlag() {
            this.mFlags &= -33;
        }

        void clearTmpDetachFlag() {
            this.mFlags &= -257;
        }

        boolean doesTransientStatePreventRecycling() {
            if ((this.mFlags & 16) == 0) goto L5;
        L7:
            return false;
        L5:
            if (ViewCompat.Y(this.itemView) == false) goto L7;
            return true;
        }

        void flagRemovedAndOffsetPosition(int r2, int r3, boolean r4) {
            addFlags(8);
            offsetPosition(r3, r4);
            this.mPosition = r2;
        }

        public final int getAbsoluteAdapterPosition() {
            RecyclerView r0 = this.mOwnerRecyclerView;
            if (r0 != null) goto L7;
            return -1;
        L7:
            return r0.getAdapterPositionInRecyclerView(this);
        }

        @Deprecated
        public final int getAdapterPosition() {
            return getBindingAdapterPosition();
        }

        @Nullable
        public final Adapter<? extends a0> getBindingAdapter() {
            return this.mBindingAdapter;
        }

        public final int getBindingAdapterPosition() {
            if (this.mBindingAdapter != null) goto L5;
            return -1;
        L5:
            RecyclerView r0 = this.mOwnerRecyclerView;
            if (r0 != null) goto L8;
            return -1;
        L8:
            Adapter r1 = r0.getAdapter();
            if (r1 != null) goto L11;
            return -1;
        L11:
            int r2 = this.mOwnerRecyclerView.getAdapterPositionInRecyclerView(this);
            if (r2 != (-1)) goto L15;
            return -1;
        L15:
            return r1.findRelativeAdapterPositionIn(this.mBindingAdapter, this, r2);
        }

        public final long getItemId() {
            return this.mItemId;
        }

        public final int getItemViewType() {
            return this.mItemViewType;
        }

        public final int getLayoutPosition() {
            int r0 = this.mPreLayoutPosition;
            if (r0 == (-1)) goto L5;
            return r0;
        L5:
            return this.mPosition;
        }

        public final int getOldPosition() {
            return this.mOldPosition;
        }

        @Deprecated
        public final int getPosition() {
            int r0 = this.mPreLayoutPosition;
            if (r0 == (-1)) goto L5;
            return r0;
        L5:
            return this.mPosition;
        }

        List<Object> getUnmodifiedPayloads() {
            if ((this.mFlags & Segment.SHARE_MINIMUM) != 0) goto L14;
            List<Object> r0 = this.mPayloads;
            if (r0 == null) goto L12;
            if (r0.size() == 0) goto L12;
            return this.mUnmodifiedPayloads;
        L12:
            return FULLUPDATE_PAYLOADS;
        L14:
            return FULLUPDATE_PAYLOADS;
        }

        boolean hasAnyOfTheFlags(int r2) {
            if ((r2 & this.mFlags) == 0) goto L5;
            return true;
        L5:
            return false;
        }

        boolean isAdapterPositionUnknown() {
            if ((this.mFlags & 512) == 0) goto L5;
        L8:
            return true;
        L5:
            if (isInvalid() == true) goto L8;
            return false;
        }

        boolean isAttachedToTransitionOverlay() {
            if (this.itemView.getParent() != null) goto L5;
        L7:
            return false;
        L5:
            if (this.itemView.getParent() == this.mOwnerRecyclerView) goto L7;
            return true;
        }

        boolean isBound() {
            if ((this.mFlags & 1) != 0) goto L7;
            return false;
        L7:
            return true;
        }

        boolean isInvalid() {
            if ((this.mFlags & 4) == 0) goto L5;
            return true;
        L5:
            return false;
        }

        public final boolean isRecyclable() {
            if ((this.mFlags & 16) == 0) goto L5;
        L7:
            return false;
        L5:
            if (ViewCompat.Y(this.itemView) == true) goto L7;
            return true;
        }

        boolean isRemoved() {
            if ((this.mFlags & 8) == 0) goto L5;
            return true;
        L5:
            return false;
        }

        boolean isScrap() {
            if (this.mScrapContainer == null) goto L5;
            return true;
        L5:
            return false;
        }

        boolean isTmpDetached() {
            if ((this.mFlags & 256) == 0) goto L5;
            return true;
        L5:
            return false;
        }

        boolean isUpdated() {
            if ((this.mFlags & 2) == 0) goto L5;
            return true;
        L5:
            return false;
        }

        boolean needsUpdate() {
            if ((this.mFlags & 2) == 0) goto L5;
            return true;
        L5:
            return false;
        }

        void offsetPosition(int r3, boolean r4) {
            if (this.mOldPosition != (-1)) goto L6;
            this.mOldPosition = this.mPosition;
        L6:
            if (this.mPreLayoutPosition != (-1)) goto L8;
            this.mPreLayoutPosition = this.mPosition;
        L8:
            if (r4 == false) goto L10;
            this.mPreLayoutPosition += r3;
        L10:
            this.mPosition += r3;
            if (this.itemView.getLayoutParams() == null) goto L14;
            ((LayoutParams) this.itemView.getLayoutParams()).mInsetsDirty = true;
            return;
        }

        void onEnteredHiddenState(RecyclerView r3) {
            int r0 = this.mPendingAccessibilityState;
            if (r0 != (-1)) goto L6;
            r0 = ViewCompat.E(this.itemView);
        L6:
            this.mWasImportantForAccessibilityBeforeHidden = r0;
            r3.setChildImportantForAccessibilityInternal(this, 4);
        }

        void onLeftHiddenState(RecyclerView r2) {
            r2.setChildImportantForAccessibilityInternal(this, this.mWasImportantForAccessibilityBeforeHidden);
            this.mWasImportantForAccessibilityBeforeHidden = 0;
        }

        void resetInternal() {
            this.mFlags = 0;
            this.mPosition = -1;
            this.mOldPosition = -1;
            this.mItemId = -1;
            this.mPreLayoutPosition = -1;
            this.mIsRecyclableCount = 0;
            this.mShadowedHolder = null;
            this.mShadowingHolder = null;
            clearPayload();
            this.mWasImportantForAccessibilityBeforeHidden = 0;
            this.mPendingAccessibilityState = -1;
            RecyclerView.clearNestedRecyclerViewIfNotNested(this);
        }

        void saveOldPosition() {
            if (this.mOldPosition != (-1)) goto L6;
            this.mOldPosition = this.mPosition;
            return;
        }

        void setFlags(int r3, int r4) {
            int r5 = r3 & r4;
            this.mFlags = r5 | (this.mFlags & (~r4));
        }

        public final void setIsRecyclable(boolean r3) {
            int r1 = this.mIsRecyclableCount;
            if (r3 == false) goto L5;
            int r2 = r1 - 1;
        L6:
            this.mIsRecyclableCount = r2;
            if (r2 >= 0) goto L9;
            this.mIsRecyclableCount = 0;
            Log.e("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
            return;
        L9:
            if (r3 == true) goto L13;
            if (r2 != 1) goto L13;
            int r4 = this.mFlags | 16;
        L12:
            this.mFlags = r4;
            return;
        L13:
            if (r3 == false) goto L18;
            if (r2 != 0) goto L19;
            r4 = this.mFlags & (-17);
            goto L12
        L19:
            return;
        L18:
            return;
        L5:
            r2 = r1 + 1;
            goto L6
        }

        void setScrapContainer(s r1, boolean r2) {
            this.mScrapContainer = r1;
            this.mInChangeScrap = r2;
        }

        boolean shouldBeKeptAsChild() {
            if ((this.mFlags & 16) == 0) goto L5;
            return true;
        L5:
            return false;
        }

        boolean shouldIgnore() {
            if ((this.mFlags & TJ.FLAG_FORCESSE3) == 0) goto L5;
            return true;
        L5:
            return false;
        }

        void stopIgnoring() {
            this.mFlags &= -129;
        }

        public String toString() {
            if (getClass().isAnonymousClass() == false) goto L5;
            String r0 = "ViewHolder";
        L6:
            StringBuilder r1 = new StringBuilder(r0 + "{" + Integer.toHexString(hashCode()) + " position=" + this.mPosition + " id=" + this.mItemId + ", oldPos=" + this.mOldPosition + ", pLpos:" + this.mPreLayoutPosition);
            if (isScrap() == false) goto L14;
            r1.append(" scrap ");
            if (this.mInChangeScrap == false) goto L11;
            String r2 = "[changeScrap]";
        L12:
            r1.append(r2);
            goto L14
        L11:
            r2 = "[attachedScrap]";
        L14:
            if (isInvalid() == false) goto L17;
            r1.append(" invalid");
        L17:
            if (isBound() == true) goto L20;
            r1.append(" unbound");
        L20:
            if (needsUpdate() == false) goto L23;
            r1.append(" update");
        L23:
            if (isRemoved() == false) goto L26;
            r1.append(" removed");
        L26:
            if (shouldIgnore() == false) goto L29;
            r1.append(" ignored");
        L29:
            if (isTmpDetached() == false) goto L32;
            r1.append(" tmpDetached");
        L32:
            if (isRecyclable() == true) goto L35;
            r1.append(" not recyclable(" + this.mIsRecyclableCount + ")");
        L35:
            if (isAdapterPositionUnknown() == false) goto L38;
            r1.append(" undefined adapter position");
        L38:
            if (this.itemView.getParent() != null) goto L40;
            r1.append(" no parent");
        L40:
            r1.append("}");
            return r1.toString();
        L5:
            r0 = getClass().getSimpleName();
            goto L6
        }

        void unScrap() {
            this.mScrapContainer.J(this);
        }

        boolean wasReturnedFromScrap() {
            if ((this.mFlags & 32) == 0) goto L5;
            return true;
        L5:
            return false;
        }
    }

    class b implements Runnable {
        final /* synthetic */ RecyclerView a;

        b(RecyclerView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            ItemAnimator r0 = this.a.mItemAnimator;
            if (r0 == null) goto L5;
            r0.runPendingAnimations();
        L5:
            this.a.mPostedAnimatorRunner = false;
        }
    }

    class c implements Interpolator {
        c() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float r3) {
            float r4 = r3 - 1.0f;
            return ((((r4 * r4) * r4) * r4) * r4) + 1.0f;
        }
    }

    class d implements androidx.recyclerview.widget.a0.b {
        final /* synthetic */ RecyclerView a;

        d(RecyclerView r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.a0.b
        public void a(a0 r2, ItemAnimator.c r3, ItemAnimator.c r4) {
            this.a.animateAppearance(r2, r3, r4);
        }

        @Override // androidx.recyclerview.widget.a0.b
        public void b(a0 r3) {
            RecyclerView r0 = this.a;
            r0.mLayout.removeAndRecycleView(r3.itemView, r0.mRecycler);
        }

        @Override // androidx.recyclerview.widget.a0.b
        public void c(a0 r2, @NonNull ItemAnimator.c r3, @Nullable ItemAnimator.c r4) {
            this.a.mRecycler.J(r2);
            this.a.animateDisappearance(r2, r3, r4);
        }

        @Override // androidx.recyclerview.widget.a0.b
        public void d(a0 r3, @NonNull ItemAnimator.c r4, @NonNull ItemAnimator.c r5) {
            r3.setIsRecyclable(false);
            RecyclerView r0 = this.a;
            boolean r1 = r0.mDataSetHasChangedAfterLayout;
            ItemAnimator r2 = r0.mItemAnimator;
            if (r1 == false) goto L8;
            if (r2.animateChange(r3, r3, r4, r5) == false) goto L11;
        L9:
            this.a.postAnimationRunner();
            return;
        L11:
            return;
        L8:
            if (r2.animatePersistence(r3, r4, r5) == true) goto L9;
        }
    }

    class e implements androidx.recyclerview.widget.f.b {
        final /* synthetic */ RecyclerView a;

        e(RecyclerView r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.f.b
        public View a(int r2) {
            return this.a.getChildAt(r2);
        }

        @Override // androidx.recyclerview.widget.f.b
        public void addView(View r2, int r3) {
            this.a.addView(r2, r3);
            this.a.dispatchChildAttached(r2);
        }

        @Override // androidx.recyclerview.widget.f.b
        public void b(View r2) {
            a0 r3 = RecyclerView.getChildViewHolderInt(r2);
            if (r3 == null) goto L6;
            r3.onEnteredHiddenState(this.a);
            return;
        }

        @Override // androidx.recyclerview.widget.f.b
        public int c() {
            return this.a.getChildCount();
        }

        @Override // androidx.recyclerview.widget.f.b
        public a0 d(View r1) {
            return RecyclerView.getChildViewHolderInt(r1);
        }

        @Override // androidx.recyclerview.widget.f.b
        public void e(View r3, int r4, ViewGroup.LayoutParams r5) {
            a0 r0 = RecyclerView.getChildViewHolderInt(r3);
            if (r0 != null) goto L5;
        L12:
            RecyclerView.access$000(this.a, r3, r4, r5);
            return;
        L5:
            if (r0.isTmpDetached() == false) goto L7;
        L11:
            r0.clearTmpDetachFlag();
            goto L12
        L7:
            if (r0.shouldIgnore() == true) goto L11;
            throw new IllegalArgumentException("Called attach on a child which is not detached: " + r0 + this.a.exceptionLabel());
        }

        @Override // androidx.recyclerview.widget.f.b
        public void f(int r4) {
            View r0 = a(r4);
            if (r0 == null) goto L14;
            a0 r1 = RecyclerView.getChildViewHolderInt(r0);
            if (r1 == null) goto L14;
            if (r1.isTmpDetached() == true) goto L9;
        L13:
            r1.addFlags(256);
            goto L14
        L9:
            if (r1.shouldIgnore() == true) goto L13;
            throw new IllegalArgumentException("called detach on an already detached child " + r1 + this.a.exceptionLabel());
        L14:
            RecyclerView.access$100(this.a, r4);
        }

        @Override // androidx.recyclerview.widget.f.b
        public int g(View r2) {
            return this.a.indexOfChild(r2);
        }

        @Override // androidx.recyclerview.widget.f.b
        public void h(View r2) {
            a0 r3 = RecyclerView.getChildViewHolderInt(r2);
            if (r3 == null) goto L6;
            r3.onLeftHiddenState(this.a);
            return;
        }

        @Override // androidx.recyclerview.widget.f.b
        public void removeAllViews() {
            int r0 = c();
            int r1 = 0;
        L3:
            if (r1 >= r0) goto L5;
            View r2 = a(r1);
            this.a.dispatchChildDetached(r2);
            r2.clearAnimation();
            r1 = r1 + 1;
            goto L3
        L5:
            this.a.removeAllViews();
        }

        @Override // androidx.recyclerview.widget.f.b
        public void removeViewAt(int r3) {
            View r0 = this.a.getChildAt(r3);
            if (r0 == null) goto L5;
            this.a.dispatchChildDetached(r0);
            r0.clearAnimation();
        L5:
            this.a.removeViewAt(r3);
        }
    }

    class f implements androidx.recyclerview.widget.a.InterfaceC0080a {
        final /* synthetic */ RecyclerView a;

        f(RecyclerView r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0080a
        public void a(int r2, int r3) {
            this.a.offsetPositionRecordsForMove(r2, r3);
            this.a.mItemsAddedOrRemoved = true;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0080a
        public void b(androidx.recyclerview.widget.a.b r1) {
            i(r1);
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0080a
        public void c(androidx.recyclerview.widget.a.b r1) {
            i(r1);
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0080a
        public a0 d(int r4) {
            a0 r5 = this.a.findViewHolderForPosition(r4, true);
            if (r5 != null) goto L6;
            return null;
        L6:
            if (this.a.mChildHelper.n(r5.itemView) == false) goto L8;
            return null;
        L8:
            return r5;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0080a
        public void e(int r2, int r3) {
            this.a.offsetPositionRecordsForInsert(r2, r3);
            this.a.mItemsAddedOrRemoved = true;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0080a
        public void f(int r3, int r4) {
            this.a.offsetPositionRecordsForRemove(r3, r4, true);
            RecyclerView r5 = this.a;
            r5.mItemsAddedOrRemoved = true;
            r5.mState.d += r4;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0080a
        public void g(int r3, int r4) {
            this.a.offsetPositionRecordsForRemove(r3, r4, false);
            this.a.mItemsAddedOrRemoved = true;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0080a
        public void h(int r2, int r3, Object r4) {
            this.a.viewRangeUpdate(r2, r3, r4);
            this.a.mItemsChanged = true;
        }

        void i(androidx.recyclerview.widget.a.b r5) {
            int r0 = r5.a;
            if (r0 != 1) goto L5;
            RecyclerView r1 = this.a;
            r1.mLayout.onItemsAdded(r1, r5.b, r5.d);
            return;
        L5:
            if (r0 != 2) goto L7;
            RecyclerView r2 = this.a;
            r2.mLayout.onItemsRemoved(r2, r5.b, r5.d);
            return;
        L7:
            if (r0 != 4) goto L9;
            RecyclerView r3 = this.a;
            r3.mLayout.onItemsUpdated(r3, r5.b, r5.d, r5.c);
            return;
        L9:
            if (r0 != 8) goto L19;
            RecyclerView r4 = this.a;
            r4.mLayout.onItemsMoved(r4, r5.b, r5.d, 1);
            return;
        }
    }

    static /* synthetic */ class g {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[Adapter.StateRestorationPolicy.values().length];
            a = r0;
            r0[Adapter.StateRestorationPolicy.PREVENT.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L8:
            a[Adapter.StateRestorationPolicy.PREVENT_WHEN_EMPTY.ordinal()] = 2;     // Catch: NoSuchFieldError -> L7
            return;
        }
    }

    static class h extends Observable<i> {
        h() {
        }

        public boolean a() {
            return !((Observable) this).mObservers.isEmpty();
        }

        public void b() {
            int r0 = ((Observable) this).mObservers.size() - 1;
        L3:
            if (r0 < 0) goto L5;
            ((i) ((Observable) this).mObservers.get(r0)).onChanged();
            r0 = r0 - 1;
            goto L3
        }

        public void c(int r4, int r5) {
            int r0 = ((Observable) this).mObservers.size() - 1;
        L3:
            if (r0 < 0) goto L5;
            ((i) ((Observable) this).mObservers.get(r0)).onItemRangeMoved(r4, r5, 1);
            r0 = r0 - 1;
            goto L3
        }

        public void d(int r2, int r3) {
            e(r2, r3, null);
        }

        public void e(int r3, int r4, @Nullable Object r5) {
            int r0 = ((Observable) this).mObservers.size() - 1;
        L3:
            if (r0 < 0) goto L5;
            ((i) ((Observable) this).mObservers.get(r0)).onItemRangeChanged(r3, r4, r5);
            r0 = r0 - 1;
            goto L3
        }

        public void f(int r3, int r4) {
            int r0 = ((Observable) this).mObservers.size() - 1;
        L3:
            if (r0 < 0) goto L5;
            ((i) ((Observable) this).mObservers.get(r0)).onItemRangeInserted(r3, r4);
            r0 = r0 - 1;
            goto L3
        }

        public void g(int r3, int r4) {
            int r0 = ((Observable) this).mObservers.size() - 1;
        L3:
            if (r0 < 0) goto L5;
            ((i) ((Observable) this).mObservers.get(r0)).onItemRangeRemoved(r3, r4);
            r0 = r0 - 1;
            goto L3
        }

        public void h() {
            int r0 = ((Observable) this).mObservers.size() - 1;
        L3:
            if (r0 < 0) goto L5;
            ((i) ((Observable) this).mObservers.get(r0)).onStateRestorationPolicyChanged();
            r0 = r0 - 1;
            goto L3
        }
    }

    public static abstract class i {
        public i() {
        }

        public void onChanged() {
        }

        public void onItemRangeChanged(int r1, int r2) {
        }

        public void onItemRangeChanged(int r1, int r2, @Nullable Object r3) {
            onItemRangeChanged(r1, r2);
        }

        public void onItemRangeInserted(int r1, int r2) {
        }

        public void onItemRangeMoved(int r1, int r2, int r3) {
        }

        public void onItemRangeRemoved(int r1, int r2) {
        }

        public void onStateRestorationPolicyChanged() {
        }
    }

    public interface j {
        int a(int r1, int r2);
    }

    private class k implements ItemAnimator.b {
        final /* synthetic */ RecyclerView a;

        k(RecyclerView r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator.b
        public void a(a0 r3) {
            r3.setIsRecyclable(true);
            if (r3.mShadowedHolder != null) goto L5;
        L7:
            r3.mShadowingHolder = null;
            if (r3.shouldBeKeptAsChild() == false) goto L10;
            return;
        L10:
            if (this.a.removeAnimatingView(r3.itemView) == false) goto L12;
            return;
        L12:
            if (r3.isTmpDetached() == false) goto L17;
            this.a.removeDetachedView(r3.itemView, false);
            return;
        L17:
            return;
        L5:
            if (r3.mShadowingHolder != null) goto L7;
            r3.mShadowedHolder = null;
            goto L7
        }
    }

    public static abstract class l {
        public l() {
        }

        @Deprecated
        public void getItemOffsets(@NonNull Rect r1, int r2, @NonNull RecyclerView r3) {
            r1.set(0, 0, 0, 0);
        }

        public void getItemOffsets(@NonNull Rect r1, @NonNull View r2, @NonNull RecyclerView r3, @NonNull x r4) {
            getItemOffsets(r1, ((LayoutParams) r2.getLayoutParams()).getViewLayoutPosition(), r3);
        }

        @Deprecated
        public void onDraw(@NonNull Canvas r1, @NonNull RecyclerView r2) {
        }

        public void onDraw(@NonNull Canvas r1, @NonNull RecyclerView r2, @NonNull x r3) {
            onDraw(r1, r2);
        }

        @Deprecated
        public void onDrawOver(@NonNull Canvas r1, @NonNull RecyclerView r2) {
        }

        public void onDrawOver(@NonNull Canvas r1, @NonNull RecyclerView r2, @NonNull x r3) {
            onDrawOver(r1, r2);
        }
    }

    public static abstract class m {
        boolean mAutoMeasure;
        androidx.recyclerview.widget.f mChildHelper;
        private int mHeight;
        private int mHeightMode;
        ViewBoundsCheck mHorizontalBoundCheck;
        private final ViewBoundsCheck.b mHorizontalBoundCheckCallback;
        boolean mIsAttachedToWindow;
        private boolean mItemPrefetchEnabled;
        private boolean mMeasurementCacheEnabled;
        int mPrefetchMaxCountObserved;
        boolean mPrefetchMaxObservedInInitialPrefetch;
        RecyclerView mRecyclerView;
        boolean mRequestedSimpleAnimations;

        @Nullable
        w mSmoothScroller;
        ViewBoundsCheck mVerticalBoundCheck;
        private final ViewBoundsCheck.b mVerticalBoundCheckCallback;
        private int mWidth;
        private int mWidthMode;

        class a implements ViewBoundsCheck.b {
            final /* synthetic */ m a;

            a(m r1) {
                this.a = r1;
            }

            @Override // androidx.recyclerview.widget.ViewBoundsCheck.b
            public View a(int r2) {
                return this.a.getChildAt(r2);
            }

            @Override // androidx.recyclerview.widget.ViewBoundsCheck.b
            public int b() {
                return this.a.getPaddingLeft();
            }

            @Override // androidx.recyclerview.widget.ViewBoundsCheck.b
            public int c() {
                return this.a.getWidth() - this.a.getPaddingRight();
            }

            @Override // androidx.recyclerview.widget.ViewBoundsCheck.b
            public int d(View r3) {
                LayoutParams r0 = (LayoutParams) r3.getLayoutParams();
                return this.a.getDecoratedLeft(r3) - ((ViewGroup.MarginLayoutParams) r0).leftMargin;
            }

            @Override // androidx.recyclerview.widget.ViewBoundsCheck.b
            public int e(View r3) {
                LayoutParams r0 = (LayoutParams) r3.getLayoutParams();
                return this.a.getDecoratedRight(r3) + ((ViewGroup.MarginLayoutParams) r0).rightMargin;
            }
        }

        class b implements ViewBoundsCheck.b {
            final /* synthetic */ m a;

            b(m r1) {
                this.a = r1;
            }

            @Override // androidx.recyclerview.widget.ViewBoundsCheck.b
            public View a(int r2) {
                return this.a.getChildAt(r2);
            }

            @Override // androidx.recyclerview.widget.ViewBoundsCheck.b
            public int b() {
                return this.a.getPaddingTop();
            }

            @Override // androidx.recyclerview.widget.ViewBoundsCheck.b
            public int c() {
                return this.a.getHeight() - this.a.getPaddingBottom();
            }

            @Override // androidx.recyclerview.widget.ViewBoundsCheck.b
            public int d(View r3) {
                LayoutParams r0 = (LayoutParams) r3.getLayoutParams();
                return this.a.getDecoratedTop(r3) - ((ViewGroup.MarginLayoutParams) r0).topMargin;
            }

            @Override // androidx.recyclerview.widget.ViewBoundsCheck.b
            public int e(View r3) {
                LayoutParams r0 = (LayoutParams) r3.getLayoutParams();
                return this.a.getDecoratedBottom(r3) + ((ViewGroup.MarginLayoutParams) r0).bottomMargin;
            }
        }

        public interface c {
            void a(int r1, int r2);
        }

        public static class d {
            public int a;
            public int b;
            public boolean c;
            public boolean d;

            public d() {
            }
        }

        public m() {
            a r0 = new a(this);
            this.mHorizontalBoundCheckCallback = r0;
            b r1 = new b(this);
            this.mVerticalBoundCheckCallback = r1;
            this.mHorizontalBoundCheck = new ViewBoundsCheck(r0);
            this.mVerticalBoundCheck = new ViewBoundsCheck(r1);
            this.mRequestedSimpleAnimations = false;
            this.mIsAttachedToWindow = false;
            this.mAutoMeasure = false;
            this.mMeasurementCacheEnabled = true;
            this.mItemPrefetchEnabled = true;
        }

        private void addViewInt(View r5, int r6, boolean r7) {
            a0 r0 = RecyclerView.getChildViewHolderInt(r5);
            if (r7 == false) goto L5;
        L8:
            this.mRecyclerView.mViewInfoStore.b(r0);
        L9:
            LayoutParams r8 = (LayoutParams) r5.getLayoutParams();
            if (r0.wasReturnedFromScrap() == true) goto L30;
            if (r0.isScrap() == true) goto L30;
            if (r5.getParent() != this.mRecyclerView) goto L24;
            int r1 = this.mChildHelper.m(r5);
            if (r6 != (-1)) goto L19;
            r6 = this.mChildHelper.g();
        L19:
            if (r1 == (-1)) goto L23;
            if (r1 == r6) goto L35;
            this.mRecyclerView.mLayout.moveView(r1, r6);
        L35:
            if (r8.mPendingInvalidate == false) goto L38;
            r0.itemView.invalidate();
            r8.mPendingInvalidate = false;
            return;
        L38:
            return;
        L23:
            throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.mRecyclerView.indexOfChild(r5) + this.mRecyclerView.exceptionLabel());
        L24:
            this.mChildHelper.a(r5, r6, false);
            r8.mInsetsDirty = true;
            w r9 = this.mSmoothScroller;
            if (r9 == null) goto L35;
            if (r9.isRunning() == false) goto L35;
            this.mSmoothScroller.onChildAttachedToWindow(r5);
        L30:
            if (r0.isScrap() == false) goto L32;
            r0.unScrap();
        L33:
            this.mChildHelper.c(r5, r6, r5.getLayoutParams(), false);
            goto L35
        L32:
            r0.clearReturnedFromScrapFlag();
            goto L33
        L5:
            if (r0.isRemoved() == true) goto L8;
            this.mRecyclerView.mViewInfoStore.p(r0);
            goto L9
        }

        public static int chooseSize(int r2, int r3, int r4) {
            int r0 = View.MeasureSpec.getMode(r2);
            int r5 = View.MeasureSpec.getSize(r2);
            if (r0 == Integer.MIN_VALUE) goto L9;
            if (r0 != 1073741824) goto L7;
            return r5;
        L7:
            return Math.max(r3, r4);
        L9:
            return Math.min(r5, Math.max(r3, r4));
        }

        private void detachViewInternal(int r1, @NonNull View r2) {
            this.mChildHelper.d(r1);
        }

        public static int getChildMeasureSpec(int r4, int r5, int r6, int r7, boolean r8) {
            int r9 = Math.max(0, r4 - r6);
            if (r8 == false) goto L11;
            if (r7 >= 0) goto L12;
            if (r7 != (-1)) goto L21;
            if (r5 == Integer.MIN_VALUE) goto L14;
            if (r5 == 0) goto L21;
            if (r5 != 1073741824) goto L21;
        L14:
            r7 = r9;
        L23:
            return View.MeasureSpec.makeMeasureSpec(r7, r5);
        L21:
            r5 = 0;
            r7 = 0;
        L12:
            r5 = 1073741824;
            goto L23
        L11:
            if (r7 >= 0) goto L12;
            if (r7 == (-1)) goto L14;
            if (r7 != (-2)) goto L21;
            if (r5 == Integer.MIN_VALUE) goto L20;
            if (r5 == 1073741824) goto L20;
            r5 = 0;
        L20:
            r5 = Integer.MIN_VALUE;
            goto L14
        }

        @Deprecated
        public static int getChildMeasureSpec(int r1, int r2, int r3, boolean r4) {
            int r5 = r1 - r2;
            int r6 = 0;
            int r7 = Math.max(0, r5);
            if (r4 == false) goto L7;
            if (r3 >= 0) goto L8;
        L6:
            r3 = 0;
        L17:
            return View.MeasureSpec.makeMeasureSpec(r3, r6);
        L8:
            r6 = 1073741824;
            goto L17
        L7:
            if (r3 >= 0) goto L8;
            if (r3 != (-1)) goto L14;
            r6 = 1073741824;
        L12:
            r3 = r7;
            goto L17
        L14:
            if (r3 != (-2)) goto L6;
            r6 = Integer.MIN_VALUE;
            goto L12
        }

        private int[] getChildRectangleOnScreenScrollAmount(View r10, Rect r11) {
            int[] r0 = new int[2];
            int r1 = getPaddingLeft();
            int r2 = getPaddingTop();
            int r3 = getWidth() - getPaddingRight();
            int r4 = getHeight() - getPaddingBottom();
            int r5 = (r10.getLeft() + r11.left) - r10.getScrollX();
            int r6 = (r10.getTop() + r11.top) - r10.getScrollY();
            int r12 = r11.width() + r5;
            int r13 = r11.height() + r6;
            int r7 = r5 - r1;
            int r8 = Math.min(0, r7);
            int r9 = r6 - r2;
            int r14 = Math.min(0, r9);
            int r15 = r12 - r3;
            int r16 = Math.max(0, r15);
            int r17 = Math.max(0, r13 - r4);
            if (getLayoutDirection() != 1) goto L7;
            if (r16 != 0) goto L11;
            r16 = Math.max(r8, r15);
        L11:
            if (r14 != 0) goto L14;
            r14 = Math.min(r9, r17);
        L14:
            r0[0] = r16;
            r0[1] = r14;
            return r0;
        L7:
            if (r8 != 0) goto L10;
            r8 = Math.min(r7, r16);
        L10:
            r16 = r8;
            goto L11
        }

        public static d getProperties(@NonNull Context r2, @Nullable AttributeSet r3, int r4, int r5) {
            d r0 = new d();
            TypedArray r6 = r2.obtainStyledAttributes(r3, new int[]{R.attr.orientation, R.attr.clipToPadding, R.attr.descendantFocusability, com.live.party.R.attr.fastScrollEnabled, com.live.party.R.attr.fastScrollHorizontalThumbDrawable, com.live.party.R.attr.fastScrollHorizontalTrackDrawable, com.live.party.R.attr.fastScrollVerticalThumbDrawable, com.live.party.R.attr.fastScrollVerticalTrackDrawable, com.live.party.R.attr.layoutManager, com.live.party.R.attr.reverseLayout, com.live.party.R.attr.spanCount, com.live.party.R.attr.stackFromEnd}, r4, r5);
            r0.a = r6.getInt(0, 1);
            r0.b = r6.getInt(10, 1);
            r0.c = r6.getBoolean(9, false);
            r0.d = r6.getBoolean(11, false);
            r6.recycle();
            return r0;
        }

        private boolean isFocusedChildVisibleAfterScrolling(RecyclerView r7, int r8, int r9) {
            View r10 = r7.getFocusedChild();
            if (r10 != null) goto L5;
            return false;
        L5:
            int r1 = getPaddingLeft();
            int r2 = getPaddingTop();
            int r3 = getWidth() - getPaddingRight();
            int r4 = getHeight() - getPaddingBottom();
            Rect r5 = this.mRecyclerView.mTempRect;
            getDecoratedBoundsWithMargins(r10, r5);
            if ((r5.left - r8) < r3) goto L8;
        L16:
            return false;
        L8:
            if ((r5.right - r8) <= r1) goto L16;
            if ((r5.top - r9) >= r4) goto L16;
            if ((r5.bottom - r9) <= r2) goto L16;
            return true;
        }

        private static boolean isMeasurementUpToDate(int r3, int r4, int r5) {
            int r0 = View.MeasureSpec.getMode(r4);
            int r6 = View.MeasureSpec.getSize(r4);
            if (r5 <= 0) goto L7;
            if (r3 == r5) goto L7;
            return false;
        L7:
            if (r0 == Integer.MIN_VALUE) goto L16;
            if (r0 != 0) goto L10;
            return true;
        L10:
            if (r0 == 1073741824) goto L12;
            return false;
        L12:
            if (r6 != r3) goto L19;
            return true;
        L19:
            return false;
        L16:
            if (r6 < r3) goto L20;
            return true;
        L20:
            return false;
        }

        private void scrapOrRecycleView(s r3, int r4, View r5) {
            a0 r0 = RecyclerView.getChildViewHolderInt(r5);
            if (r0.shouldIgnore() == false) goto L6;
            return;
        L6:
            if (r0.isInvalid() == true) goto L8;
        L12:
            detachViewAt(r4);
            r3.D(r5);
            this.mRecyclerView.mViewInfoStore.k(r0);
            return;
        L8:
            if (r0.isRemoved() == true) goto L12;
            if (this.mRecyclerView.mAdapter.hasStableIds() == true) goto L12;
            removeViewAt(r4);
            r3.C(r0);
        }

        public void addDisappearingView(View r2) {
            addDisappearingView(r2, -1);
        }

        public void addDisappearingView(View r2, int r3) {
            addViewInt(r2, r3, true);
        }

        public void addView(View r2) {
            addView(r2, -1);
        }

        public void addView(View r2, int r3) {
            addViewInt(r2, r3, false);
        }

        public void assertInLayoutOrScroll(String r2) {
            RecyclerView r0 = this.mRecyclerView;
            if (r0 == null) goto L6;
            r0.assertInLayoutOrScroll(r2);
            return;
        }

        public void assertNotInLayoutOrScroll(String r2) {
            RecyclerView r0 = this.mRecyclerView;
            if (r0 == null) goto L6;
            r0.assertNotInLayoutOrScroll(r2);
            return;
        }

        public void attachView(@NonNull View r2) {
            attachView(r2, -1);
        }

        public void attachView(@NonNull View r2, int r3) {
            attachView(r2, r3, (LayoutParams) r2.getLayoutParams());
        }

        public void attachView(@NonNull View r3, int r4, LayoutParams r5) {
            a0 r0 = RecyclerView.getChildViewHolderInt(r3);
            if (r0.isRemoved() == false) goto L5;
            this.mRecyclerView.mViewInfoStore.b(r0);
        L6:
            this.mChildHelper.c(r3, r4, r5, r0.isRemoved());
            return;
        L5:
            this.mRecyclerView.mViewInfoStore.p(r0);
            goto L6
        }

        public void calculateItemDecorationsForChild(@NonNull View r2, @NonNull Rect r3) {
            RecyclerView r0 = this.mRecyclerView;
            if (r0 != null) goto L6;
            r3.set(0, 0, 0, 0);
            return;
        L6:
            r3.set(r0.getItemDecorInsetsForChild(r2));
        }

        public boolean canScrollHorizontally() {
            return false;
        }

        public boolean canScrollVertically() {
            return false;
        }

        public boolean checkLayoutParams(LayoutParams r1) {
            if (r1 == null) goto L4;
            return true;
        L4:
            return false;
        }

        public void collectAdjacentPrefetchPositions(int r1, int r2, x r3, c r4) {
        }

        public void collectInitialPrefetchPositions(int r1, c r2) {
        }

        public int computeHorizontalScrollExtent(@NonNull x r1) {
            return 0;
        }

        public int computeHorizontalScrollOffset(@NonNull x r1) {
            return 0;
        }

        public int computeHorizontalScrollRange(@NonNull x r1) {
            return 0;
        }

        public int computeVerticalScrollExtent(@NonNull x r1) {
            return 0;
        }

        public int computeVerticalScrollOffset(@NonNull x r1) {
            return 0;
        }

        public int computeVerticalScrollRange(@NonNull x r1) {
            return 0;
        }

        public void detachAndScrapAttachedViews(@NonNull s r3) {
            int r0 = getChildCount() - 1;
        L3:
            if (r0 < 0) goto L5;
            scrapOrRecycleView(r3, r0, getChildAt(r0));
            r0 = r0 - 1;
            goto L3
        }

        public void detachAndScrapView(@NonNull View r2, @NonNull s r3) {
            scrapOrRecycleView(r3, this.mChildHelper.m(r2), r2);
        }

        public void detachAndScrapViewAt(int r2, @NonNull s r3) {
            scrapOrRecycleView(r3, r2, getChildAt(r2));
        }

        public void detachView(@NonNull View r2) {
            int r0 = this.mChildHelper.m(r2);
            if (r0 < 0) goto L6;
            detachViewInternal(r0, r2);
            return;
        }

        public void detachViewAt(int r2) {
            detachViewInternal(r2, getChildAt(r2));
        }

        void dispatchAttachedToWindow(RecyclerView r2) {
            this.mIsAttachedToWindow = true;
            onAttachedToWindow(r2);
        }

        void dispatchDetachedFromWindow(RecyclerView r2, s r3) {
            this.mIsAttachedToWindow = false;
            onDetachedFromWindow(r2, r3);
        }

        public void endAnimation(View r2) {
            ItemAnimator r0 = this.mRecyclerView.mItemAnimator;
            if (r0 == null) goto L6;
            r0.endAnimation(RecyclerView.getChildViewHolderInt(r2));
            return;
        }

        @Nullable
        public View findContainingItemView(@NonNull View r3) {
            RecyclerView r0 = this.mRecyclerView;
            if (r0 != null) goto L5;
            return null;
        L5:
            View r4 = r0.findContainingItemView(r3);
            if (r4 != null) goto L9;
            return null;
        L9:
            if (this.mChildHelper.n(r4) == false) goto L11;
            return null;
        L11:
            return r4;
        }

        @Nullable
        public View findViewByPosition(int r6) {
            int r0 = getChildCount();
            int r1 = 0;
        L3:
            if (r1 >= r0) goto L17;
            View r2 = getChildAt(r1);
            a0 r3 = RecyclerView.getChildViewHolderInt(r2);
            if (r3 == null) goto L16;
            if (r3.getLayoutPosition() != r6) goto L16;
            if (r3.shouldIgnore() == true) goto L16;
            if (this.mRecyclerView.mState.f() == true) goto L15;
            if (r3.isRemoved() == true) goto L16;
        L15:
            return r2;
        L16:
            r1 = r1 + 1;
            goto L3
        L17:
            return null;
        }

        public abstract LayoutParams generateDefaultLayoutParams();

        public LayoutParams generateLayoutParams(Context r2, AttributeSet r3) {
            return new LayoutParams(r2, r3);
        }

        public LayoutParams generateLayoutParams(ViewGroup.LayoutParams r2) {
            if ((r2 instanceof LayoutParams) == false) goto L7;
            return new LayoutParams((LayoutParams) r2);
        L7:
            if ((r2 instanceof ViewGroup.MarginLayoutParams) == false) goto L11;
            return new LayoutParams((ViewGroup.MarginLayoutParams) r2);
        L11:
            return new LayoutParams(r2);
        }

        public int getBaseline() {
            return -1;
        }

        public int getBottomDecorationHeight(@NonNull View r1) {
            return ((LayoutParams) r1.getLayoutParams()).mDecorInsets.bottom;
        }

        @Nullable
        public View getChildAt(int r2) {
            androidx.recyclerview.widget.f r0 = this.mChildHelper;
            if (r0 != null) goto L7;
            return null;
        L7:
            return r0.f(r2);
        }

        public int getChildCount() {
            androidx.recyclerview.widget.f r0 = this.mChildHelper;
            if (r0 != null) goto L7;
            return 0;
        L7:
            return r0.g();
        }

        public boolean getClipToPadding() {
            RecyclerView r0 = this.mRecyclerView;
            if (r0 != null) goto L5;
        L7:
            return false;
        L5:
            if (r0.mClipToPadding == false) goto L7;
            return true;
        }

        public int getColumnCountForAccessibility(@NonNull s r1, @NonNull x r2) {
            return -1;
        }

        public int getDecoratedBottom(@NonNull View r2) {
            return r2.getBottom() + getBottomDecorationHeight(r2);
        }

        public void getDecoratedBoundsWithMargins(@NonNull View r1, @NonNull Rect r2) {
            RecyclerView.getDecoratedBoundsWithMarginsInt(r1, r2);
        }

        public int getDecoratedLeft(@NonNull View r2) {
            return r2.getLeft() - getLeftDecorationWidth(r2);
        }

        public int getDecoratedMeasuredHeight(@NonNull View r3) {
            Rect r0 = ((LayoutParams) r3.getLayoutParams()).mDecorInsets;
            return (r3.getMeasuredHeight() + r0.top) + r0.bottom;
        }

        public int getDecoratedMeasuredWidth(@NonNull View r3) {
            Rect r0 = ((LayoutParams) r3.getLayoutParams()).mDecorInsets;
            return (r3.getMeasuredWidth() + r0.left) + r0.right;
        }

        public int getDecoratedRight(@NonNull View r2) {
            return r2.getRight() + getRightDecorationWidth(r2);
        }

        public int getDecoratedTop(@NonNull View r2) {
            return r2.getTop() - getTopDecorationHeight(r2);
        }

        @Nullable
        public View getFocusedChild() {
            RecyclerView r0 = this.mRecyclerView;
            if (r0 != null) goto L5;
            return null;
        L5:
            View r1 = r0.getFocusedChild();
            if (r1 != null) goto L8;
        L11:
            return null;
        L8:
            if (this.mChildHelper.n(r1) == true) goto L11;
            return r1;
        }

        @Px
        public int getHeight() {
            return this.mHeight;
        }

        public int getHeightMode() {
            return this.mHeightMode;
        }

        public int getItemCount() {
            RecyclerView r0 = this.mRecyclerView;
            if (r0 == null) goto L5;
            Adapter r1 = r0.getAdapter();
        L6:
            if (r1 != null) goto L10;
            return 0;
        L10:
            return r1.getItemCount();
        L5:
            r1 = null;
            goto L6
        }

        public int getItemViewType(@NonNull View r1) {
            return RecyclerView.getChildViewHolderInt(r1).getItemViewType();
        }

        public int getLayoutDirection() {
            return ViewCompat.G(this.mRecyclerView);
        }

        public int getLeftDecorationWidth(@NonNull View r1) {
            return ((LayoutParams) r1.getLayoutParams()).mDecorInsets.left;
        }

        @Px
        public int getMinimumHeight() {
            return ViewCompat.H(this.mRecyclerView);
        }

        @Px
        public int getMinimumWidth() {
            return ViewCompat.I(this.mRecyclerView);
        }

        @Px
        public int getPaddingBottom() {
            RecyclerView r0 = this.mRecyclerView;
            if (r0 != null) goto L7;
            return 0;
        L7:
            return r0.getPaddingBottom();
        }

        @Px
        public int getPaddingEnd() {
            RecyclerView r0 = this.mRecyclerView;
            if (r0 != null) goto L7;
            return 0;
        L7:
            return ViewCompat.L(r0);
        }

        @Px
        public int getPaddingLeft() {
            RecyclerView r0 = this.mRecyclerView;
            if (r0 != null) goto L7;
            return 0;
        L7:
            return r0.getPaddingLeft();
        }

        @Px
        public int getPaddingRight() {
            RecyclerView r0 = this.mRecyclerView;
            if (r0 != null) goto L7;
            return 0;
        L7:
            return r0.getPaddingRight();
        }

        @Px
        public int getPaddingStart() {
            RecyclerView r0 = this.mRecyclerView;
            if (r0 != null) goto L7;
            return 0;
        L7:
            return ViewCompat.M(r0);
        }

        @Px
        public int getPaddingTop() {
            RecyclerView r0 = this.mRecyclerView;
            if (r0 != null) goto L7;
            return 0;
        L7:
            return r0.getPaddingTop();
        }

        public int getPosition(@NonNull View r1) {
            return ((LayoutParams) r1.getLayoutParams()).getViewLayoutPosition();
        }

        public int getRightDecorationWidth(@NonNull View r1) {
            return ((LayoutParams) r1.getLayoutParams()).mDecorInsets.right;
        }

        public int getRowCountForAccessibility(@NonNull s r1, @NonNull x r2) {
            return -1;
        }

        public int getSelectionModeForAccessibility(@NonNull s r1, @NonNull x r2) {
            return 0;
        }

        public int getTopDecorationHeight(@NonNull View r1) {
            return ((LayoutParams) r1.getLayoutParams()).mDecorInsets.top;
        }

        public void getTransformedBoundingBox(@NonNull View r6, boolean r7, @NonNull Rect r8) {
            if (r7 == false) goto L4;
            Rect r9 = ((LayoutParams) r6.getLayoutParams()).mDecorInsets;
            r8.set(-r9.left, -r9.top, r6.getWidth() + r9.right, r6.getHeight() + r9.bottom);
        L6:
            if (this.mRecyclerView == null) goto L12;
            Matrix r10 = r6.getMatrix();
            if (r10 == null) goto L12;
            if (r10.isIdentity() == true) goto L12;
            RectF r0 = this.mRecyclerView.mTempRectF;
            r0.set(r8);
            r10.mapRect(r0);
            r8.set((int) Math.floor(r0.left), (int) Math.floor(r0.top), (int) Math.ceil(r0.right), (int) Math.ceil(r0.bottom));
        L12:
            r8.offset(r6.getLeft(), r6.getTop());
            return;
        L4:
            r8.set(0, 0, r6.getWidth(), r6.getHeight());
            goto L6
        }

        @Px
        public int getWidth() {
            return this.mWidth;
        }

        public int getWidthMode() {
            return this.mWidthMode;
        }

        boolean hasFlexibleChildInBothOrientations() {
            int r0 = getChildCount();
            int r2 = 0;
        L3:
            if (r2 >= r0) goto L11;
            ViewGroup.LayoutParams r3 = getChildAt(r2).getLayoutParams();
            if (r3.width >= 0) goto L10;
            if (r3.height >= 0) goto L10;
            return true;
        L10:
            r2 = r2 + 1;
            goto L3
        L11:
            return false;
        }

        public boolean hasFocus() {
            RecyclerView r0 = this.mRecyclerView;
            if (r0 != null) goto L5;
        L7:
            return false;
        L5:
            if (r0.hasFocus() == false) goto L7;
            return true;
        }

        public void ignoreView(@NonNull View r3) {
            ViewParent r0 = r3.getParent();
            RecyclerView r1 = this.mRecyclerView;
            if (r0 != r1) goto L9;
            if (r1.indexOfChild(r3) == (-1)) goto L9;
            a0 r4 = RecyclerView.getChildViewHolderInt(r3);
            r4.addFlags(TJ.FLAG_FORCESSE3);
            this.mRecyclerView.mViewInfoStore.q(r4);
            return;
        L9:
            throw new IllegalArgumentException("View should be fully attached to be ignored" + this.mRecyclerView.exceptionLabel());
        }

        public boolean isAttachedToWindow() {
            return this.mIsAttachedToWindow;
        }

        public boolean isAutoMeasureEnabled() {
            return this.mAutoMeasure;
        }

        public boolean isFocused() {
            RecyclerView r0 = this.mRecyclerView;
            if (r0 != null) goto L5;
        L7:
            return false;
        L5:
            if (r0.isFocused() == false) goto L7;
            return true;
        }

        public final boolean isItemPrefetchEnabled() {
            return this.mItemPrefetchEnabled;
        }

        public boolean isLayoutHierarchical(@NonNull s r1, @NonNull x r2) {
            return false;
        }

        public boolean isMeasurementCacheEnabled() {
            return this.mMeasurementCacheEnabled;
        }

        public boolean isSmoothScrolling() {
            w r0 = this.mSmoothScroller;
            if (r0 != null) goto L5;
        L7:
            return false;
        L5:
            if (r0.isRunning() == false) goto L7;
            return true;
        }

        public boolean isViewPartiallyVisible(@NonNull View r3, boolean r4, boolean r5) {
            if (this.mHorizontalBoundCheck.b(r3, 24579) == true) goto L5;
        L7:
            boolean r6 = false;
        L8:
            if (r4 == false) goto L11;
            return r6;
        L11:
            return !r6;
        L5:
            if (this.mVerticalBoundCheck.b(r3, 24579) == false) goto L7;
            r6 = true;
            goto L8
        }

        public void layoutDecorated(@NonNull View r3, int r4, int r5, int r6, int r7) {
            Rect r0 = ((LayoutParams) r3.getLayoutParams()).mDecorInsets;
            r3.layout(r4 + r0.left, r5 + r0.top, r6 - r0.right, r7 - r0.bottom);
        }

        public void layoutDecoratedWithMargins(@NonNull View r4, int r5, int r6, int r7, int r8) {
            LayoutParams r0 = (LayoutParams) r4.getLayoutParams();
            Rect r1 = r0.mDecorInsets;
            r4.layout((r5 + r1.left) + ((ViewGroup.MarginLayoutParams) r0).leftMargin, (r6 + r1.top) + ((ViewGroup.MarginLayoutParams) r0).topMargin, (r7 - r1.right) - ((ViewGroup.MarginLayoutParams) r0).rightMargin, (r8 - r1.bottom) - ((ViewGroup.MarginLayoutParams) r0).bottomMargin);
        }

        public void measureChild(@NonNull View r6, int r7, int r8) {
            LayoutParams r0 = (LayoutParams) r6.getLayoutParams();
            Rect r1 = this.mRecyclerView.getItemDecorInsetsForChild(r6);
            int r9 = r7 + (r1.left + r1.right);
            int r10 = r8 + (r1.top + r1.bottom);
            int r11 = getChildMeasureSpec(getWidth(), getWidthMode(), (getPaddingLeft() + getPaddingRight()) + r9, ((ViewGroup.MarginLayoutParams) r0).width, canScrollHorizontally());
            int r12 = getChildMeasureSpec(getHeight(), getHeightMode(), (getPaddingTop() + getPaddingBottom()) + r10, ((ViewGroup.MarginLayoutParams) r0).height, canScrollVertically());
            if (shouldMeasureChild(r6, r11, r12, r0) == false) goto L6;
            r6.measure(r11, r12);
            return;
        }

        public void measureChildWithMargins(@NonNull View r6, int r7, int r8) {
            LayoutParams r0 = (LayoutParams) r6.getLayoutParams();
            Rect r1 = this.mRecyclerView.getItemDecorInsetsForChild(r6);
            int r9 = r7 + (r1.left + r1.right);
            int r10 = r8 + (r1.top + r1.bottom);
            int r11 = getChildMeasureSpec(getWidth(), getWidthMode(), (((getPaddingLeft() + getPaddingRight()) + ((ViewGroup.MarginLayoutParams) r0).leftMargin) + ((ViewGroup.MarginLayoutParams) r0).rightMargin) + r9, ((ViewGroup.MarginLayoutParams) r0).width, canScrollHorizontally());
            int r12 = getChildMeasureSpec(getHeight(), getHeightMode(), (((getPaddingTop() + getPaddingBottom()) + ((ViewGroup.MarginLayoutParams) r0).topMargin) + ((ViewGroup.MarginLayoutParams) r0).bottomMargin) + r10, ((ViewGroup.MarginLayoutParams) r0).height, canScrollVertically());
            if (shouldMeasureChild(r6, r11, r12, r0) == false) goto L6;
            r6.measure(r11, r12);
            return;
        }

        public void moveView(int r3, int r4) {
            View r0 = getChildAt(r3);
            if (r0 == null) goto L7;
            detachViewAt(r3);
            attachView(r0, r4);
            return;
        L7:
            throw new IllegalArgumentException("Cannot move a child from non-existing index:" + r3 + this.mRecyclerView.toString());
        }

        public void offsetChildrenHorizontal(@Px int r2) {
            RecyclerView r0 = this.mRecyclerView;
            if (r0 == null) goto L6;
            r0.offsetChildrenHorizontal(r2);
            return;
        }

        public void offsetChildrenVertical(@Px int r2) {
            RecyclerView r0 = this.mRecyclerView;
            if (r0 == null) goto L6;
            r0.offsetChildrenVertical(r2);
            return;
        }

        public void onAdapterChanged(@Nullable Adapter r1, @Nullable Adapter r2) {
        }

        public boolean onAddFocusables(@NonNull RecyclerView r1, @NonNull ArrayList<View> r2, int r3, int r4) {
            return false;
        }

        @CallSuper
        public void onAttachedToWindow(RecyclerView r1) {
        }

        @Deprecated
        public void onDetachedFromWindow(RecyclerView r1) {
        }

        @CallSuper
        public void onDetachedFromWindow(RecyclerView r1, s r2) {
            onDetachedFromWindow(r1);
        }

        @Nullable
        public View onFocusSearchFailed(@NonNull View r1, int r2, @NonNull s r3, @NonNull x r4) {
            return null;
        }

        public void onInitializeAccessibilityEvent(@NonNull AccessibilityEvent r3) {
            RecyclerView r0 = this.mRecyclerView;
            onInitializeAccessibilityEvent(r0.mRecycler, r0.mState, r3);
        }

        public void onInitializeAccessibilityEvent(@NonNull s r2, @NonNull x r3, @NonNull AccessibilityEvent r4) {
            RecyclerView r5 = this.mRecyclerView;
            if (r5 == null) goto L20;
            if (r4 == null) goto L22;
            boolean r6 = true;
            if (r5.canScrollVertically(1) == false) goto L9;
        L16:
            r4.setScrollable(r6);
            Adapter r7 = this.mRecyclerView.mAdapter;
            if (r7 == null) goto L21;
            r4.setItemCount(r7.getItemCount());
            return;
        L21:
            return;
        L9:
            if (this.mRecyclerView.canScrollVertically(-1) == true) goto L16;
            if (this.mRecyclerView.canScrollHorizontally(-1) == true) goto L16;
            if (this.mRecyclerView.canScrollHorizontally(1) == true) goto L16;
            r6 = false;
            goto L16
        L22:
            return;
        }

        void onInitializeAccessibilityNodeInfo(androidx.core.view.accessibility.j r3) {
            RecyclerView r0 = this.mRecyclerView;
            onInitializeAccessibilityNodeInfo(r0.mRecycler, r0.mState, r3);
        }

        public void onInitializeAccessibilityNodeInfo(@NonNull s r4, @NonNull x r5, @NonNull androidx.core.view.accessibility.j r6) {
            if (this.mRecyclerView.canScrollVertically(-1) == false) goto L5;
        L6:
            r6.a(Segment.SIZE);
            r6.z0(true);
        L8:
            if (this.mRecyclerView.canScrollVertically(1) == false) goto L10;
        L11:
            r6.a(4096);
            r6.z0(true);
        L12:
            r6.f0(androidx.core.view.accessibility.j.b.b(getRowCountForAccessibility(r4, r5), getColumnCountForAccessibility(r4, r5), isLayoutHierarchical(r4, r5), getSelectionModeForAccessibility(r4, r5)));
            return;
        L10:
            if (this.mRecyclerView.canScrollHorizontally(1) == false) goto L12;
        L5:
            if (this.mRecyclerView.canScrollHorizontally(-1) == false) goto L8;
            goto L6
        }

        void onInitializeAccessibilityNodeInfoForItem(View r3, androidx.core.view.accessibility.j r4) {
            a0 r0 = RecyclerView.getChildViewHolderInt(r3);
            if (r0 != null) goto L5;
            return;
        L5:
            if (r0.isRemoved() == false) goto L7;
            return;
        L7:
            if (this.mChildHelper.n(r0.itemView) == true) goto L12;
            RecyclerView r1 = this.mRecyclerView;
            onInitializeAccessibilityNodeInfoForItem(r1.mRecycler, r1.mState, r3, r4);
            return;
        }

        public void onInitializeAccessibilityNodeInfoForItem(@NonNull s r1, @NonNull x r2, @NonNull View r3, @NonNull androidx.core.view.accessibility.j r4) {
        }

        @Nullable
        public View onInterceptFocusSearch(@NonNull View r1, int r2) {
            return null;
        }

        public void onItemsAdded(@NonNull RecyclerView r1, int r2, int r3) {
        }

        public void onItemsChanged(@NonNull RecyclerView r1) {
        }

        public void onItemsMoved(@NonNull RecyclerView r1, int r2, int r3, int r4) {
        }

        public void onItemsRemoved(@NonNull RecyclerView r1, int r2, int r3) {
        }

        public void onItemsUpdated(@NonNull RecyclerView r1, int r2, int r3) {
        }

        public void onItemsUpdated(@NonNull RecyclerView r1, int r2, int r3, @Nullable Object r4) {
            onItemsUpdated(r1, r2, r3);
        }

        public void onLayoutChildren(s r1, x r2) {
            Log.e("RecyclerView", "You must override onLayoutChildren(Recycler recycler, State state) ");
        }

        public void onLayoutCompleted(x r1) {
        }

        public void onMeasure(@NonNull s r1, @NonNull x r2, int r3, int r4) {
            this.mRecyclerView.defaultOnMeasure(r3, r4);
        }

        @Deprecated
        public boolean onRequestChildFocus(@NonNull RecyclerView r1, @NonNull View r2, @Nullable View r3) {
            if (isSmoothScrolling() == false) goto L5;
        L8:
            return true;
        L5:
            if (r1.isComputingLayout() == true) goto L8;
            return false;
        }

        public boolean onRequestChildFocus(@NonNull RecyclerView r1, @NonNull x r2, @NonNull View r3, @Nullable View r4) {
            return onRequestChildFocus(r1, r3, r4);
        }

        public void onRestoreInstanceState(Parcelable r1) {
        }

        @Nullable
        public Parcelable onSaveInstanceState() {
            return null;
        }

        public void onScrollStateChanged(int r1) {
        }

        void onSmoothScrollerStopped(w r2) {
            if (this.mSmoothScroller != r2) goto L6;
            this.mSmoothScroller = null;
            return;
        }

        boolean performAccessibilityAction(int r3, @Nullable Bundle r4) {
            RecyclerView r0 = this.mRecyclerView;
            return performAccessibilityAction(r0.mRecycler, r0.mState, r3, r4);
        }

        public boolean performAccessibilityAction(@NonNull s r8, @NonNull x r9, int r10, @Nullable Bundle r11) {
            RecyclerView r12 = this.mRecyclerView;
            if (r12 != null) goto L6;
            return false;
        L6:
            if (r10 == 4096) goto L18;
            if (r10 == 8192) goto L11;
            int r2 = 0;
            int r3 = 0;
        L26:
            if (r3 != 0) goto L29;
            if (r2 != 0) goto L29;
            return false;
        L29:
            this.mRecyclerView.smoothScrollBy(r2, r3, null, Integer.MIN_VALUE, true);
            return true;
        L11:
            if (r12.canScrollVertically(-1) == false) goto L13;
            int r13 = -((getHeight() - getPaddingTop()) - getPaddingBottom());
        L15:
            if (this.mRecyclerView.canScrollHorizontally(-1) == false) goto L25;
            int r14 = -((getWidth() - getPaddingLeft()) - getPaddingRight());
        L24:
            r3 = r13;
            r2 = r14;
        L25:
            r3 = r13;
            r2 = 0;
            goto L26
        L13:
            r13 = 0;
            goto L15
        L18:
            if (r12.canScrollVertically(1) == false) goto L20;
            r13 = (getHeight() - getPaddingTop()) - getPaddingBottom();
        L22:
            if (this.mRecyclerView.canScrollHorizontally(1) == false) goto L25;
            r14 = (getWidth() - getPaddingLeft()) - getPaddingRight();
            goto L24
        L20:
            r13 = 0;
            goto L22
        }

        boolean performAccessibilityActionForItem(@NonNull View r8, int r9, @Nullable Bundle r10) {
            RecyclerView r0 = this.mRecyclerView;
            return performAccessibilityActionForItem(r0.mRecycler, r0.mState, r8, r9, r10);
        }

        public boolean performAccessibilityActionForItem(@NonNull s r1, @NonNull x r2, @NonNull View r3, int r4, @Nullable Bundle r5) {
            return false;
        }

        public void postOnAnimation(Runnable r2) {
            RecyclerView r0 = this.mRecyclerView;
            if (r0 == null) goto L6;
            ViewCompat.p0(r0, r2);
            return;
        }

        public void removeAllViews() {
            int r0 = getChildCount() - 1;
        L3:
            if (r0 < 0) goto L5;
            this.mChildHelper.q(r0);
            r0 = r0 - 1;
            goto L3
        }

        public void removeAndRecycleAllViews(@NonNull s r3) {
            int r0 = getChildCount() - 1;
        L3:
            if (r0 < 0) goto L8;
            if (RecyclerView.getChildViewHolderInt(getChildAt(r0)).shouldIgnore() == true) goto L7;
            removeAndRecycleViewAt(r0, r3);
        L7:
            r0 = r0 - 1;
            goto L3
        }

        void removeAndRecycleScrapInt(s r7) {
            int r0 = r7.j();
            int r1 = r0 - 1;
        L3:
            if (r1 < 0) goto L15;
            View r2 = r7.n(r1);
            a0 r3 = RecyclerView.getChildViewHolderInt(r2);
            if (r3.shouldIgnore() == true) goto L14;
            r3.setIsRecyclable(false);
            if (r3.isTmpDetached() == false) goto L10;
            this.mRecyclerView.removeDetachedView(r2, false);
        L10:
            ItemAnimator r4 = this.mRecyclerView.mItemAnimator;
            if (r4 == null) goto L13;
            r4.endAnimation(r3);
        L13:
            r3.setIsRecyclable(true);
            r7.y(r2);
        L14:
            r1 = r1 - 1;
            goto L3
        L15:
            r7.e();
            if (r0 <= 0) goto L22;
            this.mRecyclerView.invalidate();
            return;
        }

        public void removeAndRecycleView(@NonNull View r1, @NonNull s r2) {
            removeView(r1);
            r2.B(r1);
        }

        public void removeAndRecycleViewAt(int r2, @NonNull s r3) {
            View r0 = getChildAt(r2);
            removeViewAt(r2);
            r3.B(r0);
        }

        public boolean removeCallbacks(Runnable r2) {
            RecyclerView r0 = this.mRecyclerView;
            if (r0 != null) goto L5;
            return false;
        L5:
            return r0.removeCallbacks(r2);
        }

        public void removeDetachedView(@NonNull View r3) {
            this.mRecyclerView.removeDetachedView(r3, false);
        }

        public void removeView(View r2) {
            this.mChildHelper.p(r2);
        }

        public void removeViewAt(int r2) {
            if (getChildAt(r2) == null) goto L6;
            this.mChildHelper.q(r2);
            return;
        }

        public boolean requestChildRectangleOnScreen(@NonNull RecyclerView r7, @NonNull View r8, @NonNull Rect r9, boolean r10) {
            return requestChildRectangleOnScreen(r7, r8, r9, r10, false);
        }

        public boolean requestChildRectangleOnScreen(@NonNull RecyclerView r3, @NonNull View r4, @NonNull Rect r5, boolean r6, boolean r7) {
            int[] r8 = getChildRectangleOnScreenScrollAmount(r4, r5);
            int r0 = r8[0];
            int r9 = r8[1];
            if (r7 == true) goto L5;
        L6:
            if (r0 != 0) goto L10;
            if (r9 != 0) goto L10;
        L9:
            return false;
        L10:
            if (r6 == false) goto L12;
            r3.scrollBy(r0, r9);
        L13:
            return true;
        L12:
            r3.smoothScrollBy(r0, r9);
            goto L13
        L5:
            if (isFocusedChildVisibleAfterScrolling(r3, r0, r9) == false) goto L9;
            goto L6
        }

        public void requestLayout() {
            RecyclerView r0 = this.mRecyclerView;
            if (r0 == null) goto L6;
            r0.requestLayout();
            return;
        }

        public void requestSimpleAnimationsInNextLayout() {
            this.mRequestedSimpleAnimations = true;
        }

        public int scrollHorizontallyBy(int r1, s r2, x r3) {
            return 0;
        }

        public void scrollToPosition(int r1) {
        }

        public int scrollVerticallyBy(int r1, s r2, x r3) {
            return 0;
        }

        @Deprecated
        public void setAutoMeasureEnabled(boolean r1) {
            this.mAutoMeasure = r1;
        }

        void setExactMeasureSpecsFrom(RecyclerView r3) {
            setMeasureSpecs(View.MeasureSpec.makeMeasureSpec(r3.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(r3.getHeight(), 1073741824));
        }

        public final void setItemPrefetchEnabled(boolean r2) {
            if (r2 == this.mItemPrefetchEnabled) goto L8;
            this.mItemPrefetchEnabled = r2;
            this.mPrefetchMaxCountObserved = 0;
            RecyclerView r3 = this.mRecyclerView;
            if (r3 == null) goto L9;
            r3.mRecycler.K();
            return;
        L9:
            return;
        }

        void setMeasureSpecs(int r2, int r3) {
            this.mWidth = View.MeasureSpec.getSize(r2);
            int r4 = View.MeasureSpec.getMode(r2);
            this.mWidthMode = r4;
            if (r4 == 0) goto L5;
        L7:
            this.mHeight = View.MeasureSpec.getSize(r3);
            int r5 = View.MeasureSpec.getMode(r3);
            this.mHeightMode = r5;
            if (r5 == 0) goto L10;
            return;
        L10:
            if (RecyclerView.ALLOW_SIZE_IN_UNSPECIFIED_SPEC == true) goto L14;
            this.mHeight = 0;
            return;
        L14:
            return;
        L5:
            if (RecyclerView.ALLOW_SIZE_IN_UNSPECIFIED_SPEC == true) goto L7;
            this.mWidth = 0;
            goto L7
        }

        public void setMeasuredDimension(int r2, int r3) {
            RecyclerView.access$300(this.mRecyclerView, r2, r3);
        }

        public void setMeasuredDimension(Rect r3, int r4, int r5) {
            int r0 = (r3.width() + getPaddingLeft()) + getPaddingRight();
            int r6 = (r3.height() + getPaddingTop()) + getPaddingBottom();
            setMeasuredDimension(chooseSize(r4, r0, getMinimumWidth()), chooseSize(r5, r6, getMinimumHeight()));
        }

        void setMeasuredDimensionFromChildren(int r9, int r10) {
            int r0 = getChildCount();
            if (r0 != 0) goto L6;
            this.mRecyclerView.defaultOnMeasure(r9, r10);
            return;
        L6:
            int r1 = 0;
            int r2 = Integer.MIN_VALUE;
            int r3 = Integer.MIN_VALUE;
            int r4 = Integer.MAX_VALUE;
            int r5 = Integer.MAX_VALUE;
        L7:
            if (r1 >= r0) goto L21;
            View r6 = getChildAt(r1);
            Rect r7 = this.mRecyclerView.mTempRect;
            getDecoratedBoundsWithMargins(r6, r7);
            int r8 = r7.left;
            if (r8 >= r4) goto L11;
            r4 = r8;
        L11:
            int r11 = r7.right;
            if (r11 <= r2) goto L14;
            r2 = r11;
        L14:
            int r12 = r7.top;
            if (r12 >= r5) goto L17;
            r5 = r12;
        L17:
            int r13 = r7.bottom;
            if (r13 <= r3) goto L20;
            r3 = r13;
        L20:
            r1 = r1 + 1;
            goto L7
        L21:
            this.mRecyclerView.mTempRect.set(r4, r5, r2, r3);
            setMeasuredDimension(this.mRecyclerView.mTempRect, r9, r10);
        }

        public void setMeasurementCacheEnabled(boolean r1) {
            this.mMeasurementCacheEnabled = r1;
        }

        void setRecyclerView(RecyclerView r2) {
            if (r2 != null) goto L4;
            this.mRecyclerView = null;
            this.mChildHelper = null;
            int r3 = 0;
            this.mWidth = 0;
        L5:
            this.mHeight = r3;
            this.mWidthMode = 1073741824;
            this.mHeightMode = 1073741824;
            return;
        L4:
            this.mRecyclerView = r2;
            this.mChildHelper = r2.mChildHelper;
            this.mWidth = r2.getWidth();
            r3 = r2.getHeight();
            goto L5
        }

        boolean shouldMeasureChild(View r3, int r4, int r5, LayoutParams r6) {
            if (r3.isLayoutRequested() == false) goto L5;
        L12:
            return true;
        L5:
            if (this.mMeasurementCacheEnabled == false) goto L12;
            if (isMeasurementUpToDate(r3.getWidth(), r4, ((ViewGroup.MarginLayoutParams) r6).width) == false) goto L12;
            if (isMeasurementUpToDate(r3.getHeight(), r5, ((ViewGroup.MarginLayoutParams) r6).height) == false) goto L12;
            return false;
        }

        boolean shouldMeasureTwice() {
            return false;
        }

        boolean shouldReMeasureChild(View r3, int r4, int r5, LayoutParams r6) {
            if (this.mMeasurementCacheEnabled == true) goto L5;
        L10:
            return true;
        L5:
            if (isMeasurementUpToDate(r3.getMeasuredWidth(), r4, ((ViewGroup.MarginLayoutParams) r6).width) == false) goto L10;
            if (isMeasurementUpToDate(r3.getMeasuredHeight(), r5, ((ViewGroup.MarginLayoutParams) r6).height) == false) goto L10;
            return false;
        }

        public void smoothScrollToPosition(RecyclerView r1, x r2, int r3) {
            Log.e("RecyclerView", "You must override smoothScrollToPosition to support smooth scrolling");
        }

        public void startSmoothScroll(w r2) {
            w r0 = this.mSmoothScroller;
            if (r0 == null) goto L8;
            if (r2 == r0) goto L8;
            if (r0.isRunning() == false) goto L8;
            this.mSmoothScroller.stop();
        L8:
            this.mSmoothScroller = r2;
            r2.start(this.mRecyclerView, this);
        }

        public void stopIgnoringView(@NonNull View r2) {
            a0 r3 = RecyclerView.getChildViewHolderInt(r2);
            r3.stopIgnoring();
            r3.resetInternal();
            r3.addFlags(4);
        }

        void stopSmoothScroller() {
            w r0 = this.mSmoothScroller;
            if (r0 == null) goto L6;
            r0.stop();
            return;
        }

        public boolean supportsPredictiveItemAnimations() {
            return false;
        }
    }

    public interface n {
        void a(@NonNull View r1);

        void c(@NonNull View r1);
    }

    public static abstract class o {
        public o() {
        }

        public abstract boolean a(int r1, int r2);
    }

    public interface p {
        boolean onInterceptTouchEvent(@NonNull RecyclerView r1, @NonNull MotionEvent r2);

        void onRequestDisallowInterceptTouchEvent(boolean r1);

        void onTouchEvent(@NonNull RecyclerView r1, @NonNull MotionEvent r2);
    }

    public static abstract class q {
        public q() {
        }

        public void onScrollStateChanged(@NonNull RecyclerView r1, int r2) {
        }

        public void onScrolled(@NonNull RecyclerView r1, int r2, int r3) {
        }
    }

    public static class r {
        SparseArray<a> a;
        private int b;

        static class a {
            final ArrayList<a0> a;
            int b;
            long c;
            long d;

            a() {
                this.a = new ArrayList();
                this.b = 5;
                this.c = 0;
                this.d = 0;
            }
        }

        public r() {
            this.a = new SparseArray();
            this.b = 0;
        }

        private a g(int r3) {
            a r0 = this.a.get(r3);
            if (r0 != null) goto L6;
            a r1 = new a();
            this.a.put(r3, r1);
            return r1;
        L6:
            return r0;
        }

        void a() {
            this.b++;
        }

        public void b() {
            int r0 = 0;
        L4:
            if (r0 >= this.a.size()) goto L6;
            this.a.valueAt(r0).a.clear();
            r0 = r0 + 1;
            goto L4
        }

        void c() {
            this.b--;
        }

        void d(int r3, long r4) {
            a r5 = g(r3);
            r5.d = j(r5.d, r4);
        }

        void e(int r3, long r4) {
            a r5 = g(r3);
            r5.c = j(r5.c, r4);
        }

        @Nullable
        public a0 f(int r3) {
            a r4 = this.a.get(r3);
            if (r4 != null) goto L5;
            return null;
        L5:
            if (r4.a.isEmpty() == true) goto L17;
            ArrayList<a0> r5 = r4.a;
            int r0 = r5.size() - 1;
        L7:
            if (r0 < 0) goto L18;
            if (r5.get(r0).isAttachedToTransitionOverlay() == false) goto L11;
            r0 = r0 - 1;
            goto L7
        L11:
            return r5.remove(r0);
        L18:
            return null;
        L17:
            return null;
        }

        void h(Adapter r1, Adapter r2, boolean r3) {
            if (r1 == null) goto L4;
            c();
        L4:
            if (r3 == false) goto L6;
        L8:
            if (r2 == null) goto L11;
            a();
            return;
        L11:
            return;
        L6:
            if (this.b != 0) goto L8;
            b();
            goto L8
        }

        public void i(a0 r4) {
            int r0 = r4.getItemViewType();
            ArrayList<a0> r1 = g(r0).a;
            if (this.a.get(r0).b > r1.size()) goto L5;
            return;
        L5:
            r4.resetInternal();
            r1.add(r4);
        }

        long j(long r5, long r7) {
            if (r5 != 0) goto L6;
            return r7;
        L6:
            return ((r5 / 4) * 3) + (r7 / 4);
        }

        public void k(int r2, int r3) {
            a r4 = g(r2);
            r4.b = r3;
            ArrayList<a0> r5 = r4.a;
        L4:
            if (r5.size() <= r3) goto L6;
            r5.remove(r5.size() - 1);
            goto L4
        }

        boolean l(int r5, long r6, long r8) {
            long r0 = g(r5).d;
            if (r0 != 0) goto L5;
        L8:
            return true;
        L5:
            if ((r6 + r0) < r8) goto L8;
            return false;
        }

        boolean m(int r5, long r6, long r8) {
            long r0 = g(r5).c;
            if (r0 != 0) goto L5;
        L8:
            return true;
        L5:
            if ((r6 + r0) < r8) goto L8;
            return false;
        }
    }

    public final class s {
        final ArrayList<a0> a;
        ArrayList<a0> b;
        final ArrayList<a0> c;
        private final List<a0> d;
        private int e;
        int f;
        r g;
        final /* synthetic */ RecyclerView h;

        public s(RecyclerView r2) {
            this.h = r2;
            ArrayList<a0> r3 = new ArrayList();
            this.a = r3;
            this.b = null;
            this.c = new ArrayList();
            this.d = Collections.unmodifiableList(r3);
            this.e = 2;
            this.f = 2;
        }

        private boolean H(@NonNull a0 r10, int r11, int r12, long r13) {
            r10.mBindingAdapter = null;
            r10.mOwnerRecyclerView = this.h;
            int r2 = r10.getItemViewType();
            long r7 = this.h.getNanoTime();
            if (r13 != Long.MAX_VALUE) goto L5;
        L8:
            this.h.mAdapter.bindViewHolder(r10, r11);
            long r14 = this.h.getNanoTime();
            this.g.d(r10.getItemViewType(), r14 - r7);
            b(r10);
            if (this.h.mState.f() == false) goto L13;
            r10.mPreLayoutPosition = r12;
            return true;
        L13:
            return true;
        L5:
            if (this.g.l(r2, r7, r13) == true) goto L8;
            return false;
        }

        private void b(a0 r3) {
            if (this.h.isAccessibilityEnabled() == false) goto L15;
            View r4 = r3.itemView;
            if (ViewCompat.E(r4) != 0) goto L7;
            ViewCompat.J0(r4, 1);
        L7:
            androidx.recyclerview.widget.w r0 = this.h.mAccessibilityDelegate;
            if (r0 != null) goto L10;
            return;
        L10:
            androidx.core.view.a r1 = r0.getItemDelegate();
            if ((r1 instanceof androidx.recyclerview.widget.w.a) == false) goto L13;
            ((androidx.recyclerview.widget.w.a) r1).b(r4);
        L13:
            ViewCompat.x0(r4, r1);
            return;
        }

        private void q(ViewGroup r5, boolean r6) {
            int r0 = r5.getChildCount() - 1;
        L3:
            if (r0 < 0) goto L8;
            View r2 = r5.getChildAt(r0);
            if ((r2 instanceof ViewGroup) == false) goto L7;
            q((ViewGroup) r2, true);
        L7:
            r0 = r0 - 1;
            goto L3
        L8:
            if (r6 == true) goto L11;
            return;
        L11:
            if (r5.getVisibility() != 4) goto L13;
            r5.setVisibility(0);
            r5.setVisibility(4);
            return;
        L13:
            int r7 = r5.getVisibility();
            r5.setVisibility(4);
            r5.setVisibility(r7);
        }

        private void r(a0 r2) {
            View r3 = r2.itemView;
            if ((r3 instanceof ViewGroup) == false) goto L6;
            q((ViewGroup) r3, false);
            return;
        }

        void A(int r3) {
            a(this.c.get(r3), true);
            this.c.remove(r3);
        }

        public void B(@NonNull View r4) {
            a0 r0 = RecyclerView.getChildViewHolderInt(r4);
            if (r0.isTmpDetached() == false) goto L6;
            this.h.removeDetachedView(r4, false);
        L6:
            if (r0.isScrap() == false) goto L9;
            r0.unScrap();
        L11:
            C(r0);
            if (this.h.mItemAnimator != null) goto L14;
            return;
        L14:
            if (r0.isRecyclable() == true) goto L18;
            this.h.mItemAnimator.endAnimation(r0);
            return;
        L18:
            return;
        L9:
            if (r0.wasReturnedFromScrap() == false) goto L11;
            r0.clearReturnedFromScrapFlag();
            goto L11
        }

        void C(a0 r7) {
            boolean r1 = false;
            boolean r2 = true;
            if (r7.isScrap() == false) goto L5;
        L58:
            StringBuilder r3 = new StringBuilder();
            r3.append("Scrapped or attached views may not be recycled. isScrap:");
            r3.append(r7.isScrap());
            r3.append(" isAttached:");
            if (r7.itemView.getParent() == null) goto L61;
            r1 = true;
        L61:
            r3.append(r1);
            r3.append(this.h.exceptionLabel());
            throw new IllegalArgumentException(r3.toString());
        L5:
            if (r7.itemView.getParent() != null) goto L58;
            if (r7.isTmpDetached() == true) goto L57;
            if (r7.shouldIgnore() == true) goto L55;
            boolean r0 = r7.doesTransientStatePreventRecycling();
            Adapter r4 = this.h.mAdapter;
            if (r4 == null) goto L17;
            if (r0 == false) goto L17;
            if (r4.onFailedToRecycleView(r7) == false) goto L17;
            boolean r5 = true;
        L18:
            if (r5 == true) goto L24;
            if (r7.isRecyclable() == true) goto L24;
        L22:
            r2 = false;
        L48:
            this.h.mViewInfoStore.q(r7);
            if (r1 == true) goto L65;
            if (r2 == true) goto L66;
            if (r0 == false) goto L67;
            r7.mBindingAdapter = null;
            r7.mOwnerRecyclerView = null;
            return;
        L67:
            return;
        L66:
            return;
        L65:
            return;
        L24:
            if (this.f > 0) goto L26;
        L44:
            boolean r6 = false;
        L45:
            if (r6 == true) goto L47;
            a(r7, true);
            r1 = r6;
            goto L48
        L47:
            r1 = r6;
            goto L22
        L26:
            if (r7.hasAnyOfTheFlags(526) == true) goto L44;
            int r8 = this.c.size();
            if (r8 < this.f) goto L32;
            if (r8 <= 0) goto L32;
            A(0);
            r8 = r8 - 1;
        L32:
            if (RecyclerView.ALLOW_THREAD_GAP_WORK == false) goto L43;
            if (r8 <= 0) goto L43;
            if (this.h.mPrefetchRegistry.d(r7.mPosition) == true) goto L43;
            int r9 = r8 - 1;
        L37:
            if (r9 < 0) goto L42;
            if (this.h.mPrefetchRegistry.d(this.c.get(r9).mPosition) == false) goto L42;
            r9 = r9 - 1;
        L42:
            r8 = r9 + 1;
        L43:
            this.c.add(r8, r7);
            r6 = true;
        L17:
            r5 = false;
            goto L18
        L55:
            throw new IllegalArgumentException("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle." + this.h.exceptionLabel());
        L57:
            throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + r7 + this.h.exceptionLabel());
        }

        void D(View r3) {
            a0 r4 = RecyclerView.getChildViewHolderInt(r3);
            if (r4.hasAnyOfTheFlags(12) == true) goto L14;
            if (r4.isUpdated() == false) goto L14;
            if (this.h.canReuseUpdatedViewHolder(r4) == true) goto L14;
            if (this.b != null) goto L12;
            this.b = new ArrayList();
        L12:
            r4.setScrapContainer(this, true);
            ArrayList<a0> r0 = this.b;
        L23:
            r0.add(r4);
            return;
        L14:
            if (r4.isInvalid() == true) goto L16;
        L22:
            r4.setScrapContainer(this, false);
            r0 = this.a;
            goto L23
        L16:
            if (r4.isRemoved() == true) goto L22;
            if (this.h.mAdapter.hasStableIds() == true) goto L22;
            throw new IllegalArgumentException("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool." + this.h.exceptionLabel());
        }

        void E(r r2) {
            r r0 = this.g;
            if (r0 == null) goto L5;
            r0.c();
        L5:
            this.g = r2;
            if (r2 != null) goto L8;
            return;
        L8:
            if (this.h.getAdapter() == null) goto L12;
            this.g.a();
            return;
        }

        void F(y r1) {
        }

        public void G(int r1) {
            this.e = r1;
            K();
        }

        @Nullable
        a0 I(int r17, boolean r18, long r19) {
            if (r17 < 0) goto L99;
            if (r17 >= this.h.mState.c()) goto L99;
            boolean r7 = true;
            if (this.h.mState.f() == false) goto L11;
            a0 r1 = h(r17);
            if (r1 == null) goto L12;
            boolean r4 = true;
        L13:
            if (r1 != null) goto L28;
            r1 = m(r17, r18);
            if (r1 == null) goto L28;
            if (L(r1) == true) goto L27;
            if (r18 == true) goto L26;
            r1.addFlags(4);
            if (r1.isScrap() == false) goto L23;
            this.h.removeDetachedView(r1.itemView, false);
            r1.unScrap();
        L25:
            C(r1);
            goto L26
        L23:
            if (r1.wasReturnedFromScrap() == false) goto L25;
            r1.clearReturnedFromScrapFlag();
        L26:
            r1 = null;
            goto L28
        L27:
            r4 = true;
        L28:
            if (r1 != null) goto L59;
            int r5 = this.h.mAdapterHelper.m(r17);
            if (r5 < 0) goto L58;
            if (r5 >= this.h.mAdapter.getItemCount()) goto L58;
            int r9 = this.h.mAdapter.getItemViewType(r5);
            if (this.h.mAdapter.hasStableIds() == false) goto L38;
            r1 = l(this.h.mAdapter.getItemId(r5), r9, r18);
            if (r1 == null) goto L38;
            r1.mPosition = r5;
            r4 = true;
        L38:
            if (r1 != null) goto L45;
            a0 r0 = i().f(r9);
            if (r0 == null) goto L44;
            r0.resetInternal();
            if (RecyclerView.FORCE_INVALIDATE_DISPLAY_LIST == false) goto L44;
            r(r0);
        L44:
            r1 = r0;
        L45:
            if (r1 != null) goto L59;
            long r2 = this.h.getNanoTime();
            if (r19 != Long.MAX_VALUE) goto L49;
        L51:
            RecyclerView r3 = this.h;
            a0 r6 = r3.mAdapter.createViewHolder(r3, r9);
            if (RecyclerView.ALLOW_THREAD_GAP_WORK == false) goto L56;
            RecyclerView r8 = RecyclerView.findNestedRecyclerView(r6.itemView);
            if (r8 == null) goto L56;
            r6.mNestedRecyclerView = new WeakReference(r8);
        L56:
            this.g.e(r9, this.h.getNanoTime() - r2);
            a0 r10 = r6;
        L60:
            boolean r11 = r4;
            if (r11 == false) goto L70;
            if (this.h.mState.f() == true) goto L70;
            if (r10.hasAnyOfTheFlags(Segment.SIZE) == false) goto L70;
            r10.setFlags(0, Segment.SIZE);
            if (this.h.mState.k == false) goto L70;
            int r12 = ItemAnimator.buildAdapterChangeFlagsForAnimations(r10) | 4096;
            RecyclerView r13 = this.h;
            this.h.recordAnimationInfoIfBouncedHiddenView(r10, r13.mItemAnimator.recordPreLayoutInformation(r13.mState, r10, r12, r10.getUnmodifiedPayloads()));
        L70:
            if (this.h.mState.f() == false) goto L75;
            if (r10.isBound() == false) goto L75;
            r10.mPreLayoutPosition = r17;
        L81:
            boolean r14 = false;
        L83:
            ViewGroup.LayoutParams r15 = r10.itemView.getLayoutParams();
            if (r15 != null) goto L88;
            ViewGroup.LayoutParams r16 = this.h.generateDefaultLayoutParams();
        L86:
            LayoutParams r20 = (LayoutParams) r16;
            r10.itemView.setLayoutParams(r20);
        L91:
            r20.mViewHolder = r10;
            if (r11 == false) goto L95;
            if (r14 == false) goto L95;
        L96:
            r20.mPendingInvalidate = r7;
            return r10;
        L95:
            r7 = false;
            goto L96
        L88:
            if (this.h.checkLayoutParams(r15) == true) goto L90;
            r16 = this.h.generateLayoutParams(r15);
            goto L86
        L90:
            r20 = (LayoutParams) r15;
        L75:
            if (r10.isBound() == true) goto L77;
        L82:
            r14 = H(r10, this.h.mAdapterHelper.m(r17), r17, r19);
            goto L83
        L77:
            if (r10.needsUpdate() == true) goto L82;
            if (r10.isInvalid() == false) goto L81;
        L49:
            if (this.g.m(r9, r2, r19) == true) goto L51;
            return null;
        L58:
            throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + r17 + "(offset:" + r5 + ").state:" + this.h.mState.c() + this.h.exceptionLabel());
        L59:
            r10 = r1;
        L12:
            r4 = false;
            goto L13
        L11:
            r1 = null;
        L99:
            throw new IndexOutOfBoundsException("Invalid item position " + r17 + "(" + r17 + "). Item count:" + this.h.mState.c() + this.h.exceptionLabel());
        }

        void J(a0 r2) {
            if (r2.mInChangeScrap == false) goto L5;
            ArrayList<a0> r0 = this.b;
        L6:
            r0.remove(r2);
            r2.mScrapContainer = null;
            r2.mInChangeScrap = false;
            r2.clearReturnedFromScrapFlag();
            return;
        L5:
            r0 = this.a;
            goto L6
        }

        void K() {
            m r0 = this.h.mLayout;
            if (r0 == null) goto L5;
            int r1 = r0.mPrefetchMaxCountObserved;
        L6:
            this.f = this.e + r1;
            int r2 = this.c.size() - 1;
        L7:
            if (r2 < 0) goto L11;
            if (this.c.size() <= this.f) goto L14;
            A(r2);
            r2 = r2 - 1;
            goto L7
        L14:
            return;
        L11:
            return;
        L5:
            r1 = 0;
            goto L6
        }

        boolean L(a0 r8) {
            if (r8.isRemoved() == true) goto L5;
            int r0 = r8.mPosition;
            if (r0 < 0) goto L23;
            if (r0 >= this.h.mAdapter.getItemCount()) goto L23;
            if (this.h.mState.f() == true) goto L16;
            if (this.h.mAdapter.getItemViewType(r8.mPosition) == r8.getItemViewType()) goto L16;
            return false;
        L16:
            if (this.h.mAdapter.hasStableIds() == true) goto L18;
            return true;
        L18:
            if (r8.getItemId() != this.h.mAdapter.getItemId(r8.mPosition)) goto L24;
            return true;
        L24:
            return false;
        L23:
            throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + r8 + this.h.exceptionLabel());
        L5:
            return this.h.mState.f();
        }

        void M(int r4, int r5) {
            int r6 = r5 + r4;
            int r0 = this.c.size() - 1;
        L3:
            if (r0 < 0) goto L12;
            a0 r1 = this.c.get(r0);
            if (r1 == null) goto L11;
            int r2 = r1.mPosition;
            if (r2 < r4) goto L11;
            if (r2 >= r6) goto L11;
            r1.addFlags(2);
            A(r0);
        L11:
            r0 = r0 - 1;
            goto L3
        }

        void a(@NonNull a0 r5, boolean r6) {
            RecyclerView.clearNestedRecyclerViewIfNotNested(r5);
            View r0 = r5.itemView;
            androidx.recyclerview.widget.w r1 = this.h.mAccessibilityDelegate;
            if (r1 == null) goto L9;
            androidx.core.view.a r2 = r1.getItemDelegate();
            if ((r2 instanceof androidx.recyclerview.widget.w.a) == false) goto L7;
            androidx.core.view.a r3 = ((androidx.recyclerview.widget.w.a) r2).a(r0);
        L8:
            ViewCompat.x0(r0, r3);
            goto L9
        L7:
            r3 = null;
        L9:
            if (r6 == false) goto L11;
            g(r5);
        L11:
            r5.mBindingAdapter = null;
            r5.mOwnerRecyclerView = null;
            i().i(r5);
        }

        public void c() {
            this.a.clear();
            z();
        }

        void d() {
            int r0 = this.c.size();
            int r1 = 0;
            int r2 = 0;
        L3:
            if (r2 >= r0) goto L5;
            this.c.get(r2).clearOldPosition();
            r2 = r2 + 1;
            goto L3
        L5:
            int r3 = this.a.size();
            int r4 = 0;
        L6:
            if (r4 >= r3) goto L8;
            this.a.get(r4).clearOldPosition();
            r4 = r4 + 1;
            goto L6
        L8:
            ArrayList<a0> r5 = this.b;
            if (r5 == null) goto L13;
            int r6 = r5.size();
        L11:
            if (r1 >= r6) goto L17;
            this.b.get(r1).clearOldPosition();
            r1 = r1 + 1;
            goto L11
        L17:
            return;
        }

        void e() {
            this.a.clear();
            ArrayList<a0> r0 = this.b;
            if (r0 == null) goto L6;
            r0.clear();
            return;
        }

        public int f(int r4) {
            if (r4 < 0) goto L11;
            if (r4 >= this.h.mState.c()) goto L11;
            if (this.h.mState.f() == true) goto L9;
            return r4;
        L9:
            return this.h.mAdapterHelper.m(r4);
        L11:
            throw new IndexOutOfBoundsException("invalid position " + r4 + ". State item count is " + this.h.mState.c() + this.h.exceptionLabel());
        }

        void g(@NonNull a0 r4) {
            t r0 = this.h.mRecyclerListener;
            if (r0 == null) goto L5;
            r0.a(r4);
        L5:
            int r1 = this.h.mRecyclerListeners.size();
            int r2 = 0;
        L6:
            if (r2 >= r1) goto L8;
            this.h.mRecyclerListeners.get(r2).a(r4);
            r2 = r2 + 1;
            goto L6
        L8:
            Adapter r3 = this.h.mAdapter;
            if (r3 == null) goto L11;
            r3.onViewRecycled(r4);
        L11:
            RecyclerView r5 = this.h;
            if (r5.mState == null) goto L16;
            r5.mViewInfoStore.q(r4);
            return;
        }

        a0 h(int r10) {
            ArrayList<a0> r0 = this.b;
            if (r0 == null) goto L32;
            int r1 = r0.size();
            if (r1 == 0) goto L32;
            int r2 = 0;
            int r3 = 0;
        L9:
            if (r3 >= r1) goto L18;
            a0 r5 = this.b.get(r3);
            if (r5.wasReturnedFromScrap() == true) goto L16;
            if (r5.getLayoutPosition() != r10) goto L16;
            r5.addFlags(32);
            return r5;
        L16:
            r3 = r3 + 1;
            goto L9
        L18:
            if (this.h.mAdapter.hasStableIds() == false) goto L32;
            int r11 = this.h.mAdapterHelper.m(r10);
            if (r11 <= 0) goto L32;
            if (r11 >= this.h.mAdapter.getItemCount()) goto L32;
            long r6 = this.h.mAdapter.getItemId(r11);
        L24:
            if (r2 >= r1) goto L32;
            a0 r12 = this.b.get(r2);
            if (r12.wasReturnedFromScrap() == true) goto L31;
            if (r12.getItemId() != r6) goto L31;
            r12.addFlags(32);
            return r12;
        L31:
            r2 = r2 + 1;
        L32:
            return null;
        }

        r i() {
            if (this.g != null) goto L6;
            this.g = new r();
        L6:
            return this.g;
        }

        int j() {
            return this.a.size();
        }

        @NonNull
        public List<a0> k() {
            return this.d;
        }

        a0 l(long r7, int r9, boolean r10) {
            int r0 = this.a.size() - 1;
        L3:
            if (r0 < 0) goto L19;
            a0 r1 = this.a.get(r0);
            if (r1.getItemId() != r7) goto L18;
            if (r1.wasReturnedFromScrap() == true) goto L18;
            if (r9 == r1.getItemViewType()) goto L10;
            if (r10 == true) goto L18;
            this.a.remove(r0);
            this.h.removeDetachedView(r1.itemView, false);
            y(r1.itemView);
            goto L18
        L10:
            r1.addFlags(32);
            if (r1.isRemoved() == true) goto L13;
        L15:
            return r1;
        L13:
            if (this.h.mState.f() == true) goto L15;
            r1.setFlags(2, 14);
        L18:
            r0 = r0 - 1;
            goto L3
        L19:
            int r2 = this.c.size();
        L20:
            r2 = r2 - 1;
            if (r2 < 0) goto L35;
            a0 r3 = this.c.get(r2);
            if (r3.getItemId() != r7) goto L20;
            if (r3.isAttachedToTransitionOverlay() == true) goto L20;
            if (r9 == r3.getItemViewType()) goto L28;
            if (r10 == true) goto L20;
            A(r2);
            return null;
        L28:
            if (r10 == true) goto L30;
            this.c.remove(r2);
        L30:
            return r3;
        L35:
            return null;
        }

        a0 m(int r6, boolean r7) {
            int r0 = this.a.size();
            int r1 = 0;
            int r2 = 0;
        L3:
            if (r2 >= r0) goto L17;
            a0 r3 = this.a.get(r2);
            if (r3.wasReturnedFromScrap() == true) goto L16;
            if (r3.getLayoutPosition() != r6) goto L16;
            if (r3.isInvalid() == true) goto L16;
            if (this.h.mState.h == true) goto L14;
            if (r3.isRemoved() == true) goto L16;
        L14:
            r3.addFlags(32);
            return r3;
        L16:
            r2 = r2 + 1;
            goto L3
        L17:
            if (r7 == true) goto L26;
            View r4 = this.h.mChildHelper.e(r6);
            if (r4 == null) goto L26;
            a0 r8 = RecyclerView.getChildViewHolderInt(r4);
            this.h.mChildHelper.s(r4);
            int r9 = this.h.mChildHelper.m(r4);
            if (r9 == (-1)) goto L25;
            this.h.mChildHelper.d(r9);
            D(r4);
            r8.addFlags(8224);
            return r8;
        L25:
            throw new IllegalStateException("layout index should not be -1 after unhiding a view:" + r8 + this.h.exceptionLabel());
        L26:
            int r5 = this.c.size();
        L27:
            if (r1 >= r5) goto L38;
            a0 r10 = this.c.get(r1);
            if (r10.isInvalid() == true) goto L37;
            if (r10.getLayoutPosition() != r6) goto L37;
            if (r10.isAttachedToTransitionOverlay() == true) goto L37;
            if (r7 == true) goto L36;
            this.c.remove(r1);
        L36:
            return r10;
        L37:
            r1 = r1 + 1;
            goto L27
        L38:
            return null;
        }

        View n(int r2) {
            return this.a.get(r2).itemView;
        }

        @NonNull
        public View o(int r2) {
            return p(r2, false);
        }

        View p(int r3, boolean r4) {
            return I(r3, r4, Long.MAX_VALUE).itemView;
        }

        void s() {
            int r0 = this.c.size();
            int r1 = 0;
        L3:
            if (r1 >= r0) goto L8;
            LayoutParams r2 = (LayoutParams) this.c.get(r1).itemView.getLayoutParams();
            if (r2 == null) goto L7;
            r2.mInsetsDirty = true;
        L7:
            r1 = r1 + 1;
            goto L3
        }

        void t() {
            int r0 = this.c.size();
            int r1 = 0;
        L3:
            if (r1 >= r0) goto L8;
            a0 r2 = this.c.get(r1);
            if (r2 == null) goto L7;
            r2.addFlags(6);
            r2.addChangePayload(null);
        L7:
            r1 = r1 + 1;
            goto L3
        L8:
            Adapter r3 = this.h.mAdapter;
            if (r3 != null) goto L11;
        L12:
            z();
            return;
        L11:
            if (r3.hasStableIds() == false) goto L12;
        }

        void u(int r6, int r7) {
            int r0 = this.c.size();
            int r2 = 0;
        L3:
            if (r2 >= r0) goto L10;
            a0 r3 = this.c.get(r2);
            if (r3 == null) goto L9;
            if (r3.mPosition < r6) goto L9;
            r3.offsetPosition(r7, false);
        L9:
            r2 = r2 + 1;
            goto L3
        }

        void v(int r9, int r10) {
            if (r9 >= r10) goto L4;
            int r0 = -1;
            int r1 = r9;
            int r2 = r10;
        L5:
            int r3 = this.c.size();
            int r5 = 0;
        L6:
            if (r5 >= r3) goto L17;
            a0 r6 = this.c.get(r5);
            if (r6 == null) goto L16;
            int r7 = r6.mPosition;
            if (r7 < r1) goto L16;
            if (r7 > r2) goto L16;
            if (r7 != r9) goto L15;
            r6.offsetPosition(r10 - r9, false);
            goto L16
        L15:
            r6.offsetPosition(r0, false);
        L16:
            r5 = r5 + 1;
            goto L6
        L17:
            return;
        L4:
            r0 = 1;
            r2 = r9;
            r1 = r10;
            goto L5
        }

        void w(int r5, int r6, boolean r7) {
            int r0 = r5 + r6;
            int r1 = this.c.size() - 1;
        L3:
            if (r1 < 0) goto L12;
            a0 r2 = this.c.get(r1);
            if (r2 == null) goto L11;
            int r3 = r2.mPosition;
            if (r3 < r0) goto L9;
            r2.offsetPosition(-r6, r7);
            goto L11
        L9:
            if (r3 < r5) goto L11;
            r2.addFlags(8);
            A(r1);
        L11:
            r1 = r1 - 1;
            goto L3
        }

        void x(Adapter r2, Adapter r3, boolean r4) {
            c();
            i().h(r2, r3, r4);
        }

        void y(View r2) {
            a0 r3 = RecyclerView.getChildViewHolderInt(r2);
            r3.mScrapContainer = null;
            r3.mInChangeScrap = false;
            r3.clearReturnedFromScrapFlag();
            C(r3);
        }

        void z() {
            int r0 = this.c.size() - 1;
        L3:
            if (r0 < 0) goto L5;
            A(r0);
            r0 = r0 - 1;
            goto L3
        L5:
            this.c.clear();
            if (RecyclerView.ALLOW_THREAD_GAP_WORK == false) goto L10;
            this.h.mPrefetchRegistry.b();
            return;
        }
    }

    public interface t {
        void a(@NonNull a0 r1);
    }

    private class u extends i {
        final /* synthetic */ RecyclerView b;

        u(RecyclerView r1) {
            this.b = r1;
        }

        void a() {
            if (RecyclerView.POST_UPDATES_ON_ANIMATION == false) goto L9;
            RecyclerView r0 = this.b;
            if (r0.mHasFixedSize == false) goto L9;
            if (r0.mIsAttached == false) goto L9;
            ViewCompat.p0(r0, r0.mUpdateChildViewsRunnable);
            return;
        L9:
            RecyclerView r1 = this.b;
            r1.mAdapterUpdateDuringMeasure = true;
            r1.requestLayout();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void onChanged() {
            this.b.assertNotInLayoutOrScroll(null);
            RecyclerView r0 = this.b;
            r0.mState.g = true;
            r0.processDataSetCompletelyChanged(true);
            if (this.b.mAdapterHelper.p() == true) goto L6;
            this.b.requestLayout();
            return;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void onItemRangeChanged(int r3, int r4, Object r5) {
            this.b.assertNotInLayoutOrScroll(null);
            if (this.b.mAdapterHelper.r(r3, r4, r5) == false) goto L6;
            a();
            return;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void onItemRangeInserted(int r3, int r4) {
            this.b.assertNotInLayoutOrScroll(null);
            if (this.b.mAdapterHelper.s(r3, r4) == false) goto L6;
            a();
            return;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void onItemRangeMoved(int r3, int r4, int r5) {
            this.b.assertNotInLayoutOrScroll(null);
            if (this.b.mAdapterHelper.t(r3, r4, r5) == false) goto L6;
            a();
            return;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void onItemRangeRemoved(int r3, int r4) {
            this.b.assertNotInLayoutOrScroll(null);
            if (this.b.mAdapterHelper.u(r3, r4) == false) goto L6;
            a();
            return;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void onStateRestorationPolicyChanged() {
            RecyclerView r0 = this.b;
            if (r0.mPendingSavedState != null) goto L5;
            return;
        L5:
            Adapter r1 = r0.mAdapter;
            if (r1 != null) goto L8;
            return;
        L8:
            if (r1.canRestoreState() == false) goto L12;
            this.b.requestLayout();
            return;
        }
    }

    public static class v implements p {
        public v() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.p
        public void onRequestDisallowInterceptTouchEvent(boolean r1) {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.p
        public void onTouchEvent(@NonNull RecyclerView r1, @NonNull MotionEvent r2) {
        }
    }

    public static abstract class w {
        private m mLayoutManager;
        private boolean mPendingInitialRun;
        private RecyclerView mRecyclerView;
        private final a mRecyclingAction;
        private boolean mRunning;
        private boolean mStarted;
        private int mTargetPosition;
        private View mTargetView;

        public static class a {
            private int a;
            private int b;
            private int c;
            private int d;
            private Interpolator e;
            private boolean f;
            private int g;

            public a(@Px int r3, @Px int r4) {
                this(r3, r4, Integer.MIN_VALUE, null);
            }

            public a(@Px int r2, @Px int r3, int r4, @Nullable Interpolator r5) {
                this.d = -1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
                this.e = r5;
            }

            private void e() {
                if (this.e == null) goto L10;
                if (this.c >= 1) goto L10;
                throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
            L10:
                if (this.c < 1) goto L13;
                return;
            L13:
                throw new IllegalStateException("Scroll duration must be a positive number");
            }

            boolean a() {
                if (this.d < 0) goto L5;
                return true;
            L5:
                return false;
            }

            public void b(int r1) {
                this.d = r1;
            }

            void c(RecyclerView r6) {
                int r0 = this.d;
                if (r0 < 0) goto L7;
                this.d = -1;
                r6.jumpToPositionForSmoothScroller(r0);
                this.f = false;
                return;
            L7:
                if (this.f == false) goto L12;
                e();
                r6.mViewFlinger.e(this.a, this.b, this.c, this.e);
                int r7 = this.g + 1;
                this.g = r7;
                if (r7 <= 10) goto L11;
                Log.e("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
            L11:
                this.f = false;
                return;
            L12:
                this.g = 0;
            }

            public void d(@Px int r1, @Px int r2, int r3, @Nullable Interpolator r4) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
                this.e = r4;
                this.f = true;
            }
        }

        public interface b {
            @Nullable
            PointF computeScrollVectorForPosition(int r1);
        }

        public w() {
            this.mTargetPosition = -1;
            this.mRecyclingAction = new a(0, 0);
        }

        @Nullable
        public PointF computeScrollVectorForPosition(int r3) {
            Object r0 = getLayoutManager();
            if ((r0 instanceof b) == true) goto L5;
            Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + b.class.getCanonicalName());
            return null;
        L5:
            return ((b) r0).computeScrollVectorForPosition(r3);
        }

        public View findViewByPosition(int r2) {
            return this.mRecyclerView.mLayout.findViewByPosition(r2);
        }

        public int getChildCount() {
            return this.mRecyclerView.mLayout.getChildCount();
        }

        public int getChildPosition(View r2) {
            return this.mRecyclerView.getChildLayoutPosition(r2);
        }

        @Nullable
        public m getLayoutManager() {
            return this.mLayoutManager;
        }

        public int getTargetPosition() {
            return this.mTargetPosition;
        }

        @Deprecated
        public void instantScrollToPosition(int r2) {
            this.mRecyclerView.scrollToPosition(r2);
        }

        public boolean isPendingInitialRun() {
            return this.mPendingInitialRun;
        }

        public boolean isRunning() {
            return this.mRunning;
        }

        protected void normalize(@NonNull PointF r3) {
            float r0 = r3.x;
            float r1 = r3.y;
            float r2 = (float) Math.sqrt((r0 * r0) + (r1 * r1));
            r3.x /= r2;
            r3.y /= r2;
        }

        void onAnimation(int r7, int r8) {
            RecyclerView r0 = this.mRecyclerView;
            if (this.mTargetPosition == (-1)) goto L5;
            if (r0 == null) goto L5;
        L7:
            if (this.mPendingInitialRun == true) goto L9;
        L19:
            this.mPendingInitialRun = false;
            View r1 = this.mTargetView;
            if (r1 == null) goto L26;
            if (getChildPosition(r1) != this.mTargetPosition) goto L24;
            onTargetFound(this.mTargetView, r0.mState, this.mRecyclingAction);
            this.mRecyclingAction.c(r0);
            stop();
            goto L26
        L24:
            Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
            this.mTargetView = null;
        L26:
            if (this.mRunning == false) goto L33;
            onSeekTargetStep(r7, r8, r0.mState, this.mRecyclingAction);
            boolean r9 = this.mRecyclingAction.a();
            this.mRecyclingAction.c(r0);
            if (r9 == true) goto L30;
            return;
        L30:
            if (this.mRunning == false) goto L35;
            this.mPendingInitialRun = true;
            r0.mViewFlinger.d();
            return;
        L35:
            return;
        L33:
            return;
        L9:
            if (this.mTargetView != null) goto L19;
            if (this.mLayoutManager == null) goto L19;
            PointF r2 = computeScrollVectorForPosition(this.mTargetPosition);
            if (r2 == null) goto L19;
            float r3 = r2.x;
            if (r3 == 0.0f) goto L17;
        L18:
            r0.scrollStep((int) Math.signum(r3), (int) Math.signum(r2.y), null);
            goto L19
        L17:
            if (r2.y == 0.0f) goto L19;
        L5:
            stop();
            goto L7
        }

        protected void onChildAttachedToWindow(View r3) {
            if (getChildPosition(r3) != getTargetPosition()) goto L6;
            this.mTargetView = r3;
            return;
        }

        protected abstract void onSeekTargetStep(@Px int r1, @Px int r2, @NonNull x r3, @NonNull a r4);

        protected abstract void onStart();

        protected abstract void onStop();

        protected abstract void onTargetFound(@NonNull View r1, @NonNull x r2, @NonNull a r3);

        public void setTargetPosition(int r1) {
            this.mTargetPosition = r1;
        }

        void start(RecyclerView r3, m r4) {
            r3.mViewFlinger.f();
            if (this.mStarted == false) goto L5;
            Log.w("RecyclerView", "An instance of " + getClass().getSimpleName() + " was started more than once. Each instance of" + getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
        L5:
            this.mRecyclerView = r3;
            this.mLayoutManager = r4;
            int r5 = this.mTargetPosition;
            if (r5 == (-1)) goto L10;
            r3.mState.a = r5;
            this.mRunning = true;
            this.mPendingInitialRun = true;
            this.mTargetView = findViewByPosition(getTargetPosition());
            onStart();
            this.mRecyclerView.mViewFlinger.d();
            this.mStarted = true;
            return;
        L10:
            throw new IllegalArgumentException("Invalid target position");
        }

        protected final void stop() {
            if (this.mRunning == true) goto L5;
            return;
        L5:
            this.mRunning = false;
            onStop();
            this.mRecyclerView.mState.a = -1;
            this.mTargetView = null;
            this.mTargetPosition = -1;
            this.mPendingInitialRun = false;
            this.mLayoutManager.onSmoothScrollerStopped(this);
            this.mLayoutManager = null;
            this.mRecyclerView = null;
        }
    }

    public static class x {
        int a;
        private SparseArray<Object> b;
        int c;
        int d;
        int e;
        int f;
        boolean g;
        boolean h;
        boolean i;
        boolean j;
        boolean k;
        boolean l;
        int m;
        long n;
        int o;
        int p;
        int q;

        public x() {
            this.a = -1;
            this.e = 1;
        }

        void a(int r4) {
            if ((this.e & r4) == 0) goto L6;
            return;
        L6:
            throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(r4) + " but it is " + Integer.toBinaryString(this.e));
        }

        public boolean b() {
            return this.g;
        }

        public int c() {
            if (this.h == false) goto L6;
            return this.c - this.d;
        L6:
            return this.f;
        }

        public int d() {
            return this.a;
        }

        public boolean e() {
            if (this.a == (-1)) goto L5;
            return true;
        L5:
            return false;
        }

        public boolean f() {
            return this.h;
        }

        void g(Adapter r2) {
            this.e = 1;
            this.f = r2.getItemCount();
            this.h = false;
            this.i = false;
            this.j = false;
        }

        public boolean h() {
            return this.l;
        }

        public String toString() {
            return "State{mTargetPosition=" + this.a + ", mData=" + this.b + ", mItemCount=" + this.f + ", mIsMeasuring=" + this.j + ", mPreviousLayoutItemCount=" + this.c + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.d + ", mStructureChanged=" + this.g + ", mInPreLayout=" + this.h + ", mRunSimpleAnimations=" + this.k + ", mRunPredictiveAnimations=" + this.l + '}';
        }
    }

    public static abstract class y {
    }

    class z implements Runnable {
        private int a;
        private int b;
        OverScroller c;
        Interpolator d;
        private boolean f;
        private boolean g;
        final /* synthetic */ RecyclerView h;

        z(RecyclerView r3) {
            this.h = r3;
            Interpolator r0 = RecyclerView.sQuinticInterpolator;
            this.d = r0;
            this.c = new OverScroller(r3.getContext(), r0);
        }

        private int a(int r3, int r4) {
            int r5 = Math.abs(r3);
            int r6 = Math.abs(r4);
            if (r5 <= r6) goto L5;
            boolean r0 = true;
        L6:
            RecyclerView r1 = this.h;
            if (r0 == false) goto L9;
            int r2 = r1.getWidth();
        L10:
            if (r0 == true) goto L14;
            r5 = r6;
        L14:
            return Math.min((int) (((r5 / r2) + 1.0f) * 300.0f), AdError.SERVER_ERROR_CODE);
        L9:
            r2 = r1.getHeight();
            goto L10
        L5:
            r0 = false;
            goto L6
        }

        private void c() {
            this.h.removeCallbacks(this);
            ViewCompat.p0(this.h, this);
        }

        public void b(int r13, int r14) {
            this.h.setScrollState(2);
            this.b = 0;
            this.a = 0;
            Interpolator r0 = this.d;
            Interpolator r1 = RecyclerView.sQuinticInterpolator;
            if (r0 == r1) goto L5;
            this.d = r1;
            this.c = new OverScroller(this.h.getContext(), r1);
        L5:
            this.c.fling(0, 0, r13, r14, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
            d();
        }

        void d() {
            if (this.f == false) goto L5;
            this.g = true;
            return;
        L5:
            c();
        }

        public void e(int r7, int r8, int r9, @Nullable Interpolator r10) {
            if (r9 != Integer.MIN_VALUE) goto L5;
            r9 = a(r7, r8);
        L5:
            int r5 = r9;
            if (r10 != null) goto L9;
            r10 = RecyclerView.sQuinticInterpolator;
        L9:
            if (this.d == r10) goto L11;
            this.d = r10;
            this.c = new OverScroller(this.h.getContext(), r10);
        L11:
            this.b = 0;
            this.a = 0;
            this.h.setScrollState(2);
            this.c.startScroll(0, 0, r7, r8, r5);
            if (Build.VERSION.SDK_INT >= 23) goto L14;
            this.c.computeScrollOffset();
        L14:
            d();
        }

        public void f() {
            this.h.removeCallbacks(this);
            this.c.abortAnimation();
        }

        @Override // java.lang.Runnable
        public void run() {
            RecyclerView r1 = this.h;
            if (r1.mLayout != null) goto L6;
            f();
            return;
        L6:
            this.g = false;
            this.f = true;
            r1.consumePendingUpdateOperations();
            OverScroller r2 = this.c;
            if (r2.computeScrollOffset() == false) goto L85;
            int r4 = r2.getCurrX();
            int r5 = r2.getCurrY();
            int r6 = r4 - this.a;
            int r13 = r5 - this.b;
            this.a = r4;
            this.b = r5;
            RecyclerView r7 = this.h;
            int[] r10 = r7.mReusableIntPair;
            r10[0] = 0;
            r10[1] = 0;
            if (r7.dispatchNestedPreScroll(r6, r13, r10, null, 1) == false) goto L12;
            int[] r8 = this.h.mReusableIntPair;
            r6 = r6 - r8[0];
            r13 = r13 - r8[1];
        L12:
            if (this.h.getOverScrollMode() == 2) goto L14;
            this.h.considerReleasingGlowsOnScroll(r6, r13);
        L14:
            RecyclerView r9 = this.h;
            if (r9.mAdapter == null) goto L29;
            int[] r11 = r9.mReusableIntPair;
            r11[0] = 0;
            r11[1] = 0;
            r9.scrollStep(r6, r13, r11);
            RecyclerView r12 = this.h;
            int[] r14 = r12.mReusableIntPair;
            int r15 = r14[0];
            int r16 = r14[1];
            r6 = r6 - r15;
            r13 = r13 - r16;
            w r17 = r12.mLayout.mSmoothScroller;
            if (r17 == null) goto L31;
            if (r17.isPendingInitialRun() == true) goto L31;
            if (r17.isRunning() == false) goto L31;
            int r18 = this.h.mState.c();
            if (r18 != 0) goto L26;
            r17.stop();
            goto L31
        L26:
            if (r17.getTargetPosition() < r18) goto L28;
            r17.setTargetPosition(r18 - 1);
        L28:
            r17.onAnimation(r15, r16);
        L31:
            if (this.h.mItemDecorations.isEmpty() == true) goto L33;
            this.h.invalidate();
        L33:
            RecyclerView r19 = this.h;
            int[] r20 = r19.mReusableIntPair;
            r20[0] = 0;
            r20[1] = 0;
            r19.dispatchNestedScroll(r15, r16, r6, r13, null, 1, r20);
            RecyclerView r21 = this.h;
            int[] r22 = r21.mReusableIntPair;
            int r23 = r6 - r22[0];
            int r110 = r13 - r22[1];
            if (r15 != 0) goto L36;
            if (r16 != 0) goto L36;
        L38:
            if (RecyclerView.access$200(this.h) == true) goto L41;
            this.h.invalidate();
        L41:
            if (r2.getCurrX() != r2.getFinalX()) goto L43;
            boolean r24 = true;
        L45:
            if (r2.getCurrY() != r2.getFinalY()) goto L47;
            boolean r25 = true;
        L49:
            if (r2.isFinished() == true) goto L56;
            if (r24 == true) goto L52;
            if (r23 != 0) goto L52;
        L55:
            boolean r26 = false;
        L57:
            w r27 = this.h.mLayout.mSmoothScroller;
            if (r27 != null) goto L60;
        L62:
            boolean r28 = false;
        L63:
            if (r28 == true) goto L82;
            if (r26 == false) goto L82;
            if (this.h.getOverScrollMode() == 2) goto L80;
            int r3 = (int) r2.getCurrVelocity();
            if (r23 >= 0) goto L70;
            int r29 = -r3;
        L73:
            if (r110 >= 0) goto L75;
            r3 = -r3;
        L78:
            this.h.absorbGlows(r29, r3);
            goto L80
        L75:
            if (r110 > 0) goto L78;
            r3 = 0;
            goto L78
        L70:
            if (r23 <= 0) goto L72;
            r29 = r3;
            goto L73
        L72:
            r29 = 0;
        L80:
            if (RecyclerView.ALLOW_THREAD_GAP_WORK == false) goto L85;
            this.h.mPrefetchRegistry.b();
        L82:
            d();
            RecyclerView r30 = this.h;
            androidx.recyclerview.widget.k r31 = r30.mGapWorker;
            if (r31 == null) goto L85;
            r31.f(r30, r15, r16);
            goto L85
        L60:
            if (r27.isPendingInitialRun() == false) goto L62;
            r28 = true;
        L52:
            if (r25 == true) goto L56;
            if (r110 == 0) goto L55;
        L56:
            r26 = true;
            goto L57
        L47:
            r25 = false;
            goto L49
        L43:
            r24 = false;
        L36:
            r21.dispatchOnScrolled(r15, r16);
            goto L38
        L29:
            r16 = 0;
            r15 = 0;
        L85:
            w r32 = this.h.mLayout.mSmoothScroller;
            if (r32 != null) goto L88;
        L90:
            this.f = false;
            if (this.g == false) goto L93;
            c();
            return;
        L93:
            this.h.setScrollState(0);
            this.h.stopNestedScroll(1);
            return;
        L88:
            if (r32.isPendingInitialRun() == false) goto L90;
            r32.onAnimation(0, 0);
            goto L90
        }
    }

    static {
        NESTED_SCROLLING_ATTRS = new int[]{R.attr.nestedScrollingEnabled};
        int r1 = Build.VERSION.SDK_INT;
        FORCE_INVALIDATE_DISPLAY_LIST = false;
        if (r1 < 23) goto L5;
        boolean r2 = true;
    L6:
        ALLOW_SIZE_IN_UNSPECIFIED_SPEC = r2;
        POST_UPDATES_ON_ANIMATION = true;
        ALLOW_THREAD_GAP_WORK = true;
        FORCE_ABS_FOCUS_SEARCH_DIRECTION = false;
        IGNORE_DETACHED_FOCUSED_CHILD = false;
        Class<?> r3 = Integer.TYPE;
        LAYOUT_MANAGER_CONSTRUCTOR_SIGNATURE = new Class[]{Context.class, AttributeSet.class, r3, r3};
        sQuinticInterpolator = new c();
        return;
    L5:
        r2 = false;
        goto L6
    }

    public RecyclerView(@NonNull Context r2) {
        this(r2, null);
    }

    public RecyclerView(@NonNull Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, com.live.party.R.attr.recyclerViewStyle);
    }

    public RecyclerView(@NonNull Context r17, @Nullable AttributeSet r18, int r19) {
        super(r17, r18, r19);
        this.mObserver = new u(this);
        this.mRecycler = new s(this);
        this.mViewInfoStore = new androidx.recyclerview.widget.a0();
        this.mUpdateChildViewsRunnable = new a(this);
        this.mTempRect = new Rect();
        this.mTempRect2 = new Rect();
        this.mTempRectF = new RectF();
        this.mRecyclerListeners = new ArrayList();
        this.mItemDecorations = new ArrayList();
        this.mOnItemTouchListeners = new ArrayList();
        this.mInterceptRequestLayoutDepth = 0;
        this.mDataSetHasChangedAfterLayout = false;
        this.mDispatchItemsChangedEvent = false;
        this.mLayoutOrScrollCounter = 0;
        this.mDispatchScrollCounter = 0;
        this.mEdgeEffectFactory = new EdgeEffectFactory();
        this.mItemAnimator = new androidx.recyclerview.widget.g();
        this.mScrollState = 0;
        this.mScrollPointerId = -1;
        this.mScaledHorizontalScrollFactor = Float.MIN_VALUE;
        this.mScaledVerticalScrollFactor = Float.MIN_VALUE;
        this.mPreserveFocusAfterLayout = true;
        this.mViewFlinger = new z(this);
        if (ALLOW_THREAD_GAP_WORK == false) goto L5;
        androidx.recyclerview.widget.k.b r0 = new androidx.recyclerview.widget.k.b();
    L6:
        this.mPrefetchRegistry = r0;
        this.mState = new x();
        this.mItemsAddedOrRemoved = false;
        this.mItemsChanged = false;
        this.mItemAnimatorListener = new k(this);
        this.mPostedAnimatorRunner = false;
        this.mMinMaxLayoutPositions = new int[2];
        this.mScrollOffset = new int[2];
        this.mNestedOffsets = new int[2];
        this.mReusableIntPair = new int[2];
        this.mPendingAccessibilityImportanceChange = new ArrayList();
        this.mItemAnimatorRunner = new b(this);
        this.mLastAutoMeasureNonExactMeasuredWidth = 0;
        this.mLastAutoMeasureNonExactMeasuredHeight = 0;
        this.mViewInfoProcessCallback = new d(this);
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration r1 = ViewConfiguration.get(r17);
        this.mTouchSlop = r1.getScaledTouchSlop();
        this.mScaledHorizontalScrollFactor = y2.b(r1, r17);
        this.mScaledVerticalScrollFactor = y2.e(r1, r17);
        this.mMinFlingVelocity = r1.getScaledMinimumFlingVelocity();
        this.mMaxFlingVelocity = r1.getScaledMaximumFlingVelocity();
        if (getOverScrollMode() != 2) goto L9;
        boolean r2 = true;
    L10:
        setWillNotDraw(r2);
        this.mItemAnimator.setListener(this.mItemAnimatorListener);
        initAdapterManager();
        initChildrenHelper();
        initAutofill();
        if (ViewCompat.E(this) != 0) goto L13;
        ViewCompat.J0(this, 1);
    L13:
        this.mAccessibilityManager = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new androidx.recyclerview.widget.w(this));
        TypedArray r15 = r17.obtainStyledAttributes(r18, new int[]{R.attr.orientation, R.attr.clipToPadding, R.attr.descendantFocusability, com.live.party.R.attr.fastScrollEnabled, com.live.party.R.attr.fastScrollHorizontalThumbDrawable, com.live.party.R.attr.fastScrollHorizontalTrackDrawable, com.live.party.R.attr.fastScrollVerticalThumbDrawable, com.live.party.R.attr.fastScrollVerticalTrackDrawable, com.live.party.R.attr.layoutManager, com.live.party.R.attr.reverseLayout, com.live.party.R.attr.spanCount, com.live.party.R.attr.stackFromEnd}, r19, 0);
        ViewCompat.v0(this, r17, new int[]{R.attr.orientation, R.attr.clipToPadding, R.attr.descendantFocusability, com.live.party.R.attr.fastScrollEnabled, com.live.party.R.attr.fastScrollHorizontalThumbDrawable, com.live.party.R.attr.fastScrollHorizontalTrackDrawable, com.live.party.R.attr.fastScrollVerticalThumbDrawable, com.live.party.R.attr.fastScrollVerticalTrackDrawable, com.live.party.R.attr.layoutManager, com.live.party.R.attr.reverseLayout, com.live.party.R.attr.spanCount, com.live.party.R.attr.stackFromEnd}, r18, r15, r19, 0);
        String r3 = r15.getString(8);
        if (r15.getInt(2, -1) != (-1)) goto L16;
        setDescendantFocusability(262144);
    L16:
        this.mClipToPadding = r15.getBoolean(1, true);
        boolean r4 = r15.getBoolean(3, false);
        this.mEnableFastScroller = r4;
        if (r4 == false) goto L19;
        initFastScroller((StateListDrawable) r15.getDrawable(6), r15.getDrawable(7), (StateListDrawable) r15.getDrawable(4), r15.getDrawable(5));
    L19:
        r15.recycle();
        createLayoutManager(r17, r3, r18, r19, 0);
        int[] r5 = NESTED_SCROLLING_ATTRS;
        TypedArray r12 = r17.obtainStyledAttributes(r18, r5, r19, 0);
        ViewCompat.v0(this, r17, r5, r18, r12, r19, 0);
        boolean r6 = r12.getBoolean(0, true);
        r12.recycle();
        setNestedScrollingEnabled(r6);
        return;
    L9:
        r2 = false;
        goto L10
    L5:
        r0 = null;
        goto L6
    }

    static /* synthetic */ void access$000(RecyclerView r0, View r1, int r2, ViewGroup.LayoutParams r3) {
        r0.attachViewToParent(r1, r2, r3);
    }

    static /* synthetic */ void access$100(RecyclerView r0, int r1) {
        r0.detachViewFromParent(r1);
    }

    static /* synthetic */ boolean access$200(RecyclerView r0) {
        return r0.awakenScrollBars();
    }

    static /* synthetic */ void access$300(RecyclerView r0, int r1, int r2) {
        r0.setMeasuredDimension(r1, r2);
    }

    private void addAnimatingView(a0 r6) {
        View r0 = r6.itemView;
        if (r0.getParent() != this) goto L5;
        boolean r1 = true;
    L6:
        this.mRecycler.J(getChildViewHolder(r0));
        if (r6.isTmpDetached() == false) goto L9;
        this.mChildHelper.c(r0, -1, r0.getLayoutParams(), true);
        return;
    L9:
        androidx.recyclerview.widget.f r7 = this.mChildHelper;
        if (r1 == true) goto L12;
        r7.b(r0, true);
        return;
    L12:
        r7.k(r0);
        return;
    L5:
        r1 = false;
        goto L6
    }

    private void animateChange(@NonNull a0 r2, @NonNull a0 r3, @NonNull ItemAnimator.c r4, @NonNull ItemAnimator.c r5, boolean r6, boolean r7) {
        r2.setIsRecyclable(false);
        if (r6 == false) goto L5;
        addAnimatingView(r2);
    L5:
        if (r2 == r3) goto L10;
        if (r7 == false) goto L8;
        addAnimatingView(r3);
    L8:
        r2.mShadowedHolder = r3;
        addAnimatingView(r2);
        this.mRecycler.J(r2);
        r3.setIsRecyclable(false);
        r3.mShadowingHolder = r2;
    L10:
        if (this.mItemAnimator.animateChange(r2, r3, r4, r5) == false) goto L13;
        postAnimationRunner();
        return;
    }

    private void cancelScroll() {
        resetScroll();
        setScrollState(0);
    }

    static void clearNestedRecyclerViewIfNotNested(@NonNull a0 r3) {
        WeakReference<RecyclerView> r0 = r3.mNestedRecyclerView;
        if (r0 == null) goto L20;
        Object r1 = r0.get();
    L5:
        View r2 = (View) r1;
    L7:
        if (r2 == null) goto L15;
        if (r2 == r3.itemView) goto L10;
        r1 = r2.getParent();
        if ((r1 instanceof View) == true) goto L5;
        r2 = null;
        goto L7
    L10:
        return;
    L15:
        r3.mNestedRecyclerView = null;
        return;
    }

    private void createLayoutManager(Context r8, String r9, AttributeSet r10, int r11, int r12) {
        if (r9 == null) goto L36;
        String r13 = r9.trim();
        if (r13.isEmpty() == true) goto L42;
        String r14 = getFullClassName(r8, r13);
    L21:
        e = move-exception;
        throw new IllegalStateException(r10.getPositionDescription() + ": Class is not a LayoutManager " + r14, e);
    L33:
        e = move-exception;
        throw new IllegalStateException(r10.getPositionDescription() + ": Unable to find LayoutManager " + r14, e);
    L24:
        e = move-exception;
        throw new IllegalStateException(r10.getPositionDescription() + ": Cannot access non-public constructor " + r14, e);
    L27:
        e = move-exception;
        throw new IllegalStateException(r10.getPositionDescription() + ": Could not instantiate the LayoutManager: " + r14, e);
    L30:
        e = move-exception;
        throw new IllegalStateException(r10.getPositionDescription() + ": Could not instantiate the LayoutManager: " + r14, e);
    L8:
        if (isInEditMode() == false) goto L10;
        ClassLoader r1 = getClass().getClassLoader();     // Catch: ClassCastException -> L21 IllegalAccessException -> L24 InstantiationException -> L27 InvocationTargetException -> L30 ClassNotFoundException -> L33
    L11:
        Class<? extends U> r2 = Class.forName(r14, false, r1).asSubclass(m.class);     // Catch: ClassCastException -> L21 IllegalAccessException -> L24 InstantiationException -> L27 InvocationTargetException -> L30 ClassNotFoundException -> L33
        Object[] r3 = null;
        Constructor r5 = r2.getConstructor(LAYOUT_MANAGER_CONSTRUCTOR_SIGNATURE);     // Catch: NoSuchMethodException -> L15 ClassCastException -> L21 IllegalAccessException -> L24 InstantiationException -> L27 InvocationTargetException -> L30 ClassNotFoundException -> L33
        r3 = new Object[]{r8, r10, Integer.valueOf(r11), Integer.valueOf(r12)};     // Catch: NoSuchMethodException -> L15 ClassCastException -> L21 IllegalAccessException -> L24 InstantiationException -> L27 InvocationTargetException -> L30 ClassNotFoundException -> L33
    L17:
        r5.setAccessible(true);     // Catch: ClassCastException -> L21 IllegalAccessException -> L24 InstantiationException -> L27 InvocationTargetException -> L30 ClassNotFoundException -> L33
        setLayoutManager((m) r5.newInstance(r3));     // Catch: ClassCastException -> L21 IllegalAccessException -> L24 InstantiationException -> L27 InvocationTargetException -> L30 ClassNotFoundException -> L33
        return;
    L15:
        e = move-exception;
        r5 = r2.getConstructor(new Class[0]);     // Catch: NoSuchMethodException -> L18 ClassCastException -> L21 IllegalAccessException -> L24 InstantiationException -> L27 InvocationTargetException -> L30 ClassNotFoundException -> L33
    L18:
        e = move-exception;
        e.initCause(e);     // Catch: ClassCastException -> L21 IllegalAccessException -> L24 InstantiationException -> L27 InvocationTargetException -> L30 ClassNotFoundException -> L33
        throw new IllegalStateException(r10.getPositionDescription() + ": Error creating LayoutManager " + r14, e);     // Catch: ClassCastException -> L21 IllegalAccessException -> L24 InstantiationException -> L27 InvocationTargetException -> L30 ClassNotFoundException -> L33
    L10:
        r1 = r8.getClassLoader();     // Catch: ClassCastException -> L21 IllegalAccessException -> L24 InstantiationException -> L27 InvocationTargetException -> L30 ClassNotFoundException -> L33
        goto L11
    L42:
        return;
    }

    private boolean didChildRangeChange(int r5, int r6) {
        findMinMaxChildLayoutPositions(this.mMinMaxLayoutPositions);
        int[] r0 = this.mMinMaxLayoutPositions;
        if (r0[0] == r5) goto L5;
    L6:
        return true;
    L5:
        if (r0[1] != r6) goto L6;
        return false;
    }

    private void dispatchContentChangedIfNecessary() {
        int r0 = this.mEatenAccessibilityChangeFlags;
        this.mEatenAccessibilityChangeFlags = 0;
        if (r0 != 0) goto L5;
        return;
    L5:
        if (isAccessibilityEnabled() == false) goto L9;
        AccessibilityEvent r1 = AccessibilityEvent.obtain();
        r1.setEventType(2048);
        AccessibilityEventCompat.b(r1, r0);
        sendAccessibilityEventUnchecked(r1);
        return;
    }

    private void dispatchLayoutStep1() {
        boolean r1 = true;
        this.mState.a(1);
        fillRemainingScrollValues(this.mState);
        this.mState.j = false;
        startInterceptRequestLayout();
        this.mViewInfoStore.f();
        onEnterLayoutOrScroll();
        processAdapterUpdatesAndSetAnimationFlags();
        saveFocusInfo();
        x r0 = this.mState;
        if (r0.k == true) goto L5;
    L7:
        r1 = false;
    L8:
        r0.i = r1;
        this.mItemsChanged = false;
        this.mItemsAddedOrRemoved = false;
        r0.h = r0.l;
        r0.f = this.mAdapter.getItemCount();
        findMinMaxChildLayoutPositions(this.mMinMaxLayoutPositions);
        if (this.mState.k == false) goto L32;
        int r2 = this.mChildHelper.g();
        int r3 = 0;
    L11:
        if (r3 >= r2) goto L32;
        a0 r4 = getChildViewHolderInt(this.mChildHelper.f(r3));
        if (r4.shouldIgnore() == true) goto L30;
        if (r4.isInvalid() == true) goto L17;
    L19:
        ItemAnimator.c r5 = this.mItemAnimator.recordPreLayoutInformation(this.mState, r4, ItemAnimator.buildAdapterChangeFlagsForAnimations(r4), r4.getUnmodifiedPayloads());
        this.mViewInfoStore.e(r4, r5);
        if (this.mState.i == false) goto L30;
        if (r4.isUpdated() == false) goto L30;
        if (r4.isRemoved() == true) goto L30;
        if (r4.shouldIgnore() == true) goto L30;
        if (r4.isInvalid() == true) goto L30;
        long r6 = getChangedHolderKey(r4);
        this.mViewInfoStore.c(r6, r4);
        goto L30
    L17:
        if (this.mAdapter.hasStableIds() == true) goto L19;
    L30:
        r3 = r3 + 1;
    L32:
        if (this.mState.l == false) goto L49;
        saveOldPositions();
        x r7 = this.mState;
        boolean r8 = r7.g;
        r7.g = false;
        this.mLayout.onLayoutChildren(this.mRecycler, r7);
        this.mState.g = r8;
        int r9 = 0;
    L35:
        if (r9 >= this.mChildHelper.g()) goto L49;
        a0 r10 = getChildViewHolderInt(this.mChildHelper.f(r9));
        if (r10.shouldIgnore() == true) goto L48;
        if (this.mViewInfoStore.i(r10) == true) goto L48;
        int r11 = ItemAnimator.buildAdapterChangeFlagsForAnimations(r10);
        boolean r12 = r10.hasAnyOfTheFlags(Segment.SIZE);
        if (r12 == true) goto L44;
        r11 = r11 | 4096;
    L44:
        ItemAnimator.c r13 = this.mItemAnimator.recordPreLayoutInformation(this.mState, r10, r11, r10.getUnmodifiedPayloads());
        if (r12 == false) goto L47;
        recordAnimationInfoIfBouncedHiddenView(r10, r13);
        goto L48
    L47:
        this.mViewInfoStore.a(r10, r13);
    L48:
        r9 = r9 + 1;
    L49:
        clearOldPositions();
        onExitLayoutOrScroll();
        stopInterceptRequestLayout(false);
        this.mState.e = 2;
        return;
    L5:
        if (this.mItemsChanged == false) goto L7;
        goto L7
    }

    private void dispatchLayoutStep2() {
        startInterceptRequestLayout();
        onEnterLayoutOrScroll();
        this.mState.a(6);
        this.mAdapterHelper.j();
        x r0 = this.mState;
        r0.f = this.mAdapter.getItemCount();
        this.mState.d = 0;
        if (this.mPendingSavedState != null) goto L5;
    L10:
        x r1 = this.mState;
        r1.h = false;
        this.mLayout.onLayoutChildren(this.mRecycler, r1);
        x r2 = this.mState;
        r2.g = false;
        if (r2.k == true) goto L13;
    L15:
        boolean r3 = false;
    L16:
        r2.k = r3;
        r2.e = 4;
        onExitLayoutOrScroll();
        stopInterceptRequestLayout(false);
        return;
    L13:
        if (this.mItemAnimator == null) goto L15;
        r3 = true;
        goto L16
    L5:
        if (this.mAdapter.canRestoreState() == false) goto L10;
        Parcelable r4 = this.mPendingSavedState.mLayoutState;
        if (r4 == null) goto L9;
        this.mLayout.onRestoreInstanceState(r4);
    L9:
        this.mPendingSavedState = null;
        goto L10
    }

    private void dispatchLayoutStep3() {
        this.mState.a(4);
        startInterceptRequestLayout();
        onEnterLayoutOrScroll();
        x r0 = this.mState;
        r0.e = 1;
        if (r0.k == false) goto L24;
        int r1 = this.mChildHelper.g() - 1;
    L5:
        if (r1 < 0) goto L23;
        a0 r5 = getChildViewHolderInt(this.mChildHelper.f(r1));
        if (r5.shouldIgnore() == true) goto L22;
        long r2 = getChangedHolderKey(r5);
        ItemAnimator.c r4 = this.mItemAnimator.recordPostLayoutInformation(this.mState, r5);
        a0 r6 = this.mViewInfoStore.g(r2);
        if (r6 != null) goto L12;
    L21:
        this.mViewInfoStore.d(r5, r4);
        goto L22
    L12:
        if (r6.shouldIgnore() == true) goto L21;
        boolean r8 = this.mViewInfoStore.h(r6);
        boolean r9 = this.mViewInfoStore.h(r5);
        if (r8 == false) goto L17;
        if (r6 == r5) goto L21;
    L17:
        ItemAnimator.c r7 = this.mViewInfoStore.n(r6);
        this.mViewInfoStore.d(r5, r4);
        ItemAnimator.c r10 = this.mViewInfoStore.m(r5);
        if (r7 != null) goto L20;
        handleMissingPreInfoForChangeError(r2, r5, r6);
        goto L22
    L20:
        animateChange(r6, r5, r7, r10, r8, r9);
    L22:
        r1 = r1 - 1;
        goto L5
    L23:
        this.mViewInfoStore.o(this.mViewInfoProcessCallback);
    L24:
        this.mLayout.removeAndRecycleScrapInt(this.mRecycler);
        x r3 = this.mState;
        r3.c = r3.f;
        this.mDataSetHasChangedAfterLayout = false;
        this.mDispatchItemsChangedEvent = false;
        r3.k = false;
        r3.l = false;
        this.mLayout.mRequestedSimpleAnimations = false;
        ArrayList<a0> r11 = this.mRecycler.b;
        if (r11 == null) goto L27;
        r11.clear();
    L27:
        m r12 = this.mLayout;
        if (r12.mPrefetchMaxObservedInInitialPrefetch == false) goto L30;
        r12.mPrefetchMaxCountObserved = 0;
        r12.mPrefetchMaxObservedInInitialPrefetch = false;
        this.mRecycler.K();
    L30:
        this.mLayout.onLayoutCompleted(this.mState);
        onExitLayoutOrScroll();
        stopInterceptRequestLayout(false);
        this.mViewInfoStore.f();
        int[] r13 = this.mMinMaxLayoutPositions;
        if (didChildRangeChange(r13[0], r13[1]) == false) goto L33;
        dispatchOnScrolled(0, 0);
    L33:
        recoverFocusFromState();
        resetFocusInfo();
    }

    private boolean dispatchToOnItemTouchListeners(MotionEvent r3) {
        p r0 = this.mInterceptingOnItemTouchListener;
        if (r0 == null) goto L5;
        r0.onTouchEvent(this, r3);
        int r4 = r3.getAction();
        if (r4 == 3) goto L13;
        if (r4 == 1) goto L13;
    L14:
        return true;
    L13:
        this.mInterceptingOnItemTouchListener = null;
        goto L14
    L5:
        if (r3.getAction() != 0) goto L9;
        return false;
    L9:
        return findInterceptingOnItemTouchListener(r3);
    }

    private boolean findInterceptingOnItemTouchListener(MotionEvent r7) {
        int r0 = r7.getAction();
        int r1 = this.mOnItemTouchListeners.size();
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L11;
        p r4 = this.mOnItemTouchListeners.get(r3);
        if (r4.onInterceptTouchEvent(this, r7) == false) goto L10;
        if (r0 == 3) goto L10;
        this.mInterceptingOnItemTouchListener = r4;
        return true;
    L10:
        r3 = r3 + 1;
        goto L3
    L11:
        return false;
    }

    private void findMinMaxChildLayoutPositions(int[] r9) {
        int r0 = this.mChildHelper.g();
        if (r0 != 0) goto L6;
        r9[0] = -1;
        r9[1] = -1;
        return;
    L6:
        int r3 = Integer.MAX_VALUE;
        int r4 = Integer.MIN_VALUE;
        int r5 = 0;
    L7:
        if (r5 >= r0) goto L17;
        a0 r6 = getChildViewHolderInt(this.mChildHelper.f(r5));
        if (r6.shouldIgnore() == true) goto L16;
        int r7 = r6.getLayoutPosition();
        if (r7 >= r3) goto L14;
        r3 = r7;
    L14:
        if (r7 <= r4) goto L16;
        r4 = r7;
    L16:
        r5 = r5 + 1;
        goto L7
    L17:
        r9[0] = r3;
        r9[1] = r4;
    }

    @Nullable
    static RecyclerView findNestedRecyclerView(@NonNull View r4) {
        if ((r4 instanceof ViewGroup) == true) goto L6;
        return null;
    L6:
        if ((r4 instanceof RecyclerView) == true) goto L8;
        ViewGroup r5 = (ViewGroup) r4;
        int r0 = r5.getChildCount();
        int r2 = 0;
    L10:
        if (r2 >= r0) goto L15;
        RecyclerView r3 = findNestedRecyclerView(r5.getChildAt(r2));
        if (r3 != null) goto L13;
        r2 = r2 + 1;
        goto L10
    L13:
        return r3;
    L15:
        return null;
    L8:
        return (RecyclerView) r4;
    }

    @Nullable
    private View findNextViewToFocus() {
        x r0 = this.mState;
        int r1 = r0.m;
        if (r1 != (-1)) goto L6;
        r1 = 0;
    L6:
        int r2 = r0.c();
        int r3 = r1;
    L7:
        if (r3 >= r2) goto L16;
        a0 r4 = findViewHolderForAdapterPosition(r3);
        if (r4 == null) goto L16;
        if (r4.itemView.hasFocusable() == true) goto L14;
        r3 = r3 + 1;
        goto L7
    L14:
        return r4.itemView;
    L16:
        int r5 = Math.min(r2, r1);
    L17:
        r5 = r5 - 1;
        if (r5 < 0) goto L27;
        a0 r6 = findViewHolderForAdapterPosition(r5);
        if (r6 == null) goto L21;
        if (r6.itemView.hasFocusable() == false) goto L17;
        return r6.itemView;
    L21:
        return null;
    L27:
        return null;
    }

    static a0 getChildViewHolderInt(View r0) {
        if (r0 != null) goto L6;
        return null;
    L6:
        return ((LayoutParams) r0.getLayoutParams()).mViewHolder;
    }

    static void getDecoratedBoundsWithMarginsInt(View r6, Rect r7) {
        LayoutParams r0 = (LayoutParams) r6.getLayoutParams();
        Rect r1 = r0.mDecorInsets;
        r7.set((r6.getLeft() - r1.left) - ((ViewGroup.MarginLayoutParams) r0).leftMargin, (r6.getTop() - r1.top) - ((ViewGroup.MarginLayoutParams) r0).topMargin, (r6.getRight() + r1.right) + ((ViewGroup.MarginLayoutParams) r0).rightMargin, (r6.getBottom() + r1.bottom) + ((ViewGroup.MarginLayoutParams) r0).bottomMargin);
    }

    private int getDeepestFocusedViewWithId(View r4) {
    L2:
        int r0 = r4.getId();
    L4:
        if (r4.isFocused() == true) goto L12;
        if ((r4 instanceof ViewGroup) == false) goto L12;
        if (r4.hasFocus() == false) goto L12;
        r4 = ((ViewGroup) r4).getFocusedChild();
        if (r4.getId() == (-1)) goto L4;
    L12:
        return r0;
    }

    private String getFullClassName(Context r3, String r4) {
        if (r4.charAt(0) != '.') goto L7;
        return r3.getPackageName() + r4;
    L7:
        if (r4.contains(".") == false) goto L10;
        return r4;
    L10:
        return RecyclerView.class.getPackage().getName() + '.' + r4;
    }

    private p0 getScrollingChildHelper() {
        if (this.mScrollingChildHelper != null) goto L6;
        this.mScrollingChildHelper = new p0(this);
    L6:
        return this.mScrollingChildHelper;
    }

    private void handleMissingPreInfoForChangeError(long r7, a0 r9, a0 r10) {
        int r0 = this.mChildHelper.g();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L18;
        a0 r2 = getChildViewHolderInt(this.mChildHelper.f(r1));
        if (r2 == r9) goto L17;
        if (getChangedHolderKey(r2) != r7) goto L17;
        Adapter r8 = this.mAdapter;
        if (r8 == null) goto L16;
        if (r8.hasStableIds() == false) goto L16;
        throw new IllegalStateException("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:" + r2 + " \n View Holder 2:" + r9 + exceptionLabel());
    L16:
        throw new IllegalStateException("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:" + r2 + " \n View Holder 2:" + r9 + exceptionLabel());
    L17:
        r1 = r1 + 1;
        goto L3
    L18:
        Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + r10 + " cannot be found but it is necessary for " + r9 + exceptionLabel());
    }

    private boolean hasUpdatedView() {
        int r0 = this.mChildHelper.g();
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L14;
        a0 r3 = getChildViewHolderInt(this.mChildHelper.f(r2));
        if (r3 == null) goto L13;
        if (r3.shouldIgnore() == true) goto L13;
        if (r3.isUpdated() == false) goto L13;
        return true;
    L13:
        r2 = r2 + 1;
        goto L3
    L14:
        return false;
    }

    @SuppressLint({"InlinedApi"})
    private void initAutofill() {
        if (ViewCompat.F(this) != 0) goto L6;
        ViewCompat.K0(this, 8);
        return;
    }

    private void initChildrenHelper() {
        this.mChildHelper = new androidx.recyclerview.widget.f(new e(this));
    }

    private boolean isPreferredNextFocus(View r10, View r11, int r12) {
        if (r11 == null) goto L89;
        if (r11 == this) goto L90;
        if (r11 != r10) goto L8;
        return false;
    L8:
        if (findContainingItemView(r11) != null) goto L11;
        return false;
    L11:
        if (r10 != null) goto L14;
        return true;
    L14:
        if (findContainingItemView(r10) != null) goto L16;
        return true;
    L16:
        this.mTempRect.set(0, 0, r10.getWidth(), r10.getHeight());
        this.mTempRect2.set(0, 0, r11.getWidth(), r11.getHeight());
        offsetDescendantRectToMyCoords(r10, this.mTempRect);
        offsetDescendantRectToMyCoords(r11, this.mTempRect2);
        byte r13 = -1;
        if (this.mLayout.getLayoutDirection() != 1) goto L19;
        int r14 = -1;
    L20:
        Rect r2 = this.mTempRect;
        int r3 = r2.left;
        Rect r4 = this.mTempRect2;
        int r5 = r4.left;
        if (r3 < r5) goto L25;
        if (r2.right <= r5) goto L25;
    L27:
        int r6 = r2.right;
        int r7 = r4.right;
        if (r6 > r7) goto L30;
        if (r3 >= r7) goto L30;
    L32:
        int r8 = 0;
    L33:
        int r9 = r2.top;
        int r15 = r4.top;
        if (r9 < r15) goto L38;
        if (r2.bottom <= r15) goto L38;
    L40:
        int r16 = r2.bottom;
        int r17 = r4.bottom;
        if (r16 > r17) goto L43;
        if (r9 >= r17) goto L43;
    L45:
        r13 = 0;
    L46:
        if (r12 != 1) goto L48;
        if (r13 < 0) goto L81;
        if (r13 == 0) goto L80;
        return false;
    L80:
        if ((r8 * r14) < 0) goto L81;
        return false;
    L81:
        return true;
    L48:
        if (r12 != 2) goto L50;
        if (r13 > 0) goto L75;
        if (r13 == 0) goto L74;
        return false;
    L74:
        if ((r8 * r14) > 0) goto L75;
        return false;
    L75:
        return true;
    L50:
        if (r12 != 17) goto L52;
        if (r8 >= 0) goto L86;
        return true;
    L86:
        return false;
    L52:
        if (r12 != 33) goto L54;
        if (r13 >= 0) goto L85;
        return true;
    L85:
        return false;
    L54:
        if (r12 != 66) goto L56;
        if (r8 <= 0) goto L84;
        return true;
    L84:
        return false;
    L56:
        if (r12 != 130) goto L61;
        if (r13 <= 0) goto L83;
        return true;
    L83:
        return false;
    L61:
        throw new IllegalArgumentException("Invalid direction: " + r12 + exceptionLabel());
    L43:
        if (r9 <= r15) goto L45;
    L38:
        if (r2.bottom >= r4.bottom) goto L40;
        r13 = 1;
    L30:
        if (r3 <= r5) goto L32;
        r8 = -1;
    L25:
        if (r2.right >= r4.right) goto L27;
        r8 = 1;
        goto L33
    L19:
        r14 = 1;
        goto L20
    L90:
        return false;
    L89:
        return false;
    }

    private void nestedScrollByInternal(int r12, int r13, @Nullable MotionEvent r14, int r15) {
        m r0 = this.mLayout;
        if (r0 != null) goto L7;
        Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        return;
    L7:
        if (this.mLayoutSuppressed == false) goto L9;
        return;
    L9:
        int[] r1 = this.mReusableIntPair;
        int r2 = 0;
        r1[0] = 0;
        r1[1] = 0;
        boolean r3 = r0.canScrollHorizontally();
        boolean r4 = this.mLayout.canScrollVertically();
        if (r4 == false) goto L12;
        int r5 = (r3 ? 1 : 0) | 2;
    L13:
        startNestedScroll(r5, r15);
        if (r3 == false) goto L16;
        int r6 = r12;
    L17:
        if (r4 == false) goto L19;
        int r7 = r13;
    L21:
        if (dispatchNestedPreScroll(r6, r7, this.mReusableIntPair, this.mScrollOffset, r15) == false) goto L23;
        int[] r8 = this.mReusableIntPair;
        r12 = r12 - r8[0];
        r13 = r13 - r8[1];
    L23:
        if (r3 == false) goto L25;
        int r9 = r12;
    L26:
        if (r4 == false) goto L28;
        r2 = r13;
    L28:
        scrollByInternal(r9, r2, r14, r15);
        androidx.recyclerview.widget.k r16 = this.mGapWorker;
        if (r16 == null) goto L33;
        if (r12 != 0) goto L32;
        if (r13 == 0) goto L33;
    L32:
        r16.f(this, r12, r13);
    L33:
        stopNestedScroll(r15);
        return;
    L25:
        r9 = 0;
        goto L26
    L19:
        r7 = 0;
        goto L21
    L16:
        r6 = 0;
        goto L17
    L12:
        r5 = r3 ? 1 : 0;
        goto L13
    }

    private void onPointerUp(MotionEvent r4) {
        int r0 = r4.getActionIndex();
        if (r4.getPointerId(r0) != this.mScrollPointerId) goto L9;
        if (r0 != 0) goto L6;
        int r1 = 1;
    L7:
        this.mScrollPointerId = r4.getPointerId(r1);
        int r2 = (int) (r4.getX(r1) + 0.5f);
        this.mLastTouchX = r2;
        this.mInitialTouchX = r2;
        int r5 = (int) (r4.getY(r1) + 0.5f);
        this.mLastTouchY = r5;
        this.mInitialTouchY = r5;
        return;
    L6:
        r1 = 0;
        goto L7
    }

    private boolean predictiveItemAnimationsEnabled() {
        if (this.mItemAnimator != null) goto L5;
    L7:
        return false;
    L5:
        if (this.mLayout.supportsPredictiveItemAnimations() == false) goto L7;
        return true;
    }

    private void processAdapterUpdatesAndSetAnimationFlags() {
        if (this.mDataSetHasChangedAfterLayout == false) goto L8;
        this.mAdapterHelper.y();
        if (this.mDispatchItemsChangedEvent == false) goto L8;
        this.mLayout.onItemsChanged(this);
    L8:
        if (predictiveItemAnimationsEnabled() == false) goto L10;
        this.mAdapterHelper.w();
    L11:
        boolean r1 = false;
        if (this.mItemsAddedOrRemoved == false) goto L14;
    L17:
        boolean r0 = true;
    L18:
        x r3 = this.mState;
        if (this.mFirstLayoutComplete == true) goto L21;
    L31:
        boolean r4 = false;
    L32:
        r3.k = r4;
        x r5 = this.mState;
        if (r5.k == false) goto L40;
        if (r0 == false) goto L40;
        if (this.mDataSetHasChangedAfterLayout == true) goto L40;
        if (predictiveItemAnimationsEnabled() == false) goto L40;
        r1 = true;
    L40:
        r5.l = r1;
        return;
    L21:
        if (this.mItemAnimator == null) goto L31;
        boolean r6 = this.mDataSetHasChangedAfterLayout;
        if (r6 == true) goto L27;
        if (r0 == true) goto L27;
        if (this.mLayout.mRequestedSimpleAnimations == false) goto L31;
    L27:
        if (r6 == true) goto L29;
    L30:
        r4 = true;
        goto L32
    L29:
        if (this.mAdapter.hasStableIds() == false) goto L31;
    L14:
        if (this.mItemsChanged == true) goto L17;
        r0 = false;
        goto L18
    L10:
        this.mAdapterHelper.j();
        goto L11
    }

    private void pullGlows(float r7, float r8, float r9, float r10) {
        boolean r1 = true;
        if (r8 >= 0.0f) goto L7;
        ensureLeftGlow();
        EdgeEffect r3 = this.mLeftGlow;
        float r4 = (-r8) / getWidth();
        float r11 = 1.0f - (r9 / getHeight());
    L5:
        androidx.core.widget.h.g(r3, r4, r11);
        boolean r12 = true;
    L11:
        if (r10 >= 0.0f) goto L14;
        ensureTopGlow();
        androidx.core.widget.h.g(this.mTopGlow, (-r10) / getHeight(), r7 / getWidth());
    L17:
        if (r1 == false) goto L19;
    L22:
        ViewCompat.o0(this);
        return;
    L19:
        if (r8 != 0.0f) goto L22;
        if (r10 != 0.0f) goto L22;
        return;
    L14:
        if (r10 <= 0.0f) goto L16;
        ensureBottomGlow();
        androidx.core.widget.h.g(this.mBottomGlow, r10 / getHeight(), 1.0f - (r7 / getWidth()));
        goto L17
    L16:
        r1 = r12;
        goto L17
    L7:
        if (r8 <= 0.0f) goto L9;
        ensureRightGlow();
        r3 = this.mRightGlow;
        r4 = r8 / getWidth();
        r11 = r9 / getHeight();
        goto L5
    L9:
        r12 = false;
        goto L11
    }

    private void recoverFocusFromState() {
        if (this.mPreserveFocusAfterLayout == true) goto L5;
        return;
    L5:
        if (this.mAdapter != null) goto L7;
        return;
    L7:
        if (hasFocus() == true) goto L9;
        return;
    L9:
        if (getDescendantFocusability() != 393216) goto L11;
        return;
    L11:
        if (getDescendantFocusability() != 131072) goto L16;
        if (isFocused() == false) goto L16;
        return;
    L16:
        if (isFocused() == true) goto L30;
        View r0 = getFocusedChild();
        if (IGNORE_DETACHED_FOCUSED_CHILD == false) goto L28;
        if (r0.getParent() == null) goto L24;
        if (r0.hasFocus() == true) goto L28;
    L24:
        if (this.mChildHelper.g() != 0) goto L30;
        requestFocus();
        return;
    L28:
        if (this.mChildHelper.n(r0) == true) goto L30;
        return;
    L30:
        View r4 = null;
        if (this.mState.n != (-1)) goto L33;
    L35:
        a0 r1 = null;
    L36:
        if (r1 == null) goto L44;
        if (this.mChildHelper.n(r1.itemView) == true) goto L44;
        if (r1.itemView.hasFocusable() == false) goto L44;
        r4 = r1.itemView;
    L46:
        if (r4 == null) goto L60;
        int r2 = this.mState.o;
        if (r2 == (-1)) goto L54;
        View r3 = r4.findViewById(r2);
        if (r3 == null) goto L54;
        if (r3.isFocusable() == false) goto L54;
        r4 = r3;
    L54:
        r4.requestFocus();
        return;
    L60:
        return;
    L44:
        if (this.mChildHelper.g() <= 0) goto L46;
        r4 = findNextViewToFocus();
        goto L46
    L33:
        if (this.mAdapter.hasStableIds() == false) goto L35;
        r1 = findViewHolderForItemId(this.mState.n);
        goto L36
    }

    private void releaseGlows() {
        EdgeEffect r0 = this.mLeftGlow;
        if (r0 == null) goto L5;
        r0.onRelease();
        boolean r1 = this.mLeftGlow.isFinished();
    L6:
        EdgeEffect r2 = this.mTopGlow;
        if (r2 == null) goto L9;
        r2.onRelease();
        r1 = r1 | this.mTopGlow.isFinished();
    L9:
        EdgeEffect r3 = this.mRightGlow;
        if (r3 == null) goto L12;
        r3.onRelease();
        r1 = r1 | this.mRightGlow.isFinished();
    L12:
        EdgeEffect r4 = this.mBottomGlow;
        if (r4 == null) goto L15;
        r4.onRelease();
        r1 = r1 | this.mBottomGlow.isFinished();
    L15:
        if (r1 == false) goto L18;
        ViewCompat.o0(this);
        return;
    L18:
        return;
    L5:
        r1 = false;
        goto L6
    }

    private void requestChildOnScreen(@NonNull View r12, @Nullable View r13) {
        if (r13 == null) goto L4;
        View r0 = r13;
    L5:
        this.mTempRect.set(0, 0, r0.getWidth(), r0.getHeight());
        ViewGroup.LayoutParams r1 = r0.getLayoutParams();
        if ((r1 instanceof LayoutParams) == false) goto L10;
        LayoutParams r2 = (LayoutParams) r1;
        if (r2.mInsetsDirty == true) goto L10;
        Rect r3 = r2.mDecorInsets;
        Rect r4 = this.mTempRect;
        r4.left -= r3.left;
        r4.right += r3.right;
        r4.top -= r3.top;
        r4.bottom += r3.bottom;
    L10:
        if (r13 == null) goto L12;
        offsetDescendantRectToMyCoords(r13, this.mTempRect);
        offsetRectIntoDescendantCoords(r12, this.mTempRect);
    L12:
        m r5 = this.mLayout;
        Rect r8 = this.mTempRect;
        boolean r9 = !this.mFirstLayoutComplete;
        if (r13 != null) goto L15;
        boolean r10 = true;
    L16:
        r5.requestChildRectangleOnScreen(this, r12, r8, r9, r10);
        return;
    L15:
        r10 = false;
        goto L16
    L4:
        r0 = r12;
        goto L5
    }

    private void resetFocusInfo() {
        x r0 = this.mState;
        r0.n = -1;
        r0.m = -1;
        r0.o = -1;
    }

    private void resetScroll() {
        VelocityTracker r0 = this.mVelocityTracker;
        if (r0 == null) goto L5;
        r0.clear();
    L5:
        stopNestedScroll(0);
        releaseGlows();
    }

    private void saveFocusInfo() {
        a0 r1 = null;
        if (this.mPreserveFocusAfterLayout == true) goto L5;
    L9:
        View r0 = null;
    L10:
        if (r0 == null) goto L13;
        r1 = findContainingViewHolder(r0);
    L13:
        if (r1 != null) goto L15;
        resetFocusInfo();
        return;
    L15:
        x r2 = this.mState;
        if (this.mAdapter.hasStableIds() == false) goto L18;
        long r3 = r1.getItemId();
    L19:
        r2.n = r3;
        x r4 = this.mState;
        if (this.mDataSetHasChangedAfterLayout == false) goto L23;
        int r5 = -1;
    L26:
        r4.m = r5;
        this.mState.o = getDeepestFocusedViewWithId(r1.itemView);
        return;
    L23:
        if (r1.isRemoved() == false) goto L25;
        r5 = r1.mOldPosition;
        goto L26
    L25:
        r5 = r1.getAbsoluteAdapterPosition();
        goto L26
    L18:
        r3 = -1;
        goto L19
    L5:
        if (hasFocus() == false) goto L9;
        if (this.mAdapter == null) goto L9;
        r0 = getFocusedChild();
        goto L10
    }

    private void setAdapterInternal(@Nullable Adapter r3, boolean r4, boolean r5) {
        Adapter r0 = this.mAdapter;
        if (r0 == null) goto L5;
        r0.unregisterAdapterDataObserver(this.mObserver);
        this.mAdapter.onDetachedFromRecyclerView(this);
    L5:
        if (r4 == false) goto L7;
        if (r5 == true) goto L7;
    L8:
        this.mAdapterHelper.y();
        Adapter r6 = this.mAdapter;
        this.mAdapter = r3;
        if (r3 == null) goto L11;
        r3.registerAdapterDataObserver(this.mObserver);
        r3.onAttachedToRecyclerView(this);
    L11:
        m r7 = this.mLayout;
        if (r7 == null) goto L14;
        r7.onAdapterChanged(r6, this.mAdapter);
    L14:
        this.mRecycler.x(r6, this.mAdapter, r4);
        this.mState.g = true;
        return;
    L7:
        removeAndRecycleViews();
        goto L8
    }

    private void stopScrollersInternal() {
        this.mViewFlinger.f();
        m r0 = this.mLayout;
        if (r0 == null) goto L6;
        r0.stopSmoothScroller();
        return;
    }

    void absorbGlows(int r3, int r4) {
        if (r3 >= 0) goto L6;
        ensureLeftGlow();
        if (this.mLeftGlow.isFinished() == false) goto L10;
        this.mLeftGlow.onAbsorb(-r3);
    L10:
        if (r4 >= 0) goto L14;
        ensureTopGlow();
        if (this.mTopGlow.isFinished() == false) goto L18;
        this.mTopGlow.onAbsorb(-r4);
    L18:
        if (r3 != 0) goto L20;
        if (r4 != 0) goto L20;
        return;
    L20:
        ViewCompat.o0(this);
        return;
    L14:
        if (r4 <= 0) goto L18;
        ensureBottomGlow();
        if (this.mBottomGlow.isFinished() == false) goto L18;
        this.mBottomGlow.onAbsorb(r4);
        goto L18
    L6:
        if (r3 <= 0) goto L10;
        ensureRightGlow();
        if (this.mRightGlow.isFinished() == false) goto L10;
        this.mRightGlow.onAbsorb(r3);
        goto L10
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> r2, int r3, int r4) {
        m r0 = this.mLayout;
        if (r0 != null) goto L5;
    L6:
        super.addFocusables(r2, r3, r4);
        return;
    L5:
        if (r0.onAddFocusables(this, r2, r3, r4) == false) goto L6;
    }

    public void addItemDecoration(@NonNull l r2) {
        addItemDecoration(r2, -1);
    }

    public void addItemDecoration(@NonNull l r3, int r4) {
        m r0 = this.mLayout;
        if (r0 == null) goto L6;
        r0.assertNotInLayoutOrScroll("Cannot add item decoration during a scroll  or layout");
    L6:
        if (this.mItemDecorations.isEmpty() == false) goto L8;
        setWillNotDraw(false);
    L8:
        if (r4 >= 0) goto L10;
        this.mItemDecorations.add(r3);
    L11:
        markItemDecorInsetsDirty();
        requestLayout();
        return;
    L10:
        this.mItemDecorations.add(r4, r3);
        goto L11
    }

    public void addOnChildAttachStateChangeListener(@NonNull n r2) {
        if (this.mOnChildAttachStateListeners != null) goto L5;
        this.mOnChildAttachStateListeners = new ArrayList();
    L5:
        this.mOnChildAttachStateListeners.add(r2);
    }

    public void addOnItemTouchListener(@NonNull p r2) {
        this.mOnItemTouchListeners.add(r2);
    }

    public void addOnScrollListener(@NonNull q r2) {
        if (this.mScrollListeners != null) goto L5;
        this.mScrollListeners = new ArrayList();
    L5:
        this.mScrollListeners.add(r2);
    }

    public void addRecyclerListener(@NonNull t r3) {
        if (r3 == null) goto L4;
        boolean r0 = true;
    L5:
        androidx.core.util.h.b(r0, "'listener' arg cannot be null.");
        this.mRecyclerListeners.add(r3);
        return;
    L4:
        r0 = false;
        goto L5
    }

    void animateAppearance(@NonNull a0 r2, @Nullable ItemAnimator.c r3, @NonNull ItemAnimator.c r4) {
        r2.setIsRecyclable(false);
        if (this.mItemAnimator.animateAppearance(r2, r3, r4) == false) goto L6;
        postAnimationRunner();
        return;
    }

    void animateDisappearance(@NonNull a0 r2, @NonNull ItemAnimator.c r3, @Nullable ItemAnimator.c r4) {
        addAnimatingView(r2);
        r2.setIsRecyclable(false);
        if (this.mItemAnimator.animateDisappearance(r2, r3, r4) == false) goto L6;
        postAnimationRunner();
        return;
    }

    void assertInLayoutOrScroll(String r3) {
        if (isComputingLayout() == true) goto L9;
        if (r3 != null) goto L8;
        throw new IllegalStateException("Cannot call this method unless RecyclerView is computing a layout or scrolling" + exceptionLabel());
    L8:
        throw new IllegalStateException(r3 + exceptionLabel());
    }

    void assertNotInLayoutOrScroll(String r3) {
        if (isComputingLayout() == false) goto L10;
        if (r3 != null) goto L8;
        throw new IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling" + exceptionLabel());
    L8:
        throw new IllegalStateException(r3);
    L10:
        if (this.mDispatchScrollCounter <= 0) goto L13;
        Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException("" + exceptionLabel()));
        return;
    }

    boolean canReuseUpdatedViewHolder(a0 r3) {
        ItemAnimator r0 = this.mItemAnimator;
        if (r0 != null) goto L5;
    L8:
        return true;
    L5:
        if (r0.canReuseUpdatedViewHolder(r3, r3.getUnmodifiedPayloads()) == true) goto L8;
        return false;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams r2) {
        if ((r2 instanceof LayoutParams) == true) goto L5;
    L7:
        return false;
    L5:
        if (this.mLayout.checkLayoutParams((LayoutParams) r2) == false) goto L7;
        return true;
    }

    void clearOldPositions() {
        int r0 = this.mChildHelper.j();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L8;
        a0 r2 = getChildViewHolderInt(this.mChildHelper.i(r1));
        if (r2.shouldIgnore() == true) goto L7;
        r2.clearOldPosition();
    L7:
        r1 = r1 + 1;
        goto L3
    L8:
        this.mRecycler.d();
    }

    public void clearOnChildAttachStateChangeListeners() {
        List<n> r0 = this.mOnChildAttachStateListeners;
        if (r0 == null) goto L6;
        r0.clear();
        return;
    }

    public void clearOnScrollListeners() {
        List<q> r0 = this.mScrollListeners;
        if (r0 == null) goto L6;
        r0.clear();
        return;
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        m r0 = this.mLayout;
        if (r0 != null) goto L6;
        return 0;
    L6:
        if (r0.canScrollHorizontally() == true) goto L8;
        return 0;
    L8:
        return this.mLayout.computeHorizontalScrollExtent(this.mState);
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        m r0 = this.mLayout;
        if (r0 != null) goto L6;
        return 0;
    L6:
        if (r0.canScrollHorizontally() == true) goto L8;
        return 0;
    L8:
        return this.mLayout.computeHorizontalScrollOffset(this.mState);
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        m r0 = this.mLayout;
        if (r0 != null) goto L6;
        return 0;
    L6:
        if (r0.canScrollHorizontally() == true) goto L8;
        return 0;
    L8:
        return this.mLayout.computeHorizontalScrollRange(this.mState);
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        m r0 = this.mLayout;
        if (r0 != null) goto L6;
        return 0;
    L6:
        if (r0.canScrollVertically() == true) goto L8;
        return 0;
    L8:
        return this.mLayout.computeVerticalScrollExtent(this.mState);
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        m r0 = this.mLayout;
        if (r0 != null) goto L6;
        return 0;
    L6:
        if (r0.canScrollVertically() == true) goto L8;
        return 0;
    L8:
        return this.mLayout.computeVerticalScrollOffset(this.mState);
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        m r0 = this.mLayout;
        if (r0 != null) goto L6;
        return 0;
    L6:
        if (r0.canScrollVertically() == true) goto L8;
        return 0;
    L8:
        return this.mLayout.computeVerticalScrollRange(this.mState);
    }

    void considerReleasingGlowsOnScroll(int r3, int r4) {
        EdgeEffect r0 = this.mLeftGlow;
        if (r0 != null) goto L5;
    L8:
        boolean r1 = false;
    L9:
        EdgeEffect r2 = this.mRightGlow;
        if (r2 != null) goto L12;
    L15:
        EdgeEffect r5 = this.mTopGlow;
        if (r5 != null) goto L18;
    L21:
        EdgeEffect r6 = this.mBottomGlow;
        if (r6 != null) goto L24;
    L27:
        if (r1 == false) goto L30;
        ViewCompat.o0(this);
        return;
    L30:
        return;
    L24:
        if (r6.isFinished() == true) goto L27;
        if (r4 >= 0) goto L27;
        this.mBottomGlow.onRelease();
        r1 = r1 | this.mBottomGlow.isFinished();
        goto L27
    L18:
        if (r5.isFinished() == true) goto L21;
        if (r4 <= 0) goto L21;
        this.mTopGlow.onRelease();
        r1 = r1 | this.mTopGlow.isFinished();
        goto L21
    L12:
        if (r2.isFinished() == true) goto L15;
        if (r3 >= 0) goto L15;
        this.mRightGlow.onRelease();
        r1 = r1 | this.mRightGlow.isFinished();
        goto L15
    L5:
        if (r0.isFinished() == true) goto L8;
        if (r3 <= 0) goto L8;
        this.mLeftGlow.onRelease();
        r1 = this.mLeftGlow.isFinished();
        goto L9
    }

    void consumePendingUpdateOperations() {
        if (this.mFirstLayoutComplete == true) goto L5;
    L26:
        androidx.core.os.o.a("RV FullInvalidate");
        dispatchLayout();
        androidx.core.os.o.b();
        return;
    L5:
        if (this.mDataSetHasChangedAfterLayout == true) goto L26;
        if (this.mAdapterHelper.p() == true) goto L11;
        return;
    L11:
        if (this.mAdapterHelper.o(4) == false) goto L22;
        if (this.mAdapterHelper.o(11) == true) goto L22;
        androidx.core.os.o.a("RV PartialInvalidate");
        startInterceptRequestLayout();
        onEnterLayoutOrScroll();
        this.mAdapterHelper.w();
        if (this.mLayoutWasDefered == false) goto L17;
    L20:
        stopInterceptRequestLayout(true);
        onExitLayoutOrScroll();
    L24:
        androidx.core.os.o.b();
        return;
    L17:
        if (hasUpdatedView() == false) goto L19;
        dispatchLayout();
        goto L20
    L19:
        this.mAdapterHelper.i();
    L22:
        if (this.mAdapterHelper.p() == false) goto L28;
        androidx.core.os.o.a("RV FullInvalidate");
        dispatchLayout();
        goto L24
    }

    void defaultOnMeasure(int r3, int r4) {
        setMeasuredDimension(m.chooseSize(r3, getPaddingLeft() + getPaddingRight(), ViewCompat.I(this)), m.chooseSize(r4, getPaddingTop() + getPaddingBottom(), ViewCompat.H(this)));
    }

    void dispatchChildAttached(View r3) {
        a0 r0 = getChildViewHolderInt(r3);
        onChildAttachedToWindow(r3);
        Adapter r1 = this.mAdapter;
        if (r1 == null) goto L6;
        if (r0 == null) goto L6;
        r1.onViewAttachedToWindow(r0);
    L6:
        List<n> r2 = this.mOnChildAttachStateListeners;
        if (r2 == null) goto L11;
        int r4 = r2.size() - 1;
    L9:
        if (r4 < 0) goto L13;
        this.mOnChildAttachStateListeners.get(r4).c(r3);
        r4 = r4 - 1;
        goto L9
    L13:
        return;
    }

    void dispatchChildDetached(View r3) {
        a0 r0 = getChildViewHolderInt(r3);
        onChildDetachedFromWindow(r3);
        Adapter r1 = this.mAdapter;
        if (r1 == null) goto L6;
        if (r0 == null) goto L6;
        r1.onViewDetachedFromWindow(r0);
    L6:
        List<n> r2 = this.mOnChildAttachStateListeners;
        if (r2 == null) goto L11;
        int r4 = r2.size() - 1;
    L9:
        if (r4 < 0) goto L13;
        this.mOnChildAttachStateListeners.get(r4).a(r3);
        r4 = r4 - 1;
        goto L9
    L13:
        return;
    }

    void dispatchLayout() {
        if (this.mAdapter != null) goto L7;
        Log.w("RecyclerView", "No adapter attached; skipping layout");
        return;
    L7:
        if (this.mLayout != null) goto L10;
        Log.e("RecyclerView", "No layout manager attached; skipping layout");
        return;
    L10:
        this.mState.j = false;
        if (this.mLastAutoMeasureSkippedDueToExact == true) goto L13;
    L17:
        boolean r0 = false;
    L18:
        this.mLastAutoMeasureNonExactMeasuredWidth = 0;
        this.mLastAutoMeasureNonExactMeasuredHeight = 0;
        this.mLastAutoMeasureSkippedDueToExact = false;
        if (this.mState.e != 1) goto L23;
        dispatchLayoutStep1();
    L21:
        this.mLayout.setExactMeasureSpecsFrom(this);
        dispatchLayoutStep2();
    L31:
        dispatchLayoutStep3();
        return;
    L23:
        if (this.mAdapterHelper.q() == true) goto L21;
        if (r0 == true) goto L21;
        if (this.mLayout.getWidth() != getWidth()) goto L21;
        if (this.mLayout.getHeight() != getHeight()) goto L21;
        this.mLayout.setExactMeasureSpecsFrom(this);
        goto L31
    L13:
        if (this.mLastAutoMeasureNonExactMeasuredWidth == getWidth()) goto L15;
    L16:
        r0 = true;
        goto L18
    L15:
        if (this.mLastAutoMeasureNonExactMeasuredHeight == getHeight()) goto L17;
        goto L16
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float r2, float r3, boolean r4) {
        return getScrollingChildHelper().a(r2, r3, r4);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float r2, float r3) {
        return getScrollingChildHelper().b(r2, r3);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int r2, int r3, int[] r4, int[] r5) {
        return getScrollingChildHelper().c(r2, r3, r4, r5);
    }

    public boolean dispatchNestedPreScroll(int r7, int r8, int[] r9, int[] r10, int r11) {
        return getScrollingChildHelper().d(r7, r8, r9, r10, r11);
    }

    public final void dispatchNestedScroll(int r9, int r10, int r11, int r12, int[] r13, int r14, @NonNull int[] r15) {
        getScrollingChildHelper().e(r9, r10, r11, r12, r13, r14, r15);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int r7, int r8, int r9, int r10, int[] r11) {
        return getScrollingChildHelper().f(r7, r8, r9, r10, r11);
    }

    public boolean dispatchNestedScroll(int r8, int r9, int r10, int r11, int[] r12, int r13) {
        return getScrollingChildHelper().g(r8, r9, r10, r11, r12, r13);
    }

    void dispatchOnScrollStateChanged(int r3) {
        m r0 = this.mLayout;
        if (r0 == null) goto L5;
        r0.onScrollStateChanged(r3);
    L5:
        onScrollStateChanged(r3);
        q r1 = this.mScrollListener;
        if (r1 == null) goto L8;
        r1.onScrollStateChanged(this, r3);
    L8:
        List<q> r2 = this.mScrollListeners;
        if (r2 == null) goto L13;
        int r4 = r2.size() - 1;
    L11:
        if (r4 < 0) goto L15;
        this.mScrollListeners.get(r4).onScrollStateChanged(this, r3);
        r4 = r4 - 1;
        goto L11
    L15:
        return;
    }

    void dispatchOnScrolled(int r5, int r6) {
        this.mDispatchScrollCounter++;
        int r0 = getScrollX();
        int r1 = getScrollY();
        onScrollChanged(r0, r1, r0 - r5, r1 - r6);
        onScrolled(r5, r6);
        q r2 = this.mScrollListener;
        if (r2 == null) goto L5;
        r2.onScrolled(this, r5, r6);
    L5:
        List<q> r3 = this.mScrollListeners;
        if (r3 == null) goto L10;
        int r4 = r3.size() - 1;
    L8:
        if (r4 < 0) goto L10;
        this.mScrollListeners.get(r4).onScrolled(this, r5, r6);
        r4 = r4 - 1;
    L10:
        this.mDispatchScrollCounter--;
    }

    void dispatchPendingImportantForAccessibilityChanges() {
        int r0 = this.mPendingAccessibilityImportanceChange.size() - 1;
    L3:
        if (r0 < 0) goto L13;
        a0 r1 = this.mPendingAccessibilityImportanceChange.get(r0);
        if (r1.itemView.getParent() != this) goto L12;
        if (r1.shouldIgnore() == true) goto L12;
        int r2 = r1.mPendingAccessibilityState;
        if (r2 == (-1)) goto L12;
        ViewCompat.J0(r1.itemView, r2);
        r1.mPendingAccessibilityState = -1;
    L12:
        r0 = r0 - 1;
        goto L3
    L13:
        this.mPendingAccessibilityImportanceChange.clear();
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent r1) {
        onPopulateAccessibilityEvent(r1);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray<Parcelable> r1) {
        dispatchThawSelfOnly(r1);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchSaveInstanceState(SparseArray<Parcelable> r1) {
        dispatchFreezeSelfOnly(r1);
    }

    @Override // android.view.View
    public void draw(Canvas r8) {
        super.draw(r8);
        int r0 = this.mItemDecorations.size();
        boolean r1 = false;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L5;
        this.mItemDecorations.get(r2).onDrawOver(r8, this, this.mState);
        r2 = r2 + 1;
        goto L3
    L5:
        EdgeEffect r3 = this.mLeftGlow;
        boolean r4 = true;
        if (r3 != null) goto L8;
    L20:
        boolean r5 = false;
    L21:
        EdgeEffect r6 = this.mTopGlow;
        if (r6 != null) goto L24;
    L35:
        EdgeEffect r7 = this.mRightGlow;
        if (r7 != null) goto L38;
    L50:
        EdgeEffect r9 = this.mBottomGlow;
        if (r9 != null) goto L53;
    L64:
        if (r5 == false) goto L66;
    L72:
        r4 = r5;
    L73:
        if (r4 == false) goto L77;
        ViewCompat.o0(this);
        return;
    L77:
        return;
    L66:
        if (this.mItemAnimator == null) goto L72;
        if (this.mItemDecorations.size() <= 0) goto L72;
        if (this.mItemAnimator.isRunning() == false) goto L72;
    L53:
        if (r9.isFinished() == true) goto L64;
        int r10 = r8.save();
        r8.rotate(180.0f);
        if (this.mClipToPadding == false) goto L57;
        float r11 = (-getWidth()) + getPaddingRight();
        int r12 = (-getHeight()) + getPaddingBottom();
    L58:
        r8.translate(r11, r12);
        EdgeEffect r13 = this.mBottomGlow;
        if (r13 != null) goto L61;
    L63:
        r5 = r5 | r1;
        r8.restoreToCount(r10);
        goto L64
    L61:
        if (r13.draw(r8) == false) goto L63;
        r1 = true;
        goto L63
    L57:
        r11 = -getWidth();
        r12 = -getHeight();
        goto L58
    L38:
        if (r7.isFinished() == true) goto L50;
        int r14 = r8.save();
        int r15 = getWidth();
        if (this.mClipToPadding == false) goto L42;
        int r16 = getPaddingTop();
    L43:
        r8.rotate(90.0f);
        r8.translate(r16, -r15);
        EdgeEffect r17 = this.mRightGlow;
        if (r17 != null) goto L46;
    L48:
        boolean r18 = false;
    L49:
        r5 = r5 | r18;
        r8.restoreToCount(r14);
        goto L50
    L46:
        if (r17.draw(r8) == false) goto L48;
        r18 = true;
        goto L49
    L42:
        r16 = 0;
        goto L43
    L24:
        if (r6.isFinished() == true) goto L35;
        int r19 = r8.save();
        if (this.mClipToPadding == false) goto L28;
        r8.translate(getPaddingLeft(), getPaddingTop());
    L28:
        EdgeEffect r20 = this.mTopGlow;
        if (r20 != null) goto L31;
    L33:
        boolean r21 = false;
    L34:
        r5 = r5 | r21;
        r8.restoreToCount(r19);
        goto L35
    L31:
        if (r20.draw(r8) == false) goto L33;
        r21 = true;
        goto L34
    L8:
        if (r3.isFinished() == true) goto L20;
        int r22 = r8.save();
        if (this.mClipToPadding == false) goto L12;
        int r23 = getPaddingBottom();
    L13:
        r8.rotate(270.0f);
        r8.translate((-getHeight()) + r23, 0.0f);
        EdgeEffect r24 = this.mLeftGlow;
        if (r24 != null) goto L16;
    L18:
        r5 = false;
    L19:
        r8.restoreToCount(r22);
        goto L21
    L16:
        if (r24.draw(r8) == false) goto L18;
        r5 = true;
        goto L19
    L12:
        r23 = 0;
        goto L13
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas r1, View r2, long r3) {
        return super.drawChild(r1, r2, r3);
    }

    void ensureBottomGlow() {
        if (this.mBottomGlow == null) goto L5;
        return;
    L5:
        EdgeEffect r0 = this.mEdgeEffectFactory.a(this, 3);
        this.mBottomGlow = r0;
        if (this.mClipToPadding == false) goto L8;
        int r1 = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        int r2 = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
    L9:
        r0.setSize(r1, r2);
        return;
    L8:
        r1 = getMeasuredWidth();
        r2 = getMeasuredHeight();
        goto L9
    }

    void ensureLeftGlow() {
        if (this.mLeftGlow == null) goto L5;
        return;
    L5:
        EdgeEffect r0 = this.mEdgeEffectFactory.a(this, 0);
        this.mLeftGlow = r0;
        if (this.mClipToPadding == false) goto L8;
        int r1 = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int r2 = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    L9:
        r0.setSize(r1, r2);
        return;
    L8:
        r1 = getMeasuredHeight();
        r2 = getMeasuredWidth();
        goto L9
    }

    void ensureRightGlow() {
        if (this.mRightGlow == null) goto L5;
        return;
    L5:
        EdgeEffect r0 = this.mEdgeEffectFactory.a(this, 2);
        this.mRightGlow = r0;
        if (this.mClipToPadding == false) goto L8;
        int r1 = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int r2 = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    L9:
        r0.setSize(r1, r2);
        return;
    L8:
        r1 = getMeasuredHeight();
        r2 = getMeasuredWidth();
        goto L9
    }

    void ensureTopGlow() {
        if (this.mTopGlow == null) goto L5;
        return;
    L5:
        EdgeEffect r0 = this.mEdgeEffectFactory.a(this, 1);
        this.mTopGlow = r0;
        if (this.mClipToPadding == false) goto L8;
        int r1 = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        int r2 = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
    L9:
        r0.setSize(r1, r2);
        return;
    L8:
        r1 = getMeasuredWidth();
        r2 = getMeasuredHeight();
        goto L9
    }

    String exceptionLabel() {
        return " " + super.toString() + ", adapter:" + this.mAdapter + ", layout:" + this.mLayout + ", context:" + getContext();
    }

    final void fillRemainingScrollValues(x r4) {
        if (getScrollState() != 2) goto L5;
        OverScroller r0 = this.mViewFlinger.c;
        r4.p = r0.getFinalX() - r0.getCurrX();
        r4.q = r0.getFinalY() - r0.getCurrY();
        return;
    L5:
        r4.p = 0;
        r4.q = 0;
    }

    @Nullable
    public View findChildViewUnder(float r6, float r7) {
        int r0 = this.mChildHelper.g() - 1;
    L3:
        if (r0 < 0) goto L14;
        View r1 = this.mChildHelper.f(r0);
        float r2 = r1.getTranslationX();
        float r3 = r1.getTranslationY();
        if (r6 < (r1.getLeft() + r2)) goto L13;
        if (r6 > (r1.getRight() + r2)) goto L13;
        if (r7 < (r1.getTop() + r3)) goto L13;
        if (r7 > (r1.getBottom() + r3)) goto L13;
        return r1;
    L13:
        r0 = r0 - 1;
        goto L3
    L14:
        return null;
    }

    @Nullable
    public View findContainingItemView(@NonNull View r3) {
    L2:
        Object r0 = r3.getParent();
        if (r0 == null) goto L8;
        if (r0 == this) goto L8;
        if ((r0 instanceof View) == false) goto L8;
        r3 = (View) r0;
    L8:
        if (r0 == this) goto L15;
        return null;
    L15:
        return r3;
    }

    @Nullable
    public a0 findContainingViewHolder(@NonNull View r1) {
        View r2 = findContainingItemView(r1);
        if (r2 != null) goto L6;
        return null;
    L6:
        return getChildViewHolder(r2);
    }

    @Nullable
    public a0 findViewHolderForAdapterPosition(int r6) {
        a0 r1 = null;
        if (this.mDataSetHasChangedAfterLayout == false) goto L5;
        return null;
    L5:
        int r0 = this.mChildHelper.j();
        int r2 = 0;
    L6:
        if (r2 >= r0) goto L18;
        a0 r3 = getChildViewHolderInt(this.mChildHelper.i(r2));
        if (r3 == null) goto L17;
        if (r3.isRemoved() == true) goto L17;
        if (getAdapterPositionInRecyclerView(r3) != r6) goto L17;
        if (this.mChildHelper.n(r3.itemView) == false) goto L16;
        r1 = r3;
        goto L17
    L16:
        return r3;
    L17:
        r2 = r2 + 1;
        goto L6
    L18:
        return r1;
    }

    public a0 findViewHolderForItemId(long r8) {
        Adapter r0 = this.mAdapter;
        a0 r1 = null;
        if (r0 != null) goto L5;
    L20:
        return r1;
    L5:
        if (r0.hasStableIds() == false) goto L20;
        int r2 = this.mChildHelper.j();
        int r3 = 0;
    L8:
        if (r3 >= r2) goto L20;
        a0 r4 = getChildViewHolderInt(this.mChildHelper.i(r3));
        if (r4 == null) goto L19;
        if (r4.isRemoved() == true) goto L19;
        if (r4.getItemId() != r8) goto L19;
        if (this.mChildHelper.n(r4.itemView) == false) goto L18;
        r1 = r4;
        goto L19
    L18:
        return r4;
    L19:
        r3 = r3 + 1;
        goto L8
    }

    @Nullable
    public a0 findViewHolderForLayoutPosition(int r2) {
        return findViewHolderForPosition(r2, false);
    }

    @Nullable
    @Deprecated
    public a0 findViewHolderForPosition(int r2) {
        return findViewHolderForPosition(r2, false);
    }

    @Nullable
    a0 findViewHolderForPosition(int r6, boolean r7) {
        int r0 = this.mChildHelper.j();
        a0 r1 = null;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L20;
        a0 r3 = getChildViewHolderInt(this.mChildHelper.i(r2));
        if (r3 == null) goto L19;
        if (r3.isRemoved() == true) goto L19;
        if (r7 == false) goto L13;
        if (r3.mPosition != r6) goto L19;
    L16:
        if (this.mChildHelper.n(r3.itemView) == false) goto L18;
        r1 = r3;
        goto L19
    L18:
        return r3;
    L13:
        if (r3.getLayoutPosition() == r6) goto L16;
    L19:
        r2 = r2 + 1;
        goto L3
    L20:
        return r1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v6 */
    public boolean fling(int r8, int r9) {
        m r0 = this.mLayout;
        if (r0 != null) goto L7;
        Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        return false;
    L7:
        if (this.mLayoutSuppressed == false) goto L9;
        return false;
    L9:
        int r1 = r0.canScrollHorizontally();
        boolean r2 = this.mLayout.canScrollVertically();
        if (r1 != 0) goto L12;
    L13:
        r8 = 0;
    L14:
        if (r2 == true) goto L16;
    L17:
        r9 = 0;
    L18:
        if (r8 != 0) goto L21;
        if (r9 != 0) goto L21;
        return false;
    L21:
        float r3 = r8;
        float r4 = r9;
        if (dispatchNestedPreFling(r3, r4) == false) goto L24;
    L39:
        return false;
    L24:
        if (r1 != 0) goto L28;
        if (r2 == true) goto L28;
        boolean r6 = false;
    L29:
        dispatchNestedFling(r3, r4, r6);
        o r5 = this.mOnFlingListener;
        if (r5 != null) goto L32;
    L34:
        if (r6 == false) goto L39;
        if (r2 == false) goto L37;
        r1 = (r1 == true ? 1 : 0) | 2;
    L37:
        startNestedScroll(r1, 1);
        int r7 = this.mMaxFlingVelocity;
        int r10 = Math.max(-r7, Math.min(r8, r7));
        int r11 = this.mMaxFlingVelocity;
        this.mViewFlinger.b(r10, Math.max(-r11, Math.min(r9, r11)));
        return true;
    L32:
        if (r5.a(r8, r9) == false) goto L34;
        return true;
    L28:
        r6 = true;
        goto L29
    L16:
        if (Math.abs(r9) >= this.mMinFlingVelocity) goto L18;
    L12:
        if (Math.abs(r8) >= this.mMinFlingVelocity) goto L14;
        goto L13
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View r9, int r10) {
        View r0 = this.mLayout.onInterceptFocusSearch(r9, r10);
        if (r0 == null) goto L5;
        return r0;
    L5:
        boolean r1 = true;
        if (this.mAdapter != null) goto L8;
    L14:
        boolean r2 = false;
    L15:
        FocusFinder r3 = FocusFinder.getInstance();
        if (r2 == true) goto L18;
    L61:
        View r4 = r3.findNextFocus(this, r9, r10);
        if (r4 != null) goto L68;
        if (r2 == false) goto L68;
        consumePendingUpdateOperations();
        if (findContainingItemView(r9) != null) goto L67;
        return null;
    L67:
        startInterceptRequestLayout();
        View r5 = this.mLayout.onFocusSearchFailed(r9, r10, this.mRecycler, this.mState);
        stopInterceptRequestLayout(false);
    L69:
        if (r5 == null) goto L79;
        if (r5.hasFocusable() == true) goto L79;
        if (getFocusedChild() == null) goto L75;
        requestChildOnScreen(r5, null);
        return r9;
    L75:
        return super.focusSearch(r9, r10);
    L79:
        if (isPreferredNextFocus(r9, r5, r10) == false) goto L82;
        return r5;
    L82:
        return super.focusSearch(r9, r10);
    L68:
        r5 = r4;
        goto L69
    L18:
        if (r10 == 2) goto L21;
        if (r10 != 1) goto L61;
    L21:
        if (this.mLayout.canScrollVertically() == false) goto L32;
        if (r10 != 2) goto L24;
        int r6 = 130;
    L26:
        if (r3.findNextFocus(this, r9, r6) != null) goto L28;
        boolean r7 = true;
    L30:
        if (FORCE_ABS_FOCUS_SEARCH_DIRECTION == false) goto L33;
        r10 = r6;
    L33:
        if (r7 == false) goto L35;
    L55:
        if (r7 == false) goto L60;
        consumePendingUpdateOperations();
        if (findContainingItemView(r9) != null) goto L59;
        return null;
    L59:
        startInterceptRequestLayout();
        this.mLayout.onFocusSearchFailed(r9, r10, this.mRecycler, this.mState);
        stopInterceptRequestLayout(false);
    L60:
        r5 = r3.findNextFocus(this, r9, r10);
        goto L69
    L35:
        if (this.mLayout.canScrollHorizontally() == false) goto L55;
        if (this.mLayout.getLayoutDirection() != 1) goto L39;
        boolean r8 = true;
    L40:
        if (r10 != 2) goto L42;
        boolean r11 = true;
    L44:
        if ((r8 ^ r11) == false) goto L46;
        int r12 = 66;
    L48:
        if (r3.findNextFocus(this, r9, r12) == null) goto L52;
        r1 = false;
    L52:
        if (FORCE_ABS_FOCUS_SEARCH_DIRECTION == false) goto L54;
        r10 = r12;
    L54:
        r7 = r1;
        goto L55
    L46:
        r12 = 17;
        goto L48
    L42:
        r11 = false;
        goto L44
    L39:
        r8 = false;
        goto L40
    L28:
        r7 = false;
        goto L30
    L24:
        r6 = 33;
        goto L26
    L32:
        r7 = false;
        goto L33
    L8:
        if (this.mLayout == null) goto L14;
        if (isComputingLayout() == true) goto L14;
        if (this.mLayoutSuppressed == true) goto L14;
        r2 = true;
        goto L15
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        m r0 = this.mLayout;
        if (r0 == null) goto L7;
        return r0.generateDefaultLayoutParams();
    L7:
        throw new IllegalStateException("RecyclerView has no LayoutManager" + exceptionLabel());
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet r3) {
        m r0 = this.mLayout;
        if (r0 == null) goto L7;
        return r0.generateLayoutParams(getContext(), r3);
    L7:
        throw new IllegalStateException("RecyclerView has no LayoutManager" + exceptionLabel());
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams r3) {
        m r0 = this.mLayout;
        if (r0 == null) goto L7;
        return r0.generateLayoutParams(r3);
    L7:
        throw new IllegalStateException("RecyclerView has no LayoutManager" + exceptionLabel());
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    @Nullable
    public Adapter getAdapter() {
        return this.mAdapter;
    }

    int getAdapterPositionInRecyclerView(a0 r2) {
        if (r2.hasAnyOfTheFlags(524) == false) goto L5;
        return -1;
    L5:
        if (r2.isBound() == true) goto L8;
        return -1;
    L8:
        return this.mAdapterHelper.e(r2.mPosition);
    }

    @Override // android.view.View
    public int getBaseline() {
        m r0 = this.mLayout;
        if (r0 == null) goto L7;
        return r0.getBaseline();
    L7:
        return super.getBaseline();
    }

    long getChangedHolderKey(a0 r3) {
        if (this.mAdapter.hasStableIds() == false) goto L6;
        return r3.getItemId();
    L6:
        return r3.mPosition;
    }

    public int getChildAdapterPosition(@NonNull View r1) {
        a0 r2 = getChildViewHolderInt(r1);
        if (r2 != null) goto L7;
        return -1;
    L7:
        return r2.getAbsoluteAdapterPosition();
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int r2, int r3) {
        j r0 = this.mChildDrawingOrderCallback;
        if (r0 != null) goto L7;
        return super.getChildDrawingOrder(r2, r3);
    L7:
        return r0.a(r2, r3);
    }

    public long getChildItemId(@NonNull View r4) {
        Adapter r0 = this.mAdapter;
        if (r0 != null) goto L5;
        return -1;
    L5:
        if (r0.hasStableIds() == false) goto L13;
        a0 r5 = getChildViewHolderInt(r4);
        if (r5 != null) goto L10;
        return -1;
    L10:
        return r5.getItemId();
    L13:
        return -1;
    }

    public int getChildLayoutPosition(@NonNull View r1) {
        a0 r2 = getChildViewHolderInt(r1);
        if (r2 != null) goto L7;
        return -1;
    L7:
        return r2.getLayoutPosition();
    }

    @Deprecated
    public int getChildPosition(@NonNull View r1) {
        return getChildAdapterPosition(r1);
    }

    public a0 getChildViewHolder(@NonNull View r4) {
        ViewParent r0 = r4.getParent();
        if (r0 == null) goto L9;
        if (r0 == this) goto L9;
        throw new IllegalArgumentException("View " + r4 + " is not a direct child of " + this);
    L9:
        return getChildViewHolderInt(r4);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.mClipToPadding;
    }

    @Nullable
    public androidx.recyclerview.widget.w getCompatAccessibilityDelegate() {
        return this.mAccessibilityDelegate;
    }

    public void getDecoratedBoundsWithMargins(@NonNull View r1, @NonNull Rect r2) {
        getDecoratedBoundsWithMarginsInt(r1, r2);
    }

    @NonNull
    public EdgeEffectFactory getEdgeEffectFactory() {
        return this.mEdgeEffectFactory;
    }

    @Nullable
    public ItemAnimator getItemAnimator() {
        return this.mItemAnimator;
    }

    Rect getItemDecorInsetsForChild(View r9) {
        LayoutParams r0 = (LayoutParams) r9.getLayoutParams();
        if (r0.mInsetsDirty == true) goto L7;
        return r0.mDecorInsets;
    L7:
        if (this.mState.f() == true) goto L9;
    L14:
        Rect r1 = r0.mDecorInsets;
        r1.set(0, 0, 0, 0);
        int r3 = this.mItemDecorations.size();
        int r4 = 0;
    L15:
        if (r4 >= r3) goto L17;
        this.mTempRect.set(0, 0, 0, 0);
        this.mItemDecorations.get(r4).getItemOffsets(this.mTempRect, r9, this, this.mState);
        int r5 = r1.left;
        Rect r6 = this.mTempRect;
        r1.left = r5 + r6.left;
        r1.top += r6.top;
        r1.right += r6.right;
        r1.bottom += r6.bottom;
        r4 = r4 + 1;
        goto L15
    L17:
        r0.mInsetsDirty = false;
        return r1;
    L9:
        if (r0.isItemChanged() == true) goto L13;
        if (r0.isViewInvalid() == false) goto L14;
    L13:
        return r0.mDecorInsets;
    }

    @NonNull
    public l getItemDecorationAt(int r4) {
        int r0 = getItemDecorationCount();
        if (r4 < 0) goto L8;
        if (r4 >= r0) goto L8;
        return this.mItemDecorations.get(r4);
    L8:
        throw new IndexOutOfBoundsException(r4 + " is an invalid index for size " + r0);
    }

    public int getItemDecorationCount() {
        return this.mItemDecorations.size();
    }

    @Nullable
    public m getLayoutManager() {
        return this.mLayout;
    }

    public int getMaxFlingVelocity() {
        return this.mMaxFlingVelocity;
    }

    public int getMinFlingVelocity() {
        return this.mMinFlingVelocity;
    }

    long getNanoTime() {
        if (ALLOW_THREAD_GAP_WORK == true) goto L5;
        return 0;
    L5:
        return System.nanoTime();
    }

    @Nullable
    public o getOnFlingListener() {
        return this.mOnFlingListener;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.mPreserveFocusAfterLayout;
    }

    @NonNull
    public r getRecycledViewPool() {
        return this.mRecycler.i();
    }

    public int getScrollState() {
        return this.mScrollState;
    }

    public boolean hasFixedSize() {
        return this.mHasFixedSize;
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().k();
    }

    public boolean hasNestedScrollingParent(int r2) {
        return getScrollingChildHelper().l(r2);
    }

    public boolean hasPendingAdapterUpdates() {
        if (this.mFirstLayoutComplete == true) goto L5;
    L10:
        return true;
    L5:
        if (this.mDataSetHasChangedAfterLayout == true) goto L10;
        if (this.mAdapterHelper.p() == true) goto L10;
        return false;
    }

    void initAdapterManager() {
        this.mAdapterHelper = new androidx.recyclerview.widget.a(new f(this));
    }

    @VisibleForTesting
    void initFastScroller(StateListDrawable r11, Drawable r12, StateListDrawable r13, Drawable r14) {
        if (r11 == null) goto L9;
        if (r12 == null) goto L9;
        if (r13 == null) goto L9;
        if (r14 == null) goto L9;
        Resources r0 = getContext().getResources();
        new androidx.recyclerview.widget.j(this, r11, r12, r13, r14, r0.getDimensionPixelSize(com.live.party.R.dimen.fastscroll_default_thickness), r0.getDimensionPixelSize(com.live.party.R.dimen.fastscroll_minimum_range), r0.getDimensionPixelOffset(com.live.party.R.dimen.fastscroll_margin));
        return;
    L9:
        throw new IllegalArgumentException("Trying to set fast scroller without both required drawables." + exceptionLabel());
    }

    void invalidateGlows() {
        this.mBottomGlow = null;
        this.mTopGlow = null;
        this.mRightGlow = null;
        this.mLeftGlow = null;
    }

    public void invalidateItemDecorations() {
        if (this.mItemDecorations.size() != 0) goto L5;
        return;
    L5:
        m r0 = this.mLayout;
        if (r0 == null) goto L8;
        r0.assertNotInLayoutOrScroll("Cannot invalidate item decorations during a scroll or layout");
    L8:
        markItemDecorInsetsDirty();
        requestLayout();
    }

    boolean isAccessibilityEnabled() {
        AccessibilityManager r0 = this.mAccessibilityManager;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.isEnabled() == false) goto L7;
        return true;
    }

    public boolean isAnimating() {
        ItemAnimator r0 = this.mItemAnimator;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.isRunning() == false) goto L7;
        return true;
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return this.mIsAttached;
    }

    public boolean isComputingLayout() {
        if (this.mLayoutOrScrollCounter <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Deprecated
    public boolean isLayoutFrozen() {
        return isLayoutSuppressed();
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.mLayoutSuppressed;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().m();
    }

    void jumpToPositionForSmoothScroller(int r2) {
        if (this.mLayout != null) goto L5;
        return;
    L5:
        setScrollState(2);
        this.mLayout.scrollToPosition(r2);
        awakenScrollBars();
    }

    void markItemDecorInsetsDirty() {
        int r0 = this.mChildHelper.j();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        ((LayoutParams) this.mChildHelper.i(r1).getLayoutParams()).mInsetsDirty = true;
        r1 = r1 + 1;
        goto L3
    L5:
        this.mRecycler.s();
    }

    void markKnownViewsInvalid() {
        int r0 = this.mChildHelper.j();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L10;
        a0 r2 = getChildViewHolderInt(this.mChildHelper.i(r1));
        if (r2 == null) goto L9;
        if (r2.shouldIgnore() == true) goto L9;
        r2.addFlags(6);
    L9:
        r1 = r1 + 1;
        goto L3
    L10:
        markItemDecorInsetsDirty();
        this.mRecycler.t();
    }

    public void nestedScrollBy(int r3, int r4) {
        nestedScrollByInternal(r3, r4, null, 1);
    }

    public void offsetChildrenHorizontal(@Px int r4) {
        int r0 = this.mChildHelper.g();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        this.mChildHelper.f(r1).offsetLeftAndRight(r4);
        r1 = r1 + 1;
        goto L3
    }

    public void offsetChildrenVertical(@Px int r4) {
        int r0 = this.mChildHelper.g();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        this.mChildHelper.f(r1).offsetTopAndBottom(r4);
        r1 = r1 + 1;
        goto L3
    }

    void offsetPositionRecordsForInsert(int r6, int r7) {
        int r0 = this.mChildHelper.j();
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L12;
        a0 r3 = getChildViewHolderInt(this.mChildHelper.i(r2));
        if (r3 == null) goto L11;
        if (r3.shouldIgnore() == true) goto L11;
        if (r3.mPosition < r6) goto L11;
        r3.offsetPosition(r7, false);
        this.mState.g = true;
    L11:
        r2 = r2 + 1;
        goto L3
    L12:
        this.mRecycler.u(r6, r7);
        requestLayout();
    }

    void offsetPositionRecordsForMove(int r10, int r11) {
        int r0 = this.mChildHelper.j();
        if (r10 >= r11) goto L5;
        int r2 = -1;
        int r3 = r10;
        int r4 = r11;
    L6:
        int r6 = 0;
    L7:
        if (r6 >= r0) goto L19;
        a0 r7 = getChildViewHolderInt(this.mChildHelper.i(r6));
        if (r7 == null) goto L18;
        int r8 = r7.mPosition;
        if (r8 < r3) goto L18;
        if (r8 > r4) goto L18;
        if (r8 != r10) goto L16;
        r7.offsetPosition(r11 - r10, false);
    L17:
        this.mState.g = true;
        goto L18
    L16:
        r7.offsetPosition(r2, false);
    L18:
        r6 = r6 + 1;
        goto L7
    L19:
        this.mRecycler.v(r10, r11);
        requestLayout();
        return;
    L5:
        r4 = r10;
        r3 = r11;
        r2 = 1;
        goto L6
    }

    void offsetPositionRecordsForRemove(int r8, int r9, boolean r10) {
        int r0 = r8 + r9;
        int r1 = this.mChildHelper.j();
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L15;
        a0 r3 = getChildViewHolderInt(this.mChildHelper.i(r2));
        if (r3 == null) goto L14;
        if (r3.shouldIgnore() == true) goto L14;
        int r4 = r3.mPosition;
        if (r4 < r0) goto L12;
        r3.offsetPosition(-r9, r10);
    L11:
        this.mState.g = true;
        goto L14
    L12:
        if (r4 < r8) goto L14;
        r3.flagRemovedAndOffsetPosition(r8 - 1, -r9, r10);
    L14:
        r2 = r2 + 1;
        goto L3
    L15:
        this.mRecycler.w(r8, r9, r10);
        requestLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mLayoutOrScrollCounter = 0;
        boolean r1 = true;
        this.mIsAttached = true;
        if (this.mFirstLayoutComplete == true) goto L5;
    L7:
        r1 = false;
    L8:
        this.mFirstLayoutComplete = r1;
        m r2 = this.mLayout;
        if (r2 == null) goto L11;
        r2.dispatchAttachedToWindow(this);
    L11:
        this.mPostedAnimatorRunner = false;
        if (ALLOW_THREAD_GAP_WORK == false) goto L24;
        ThreadLocal<androidx.recyclerview.widget.k> r0 = androidx.recyclerview.widget.k.f;
        androidx.recyclerview.widget.k r3 = r0.get();
        this.mGapWorker = r3;
        if (r3 != null) goto L22;
        this.mGapWorker = new androidx.recyclerview.widget.k();
        Display r4 = ViewCompat.z(this);
        float r5 = 60.0f;
        if (isInEditMode() == true) goto L21;
        if (r4 == null) goto L21;
        float r6 = r4.getRefreshRate();
        if (r6 < 30.0f) goto L21;
        r5 = r6;
    L21:
        androidx.recyclerview.widget.k r7 = this.mGapWorker;
        r7.c = (long) (1.0E9f / r5);
        r0.set(r7);
    L22:
        this.mGapWorker.a(this);
        return;
    L24:
        return;
    L5:
        if (isLayoutRequested() == true) goto L7;
        goto L7
    }

    public void onChildAttachedToWindow(@NonNull View r1) {
    }

    public void onChildDetachedFromWindow(@NonNull View r1) {
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ItemAnimator r0 = this.mItemAnimator;
        if (r0 == null) goto L5;
        r0.endAnimations();
    L5:
        stopScroll();
        this.mIsAttached = false;
        m r1 = this.mLayout;
        if (r1 == null) goto L8;
        r1.dispatchDetachedFromWindow(this, this.mRecycler);
    L8:
        this.mPendingAccessibilityImportanceChange.clear();
        removeCallbacks(this.mItemAnimatorRunner);
        this.mViewInfoStore.j();
        if (ALLOW_THREAD_GAP_WORK == false) goto L14;
        androidx.recyclerview.widget.k r2 = this.mGapWorker;
        if (r2 == null) goto L15;
        r2.j(this);
        this.mGapWorker = null;
        return;
    L15:
        return;
    }

    @Override // android.view.View
    public void onDraw(Canvas r5) {
        super.onDraw(r5);
        int r0 = this.mItemDecorations.size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        this.mItemDecorations.get(r1).onDraw(r5, this, this.mState);
        r1 = r1 + 1;
        goto L3
    }

    void onEnterLayoutOrScroll() {
        this.mLayoutOrScrollCounter++;
    }

    void onExitLayoutOrScroll() {
        onExitLayoutOrScroll(true);
    }

    void onExitLayoutOrScroll(boolean r3) {
        int r0 = this.mLayoutOrScrollCounter - 1;
        this.mLayoutOrScrollCounter = r0;
        if (r0 >= 1) goto L8;
        this.mLayoutOrScrollCounter = 0;
        if (r3 == false) goto L9;
        dispatchContentChangedIfNecessary();
        dispatchPendingImportantForAccessibilityChanges();
        return;
    L9:
        return;
    }

    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent r6) {
        if (this.mLayout != null) goto L6;
        return false;
    L6:
        if (this.mLayoutSuppressed == false) goto L9;
        return false;
    L9:
        if (r6.getAction() == 8) goto L11;
    L34:
        return false;
    L11:
        if ((r6.getSource() & 2) == 0) goto L20;
        if (this.mLayout.canScrollVertically() == false) goto L15;
        float r0 = -r6.getAxisValue(9);
    L17:
        if (this.mLayout.canScrollHorizontally() == false) goto L28;
        float r3 = r6.getAxisValue(10);
    L30:
        if (r0 == 0.0f) goto L32;
    L33:
        nestedScrollByInternal((int) (r3 * this.mScaledHorizontalScrollFactor), (int) (r0 * this.mScaledVerticalScrollFactor), r6, 1);
        goto L34
    L32:
        if (r3 == 0.0f) goto L34;
    L28:
        r3 = 0.0f;
        goto L30
    L15:
        r0 = 0.0f;
        goto L17
    L20:
        if ((r6.getSource() & 4194304) == 0) goto L27;
        float r1 = r6.getAxisValue(26);
        if (this.mLayout.canScrollVertically() == false) goto L25;
        r0 = -r1;
        goto L28
    L25:
        if (this.mLayout.canScrollHorizontally() == false) goto L27;
        r3 = r1;
        r0 = 0.0f;
    L27:
        r0 = 0.0f;
        goto L28
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent r9) {
        if (this.mLayoutSuppressed == false) goto L5;
        return false;
    L5:
        this.mInterceptingOnItemTouchListener = null;
        if (findInterceptingOnItemTouchListener(r9) == false) goto L9;
        cancelScroll();
        return true;
    L9:
        m r0 = this.mLayout;
        if (r0 != null) goto L12;
        return false;
    L12:
        boolean r1 = r0.canScrollHorizontally();
        boolean r3 = this.mLayout.canScrollVertically();
        if (this.mVelocityTracker != null) goto L15;
        this.mVelocityTracker = VelocityTracker.obtain();
    L15:
        this.mVelocityTracker.addMovement(r9);
        int r4 = r9.getActionMasked();
        int r5 = r9.getActionIndex();
        if (r4 == 0) goto L49;
        if (r4 == 1) goto L47;
        if (r4 != 2) goto L20;
        int r6 = r9.findPointerIndex(this.mScrollPointerId);
        if (r6 >= 0) goto L33;
        Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.mScrollPointerId + " not found. Did any MotionEvents get skipped?");
        return false;
    L33:
        int r7 = (int) (r9.getX(r6) + 0.5f);
        int r10 = (int) (r9.getY(r6) + 0.5f);
        if (this.mScrollState == 1) goto L59;
        int r8 = r7 - this.mInitialTouchX;
        int r11 = r10 - this.mInitialTouchY;
        if (r1 == true) goto L38;
    L40:
        boolean r2 = false;
    L41:
        if (r3 == true) goto L43;
    L45:
        if (r2 == false) goto L59;
        setScrollState(1);
        goto L59
    L43:
        if (Math.abs(r11) <= this.mTouchSlop) goto L45;
        this.mLastTouchY = r10;
        r2 = true;
        goto L45
    L38:
        if (Math.abs(r8) <= this.mTouchSlop) goto L40;
        this.mLastTouchX = r7;
        r2 = true;
    L59:
        if (this.mScrollState != 1) goto L62;
        return true;
    L62:
        return false;
    L20:
        if (r4 != 3) goto L22;
        cancelScroll();
        goto L59
    L22:
        if (r4 != 5) goto L24;
        this.mScrollPointerId = r9.getPointerId(r5);
        int r12 = (int) (r9.getX(r5) + 0.5f);
        this.mLastTouchX = r12;
        this.mInitialTouchX = r12;
        int r13 = (int) (r9.getY(r5) + 0.5f);
        this.mLastTouchY = r13;
        this.mInitialTouchY = r13;
        goto L59
    L24:
        if (r4 != 6) goto L59;
        onPointerUp(r9);
        goto L59
    L47:
        this.mVelocityTracker.clear();
        stopNestedScroll(0);
        goto L59
    L49:
        if (this.mIgnoreMotionEventTillDown == false) goto L51;
        this.mIgnoreMotionEventTillDown = false;
    L51:
        this.mScrollPointerId = r9.getPointerId(0);
        int r14 = (int) (r9.getX() + 0.5f);
        this.mLastTouchX = r14;
        this.mInitialTouchX = r14;
        int r15 = (int) (r9.getY() + 0.5f);
        this.mLastTouchY = r15;
        this.mInitialTouchY = r15;
        if (this.mScrollState != 2) goto L54;
        getParent().requestDisallowInterceptTouchEvent(true);
        setScrollState(1);
        stopNestedScroll(1);
    L54:
        int[] r16 = this.mNestedOffsets;
        r16[1] = 0;
        r16[0] = 0;
        int r17 = r1;
        if (r3 == false) goto L57;
        r17 = (r1 ? 1 : 0) | 2;
    L57:
        startNestedScroll(r17, 0);
        goto L59
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
        androidx.core.os.o.a("RV OnLayout");
        dispatchLayout();
        androidx.core.os.o.b();
        this.mFirstLayoutComplete = true;
    }

    @Override // android.view.View
    protected void onMeasure(int r8, int r9) {
        m r0 = this.mLayout;
        if (r0 != null) goto L6;
        defaultOnMeasure(r8, r9);
        return;
    L6:
        boolean r2 = false;
        if (r0.isAutoMeasureEnabled() == false) goto L26;
        int r1 = View.MeasureSpec.getMode(r8);
        int r3 = View.MeasureSpec.getMode(r9);
        this.mLayout.onMeasure(this.mRecycler, this.mState, r8, r9);
        if (r1 != 1073741824) goto L12;
        if (r3 != 1073741824) goto L12;
        r2 = true;
    L12:
        this.mLastAutoMeasureSkippedDueToExact = r2;
        if (r2 == false) goto L15;
        return;
    L15:
        if (this.mAdapter != null) goto L18;
        return;
    L18:
        if (this.mState.e != 1) goto L20;
        dispatchLayoutStep1();
    L20:
        this.mLayout.setMeasureSpecs(r8, r9);
        this.mState.j = true;
        dispatchLayoutStep2();
        this.mLayout.setMeasuredDimensionFromChildren(r8, r9);
        if (this.mLayout.shouldMeasureTwice() == false) goto L23;
        this.mLayout.setMeasureSpecs(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
        this.mState.j = true;
        dispatchLayoutStep2();
        this.mLayout.setMeasuredDimensionFromChildren(r8, r9);
    L23:
        this.mLastAutoMeasureNonExactMeasuredWidth = getMeasuredWidth();
        this.mLastAutoMeasureNonExactMeasuredHeight = getMeasuredHeight();
        return;
    L26:
        if (this.mHasFixedSize == false) goto L30;
        this.mLayout.onMeasure(this.mRecycler, this.mState, r8, r9);
        return;
    L30:
        if (this.mAdapterUpdateDuringMeasure == false) goto L37;
        startInterceptRequestLayout();
        onEnterLayoutOrScroll();
        processAdapterUpdatesAndSetAnimationFlags();
        onExitLayoutOrScroll();
        x r4 = this.mState;
        if (r4.l == false) goto L34;
        r4.h = true;
    L35:
        this.mAdapterUpdateDuringMeasure = false;
        stopInterceptRequestLayout(false);
    L40:
        Adapter r5 = this.mAdapter;
        if (r5 == null) goto L43;
        x r6 = this.mState;
        r6.f = r5.getItemCount();
    L44:
        startInterceptRequestLayout();
        this.mLayout.onMeasure(this.mRecycler, this.mState, r8, r9);
        stopInterceptRequestLayout(false);
        this.mState.h = false;
        return;
    L43:
        this.mState.f = 0;
        goto L44
    L34:
        this.mAdapterHelper.j();
        this.mState.h = false;
        goto L35
    L37:
        if (this.mState.l == false) goto L40;
        setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int r2, Rect r3) {
        if (isComputingLayout() == false) goto L7;
        return false;
    L7:
        return super.onRequestFocusInDescendants(r2, r3);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable r2) {
        if ((r2 instanceof SavedState) == true) goto L6;
        super.onRestoreInstanceState(r2);
        return;
    L6:
        SavedState r3 = (SavedState) r2;
        this.mPendingSavedState = r3;
        super.onRestoreInstanceState(r3.getSuperState());
        requestLayout();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState r0 = new SavedState(super.onSaveInstanceState());
        SavedState r1 = this.mPendingSavedState;
        if (r1 == null) goto L5;
        r0.copyFrom(r1);
    L10:
        return r0;
    L5:
        m r2 = this.mLayout;
        if (r2 == null) goto L8;
        Parcelable r3 = r2.onSaveInstanceState();
    L9:
        r0.mLayoutState = r3;
        goto L10
    L8:
        r3 = null;
        goto L9
    }

    public void onScrollStateChanged(int r1) {
    }

    public void onScrolled(@Px int r1, @Px int r2) {
    }

    @Override // android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r1, r2, r3, r4);
        if (r1 != r3) goto L5;
        if (r2 != r4) goto L5;
        return;
    L5:
        invalidateGlows();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent r18) {
        boolean r8 = false;
        if (this.mLayoutSuppressed == false) goto L5;
    L108:
        return false;
    L5:
        if (this.mIgnoreMotionEventTillDown == true) goto L108;
        if (dispatchToOnItemTouchListeners(r18) == false) goto L11;
        cancelScroll();
        return true;
    L11:
        m r0 = this.mLayout;
        if (r0 != null) goto L14;
        return false;
    L14:
        boolean r10 = r0.canScrollHorizontally();
        boolean r11 = this.mLayout.canScrollVertically();
        if (this.mVelocityTracker != null) goto L17;
        this.mVelocityTracker = VelocityTracker.obtain();
    L17:
        int r1 = r18.getActionMasked();
        int r2 = r18.getActionIndex();
        if (r1 != 0) goto L20;
        int[] r3 = this.mNestedOffsets;
        r3[1] = 0;
        r3[0] = 0;
    L20:
        MotionEvent r12 = MotionEvent.obtain(r18);
        int[] r4 = this.mNestedOffsets;
        r12.offsetLocation(r4[0], r4[1]);
        if (r1 == 0) goto L100;
        if (r1 != 1) goto L24;
        this.mVelocityTracker.addMovement(r12);
        this.mVelocityTracker.computeCurrentVelocity(1000, this.mMaxFlingVelocity);
        if (r10 == false) goto L88;
        float r5 = -this.mVelocityTracker.getXVelocity(this.mScrollPointerId);
    L89:
        if (r11 == false) goto L91;
        float r6 = -this.mVelocityTracker.getYVelocity(this.mScrollPointerId);
    L93:
        if (r5 != 0.0f) goto L97;
        if (r6 != 0.0f) goto L97;
    L98:
        setScrollState(0);
    L99:
        resetScroll();
        r8 = true;
    L104:
        if (r8 == true) goto L106;
        this.mVelocityTracker.addMovement(r12);
    L106:
        r12.recycle();
        return true;
    L97:
        if (fling((int) r5, (int) r6) == true) goto L99;
    L91:
        r6 = 0.0f;
        goto L93
    L88:
        r5 = 0.0f;
        goto L89
    L24:
        if (r1 != 2) goto L26;
        int r7 = r18.findPointerIndex(this.mScrollPointerId);
        if (r7 >= 0) goto L39;
        Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.mScrollPointerId + " not found. Did any MotionEvents get skipped?");
        return false;
    L39:
        int r13 = (int) (r18.getX(r7) + 0.5f);
        int r14 = (int) (r18.getY(r7) + 0.5f);
        int r9 = this.mLastTouchX - r13;
        int r15 = this.mLastTouchY - r14;
        if (this.mScrollState == 1) goto L58;
        if (r10 == false) goto L48;
        int r16 = this.mTouchSlop;
        if (r9 <= 0) goto L45;
        r9 = Math.max(0, r9 - r16);
    L46:
        if (r9 == 0) goto L48;
        boolean r17 = true;
    L49:
        if (r11 == false) goto L56;
        int r19 = this.mTouchSlop;
        if (r15 <= 0) goto L53;
        r15 = Math.max(0, r15 - r19);
    L54:
        if (r15 == 0) goto L56;
        r17 = true;
        goto L56
    L53:
        r15 = Math.min(0, r15 + r19);
    L56:
        if (r17 == false) goto L58;
        setScrollState(1);
        goto L58
    L45:
        r9 = Math.min(0, r9 + r16);
    L48:
        r17 = false;
    L58:
        int r110 = r9;
        int r111 = r15;
        if (this.mScrollState != 1) goto L104;
        int[] r20 = this.mReusableIntPair;
        r20[0] = 0;
        r20[1] = 0;
        if (r10 == false) goto L63;
        int r21 = r110;
    L64:
        if (r11 == false) goto L66;
        int r22 = r111;
    L68:
        if (dispatchNestedPreScroll(r21, r22, r20, this.mScrollOffset, 0) == false) goto L70;
        int[] r23 = this.mReusableIntPair;
        r110 = r110 - r23[0];
        r111 = r111 - r23[1];
        int[] r24 = this.mNestedOffsets;
        int r25 = r24[0];
        int[] r26 = this.mScrollOffset;
        r24[0] = r25 + r26[0];
        r24[1] = r24[1] + r26[1];
        getParent().requestDisallowInterceptTouchEvent(true);
    L70:
        int r27 = r111;
        int[] r28 = this.mScrollOffset;
        this.mLastTouchX = r13 - r28[0];
        this.mLastTouchY = r14 - r28[1];
        if (r10 == false) goto L73;
        int r29 = r110;
    L74:
        if (r11 == false) goto L76;
        int r30 = r27;
    L78:
        if (scrollByInternal(r29, r30, r18, 0) == false) goto L80;
        getParent().requestDisallowInterceptTouchEvent(true);
    L80:
        androidx.recyclerview.widget.k r31 = this.mGapWorker;
        if (r31 == null) goto L104;
        if (r110 != 0) goto L84;
        if (r27 == 0) goto L104;
    L84:
        r31.f(this, r110, r27);
        goto L104
    L76:
        r30 = 0;
        goto L78
    L73:
        r29 = 0;
        goto L74
    L66:
        r22 = 0;
        goto L68
    L63:
        r21 = 0;
        goto L64
    L26:
        if (r1 != 3) goto L28;
        cancelScroll();
        goto L104
    L28:
        if (r1 != 5) goto L30;
        this.mScrollPointerId = r18.getPointerId(r2);
        int r32 = (int) (r18.getX(r2) + 0.5f);
        this.mLastTouchX = r32;
        this.mInitialTouchX = r32;
        int r33 = (int) (r18.getY(r2) + 0.5f);
        this.mLastTouchY = r33;
        this.mInitialTouchY = r33;
        goto L104
    L30:
        if (r1 != 6) goto L104;
        onPointerUp(r18);
        goto L104
    L100:
        this.mScrollPointerId = r18.getPointerId(0);
        int r34 = (int) (r18.getX() + 0.5f);
        this.mLastTouchX = r34;
        this.mInitialTouchX = r34;
        int r35 = (int) (r18.getY() + 0.5f);
        this.mLastTouchY = r35;
        this.mInitialTouchY = r35;
        int r112 = r10;
        if (r11 == false) goto L103;
        r112 = (r10 ? 1 : 0) | 2;
    L103:
        startNestedScroll(r112, 0);
        goto L104
    }

    void postAnimationRunner() {
        if (this.mPostedAnimatorRunner == false) goto L5;
        return;
    L5:
        if (this.mIsAttached == false) goto L9;
        ViewCompat.p0(this, this.mItemAnimatorRunner);
        this.mPostedAnimatorRunner = true;
        return;
    }

    void processDataSetCompletelyChanged(boolean r2) {
        this.mDispatchItemsChangedEvent = r2 | this.mDispatchItemsChangedEvent;
        this.mDataSetHasChangedAfterLayout = true;
        markKnownViewsInvalid();
    }

    void recordAnimationInfoIfBouncedHiddenView(a0 r4, ItemAnimator.c r5) {
        r4.setFlags(0, Segment.SIZE);
        if (this.mState.i == true) goto L5;
    L11:
        this.mViewInfoStore.e(r4, r5);
        return;
    L5:
        if (r4.isUpdated() == false) goto L11;
        if (r4.isRemoved() == true) goto L11;
        if (r4.shouldIgnore() == true) goto L11;
        long r0 = getChangedHolderKey(r4);
        this.mViewInfoStore.c(r0, r4);
        goto L11
    }

    void removeAndRecycleViews() {
        ItemAnimator r0 = this.mItemAnimator;
        if (r0 == null) goto L5;
        r0.endAnimations();
    L5:
        m r1 = this.mLayout;
        if (r1 == null) goto L8;
        r1.removeAndRecycleAllViews(this.mRecycler);
        this.mLayout.removeAndRecycleScrapInt(this.mRecycler);
    L8:
        this.mRecycler.c();
    }

    boolean removeAnimatingView(View r3) {
        startInterceptRequestLayout();
        boolean r0 = this.mChildHelper.r(r3);
        if (r0 == false) goto L5;
        a0 r4 = getChildViewHolderInt(r3);
        this.mRecycler.J(r4);
        this.mRecycler.C(r4);
    L5:
        stopInterceptRequestLayout(!r0);
        return r0;
    }

    @Override // android.view.ViewGroup
    protected void removeDetachedView(View r3, boolean r4) {
        a0 r0 = getChildViewHolderInt(r3);
        if (r0 != null) goto L5;
    L12:
        r3.clearAnimation();
        dispatchChildDetached(r3);
        super.removeDetachedView(r3, r4);
        return;
    L5:
        if (r0.isTmpDetached() == false) goto L8;
        r0.clearTmpDetachFlag();
        goto L12
    L8:
        if (r0.shouldIgnore() == true) goto L12;
        throw new IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + r0 + exceptionLabel());
    }

    public void removeItemDecoration(@NonNull l r3) {
        m r0 = this.mLayout;
        if (r0 == null) goto L5;
        r0.assertNotInLayoutOrScroll("Cannot remove item decoration during a scroll  or layout");
    L5:
        this.mItemDecorations.remove(r3);
        if (this.mItemDecorations.isEmpty() == true) goto L8;
    L12:
        markItemDecorInsetsDirty();
        requestLayout();
        return;
    L8:
        if (getOverScrollMode() != 2) goto L10;
        boolean r4 = true;
    L11:
        setWillNotDraw(r4);
        goto L12
    L10:
        r4 = false;
        goto L11
    }

    public void removeItemDecorationAt(int r4) {
        int r0 = getItemDecorationCount();
        if (r4 < 0) goto L8;
        if (r4 >= r0) goto L8;
        removeItemDecoration(getItemDecorationAt(r4));
        return;
    L8:
        throw new IndexOutOfBoundsException(r4 + " is an invalid index for size " + r0);
    }

    public void removeOnChildAttachStateChangeListener(@NonNull n r2) {
        List<n> r0 = this.mOnChildAttachStateListeners;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.remove(r2);
    }

    public void removeOnItemTouchListener(@NonNull p r2) {
        this.mOnItemTouchListeners.remove(r2);
        if (this.mInterceptingOnItemTouchListener != r2) goto L6;
        this.mInterceptingOnItemTouchListener = null;
        return;
    }

    public void removeOnScrollListener(@NonNull q r2) {
        List<q> r0 = this.mScrollListeners;
        if (r0 == null) goto L6;
        r0.remove(r2);
        return;
    }

    public void removeRecyclerListener(@NonNull t r2) {
        this.mRecyclerListeners.remove(r2);
    }

    void repositionShadowingViews() {
        int r0 = this.mChildHelper.g();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L14;
        View r2 = this.mChildHelper.f(r1);
        a0 r3 = getChildViewHolder(r2);
        if (r3 == null) goto L13;
        a0 r4 = r3.mShadowingHolder;
        if (r4 == null) goto L13;
        View r5 = r4.itemView;
        int r6 = r2.getLeft();
        int r7 = r2.getTop();
        if (r6 == r5.getLeft()) goto L11;
    L12:
        r5.layout(r6, r7, r5.getWidth() + r6, r5.getHeight() + r7);
        goto L13
    L11:
        if (r7 != r5.getTop()) goto L12;
    L13:
        r1 = r1 + 1;
        goto L3
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View r3, View r4) {
        if (this.mLayout.onRequestChildFocus(this, this.mState, r3, r4) == true) goto L6;
        if (r4 == null) goto L6;
        requestChildOnScreen(r3, r4);
    L6:
        super.requestChildFocus(r3, r4);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View r2, Rect r3, boolean r4) {
        return this.mLayout.requestChildRectangleOnScreen(this, r2, r3, r4);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean r4) {
        int r0 = this.mOnItemTouchListeners.size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        this.mOnItemTouchListeners.get(r1).onRequestDisallowInterceptTouchEvent(r4);
        r1 = r1 + 1;
        goto L3
    L5:
        super.requestDisallowInterceptTouchEvent(r4);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.mInterceptRequestLayoutDepth == 0) goto L5;
    L7:
        this.mLayoutWasDefered = true;
        return;
    L5:
        if (this.mLayoutSuppressed == true) goto L7;
        super.requestLayout();
    }

    void saveOldPositions() {
        int r0 = this.mChildHelper.j();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L8;
        a0 r2 = getChildViewHolderInt(this.mChildHelper.i(r1));
        if (r2.shouldIgnore() == true) goto L7;
        r2.saveOldPosition();
    L7:
        r1 = r1 + 1;
        goto L3
    }

    @Override // android.view.View
    public void scrollBy(int r4, int r5) {
        m r0 = this.mLayout;
        if (r0 != null) goto L7;
        Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        return;
    L7:
        if (this.mLayoutSuppressed == false) goto L9;
        return;
    L9:
        boolean r1 = r0.canScrollHorizontally();
        boolean r2 = this.mLayout.canScrollVertically();
        if (r1 == true) goto L13;
        if (r2 == true) goto L13;
        return;
    L13:
        if (r1 == true) goto L16;
        r4 = 0;
    L16:
        if (r2 == true) goto L19;
        r5 = 0;
    L19:
        scrollByInternal(r4, r5, null, 0);
    }

    boolean scrollByInternal(int r19, int r20, MotionEvent r21, int r22) {
        consumePendingUpdateOperations();
        if (this.mAdapter == null) goto L5;
        int[] r0 = this.mReusableIntPair;
        r0[0] = 0;
        r0[1] = 0;
        scrollStep(r19, r20, r0);
        int[] r1 = this.mReusableIntPair;
        int r2 = r1[0];
        int r3 = r1[1];
        int r14 = r3;
        int r15 = r2;
        int r16 = r19 - r2;
        int r17 = r20 - r3;
    L7:
        if (this.mItemDecorations.isEmpty() == true) goto L9;
        invalidate();
    L9:
        int[] r7 = this.mReusableIntPair;
        r7[0] = 0;
        r7[1] = 0;
        dispatchNestedScroll(r15, r14, r16, r17, this.mScrollOffset, r22, r7);
        int[] r4 = this.mReusableIntPair;
        int r5 = r4[0];
        int r6 = r16 - r5;
        int r8 = r4[1];
        int r9 = r17 - r8;
        if (r5 != 0) goto L14;
        if (r8 != 0) goto L14;
        boolean r10 = false;
    L15:
        int r11 = this.mLastTouchX;
        int[] r12 = this.mScrollOffset;
        int r13 = r12[0];
        this.mLastTouchX = r11 - r13;
        int r18 = this.mLastTouchY;
        int r23 = r12[1];
        this.mLastTouchY = r18 - r23;
        int[] r24 = this.mNestedOffsets;
        r24[0] = r24[0] + r13;
        r24[1] = r24[1] + r23;
        if (getOverScrollMode() == 2) goto L22;
        if (r21 != null) goto L19;
    L21:
        considerReleasingGlowsOnScroll(r19, r20);
        goto L22
    L19:
        if (n0.g(r21, 8194) == true) goto L21;
        pullGlows(r21.getX(), r6, r21.getY(), r9);
    L22:
        if (r15 != 0) goto L24;
        if (r14 != 0) goto L24;
    L26:
        if (awakenScrollBars() == true) goto L28;
        invalidate();
    L28:
        if (r10 == true) goto L34;
        if (r15 != 0) goto L35;
        if (r14 != 0) goto L36;
        return false;
    L36:
        return true;
    L35:
        return true;
    L34:
        return true;
    L24:
        dispatchOnScrolled(r15, r14);
    L14:
        r10 = true;
        goto L15
    L5:
        r14 = 0;
        r15 = 0;
        r16 = 0;
        r17 = 0;
        goto L7
    }

    void scrollStep(int r5, int r6, @Nullable int[] r7) {
        startInterceptRequestLayout();
        onEnterLayoutOrScroll();
        androidx.core.os.o.a("RV Scroll");
        fillRemainingScrollValues(this.mState);
        if (r5 == 0) goto L5;
        int r8 = this.mLayout.scrollHorizontallyBy(r5, this.mRecycler, this.mState);
    L6:
        if (r6 == 0) goto L8;
        int r9 = this.mLayout.scrollVerticallyBy(r6, this.mRecycler, this.mState);
    L9:
        androidx.core.os.o.b();
        repositionShadowingViews();
        onExitLayoutOrScroll();
        stopInterceptRequestLayout(false);
        if (r7 == null) goto L13;
        r7[0] = r8;
        r7[1] = r9;
        return;
    L13:
        return;
    L8:
        r9 = 0;
        goto L9
    L5:
        r8 = 0;
        goto L6
    }

    @Override // android.view.View
    public void scrollTo(int r1, int r2) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    public void scrollToPosition(int r2) {
        if (this.mLayoutSuppressed == false) goto L5;
        return;
    L5:
        stopScroll();
        m r0 = this.mLayout;
        if (r0 != null) goto L9;
        Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        return;
    L9:
        r0.scrollToPosition(r2);
        awakenScrollBars();
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public void sendAccessibilityEventUnchecked(AccessibilityEvent r2) {
        if (shouldDeferAccessibilityEvent(r2) == false) goto L5;
        return;
    L5:
        super.sendAccessibilityEventUnchecked(r2);
    }

    public void setAccessibilityDelegateCompat(@Nullable androidx.recyclerview.widget.w r1) {
        this.mAccessibilityDelegate = r1;
        ViewCompat.x0(this, r1);
    }

    public void setAdapter(@Nullable Adapter r3) {
        setLayoutFrozen(false);
        setAdapterInternal(r3, false, true);
        processDataSetCompletelyChanged(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(@Nullable j r2) {
        if (r2 != this.mChildDrawingOrderCallback) goto L5;
        return;
    L5:
        this.mChildDrawingOrderCallback = r2;
        if (r2 == null) goto L8;
        boolean r3 = true;
    L9:
        setChildrenDrawingOrderEnabled(r3);
        return;
    L8:
        r3 = false;
        goto L9
    }

    @VisibleForTesting
    boolean setChildImportantForAccessibilityInternal(a0 r2, int r3) {
        if (isComputingLayout() == false) goto L6;
        r2.mPendingAccessibilityState = r3;
        this.mPendingAccessibilityImportanceChange.add(r2);
        return false;
    L6:
        ViewCompat.J0(r2.itemView, r3);
        return true;
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean r2) {
        if (r2 == this.mClipToPadding) goto L5;
        invalidateGlows();
    L5:
        this.mClipToPadding = r2;
        super.setClipToPadding(r2);
        if (this.mFirstLayoutComplete == false) goto L9;
        requestLayout();
        return;
    }

    public void setEdgeEffectFactory(@NonNull EdgeEffectFactory r1) {
        androidx.core.util.h.g(r1);
        this.mEdgeEffectFactory = r1;
        invalidateGlows();
    }

    public void setHasFixedSize(boolean r1) {
        this.mHasFixedSize = r1;
    }

    public void setItemAnimator(@Nullable ItemAnimator r3) {
        ItemAnimator r0 = this.mItemAnimator;
        if (r0 == null) goto L5;
        r0.endAnimations();
        this.mItemAnimator.setListener(null);
    L5:
        this.mItemAnimator = r3;
        if (r3 == null) goto L9;
        r3.setListener(this.mItemAnimatorListener);
        return;
    }

    public void setItemViewCacheSize(int r2) {
        this.mRecycler.G(r2);
    }

    @Deprecated
    public void setLayoutFrozen(boolean r1) {
        suppressLayout(r1);
    }

    public void setLayoutManager(@Nullable m r4) {
        if (r4 != this.mLayout) goto L5;
        return;
    L5:
        stopScroll();
        if (this.mLayout == null) goto L14;
        ItemAnimator r0 = this.mItemAnimator;
        if (r0 == null) goto L10;
        r0.endAnimations();
    L10:
        this.mLayout.removeAndRecycleAllViews(this.mRecycler);
        this.mLayout.removeAndRecycleScrapInt(this.mRecycler);
        this.mRecycler.c();
        if (this.mIsAttached == false) goto L13;
        this.mLayout.dispatchDetachedFromWindow(this, this.mRecycler);
    L13:
        this.mLayout.setRecyclerView(null);
        this.mLayout = null;
    L15:
        this.mChildHelper.o();
        this.mLayout = r4;
        if (r4 != null) goto L18;
    L24:
        this.mRecycler.K();
        requestLayout();
        return;
    L18:
        if (r4.mRecyclerView != null) goto L23;
        r4.setRecyclerView(this);
        if (this.mIsAttached == false) goto L24;
        this.mLayout.dispatchAttachedToWindow(this);
        goto L24
    L23:
        throw new IllegalArgumentException("LayoutManager " + r4 + " is already attached to a RecyclerView:" + r4.mRecyclerView.exceptionLabel());
    L14:
        this.mRecycler.c();
        goto L15
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition r2) {
        if (r2 != null) goto L6;
        super.setLayoutTransition(null);
        return;
    L6:
        throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean r2) {
        getScrollingChildHelper().n(r2);
    }

    public void setOnFlingListener(@Nullable o r1) {
        this.mOnFlingListener = r1;
    }

    @Deprecated
    public void setOnScrollListener(@Nullable q r1) {
        this.mScrollListener = r1;
    }

    public void setPreserveFocusAfterLayout(boolean r1) {
        this.mPreserveFocusAfterLayout = r1;
    }

    public void setRecycledViewPool(@Nullable r r2) {
        this.mRecycler.E(r2);
    }

    @Deprecated
    public void setRecyclerListener(@Nullable t r1) {
        this.mRecyclerListener = r1;
    }

    void setScrollState(int r2) {
        if (r2 != this.mScrollState) goto L5;
        return;
    L5:
        this.mScrollState = r2;
        if (r2 == 2) goto L8;
        stopScrollersInternal();
    L8:
        dispatchOnScrollStateChanged(r2);
    }

    public void setScrollingTouchSlop(int r4) {
        ViewConfiguration r0 = ViewConfiguration.get(getContext());
        if (r4 != 0) goto L5;
    L8:
        int r5 = r0.getScaledTouchSlop();
    L9:
        this.mTouchSlop = r5;
        return;
    L5:
        if (r4 == 1) goto L7;
        Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + r4 + "; using default value");
        goto L8
    L7:
        r5 = r0.getScaledPagingTouchSlop();
        goto L9
    }

    public void setViewCacheExtension(@Nullable y r2) {
        this.mRecycler.F(r2);
    }

    boolean shouldDeferAccessibilityEvent(AccessibilityEvent r3) {
        int r1 = 0;
        if (isComputingLayout() == false) goto L12;
        if (r3 == null) goto L6;
        int r4 = AccessibilityEventCompat.a(r3);
    L7:
        if (r4 == 0) goto L10;
        r1 = r4;
    L10:
        this.mEatenAccessibilityChangeFlags |= r1;
        return true;
    L6:
        r4 = 0;
        goto L7
    L12:
        return false;
    }

    public void smoothScrollBy(@Px int r2, @Px int r3) {
        smoothScrollBy(r2, r3, null);
    }

    public void smoothScrollBy(@Px int r2, @Px int r3, @Nullable Interpolator r4) {
        smoothScrollBy(r2, r3, r4, Integer.MIN_VALUE);
    }

    public void smoothScrollBy(@Px int r7, @Px int r8, @Nullable Interpolator r9, int r10) {
        smoothScrollBy(r7, r8, r9, r10, false);
    }

    void smoothScrollBy(@Px int r4, @Px int r5, @Nullable Interpolator r6, int r7, boolean r8) {
        m r0 = this.mLayout;
        if (r0 != null) goto L7;
        Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        return;
    L7:
        if (this.mLayoutSuppressed == false) goto L9;
        return;
    L9:
        int r1 = 0;
        if (r0.canScrollHorizontally() == true) goto L13;
        r4 = 0;
    L13:
        if (this.mLayout.canScrollVertically() == true) goto L15;
        r5 = 0;
    L15:
        if (r4 != 0) goto L18;
        if (r5 != 0) goto L18;
        return;
    L18:
        if (r7 == Integer.MIN_VALUE) goto L22;
        if (r7 > 0) goto L22;
        boolean r2 = false;
    L23:
        if (r2 == false) goto L31;
        if (r8 == false) goto L30;
        if (r4 == 0) goto L27;
        r1 = 1;
    L27:
        if (r5 == 0) goto L29;
        r1 = r1 | 2;
    L29:
        startNestedScroll(r1, 1);
    L30:
        this.mViewFlinger.e(r4, r5, r7, r6);
        return;
    L31:
        scrollBy(r4, r5);
        return;
    L22:
        r2 = true;
        goto L23
    }

    public void smoothScrollToPosition(int r3) {
        if (this.mLayoutSuppressed == false) goto L5;
        return;
    L5:
        m r0 = this.mLayout;
        if (r0 != null) goto L9;
        Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        return;
    L9:
        r0.smoothScrollToPosition(this, this.mState, r3);
    }

    void startInterceptRequestLayout() {
        int r0 = this.mInterceptRequestLayoutDepth + 1;
        this.mInterceptRequestLayoutDepth = r0;
        if (r0 == 1) goto L5;
        return;
    L5:
        if (this.mLayoutSuppressed == true) goto L9;
        this.mLayoutWasDefered = false;
        return;
    }

    @Override // android.view.View
    public boolean startNestedScroll(int r2) {
        return getScrollingChildHelper().p(r2);
    }

    public boolean startNestedScroll(int r2, int r3) {
        return getScrollingChildHelper().q(r2, r3);
    }

    void stopInterceptRequestLayout(boolean r4) {
        if (this.mInterceptRequestLayoutDepth >= 1) goto L6;
        this.mInterceptRequestLayoutDepth = 1;
    L6:
        if (r4 == true) goto L11;
        if (this.mLayoutSuppressed == true) goto L11;
        this.mLayoutWasDefered = false;
    L11:
        if (this.mInterceptRequestLayoutDepth != 1) goto L25;
        if (r4 == false) goto L23;
        if (this.mLayoutWasDefered == false) goto L23;
        if (this.mLayoutSuppressed == true) goto L23;
        if (this.mLayout == null) goto L23;
        if (this.mAdapter == null) goto L23;
        dispatchLayout();
    L23:
        if (this.mLayoutSuppressed == true) goto L25;
        this.mLayoutWasDefered = false;
    L25:
        this.mInterceptRequestLayoutDepth--;
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        getScrollingChildHelper().r();
    }

    public void stopNestedScroll(int r2) {
        getScrollingChildHelper().s(r2);
    }

    public void stopScroll() {
        setScrollState(0);
        stopScrollersInternal();
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean r10) {
        if (r10 == this.mLayoutSuppressed) goto L16;
        assertNotInLayoutOrScroll("Do not suppressLayout in layout or scroll");
        if (r10 == true) goto L14;
        this.mLayoutSuppressed = false;
        if (this.mLayoutWasDefered == true) goto L9;
    L13:
        this.mLayoutWasDefered = false;
        return;
    L9:
        if (this.mLayout == null) goto L13;
        if (this.mAdapter == null) goto L13;
        requestLayout();
        goto L13
    L14:
        long r3 = SystemClock.uptimeMillis();
        onTouchEvent(MotionEvent.obtain(r3, r3, 3, 0.0f, 0.0f, 0));
        this.mLayoutSuppressed = true;
        this.mIgnoreMotionEventTillDown = true;
        stopScroll();
        return;
    }

    public void swapAdapter(@Nullable Adapter r2, boolean r3) {
        setLayoutFrozen(false);
        setAdapterInternal(r2, true, r3);
        processDataSetCompletelyChanged(true);
        requestLayout();
    }

    void viewRangeUpdate(int r7, int r8, Object r9) {
        int r0 = this.mChildHelper.j();
        int r1 = r7 + r8;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L14;
        View r3 = this.mChildHelper.i(r2);
        a0 r4 = getChildViewHolderInt(r3);
        if (r4 == null) goto L13;
        if (r4.shouldIgnore() == true) goto L13;
        int r5 = r4.mPosition;
        if (r5 < r7) goto L13;
        if (r5 >= r1) goto L13;
        r4.addFlags(2);
        r4.addChangePayload(r9);
        ((LayoutParams) r3.getLayoutParams()).mInsetsDirty = true;
    L13:
        r2 = r2 + 1;
        goto L3
    L14:
        this.mRecycler.M(r7, r8);
    }
}
