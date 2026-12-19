package com.google.android.flexbox;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.p;
import androidx.recyclerview.widget.u;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class FlexboxLayoutManager extends RecyclerView.m implements FlexContainer, RecyclerView.w.b {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final Rect TEMP_RECT = null;
    private int mAlignItems;
    private AnchorInfo mAnchorInfo;
    private final Context mContext;
    private int mDirtyPosition;
    private int mFlexDirection;
    private List<FlexLine> mFlexLines;
    private FlexboxHelper.FlexLinesResult mFlexLinesResult;
    private int mFlexWrap;
    private final FlexboxHelper mFlexboxHelper;
    private boolean mFromBottomToTop;
    private boolean mIsRtl;
    private int mJustifyContent;
    private int mLastHeight;
    private int mLastWidth;
    private LayoutState mLayoutState;
    private int mMaxLine;
    private u mOrientationHelper;
    private View mParent;
    private SavedState mPendingSavedState;
    private int mPendingScrollPosition;
    private int mPendingScrollPositionOffset;
    private boolean mRecycleChildrenOnDetach;
    private RecyclerView.s mRecycler;
    private RecyclerView.x mState;
    private u mSubOrientationHelper;
    private SparseArray<View> mViewCache;

    /* JADX INFO: renamed from: com.google.android.flexbox.FlexboxLayoutManager$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private class AnchorInfo {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private boolean mAssignedFromSavedState;
        private int mCoordinate;
        private int mFlexLinePosition;
        private boolean mLayoutFromEnd;
        private int mPerpendicularCoordinate;
        private int mPosition;
        private boolean mValid;
        final /* synthetic */ FlexboxLayoutManager this$0;

        static {
        }

        private AnchorInfo(FlexboxLayoutManager r1) {
            this.this$0 = r1;
        }

        /* synthetic */ AnchorInfo(FlexboxLayoutManager r1, AnonymousClass1 r2) {
            this(r1);
        }

        static /* synthetic */ int access$1300(AnchorInfo r0) {
            return r0.mPosition;
        }

        static /* synthetic */ int access$1302(AnchorInfo r0, int r1) {
            r0.mPosition = r1;
            return r1;
        }

        static /* synthetic */ int access$1400(AnchorInfo r0) {
            return r0.mFlexLinePosition;
        }

        static /* synthetic */ int access$1402(AnchorInfo r0, int r1) {
            r0.mFlexLinePosition = r1;
            return r1;
        }

        static /* synthetic */ void access$1600(AnchorInfo r0) {
            r0.assignCoordinateFromPadding();
        }

        static /* synthetic */ int access$1700(AnchorInfo r0) {
            return r0.mCoordinate;
        }

        static /* synthetic */ int access$1702(AnchorInfo r0, int r1) {
            r0.mCoordinate = r1;
            return r1;
        }

        static /* synthetic */ boolean access$1802(AnchorInfo r0, boolean r1) {
            r0.mAssignedFromSavedState = r1;
            return r1;
        }

        static /* synthetic */ void access$1900(AnchorInfo r0, View r1) {
            r0.assignFromView(r1);
        }

        static /* synthetic */ int access$2400(AnchorInfo r0) {
            return r0.mPerpendicularCoordinate;
        }

        static /* synthetic */ int access$2402(AnchorInfo r0, int r1) {
            r0.mPerpendicularCoordinate = r1;
            return r1;
        }

        static /* synthetic */ boolean access$700(AnchorInfo r0) {
            return r0.mValid;
        }

        static /* synthetic */ boolean access$702(AnchorInfo r0, boolean r1) {
            r0.mValid = r1;
            return r1;
        }

        static /* synthetic */ void access$800(AnchorInfo r0) {
            r0.reset();
        }

        static /* synthetic */ boolean access$900(AnchorInfo r0) {
            return r0.mLayoutFromEnd;
        }

        static /* synthetic */ boolean access$902(AnchorInfo r0, boolean r1) {
            r0.mLayoutFromEnd = r1;
            return r1;
        }

        private void assignCoordinateFromPadding() {
            if (this.this$0.isMainAxisDirectionHorizontal() == true) goto L11;
            if (FlexboxLayoutManager.access$3000(this.this$0) == false) goto L11;
            if (this.mLayoutFromEnd == true) goto L12;
            int r0 = this.this$0.getWidth() - FlexboxLayoutManager.access$3100(this.this$0).n();
        L14:
            this.mCoordinate = r0;
            return;
        L12:
            r0 = FlexboxLayoutManager.access$3100(this.this$0).i();
        L11:
            if (this.mLayoutFromEnd == true) goto L12;
            r0 = FlexboxLayoutManager.access$3100(this.this$0).n();
            goto L14
        }

        private void assignFromView(View r4) {
            if (this.this$0.isMainAxisDirectionHorizontal() == true) goto L11;
            if (FlexboxLayoutManager.access$3000(this.this$0) == false) goto L11;
            if (this.mLayoutFromEnd == false) goto L9;
            int r0 = FlexboxLayoutManager.access$3100(this.this$0).g(r4);
        L13:
            int r1 = r0 + FlexboxLayoutManager.access$3100(this.this$0).p();
        L15:
            this.mCoordinate = r1;
            this.mPosition = this.this$0.getPosition(r4);
            int r5 = 0;
            this.mAssignedFromSavedState = false;
            int[] r2 = FlexboxLayoutManager.access$3200(this.this$0).mIndexToFlexLine;
            int r3 = this.mPosition;
            if (r3 != (-1)) goto L19;
            r3 = 0;
        L19:
            int r6 = r2[r3];
            if (r6 == (-1)) goto L22;
            r5 = r6;
        L22:
            this.mFlexLinePosition = r5;
            if (FlexboxLayoutManager.access$3300(this.this$0).size() <= this.mFlexLinePosition) goto L26;
            this.mPosition = ((FlexLine) FlexboxLayoutManager.access$3300(this.this$0).get(this.mFlexLinePosition)).mFirstIndex;
            return;
        L26:
            return;
        L9:
            r1 = FlexboxLayoutManager.access$3100(this.this$0).d(r4);
        L11:
            if (this.mLayoutFromEnd == false) goto L14;
            r0 = FlexboxLayoutManager.access$3100(this.this$0).d(r4);
            goto L13
        L14:
            r1 = FlexboxLayoutManager.access$3100(this.this$0).g(r4);
            goto L15
        }

        private void reset() {
            this.mPosition = -1;
            this.mFlexLinePosition = -1;
            this.mCoordinate = Integer.MIN_VALUE;
            boolean r0 = false;
            this.mValid = false;
            this.mAssignedFromSavedState = false;
            if (this.this$0.isMainAxisDirectionHorizontal() == false) goto L13;
            if (FlexboxLayoutManager.access$2800(this.this$0) != 0) goto L10;
            if (FlexboxLayoutManager.access$2900(this.this$0) == 1) goto L19;
        L20:
            this.mLayoutFromEnd = r0;
            return;
        L19:
            r0 = true;
            goto L20
        L10:
            if (FlexboxLayoutManager.access$2800(this.this$0) != 2) goto L20;
        L13:
            if (FlexboxLayoutManager.access$2800(this.this$0) != 0) goto L18;
            if (FlexboxLayoutManager.access$2900(this.this$0) != 3) goto L20;
        L18:
            if (FlexboxLayoutManager.access$2800(this.this$0) != 2) goto L20;
            goto L19
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.mPosition + ", mFlexLinePosition=" + this.mFlexLinePosition + ", mCoordinate=" + this.mCoordinate + ", mPerpendicularCoordinate=" + this.mPerpendicularCoordinate + ", mLayoutFromEnd=" + this.mLayoutFromEnd + ", mValid=" + this.mValid + ", mAssignedFromSavedState=" + this.mAssignedFromSavedState + '}';
        }
    }

    public static class LayoutParams extends RecyclerView.LayoutParams implements FlexItem {
        public static final Parcelable.Creator<LayoutParams> CREATOR = null;
        private int mAlignSelf;
        private float mFlexBasisPercent;
        private float mFlexGrow;
        private float mFlexShrink;
        private int mMaxHeight;
        private int mMaxWidth;
        private int mMinHeight;
        private int mMinWidth;
        private boolean mWrapBefore;

        static {
            CREATOR = new AnonymousClass1();
        }

        public LayoutParams(int r1, int r2) {
            super(r1, r2);
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMaxWidth = 16777215;
            this.mMaxHeight = 16777215;
        }

        public LayoutParams(Context r1, AttributeSet r2) {
            super(r1, r2);
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMaxWidth = 16777215;
            this.mMaxHeight = 16777215;
        }

        protected LayoutParams(Parcel r2) {
            super(-2, -2);
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMaxWidth = 16777215;
            this.mMaxHeight = 16777215;
            this.mFlexGrow = r2.readFloat();
            this.mFlexShrink = r2.readFloat();
            this.mAlignSelf = r2.readInt();
            this.mFlexBasisPercent = r2.readFloat();
            this.mMinWidth = r2.readInt();
            this.mMinHeight = r2.readInt();
            this.mMaxWidth = r2.readInt();
            this.mMaxHeight = r2.readInt();
            if (r2.readByte() == 0) goto L5;
            boolean r0 = true;
        L6:
            this.mWrapBefore = r0;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = r2.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = r2.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = r2.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = r2.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = r2.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = r2.readInt();
            return;
        L5:
            r0 = false;
            goto L6
        }

        public LayoutParams(ViewGroup.LayoutParams r1) {
            super(r1);
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMaxWidth = 16777215;
            this.mMaxHeight = 16777215;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams r1) {
            super(r1);
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMaxWidth = 16777215;
            this.mMaxHeight = 16777215;
        }

        public LayoutParams(RecyclerView.LayoutParams r1) {
            super(r1);
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMaxWidth = 16777215;
            this.mMaxHeight = 16777215;
        }

        public LayoutParams(LayoutParams r2) {
            super(r2);
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMaxWidth = 16777215;
            this.mMaxHeight = 16777215;
            this.mFlexGrow = r2.mFlexGrow;
            this.mFlexShrink = r2.mFlexShrink;
            this.mAlignSelf = r2.mAlignSelf;
            this.mFlexBasisPercent = r2.mFlexBasisPercent;
            this.mMinWidth = r2.mMinWidth;
            this.mMinHeight = r2.mMinHeight;
            this.mMaxWidth = r2.mMaxWidth;
            this.mMaxHeight = r2.mMaxHeight;
            this.mWrapBefore = r2.mWrapBefore;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getAlignSelf() {
            return this.mAlignSelf;
        }

        @Override // com.google.android.flexbox.FlexItem
        public float getFlexBasisPercent() {
            return this.mFlexBasisPercent;
        }

        @Override // com.google.android.flexbox.FlexItem
        public float getFlexGrow() {
            return this.mFlexGrow;
        }

        @Override // com.google.android.flexbox.FlexItem
        public float getFlexShrink() {
            return this.mFlexShrink;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getHeight() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMarginBottom() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMarginLeft() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMarginRight() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMarginTop() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMaxHeight() {
            return this.mMaxHeight;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMaxWidth() {
            return this.mMaxWidth;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMinHeight() {
            return this.mMinHeight;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMinWidth() {
            return this.mMinWidth;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getOrder() {
            return 1;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getWidth() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // com.google.android.flexbox.FlexItem
        public boolean isWrapBefore() {
            return this.mWrapBefore;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setAlignSelf(int r1) {
            this.mAlignSelf = r1;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setFlexBasisPercent(float r1) {
            this.mFlexBasisPercent = r1;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setFlexGrow(float r1) {
            this.mFlexGrow = r1;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setFlexShrink(float r1) {
            this.mFlexShrink = r1;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setHeight(int r1) {
            ((ViewGroup.MarginLayoutParams) this).height = r1;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setMaxHeight(int r1) {
            this.mMaxHeight = r1;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setMaxWidth(int r1) {
            this.mMaxWidth = r1;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setMinHeight(int r1) {
            this.mMinHeight = r1;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setMinWidth(int r1) {
            this.mMinWidth = r1;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setOrder(int r2) {
            throw new UnsupportedOperationException("Setting the order in the FlexboxLayoutManager is not supported. Use FlexboxLayout if you need to reorder using the attribute.");
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setWidth(int r1) {
            ((ViewGroup.MarginLayoutParams) this).width = r1;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setWrapBefore(boolean r1) {
            this.mWrapBefore = r1;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel r1, int r2) {
            r1.writeFloat(this.mFlexGrow);
            r1.writeFloat(this.mFlexShrink);
            r1.writeInt(this.mAlignSelf);
            r1.writeFloat(this.mFlexBasisPercent);
            r1.writeInt(this.mMinWidth);
            r1.writeInt(this.mMinHeight);
            r1.writeInt(this.mMaxWidth);
            r1.writeInt(this.mMaxHeight);
            r1.writeByte(this.mWrapBefore ? 1 : 0);
            r1.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            r1.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            r1.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            r1.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            r1.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            r1.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }
    }

    private static class LayoutState {
        private int mAvailable;
        private int mFlexLinePosition;
        private boolean mInfinite;
        private int mItemDirection;
        private int mLastScrollDelta;
        private int mLayoutDirection;
        private int mOffset;
        private int mPosition;
        private int mScrollingOffset;
        private boolean mShouldRecycle;

        private LayoutState() {
            this.mItemDirection = 1;
            this.mLayoutDirection = 1;
        }

        /* synthetic */ LayoutState(AnonymousClass1 r1) {
            this();
        }

        static /* synthetic */ int access$1000(LayoutState r0) {
            return r0.mOffset;
        }

        static /* synthetic */ int access$1002(LayoutState r0, int r1) {
            r0.mOffset = r1;
            return r1;
        }

        static /* synthetic */ boolean access$1100(LayoutState r0) {
            return r0.mInfinite;
        }

        static /* synthetic */ boolean access$1102(LayoutState r0, boolean r1) {
            r0.mInfinite = r1;
            return r1;
        }

        static /* synthetic */ int access$1200(LayoutState r0) {
            return r0.mAvailable;
        }

        static /* synthetic */ int access$1202(LayoutState r0, int r1) {
            r0.mAvailable = r1;
            return r1;
        }

        static /* synthetic */ int access$1500(LayoutState r0) {
            return r0.mFlexLinePosition;
        }

        static /* synthetic */ int access$1502(LayoutState r0, int r1) {
            r0.mFlexLinePosition = r1;
            return r1;
        }

        static /* synthetic */ int access$1508(LayoutState r2) {
            int r0 = r2.mFlexLinePosition;
            r2.mFlexLinePosition = r0 + 1;
            return r0;
        }

        static /* synthetic */ int access$1510(LayoutState r2) {
            int r0 = r2.mFlexLinePosition;
            r2.mFlexLinePosition = r0 - 1;
            return r0;
        }

        static /* synthetic */ int access$2000(LayoutState r0) {
            return r0.mScrollingOffset;
        }

        static /* synthetic */ int access$2002(LayoutState r0, int r1) {
            r0.mScrollingOffset = r1;
            return r1;
        }

        static /* synthetic */ boolean access$2100(LayoutState r0, RecyclerView.x r1, List r2) {
            return r0.hasMore(r1, r2);
        }

        static /* synthetic */ int access$2200(LayoutState r0) {
            return r0.mPosition;
        }

        static /* synthetic */ int access$2202(LayoutState r0, int r1) {
            r0.mPosition = r1;
            return r1;
        }

        static /* synthetic */ int access$2300(LayoutState r0) {
            return r0.mLayoutDirection;
        }

        static /* synthetic */ int access$2302(LayoutState r0, int r1) {
            r0.mLayoutDirection = r1;
            return r1;
        }

        static /* synthetic */ int access$2500(LayoutState r0) {
            return r0.mItemDirection;
        }

        static /* synthetic */ int access$2502(LayoutState r0, int r1) {
            r0.mItemDirection = r1;
            return r1;
        }

        static /* synthetic */ int access$2702(LayoutState r0, int r1) {
            r0.mLastScrollDelta = r1;
            return r1;
        }

        static /* synthetic */ boolean access$500(LayoutState r0) {
            return r0.mShouldRecycle;
        }

        static /* synthetic */ boolean access$502(LayoutState r0, boolean r1) {
            r0.mShouldRecycle = r1;
            return r1;
        }

        private boolean hasMore(RecyclerView.x r2, List<FlexLine> r3) {
            int r0 = this.mPosition;
            if (r0 >= 0) goto L5;
        L11:
            return false;
        L5:
            if (r0 >= r2.c()) goto L11;
            int r4 = this.mFlexLinePosition;
            if (r4 < 0) goto L11;
            if (r4 >= r3.size()) goto L11;
            return true;
        }

        public String toString() {
            return "LayoutState{mAvailable=" + this.mAvailable + ", mFlexLinePosition=" + this.mFlexLinePosition + ", mPosition=" + this.mPosition + ", mOffset=" + this.mOffset + ", mScrollingOffset=" + this.mScrollingOffset + ", mLastScrollDelta=" + this.mLastScrollDelta + ", mItemDirection=" + this.mItemDirection + ", mLayoutDirection=" + this.mLayoutDirection + '}';
        }
    }

    private static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = null;
        private int mAnchorOffset;
        private int mAnchorPosition;

        static {
            CREATOR = new AnonymousClass1();
        }

        SavedState() {
        }

        private SavedState(Parcel r2) {
            this.mAnchorPosition = r2.readInt();
            this.mAnchorOffset = r2.readInt();
        }

        /* synthetic */ SavedState(Parcel r1, AnonymousClass1 r2) {
            this(r1);
        }

        private SavedState(SavedState r2) {
            this.mAnchorPosition = r2.mAnchorPosition;
            this.mAnchorOffset = r2.mAnchorOffset;
        }

        /* synthetic */ SavedState(SavedState r1, AnonymousClass1 r2) {
            this(r1);
        }

        static /* synthetic */ int access$200(SavedState r0) {
            return r0.mAnchorPosition;
        }

        static /* synthetic */ int access$202(SavedState r0, int r1) {
            r0.mAnchorPosition = r1;
            return r1;
        }

        static /* synthetic */ int access$300(SavedState r0) {
            return r0.mAnchorOffset;
        }

        static /* synthetic */ int access$302(SavedState r0, int r1) {
            r0.mAnchorOffset = r1;
            return r1;
        }

        static /* synthetic */ void access$400(SavedState r0) {
            r0.invalidateAnchor();
        }

        static /* synthetic */ boolean access$600(SavedState r0, int r1) {
            return r0.hasValidAnchor(r1);
        }

        private boolean hasValidAnchor(int r2) {
            int r0 = this.mAnchorPosition;
            if (r0 < 0) goto L6;
            if (r0 >= r2) goto L6;
            return true;
        L6:
            return false;
        }

        private void invalidateAnchor() {
            this.mAnchorPosition = -1;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "SavedState{mAnchorPosition=" + this.mAnchorPosition + ", mAnchorOffset=" + this.mAnchorOffset + '}';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel r1, int r2) {
            r1.writeInt(this.mAnchorPosition);
            r1.writeInt(this.mAnchorOffset);
        }
    }

    static {
        TEMP_RECT = new Rect();
    }

    public FlexboxLayoutManager(Context r3) {
        this(r3, 0, 1);
    }

    public FlexboxLayoutManager(Context r2, int r3) {
        this(r2, r3, 1);
    }

    public FlexboxLayoutManager(Context r4, int r5, int r6) {
        this.mMaxLine = -1;
        this.mFlexLines = new ArrayList();
        this.mFlexboxHelper = new FlexboxHelper(this);
        this.mAnchorInfo = new AnchorInfo(this, null);
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mLastWidth = Integer.MIN_VALUE;
        this.mLastHeight = Integer.MIN_VALUE;
        this.mViewCache = new SparseArray();
        this.mDirtyPosition = -1;
        this.mFlexLinesResult = new FlexboxHelper.FlexLinesResult();
        setFlexDirection(r5);
        setFlexWrap(r6);
        setAlignItems(4);
        setAutoMeasureEnabled(true);
        this.mContext = r4;
    }

    public FlexboxLayoutManager(Context r4, AttributeSet r5, int r6, int r7) {
        this.mMaxLine = -1;
        this.mFlexLines = new ArrayList();
        this.mFlexboxHelper = new FlexboxHelper(this);
        this.mAnchorInfo = new AnchorInfo(this, null);
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mLastWidth = Integer.MIN_VALUE;
        this.mLastHeight = Integer.MIN_VALUE;
        this.mViewCache = new SparseArray();
        this.mDirtyPosition = -1;
        this.mFlexLinesResult = new FlexboxHelper.FlexLinesResult();
        RecyclerView.m.d r8 = RecyclerView.m.getProperties(r4, r5, r6, r7);
        int r9 = r8.a;
        if (r9 == 0) goto L11;
        if (r9 == 1) goto L7;
    L15:
        setFlexWrap(1);
        setAlignItems(4);
        setAutoMeasureEnabled(true);
        this.mContext = r4;
        return;
    L7:
        if (r8.c == false) goto L9;
        int r10 = 3;
    L14:
        setFlexDirection(r10);
        goto L15
    L9:
        r10 = 2;
        goto L14
    L11:
        if (r8.c == false) goto L13;
        setFlexDirection(1);
        goto L15
    L13:
        r10 = 0;
        goto L14
    }

    static /* synthetic */ int access$2800(FlexboxLayoutManager r0) {
        return r0.mFlexWrap;
    }

    static /* synthetic */ int access$2900(FlexboxLayoutManager r0) {
        return r0.mFlexDirection;
    }

    static /* synthetic */ boolean access$3000(FlexboxLayoutManager r0) {
        return r0.mIsRtl;
    }

    static /* synthetic */ u access$3100(FlexboxLayoutManager r0) {
        return r0.mOrientationHelper;
    }

    static /* synthetic */ FlexboxHelper access$3200(FlexboxLayoutManager r0) {
        return r0.mFlexboxHelper;
    }

    static /* synthetic */ List access$3300(FlexboxLayoutManager r0) {
        return r0.mFlexLines;
    }

    private boolean canViewBeRecycledFromEnd(View r4, int r5) {
        if (isMainAxisDirectionHorizontal() == true) goto L12;
        if (this.mIsRtl == false) goto L12;
        if (this.mOrientationHelper.d(r4) <= r5) goto L16;
        return false;
    L16:
        return true;
    L12:
        if (this.mOrientationHelper.g(r4) >= (this.mOrientationHelper.h() - r5)) goto L17;
        return false;
    L17:
        return true;
    }

    private boolean canViewBeRecycledFromStart(View r5, int r6) {
        if (isMainAxisDirectionHorizontal() == true) goto L12;
        if (this.mIsRtl == false) goto L12;
        if ((this.mOrientationHelper.h() - this.mOrientationHelper.g(r5)) <= r6) goto L16;
        return false;
    L16:
        return true;
    L12:
        if (this.mOrientationHelper.d(r5) <= r6) goto L17;
        return false;
    L17:
        return true;
    }

    private void clearFlexLines() {
        this.mFlexLines.clear();
        AnchorInfo.access$800(this.mAnchorInfo);
        AnchorInfo.access$2402(this.mAnchorInfo, 0);
    }

    private int computeScrollExtent(RecyclerView.x r4) {
        if (getChildCount() != 0) goto L5;
        return 0;
    L5:
        int r0 = r4.c();
        ensureOrientationHelper();
        View r2 = findFirstReferenceChild(r0);
        View r1 = findLastReferenceChild(r0);
        if (r4.c() == 0) goto L12;
        if (r2 == null) goto L12;
        if (r1 == null) goto L12;
        int r5 = this.mOrientationHelper.d(r1) - this.mOrientationHelper.g(r2);
        return Math.min(this.mOrientationHelper.o(), r5);
    L12:
        return 0;
    }

    private int computeScrollOffset(RecyclerView.x r7) {
        if (getChildCount() != 0) goto L5;
        return 0;
    L5:
        int r0 = r7.c();
        View r2 = findFirstReferenceChild(r0);
        View r1 = findLastReferenceChild(r0);
        if (r7.c() == 0) goto L17;
        if (r2 == null) goto L17;
        if (r1 == null) goto L17;
        int r8 = getPosition(r2);
        int r3 = getPosition(r1);
        int r4 = Math.abs(this.mOrientationHelper.d(r1) - this.mOrientationHelper.g(r2));
        int[] r5 = this.mFlexboxHelper.mIndexToFlexLine;
        int r9 = r5[r8];
        if (r9 == 0) goto L17;
        if (r9 == (-1)) goto L17;
        return Math.round((r9 * (r4 / ((r5[r3] - r9) + 1))) + (this.mOrientationHelper.n() - this.mOrientationHelper.g(r2)));
    L17:
        return 0;
    }

    private int computeScrollRange(RecyclerView.x r6) {
        if (getChildCount() != 0) goto L5;
        return 0;
    L5:
        int r0 = r6.c();
        View r2 = findFirstReferenceChild(r0);
        View r1 = findLastReferenceChild(r0);
        if (r6.c() == 0) goto L12;
        if (r2 == null) goto L12;
        if (r1 == null) goto L12;
        int r3 = findFirstVisibleItemPosition();
        return (int) ((Math.abs(this.mOrientationHelper.d(r1) - this.mOrientationHelper.g(r2)) / ((findLastVisibleItemPosition() - r3) + 1)) * r6.c());
    L12:
        return 0;
    }

    private void ensureLayoutState() {
        if (this.mLayoutState != null) goto L6;
        this.mLayoutState = new LayoutState(null);
        return;
    }

    private void ensureOrientationHelper() {
        if (this.mOrientationHelper == null) goto L6;
        return;
    L6:
        if (isMainAxisDirectionHorizontal() == false) goto L11;
        if (this.mFlexWrap == 0) goto L13;
    L12:
        this.mOrientationHelper = u.c(this);
        u r0 = u.a(this);
    L14:
        this.mSubOrientationHelper = r0;
        return;
    L13:
        this.mOrientationHelper = u.a(this);
        r0 = u.c(this);
        goto L14
    L11:
        if (this.mFlexWrap != 0) goto L13;
        goto L12
    }

    private int fill(RecyclerView.s r10, RecyclerView.x r11, LayoutState r12) {
        if (LayoutState.access$2000(r12) != Integer.MIN_VALUE) goto L5;
    L8:
        int r0 = LayoutState.access$1200(r12);
        int r2 = LayoutState.access$1200(r12);
        int r3 = 0;
        boolean r4 = isMainAxisDirectionHorizontal();
    L9:
        if (r2 > 0) goto L13;
        if (LayoutState.access$1100(this.mLayoutState) == true) goto L13;
    L21:
        LayoutState.access$1202(r12, LayoutState.access$1200(r12) - r3);
        if (LayoutState.access$2000(r12) == Integer.MIN_VALUE) goto L28;
        LayoutState.access$2002(r12, LayoutState.access$2000(r12) + r3);
        if (LayoutState.access$1200(r12) >= 0) goto L26;
        LayoutState.access$2002(r12, LayoutState.access$2000(r12) + LayoutState.access$1200(r12));
    L26:
        recycleByLayoutState(r10, r12);
    L28:
        return r0 - LayoutState.access$1200(r12);
    L13:
        if (LayoutState.access$2100(r12, r11, this.mFlexLines) == false) goto L21;
        FlexLine r5 = this.mFlexLines.get(LayoutState.access$1500(r12));
        LayoutState.access$2202(r12, r5.mFirstIndex);
        r3 = r3 + layoutFlexLine(r5, r12);
        if (r4 == false) goto L17;
    L19:
        int r6 = LayoutState.access$1000(r12) + (r5.getCrossSize() * LayoutState.access$2300(r12));
    L20:
        LayoutState.access$1002(r12, r6);
        r2 = r2 - r5.getCrossSize();
        goto L9
    L17:
        if (this.mIsRtl == false) goto L19;
        r6 = LayoutState.access$1000(r12) - (r5.getCrossSize() * LayoutState.access$2300(r12));
        goto L20
    L5:
        if (LayoutState.access$1200(r12) >= 0) goto L7;
        LayoutState.access$2002(r12, LayoutState.access$2000(r12) + LayoutState.access$1200(r12));
    L7:
        recycleByLayoutState(r10, r12);
        goto L8
    }

    private View findFirstReferenceChild(int r4) {
        View r5 = findReferenceChild(0, getChildCount(), r4);
        if (r5 != null) goto L5;
        return null;
    L5:
        int r1 = getPosition(r5);
        int r2 = this.mFlexboxHelper.mIndexToFlexLine[r1];
        if (r2 != (-1)) goto L9;
        return null;
    L9:
        return findFirstReferenceViewInLine(r5, this.mFlexLines.get(r2));
    }

    private View findFirstReferenceViewInLine(View r6, FlexLine r7) {
        boolean r0 = isMainAxisDirectionHorizontal();
        int r8 = r7.mItemCount;
        int r1 = 1;
    L3:
        if (r1 >= r8) goto L19;
        View r2 = getChildAt(r1);
        if (r2 == null) goto L18;
        if (r2.getVisibility() == 8) goto L18;
        if (this.mIsRtl == false) goto L16;
        if (r0 == true) goto L16;
        if (this.mOrientationHelper.d(r6) >= this.mOrientationHelper.d(r2)) goto L18;
    L17:
        r6 = r2;
    L16:
        if (this.mOrientationHelper.g(r6) > this.mOrientationHelper.g(r2)) goto L17;
    L18:
        r1 = r1 + 1;
        goto L3
    L19:
        return r6;
    }

    private View findLastReferenceChild(int r3) {
        View r4 = findReferenceChild(getChildCount() - 1, -1, r3);
        if (r4 != null) goto L7;
        return null;
    L7:
        return findLastReferenceViewInLine(r4, this.mFlexLines.get(this.mFlexboxHelper.mIndexToFlexLine[getPosition(r4)]));
    }

    private View findLastReferenceViewInLine(View r6, FlexLine r7) {
        boolean r0 = isMainAxisDirectionHorizontal();
        int r1 = getChildCount() - 2;
        int r2 = (getChildCount() - r7.mItemCount) - 1;
    L3:
        if (r1 <= r2) goto L19;
        View r8 = getChildAt(r1);
        if (r8 == null) goto L18;
        if (r8.getVisibility() == 8) goto L18;
        if (this.mIsRtl == false) goto L16;
        if (r0 == true) goto L16;
        if (this.mOrientationHelper.g(r6) <= this.mOrientationHelper.g(r8)) goto L18;
    L17:
        r6 = r8;
    L16:
        if (this.mOrientationHelper.d(r6) < this.mOrientationHelper.d(r8)) goto L17;
    L18:
        r1 = r1 - 1;
        goto L3
    L19:
        return r6;
    }

    private View findOneVisibleChild(int r4, int r5, boolean r6) {
        if (r5 <= r4) goto L4;
        int r0 = 1;
    L5:
        if (r4 == r5) goto L10;
        View r1 = getChildAt(r4);
        if (isViewVisible(r1, r6) == true) goto L8;
        r4 = r4 + r0;
        goto L5
    L8:
        return r1;
    L10:
        return null;
    L4:
        r0 = -1;
        goto L5
    }

    private View findReferenceChild(int r8, int r9, int r10) {
        ensureOrientationHelper();
        ensureLayoutState();
        int r0 = this.mOrientationHelper.n();
        int r1 = this.mOrientationHelper.i();
        if (r9 <= r8) goto L5;
        int r2 = 1;
    L6:
        View r3 = null;
        View r4 = null;
    L7:
        if (r8 == r9) goto L24;
        View r5 = getChildAt(r8);
        int r6 = getPosition(r5);
        if (r6 < 0) goto L23;
        if (r6 >= r10) goto L23;
        if (((RecyclerView.LayoutParams) r5.getLayoutParams()).isItemRemoved() == false) goto L16;
        if (r4 != null) goto L23;
        r4 = r5;
        goto L23
    L16:
        if (this.mOrientationHelper.g(r5) >= r0) goto L18;
    L21:
        if (r3 != null) goto L23;
        r3 = r5;
        goto L23
    L18:
        if (this.mOrientationHelper.d(r5) > r1) goto L21;
        return r5;
    L23:
        r8 = r8 + r2;
        goto L7
    L24:
        if (r3 == null) goto L27;
        return r3;
    L27:
        return r4;
    L5:
        r2 = -1;
        goto L6
    }

    private int fixLayoutEndGap(int r3, RecyclerView.s r4, RecyclerView.x r5, boolean r6) {
        if (isMainAxisDirectionHorizontal() == false) goto L5;
    L7:
        boolean r0 = false;
    L8:
        if (r0 == false) goto L13;
        int r1 = r3 - this.mOrientationHelper.n();
        if (r1 <= 0) goto L12;
        int r7 = handleScrollingCrossAxis(r1, r4, r5);
    L16:
        int r8 = r3 + r7;
        if (r6 == false) goto L22;
        int r9 = this.mOrientationHelper.i() - r8;
        if (r9 <= 0) goto L22;
        this.mOrientationHelper.s(r9);
        return r9 + r7;
    L22:
        return r7;
    L12:
        return 0;
    L13:
        int r2 = this.mOrientationHelper.i() - r3;
        if (r2 <= 0) goto L23;
        r7 = -handleScrollingCrossAxis(-r2, r4, r5);
        goto L16
    L23:
        return 0;
    L5:
        if (this.mIsRtl == false) goto L7;
        r0 = true;
        goto L8
    }

    private int fixLayoutStartGap(int r3, RecyclerView.s r4, RecyclerView.x r5, boolean r6) {
        if (isMainAxisDirectionHorizontal() == false) goto L5;
    L10:
        int r0 = r3 - this.mOrientationHelper.n();
        if (r0 <= 0) goto L19;
        int r7 = -handleScrollingCrossAxis(r0, r4, r5);
    L13:
        int r8 = r3 + r7;
        if (r6 == false) goto L20;
        int r9 = r8 - this.mOrientationHelper.n();
        if (r9 <= 0) goto L21;
        this.mOrientationHelper.s(-r9);
        return r7 - r9;
    L21:
        return r7;
    L20:
        return r7;
    L19:
        return 0;
    L5:
        if (this.mIsRtl == false) goto L10;
        int r1 = this.mOrientationHelper.i() - r3;
        if (r1 <= 0) goto L9;
        r7 = handleScrollingCrossAxis(-r1, r4, r5);
        goto L13
    L9:
        return 0;
    }

    private int getChildBottom(View r2) {
        RecyclerView.LayoutParams r0 = (RecyclerView.LayoutParams) r2.getLayoutParams();
        return getDecoratedBottom(r2) + ((ViewGroup.MarginLayoutParams) r0).bottomMargin;
    }

    private View getChildClosestToStart() {
        return getChildAt(0);
    }

    private int getChildLeft(View r2) {
        RecyclerView.LayoutParams r0 = (RecyclerView.LayoutParams) r2.getLayoutParams();
        return getDecoratedLeft(r2) - ((ViewGroup.MarginLayoutParams) r0).leftMargin;
    }

    private int getChildRight(View r2) {
        RecyclerView.LayoutParams r0 = (RecyclerView.LayoutParams) r2.getLayoutParams();
        return getDecoratedRight(r2) + ((ViewGroup.MarginLayoutParams) r0).rightMargin;
    }

    private int getChildTop(View r2) {
        RecyclerView.LayoutParams r0 = (RecyclerView.LayoutParams) r2.getLayoutParams();
        return getDecoratedTop(r2) - ((ViewGroup.MarginLayoutParams) r0).topMargin;
    }

    private int handleScrollingCrossAxis(int r7, RecyclerView.s r8, RecyclerView.x r9) {
        if (getChildCount() == 0) goto L28;
        if (r7 == 0) goto L28;
        ensureOrientationHelper();
        int r2 = 1;
        LayoutState.access$502(this.mLayoutState, true);
        if (isMainAxisDirectionHorizontal() == false) goto L9;
    L11:
        boolean r0 = false;
    L13:
        if (r0 == false) goto L17;
        if (r7 < 0) goto L18;
    L16:
        r2 = -1;
    L18:
        int r3 = Math.abs(r7);
        updateLayoutState(r2, r3);
        int r4 = LayoutState.access$2000(this.mLayoutState) + fill(r8, r9, this.mLayoutState);
        if (r4 >= 0) goto L21;
        return 0;
    L21:
        if (r0 == false) goto L24;
        if (r3 <= r4) goto L26;
        r7 = (-r2) * r4;
    L26:
        this.mOrientationHelper.s(-r7);
        LayoutState.access$2702(this.mLayoutState, r7);
        return r7;
    L24:
        if (r3 <= r4) goto L26;
        r7 = r2 * r4;
        goto L26
    L17:
        if (r7 <= 0) goto L16;
    L9:
        if (this.mIsRtl == false) goto L11;
        r0 = true;
    L28:
        return 0;
    }

    private int handleScrollingMainAxis(int r6) {
        boolean r1 = false;
        if (getChildCount() == 0) goto L29;
        if (r6 == 0) goto L29;
        ensureOrientationHelper();
        boolean r0 = isMainAxisDirectionHorizontal();
        View r2 = this.mParent;
        if (r0 == false) goto L9;
        int r3 = r2.getWidth();
    L10:
        if (r0 == false) goto L12;
        int r4 = getWidth();
    L14:
        if (getLayoutDirection() != 1) goto L16;
        r1 = true;
    L16:
        if (r1 == false) goto L24;
        int r5 = Math.abs(r6);
        if (r6 >= 0) goto L21;
        int r7 = Math.min((r4 + AnchorInfo.access$2400(this.mAnchorInfo)) - r3, r5);
    L30:
        return -r7;
    L21:
        if ((AnchorInfo.access$2400(this.mAnchorInfo) + r6) <= 0) goto L28;
    L22:
        r7 = AnchorInfo.access$2400(this.mAnchorInfo);
        goto L30
    L28:
        return r6;
    L24:
        if (r6 <= 0) goto L27;
        return Math.min((r4 - AnchorInfo.access$2400(this.mAnchorInfo)) - r3, r6);
    L27:
        if ((AnchorInfo.access$2400(this.mAnchorInfo) + r6) < 0) goto L22;
        return r6;
    L12:
        r4 = getHeight();
        goto L14
    L9:
        r3 = r2.getHeight();
    L29:
        return 0;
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

    private boolean isViewVisible(View r11, boolean r12) {
        int r0 = getPaddingLeft();
        int r1 = getPaddingTop();
        int r2 = getWidth() - getPaddingRight();
        int r3 = getHeight() - getPaddingBottom();
        int r4 = getChildLeft(r11);
        int r5 = getChildTop(r11);
        int r6 = getChildRight(r11);
        int r13 = getChildBottom(r11);
        if (r0 > r4) goto L6;
        if (r2 < r6) goto L6;
        boolean r9 = true;
    L7:
        if (r4 >= r2) goto L11;
        if (r6 >= r0) goto L11;
        boolean r7 = false;
    L12:
        if (r1 > r5) goto L15;
        if (r3 < r13) goto L15;
        boolean r8 = true;
    L16:
        if (r5 >= r3) goto L20;
        if (r13 >= r1) goto L20;
        boolean r14 = false;
    L21:
        if (r12 == false) goto L27;
        if (r9 == false) goto L25;
        if (r8 == false) goto L25;
        return true;
    L25:
        return false;
    L27:
        if (r7 == false) goto L30;
        if (r14 == false) goto L30;
        return true;
    L30:
        return false;
    L20:
        r14 = true;
    L15:
        r8 = false;
    L11:
        r7 = true;
    L6:
        r9 = false;
        goto L7
    }

    private int layoutFlexLine(FlexLine r2, LayoutState r3) {
        if (isMainAxisDirectionHorizontal() == false) goto L7;
        return layoutFlexLineMainAxisHorizontal(r2, r3);
    L7:
        return layoutFlexLineMainAxisVertical(r2, r3);
    }

    private int layoutFlexLineMainAxisHorizontal(FlexLine r22, LayoutState r23) {
        int r1 = getPaddingLeft();
        int r2 = getPaddingRight();
        int r3 = getWidth();
        int r4 = LayoutState.access$1000(r23);
        if (LayoutState.access$2300(r23) != (-1)) goto L5;
        r4 = r4 - r22.mCrossSize;
    L5:
        int r9 = r4;
        int r10 = LayoutState.access$2200(r23);
        int r5 = this.mJustifyContent;
        int r11 = 1;
        if (r5 == 0) goto L35;
        if (r5 != 1) goto L9;
        int r6 = r22.mMainSize;
        float r7 = (r3 - r6) + r2;
        float r8 = 0.0f;
        float r12 = r6 - r1;
        float r13 = r7;
    L37:
        float r14 = r13 - AnchorInfo.access$2400(this.mAnchorInfo);
        float r15 = r12 - AnchorInfo.access$2400(this.mAnchorInfo);
        float r16 = Math.max(r8, 0.0f);
        int r17 = 0;
        int r18 = r22.getItemCount();
        int r19 = r10;
    L39:
        if (r19 >= (r10 + r18)) goto L56;
        View r110 = getFlexItemAt(r19);
        if (r110 == null) goto L55;
        if (LayoutState.access$2300(r23) != r11) goto L46;
        calculateItemDecorationsForChild(r110, TEMP_RECT);
        addView(r110);
    L47:
        int r111 = r17;
        FlexboxHelper r20 = this.mFlexboxHelper;
        long r21 = r20.mMeasureSpecCache[r19];
        int r24 = r20.extractLowerInt(r21);
        int r25 = this.mFlexboxHelper.extractHigherInt(r21);
        LayoutParams r26 = (LayoutParams) r110.getLayoutParams();
        if (shouldMeasureChild(r110, r24, r25, r26) == false) goto L50;
        r110.measure(r24, r25);
    L50:
        float r112 = r14 + (((ViewGroup.MarginLayoutParams) r26).leftMargin + getLeftDecorationWidth(r110));
        float r113 = r15 - (((ViewGroup.MarginLayoutParams) r26).rightMargin + getRightDecorationWidth(r110));
        int r27 = r9 + getTopDecorationHeight(r110);
        if (this.mIsRtl == false) goto L53;
        FlexboxHelper r28 = this.mFlexboxHelper;
        int r29 = Math.round(r113) - r110.getMeasuredWidth();
        int r30 = Math.round(r113);
        int r31 = r27 + r110.getMeasuredHeight();
    L54:
        r28.layoutSingleChildHorizontal(r110, r22, r29, r27, r30, r31);
        float r114 = r112 + (((r110.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) r26).rightMargin) + getRightDecorationWidth(r110)) + r16);
        r17 = r111;
        r14 = r114;
        r15 = r113 - (((r110.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) r26).leftMargin) + getLeftDecorationWidth(r110)) + r16);
        goto L55
    L53:
        r28 = this.mFlexboxHelper;
        r29 = Math.round(r112);
        r30 = Math.round(r112) + r110.getMeasuredWidth();
        r31 = r27 + r110.getMeasuredHeight();
        goto L54
    L46:
        calculateItemDecorationsForChild(r110, TEMP_RECT);
        addView(r110, r17);
        r17 = r17 + 1;
    L55:
        r19 = r19 + 1;
        r11 = 1;
        goto L39
    L56:
        LayoutState.access$1502(r23, LayoutState.access$1500(r23) + LayoutState.access$2300(this.mLayoutState));
        return r22.getCrossSize();
    L9:
        if (r5 != 2) goto L11;
        int r32 = r22.mMainSize;
        r13 = r1 + ((r3 - r32) / 2.0f);
        r12 = (r3 - r2) - ((r3 - r32) / 2.0f);
    L36:
        r8 = 0.0f;
        goto L37
    L11:
        if (r5 != 3) goto L13;
        r13 = r1;
        int r33 = r22.mItemCount;
        if (r33 == 1) goto L31;
        float r34 = r33 - 1;
    L32:
        r8 = (r3 - r22.mMainSize) / r34;
        r12 = r3 - r2;
        goto L37
    L31:
        r34 = 1.0f;
        goto L32
    L13:
        if (r5 != 4) goto L15;
        int r35 = r22.mItemCount;
        if (r35 == 0) goto L26;
        r8 = (r3 - r22.mMainSize) / r35;
    L27:
        float r36 = r8 / 2.0f;
        r13 = r1 + r36;
        r12 = (r3 - r2) - r36;
        goto L37
    L26:
        r8 = 0.0f;
        goto L27
    L15:
        if (r5 != 5) goto L22;
        int r37 = r22.mItemCount;
        if (r37 == 0) goto L19;
        r8 = (r3 - r22.mMainSize) / (r37 + 1);
    L20:
        r13 = r1 + r8;
        r12 = (r3 - r2) - r8;
        goto L37
    L19:
        r8 = 0.0f;
        goto L20
    L22:
        throw new IllegalStateException("Invalid justifyContent is set: " + this.mJustifyContent);
    L35:
        r13 = r1;
        r12 = r3 - r2;
        goto L36
    }

    private int layoutFlexLineMainAxisVertical(FlexLine r26, LayoutState r27) {
        int r1 = getPaddingTop();
        int r2 = getPaddingBottom();
        int r3 = getHeight();
        int r4 = LayoutState.access$1000(r27);
        int r5 = LayoutState.access$1000(r27);
        if (LayoutState.access$2300(r27) != (-1)) goto L5;
        int r6 = r26.mCrossSize;
        r4 = r4 - r6;
        r5 = r5 + r6;
    L5:
        int r10 = r4;
        int r11 = r5;
        int r12 = LayoutState.access$2200(r27);
        int r7 = this.mJustifyContent;
        if (r7 == 0) goto L35;
        if (r7 != 1) goto L9;
        int r8 = r26.mMainSize;
        float r9 = (r3 - r8) + r2;
        float r13 = 0.0f;
        float r14 = r8 - r1;
        float r15 = r9;
    L37:
        float r16 = r15 - AnchorInfo.access$2400(this.mAnchorInfo);
        float r17 = r14 - AnchorInfo.access$2400(this.mAnchorInfo);
        float r18 = Math.max(r13, 0.0f);
        int r19 = 0;
        int r110 = r26.getItemCount();
        int r20 = r12;
    L39:
        if (r20 >= (r12 + r110)) goto L63;
        View r21 = getFlexItemAt(r20);
        if (r21 != null) goto L43;
        r20 = r20;
        float r111 = r18;
    L62:
        r20 = r20 + 1;
        r18 = r111;
        goto L39
    L43:
        FlexboxHelper r22 = this.mFlexboxHelper;
        r111 = r18;
        long r112 = r22.mMeasureSpecCache[r20];
        int r23 = r22.extractLowerInt(r112);
        int r24 = this.mFlexboxHelper.extractHigherInt(r112);
        LayoutParams r113 = (LayoutParams) r21.getLayoutParams();
        if (shouldMeasureChild(r21, r23, r24, r113) == false) goto L46;
        r21.measure(r23, r24);
    L46:
        float r114 = r16 + (((ViewGroup.MarginLayoutParams) r113).topMargin + getTopDecorationHeight(r21));
        float r115 = r17 - (((ViewGroup.MarginLayoutParams) r113).rightMargin + getBottomDecorationHeight(r21));
        if (LayoutState.access$2300(r27) != 1) goto L49;
        calculateItemDecorationsForChild(r21, TEMP_RECT);
        addView(r21);
    L50:
        int r116 = r19;
        int r25 = r10 + getLeftDecorationWidth(r21);
        int r117 = r11 - getRightDecorationWidth(r21);
        boolean r28 = this.mIsRtl;
        if (r28 == true) goto L53;
        View r29 = r21;
        if (this.mFromBottomToTop == false) goto L59;
        FlexboxHelper r30 = this.mFlexboxHelper;
        int r31 = Math.round(r115) - r29.getMeasuredHeight();
        int r32 = r25 + r29.getMeasuredWidth();
        int r33 = Math.round(r115);
    L60:
        View r34 = r29;
    L61:
        r30.layoutSingleChildVertical(r34, r26, r28, r25, r31, r32, r33);
        View r35 = r29;
        float r118 = r114 + (((r29.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) r113).topMargin) + getBottomDecorationHeight(r35)) + r111);
        r16 = r118;
        r19 = r116;
        r17 = r115 - (((r35.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) r113).bottomMargin) + getTopDecorationHeight(r35)) + r111);
        goto L62
    L59:
        r30 = this.mFlexboxHelper;
        r31 = Math.round(r114);
        r32 = r25 + r29.getMeasuredWidth();
        r33 = Math.round(r114) + r29.getMeasuredHeight();
        goto L60
    L53:
        if (this.mFromBottomToTop == false) goto L55;
        r30 = this.mFlexboxHelper;
        r25 = r117 - r21.getMeasuredWidth();
        r34 = r21;
        r31 = Math.round(r115) - r21.getMeasuredHeight();
        r29 = r21;
        r32 = r117;
        r33 = Math.round(r115);
        goto L61
    L55:
        r29 = r21;
        r30 = this.mFlexboxHelper;
        r25 = r117 - r29.getMeasuredWidth();
        r31 = Math.round(r114);
        r33 = Math.round(r114) + r29.getMeasuredHeight();
        r34 = r29;
        r32 = r117;
        goto L61
    L49:
        calculateItemDecorationsForChild(r21, TEMP_RECT);
        addView(r21, r19);
        r19 = r19 + 1;
        goto L50
    L63:
        LayoutState.access$1502(r27, LayoutState.access$1500(r27) + LayoutState.access$2300(this.mLayoutState));
        return r26.getCrossSize();
    L9:
        if (r7 != 2) goto L11;
        int r36 = r26.mMainSize;
        r15 = r1 + ((r3 - r36) / 2.0f);
        r14 = (r3 - r2) - ((r3 - r36) / 2.0f);
    L36:
        r13 = 0.0f;
        goto L37
    L11:
        if (r7 != 3) goto L13;
        r15 = r1;
        int r37 = r26.mItemCount;
        if (r37 == 1) goto L31;
        float r38 = r37 - 1;
    L32:
        r13 = (r3 - r26.mMainSize) / r38;
        r14 = r3 - r2;
        goto L37
    L31:
        r38 = 1.0f;
        goto L32
    L13:
        if (r7 != 4) goto L15;
        int r39 = r26.mItemCount;
        if (r39 == 0) goto L26;
        r13 = (r3 - r26.mMainSize) / r39;
    L27:
        float r40 = r13 / 2.0f;
        r15 = r1 + r40;
        r14 = (r3 - r2) - r40;
        goto L37
    L26:
        r13 = 0.0f;
        goto L27
    L15:
        if (r7 != 5) goto L22;
        int r41 = r26.mItemCount;
        if (r41 == 0) goto L19;
        r13 = (r3 - r26.mMainSize) / (r41 + 1);
    L20:
        r15 = r1 + r13;
        r14 = (r3 - r2) - r13;
        goto L37
    L19:
        r13 = 0.0f;
        goto L20
    L22:
        throw new IllegalStateException("Invalid justifyContent is set: " + this.mJustifyContent);
    L35:
        r15 = r1;
        r14 = r3 - r2;
        goto L36
    }

    private void recycleByLayoutState(RecyclerView.s r3, LayoutState r4) {
        if (LayoutState.access$500(r4) == true) goto L6;
        return;
    L6:
        if (LayoutState.access$2300(r4) != (-1)) goto L8;
        recycleFlexLinesFromEnd(r3, r4);
        return;
    L8:
        recycleFlexLinesFromStart(r3, r4);
    }

    private void recycleChildren(RecyclerView.s r1, int r2, int r3) {
    L2:
        if (r3 < r2) goto L4;
        removeAndRecycleViewAt(r3, r1);
        r3 = r3 - 1;
        goto L2
    }

    private void recycleFlexLinesFromEnd(RecyclerView.s r8, LayoutState r9) {
        if (LayoutState.access$2000(r9) >= 0) goto L5;
        return;
    L5:
        this.mOrientationHelper.h();
        LayoutState.access$2000(r9);
        int r0 = getChildCount();
        if (r0 != 0) goto L8;
        return;
    L8:
        int r1 = r0 - 1;
        int r2 = this.mFlexboxHelper.mIndexToFlexLine[getPosition(getChildAt(r1))];
        if (r2 != (-1)) goto L11;
        return;
    L11:
        FlexLine r3 = this.mFlexLines.get(r2);
        int r4 = r1;
    L12:
        if (r4 < 0) goto L21;
        View r5 = getChildAt(r4);
        if (canViewBeRecycledFromEnd(r5, LayoutState.access$2000(r9)) == false) goto L21;
        if (r3.mFirstIndex != getPosition(r5)) goto L20;
        if (r2 <= 0) goto L18;
        r2 = r2 + LayoutState.access$2300(r9);
        r3 = this.mFlexLines.get(r2);
        r0 = r4;
        goto L20
    L18:
        r0 = r4;
    L20:
        r4 = r4 - 1;
    L21:
        recycleChildren(r8, r0, r1);
    }

    private void recycleFlexLinesFromStart(RecyclerView.s r9, LayoutState r10) {
        if (LayoutState.access$2000(r10) >= 0) goto L5;
        return;
    L5:
        int r0 = getChildCount();
        if (r0 != 0) goto L8;
        return;
    L8:
        int r2 = this.mFlexboxHelper.mIndexToFlexLine[getPosition(getChildAt(0))];
        int r3 = -1;
        if (r2 != (-1)) goto L11;
        return;
    L11:
        FlexLine r4 = this.mFlexLines.get(r2);
        int r5 = 0;
    L12:
        if (r5 >= r0) goto L22;
        View r6 = getChildAt(r5);
        if (canViewBeRecycledFromStart(r6, LayoutState.access$2000(r10)) == false) goto L22;
        if (r4.mLastIndex != getPosition(r6)) goto L21;
        if (r2 >= (this.mFlexLines.size() - 1)) goto L19;
        r2 = r2 + LayoutState.access$2300(r10);
        r4 = this.mFlexLines.get(r2);
        r3 = r5;
        goto L21
    L19:
        r3 = r5;
    L21:
        r5 = r5 + 1;
    L22:
        recycleChildren(r9, 0, r3);
    }

    private void resolveInfiniteAmount() {
        if (isMainAxisDirectionHorizontal() == false) goto L5;
        int r0 = getHeightMode();
    L6:
        LayoutState r1 = this.mLayoutState;
        if (r0 != 0) goto L9;
    L12:
        boolean r2 = true;
    L13:
        LayoutState.access$1102(r1, r2);
        return;
    L9:
        if (r0 == Integer.MIN_VALUE) goto L12;
        r2 = false;
        goto L13
    L5:
        r0 = getWidthMode();
        goto L6
    }

    private void resolveLayoutDirection() {
        int r0 = getLayoutDirection();
        int r1 = this.mFlexDirection;
        boolean r3 = false;
        if (r1 == 0) goto L28;
        if (r1 == 1) goto L22;
        if (r1 != 2) goto L7;
        if (r0 != 1) goto L18;
        boolean r2 = true;
    L19:
        this.mIsRtl = r2;
        if (this.mFlexWrap == 2) goto L21;
    L9:
        this.mFromBottomToTop = r3;
        return;
    L21:
        this.mIsRtl = !r2;
        goto L9
    L18:
        r2 = false;
        goto L19
    L7:
        if (r1 == 3) goto L10;
        this.mIsRtl = false;
        goto L9
    L10:
        if (r0 != 1) goto L12;
        r3 = true;
    L12:
        this.mIsRtl = r3;
        if (this.mFlexWrap != 2) goto L15;
        this.mIsRtl = !r3;
    L15:
        this.mFromBottomToTop = true;
        return;
    L22:
        if (r0 == 1) goto L24;
        boolean r4 = true;
    L25:
        this.mIsRtl = r4;
        if (this.mFlexWrap != 2) goto L9;
    L27:
        r3 = true;
        goto L9
    L24:
        r4 = false;
        goto L25
    L28:
        if (r0 != 1) goto L30;
        boolean r5 = true;
    L31:
        this.mIsRtl = r5;
        if (this.mFlexWrap != 2) goto L9;
    L30:
        r5 = false;
        goto L31
    }

    private boolean shouldMeasureChild(View r3, int r4, int r5, RecyclerView.LayoutParams r6) {
        if (r3.isLayoutRequested() == false) goto L5;
    L12:
        return true;
    L5:
        if (isMeasurementCacheEnabled() == false) goto L12;
        if (isMeasurementUpToDate(r3.getWidth(), r4, ((ViewGroup.MarginLayoutParams) r6).width) == false) goto L12;
        if (isMeasurementUpToDate(r3.getHeight(), r5, ((ViewGroup.MarginLayoutParams) r6).height) == false) goto L12;
        return false;
    }

    private boolean updateAnchorFromChildren(RecyclerView.x r5, AnchorInfo r6) {
        boolean r1 = false;
        if (getChildCount() != 0) goto L6;
        return false;
    L6:
        if (AnchorInfo.access$900(r6) == false) goto L8;
        View r0 = findLastReferenceChild(r5.c());
    L9:
        if (r0 == null) goto L26;
        AnchorInfo.access$1900(r6, r0);
        if (r5.f() == false) goto L13;
    L25:
        return true;
    L13:
        if (supportsPredictiveItemAnimations() == false) goto L25;
        if (this.mOrientationHelper.g(r0) < this.mOrientationHelper.i()) goto L17;
    L18:
        r1 = true;
    L19:
        if (r1 == false) goto L25;
        if (AnchorInfo.access$900(r6) == false) goto L23;
        int r7 = this.mOrientationHelper.i();
    L24:
        AnchorInfo.access$1702(r6, r7);
        goto L25
    L23:
        r7 = this.mOrientationHelper.n();
        goto L24
    L17:
        if (this.mOrientationHelper.d(r0) >= this.mOrientationHelper.n()) goto L19;
    L26:
        return false;
    L8:
        r0 = findFirstReferenceChild(r5.c());
        goto L9
    }

    private boolean updateAnchorFromPendingState(RecyclerView.x r6, AnchorInfo r7, SavedState r8) {
        boolean r1 = false;
        if (r6.f() == true) goto L56;
        int r0 = this.mPendingScrollPosition;
        if (r0 == (-1)) goto L56;
        if (r0 >= 0) goto L10;
    L55:
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        goto L56
    L10:
        if (r0 >= r6.c()) goto L55;
        AnchorInfo.access$1302(r7, this.mPendingScrollPosition);
        AnchorInfo.access$1402(r7, this.mFlexboxHelper.mIndexToFlexLine[AnchorInfo.access$1300(r7)]);
        SavedState r2 = this.mPendingSavedState;
        if (r2 == null) goto L19;
        if (SavedState.access$600(r2, r6.c()) == false) goto L19;
        AnchorInfo.access$1702(r7, this.mOrientationHelper.n() + SavedState.access$300(r8));
        AnchorInfo.access$1802(r7, true);
        AnchorInfo.access$1402(r7, -1);
        return true;
    L19:
        if (this.mPendingScrollPositionOffset != Integer.MIN_VALUE) goto L48;
        View r9 = findViewByPosition(this.mPendingScrollPosition);
        if (r9 == null) goto L40;
        if (this.mOrientationHelper.e(r9) <= this.mOrientationHelper.o()) goto L27;
        AnchorInfo.access$1600(r7);
        return true;
    L27:
        if ((this.mOrientationHelper.g(r9) - this.mOrientationHelper.n()) >= 0) goto L31;
        AnchorInfo.access$1702(r7, this.mOrientationHelper.n());
        AnchorInfo.access$902(r7, false);
        return true;
    L31:
        if ((this.mOrientationHelper.i() - this.mOrientationHelper.d(r9)) >= 0) goto L35;
        AnchorInfo.access$1702(r7, this.mOrientationHelper.i());
        AnchorInfo.access$902(r7, true);
        return true;
    L35:
        if (AnchorInfo.access$900(r7) == false) goto L37;
        int r10 = this.mOrientationHelper.d(r9) + this.mOrientationHelper.p();
    L38:
        AnchorInfo.access$1702(r7, r10);
    L46:
        return true;
    L37:
        r10 = this.mOrientationHelper.g(r9);
        goto L38
    L40:
        if (getChildCount() <= 0) goto L45;
        int r11 = getPosition(getChildAt(0));
        if (this.mPendingScrollPosition >= r11) goto L44;
        r1 = true;
    L44:
        AnchorInfo.access$902(r7, r1);
    L45:
        AnchorInfo.access$1600(r7);
        goto L46
    L48:
        if (isMainAxisDirectionHorizontal() == false) goto L50;
    L52:
        int r12 = this.mOrientationHelper.n() + this.mPendingScrollPositionOffset;
    L53:
        AnchorInfo.access$1702(r7, r12);
        return true;
    L50:
        if (this.mIsRtl == false) goto L52;
        r12 = this.mPendingScrollPositionOffset - this.mOrientationHelper.j();
    L56:
        return false;
    }

    private void updateAnchorInfoForLayout(RecyclerView.x r2, AnchorInfo r3) {
        if (updateAnchorFromPendingState(r2, r3, this.mPendingSavedState) == false) goto L6;
        return;
    L6:
        if (updateAnchorFromChildren(r2, r3) == false) goto L8;
        return;
    L8:
        AnchorInfo.access$1600(r3);
        AnchorInfo.access$1302(r3, 0);
        AnchorInfo.access$1402(r3, 0);
    }

    private void updateDirtyPosition(int r5) {
        int r0 = findFirstVisibleItemPosition();
        int r1 = findLastVisibleItemPosition();
        if (r5 < r1) goto L5;
        return;
    L5:
        int r2 = getChildCount();
        this.mFlexboxHelper.ensureMeasureSpecCache(r2);
        this.mFlexboxHelper.ensureMeasuredSizeCache(r2);
        this.mFlexboxHelper.ensureIndexToFlexLine(r2);
        if (r5 < this.mFlexboxHelper.mIndexToFlexLine.length) goto L8;
        return;
    L8:
        this.mDirtyPosition = r5;
        View r3 = getChildClosestToStart();
        if (r3 != null) goto L11;
        return;
    L11:
        if (r0 > r5) goto L14;
        if (r5 > r1) goto L14;
        return;
    L14:
        this.mPendingScrollPosition = getPosition(r3);
        if (isMainAxisDirectionHorizontal() == false) goto L17;
    L19:
        int r6 = this.mOrientationHelper.g(r3) - this.mOrientationHelper.n();
    L20:
        this.mPendingScrollPositionOffset = r6;
        return;
    L17:
        if (this.mIsRtl == false) goto L19;
        r6 = this.mOrientationHelper.d(r3) + this.mOrientationHelper.j();
        goto L20
    }

    private void updateFlexLines(int r12) {
        int r0 = View.MeasureSpec.makeMeasureSpec(getWidth(), getWidthMode());
        int r1 = View.MeasureSpec.makeMeasureSpec(getHeight(), getHeightMode());
        int r2 = getWidth();
        int r3 = getHeight();
        boolean r5 = true;
        if (isMainAxisDirectionHorizontal() == false) goto L12;
        int r4 = this.mLastWidth;
        if (r4 == Integer.MIN_VALUE) goto L8;
        if (r4 == r2) goto L8;
    L10:
        if (LayoutState.access$1100(this.mLayoutState) == false) goto L20;
        int r6 = this.mContext.getResources().getDisplayMetrics().heightPixels;
    L21:
        int r7 = r6;
        this.mLastWidth = r2;
        this.mLastHeight = r3;
        int r8 = this.mDirtyPosition;
        if (r8 == (-1)) goto L24;
    L34:
        if (r8 == (-1)) goto L36;
        int r9 = Math.min(r8, AnchorInfo.access$1300(this.mAnchorInfo));
    L37:
        int r10 = r9;
        this.mFlexLinesResult.reset();
        if (isMainAxisDirectionHorizontal() == false) goto L44;
        if (this.mFlexLines.size() <= 0) goto L42;
        this.mFlexboxHelper.clearFlexLines(this.mFlexLines, r10);
        FlexboxHelper r11 = this.mFlexboxHelper;
        FlexboxHelper.FlexLinesResult r13 = this.mFlexLinesResult;
        int r14 = AnchorInfo.access$1300(this.mAnchorInfo);
        List<FlexLine> r15 = this.mFlexLines;
        int r16 = r0;
        int r17 = r1;
    L46:
        r11.calculateFlexLines(r13, r16, r17, r7, r10, r14, r15);
    L48:
        this.mFlexLines = this.mFlexLinesResult.mFlexLines;
        this.mFlexboxHelper.determineMainSize(r0, r1, r10);
        this.mFlexboxHelper.stretchViews(r10);
        return;
    L42:
        this.mFlexboxHelper.ensureIndexToFlexLine(r12);
        this.mFlexboxHelper.calculateHorizontalFlexLines(this.mFlexLinesResult, r0, r1, r7, 0, this.mFlexLines);
        goto L48
    L44:
        if (this.mFlexLines.size() <= 0) goto L47;
        this.mFlexboxHelper.clearFlexLines(this.mFlexLines, r10);
        r11 = this.mFlexboxHelper;
        r13 = this.mFlexLinesResult;
        r14 = AnchorInfo.access$1300(this.mAnchorInfo);
        r15 = this.mFlexLines;
        r16 = r1;
        r17 = r0;
        goto L46
    L47:
        this.mFlexboxHelper.ensureIndexToFlexLine(r12);
        this.mFlexboxHelper.calculateVerticalFlexLines(this.mFlexLinesResult, r0, r1, r7, 0, this.mFlexLines);
        goto L48
    L36:
        r9 = AnchorInfo.access$1300(this.mAnchorInfo);
        goto L37
    L24:
        if (this.mPendingScrollPosition != (-1)) goto L27;
        if (r5 == false) goto L34;
    L27:
        if (AnchorInfo.access$900(this.mAnchorInfo) == false) goto L29;
        return;
    L29:
        this.mFlexLines.clear();
        this.mFlexLinesResult.reset();
        boolean r18 = isMainAxisDirectionHorizontal();
        FlexboxHelper r19 = this.mFlexboxHelper;
        FlexboxHelper.FlexLinesResult r20 = this.mFlexLinesResult;
        if (r18 == false) goto L32;
        r19.calculateHorizontalFlexLinesToIndex(r20, r0, r1, r7, AnchorInfo.access$1300(this.mAnchorInfo), this.mFlexLines);
    L33:
        this.mFlexLines = this.mFlexLinesResult.mFlexLines;
        this.mFlexboxHelper.determineMainSize(r0, r1);
        this.mFlexboxHelper.stretchViews();
        AnchorInfo r110 = this.mAnchorInfo;
        AnchorInfo.access$1402(r110, this.mFlexboxHelper.mIndexToFlexLine[AnchorInfo.access$1300(r110)]);
        LayoutState.access$1502(this.mLayoutState, AnchorInfo.access$1400(this.mAnchorInfo));
        return;
    L32:
        r19.calculateVerticalFlexLinesToIndex(r20, r0, r1, r7, AnchorInfo.access$1300(this.mAnchorInfo), this.mFlexLines);
    L20:
        r6 = LayoutState.access$1200(this.mLayoutState);
    L8:
        r5 = false;
        goto L10
    L12:
        int r21 = this.mLastHeight;
        if (r21 == Integer.MIN_VALUE) goto L16;
        if (r21 == r3) goto L16;
    L18:
        if (LayoutState.access$1100(this.mLayoutState) == false) goto L20;
        r6 = this.mContext.getResources().getDisplayMetrics().widthPixels;
    L16:
        r5 = false;
        goto L18
    }

    private void updateLayoutState(int r11, int r12) {
        LayoutState.access$2302(this.mLayoutState, r11);
        boolean r0 = isMainAxisDirectionHorizontal();
        int r1 = View.MeasureSpec.makeMeasureSpec(getWidth(), getWidthMode());
        int r2 = View.MeasureSpec.makeMeasureSpec(getHeight(), getHeightMode());
        int r3 = 0;
        if (r0 == false) goto L5;
    L7:
        boolean r5 = false;
    L9:
        if (r11 != 1) goto L33;
        View r13 = getChildAt(getChildCount() - 1);
        LayoutState.access$1002(this.mLayoutState, this.mOrientationHelper.d(r13));
        int r7 = getPosition(r13);
        View r14 = findLastReferenceViewInLine(r13, this.mFlexLines.get(this.mFlexboxHelper.mIndexToFlexLine[r7]));
        LayoutState.access$2502(this.mLayoutState, 1);
        LayoutState r8 = this.mLayoutState;
        LayoutState.access$2202(r8, r7 + LayoutState.access$2500(r8));
        if (this.mFlexboxHelper.mIndexToFlexLine.length > LayoutState.access$2200(this.mLayoutState)) goto L13;
        LayoutState.access$1502(this.mLayoutState, -1);
    L14:
        if (r5 == false) goto L19;
        LayoutState.access$1002(this.mLayoutState, this.mOrientationHelper.g(r14));
        LayoutState.access$2002(this.mLayoutState, (-this.mOrientationHelper.g(r14)) + this.mOrientationHelper.n());
        LayoutState r15 = this.mLayoutState;
        if (LayoutState.access$2000(r15) < 0) goto L18;
        r3 = LayoutState.access$2000(this.mLayoutState);
    L18:
        LayoutState.access$2002(r15, r3);
    L21:
        if (LayoutState.access$1500(this.mLayoutState) == (-1)) goto L25;
        if (LayoutState.access$1500(this.mLayoutState) > (this.mFlexLines.size() - 1)) goto L25;
    L50:
        LayoutState r16 = this.mLayoutState;
        LayoutState.access$1202(r16, r12 - LayoutState.access$2000(r16));
        return;
    L25:
        if (LayoutState.access$2200(this.mLayoutState) > getFlexItemCount()) goto L50;
        int r9 = r12 - LayoutState.access$2000(this.mLayoutState);
        this.mFlexLinesResult.reset();
        if (r9 <= 0) goto L50;
        FlexboxHelper r4 = this.mFlexboxHelper;
        FlexboxHelper.FlexLinesResult r6 = this.mFlexLinesResult;
        int r10 = LayoutState.access$2200(this.mLayoutState);
        List<FlexLine> r17 = this.mFlexLines;
        if (r0 == false) goto L31;
        r4.calculateHorizontalFlexLines(r6, r1, r2, r9, r10, r17);
    L32:
        this.mFlexboxHelper.determineMainSize(r1, r2, LayoutState.access$2200(this.mLayoutState));
        this.mFlexboxHelper.stretchViews(LayoutState.access$2200(this.mLayoutState));
        goto L50
    L31:
        r4.calculateVerticalFlexLines(r6, r1, r2, r9, r10, r17);
        goto L32
    L19:
        LayoutState.access$1002(this.mLayoutState, this.mOrientationHelper.d(r14));
        LayoutState.access$2002(this.mLayoutState, this.mOrientationHelper.d(r14) - this.mOrientationHelper.i());
        goto L21
    L13:
        LayoutState r18 = this.mLayoutState;
        LayoutState.access$1502(r18, this.mFlexboxHelper.mIndexToFlexLine[LayoutState.access$2200(r18)]);
        goto L14
    L33:
        View r19 = getChildAt(0);
        LayoutState.access$1002(this.mLayoutState, this.mOrientationHelper.g(r19));
        int r20 = getPosition(r19);
        View r110 = findFirstReferenceViewInLine(r19, this.mFlexLines.get(this.mFlexboxHelper.mIndexToFlexLine[r20]));
        LayoutState.access$2502(this.mLayoutState, 1);
        int r21 = this.mFlexboxHelper.mIndexToFlexLine[r20];
        if (r21 != (-1)) goto L36;
        r21 = 0;
    L36:
        if (r21 <= 0) goto L38;
        LayoutState.access$2202(this.mLayoutState, r20 - this.mFlexLines.get(r21 - 1).getItemCount());
    L39:
        LayoutState r22 = this.mLayoutState;
        if (r21 <= 0) goto L42;
        int r23 = r21 - 1;
    L43:
        LayoutState.access$1502(r22, r23);
        LayoutState r24 = this.mLayoutState;
        u r25 = this.mOrientationHelper;
        if (r5 == false) goto L49;
        LayoutState.access$1002(r24, r25.d(r110));
        LayoutState.access$2002(this.mLayoutState, this.mOrientationHelper.d(r110) - this.mOrientationHelper.i());
        LayoutState r111 = this.mLayoutState;
        if (LayoutState.access$2000(r111) < 0) goto L48;
        r3 = LayoutState.access$2000(this.mLayoutState);
    L48:
        LayoutState.access$2002(r111, r3);
        goto L50
    L49:
        LayoutState.access$1002(r24, r25.g(r110));
        LayoutState.access$2002(this.mLayoutState, (-this.mOrientationHelper.g(r110)) + this.mOrientationHelper.n());
        goto L50
    L42:
        r23 = 0;
        goto L43
    L38:
        LayoutState.access$2202(this.mLayoutState, -1);
        goto L39
    L5:
        if (this.mIsRtl == false) goto L7;
        r5 = true;
        goto L9
    }

    private void updateLayoutStateToFillEnd(AnchorInfo r3, boolean r4, boolean r5) {
        if (r5 == false) goto L4;
        resolveInfiniteAmount();
    L6:
        if (isMainAxisDirectionHorizontal() == false) goto L8;
    L10:
        LayoutState r6 = this.mLayoutState;
        int r0 = this.mOrientationHelper.i();
        int r1 = AnchorInfo.access$1700(r3);
    L11:
        LayoutState.access$1202(r6, r0 - r1);
        LayoutState.access$2202(this.mLayoutState, AnchorInfo.access$1300(r3));
        LayoutState.access$2502(this.mLayoutState, 1);
        LayoutState.access$2302(this.mLayoutState, 1);
        LayoutState.access$1002(this.mLayoutState, AnchorInfo.access$1700(r3));
        LayoutState.access$2002(this.mLayoutState, Integer.MIN_VALUE);
        LayoutState.access$1502(this.mLayoutState, AnchorInfo.access$1400(r3));
        if (r4 == true) goto L14;
        return;
    L14:
        if (this.mFlexLines.size() > 1) goto L16;
        return;
    L16:
        if (AnchorInfo.access$1400(r3) >= 0) goto L18;
        return;
    L18:
        if (AnchorInfo.access$1400(r3) >= (this.mFlexLines.size() - 1)) goto L24;
        FlexLine r7 = this.mFlexLines.get(AnchorInfo.access$1400(r3));
        LayoutState.access$1508(this.mLayoutState);
        LayoutState r8 = this.mLayoutState;
        LayoutState.access$2202(r8, LayoutState.access$2200(r8) + r7.getItemCount());
        return;
    L24:
        return;
    L8:
        if (this.mIsRtl == false) goto L10;
        r6 = this.mLayoutState;
        r0 = AnchorInfo.access$1700(r3);
        r1 = getPaddingRight();
        goto L11
    L4:
        LayoutState.access$1102(this.mLayoutState, false);
        goto L6
    }

    private void updateLayoutStateToFillStart(AnchorInfo r3, boolean r4, boolean r5) {
        if (r5 == false) goto L4;
        resolveInfiniteAmount();
    L6:
        if (isMainAxisDirectionHorizontal() == false) goto L8;
    L10:
        LayoutState r6 = this.mLayoutState;
        int r0 = AnchorInfo.access$1700(r3);
    L11:
        LayoutState.access$1202(r6, r0 - this.mOrientationHelper.n());
        LayoutState.access$2202(this.mLayoutState, AnchorInfo.access$1300(r3));
        LayoutState.access$2502(this.mLayoutState, 1);
        LayoutState.access$2302(this.mLayoutState, -1);
        LayoutState.access$1002(this.mLayoutState, AnchorInfo.access$1700(r3));
        LayoutState.access$2002(this.mLayoutState, Integer.MIN_VALUE);
        LayoutState.access$1502(this.mLayoutState, AnchorInfo.access$1400(r3));
        if (r4 == true) goto L14;
        return;
    L14:
        if (AnchorInfo.access$1400(r3) > 0) goto L16;
        return;
    L16:
        if (this.mFlexLines.size() <= AnchorInfo.access$1400(r3)) goto L21;
        FlexLine r7 = this.mFlexLines.get(AnchorInfo.access$1400(r3));
        LayoutState.access$1510(this.mLayoutState);
        LayoutState r8 = this.mLayoutState;
        LayoutState.access$2202(r8, LayoutState.access$2200(r8) - r7.getItemCount());
        return;
    L21:
        return;
    L8:
        if (this.mIsRtl == false) goto L10;
        r6 = this.mLayoutState;
        r0 = this.mParent.getWidth() - AnchorInfo.access$1700(r3);
        goto L11
    L4:
        LayoutState.access$1102(this.mLayoutState, false);
        goto L6
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean canScrollHorizontally() {
        if (isMainAxisDirectionHorizontal() == true) goto L5;
    L8:
        return true;
    L5:
        if (getWidth() > this.mParent.getWidth()) goto L8;
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean canScrollVertically() {
        if (isMainAxisDirectionHorizontal() == false) goto L5;
    L8:
        return true;
    L5:
        if (getHeight() > this.mParent.getHeight()) goto L8;
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean checkLayoutParams(RecyclerView.LayoutParams r1) {
        return r1 instanceof LayoutParams;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int computeHorizontalScrollExtent(RecyclerView.x r1) {
        return computeScrollExtent(r1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int computeHorizontalScrollOffset(RecyclerView.x r1) {
        computeScrollOffset(r1);
        return computeScrollOffset(r1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int computeHorizontalScrollRange(RecyclerView.x r1) {
        return computeScrollRange(r1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.w.b
    public PointF computeScrollVectorForPosition(int r3) {
        if (getChildCount() != 0) goto L7;
        return null;
    L7:
        if (r3 >= getPosition(getChildAt(0))) goto L9;
        int r4 = -1;
    L11:
        if (isMainAxisDirectionHorizontal() == false) goto L15;
        return new PointF(0.0f, r4);
    L15:
        return new PointF(r4, 0.0f);
    L9:
        r4 = 1;
        goto L11
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int computeVerticalScrollExtent(RecyclerView.x r1) {
        return computeScrollExtent(r1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int computeVerticalScrollOffset(RecyclerView.x r1) {
        return computeScrollOffset(r1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int computeVerticalScrollRange(RecyclerView.x r1) {
        return computeScrollRange(r1);
    }

    public int findFirstCompletelyVisibleItemPosition() {
        View r0 = findOneVisibleChild(0, getChildCount(), true);
        if (r0 != null) goto L6;
        return -1;
    L6:
        return getPosition(r0);
    }

    public int findFirstVisibleItemPosition() {
        View r0 = findOneVisibleChild(0, getChildCount(), false);
        if (r0 != null) goto L6;
        return -1;
    L6:
        return getPosition(r0);
    }

    public int findLastCompletelyVisibleItemPosition() {
        View r0 = findOneVisibleChild(getChildCount() - 1, -1, true);
        if (r0 != null) goto L6;
        return -1;
    L6:
        return getPosition(r0);
    }

    public int findLastVisibleItemPosition() {
        View r0 = findOneVisibleChild(getChildCount() - 1, -1, false);
        if (r0 != null) goto L6;
        return -1;
    L6:
        return getPosition(r0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public RecyclerView.LayoutParams generateLayoutParams(Context r2, AttributeSet r3) {
        return new LayoutParams(r2, r3);
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getAlignContent() {
        return 5;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getAlignItems() {
        return this.mAlignItems;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getChildHeightMeasureSpec(int r3, int r4, int r5) {
        return RecyclerView.m.getChildMeasureSpec(getHeight(), getHeightMode(), r4, r5, canScrollVertically());
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getChildWidthMeasureSpec(int r3, int r4, int r5) {
        return RecyclerView.m.getChildMeasureSpec(getWidth(), getWidthMode(), r4, r5, canScrollHorizontally());
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getDecorationLengthCrossAxis(View r2) {
        if (isMainAxisDirectionHorizontal() == false) goto L7;
        int r0 = getTopDecorationHeight(r2);
        int r3 = getBottomDecorationHeight(r2);
    L6:
        return r0 + r3;
    L7:
        r0 = getLeftDecorationWidth(r2);
        r3 = getRightDecorationWidth(r2);
        goto L6
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getDecorationLengthMainAxis(View r1, int r2, int r3) {
        if (isMainAxisDirectionHorizontal() == false) goto L7;
        int r4 = getLeftDecorationWidth(r1);
        int r5 = getRightDecorationWidth(r1);
    L6:
        return r4 + r5;
    L7:
        r4 = getTopDecorationHeight(r1);
        r5 = getBottomDecorationHeight(r1);
        goto L6
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getFlexDirection() {
        return this.mFlexDirection;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public View getFlexItemAt(int r2) {
        View r0 = this.mViewCache.get(r2);
        if (r0 == null) goto L6;
        return r0;
    L6:
        return this.mRecycler.o(r2);
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getFlexItemCount() {
        return this.mState.c();
    }

    @Override // com.google.android.flexbox.FlexContainer
    public List<FlexLine> getFlexLines() {
        ArrayList r0 = new ArrayList(this.mFlexLines.size());
        int r1 = this.mFlexLines.size();
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L9;
        FlexLine r3 = this.mFlexLines.get(r2);
        if (r3.getItemCount() == 0) goto L8;
        r0.add(r3);
    L8:
        r2 = r2 + 1;
        goto L3
    L9:
        return r0;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public List<FlexLine> getFlexLinesInternal() {
        return this.mFlexLines;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getFlexWrap() {
        return this.mFlexWrap;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getJustifyContent() {
        return this.mJustifyContent;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getLargestMainSize() {
        int r1 = 0;
        if (this.mFlexLines.size() != 0) goto L5;
        return 0;
    L5:
        int r0 = Integer.MIN_VALUE;
        int r2 = this.mFlexLines.size();
    L6:
        if (r1 >= r2) goto L8;
        r0 = Math.max(r0, this.mFlexLines.get(r1).mMainSize);
        r1 = r1 + 1;
        goto L6
    L8:
        return r0;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getMaxLine() {
        return this.mMaxLine;
    }

    int getPositionToFlexLineIndex(int r2) {
        return this.mFlexboxHelper.mIndexToFlexLine[r2];
    }

    public boolean getRecycleChildrenOnDetach() {
        return this.mRecycleChildrenOnDetach;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public View getReorderedFlexItemAt(int r1) {
        return getFlexItemAt(r1);
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getSumOfCrossSize() {
        int r0 = this.mFlexLines.size();
        int r1 = 0;
        int r2 = 0;
    L3:
        if (r1 >= r0) goto L5;
        r2 = r2 + this.mFlexLines.get(r1).mCrossSize;
        r1 = r1 + 1;
        goto L3
    L5:
        return r2;
    }

    boolean isLayoutRtl() {
        return this.mIsRtl;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public boolean isMainAxisDirectionHorizontal() {
        int r0 = this.mFlexDirection;
        if (r0 == 0) goto L8;
        if (r0 == 1) goto L9;
        return false;
    L9:
        return true;
    L8:
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onAdapterChanged(RecyclerView.Adapter r1, RecyclerView.Adapter r2) {
        removeAllViews();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onAttachedToWindow(RecyclerView r1) {
        super.onAttachedToWindow(r1);
        this.mParent = (View) r1.getParent();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onDetachedFromWindow(RecyclerView r1, RecyclerView.s r2) {
        super.onDetachedFromWindow(r1, r2);
        if (this.mRecycleChildrenOnDetach == false) goto L6;
        removeAndRecycleAllViews(r2);
        r2.c();
        return;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onItemsAdded(RecyclerView r1, int r2, int r3) {
        super.onItemsAdded(r1, r2, r3);
        updateDirtyPosition(r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onItemsMoved(RecyclerView r1, int r2, int r3, int r4) {
        super.onItemsMoved(r1, r2, r3, r4);
        updateDirtyPosition(Math.min(r2, r3));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onItemsRemoved(RecyclerView r1, int r2, int r3) {
        super.onItemsRemoved(r1, r2, r3);
        updateDirtyPosition(r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onItemsUpdated(RecyclerView r1, int r2, int r3) {
        super.onItemsUpdated(r1, r2, r3);
        updateDirtyPosition(r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onItemsUpdated(RecyclerView r1, int r2, int r3, Object r4) {
        super.onItemsUpdated(r1, r2, r3, r4);
        updateDirtyPosition(r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onLayoutChildren(RecyclerView.s r6, RecyclerView.x r7) {
        this.mRecycler = r6;
        this.mState = r7;
        int r0 = r7.c();
        if (r0 == 0) goto L5;
    L7:
        resolveLayoutDirection();
        ensureOrientationHelper();
        ensureLayoutState();
        this.mFlexboxHelper.ensureMeasureSpecCache(r0);
        this.mFlexboxHelper.ensureMeasuredSizeCache(r0);
        this.mFlexboxHelper.ensureIndexToFlexLine(r0);
        LayoutState.access$502(this.mLayoutState, false);
        SavedState r1 = this.mPendingSavedState;
        if (r1 == null) goto L13;
        if (SavedState.access$600(r1, r0) == false) goto L13;
        this.mPendingScrollPosition = SavedState.access$200(this.mPendingSavedState);
    L13:
        if (AnchorInfo.access$700(this.mAnchorInfo) == true) goto L15;
    L18:
        AnchorInfo.access$800(this.mAnchorInfo);
        updateAnchorInfoForLayout(r7, this.mAnchorInfo);
        AnchorInfo.access$702(this.mAnchorInfo, true);
    L19:
        detachAndScrapAttachedViews(r6);
        if (AnchorInfo.access$900(this.mAnchorInfo) == false) goto L22;
        updateLayoutStateToFillStart(this.mAnchorInfo, false, true);
    L23:
        updateFlexLines(r0);
        if (AnchorInfo.access$900(this.mAnchorInfo) == false) goto L26;
        fill(r6, r7, this.mLayoutState);
        int r2 = LayoutState.access$1000(this.mLayoutState);
        updateLayoutStateToFillEnd(this.mAnchorInfo, true, false);
        fill(r6, r7, this.mLayoutState);
        int r3 = LayoutState.access$1000(this.mLayoutState);
    L28:
        if (getChildCount() > 0) goto L30;
        return;
    L30:
        if (AnchorInfo.access$900(this.mAnchorInfo) == false) goto L32;
        fixLayoutStartGap(r2 + fixLayoutEndGap(r3, r6, r7, true), r6, r7, false);
        return;
    L32:
        fixLayoutEndGap(r3 + fixLayoutStartGap(r2, r6, r7, true), r6, r7, false);
        return;
    L26:
        fill(r6, r7, this.mLayoutState);
        r3 = LayoutState.access$1000(this.mLayoutState);
        updateLayoutStateToFillStart(this.mAnchorInfo, true, false);
        fill(r6, r7, this.mLayoutState);
        r2 = LayoutState.access$1000(this.mLayoutState);
        goto L28
    L22:
        updateLayoutStateToFillEnd(this.mAnchorInfo, false, true);
        goto L23
    L15:
        if (this.mPendingScrollPosition != (-1)) goto L18;
        if (this.mPendingSavedState == null) goto L19;
    L5:
        if (r7.f() == false) goto L7;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onLayoutCompleted(RecyclerView.x r2) {
        super.onLayoutCompleted(r2);
        this.mPendingSavedState = null;
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mDirtyPosition = -1;
        AnchorInfo.access$800(this.mAnchorInfo);
        this.mViewCache.clear();
    }

    @Override // com.google.android.flexbox.FlexContainer
    public void onNewFlexItemAdded(View r1, int r2, int r3, FlexLine r4) {
        calculateItemDecorationsForChild(r1, TEMP_RECT);
        if (isMainAxisDirectionHorizontal() == false) goto L5;
        int r5 = getLeftDecorationWidth(r1);
        int r6 = getRightDecorationWidth(r1);
    L6:
        int r7 = r5 + r6;
        r4.mMainSize += r7;
        r4.mDividerLengthInMainSize += r7;
        return;
    L5:
        r5 = getTopDecorationHeight(r1);
        r6 = getBottomDecorationHeight(r1);
        goto L6
    }

    @Override // com.google.android.flexbox.FlexContainer
    public void onNewFlexLineAdded(FlexLine r1) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onRestoreInstanceState(Parcelable r2) {
        if ((r2 instanceof SavedState) == false) goto L6;
        this.mPendingSavedState = (SavedState) r2;
        requestLayout();
        return;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public Parcelable onSaveInstanceState() {
        if (this.mPendingSavedState != null) goto L5;
        SavedState r0 = new SavedState();
        if (getChildCount() <= 0) goto L9;
        View r1 = getChildClosestToStart();
        SavedState.access$202(r0, getPosition(r1));
        SavedState.access$302(r0, this.mOrientationHelper.g(r1) - this.mOrientationHelper.n());
    L10:
        return r0;
    L9:
        SavedState.access$400(r0);
        goto L10
    L5:
        return new SavedState(this.mPendingSavedState, null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int scrollHorizontallyBy(int r2, RecyclerView.s r3, RecyclerView.x r4) {
        if (isMainAxisDirectionHorizontal() == true) goto L6;
        int r5 = handleScrollingCrossAxis(r2, r3, r4);
        this.mViewCache.clear();
        return r5;
    L6:
        int r6 = handleScrollingMainAxis(r2);
        AnchorInfo r7 = this.mAnchorInfo;
        AnchorInfo.access$2402(r7, AnchorInfo.access$2400(r7) + r6);
        this.mSubOrientationHelper.s(-r6);
        return r6;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void scrollToPosition(int r1) {
        this.mPendingScrollPosition = r1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        SavedState r2 = this.mPendingSavedState;
        if (r2 == null) goto L5;
        SavedState.access$400(r2);
    L5:
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int scrollVerticallyBy(int r2, RecyclerView.s r3, RecyclerView.x r4) {
        if (isMainAxisDirectionHorizontal() == false) goto L6;
        int r5 = handleScrollingCrossAxis(r2, r3, r4);
        this.mViewCache.clear();
        return r5;
    L6:
        int r6 = handleScrollingMainAxis(r2);
        AnchorInfo r7 = this.mAnchorInfo;
        AnchorInfo.access$2402(r7, AnchorInfo.access$2400(r7) + r6);
        this.mSubOrientationHelper.s(-r6);
        return r6;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public void setAlignContent(int r2) {
        throw new UnsupportedOperationException("Setting the alignContent in the FlexboxLayoutManager is not supported. Use FlexboxLayout if you need to use this attribute.");
    }

    @Override // com.google.android.flexbox.FlexContainer
    public void setAlignItems(int r3) {
        int r0 = this.mAlignItems;
        if (r0 != r3) goto L5;
        return;
    L5:
        if (r0 == 4) goto L7;
        if (r3 == 4) goto L7;
    L8:
        this.mAlignItems = r3;
        requestLayout();
        return;
    L7:
        removeAllViews();
        clearFlexLines();
        goto L8
    }

    @Override // com.google.android.flexbox.FlexContainer
    public void setFlexDirection(int r2) {
        if (this.mFlexDirection == r2) goto L6;
        removeAllViews();
        this.mFlexDirection = r2;
        this.mOrientationHelper = null;
        this.mSubOrientationHelper = null;
        clearFlexLines();
        requestLayout();
        return;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public void setFlexLines(List<FlexLine> r1) {
        this.mFlexLines = r1;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public void setFlexWrap(int r2) {
        if (r2 == 2) goto L12;
        int r0 = this.mFlexWrap;
        if (r0 == r2) goto L13;
        if (r0 == 0) goto L8;
        if (r2 == 0) goto L8;
    L9:
        this.mFlexWrap = r2;
        this.mOrientationHelper = null;
        this.mSubOrientationHelper = null;
        requestLayout();
        return;
    L8:
        removeAllViews();
        clearFlexLines();
        goto L9
    L13:
        return;
    L12:
        throw new UnsupportedOperationException("wrap_reverse is not supported in FlexboxLayoutManager");
    }

    @Override // com.google.android.flexbox.FlexContainer
    public void setJustifyContent(int r2) {
        if (this.mJustifyContent == r2) goto L6;
        this.mJustifyContent = r2;
        requestLayout();
        return;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public void setMaxLine(int r2) {
        if (this.mMaxLine == r2) goto L6;
        this.mMaxLine = r2;
        requestLayout();
        return;
    }

    public void setRecycleChildrenOnDetach(boolean r1) {
        this.mRecycleChildrenOnDetach = r1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void smoothScrollToPosition(RecyclerView r1, RecyclerView.x r2, int r3) {
        p r4 = new p(r1.getContext());
        r4.setTargetPosition(r3);
        startSmoothScroll(r4);
    }

    @Override // com.google.android.flexbox.FlexContainer
    public void updateViewCache(int r2, View r3) {
        this.mViewCache.put(r2, r3);
    }
}
