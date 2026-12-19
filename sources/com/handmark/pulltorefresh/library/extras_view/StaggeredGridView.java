package com.handmark.pulltorefresh.library.extras_view;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import com.live.party.R;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class StaggeredGridView extends ExtendableListView {
    private int O;
    private int P;
    private int Q;
    private boolean R;
    private int S;
    private int T;
    private SparseArray<GridItemRecord> U;
    private int V;
    private int W;
    private int a0;
    private int b0;
    private int[] c0;
    private int[] d0;
    private int[] e0;
    private int f0;

    static class GridItemRecord implements Parcelable {
        public static final Parcelable.Creator<GridItemRecord> CREATOR = null;
        int column;
        double heightRatio;
        boolean isHeaderFooter;

        class a implements Parcelable.Creator<GridItemRecord> {
            a() {
            }

            public GridItemRecord a(Parcel r3) {
                return new GridItemRecord(r3, null);
            }

            public GridItemRecord[] b(int r1) {
                return new GridItemRecord[r1];
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ GridItemRecord createFromParcel(Parcel r1) {
                return a(r1);
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ GridItemRecord[] newArray(int r1) {
                return b(r1);
            }
        }

        static {
            CREATOR = new a();
        }

        GridItemRecord() {
        }

        private GridItemRecord(Parcel r3) {
            this.column = r3.readInt();
            this.heightRatio = r3.readDouble();
            boolean r0 = true;
            if (r3.readByte() == 1) goto L6;
            r0 = false;
        L6:
            this.isHeaderFooter = r0;
        }

        /* synthetic */ GridItemRecord(Parcel r1, a r2) {
            this(r1);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "GridItemRecord.ListSavedState{" + Integer.toHexString(System.identityHashCode(this)) + " column:" + this.column + " heightRatio:" + this.heightRatio + " isHeaderFooter:" + this.isHeaderFooter + "}";
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel r3, int r4) {
            r3.writeInt(this.column);
            r3.writeDouble(this.heightRatio);
            r3.writeByte(this.isHeaderFooter ? 1 : 0);
        }
    }

    public static class GridLayoutParams extends ExtendableListView.LayoutParams {
        int e;

        public GridLayoutParams(int r1, int r2) {
            super(r1, r2);
            a();
        }

        public GridLayoutParams(Context r1, AttributeSet r2) {
            super(r1, r2);
            a();
        }

        public GridLayoutParams(ViewGroup.LayoutParams r1) {
            super(r1);
            a();
        }

        private void a() {
            if (((AbsListView.LayoutParams) this).width == (-1)) goto L6;
            ((AbsListView.LayoutParams) this).width = -1;
        L6:
            if (((AbsListView.LayoutParams) this).height != (-1)) goto L9;
            ((AbsListView.LayoutParams) this).height = -2;
            return;
        }
    }

    public static class GridListSavedState extends ExtendableListView.ListSavedState {
        public static final Parcelable.Creator<GridListSavedState> CREATOR = null;
        int columnCount;
        int[] columnTops;
        SparseArray positionData;

        class a implements Parcelable.Creator<GridListSavedState> {
            a() {
            }

            public GridListSavedState a(Parcel r2) {
                return new GridListSavedState(r2);
            }

            public GridListSavedState[] b(int r1) {
                return new GridListSavedState[r1];
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ GridListSavedState createFromParcel(Parcel r1) {
                return a(r1);
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ GridListSavedState[] newArray(int r1) {
                return b(r1);
            }
        }

        static {
            CREATOR = new a();
        }

        public GridListSavedState(Parcel r2) {
            super(r2);
            int r0 = r2.readInt();
            this.columnCount = r0;
            if (r0 >= 0) goto L6;
            r0 = 0;
        L6:
            int[] r1 = new int[r0];
            this.columnTops = r1;
            r2.readIntArray(r1);
            this.positionData = r2.readSparseArray(GridItemRecord.class.getClassLoader());
        }

        public GridListSavedState(Parcelable r1) {
            super(r1);
        }

        @Override // com.handmark.pulltorefresh.library.extras_view.ExtendableListView.ListSavedState
        public String toString() {
            return "StaggeredGridView.GridListSavedState{" + Integer.toHexString(System.identityHashCode(this)) + "}";
        }

        @Override // com.handmark.pulltorefresh.library.extras_view.ExtendableListView.ListSavedState, com.handmark.pulltorefresh.library.extras_view.ClassLoaderSavedState, android.os.Parcelable
        public void writeToParcel(Parcel r1, int r2) {
            super.writeToParcel(r1, r2);
            r1.writeInt(this.columnCount);
            r1.writeIntArray(this.columnTops);
            r1.writeSparseArray(this.positionData);
        }
    }

    static /* synthetic */ class a {
    }

    public StaggeredGridView(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public StaggeredGridView(Context r5, AttributeSet r6, int r7) {
        super(r5, r6, r7);
        this.S = 2;
        this.T = 3;
        if (r6 == null) goto L9;
        TypedArray r8 = r5.obtainStyledAttributes(r6, new int[]{R.attr.column_count, R.attr.column_count_landscape, R.attr.column_count_portrait, R.attr.drawSelectorOnTop, R.attr.grid_paddingBottom, R.attr.grid_paddingLeft, R.attr.grid_paddingRight, R.attr.grid_paddingTop, R.attr.itemMargin, R.attr.item_margin, R.attr.numColumns}, r7, 0);
        int r9 = r8.getInteger(0, 0);
        this.O = r9;
        if (r9 <= 0) goto L7;
        this.S = r9;
    L8:
        this.T = r9;
        this.P = r8.getDimensionPixelSize(9, 0);
        this.V = r8.getDimensionPixelSize(5, 0);
        this.W = r8.getDimensionPixelSize(6, 0);
        this.a0 = r8.getDimensionPixelSize(7, 0);
        this.b0 = r8.getDimensionPixelSize(4, 0);
        r8.recycle();
        goto L9
    L7:
        this.S = r8.getInteger(2, 2);
        r9 = r8.getInteger(1, 3);
    L9:
        this.O = 0;
        this.c0 = new int[0];
        this.d0 = new int[0];
        this.e0 = new int[0];
        this.U = new SparseArray();
    }

    private void F0() {
        if (this.b != getHeaderViewsCount()) goto L31;
        int[] r0 = getHighestNonHeaderTops();
        int r1 = -1;
        int r2 = Integer.MAX_VALUE;
        int r3 = 0;
        boolean r4 = true;
        int r5 = 0;
    L6:
        if (r5 >= r0.length) goto L16;
        if (r4 == false) goto L12;
        if (r5 <= 0) goto L12;
        if (r0[r5] == r2) goto L12;
        r4 = false;
    L12:
        int r6 = r0[r5];
        if (r6 >= r2) goto L15;
        r1 = r5;
        r2 = r6;
    L15:
        r5 = r5 + 1;
        goto L6
    L16:
        if (r4 == false) goto L19;
        return;
    L19:
        if (r3 >= r0.length) goto L23;
        if (r3 == r1) goto L22;
        W0(r2 - r0[r3], r3);
    L22:
        r3 = r3 + 1;
        goto L19
    L23:
        invalidate();
        return;
    }

    private int G0(int r4) {
        int r0 = getRowPaddingLeft();
        int r1 = this.P;
        return (r0 + r1) + ((r1 + this.Q) * r4);
    }

    private int H0(int r4) {
        int r5 = r4 - (getRowPaddingLeft() + getRowPaddingRight());
        int r0 = this.P;
        int r1 = this.O;
        return (r5 - (r0 * (r1 + 1))) / r1;
    }

    private int I0(int r2, boolean r3) {
        int r4 = M0(r2);
        int r0 = this.O;
        if (r4 < 0) goto L5;
        if (r4 >= r0) goto L5;
        return r4;
    L5:
        if (r3 == false) goto L8;
        return getHighestPositionedBottomColumn();
    L8:
        return getLowestPositionedTopColumn();
    }

    private int J0(View r1) {
        return r1.getMeasuredHeight();
    }

    private int K0(int r3) {
        if (r3 >= (getHeaderViewsCount() + this.O)) goto L5;
        boolean r4 = true;
    L6:
        if (r4 == true) goto L8;
        return 0;
    L8:
        return this.P;
    L5:
        r4 = false;
        goto L6
    }

    private GridItemRecord L0(int r3) {
        GridItemRecord r0 = this.U.get(r3, null);
        if (r0 != null) goto L6;
        GridItemRecord r1 = new GridItemRecord();
        this.U.append(r3, r1);
        return r1;
    L6:
        return r0;
    }

    private int M0(int r3) {
        GridItemRecord r4 = this.U.get(r3, null);
        if (r4 != null) goto L7;
        return -1;
    L7:
        return r4.column;
    }

    private void N0() {
        Arrays.fill(this.d0, getPaddingTop() + this.a0);
    }

    private void O0() {
        int r0 = 0;
    L4:
        if (r0 >= this.O) goto L6;
        this.e0[r0] = G0(r0);
        r0 = r0 + 1;
        goto L4
    }

    private void P0() {
        Arrays.fill(this.c0, getPaddingTop() + this.a0);
    }

    private void Q0() {
        P0();
        N0();
    }

    private boolean R0(int r2) {
        if (this.g.getItemViewType(r2) != (-2)) goto L5;
        return true;
    L5:
        return false;
    }

    private boolean S0() {
        if (getResources().getConfiguration().orientation != 2) goto L5;
        return true;
    L5:
        return false;
    }

    private void T0(View r5, int r6, boolean r7, int r8, int r9) {
        int r0 = M0(r6);
        int r10 = K0(r6);
        int r1 = getChildBottomMargin();
        int r2 = r10 + r1;
        if (r7 == false) goto L5;
        int r11 = this.d0[r0];
        int r3 = (J0(r5) + r2) + r11;
    L6:
        ((GridLayoutParams) r5.getLayoutParams()).e = r0;
        g1(r0, r3);
        h1(r0, r11);
        r5.layout(r8, r11 + r10, r9, r3 - r1);
        return;
    L5:
        r3 = this.c0[r0];
        r11 = r3 - (J0(r5) + r2);
        goto L6
    }

    private void U0(View r9, int r10, boolean r11, int r12, int r13, int r14, int r15) {
        if (r11 == false) goto L4;
        int r16 = getLowestPositionedBottom();
        int r17 = J0(r9) + r16;
    L5:
        int r5 = r16;
        int r7 = r17;
        int r18 = 0;
    L7:
        if (r18 >= this.O) goto L9;
        h1(r18, r5);
        g1(r18, r7);
        r18 = r18 + 1;
        goto L7
    L9:
        super.g0(r9, r10, r11, r12, r5, r14, r7);
        return;
    L4:
        r17 = getHighestPositionedTop();
        r16 = r17 - J0(r9);
        goto L5
    }

    private void V0(int r3) {
        if (r3 == 0) goto L7;
        int r0 = 0;
    L5:
        if (r0 >= this.O) goto L9;
        X0(r3, r0);
        r0 = r0 + 1;
        goto L5
    L9:
        return;
    }

    private void X0(int r3, int r4) {
        if (r3 == 0) goto L5;
        int[] r0 = this.c0;
        r0[r4] = r0[r4] + r3;
        int[] r1 = this.d0;
        r1[r4] = r1[r4] + r3;
        return;
    }

    private void Y0(int r2) {
        this.f0 += r2;
    }

    private void Z0(View r11, int r12, boolean r13, int r14, int r15) {
        int r16 = M0(r12);
        int r0 = K0(r12);
        int r1 = getChildBottomMargin() + r0;
        if (r13 == false) goto L5;
        int r2 = this.d0[r16];
        int r3 = (J0(r11) + r1) + r2;
    L6:
        ((GridLayoutParams) r11.getLayoutParams()).e = r16;
        g1(r16, r3);
        h1(r16, r2);
        super.i0(r11, r12, r13, r14, r2 + r0);
        return;
    L5:
        r3 = this.c0[r16];
        r2 = r3 - (J0(r11) + r1);
        goto L6
    }

    private void a1(View r8, int r9, boolean r10, int r11, int r12) {
        if (r10 == false) goto L4;
        int r13 = getLowestPositionedBottom();
        int r0 = J0(r8) + r13;
    L5:
        int r6 = r13;
        int r14 = 0;
    L7:
        if (r14 >= this.O) goto L9;
        h1(r14, r6);
        g1(r14, r0);
        r14 = r14 + 1;
        goto L7
    L9:
        super.i0(r8, r9, r10, r11, r6);
        return;
    L4:
        r0 = getHighestPositionedTop();
        r13 = r0 - J0(r8);
        goto L5
    }

    private void b1() {
        int r0 = Math.min(this.d, getCount() - 1);
        SparseArray r1 = new SparseArray(r0);
        int r3 = 0;
    L3:
        if (r3 >= r0) goto L8;
        GridItemRecord r4 = this.U.get(r3);
        if (r4 == null) goto L8;
        r1.append(r3, Double.valueOf(r4.heightRatio));
        r3 = r3 + 1;
    L8:
        this.U.clear();
        int r5 = 0;
    L9:
        if (r5 >= r0) goto L21;
        Double r6 = (Double) r1.get(r5);
        if (r6 == null) goto L21;
        GridItemRecord r7 = L0(r5);
        int r8 = (int) (((double) this.Q) * r6.doubleValue());
        r7.heightRatio = r6.doubleValue();
        if (R0(r5) == false) goto L19;
        int r9 = getLowestPositionedBottom();
        int r10 = r8 + r9;
        int r11 = 0;
    L17:
        if (r11 >= this.O) goto L20;
        this.c0[r11] = r9;
        this.d0[r11] = r10;
        r11 = r11 + 1;
    L20:
        r5 = r5 + 1;
        goto L9
    L19:
        int r12 = getHighestPositionedBottomColumn();
        int r13 = this.d0[r12];
        int r14 = ((r8 + r13) + K0(r5)) + getChildBottomMargin();
        this.c0[r12] = r13;
        this.d0[r12] = r14;
        r7.column = r12;
    L21:
        int r2 = getHighestPositionedBottomColumn();
        e1(r0, r2);
        int r15 = -this.d0[r2];
        V0(this.f + r15);
        this.f0 = r15;
        System.arraycopy(this.d0, 0, this.c0, 0, this.O);
    }

    private void c1() {
        if (this.R == true) goto L5;
        Arrays.fill(this.d0, 0);
    L6:
        System.arraycopy(this.c0, 0, this.d0, 0, this.O);
        return;
    L5:
        this.R = false;
        goto L6
    }

    private void d1() {
        int r0 = getChildCount();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L8;
        View r2 = getChildAt(r1);
        if (r2 == null) goto L7;
        r2.requestLayout();
    L7:
        r1 = r1 + 1;
        goto L3
    }

    private void e1(int r1, int r2) {
        L0(r1).column = r2;
    }

    private void f1(int r5, int r6) {
        GridItemRecord r7 = L0(r5);
        r7.heightRatio = ((double) r6) / ((double) this.Q);
    }

    private void g1(int r3, int r4) {
        int[] r0 = this.d0;
        if (r4 <= r0[r3]) goto L6;
        r0[r3] = r4;
        return;
    }

    private int getChildBottomMargin() {
        return this.P;
    }

    private int[] getHighestNonHeaderTops() {
        int[] r0 = new int[this.O];
        int r1 = getChildCount();
        if (r1 <= 0) goto L18;
        int r2 = 0;
    L5:
        if (r2 >= r1) goto L18;
        View r3 = getChildAt(r2);
        if (r3 == null) goto L17;
        if (r3.getLayoutParams() == null) goto L17;
        if ((r3.getLayoutParams() instanceof GridLayoutParams) == false) goto L17;
        GridLayoutParams r4 = (GridLayoutParams) r3.getLayoutParams();
        if (r4.d == (-2)) goto L17;
        int r5 = r3.getTop();
        int r6 = r4.e;
        if (r5 >= r0[r6]) goto L17;
        r0[r6] = r3.getTop();
    L17:
        r2 = r2 + 1;
    L18:
        return r0;
    }

    private int getHighestPositionedBottom() {
        int r0 = getHighestPositionedBottomColumn();
        return this.d0[r0];
    }

    private int getHighestPositionedBottomColumn() {
        int r0 = 0;
        int r1 = 0;
        int r2 = Integer.MAX_VALUE;
    L4:
        if (r0 >= this.O) goto L9;
        int r3 = this.d0[r0];
        if (r3 >= r2) goto L8;
        r1 = r0;
        r2 = r3;
    L8:
        r0 = r0 + 1;
        goto L4
    L9:
        return r1;
    }

    private int getHighestPositionedTop() {
        int r0 = getHighestPositionedTopColumn();
        return this.c0[r0];
    }

    private int getHighestPositionedTopColumn() {
        int r0 = 0;
        int r1 = 0;
        int r2 = Integer.MAX_VALUE;
    L4:
        if (r0 >= this.O) goto L9;
        int r3 = this.c0[r0];
        if (r3 >= r2) goto L8;
        r1 = r0;
        r2 = r3;
    L8:
        r0 = r0 + 1;
        goto L4
    L9:
        return r1;
    }

    private int getLowestPositionedBottom() {
        int r0 = getLowestPositionedBottomColumn();
        return this.d0[r0];
    }

    private int getLowestPositionedBottomColumn() {
        int r0 = 0;
        int r1 = 0;
        int r2 = Integer.MIN_VALUE;
    L4:
        if (r0 >= this.O) goto L9;
        int r3 = this.d0[r0];
        if (r3 <= r2) goto L8;
        r1 = r0;
        r2 = r3;
    L8:
        r0 = r0 + 1;
        goto L4
    L9:
        return r1;
    }

    private int getLowestPositionedTop() {
        int r0 = getLowestPositionedTopColumn();
        return this.c0[r0];
    }

    private int getLowestPositionedTopColumn() {
        int r0 = 0;
        int r1 = 0;
        int r2 = Integer.MIN_VALUE;
    L4:
        if (r0 >= this.O) goto L9;
        int r3 = this.c0[r0];
        if (r3 <= r2) goto L8;
        r1 = r0;
        r2 = r3;
    L8:
        r0 = r0 + 1;
        goto L4
    L9:
        return r1;
    }

    private void h1(int r3, int r4) {
        int[] r0 = this.c0;
        if (r4 >= r0[r3]) goto L6;
        r0[r3] = r4;
        return;
    }

    private void setPositionIsHeaderFooter(int r2) {
        L0(r2).isHeaderFooter = true;
    }

    @Override // com.handmark.pulltorefresh.library.extras_view.ExtendableListView
    protected ExtendableListView.LayoutParams L(View r3) {
        ViewGroup.LayoutParams r4 = r3.getLayoutParams();
        if (r4 != null) goto L5;
        GridLayoutParams r5 = null;
    L9:
        if (r5 == null) goto L11;
        return r5;
    L11:
        return new GridLayoutParams(this.Q, -2);
    L5:
        if ((r4 instanceof GridLayoutParams) == false) goto L7;
        r5 = (GridLayoutParams) r4;
        goto L9
    L7:
        r5 = new GridLayoutParams(r4);
        goto L9
    }

    @Override // com.handmark.pulltorefresh.library.extras_view.ExtendableListView
    protected int O(int r2) {
        if (R0(r2) == true) goto L5;
        int r3 = M0(r2);
        if (r3 != (-1)) goto L11;
        return getLowestPositionedTop();
    L11:
        return this.c0[r3];
    L5:
        return super.O(r2);
    }

    @Override // com.handmark.pulltorefresh.library.extras_view.ExtendableListView
    protected int P(int r2) {
        if (R0(r2) == true) goto L5;
        int r3 = M0(r2);
        return this.e0[r3];
    L5:
        return super.P(r2);
    }

    @Override // com.handmark.pulltorefresh.library.extras_view.ExtendableListView
    protected int Q(int r2) {
        if (R0(r2) == true) goto L5;
        int r3 = M0(r2);
        if (r3 != (-1)) goto L11;
        return getHighestPositionedBottom();
    L11:
        return this.d0[r3];
    L5:
        return super.Q(r2);
    }

    @Override // com.handmark.pulltorefresh.library.extras_view.ExtendableListView
    protected int R(int r2) {
        if (R0(r2) == false) goto L7;
        return super.R(r2);
    L7:
        return getHighestPositionedBottom();
    }

    @Override // com.handmark.pulltorefresh.library.extras_view.ExtendableListView
    protected int S(int r2) {
        if (R0(r2) == false) goto L7;
        return super.S(r2);
    L7:
        return getLowestPositionedTop();
    }

    @Override // com.handmark.pulltorefresh.library.extras_view.ExtendableListView
    protected boolean V() {
        if (this.c == false) goto L5;
        int r0 = getRowPaddingTop();
    L7:
        if (getLowestPositionedTop() <= r0) goto L10;
        return true;
    L10:
        return false;
    L5:
        r0 = 0;
        goto L7
    }

    protected void W0(int r5, int r6) {
        int r0 = getChildCount();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L14;
        View r2 = getChildAt(r1);
        if (r2 == null) goto L13;
        if (r2.getLayoutParams() == null) goto L13;
        if ((r2.getLayoutParams() instanceof GridLayoutParams) == false) goto L13;
        if (((GridLayoutParams) r2.getLayoutParams()).e != r6) goto L13;
        r2.offsetTopAndBottom(r5);
    L13:
        r1 = r1 + 1;
        goto L3
    L14:
        X0(r5, r6);
    }

    @Override // com.handmark.pulltorefresh.library.extras_view.ExtendableListView
    protected void d0(int r1) {
        super.d0(r1);
        V0(r1);
        Y0(r1);
    }

    @Override // com.handmark.pulltorefresh.library.extras_view.ExtendableListView
    protected void e0(int r2, boolean r3) {
        super.e0(r2, r3);
        if (R0(r2) == true) goto L5;
        e1(r2, I0(r2, r3));
        return;
    L5:
        setPositionIsHeaderFooter(r2);
    }

    @Override // com.handmark.pulltorefresh.library.extras_view.ExtendableListView
    protected void f0(int r7, int r8) {
        super.f0(r7, r8);
        Arrays.fill(this.c0, 1000);
        Arrays.fill(this.d0, 0);
        int r9 = 0;
    L4:
        if (r9 >= getChildCount()) goto L28;
        View r0 = getChildAt(r9);
        if (r0 == null) goto L27;
        ExtendableListView.LayoutParams r1 = (ExtendableListView.LayoutParams) r0.getLayoutParams();
        if (r1.d != (-2)) goto L10;
    L17:
        int r2 = r0.getTop();
        int r3 = r0.getBottom();
        int r4 = 0;
    L19:
        if (r4 >= this.O) goto L27;
        int[] r5 = this.c0;
        if (r2 >= r5[r4]) goto L23;
        r5[r4] = r2;
    L23:
        int[] r6 = this.d0;
        if (r3 <= r6[r4]) goto L26;
        r6[r4] = r3;
    L26:
        r4 = r4 + 1;
        goto L19
    L10:
        if ((r1 instanceof GridLayoutParams) == false) goto L17;
        GridLayoutParams r10 = (GridLayoutParams) r1;
        int r11 = r10.e;
        int r12 = r10.b;
        int r13 = r0.getTop();
        int[] r14 = this.c0;
        if (r13 >= r14[r11]) goto L14;
        r14[r11] = r13 - K0(r12);
    L14:
        int r15 = r0.getBottom();
        int[] r16 = this.d0;
        if (r15 <= r16[r11]) goto L27;
        r16[r11] = r15 + getChildBottomMargin();
    L27:
        r9 = r9 + 1;
        goto L4
    }

    @Override // com.handmark.pulltorefresh.library.extras_view.ExtendableListView
    protected void g0(View r7, int r8, boolean r9, int r10, int r11, int r12, int r13) {
        if (R0(r8) == false) goto L5;
        U0(r7, r8, r9, r10, r11, r12, r13);
        return;
    L5:
        T0(r7, r8, r9, r10, r12);
    }

    public int getColumnWidth() {
        return this.Q;
    }

    public int getDistanceToTop() {
        return this.f0;
    }

    @Override // com.handmark.pulltorefresh.library.extras_view.ExtendableListView
    protected int getFirstChildTop() {
        if (R0(this.b) == false) goto L7;
        return super.getFirstChildTop();
    L7:
        return getLowestPositionedTop();
    }

    @Override // com.handmark.pulltorefresh.library.extras_view.ExtendableListView
    protected int getHighestChildTop() {
        if (R0(this.b) == false) goto L7;
        return super.getHighestChildTop();
    L7:
        return getHighestPositionedTop();
    }

    @Override // com.handmark.pulltorefresh.library.extras_view.ExtendableListView
    protected int getLastChildBottom() {
        if (R0(this.b + (getChildCount() - 1)) == false) goto L7;
        return super.getLastChildBottom();
    L7:
        return getHighestPositionedBottom();
    }

    @Override // com.handmark.pulltorefresh.library.extras_view.ExtendableListView
    protected int getLowestChildBottom() {
        if (R0(this.b + (getChildCount() - 1)) == false) goto L7;
        return super.getLowestChildBottom();
    L7:
        return getLowestPositionedBottom();
    }

    public int getRowPaddingBottom() {
        return getListPaddingBottom() + this.b0;
    }

    public int getRowPaddingLeft() {
        return getListPaddingLeft() + this.V;
    }

    public int getRowPaddingRight() {
        return getListPaddingRight() + this.W;
    }

    public int getRowPaddingTop() {
        return getListPaddingTop() + this.a0;
    }

    @Override // com.handmark.pulltorefresh.library.extras_view.ExtendableListView
    protected void h0(View r5, ExtendableListView.LayoutParams r6) {
        int r0 = r6.d;
        int r1 = r6.b;
        if (r0 != (-2)) goto L5;
    L12:
        super.h0(r5, r6);
    L13:
        f1(r1, J0(r5));
        return;
    L5:
        if (r0 == (-1)) goto L12;
        int r2 = View.MeasureSpec.makeMeasureSpec(this.Q, 1073741824);
        int r7 = ((AbsListView.LayoutParams) r6).height;
        if (r7 <= 0) goto L10;
        int r8 = View.MeasureSpec.makeMeasureSpec(r7, 1073741824);
    L11:
        r5.measure(r2, r8);
        goto L13
    L10:
        r8 = View.MeasureSpec.makeMeasureSpec(-2, 0);
        goto L11
    }

    @Override // com.handmark.pulltorefresh.library.extras_view.ExtendableListView
    protected void i0(View r2, int r3, boolean r4, int r5, int r6) {
        if (R0(r3) == false) goto L5;
        a1(r2, r3, r4, r5, r6);
        return;
    L5:
        Z0(r2, r3, r4, r5, r6);
    }

    @Override // com.handmark.pulltorefresh.library.extras_view.ExtendableListView
    protected void k0(int r2, int r3) {
        super.k0(r2, r3);
        if (S0() == false) goto L5;
        int r4 = this.T;
    L7:
        if (this.O == r4) goto L15;
        this.O = r4;
        this.Q = H0(r2);
        int r5 = this.O;
        this.c0 = new int[r5];
        this.d0 = new int[r5];
        this.e0 = new int[r5];
        this.f0 = 0;
        Q0();
        O0();
        if (getCount() > 0) goto L11;
    L13:
        requestLayout();
        return;
    L11:
        if (this.U.size() <= 0) goto L13;
        b1();
        goto L13
    L15:
        return;
    L5:
        r4 = this.S;
        goto L7
    }

    @Override // com.handmark.pulltorefresh.library.extras_view.ExtendableListView, android.widget.AbsListView
    protected void layoutChildren() {
        c1();
        super.layoutChildren();
    }

    @Override // com.handmark.pulltorefresh.library.extras_view.ExtendableListView, android.widget.AbsListView, android.view.View
    protected void onMeasure(int r1, int r2) {
        super.onMeasure(r1, r2);
        if (this.O <= 0) goto L5;
    L9:
        this.Q = H0(getMeasuredWidth());
        int[] r3 = this.c0;
        if (r3 != null) goto L12;
    L13:
        this.c0 = new int[this.O];
        P0();
    L14:
        int[] r4 = this.d0;
        if (r4 != null) goto L17;
    L18:
        this.d0 = new int[this.O];
        N0();
    L19:
        int[] r5 = this.e0;
        if (r5 != null) goto L22;
    L23:
        this.e0 = new int[this.O];
        O0();
        return;
    L22:
        if (r5.length != this.O) goto L23;
        return;
    L17:
        if (r4.length == this.O) goto L19;
    L12:
        if (r3.length == this.O) goto L14;
    L5:
        if (S0() == false) goto L7;
        int r6 = this.T;
    L8:
        this.O = r6;
        goto L9
    L7:
        r6 = this.S;
        goto L8
    }

    @Override // com.handmark.pulltorefresh.library.extras_view.ExtendableListView, android.widget.AbsListView, android.view.View
    public void onRestoreInstanceState(Parcelable r3) {
        GridListSavedState r4 = (GridListSavedState) r3;
        int r0 = r4.columnCount;
        this.O = r0;
        this.c0 = r4.columnTops;
        this.d0 = new int[r0];
        this.U = r4.positionData;
        this.R = true;
        super.onRestoreInstanceState(r4);
    }

    @Override // com.handmark.pulltorefresh.library.extras_view.ExtendableListView, android.widget.AbsListView, android.view.View
    public Parcelable onSaveInstanceState() {
        ExtendableListView.ListSavedState r0 = (ExtendableListView.ListSavedState) super.onSaveInstanceState();
        GridListSavedState r1 = new GridListSavedState(r0.getSuperState());
        r1.selectedId = r0.selectedId;
        r1.firstId = r0.firstId;
        r1.viewTop = r0.viewTop;
        r1.position = r0.position;
        r1.height = r0.height;
        int r2 = 0;
        if (getChildCount() > 0) goto L5;
    L7:
        boolean r3 = false;
    L8:
        if (r3 == true) goto L10;
    L13:
        int r4 = this.O;
        if (r4 < 0) goto L16;
        r2 = r4;
    L16:
        r1.columnCount = r2;
        r1.columnTops = new int[r2];
        SparseArray<GridItemRecord> r5 = new SparseArray();
    L12:
        r1.positionData = r5;
        return r1;
    L10:
        if (this.b <= 0) goto L13;
        r1.columnCount = this.O;
        r1.columnTops = this.c0;
        r5 = this.U;
        goto L12
    L5:
        if (getCount() <= 0) goto L7;
        r3 = true;
        goto L8
    }

    @Override // com.handmark.pulltorefresh.library.extras_view.ExtendableListView, android.widget.AbsListView, android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r1, r2, r3, r4);
        k0(r1, r2);
    }

    public void setColumnCount(int r2) {
        this.S = r2;
        this.T = r2;
        k0(getWidth(), getHeight());
        d1();
    }

    public void setColumnCountLandscape(int r2) {
        this.T = r2;
        k0(getWidth(), getHeight());
        d1();
    }

    public void setColumnCountPortrait(int r2) {
        this.S = r2;
        k0(getWidth(), getHeight());
        d1();
    }

    @Override // com.handmark.pulltorefresh.library.extras_view.ExtendableListView
    public void x0() {
        int r0 = this.O;
        if (r0 > 0) goto L5;
        return;
    L5:
        if (this.c0 != null) goto L8;
        this.c0 = new int[r0];
    L8:
        if (this.d0 != null) goto L10;
        this.d0 = new int[r0];
    L10:
        Q0();
        this.U.clear();
        this.R = false;
        this.f0 = 0;
        setSelection(0);
    }

    @Override // com.handmark.pulltorefresh.library.extras_view.ExtendableListView
    protected void z(boolean r1) {
        super.z(r1);
        if (r1 == true) goto L6;
        F0();
        return;
    }
}
