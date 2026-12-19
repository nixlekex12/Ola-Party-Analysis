package com.google.android.flexbox;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.u;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class FlexboxHelper {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private boolean[] mChildrenFrozen;
    private final FlexContainer mFlexContainer;

    @Nullable
    int[] mIndexToFlexLine;

    @Nullable
    long[] mMeasureSpecCache;

    @Nullable
    private long[] mMeasuredSizeCache;

    /* JADX INFO: renamed from: com.google.android.flexbox.FlexboxHelper$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static class FlexLinesResult {
        int mChildState;
        List<FlexLine> mFlexLines;

        FlexLinesResult() {
        }

        void reset() {
            this.mFlexLines = null;
            this.mChildState = 0;
        }
    }

    private static class Order implements Comparable<Order> {
        int index;
        int order;

        private Order() {
        }

        /* synthetic */ Order(AnonymousClass1 r1) {
            this();
        }

        /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
        public int compareTo2(@NonNull Order r3) {
            int r0 = this.order;
            int r1 = r3.order;
            if (r0 == r1) goto L7;
            return r0 - r1;
        L7:
            return this.index - r3.index;
        }

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(@NonNull Order r1) {
            return compareTo2(r1);
        }

        public String toString() {
            return "Order{order=" + this.order + ", index=" + this.index + '}';
        }
    }

    static {
    }

    FlexboxHelper(FlexContainer r1) {
        this.mFlexContainer = r1;
    }

    private void addFlexLine(List<FlexLine> r1, FlexLine r2, int r3, int r4) {
        r2.mSumCrossSizeBefore = r4;
        this.mFlexContainer.onNewFlexLineAdded(r2);
        r2.mLastIndex = r3;
        r1.add(r2);
    }

    private void checkSizeConstraints(View r7, int r8) {
        FlexItem r0 = (FlexItem) r7.getLayoutParams();
        int r1 = r7.getMeasuredWidth();
        int r2 = r7.getMeasuredHeight();
        boolean r4 = true;
        if (r1 >= r0.getMinWidth()) goto L7;
        r1 = r0.getMinWidth();
    L5:
        boolean r3 = true;
    L11:
        if (r2 >= r0.getMinHeight()) goto L14;
        r2 = r0.getMinHeight();
    L17:
        if (r4 == false) goto L20;
        int r5 = View.MeasureSpec.makeMeasureSpec(r1, 1073741824);
        int r6 = View.MeasureSpec.makeMeasureSpec(r2, 1073741824);
        r7.measure(r5, r6);
        updateMeasureCache(r8, r5, r6, r7);
        this.mFlexContainer.updateViewCache(r8, r7);
        return;
    L20:
        return;
    L14:
        if (r2 <= r0.getMaxHeight()) goto L16;
        r2 = r0.getMaxHeight();
        goto L17
    L16:
        r4 = r3;
        goto L17
    L7:
        if (r1 <= r0.getMaxWidth()) goto L9;
        r1 = r0.getMaxWidth();
        goto L5
    L9:
        r3 = false;
        goto L11
    }

    private List<FlexLine> constructFlexLinesForAlignContentCenter(List<FlexLine> r4, int r5, int r6) {
        int r7 = (r5 - r6) / 2;
        ArrayList r8 = new ArrayList();
        FlexLine r0 = new FlexLine();
        r0.mCrossSize = r7;
        int r9 = r4.size();
        int r1 = 0;
    L3:
        if (r1 >= r9) goto L10;
        if (r1 != 0) goto L6;
        r8.add(r0);
    L6:
        r8.add(r4.get(r1));
        if (r1 != (r4.size() - 1)) goto L9;
        r8.add(r0);
    L9:
        r1 = r1 + 1;
        goto L3
    L10:
        return r8;
    }

    @NonNull
    private List<Order> createOrders(int r6) {
        ArrayList r0 = new ArrayList(r6);
        int r1 = 0;
    L3:
        if (r1 >= r6) goto L5;
        FlexItem r2 = (FlexItem) this.mFlexContainer.getFlexItemAt(r1).getLayoutParams();
        Order r3 = new Order(null);
        r3.order = r2.getOrder();
        r3.index = r1;
        r0.add(r3);
        r1 = r1 + 1;
        goto L3
    L5:
        return r0;
    }

    private void ensureChildrenFrozen(int r3) {
        boolean[] r0 = this.mChildrenFrozen;
        if (r0 != null) goto L9;
        if (r3 >= 10) goto L7;
        r3 = 10;
    L7:
        this.mChildrenFrozen = new boolean[r3];
        return;
    L9:
        if (r0.length >= r3) goto L14;
        int r1 = r0.length * 2;
        if (r1 < r3) goto L13;
        r3 = r1;
    L13:
        this.mChildrenFrozen = new boolean[r3];
        return;
    L14:
        Arrays.fill(r0, false);
    }

    private void expandFlexItems(int r23, int r24, FlexLine r25, int r26, int r27, boolean r28) {
        float r0 = r25.mTotalFlexGrow;
        float r1 = 0.0f;
        if (r0 <= 0.0f) goto L86;
        int r2 = r25.mMainSize;
        if (r26 < r2) goto L89;
        float r5 = (r26 - r2) / r0;
        r25.mMainSize = r27 + r25.mDividerLengthInMainSize;
        if (r28 == true) goto L10;
        r25.mCrossSize = Integer.MIN_VALUE;
    L10:
        int r3 = 0;
        boolean r6 = false;
        int r8 = 0;
        float r9 = 0.0f;
    L12:
        if (r3 >= r25.mItemCount) goto L77;
        int r10 = r25.mFirstIndex + r3;
        View r11 = this.mFlexContainer.getReorderedFlexItemAt(r10);
        if (r11 != null) goto L16;
    L75:
        int r21 = r2;
    L76:
        r3 = r3 + 1;
        r2 = r21;
        r1 = 0.0f;
        goto L12
    L16:
        if (r11.getVisibility() == 8) goto L75;
        FlexItem r12 = (FlexItem) r11.getLayoutParams();
        int r13 = this.mFlexContainer.getFlexDirection();
        if (r13 == 0) goto L48;
        if (r13 == 1) goto L48;
        int r14 = r11.getMeasuredHeight();
        long[] r15 = this.mMeasuredSizeCache;
        if (r15 == null) goto L25;
        r14 = extractHigherInt(r15[r10]);
    L25:
        int r16 = r11.getMeasuredWidth();
        long[] r17 = this.mMeasuredSizeCache;
        if (r17 == null) goto L29;
        r16 = extractLowerInt(r17[r10]);
    L29:
        if (this.mChildrenFrozen[r10] == false) goto L31;
    L46:
        int r18 = r2;
    L47:
        int r4 = Math.max(r8, ((r16 + r12.getMarginLeft()) + r12.getMarginRight()) + this.mFlexContainer.getDecorationLengthCrossAxis(r11));
        r25.mMainSize += (r14 + r12.getMarginTop()) + r12.getMarginBottom();
        r21 = r18;
    L74:
        r25.mCrossSize = Math.max(r25.mCrossSize, r4);
        r8 = r4;
        goto L76
    L31:
        if (r12.getFlexGrow() <= r1) goto L46;
        float r19 = r14 + (r12.getFlexGrow() * r5);
        if (r3 != (r25.mItemCount - 1)) goto L35;
        r19 = r19 + r9;
        r9 = 0.0f;
    L35:
        int r110 = Math.round(r19);
        if (r110 <= r12.getMaxHeight()) goto L38;
        r110 = r12.getMaxHeight();
        this.mChildrenFrozen[r10] = true;
        r25.mTotalFlexGrow -= r12.getFlexGrow();
        r18 = r2;
        r6 = true;
    L45:
        int r7 = getChildWidthMeasureSpecInternal(r23, r12, r25.mSumCrossSizeBefore);
        int r111 = View.MeasureSpec.makeMeasureSpec(r110, 1073741824);
        r11.measure(r7, r111);
        r16 = r11.getMeasuredWidth();
        int r112 = r11.getMeasuredHeight();
        updateMeasureCache(r10, r7, r111, r11);
        this.mFlexContainer.updateViewCache(r10, r11);
        r14 = r112;
        goto L47
    L38:
        r9 = r9 + (r19 - r110);
        r18 = r2;
        double r20 = r9;
        if (r20 <= 1.0d) goto L43;
        r110 = r110 + 1;
        double r22 = r20 - 1.0d;
    L41:
        r9 = (float) r22;
        goto L45
    L43:
        if (r20 >= (-1.0d)) goto L45;
        r110 = r110 - 1;
        r22 = r20 + 1.0d;
    L48:
        int r113 = r2;
        int r29 = r11.getMeasuredWidth();
        long[] r114 = this.mMeasuredSizeCache;
        if (r114 == null) goto L51;
        r29 = extractLowerInt(r114[r10]);
    L51:
        int r30 = r11.getMeasuredHeight();
        long[] r115 = this.mMeasuredSizeCache;
        r21 = r113;
        if (r115 == null) goto L55;
        r30 = extractHigherInt(r115[r10]);
    L55:
        if (this.mChildrenFrozen[r10] == true) goto L73;
        if (r12.getFlexGrow() <= 0.0f) goto L73;
        float r31 = r29 + (r12.getFlexGrow() * r5);
        if (r3 != (r25.mItemCount - 1)) goto L61;
        r31 = r31 + r9;
        r9 = 0.0f;
    L61:
        int r32 = Math.round(r31);
        if (r32 <= r12.getMaxWidth()) goto L64;
        r32 = r12.getMaxWidth();
        this.mChildrenFrozen[r10] = true;
        r25.mTotalFlexGrow -= r12.getFlexGrow();
        r6 = true;
    L71:
        int r33 = getChildHeightMeasureSpecInternal(r24, r12, r25.mSumCrossSizeBefore);
        int r34 = View.MeasureSpec.makeMeasureSpec(r32, 1073741824);
        r11.measure(r34, r33);
        int r116 = r11.getMeasuredWidth();
        int r117 = r11.getMeasuredHeight();
        updateMeasureCache(r10, r34, r33, r11);
        this.mFlexContainer.updateViewCache(r10, r11);
        r29 = r116;
        r30 = r117;
        goto L73
    L64:
        r9 = r9 + (r31 - r32);
        double r118 = r9;
        if (r118 <= 1.0d) goto L69;
        r32 = r32 + 1;
        double r119 = r118 - 1.0d;
    L67:
        r9 = (float) r119;
        goto L71
    L69:
        if (r118 >= (-1.0d)) goto L71;
        r32 = r32 - 1;
        r119 = r118 + 1.0d;
    L73:
        int r35 = Math.max(r8, ((r30 + r12.getMarginTop()) + r12.getMarginBottom()) + this.mFlexContainer.getDecorationLengthCrossAxis(r11));
        r25.mMainSize += (r29 + r12.getMarginLeft()) + r12.getMarginRight();
        r4 = r35;
        goto L74
    L77:
        int r210 = r2;
        if (r6 == true) goto L80;
        return;
    L80:
        if (r210 == r25.mMainSize) goto L88;
        expandFlexItems(r23, r24, r25, r26, r27, true);
        return;
    L88:
        return;
    L89:
        return;
    }

    private int getChildHeightMeasureSpecInternal(int r4, FlexItem r5, int r6) {
        FlexContainer r0 = this.mFlexContainer;
        int r7 = r0.getChildHeightMeasureSpec(r4, (((r0.getPaddingTop() + this.mFlexContainer.getPaddingBottom()) + r5.getMarginTop()) + r5.getMarginBottom()) + r6, r5.getHeight());
        int r8 = View.MeasureSpec.getSize(r7);
        if (r8 <= r5.getMaxHeight()) goto L7;
        int r9 = r5.getMaxHeight();
    L9:
        return View.MeasureSpec.makeMeasureSpec(r9, View.MeasureSpec.getMode(r7));
    L7:
        if (r8 >= r5.getMinHeight()) goto L10;
        r9 = r5.getMinHeight();
        goto L9
    L10:
        return r7;
    }

    private int getChildWidthMeasureSpecInternal(int r4, FlexItem r5, int r6) {
        FlexContainer r0 = this.mFlexContainer;
        int r7 = r0.getChildWidthMeasureSpec(r4, (((r0.getPaddingLeft() + this.mFlexContainer.getPaddingRight()) + r5.getMarginLeft()) + r5.getMarginRight()) + r6, r5.getWidth());
        int r8 = View.MeasureSpec.getSize(r7);
        if (r8 <= r5.getMaxWidth()) goto L7;
        int r9 = r5.getMaxWidth();
    L9:
        return View.MeasureSpec.makeMeasureSpec(r9, View.MeasureSpec.getMode(r7));
    L7:
        if (r8 >= r5.getMinWidth()) goto L10;
        r9 = r5.getMinWidth();
        goto L9
    L10:
        return r7;
    }

    private int getFlexItemMarginEndCross(FlexItem r1, boolean r2) {
        if (r2 == false) goto L6;
        return r1.getMarginBottom();
    L6:
        return r1.getMarginRight();
    }

    private int getFlexItemMarginEndMain(FlexItem r1, boolean r2) {
        if (r2 == false) goto L6;
        return r1.getMarginRight();
    L6:
        return r1.getMarginBottom();
    }

    private int getFlexItemMarginStartCross(FlexItem r1, boolean r2) {
        if (r2 == false) goto L6;
        return r1.getMarginTop();
    L6:
        return r1.getMarginLeft();
    }

    private int getFlexItemMarginStartMain(FlexItem r1, boolean r2) {
        if (r2 == false) goto L6;
        return r1.getMarginLeft();
    L6:
        return r1.getMarginTop();
    }

    private int getFlexItemSizeCross(FlexItem r1, boolean r2) {
        if (r2 == false) goto L6;
        return r1.getHeight();
    L6:
        return r1.getWidth();
    }

    private int getFlexItemSizeMain(FlexItem r1, boolean r2) {
        if (r2 == false) goto L6;
        return r1.getWidth();
    L6:
        return r1.getHeight();
    }

    private int getPaddingEndCross(boolean r1) {
        if (r1 == false) goto L6;
        return this.mFlexContainer.getPaddingBottom();
    L6:
        return this.mFlexContainer.getPaddingEnd();
    }

    private int getPaddingEndMain(boolean r1) {
        if (r1 == false) goto L6;
        return this.mFlexContainer.getPaddingEnd();
    L6:
        return this.mFlexContainer.getPaddingBottom();
    }

    private int getPaddingStartCross(boolean r1) {
        if (r1 == false) goto L6;
        return this.mFlexContainer.getPaddingTop();
    L6:
        return this.mFlexContainer.getPaddingStart();
    }

    private int getPaddingStartMain(boolean r1) {
        if (r1 == false) goto L6;
        return this.mFlexContainer.getPaddingStart();
    L6:
        return this.mFlexContainer.getPaddingTop();
    }

    private int getViewMeasuredSizeCross(View r1, boolean r2) {
        if (r2 == false) goto L6;
        return r1.getMeasuredHeight();
    L6:
        return r1.getMeasuredWidth();
    }

    private int getViewMeasuredSizeMain(View r1, boolean r2) {
        if (r2 == false) goto L6;
        return r1.getMeasuredWidth();
    L6:
        return r1.getMeasuredHeight();
    }

    private boolean isLastFlexItem(int r2, int r3, FlexLine r4) {
        if (r2 == (r3 - 1)) goto L5;
    L7:
        return false;
    L5:
        if (r4.getItemCountNotGone() == 0) goto L7;
        return true;
    }

    private boolean isWrapRequired(View r3, int r4, int r5, int r6, int r7, FlexItem r8, int r9, int r10, int r11) {
        if (this.mFlexContainer.getFlexWrap() != 0) goto L6;
        return false;
    L6:
        if (r8.isWrapBefore() == false) goto L8;
        return true;
    L8:
        if (r4 != 0) goto L10;
        return false;
    L10:
        int r12 = this.mFlexContainer.getMaxLine();
        if (r12 != (-1)) goto L13;
    L15:
        int r13 = this.mFlexContainer.getDecorationLengthMainAxis(r3, r9, r10);
        if (r13 <= 0) goto L19;
        r7 = r7 + r13;
    L19:
        if (r5 >= (r6 + r7)) goto L22;
        return true;
    L22:
        return false;
    L13:
        if (r12 > (r11 + 1)) goto L15;
        return false;
    }

    private void shrinkFlexItems(int r22, int r23, FlexLine r24, int r25, int r26, boolean r27) {
        int r0 = r24.mMainSize;
        float r1 = r24.mTotalFlexShrink;
        float r2 = 0.0f;
        if (r1 <= 0.0f) goto L83;
        if (r25 > r0) goto L86;
        float r5 = (r0 - r25) / r1;
        r24.mMainSize = r26 + r24.mDividerLengthInMainSize;
        if (r27 == true) goto L9;
        r24.mCrossSize = Integer.MIN_VALUE;
    L9:
        int r3 = 0;
        boolean r6 = false;
        int r8 = 0;
        float r9 = 0.0f;
    L11:
        if (r3 >= r24.mItemCount) goto L74;
        int r10 = r24.mFirstIndex + r3;
        View r11 = this.mFlexContainer.getReorderedFlexItemAt(r10);
        if (r11 != null) goto L15;
    L72:
        int r4 = r0;
        int r15 = r3;
    L73:
        r3 = r15 + 1;
        r0 = r4;
        r2 = 0.0f;
        goto L11
    L15:
        if (r11.getVisibility() == 8) goto L72;
        FlexItem r12 = (FlexItem) r11.getLayoutParams();
        int r13 = this.mFlexContainer.getFlexDirection();
        if (r13 == 0) goto L46;
        if (r13 == 1) goto L46;
        int r14 = r11.getMeasuredHeight();
        long[] r16 = this.mMeasuredSizeCache;
        if (r16 == null) goto L24;
        r14 = extractHigherInt(r16[r10]);
    L24:
        int r17 = r11.getMeasuredWidth();
        long[] r18 = this.mMeasuredSizeCache;
        if (r18 == null) goto L28;
        r17 = extractLowerInt(r18[r10]);
    L28:
        if (this.mChildrenFrozen[r10] == false) goto L30;
    L44:
        r4 = r0;
        r15 = r3;
    L45:
        int r7 = Math.max(r8, ((r17 + r12.getMarginLeft()) + r12.getMarginRight()) + this.mFlexContainer.getDecorationLengthCrossAxis(r11));
        r24.mMainSize += (r14 + r12.getMarginTop()) + r12.getMarginBottom();
    L71:
        r24.mCrossSize = Math.max(r24.mCrossSize, r7);
        r8 = r7;
        goto L73
    L30:
        if (r12.getFlexShrink() <= r2) goto L44;
        float r19 = r14 - (r12.getFlexShrink() * r5);
        if (r3 != (r24.mItemCount - 1)) goto L34;
        r19 = r19 + r9;
        r9 = 0.0f;
    L34:
        int r110 = Math.round(r19);
        if (r110 >= r12.getMinHeight()) goto L37;
        r110 = r12.getMinHeight();
        this.mChildrenFrozen[r10] = true;
        r24.mTotalFlexShrink -= r12.getFlexShrink();
        r4 = r0;
        r15 = r3;
        r6 = true;
    L43:
        int r20 = getChildWidthMeasureSpecInternal(r22, r12, r24.mSumCrossSizeBefore);
        int r111 = View.MeasureSpec.makeMeasureSpec(r110, 1073741824);
        r11.measure(r20, r111);
        r17 = r11.getMeasuredWidth();
        int r112 = r11.getMeasuredHeight();
        updateMeasureCache(r10, r20, r111, r11);
        this.mFlexContainer.updateViewCache(r10, r11);
        r14 = r112;
        goto L45
    L37:
        r9 = r9 + (r19 - r110);
        r4 = r0;
        r15 = r3;
        double r21 = r9;
        if (r21 <= 1.0d) goto L41;
        r110 = r110 + 1;
        r9 = r9 - 1.0f;
        goto L43
    L41:
        if (r21 >= (-1.0d)) goto L43;
        r110 = r110 - 1;
        r9 = r9 + 1.0f;
    L46:
        r4 = r0;
        int r113 = r3;
        int r28 = r11.getMeasuredWidth();
        long[] r114 = this.mMeasuredSizeCache;
        if (r114 == null) goto L49;
        r28 = extractLowerInt(r114[r10]);
    L49:
        int r29 = r11.getMeasuredHeight();
        long[] r115 = this.mMeasuredSizeCache;
        if (r115 == null) goto L53;
        r29 = extractHigherInt(r115[r10]);
    L53:
        if (this.mChildrenFrozen[r10] == false) goto L55;
    L69:
        r15 = r113;
    L70:
        int r30 = Math.max(r8, ((r29 + r12.getMarginTop()) + r12.getMarginBottom()) + this.mFlexContainer.getDecorationLengthCrossAxis(r11));
        r24.mMainSize += (r28 + r12.getMarginLeft()) + r12.getMarginRight();
        r7 = r30;
        goto L71
    L55:
        if (r12.getFlexShrink() <= 0.0f) goto L69;
        float r31 = r28 - (r12.getFlexShrink() * r5);
        r15 = r113;
        if (r15 != (r24.mItemCount - 1)) goto L59;
        r31 = r31 + r9;
        r9 = 0.0f;
    L59:
        int r32 = Math.round(r31);
        if (r32 >= r12.getMinWidth()) goto L62;
        r32 = r12.getMinWidth();
        this.mChildrenFrozen[r10] = true;
        r24.mTotalFlexShrink -= r12.getFlexShrink();
        r6 = true;
    L68:
        int r33 = getChildHeightMeasureSpecInternal(r23, r12, r24.mSumCrossSizeBefore);
        int r34 = View.MeasureSpec.makeMeasureSpec(r32, 1073741824);
        r11.measure(r34, r33);
        int r116 = r11.getMeasuredWidth();
        int r117 = r11.getMeasuredHeight();
        updateMeasureCache(r10, r34, r33, r11);
        this.mFlexContainer.updateViewCache(r10, r11);
        r28 = r116;
        r29 = r117;
        goto L70
    L62:
        r9 = r9 + (r31 - r32);
        double r118 = r9;
        if (r118 <= 1.0d) goto L66;
        r32 = r32 + 1;
        r9 = r9 - 1.0f;
        goto L68
    L66:
        if (r118 >= (-1.0d)) goto L68;
        r32 = r32 - 1;
        r9 = r9 + 1.0f;
        goto L68
    L74:
        int r35 = r0;
        if (r6 == true) goto L77;
        return;
    L77:
        if (r35 == r24.mMainSize) goto L85;
        shrinkFlexItems(r22, r23, r24, r25, r26, true);
        return;
    L85:
        return;
    L86:
        return;
    }

    private int[] sortOrdersIntoReorderedIndices(int r4, List<Order> r5, SparseIntArray r6) {
        Collections.sort(r5);
        r6.clear();
        int[] r7 = new int[r4];
        Iterator<Order> r8 = r5.iterator();
        int r0 = 0;
    L4:
        if (r8.hasNext() == false) goto L6;
        Order r1 = r8.next();
        int r2 = r1.index;
        r7[r0] = r2;
        r6.append(r2, r1.order);
        r0 = r0 + 1;
        goto L4
    L6:
        return r7;
    }

    private void stretchViewHorizontally(View r4, int r5, int r6) {
        FlexItem r0 = (FlexItem) r4.getLayoutParams();
        int r7 = Math.min(Math.max(((r5 - r0.getMarginLeft()) - r0.getMarginRight()) - this.mFlexContainer.getDecorationLengthCrossAxis(r4), r0.getMinWidth()), r0.getMaxWidth());
        long[] r1 = this.mMeasuredSizeCache;
        if (r1 == null) goto L5;
        int r2 = extractHigherInt(r1[r6]);
    L6:
        int r3 = View.MeasureSpec.makeMeasureSpec(r2, 1073741824);
        int r8 = View.MeasureSpec.makeMeasureSpec(r7, 1073741824);
        r4.measure(r8, r3);
        updateMeasureCache(r6, r8, r3, r4);
        this.mFlexContainer.updateViewCache(r6, r4);
        return;
    L5:
        r2 = r4.getMeasuredHeight();
        goto L6
    }

    private void stretchViewVertically(View r4, int r5, int r6) {
        FlexItem r0 = (FlexItem) r4.getLayoutParams();
        int r7 = Math.min(Math.max(((r5 - r0.getMarginTop()) - r0.getMarginBottom()) - this.mFlexContainer.getDecorationLengthCrossAxis(r4), r0.getMinHeight()), r0.getMaxHeight());
        long[] r1 = this.mMeasuredSizeCache;
        if (r1 == null) goto L5;
        int r2 = extractLowerInt(r1[r6]);
    L6:
        int r3 = View.MeasureSpec.makeMeasureSpec(r2, 1073741824);
        int r8 = View.MeasureSpec.makeMeasureSpec(r7, 1073741824);
        r4.measure(r3, r8);
        updateMeasureCache(r6, r3, r8, r4);
        this.mFlexContainer.updateViewCache(r6, r4);
        return;
    L5:
        r2 = r4.getMeasuredWidth();
        goto L6
    }

    private void updateMeasureCache(int r2, int r3, int r4, View r5) {
        long[] r0 = this.mMeasureSpecCache;
        if (r0 == null) goto L5;
        r0[r2] = makeCombinedLong(r3, r4);
    L5:
        long[] r6 = this.mMeasuredSizeCache;
        if (r6 == null) goto L9;
        r6[r2] = makeCombinedLong(r5.getMeasuredWidth(), r5.getMeasuredHeight());
        return;
    }

    void calculateFlexLines(FlexLinesResult r32, int r33, int r34, int r35, int r36, int r37, @Nullable List<FlexLine> r38) {
        int r13 = r34;
        int r14 = r37;
        boolean r15 = this.mFlexContainer.isMainAxisDirectionHorizontal();
        int r9 = View.MeasureSpec.getMode(r33);
        int r8 = View.MeasureSpec.getSize(r33);
        if (r38 != null) goto L5;
        List<FlexLine> r7 = new ArrayList();
    L6:
        r32.mFlexLines = r7;
        if (r14 != (-1)) goto L9;
        boolean r0 = true;
    L10:
        int r1 = getPaddingStartMain(r15);
        int r2 = getPaddingEndMain(r15);
        int r16 = getPaddingStartCross(r15);
        int r17 = getPaddingEndCross(r15);
        FlexLine r3 = new FlexLine();
        int r6 = r36;
        r3.mFirstIndex = r6;
        int r4 = r2 + r1;
        r3.mMainSize = r4;
        int r5 = this.mFlexContainer.getFlexItemCount();
        boolean r19 = r0;
        int r10 = 0;
        int r20 = 0;
        int r21 = 0;
        int r22 = Integer.MIN_VALUE;
    L11:
        if (r6 >= r5) goto L83;
        View r11 = this.mFlexContainer.getReorderedFlexItemAt(r6);
        if (r11 != null) goto L18;
        if (isLastFlexItem(r6, r5, r3) == false) goto L22;
    L16:
        addFlexLine(r7, r3, r6, r10);
    L22:
        r8 = r8;
        r9 = r9;
        int r12 = r13;
        int r18 = r14;
        List<FlexLine> r110 = r7;
        int r23 = r4;
        int r24 = r5;
    L82:
        r6 = r6 + 1;
        r5 = r24;
        r13 = r12;
        r4 = r23;
        r7 = r110;
        r9 = r9;
        r14 = r18;
        r8 = r8;
        goto L11
    L18:
        if (r11.getVisibility() != 8) goto L23;
        r3.mGoneItemCount++;
        r3.mItemCount++;
        if (isLastFlexItem(r6, r5, r3) == false) goto L22;
    L23:
        FlexItem r111 = (FlexItem) r11.getLayoutParams();
        int r25 = r5;
        if (r111.getAlignSelf() != 4) goto L26;
        r3.mIndicesAlignSelfStretch.add(Integer.valueOf(r6));
    L26:
        int r26 = getFlexItemSizeMain(r111, r15);
        if (r111.getFlexBasisPercent() != (-1.0f)) goto L29;
    L31:
        if (r15 == false) goto L33;
        int r27 = this.mFlexContainer.getChildWidthMeasureSpec(r33, (r4 + getFlexItemMarginStartMain(r111, true)) + getFlexItemMarginEndMain(r111, true), r26);
        int r28 = this.mFlexContainer.getChildHeightMeasureSpec(r13, (((r16 + r17) + getFlexItemMarginStartCross(r111, true)) + getFlexItemMarginEndCross(r111, true)) + r10, getFlexItemSizeCross(r111, true));
        r11.measure(r27, r28);
        updateMeasureCache(r6, r27, r28, r11);
        int r29 = r27;
    L34:
        this.mFlexContainer.updateViewCache(r6, r11);
        checkSizeConstraints(r11, r6);
        r20 = View.combineMeasuredStates(r20, r11.getMeasuredState());
        int r30 = r3.mMainSize;
        int r31 = r10;
        int r112 = r4;
        FlexLine r210 = r3;
        int r39 = r8;
        int r40 = r6;
        r110 = r7;
        int r310 = r29;
        if (isWrapRequired(r11, r9, r39, r30, getFlexItemMarginEndMain(r111, r15) + (getViewMeasuredSizeMain(r11, r15) + getFlexItemMarginStartMain(r111, r15)), r111, r40, r21, r7.size()) == true) goto L37;
        r12 = r34;
        View r41 = r11;
        r6 = r40;
        r3 = r210;
        r23 = r112;
        r3.mItemCount++;
        int r42 = r21 + 1;
        r10 = r31;
        int r43 = r22;
    L54:
        int[] r44 = this.mIndexToFlexLine;
        if (r44 == null) goto L57;
        r44[r6] = r110.size();
    L57:
        r3.mMainSize += (getViewMeasuredSizeMain(r41, r15) + getFlexItemMarginStartMain(r111, r15)) + getFlexItemMarginEndMain(r111, r15);
        r3.mTotalFlexGrow += r111.getFlexGrow();
        r3.mTotalFlexShrink += r111.getFlexShrink();
        this.mFlexContainer.onNewFlexItemAdded(r41, r6, r42, r3);
        int r45 = Math.max(r43, ((getViewMeasuredSizeCross(r41, r15) + getFlexItemMarginStartCross(r111, r15)) + getFlexItemMarginEndCross(r111, r15)) + this.mFlexContainer.getDecorationLengthCrossAxis(r41));
        r3.mCrossSize = Math.max(r3.mCrossSize, r45);
        if (r15 == true) goto L60;
    L64:
        r24 = r25;
        if (isLastFlexItem(r6, r24, r3) == false) goto L67;
        addFlexLine(r110, r3, r6, r10);
        r10 = r10 + r3.mCrossSize;
    L67:
        r18 = r37;
        if (r18 == (-1)) goto L78;
        if (r110.size() <= 0) goto L78;
        if (r110.get(r110.size() - 1).mLastIndex < r18) goto L78;
        if (r6 < r18) goto L78;
        if (r19 == true) goto L78;
        r10 = -r3.getCrossSize();
        r19 = true;
    L78:
        if (r10 <= r35) goto L81;
        if (r19 == false) goto L81;
        int r46 = r20;
    L84:
        r32.mChildState = r46;
        return;
    L81:
        r21 = r42;
        r22 = r45;
        goto L82
    L60:
        if (this.mFlexContainer.getFlexWrap() == 2) goto L62;
        int r47 = Math.max(r3.mMaxBaseline, r41.getBaseline() + r111.getMarginTop());
    L63:
        r3.mMaxBaseline = r47;
        goto L64
    L62:
        r47 = Math.max(r3.mMaxBaseline, (r41.getMeasuredHeight() - r41.getBaseline()) + r111.getMarginBottom());
        goto L63
    L37:
        if (r210.getItemCountNotGone() <= 0) goto L42;
        if (r40 <= 0) goto L40;
        int r48 = r40 - 1;
    L41:
        addFlexLine(r110, r210, r48, r31);
        r10 = r210.mCrossSize + r31;
    L43:
        if (r15 == true) goto L45;
        r12 = r34;
        r41 = r11;
        r6 = r40;
        if (r111.getWidth() != (-1)) goto L52;
        FlexContainer r49 = this.mFlexContainer;
        r41.measure(r49.getChildWidthMeasureSpec(r12, (((r49.getPaddingLeft() + this.mFlexContainer.getPaddingRight()) + r111.getMarginLeft()) + r111.getMarginRight()) + r10, r111.getWidth()), r310);
    L51:
        checkSizeConstraints(r41, r6);
    L52:
        r3 = new FlexLine();
        r3.mItemCount = 1;
        r23 = r112;
        r3.mMainSize = r23;
        r3.mFirstIndex = r6;
        r42 = 0;
        r43 = Integer.MIN_VALUE;
        goto L54
    L45:
        if (r111.getHeight() != (-1)) goto L47;
        FlexContainer r50 = this.mFlexContainer;
        r12 = r34;
        r6 = r40;
        r41 = r11;
        r41.measure(r310, r50.getChildHeightMeasureSpec(r12, (((r50.getPaddingTop() + this.mFlexContainer.getPaddingBottom()) + r111.getMarginTop()) + r111.getMarginBottom()) + r10, r111.getHeight()));
        goto L51
    L47:
        r12 = r34;
        r41 = r11;
        r6 = r40;
        goto L52
    L40:
        r48 = 0;
        goto L41
    L42:
        r10 = r31;
        goto L43
    L33:
        int r51 = this.mFlexContainer.getChildWidthMeasureSpec(r13, (((r16 + r17) + getFlexItemMarginStartCross(r111, false)) + getFlexItemMarginEndCross(r111, false)) + r10, getFlexItemSizeCross(r111, false));
        int r52 = this.mFlexContainer.getChildHeightMeasureSpec(r33, (getFlexItemMarginStartMain(r111, false) + r4) + getFlexItemMarginEndMain(r111, false), r26);
        r11.measure(r51, r52);
        updateMeasureCache(r6, r51, r52, r11);
        r29 = r52;
        goto L34
    L29:
        if (r9 != 1073741824) goto L31;
        r26 = Math.round(r8 * r111.getFlexBasisPercent());
        goto L31
    L83:
        r46 = r20;
        goto L84
    L9:
        r0 = false;
        goto L10
    L5:
        r7 = r38;
        goto L6
    }

    void calculateHorizontalFlexLines(FlexLinesResult r9, int r10, int r11) {
        calculateFlexLines(r9, r10, r11, Integer.MAX_VALUE, 0, -1, null);
    }

    void calculateHorizontalFlexLines(FlexLinesResult r9, int r10, int r11, int r12, int r13, @Nullable List<FlexLine> r14) {
        calculateFlexLines(r9, r10, r11, r12, r13, -1, r14);
    }

    void calculateHorizontalFlexLinesToIndex(FlexLinesResult r9, int r10, int r11, int r12, int r13, List<FlexLine> r14) {
        calculateFlexLines(r9, r10, r11, r12, 0, r13, r14);
    }

    void calculateVerticalFlexLines(FlexLinesResult r9, int r10, int r11) {
        calculateFlexLines(r9, r11, r10, Integer.MAX_VALUE, 0, -1, null);
    }

    void calculateVerticalFlexLines(FlexLinesResult r9, int r10, int r11, int r12, int r13, @Nullable List<FlexLine> r14) {
        calculateFlexLines(r9, r11, r10, r12, r13, -1, r14);
    }

    void calculateVerticalFlexLinesToIndex(FlexLinesResult r9, int r10, int r11, int r12, int r13, List<FlexLine> r14) {
        calculateFlexLines(r9, r11, r10, r12, 0, r13, r14);
    }

    void clearFlexLines(List<FlexLine> r4, int r5) {
        int r0 = this.mIndexToFlexLine[r5];
        if (r0 != (-1)) goto L5;
        r0 = 0;
    L5:
        int r2 = r4.size() - 1;
    L6:
        if (r2 < r0) goto L8;
        r4.remove(r2);
        r2 = r2 - 1;
        goto L6
    L8:
        int[] r6 = this.mIndexToFlexLine;
        int r1 = r6.length - 1;
        if (r5 <= r1) goto L11;
        Arrays.fill(r6, -1);
    L12:
        long[] r7 = this.mMeasureSpecCache;
        int r3 = r7.length - 1;
        if (r5 <= r3) goto L15;
        Arrays.fill(r7, 0);
        return;
    L15:
        Arrays.fill(r7, r5, r3, 0);
        return;
    L11:
        Arrays.fill(r6, r5, r1, -1);
        goto L12
    }

    int[] createReorderedIndices(SparseIntArray r3) {
        int r0 = this.mFlexContainer.getFlexItemCount();
        return sortOrdersIntoReorderedIndices(r0, createOrders(r0), r3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    int[] createReorderedIndices(View r5, int r6, ViewGroup.LayoutParams r7, SparseIntArray r8) {
        int r0 = this.mFlexContainer.getFlexItemCount();
        List<Order> r1 = createOrders(r0);
        Order r2 = new Order(null);
        if (r5 != null) goto L5;
    L7:
        r2.order = 1;
    L9:
        if (r6 == (-1)) goto L17;
        if (r6 == r0) goto L17;
        if (r6 >= this.mFlexContainer.getFlexItemCount()) goto L17;
        r2.index = r6;
    L15:
        if (r6 >= r0) goto L18;
        r1.get(r6).index++;
        r6 = r6 + 1;
    L18:
        r1.add(r2);
        return sortOrdersIntoReorderedIndices(r0 + 1, r1, r8);
    L17:
        r2.index = r0;
        goto L18
    L5:
        if ((r7 instanceof FlexItem) == false) goto L7;
        r2.order = ((FlexItem) r7).getOrder();
        goto L9
    }

    void determineCrossSize(int r13, int r14, int r15) {
        int r0 = this.mFlexContainer.getFlexDirection();
        if (r0 == 0) goto L11;
        if (r0 == 1) goto L11;
        if (r0 == 2) goto L10;
        if (r0 == 3) goto L10;
        throw new IllegalArgumentException("Invalid flex direction: " + r0);
    L10:
        int r16 = View.MeasureSpec.getMode(r13);
        int r17 = View.MeasureSpec.getSize(r13);
    L12:
        List<FlexLine> r1 = this.mFlexContainer.getFlexLinesInternal();
        if (r16 != 1073741824) goto L79;
        int r18 = this.mFlexContainer.getSumOfCrossSize() + r15;
        int r5 = 0;
        if (r1.size() != 1) goto L18;
        r1.get(0).mCrossSize = r17 - r15;
        return;
    L18:
        if (r1.size() < 2) goto L81;
        int r19 = this.mFlexContainer.getAlignContent();
        if (r19 == 1) goto L69;
        if (r19 != 2) goto L23;
    L68:
        this.mFlexContainer.setFlexLines(constructFlexLinesForAlignContentCenter(r1, r17, r18));
        return;
    L23:
        if (r19 != 3) goto L25;
        if (r18 >= r17) goto L86;
        float r110 = (r17 - r18) / (r1.size() - 1);
        ArrayList r111 = new ArrayList();
        int r112 = r1.size();
        float r2 = 0.0f;
    L52:
        if (r5 >= r112) goto L67;
        r111.add(r1.get(r5));
        if (r5 == (r1.size() - 1)) goto L66;
        FlexLine r8 = new FlexLine();
        if (r5 != (r1.size() - 2)) goto L58;
        r8.mCrossSize = Math.round(r2 + r110);
        r2 = 0.0f;
    L59:
        int r9 = r8.mCrossSize;
        r2 = r2 + (r110 - r9);
        if (r2 <= 1.0f) goto L63;
        r8.mCrossSize = r9 + 1;
        r2 = r2 - 1.0f;
    L65:
        r111.add(r8);
        goto L66
    L63:
        if (r2 >= (-1.0f)) goto L65;
        r8.mCrossSize = r9 - 1;
        r2 = r2 + 1.0f;
        goto L65
    L58:
        r8.mCrossSize = Math.round(r110);
    L66:
        r5 = r5 + 1;
    L67:
        this.mFlexContainer.setFlexLines(r111);
        return;
    L86:
        return;
    L25:
        if (r19 != 4) goto L27;
        if (r18 >= r17) goto L68;
        int r113 = (r17 - r18) / (r1.size() * 2);
        r111 = new ArrayList();
        FlexLine r114 = new FlexLine();
        r114.mCrossSize = r113;
        Iterator<FlexLine> r115 = r1.iterator();
    L47:
        if (r115.hasNext() == false) goto L67;
        FlexLine r3 = r115.next();
        r111.add(r114);
        r111.add(r3);
        r111.add(r114);
        goto L47
    L27:
        if (r19 != 5) goto L84;
        if (r18 >= r17) goto L85;
        float r116 = (r17 - r18) / r1.size();
        int r117 = r1.size();
        float r118 = 0.0f;
    L32:
        if (r5 >= r117) goto L87;
        FlexLine r4 = r1.get(r5);
        float r6 = r4.mCrossSize + r116;
        if (r5 != (r1.size() - 1)) goto L36;
        r6 = r6 + r118;
        r118 = 0.0f;
    L36:
        int r10 = Math.round(r6);
        r118 = r118 + (r6 - r10);
        if (r118 <= 1.0f) goto L40;
        r10 = r10 + 1;
        r118 = r118 - 1.0f;
    L42:
        r4.mCrossSize = r10;
        r5 = r5 + 1;
        goto L32
    L40:
        if (r118 >= (-1.0f)) goto L42;
        r10 = r10 - 1;
        r118 = r118 + 1.0f;
        goto L42
    L87:
        return;
    L85:
        return;
    L84:
        return;
    L69:
        int r119 = r17 - r18;
        FlexLine r120 = new FlexLine();
        r120.mCrossSize = r119;
        r1.add(0, r120);
        return;
    L81:
        return;
    L79:
        return;
    L11:
        int r121 = View.MeasureSpec.getMode(r14);
        int r122 = View.MeasureSpec.getSize(r14);
        r16 = r121;
        r17 = r122;
        goto L12
    }

    void determineMainSize(int r2, int r3) {
        determineMainSize(r2, r3, 0);
    }

    void determineMainSize(int r12, int r13, int r14) {
        ensureChildrenFrozen(this.mFlexContainer.getFlexItemCount());
        if (r14 < this.mFlexContainer.getFlexItemCount()) goto L5;
        return;
    L5:
        int r0 = this.mFlexContainer.getFlexDirection();
        int r1 = this.mFlexContainer.getFlexDirection();
        if (r1 != 0) goto L8;
    L21:
        int r2 = View.MeasureSpec.getMode(r12);
        int r3 = View.MeasureSpec.getSize(r12);
        if (r2 == 1073741824) goto L25;
        r3 = this.mFlexContainer.getLargestMainSize();
    L25:
        int r4 = this.mFlexContainer.getPaddingLeft();
        int r5 = this.mFlexContainer.getPaddingRight();
    L26:
        int r6 = r4 + r5;
        int r7 = 0;
        int[] r8 = this.mIndexToFlexLine;
        if (r8 == null) goto L29;
        r7 = r8[r14];
    L29:
        List<FlexLine> r15 = this.mFlexContainer.getFlexLinesInternal();
        int r9 = r15.size();
        int r10 = r7;
    L30:
        if (r10 >= r9) goto L36;
        FlexLine r11 = r15.get(r10);
        if (r11.mMainSize >= r3) goto L34;
        expandFlexItems(r12, r13, r11, r3, r6, false);
    L35:
        r10 = r10 + 1;
        goto L30
    L34:
        shrinkFlexItems(r12, r13, r11, r3, r6, false);
        goto L35
    L36:
        return;
    L8:
        if (r1 == 1) goto L21;
        if (r1 != 2) goto L12;
    L16:
        int r16 = View.MeasureSpec.getMode(r13);
        r3 = View.MeasureSpec.getSize(r13);
        if (r16 == 1073741824) goto L20;
        r3 = this.mFlexContainer.getLargestMainSize();
    L20:
        r4 = this.mFlexContainer.getPaddingTop();
        r5 = this.mFlexContainer.getPaddingBottom();
        goto L26
    L12:
        if (r1 == 3) goto L16;
        throw new IllegalArgumentException("Invalid flex direction: " + r0);
    }

    void ensureIndexToFlexLine(int r3) {
        int[] r0 = this.mIndexToFlexLine;
        if (r0 != null) goto L9;
        if (r3 >= 10) goto L7;
        r3 = 10;
    L7:
        this.mIndexToFlexLine = new int[r3];
        return;
    L9:
        if (r0.length >= r3) goto L16;
        int r1 = r0.length * 2;
        if (r1 < r3) goto L13;
        r3 = r1;
    L13:
        this.mIndexToFlexLine = Arrays.copyOf(r0, r3);
        return;
    }

    void ensureMeasureSpecCache(int r3) {
        long[] r0 = this.mMeasureSpecCache;
        if (r0 != null) goto L9;
        if (r3 >= 10) goto L7;
        r3 = 10;
    L7:
        this.mMeasureSpecCache = new long[r3];
        return;
    L9:
        if (r0.length >= r3) goto L16;
        int r1 = r0.length * 2;
        if (r1 < r3) goto L13;
        r3 = r1;
    L13:
        this.mMeasureSpecCache = Arrays.copyOf(r0, r3);
        return;
    }

    void ensureMeasuredSizeCache(int r3) {
        long[] r0 = this.mMeasuredSizeCache;
        if (r0 != null) goto L9;
        if (r3 >= 10) goto L7;
        r3 = 10;
    L7:
        this.mMeasuredSizeCache = new long[r3];
        return;
    L9:
        if (r0.length >= r3) goto L16;
        int r1 = r0.length * 2;
        if (r1 < r3) goto L13;
        r3 = r1;
    L13:
        this.mMeasuredSizeCache = Arrays.copyOf(r0, r3);
        return;
    }

    int extractHigherInt(long r2) {
        return (int) (r2 >> 32);
    }

    int extractLowerInt(long r1) {
        return (int) r1;
    }

    boolean isOrderChangedFromLastMeasurement(SparseIntArray r7) {
        int r0 = this.mFlexContainer.getFlexItemCount();
        if (r7.size() == r0) goto L5;
        return true;
    L5:
        int r3 = 0;
    L6:
        if (r3 >= r0) goto L14;
        View r4 = this.mFlexContainer.getFlexItemAt(r3);
        if (r4 == null) goto L13;
        if (((FlexItem) r4.getLayoutParams()).getOrder() == r7.get(r3)) goto L13;
        return true;
    L13:
        r3 = r3 + 1;
        goto L6
    L14:
        return false;
    }

    void layoutSingleChildHorizontal(View r6, FlexLine r7, int r8, int r9, int r10, int r11) {
        FlexItem r0 = (FlexItem) r6.getLayoutParams();
        int r1 = this.mFlexContainer.getAlignItems();
        if (r0.getAlignSelf() == (-1)) goto L5;
        r1 = r0.getAlignSelf();
    L5:
        int r2 = r7.mCrossSize;
        if (r1 == 0) goto L29;
        if (r1 == 1) goto L25;
        if (r1 != 2) goto L11;
        int r3 = (((r2 - r6.getMeasuredHeight()) + r0.getMarginTop()) - r0.getMarginBottom()) / 2;
        if (this.mFlexContainer.getFlexWrap() == 2) goto L22;
        int r12 = r9 + r3;
    L23:
        r6.layout(r8, r12, r10, r6.getMeasuredHeight() + r12);
        return;
    L22:
        r12 = r9 - r3;
        goto L23
    L11:
        if (r1 != 3) goto L13;
        int r4 = this.mFlexContainer.getFlexWrap();
        int r13 = r7.mMaxBaseline;
        if (r4 == 2) goto L18;
        int r14 = Math.max(r13 - r6.getBaseline(), r0.getMarginTop());
        int r15 = r9 + r14;
    L32:
        int r16 = r11 + r14;
    L35:
        r6.layout(r8, r15, r10, r16);
        return;
    L18:
        int r17 = Math.max((r13 - r6.getMeasuredHeight()) + r6.getBaseline(), r0.getMarginBottom());
        r15 = r9 - r17;
    L34:
        r16 = r11 - r17;
        goto L35
    L13:
        if (r1 == 4) goto L29;
        return;
    L25:
        if (this.mFlexContainer.getFlexWrap() == 2) goto L27;
        int r18 = r9 + r2;
        r6.layout(r8, (r18 - r6.getMeasuredHeight()) - r0.getMarginBottom(), r10, r18 - r0.getMarginBottom());
        return;
    L27:
        r15 = ((r9 - r2) + r6.getMeasuredHeight()) + r0.getMarginTop();
        r11 = (r11 - r2) + r6.getMeasuredHeight();
    L31:
        r14 = r0.getMarginTop();
    L29:
        if (this.mFlexContainer.getFlexWrap() == 2) goto L33;
        r15 = r9 + r0.getMarginTop();
        goto L31
    L33:
        r15 = r9 - r0.getMarginBottom();
        r17 = r0.getMarginBottom();
        goto L34
    }

    void layoutSingleChildVertical(View r5, FlexLine r6, boolean r7, int r8, int r9, int r10, int r11) {
        FlexItem r0 = (FlexItem) r5.getLayoutParams();
        int r1 = this.mFlexContainer.getAlignItems();
        if (r0.getAlignSelf() == (-1)) goto L5;
        r1 = r0.getAlignSelf();
    L5:
        int r12 = r6.mCrossSize;
        if (r1 != 0) goto L8;
    L23:
        if (r7 == true) goto L27;
        int r13 = r8 + r0.getMarginLeft();
    L25:
        int r14 = r0.getMarginLeft();
    L26:
        int r15 = r10 + r14;
    L30:
        r5.layout(r13, r9, r15, r11);
        return;
    L27:
        r13 = r8 - r0.getMarginRight();
    L28:
        r14 = r0.getMarginRight();
    L29:
        r15 = r10 - r14;
        goto L30
    L8:
        if (r1 != 1) goto L10;
        if (r7 == true) goto L22;
        r13 = ((r8 + r12) - r5.getMeasuredWidth()) - r0.getMarginRight();
        r10 = (r10 + r12) - r5.getMeasuredWidth();
        goto L28
    L22:
        r13 = ((r8 - r12) + r5.getMeasuredWidth()) + r0.getMarginLeft();
        r10 = (r10 - r12) + r5.getMeasuredWidth();
        goto L25
    L10:
        if (r1 != 2) goto L12;
        ViewGroup.MarginLayoutParams r2 = (ViewGroup.MarginLayoutParams) r5.getLayoutParams();
        r14 = (((r12 - r5.getMeasuredWidth()) + u.b(r2)) - u.a(r2)) / 2;
        if (r7 == true) goto L19;
        r13 = r8 + r14;
        goto L26
    L19:
        r13 = r8 - r14;
        goto L29
    L12:
        if (r1 == 3) goto L23;
        if (r1 == 4) goto L23;
    }

    @VisibleForTesting
    long makeCombinedLong(int r5, int r6) {
        long r7 = ((long) r5) & 4294967295L;
        return r7 | (((long) r6) << 32);
    }

    void stretchViews() {
        stretchViews(0);
    }

    void stretchViews(int r17) {
        if (r17 < this.mFlexContainer.getFlexItemCount()) goto L5;
        return;
    L5:
        int r2 = this.mFlexContainer.getFlexDirection();
        if (this.mFlexContainer.getAlignItems() != 4) goto L41;
        int[] r3 = this.mIndexToFlexLine;
        if (r3 == null) goto L10;
        int r1 = r3[r17];
    L11:
        List<FlexLine> r4 = this.mFlexContainer.getFlexLinesInternal();
        int r10 = r4.size();
    L12:
        if (r1 >= r10) goto L58;
        FlexLine r11 = r4.get(r1);
        int r12 = r11.mItemCount;
        int r13 = 0;
    L14:
        if (r13 >= r12) goto L40;
        int r14 = r11.mFirstIndex + r13;
        if (r13 >= this.mFlexContainer.getFlexItemCount()) goto L39;
        View r15 = this.mFlexContainer.getReorderedFlexItemAt(r14);
        if (r15 == null) goto L39;
        if (r15.getVisibility() == 8) goto L39;
        FlexItem r5 = (FlexItem) r15.getLayoutParams();
        if (r5.getAlignSelf() != (-1)) goto L26;
    L28:
        if (r2 == 0) goto L38;
        if (r2 == 1) goto L38;
        if (r2 != 2) goto L33;
    L37:
        stretchViewHorizontally(r15, r11.mCrossSize, r14);
        goto L39
    L33:
        if (r2 == 3) goto L37;
        throw new IllegalArgumentException("Invalid flex direction: " + r2);
    L38:
        stretchViewVertically(r15, r11.mCrossSize, r14);
        goto L39
    L26:
        if (r5.getAlignSelf() == 4) goto L28;
    L39:
        r13 = r13 + 1;
        goto L14
    L40:
        r1 = r1 + 1;
        goto L12
    L58:
        return;
    L10:
        r1 = 0;
        goto L11
    L41:
        Iterator<FlexLine> r6 = this.mFlexContainer.getFlexLinesInternal().iterator();
    L43:
        if (r6.hasNext() == false) goto L77;
        FlexLine r7 = r6.next();
        Iterator<Integer> r8 = r7.mIndicesAlignSelfStretch.iterator();
    L46:
        if (r8.hasNext() == false) goto L43;
        Integer r9 = r8.next();
        View r16 = this.mFlexContainer.getReorderedFlexItemAt(r9.intValue());
        if (r2 == 0) goto L57;
        if (r2 == 1) goto L57;
        if (r2 == 2) goto L56;
        if (r2 == 3) goto L56;
        throw new IllegalArgumentException("Invalid flex direction: " + r2);
    L56:
        stretchViewHorizontally(r16, r7.mCrossSize, r9.intValue());
    L57:
        stretchViewVertically(r16, r7.mCrossSize, r9.intValue());
        goto L46
    }
}
