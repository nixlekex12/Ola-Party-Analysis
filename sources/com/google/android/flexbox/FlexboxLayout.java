package com.google.android.flexbox;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.live.party.R;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class FlexboxLayout extends ViewGroup implements FlexContainer {
    private int mAlignContent;
    private int mAlignItems;

    @Nullable
    private Drawable mDividerDrawableHorizontal;

    @Nullable
    private Drawable mDividerDrawableVertical;
    private int mDividerHorizontalHeight;
    private int mDividerVerticalWidth;
    private int mFlexDirection;
    private List<FlexLine> mFlexLines;
    private FlexboxHelper.FlexLinesResult mFlexLinesResult;
    private int mFlexWrap;
    private FlexboxHelper mFlexboxHelper;
    private int mJustifyContent;
    private int mMaxLine;
    private SparseIntArray mOrderCache;
    private int[] mReorderedIndices;
    private int mShowDividerHorizontal;
    private int mShowDividerVertical;

    @Retention(RetentionPolicy.SOURCE)
    public @interface DividerMode {
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams implements FlexItem {
        public static final Parcelable.Creator<LayoutParams> CREATOR = null;
        private int mAlignSelf;
        private float mFlexBasisPercent;
        private float mFlexGrow;
        private float mFlexShrink;
        private int mMaxHeight;
        private int mMaxWidth;
        private int mMinHeight;
        private int mMinWidth;
        private int mOrder;
        private boolean mWrapBefore;

        static {
            CREATOR = new AnonymousClass1();
        }

        public LayoutParams(int r2, int r3) {
            super(new ViewGroup.LayoutParams(r2, r3));
            this.mOrder = 1;
            this.mFlexGrow = 0.0f;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMaxWidth = 16777215;
            this.mMaxHeight = 16777215;
        }

        public LayoutParams(Context r7, AttributeSet r8) {
            super(r7, r8);
            this.mOrder = 1;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMaxWidth = 16777215;
            this.mMaxHeight = 16777215;
            TypedArray r9 = r7.obtainStyledAttributes(r8, new int[]{R.attr.layout_alignSelf, R.attr.layout_flexBasisPercent, R.attr.layout_flexGrow, R.attr.layout_flexShrink, R.attr.layout_maxHeight, R.attr.layout_maxWidth, R.attr.layout_minHeight, R.attr.layout_minWidth, R.attr.layout_order, R.attr.layout_wrapBefore});
            this.mOrder = r9.getInt(8, 1);
            this.mFlexGrow = r9.getFloat(2, 0.0f);
            this.mFlexShrink = r9.getFloat(3, 1.0f);
            this.mAlignSelf = r9.getInt(0, -1);
            this.mFlexBasisPercent = r9.getFraction(1, 1, 1, -1.0f);
            this.mMinWidth = r9.getDimensionPixelSize(7, 0);
            this.mMinHeight = r9.getDimensionPixelSize(6, 0);
            this.mMaxWidth = r9.getDimensionPixelSize(5, 16777215);
            this.mMaxHeight = r9.getDimensionPixelSize(4, 16777215);
            this.mWrapBefore = r9.getBoolean(9, false);
            r9.recycle();
        }

        protected LayoutParams(Parcel r4) {
            boolean r0 = false;
            super(0, 0);
            this.mOrder = 1;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMaxWidth = 16777215;
            this.mMaxHeight = 16777215;
            this.mOrder = r4.readInt();
            this.mFlexGrow = r4.readFloat();
            this.mFlexShrink = r4.readFloat();
            this.mAlignSelf = r4.readInt();
            this.mFlexBasisPercent = r4.readFloat();
            this.mMinWidth = r4.readInt();
            this.mMinHeight = r4.readInt();
            this.mMaxWidth = r4.readInt();
            this.mMaxHeight = r4.readInt();
            if (r4.readByte() == 0) goto L5;
            r0 = true;
        L5:
            this.mWrapBefore = r0;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = r4.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = r4.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = r4.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = r4.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = r4.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = r4.readInt();
        }

        public LayoutParams(ViewGroup.LayoutParams r1) {
            super(r1);
            this.mOrder = 1;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMaxWidth = 16777215;
            this.mMaxHeight = 16777215;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams r1) {
            super(r1);
            this.mOrder = 1;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMaxWidth = 16777215;
            this.mMaxHeight = 16777215;
        }

        public LayoutParams(LayoutParams r2) {
            super(r2);
            this.mOrder = 1;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMaxWidth = 16777215;
            this.mMaxHeight = 16777215;
            this.mOrder = r2.mOrder;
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
            return this.mOrder;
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
        public void setOrder(int r1) {
            this.mOrder = r1;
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
            r1.writeInt(this.mOrder);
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

    public FlexboxLayout(Context r2) {
        this(r2, null);
    }

    public FlexboxLayout(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public FlexboxLayout(Context r4, AttributeSet r5, int r6) {
        super(r4, r5, r6);
        this.mMaxLine = -1;
        this.mFlexboxHelper = new FlexboxHelper(this);
        this.mFlexLines = new ArrayList();
        this.mFlexLinesResult = new FlexboxHelper.FlexLinesResult();
        TypedArray r7 = r4.obtainStyledAttributes(r5, new int[]{R.attr.alignContent, R.attr.alignItems, R.attr.dividerDrawable, R.attr.dividerDrawableHorizontal, R.attr.dividerDrawableVertical, R.attr.flexDirection, R.attr.flexWrap, R.attr.justifyContent, R.attr.maxLine, R.attr.showDivider, R.attr.showDividerHorizontal, R.attr.showDividerVertical}, r6, 0);
        this.mFlexDirection = r7.getInt(5, 0);
        this.mFlexWrap = r7.getInt(6, 0);
        this.mJustifyContent = r7.getInt(7, 0);
        this.mAlignItems = r7.getInt(1, 4);
        this.mAlignContent = r7.getInt(0, 5);
        this.mMaxLine = r7.getInt(8, -1);
        Drawable r8 = r7.getDrawable(2);
        if (r8 == null) goto L5;
        setDividerDrawableHorizontal(r8);
        setDividerDrawableVertical(r8);
    L5:
        Drawable r9 = r7.getDrawable(3);
        if (r9 == null) goto L8;
        setDividerDrawableHorizontal(r9);
    L8:
        Drawable r10 = r7.getDrawable(4);
        if (r10 == null) goto L11;
        setDividerDrawableVertical(r10);
    L11:
        int r11 = r7.getInt(9, 0);
        if (r11 == 0) goto L14;
        this.mShowDividerVertical = r11;
        this.mShowDividerHorizontal = r11;
    L14:
        int r12 = r7.getInt(11, 0);
        if (r12 == 0) goto L17;
        this.mShowDividerVertical = r12;
    L17:
        int r13 = r7.getInt(10, 0);
        if (r13 == 0) goto L20;
        this.mShowDividerHorizontal = r13;
    L20:
        r7.recycle();
    }

    private boolean allFlexLinesAreDummyBefore(int r4) {
        int r1 = 0;
    L3:
        if (r1 >= r4) goto L8;
        if (this.mFlexLines.get(r1).getItemCountNotGone() > 0) goto L6;
        r1 = r1 + 1;
        goto L3
    L6:
        return false;
    L8:
        return true;
    }

    private boolean allViewsAreGoneBefore(int r5, int r6) {
        int r1 = 1;
    L3:
        if (r1 > r6) goto L11;
        View r2 = getReorderedChildAt(r5 - r1);
        if (r2 == null) goto L10;
        if (r2.getVisibility() == 8) goto L10;
        return false;
    L10:
        r1 = r1 + 1;
        goto L3
    L11:
        return true;
    }

    private void drawDividersHorizontal(Canvas r13, boolean r14, boolean r15) {
        int r0 = getPaddingLeft();
        int r2 = Math.max(0, (getWidth() - getPaddingRight()) - r0);
        int r3 = this.mFlexLines.size();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L42;
        FlexLine r5 = this.mFlexLines.get(r4);
        int r6 = 0;
    L6:
        if (r6 >= r5.mItemCount) goto L28;
        int r7 = r5.mFirstIndex + r6;
        View r8 = getReorderedChildAt(r7);
        if (r8 == null) goto L26;
        if (r8.getVisibility() == 8) goto L26;
        LayoutParams r9 = (LayoutParams) r8.getLayoutParams();
        if (hasDividerBeforeChildAtAlongMainAxis(r7, r6) == false) goto L19;
        if (r14 == false) goto L16;
        int r10 = r8.getRight() + ((ViewGroup.MarginLayoutParams) r9).rightMargin;
    L17:
        drawVerticalDivider(r13, r10, r5.mTop, r5.mCrossSize);
        goto L19
    L16:
        r10 = (r8.getLeft() - ((ViewGroup.MarginLayoutParams) r9).leftMargin) - this.mDividerVerticalWidth;
    L19:
        if (r6 != (r5.mItemCount - 1)) goto L26;
        if ((this.mShowDividerVertical & 4) <= 0) goto L26;
        if (r14 == false) goto L24;
        int r11 = (r8.getLeft() - ((ViewGroup.MarginLayoutParams) r9).leftMargin) - this.mDividerVerticalWidth;
    L25:
        drawVerticalDivider(r13, r11, r5.mTop, r5.mCrossSize);
        goto L26
    L24:
        r11 = r8.getRight() + ((ViewGroup.MarginLayoutParams) r9).rightMargin;
    L26:
        r6 = r6 + 1;
        goto L6
    L28:
        if (hasDividerBeforeFlexLine(r4) == false) goto L34;
        if (r15 == false) goto L31;
        int r12 = r5.mBottom;
    L32:
        drawHorizontalDivider(r13, r0, r12, r2);
        goto L34
    L31:
        r12 = r5.mTop - this.mDividerHorizontalHeight;
    L34:
        if (hasEndDividerAfterFlexLine(r4) == false) goto L41;
        if ((this.mShowDividerHorizontal & 4) <= 0) goto L41;
        if (r15 == false) goto L39;
        int r16 = r5.mTop - this.mDividerHorizontalHeight;
    L40:
        drawHorizontalDivider(r13, r0, r16, r2);
        goto L41
    L39:
        r16 = r5.mBottom;
    L41:
        r4 = r4 + 1;
        goto L3
    }

    private void drawDividersVertical(Canvas r13, boolean r14, boolean r15) {
        int r0 = getPaddingTop();
        int r2 = Math.max(0, (getHeight() - getPaddingBottom()) - r0);
        int r3 = this.mFlexLines.size();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L42;
        FlexLine r5 = this.mFlexLines.get(r4);
        int r6 = 0;
    L6:
        if (r6 >= r5.mItemCount) goto L28;
        int r7 = r5.mFirstIndex + r6;
        View r8 = getReorderedChildAt(r7);
        if (r8 == null) goto L26;
        if (r8.getVisibility() == 8) goto L26;
        LayoutParams r9 = (LayoutParams) r8.getLayoutParams();
        if (hasDividerBeforeChildAtAlongMainAxis(r7, r6) == false) goto L19;
        if (r15 == false) goto L16;
        int r10 = r8.getBottom() + ((ViewGroup.MarginLayoutParams) r9).bottomMargin;
    L17:
        drawHorizontalDivider(r13, r5.mLeft, r10, r5.mCrossSize);
        goto L19
    L16:
        r10 = (r8.getTop() - ((ViewGroup.MarginLayoutParams) r9).topMargin) - this.mDividerHorizontalHeight;
    L19:
        if (r6 != (r5.mItemCount - 1)) goto L26;
        if ((this.mShowDividerHorizontal & 4) <= 0) goto L26;
        if (r15 == false) goto L24;
        int r11 = (r8.getTop() - ((ViewGroup.MarginLayoutParams) r9).topMargin) - this.mDividerHorizontalHeight;
    L25:
        drawHorizontalDivider(r13, r5.mLeft, r11, r5.mCrossSize);
        goto L26
    L24:
        r11 = r8.getBottom() + ((ViewGroup.MarginLayoutParams) r9).bottomMargin;
    L26:
        r6 = r6 + 1;
        goto L6
    L28:
        if (hasDividerBeforeFlexLine(r4) == false) goto L34;
        if (r14 == false) goto L31;
        int r12 = r5.mRight;
    L32:
        drawVerticalDivider(r13, r12, r0, r2);
        goto L34
    L31:
        r12 = r5.mLeft - this.mDividerVerticalWidth;
    L34:
        if (hasEndDividerAfterFlexLine(r4) == false) goto L41;
        if ((this.mShowDividerVertical & 4) <= 0) goto L41;
        if (r14 == false) goto L39;
        int r16 = r5.mLeft - this.mDividerVerticalWidth;
    L40:
        drawVerticalDivider(r13, r16, r0, r2);
        goto L41
    L39:
        r16 = r5.mRight;
    L41:
        r4 = r4 + 1;
        goto L3
    }

    private void drawHorizontalDivider(Canvas r3, int r4, int r5, int r6) {
        Drawable r0 = this.mDividerDrawableHorizontal;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setBounds(r4, r5, r6 + r4, this.mDividerHorizontalHeight + r5);
        this.mDividerDrawableHorizontal.draw(r3);
    }

    private void drawVerticalDivider(Canvas r3, int r4, int r5, int r6) {
        Drawable r0 = this.mDividerDrawableVertical;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setBounds(r4, r5, this.mDividerVerticalWidth + r4, r6 + r5);
        this.mDividerDrawableVertical.draw(r3);
    }

    private boolean hasDividerBeforeChildAtAlongMainAxis(int r2, int r3) {
        if (allViewsAreGoneBefore(r2, r3) == false) goto L15;
        if (isMainAxisDirectionHorizontal() == false) goto L11;
        if ((this.mShowDividerVertical & 1) == 0) goto L24;
        return true;
    L24:
        return false;
    L11:
        if ((this.mShowDividerHorizontal & 1) == 0) goto L25;
        return true;
    L25:
        return false;
    L15:
        if (isMainAxisDirectionHorizontal() == false) goto L21;
        if ((this.mShowDividerVertical & 2) == 0) goto L26;
        return true;
    L26:
        return false;
    L21:
        if ((this.mShowDividerHorizontal & 2) == 0) goto L27;
        return true;
    L27:
        return false;
    }

    private boolean hasDividerBeforeFlexLine(int r3) {
        if (r3 >= 0) goto L5;
        return false;
    L5:
        if (r3 < this.mFlexLines.size()) goto L8;
        return false;
    L8:
        if (allFlexLinesAreDummyBefore(r3) == false) goto L20;
        if (isMainAxisDirectionHorizontal() == false) goto L16;
        if ((this.mShowDividerHorizontal & 1) == 0) goto L29;
        return true;
    L29:
        return false;
    L16:
        if ((this.mShowDividerVertical & 1) == 0) goto L30;
        return true;
    L30:
        return false;
    L20:
        if (isMainAxisDirectionHorizontal() == false) goto L26;
        if ((this.mShowDividerHorizontal & 2) == 0) goto L31;
        return true;
    L31:
        return false;
    L26:
        if ((this.mShowDividerVertical & 2) == 0) goto L33;
        return true;
    L33:
        return false;
    }

    private boolean hasEndDividerAfterFlexLine(int r4) {
        if (r4 >= 0) goto L5;
        return false;
    L5:
        if (r4 >= this.mFlexLines.size()) goto L29;
        int r5 = r4 + 1;
    L9:
        if (r5 >= this.mFlexLines.size()) goto L15;
        if (this.mFlexLines.get(r5).getItemCountNotGone() > 0) goto L12;
        r5 = r5 + 1;
        goto L9
    L12:
        return false;
    L15:
        if (isMainAxisDirectionHorizontal() == false) goto L21;
        if ((this.mShowDividerHorizontal & 4) == 0) goto L26;
        return true;
    L26:
        return false;
    L21:
        if ((this.mShowDividerVertical & 4) == 0) goto L28;
        return true;
    L28:
        return false;
    L29:
        return false;
    }

    private void layoutHorizontal(boolean r29, int r30, int r31, int r32, int r33) {
        int r1 = getPaddingLeft();
        int r2 = getPaddingRight();
        int r4 = r32 - r30;
        int r3 = (r33 - r31) - getPaddingBottom();
        int r5 = getPaddingTop();
        int r6 = this.mFlexLines.size();
        int r8 = 0;
    L3:
        if (r8 >= r6) goto L76;
        FlexLine r9 = this.mFlexLines.get(r8);
        if (hasDividerBeforeFlexLine(r8) == false) goto L7;
        int r10 = this.mDividerHorizontalHeight;
        r3 = r3 - r10;
        r5 = r5 + r10;
    L7:
        int r11 = this.mJustifyContent;
        int r13 = 1;
        if (r11 == 0) goto L36;
        if (r11 != 1) goto L11;
        int r7 = r9.mMainSize;
        float r12 = r7 - r1;
        float r14 = (r4 - r7) + r2;
    L37:
        float r15 = 0.0f;
    L38:
        float r17 = Math.max(r15, 0.0f);
        int r16 = 0;
    L40:
        if (r16 >= r9.mItemCount) goto L75;
        int r18 = r9.mFirstIndex + r16;
        View r19 = getReorderedChildAt(r18);
        if (r19 != null) goto L44;
    L73:
        r1 = r1;
        r16 = r16;
    L74:
        r16 = r16 + 1;
        r1 = r1;
        r13 = 1;
        goto L40
    L44:
        if (r19.getVisibility() == 8) goto L73;
        LayoutParams r110 = (LayoutParams) r19.getLayoutParams();
        float r20 = r14 + ((ViewGroup.MarginLayoutParams) r110).leftMargin;
        float r111 = r12 - ((ViewGroup.MarginLayoutParams) r110).rightMargin;
        if (hasDividerBeforeChildAtAlongMainAxis(r18, r16) == false) goto L49;
        int r112 = this.mDividerVerticalWidth;
        float r113 = r112;
        r20 = r20 + r113;
        int r21 = r112;
        float r114 = r111 - r113;
    L51:
        if (r16 != (r9.mItemCount - r13)) goto L56;
        if ((this.mShowDividerVertical & 4) <= 0) goto L56;
        int r22 = this.mDividerVerticalWidth;
    L58:
        if (this.mFlexWrap != 2) goto L63;
        if (r29 == false) goto L61;
        FlexboxHelper r115 = this.mFlexboxHelper;
        int r23 = Math.round(r114) - r19.getMeasuredWidth();
        int r116 = r23;
        int r117 = r3 - r19.getMeasuredHeight();
        int r118 = Math.round(r114);
    L62:
        int r119 = r3;
    L68:
        r115.layoutSingleChildHorizontal(r19, r9, r116, r117, r118, r119);
        r14 = r20 + ((r19.getMeasuredWidth() + r17) + ((ViewGroup.MarginLayoutParams) r110).rightMargin);
        float r120 = r114 - ((r19.getMeasuredWidth() + r17) + ((ViewGroup.MarginLayoutParams) r110).leftMargin);
        if (r29 == false) goto L71;
        int r121 = r22;
        int r122 = r21;
    L72:
        r9.updatePositionFromView(r19, r121, 0, r122, 0);
        r12 = r120;
        goto L74
    L71:
        r121 = r21;
        r122 = r22;
        goto L72
    L61:
        r115 = this.mFlexboxHelper;
        r116 = Math.round(r20);
        r117 = r3 - r19.getMeasuredHeight();
        r118 = Math.round(r20) + r19.getMeasuredWidth();
        goto L62
    L63:
        r1 = r1;
        r16 = r16;
        r110 = r110;
        r115 = this.mFlexboxHelper;
        if (r29 == false) goto L66;
        r116 = Math.round(r114) - r19.getMeasuredWidth();
        r118 = Math.round(r114);
    L67:
        r119 = r5 + r19.getMeasuredHeight();
        r19 = r19;
        r9 = r9;
        r117 = r5;
        goto L68
    L66:
        r116 = Math.round(r20);
        r118 = Math.round(r20) + r19.getMeasuredWidth();
    L56:
        r22 = 0;
        goto L58
    L49:
        r114 = r111;
        r21 = 0;
        goto L51
    L75:
        int r24 = r1;
        int r25 = r9.mCrossSize;
        r5 = r5 + r25;
        r3 = r3 - r25;
        r8 = r8 + 1;
        r1 = r24;
        goto L3
    L11:
        if (r11 != 2) goto L13;
        int r123 = r9.mMainSize;
        r14 = r1 + ((r4 - r123) / 2.0f);
        r12 = (r4 - r2) - ((r4 - r123) / 2.0f);
        goto L37
    L13:
        if (r11 == 3) goto L29;
        if (r11 != 4) goto L16;
        int r26 = r9.getItemCountNotGone();
        if (r26 == 0) goto L27;
        r15 = (r4 - r9.mMainSize) / r26;
    L28:
        float r124 = r15 / 2.0f;
        r14 = r1 + r124;
        r12 = (r4 - r2) - r124;
        goto L38
    L27:
        r15 = 0.0f;
        goto L28
    L16:
        if (r11 != 5) goto L23;
        int r27 = r9.getItemCountNotGone();
        if (r27 == 0) goto L20;
        r15 = (r4 - r9.mMainSize) / (r27 + 1);
    L21:
        r14 = r1 + r15;
        r12 = (r4 - r2) - r15;
        goto L38
    L20:
        r15 = 0.0f;
        goto L21
    L23:
        throw new IllegalStateException("Invalid justifyContent is set: " + this.mJustifyContent);
    L29:
        r14 = r1;
        int r125 = r9.getItemCountNotGone();
        if (r125 == 1) goto L32;
        float r126 = r125 - 1;
    L33:
        r15 = (r4 - r9.mMainSize) / r126;
        r12 = r4 - r2;
        goto L38
    L32:
        r126 = 1.0f;
        goto L33
    L36:
        r14 = r1;
        r12 = r4 - r2;
        goto L37
    }

    private void layoutVertical(boolean r30, boolean r31, int r32, int r33, int r34, int r35) {
        int r1 = getPaddingTop();
        int r2 = getPaddingBottom();
        int r3 = getPaddingRight();
        int r4 = getPaddingLeft();
        int r6 = r35 - r33;
        int r5 = (r34 - r32) - r3;
        int r7 = this.mFlexLines.size();
        int r8 = 0;
    L3:
        if (r8 >= r7) goto L75;
        FlexLine r9 = this.mFlexLines.get(r8);
        if (hasDividerBeforeFlexLine(r8) == false) goto L7;
        int r10 = this.mDividerVerticalWidth;
        r4 = r4 + r10;
        r5 = r5 - r10;
    L7:
        int r11 = this.mJustifyContent;
        if (r11 == 0) goto L36;
        if (r11 != 1) goto L11;
        int r12 = r9.mMainSize;
        float r13 = (r6 - r12) + r2;
        int r14 = r12 - r1;
    L37:
        float r15 = r14;
    L38:
        float r16 = 0.0f;
    L39:
        float r17 = Math.max(r16, 0.0f);
        int r18 = 0;
    L41:
        if (r18 >= r9.mItemCount) goto L74;
        int r19 = r9.mFirstIndex + r18;
        View r110 = getReorderedChildAt(r19);
        if (r110 != null) goto L45;
    L72:
        r18 = r18;
    L73:
        r18 = r18 + 1;
        goto L41
    L45:
        if (r110.getVisibility() == 8) goto L72;
        LayoutParams r111 = (LayoutParams) r110.getLayoutParams();
        float r112 = r13 + ((ViewGroup.MarginLayoutParams) r111).topMargin;
        float r113 = r15 - ((ViewGroup.MarginLayoutParams) r111).bottomMargin;
        if (hasDividerBeforeChildAtAlongMainAxis(r19, r18) == false) goto L50;
        int r114 = this.mDividerHorizontalHeight;
        float r115 = r114;
        float r116 = r112 + r115;
        int r21 = r114;
        float r20 = r113 - r115;
    L52:
        if (r18 != (r9.mItemCount - 1)) goto L57;
        if ((this.mShowDividerHorizontal & 4) <= 0) goto L57;
        int r22 = this.mDividerHorizontalHeight;
    L58:
        if (r30 == false) goto L62;
        if (r31 == false) goto L61;
        FlexboxHelper r117 = this.mFlexboxHelper;
        boolean r118 = true;
        int r119 = r5 - r110.getMeasuredWidth();
        int r120 = r119;
        int r121 = Math.round(r20) - r110.getMeasuredHeight();
        int r122 = r5;
        int r123 = Math.round(r20);
    L67:
        r117.layoutSingleChildVertical(r110, r9, r118, r120, r121, r122, r123);
        float r124 = r116 + ((r110.getMeasuredHeight() + r17) + ((ViewGroup.MarginLayoutParams) r111).bottomMargin);
        float r23 = r20 - ((r110.getMeasuredHeight() + r17) + ((ViewGroup.MarginLayoutParams) r111).topMargin);
        if (r31 == false) goto L70;
        int r125 = r22;
        int r126 = r21;
    L71:
        r9.updatePositionFromView(r110, 0, r125, 0, r126);
        r13 = r124;
        r15 = r23;
        goto L73
    L70:
        r125 = r21;
        r126 = r22;
        goto L71
    L61:
        r117 = this.mFlexboxHelper;
        r118 = true;
        r120 = r5 - r110.getMeasuredWidth();
        r121 = Math.round(r116);
        r123 = Math.round(r116) + r110.getMeasuredHeight();
        r122 = r5;
        goto L67
    L62:
        r117 = this.mFlexboxHelper;
        r118 = false;
        if (r31 == false) goto L65;
        r121 = Math.round(r20) - r110.getMeasuredHeight();
        r122 = r4 + r110.getMeasuredWidth();
        r123 = Math.round(r20);
    L66:
        r120 = r4;
        goto L67
    L65:
        r121 = Math.round(r116);
        r122 = r4 + r110.getMeasuredWidth();
        r123 = Math.round(r116) + r110.getMeasuredHeight();
    L57:
        r22 = 0;
        goto L58
    L50:
        r116 = r112;
        r20 = r113;
        r21 = 0;
        goto L52
    L74:
        int r24 = r9.mCrossSize;
        r4 = r4 + r24;
        r5 = r5 - r24;
        r8 = r8 + 1;
        goto L3
    L11:
        if (r11 != 2) goto L13;
        int r127 = r9.mMainSize;
        r15 = (r6 - r2) - ((r6 - r127) / 2.0f);
        r13 = r1 + ((r6 - r127) / 2.0f);
        goto L38
    L13:
        if (r11 == 3) goto L29;
        if (r11 != 4) goto L16;
        int r128 = r9.getItemCountNotGone();
        if (r128 == 0) goto L27;
        r16 = (r6 - r9.mMainSize) / r128;
    L28:
        float r129 = r16 / 2.0f;
        r13 = r1 + r129;
        r15 = (r6 - r2) - r129;
        goto L39
    L27:
        r16 = 0.0f;
        goto L28
    L16:
        if (r11 != 5) goto L23;
        int r130 = r9.getItemCountNotGone();
        if (r130 == 0) goto L20;
        r16 = (r6 - r9.mMainSize) / (r130 + 1);
    L21:
        r13 = r1 + r16;
        r15 = (r6 - r2) - r16;
        goto L39
    L20:
        r16 = 0.0f;
        goto L21
    L23:
        throw new IllegalStateException("Invalid justifyContent is set: " + this.mJustifyContent);
    L29:
        r13 = r1;
        int r25 = r9.getItemCountNotGone();
        if (r25 == 1) goto L32;
        float r26 = r25 - 1;
    L33:
        r16 = (r6 - r9.mMainSize) / r26;
        r15 = r6 - r2;
        goto L39
    L32:
        r26 = 1.0f;
        goto L33
    L36:
        r13 = r1;
        r14 = r6 - r2;
        goto L37
    }

    private void measureHorizontal(int r9, int r10) {
        this.mFlexLines.clear();
        this.mFlexLinesResult.reset();
        this.mFlexboxHelper.calculateHorizontalFlexLines(this.mFlexLinesResult, r9, r10);
        this.mFlexLines = this.mFlexLinesResult.mFlexLines;
        this.mFlexboxHelper.determineMainSize(r9, r10);
        if (this.mAlignItems != 3) goto L22;
        Iterator<FlexLine> r0 = this.mFlexLines.iterator();
    L6:
        if (r0.hasNext() == false) goto L22;
        FlexLine r1 = r0.next();
        int r2 = Integer.MIN_VALUE;
        int r3 = 0;
    L9:
        if (r3 >= r1.mItemCount) goto L21;
        View r4 = getReorderedChildAt(r1.mFirstIndex + r3);
        if (r4 == null) goto L20;
        if (r4.getVisibility() == 8) goto L20;
        LayoutParams r5 = (LayoutParams) r4.getLayoutParams();
        if (this.mFlexWrap == 2) goto L18;
        int r6 = Math.max(r1.mMaxBaseline - r4.getBaseline(), ((ViewGroup.MarginLayoutParams) r5).topMargin);
        int r7 = (r4.getMeasuredHeight() + r6) + ((ViewGroup.MarginLayoutParams) r5).bottomMargin;
    L19:
        r2 = Math.max(r2, r7);
        goto L20
    L18:
        int r8 = Math.max((r1.mMaxBaseline - r4.getMeasuredHeight()) + r4.getBaseline(), ((ViewGroup.MarginLayoutParams) r5).bottomMargin);
        r7 = (r4.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) r5).topMargin) + r8;
    L20:
        r3 = r3 + 1;
        goto L9
    L21:
        r1.mCrossSize = r2;
    L22:
        this.mFlexboxHelper.determineCrossSize(r9, r10, getPaddingTop() + getPaddingBottom());
        this.mFlexboxHelper.stretchViews();
        setMeasuredDimensionForFlex(this.mFlexDirection, r9, r10, this.mFlexLinesResult.mChildState);
    }

    private void measureVertical(int r4, int r5) {
        this.mFlexLines.clear();
        this.mFlexLinesResult.reset();
        this.mFlexboxHelper.calculateVerticalFlexLines(this.mFlexLinesResult, r4, r5);
        this.mFlexLines = this.mFlexLinesResult.mFlexLines;
        this.mFlexboxHelper.determineMainSize(r4, r5);
        this.mFlexboxHelper.determineCrossSize(r4, r5, getPaddingLeft() + getPaddingRight());
        this.mFlexboxHelper.stretchViews();
        setMeasuredDimensionForFlex(this.mFlexDirection, r4, r5, this.mFlexLinesResult.mChildState);
    }

    private void setMeasuredDimensionForFlex(int r9, int r10, int r11, int r12) {
        int r0 = View.MeasureSpec.getMode(r10);
        int r1 = View.MeasureSpec.getSize(r10);
        int r2 = View.MeasureSpec.getMode(r11);
        int r3 = View.MeasureSpec.getSize(r11);
        if (r9 != 0) goto L5;
    L14:
        int r13 = (getSumOfCrossSize() + getPaddingTop()) + getPaddingBottom();
        int r4 = getLargestMainSize();
    L16:
        if (r0 == Integer.MIN_VALUE) goto L25;
        if (r0 == 0) goto L24;
        if (r0 != 1073741824) goto L23;
        if (r1 >= r4) goto L21;
    L20:
        r12 = View.combineMeasuredStates(r12, 16777216);
    L21:
        int r14 = View.resolveSizeAndState(r1, r10, r12);
    L29:
        if (r2 == Integer.MIN_VALUE) goto L38;
        if (r2 == 0) goto L37;
        if (r2 != 1073741824) goto L36;
        if (r3 >= r13) goto L34;
    L33:
        r12 = View.combineMeasuredStates(r12, 256);
    L34:
        int r15 = View.resolveSizeAndState(r3, r11, r12);
    L41:
        setMeasuredDimension(r14, r15);
        return;
    L36:
        throw new IllegalStateException("Unknown height mode is set: " + r2);
    L37:
        r15 = View.resolveSizeAndState(r13, r11, r12);
        goto L41
    L38:
        if (r3 < r13) goto L33;
        r3 = r13;
        goto L34
    L23:
        throw new IllegalStateException("Unknown width mode is set: " + r0);
    L24:
        r14 = View.resolveSizeAndState(r4, r10, r12);
        goto L29
    L25:
        if (r1 < r4) goto L20;
        r1 = r4;
        goto L21
    L5:
        if (r9 == 1) goto L14;
        if (r9 != 2) goto L9;
    L13:
        r13 = getLargestMainSize();
        r4 = (getSumOfCrossSize() + getPaddingLeft()) + getPaddingRight();
        goto L16
    L9:
        if (r9 == 3) goto L13;
        throw new IllegalArgumentException("Invalid flex direction: " + r9);
    }

    private void setWillNotDrawFlag() {
        if (this.mDividerDrawableHorizontal == null) goto L5;
    L7:
        boolean r0 = false;
    L8:
        setWillNotDraw(r0);
        return;
    L5:
        if (this.mDividerDrawableVertical != null) goto L7;
        r0 = true;
        goto L8
    }

    @Override // android.view.ViewGroup
    public void addView(View r3, int r4, ViewGroup.LayoutParams r5) {
        if (this.mOrderCache != null) goto L5;
        this.mOrderCache = new SparseIntArray(getChildCount());
    L5:
        this.mReorderedIndices = this.mFlexboxHelper.createReorderedIndices(r3, r4, r5, this.mOrderCache);
        super.addView(r3, r4, r5);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams r1) {
        return r1 instanceof LayoutParams;
    }

    @Override // android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(AttributeSet r1) {
        return generateLayoutParams(r1);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams r2) {
        if ((r2 instanceof LayoutParams) == false) goto L7;
        return new LayoutParams((LayoutParams) r2);
    L7:
        if ((r2 instanceof ViewGroup.MarginLayoutParams) == false) goto L11;
        return new LayoutParams((ViewGroup.MarginLayoutParams) r2);
    L11:
        return new LayoutParams(r2);
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet r3) {
        return new LayoutParams(getContext(), r3);
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getAlignContent() {
        return this.mAlignContent;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getAlignItems() {
        return this.mAlignItems;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getChildHeightMeasureSpec(int r1, int r2, int r3) {
        return ViewGroup.getChildMeasureSpec(r1, r2, r3);
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getChildWidthMeasureSpec(int r1, int r2, int r3) {
        return ViewGroup.getChildMeasureSpec(r1, r2, r3);
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getDecorationLengthCrossAxis(View r1) {
        return 0;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getDecorationLengthMainAxis(View r2, int r3, int r4) {
        int r0 = 0;
        if (isMainAxisDirectionHorizontal() == false) goto L11;
        if (hasDividerBeforeChildAtAlongMainAxis(r3, r4) == false) goto L8;
        r0 = 0 + this.mDividerVerticalWidth;
    L8:
        if ((this.mShowDividerVertical & 4) <= 0) goto L18;
        int r5 = this.mDividerVerticalWidth;
    L17:
        return r0 + r5;
    L18:
        return r0;
    L11:
        if (hasDividerBeforeChildAtAlongMainAxis(r3, r4) == false) goto L14;
        r0 = 0 + this.mDividerHorizontalHeight;
    L14:
        if ((this.mShowDividerHorizontal & 4) <= 0) goto L19;
        r5 = this.mDividerHorizontalHeight;
        goto L17
    L19:
        return r0;
    }

    @Nullable
    public Drawable getDividerDrawableHorizontal() {
        return this.mDividerDrawableHorizontal;
    }

    @Nullable
    public Drawable getDividerDrawableVertical() {
        return this.mDividerDrawableVertical;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getFlexDirection() {
        return this.mFlexDirection;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public View getFlexItemAt(int r1) {
        return getChildAt(r1);
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getFlexItemCount() {
        return getChildCount();
    }

    @Override // com.google.android.flexbox.FlexContainer
    public List<FlexLine> getFlexLines() {
        ArrayList r0 = new ArrayList(this.mFlexLines.size());
        Iterator<FlexLine> r1 = this.mFlexLines.iterator();
    L4:
        if (r1.hasNext() == false) goto L9;
        FlexLine r2 = r1.next();
        if (r2.getItemCountNotGone() == 0) goto L4;
        r0.add(r2);
        goto L4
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
        Iterator<FlexLine> r0 = this.mFlexLines.iterator();
        int r1 = Integer.MIN_VALUE;
    L4:
        if (r0.hasNext() == false) goto L6;
        r1 = Math.max(r1, r0.next().mMainSize);
        goto L4
    L6:
        return r1;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getMaxLine() {
        return this.mMaxLine;
    }

    public View getReorderedChildAt(int r3) {
        if (r3 < 0) goto L8;
        int[] r0 = this.mReorderedIndices;
        if (r3 < r0.length) goto L7;
        return null;
    L7:
        return getChildAt(r0[r3]);
    L8:
        return null;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public View getReorderedFlexItemAt(int r1) {
        return getReorderedChildAt(r1);
    }

    public int getShowDividerHorizontal() {
        return this.mShowDividerHorizontal;
    }

    public int getShowDividerVertical() {
        return this.mShowDividerVertical;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getSumOfCrossSize() {
        int r0 = this.mFlexLines.size();
        int r1 = 0;
        int r2 = 0;
    L3:
        if (r1 >= r0) goto L19;
        FlexLine r3 = this.mFlexLines.get(r1);
        if (hasDividerBeforeFlexLine(r1) == false) goto L12;
        if (isMainAxisDirectionHorizontal() == false) goto L9;
        int r4 = this.mDividerHorizontalHeight;
    L10:
        r2 = r2 + r4;
        goto L12
    L9:
        r4 = this.mDividerVerticalWidth;
    L12:
        if (hasEndDividerAfterFlexLine(r1) == false) goto L18;
        if (isMainAxisDirectionHorizontal() == false) goto L16;
        int r5 = this.mDividerHorizontalHeight;
    L17:
        r2 = r2 + r5;
        goto L18
    L16:
        r5 = this.mDividerVerticalWidth;
    L18:
        r2 = r2 + r3.mCrossSize;
        r1 = r1 + 1;
        goto L3
    L19:
        return r2;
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

    @Override // android.view.View
    protected void onDraw(Canvas r7) {
        if (this.mDividerDrawableVertical != null) goto L8;
        if (this.mDividerDrawableHorizontal != null) goto L8;
        return;
    L8:
        if (this.mShowDividerHorizontal == 0) goto L10;
    L12:
        int r0 = ViewCompat.G(this);
        int r1 = this.mFlexDirection;
        boolean r3 = false;
        boolean r4 = true;
        if (r1 == 0) goto L38;
        if (r1 == 1) goto L32;
        if (r1 != 2) goto L17;
        if (r0 == 1) goto L29;
        r4 = false;
    L29:
        if (this.mFlexWrap != 2) goto L31;
        r4 = !r4;
    L31:
        drawDividersVertical(r7, r4, false);
        return;
    L17:
        if (r1 != 3) goto L48;
        if (r0 != 1) goto L22;
        r3 = true;
    L22:
        if (this.mFlexWrap != 2) goto L24;
        r3 = !r3;
    L24:
        drawDividersVertical(r7, r3, true);
        return;
    L48:
        return;
    L32:
        if (r0 == 1) goto L34;
        boolean r2 = true;
    L36:
        if (this.mFlexWrap == 2) goto L43;
    L44:
        drawDividersHorizontal(r7, r2, r3);
        return;
    L43:
        r3 = true;
        goto L44
    L34:
        r2 = false;
        goto L36
    L38:
        if (r0 != 1) goto L40;
        r2 = true;
    L42:
        if (this.mFlexWrap != 2) goto L44;
    L40:
        r2 = false;
        goto L42
    L10:
        if (this.mShowDividerVertical != 0) goto L12;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r8, int r9, int r10, int r11, int r12) {
        int r0 = ViewCompat.G(this);
        int r1 = this.mFlexDirection;
        boolean r2 = false;
        if (r1 == 0) goto L28;
        if (r1 != 1) goto L6;
        if (r0 != 1) goto L29;
    L30:
        boolean r3 = false;
    L31:
        layoutHorizontal(r3, r9, r10, r11, r12);
        return;
    L29:
        r3 = true;
        goto L31
    L6:
        if (r1 != 2) goto L8;
        if (r0 != 1) goto L21;
        r2 = true;
    L21:
        if (this.mFlexWrap != 2) goto L23;
        boolean r4 = !r2;
    L24:
        boolean r5 = false;
    L25:
        layoutVertical(r4, r5, r9, r10, r11, r12);
        return;
    L23:
        r4 = r2;
        goto L24
    L8:
        if (r1 != 3) goto L17;
        if (r0 != 1) goto L12;
        r2 = true;
    L12:
        if (this.mFlexWrap != 2) goto L14;
        r4 = !r2;
    L15:
        r5 = true;
        goto L25
    L14:
        r4 = r2;
        goto L15
    L17:
        throw new IllegalStateException("Invalid flex direction is set: " + this.mFlexDirection);
    L28:
        if (r0 != 1) goto L30;
        goto L29
    }

    @Override // android.view.View
    protected void onMeasure(int r3, int r4) {
        if (this.mOrderCache != null) goto L6;
        this.mOrderCache = new SparseIntArray(getChildCount());
    L6:
        if (this.mFlexboxHelper.isOrderChangedFromLastMeasurement(this.mOrderCache) == false) goto L8;
        this.mReorderedIndices = this.mFlexboxHelper.createReorderedIndices(this.mOrderCache);
    L8:
        int r0 = this.mFlexDirection;
        if (r0 != 0) goto L11;
    L20:
        measureHorizontal(r3, r4);
        return;
    L11:
        if (r0 == 1) goto L20;
        if (r0 != 2) goto L15;
    L19:
        measureVertical(r3, r4);
        return;
    L15:
        if (r0 == 3) goto L19;
        throw new IllegalStateException("Invalid value for the flex direction is set: " + this.mFlexDirection);
    }

    @Override // com.google.android.flexbox.FlexContainer
    public void onNewFlexItemAdded(View r1, int r2, int r3, FlexLine r4) {
        if (hasDividerBeforeChildAtAlongMainAxis(r2, r3) == true) goto L5;
        return;
    L5:
        if (isMainAxisDirectionHorizontal() == false) goto L7;
        int r5 = r4.mMainSize;
        int r6 = this.mDividerVerticalWidth;
    L8:
        r4.mMainSize = r5 + r6;
        r4.mDividerLengthInMainSize += r6;
        return;
    L7:
        r5 = r4.mMainSize;
        r6 = this.mDividerHorizontalHeight;
        goto L8
    }

    @Override // com.google.android.flexbox.FlexContainer
    public void onNewFlexLineAdded(FlexLine r3) {
        if (isMainAxisDirectionHorizontal() == false) goto L8;
        if ((this.mShowDividerVertical & 4) <= 0) goto L12;
        int r0 = r3.mMainSize;
        int r1 = this.mDividerVerticalWidth;
    L10:
        r3.mMainSize = r0 + r1;
        r3.mDividerLengthInMainSize += r1;
        return;
    L12:
        return;
    L8:
        if ((this.mShowDividerHorizontal & 4) <= 0) goto L13;
        r0 = r3.mMainSize;
        r1 = this.mDividerHorizontalHeight;
        goto L10
    }

    @Override // com.google.android.flexbox.FlexContainer
    public void setAlignContent(int r2) {
        if (this.mAlignContent == r2) goto L6;
        this.mAlignContent = r2;
        requestLayout();
        return;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public void setAlignItems(int r2) {
        if (this.mAlignItems == r2) goto L6;
        this.mAlignItems = r2;
        requestLayout();
        return;
    }

    public void setDividerDrawable(Drawable r1) {
        setDividerDrawableHorizontal(r1);
        setDividerDrawableVertical(r1);
    }

    public void setDividerDrawableHorizontal(@Nullable Drawable r2) {
        if (r2 != this.mDividerDrawableHorizontal) goto L5;
        return;
    L5:
        this.mDividerDrawableHorizontal = r2;
        if (r2 == null) goto L8;
        int r3 = r2.getIntrinsicHeight();
    L9:
        this.mDividerHorizontalHeight = r3;
        setWillNotDrawFlag();
        requestLayout();
        return;
    L8:
        r3 = 0;
        goto L9
    }

    public void setDividerDrawableVertical(@Nullable Drawable r2) {
        if (r2 != this.mDividerDrawableVertical) goto L5;
        return;
    L5:
        this.mDividerDrawableVertical = r2;
        if (r2 == null) goto L8;
        int r3 = r2.getIntrinsicWidth();
    L9:
        this.mDividerVerticalWidth = r3;
        setWillNotDrawFlag();
        requestLayout();
        return;
    L8:
        r3 = 0;
        goto L9
    }

    @Override // com.google.android.flexbox.FlexContainer
    public void setFlexDirection(int r2) {
        if (this.mFlexDirection == r2) goto L6;
        this.mFlexDirection = r2;
        requestLayout();
        return;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public void setFlexLines(List<FlexLine> r1) {
        this.mFlexLines = r1;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public void setFlexWrap(int r2) {
        if (this.mFlexWrap == r2) goto L6;
        this.mFlexWrap = r2;
        requestLayout();
        return;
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

    public void setShowDivider(int r1) {
        setShowDividerVertical(r1);
        setShowDividerHorizontal(r1);
    }

    public void setShowDividerHorizontal(int r2) {
        if (r2 == this.mShowDividerHorizontal) goto L6;
        this.mShowDividerHorizontal = r2;
        requestLayout();
        return;
    }

    public void setShowDividerVertical(int r2) {
        if (r2 == this.mShowDividerVertical) goto L6;
        this.mShowDividerVertical = r2;
        requestLayout();
        return;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public void updateViewCache(int r1, View r2) {
    }
}
