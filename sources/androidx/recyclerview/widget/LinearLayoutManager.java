package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class LinearLayoutManager extends RecyclerView.m implements l.i, RecyclerView.w.b {
    final a mAnchorInfo;
    private int mInitialPrefetchItemCount;
    private boolean mLastStackFromEnd;
    private final b mLayoutChunkResult;
    private c mLayoutState;
    int mOrientation;
    u mOrientationHelper;
    SavedState mPendingSavedState;
    int mPendingScrollPosition;
    int mPendingScrollPositionOffset;
    private boolean mRecycleChildrenOnDetach;
    private int[] mReusableIntPair;
    private boolean mReverseLayout;
    boolean mShouldReverseLayout;
    private boolean mSmoothScrollbarEnabled;
    private boolean mStackFromEnd;

    @SuppressLint({"BanParcelableUsage"})
    @RestrictTo
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = null;
        boolean mAnchorLayoutFromEnd;
        int mAnchorOffset;
        int mAnchorPosition;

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

        public SavedState() {
        }

        SavedState(Parcel r2) {
            this.mAnchorPosition = r2.readInt();
            this.mAnchorOffset = r2.readInt();
            boolean r0 = true;
            if (r2.readInt() == 1) goto L6;
            r0 = false;
        L6:
            this.mAnchorLayoutFromEnd = r0;
        }

        public SavedState(SavedState r2) {
            this.mAnchorPosition = r2.mAnchorPosition;
            this.mAnchorOffset = r2.mAnchorOffset;
            this.mAnchorLayoutFromEnd = r2.mAnchorLayoutFromEnd;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        boolean hasValidAnchor() {
            if (this.mAnchorPosition < 0) goto L5;
            return true;
        L5:
            return false;
        }

        void invalidateAnchor() {
            this.mAnchorPosition = -1;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel r1, int r2) {
            r1.writeInt(this.mAnchorPosition);
            r1.writeInt(this.mAnchorOffset);
            r1.writeInt(this.mAnchorLayoutFromEnd ? 1 : 0);
        }
    }

    static class a {
        u a;
        int b;
        int c;
        boolean d;
        boolean e;

        a() {
            e();
        }

        void a() {
            if (this.d == false) goto L5;
            int r0 = this.a.i();
        L6:
            this.c = r0;
            return;
        L5:
            r0 = this.a.n();
            goto L6
        }

        public void b(View r2, int r3) {
            if (this.d == false) goto L5;
            int r4 = this.a.d(r2) + this.a.p();
        L6:
            this.c = r4;
            this.b = r3;
            return;
        L5:
            r4 = this.a.g(r2);
            goto L6
        }

        public void c(View r5, int r6) {
            int r0 = this.a.p();
            if (r0 < 0) goto L6;
            b(r5, r6);
            return;
        L6:
            this.b = r6;
            if (this.d == false) goto L13;
            int r7 = (this.a.i() - r0) - this.a.d(r5);
            this.c = this.a.i() - r7;
            if (r7 <= 0) goto L19;
            int r2 = this.c - this.a.e(r5);
            int r1 = this.a.n();
            int r3 = r2 - (r1 + Math.min(this.a.g(r5) - r1, 0));
            if (r3 >= 0) goto L20;
            this.c += Math.min(r7, -r3);
            return;
        L20:
            return;
        L19:
            return;
        L13:
            int r8 = this.a.g(r5);
            int r4 = r8 - this.a.n();
            this.c = r8;
            if (r4 <= 0) goto L22;
            int r9 = (this.a.i() - Math.min(0, (this.a.i() - r0) - this.a.d(r5))) - (r8 + this.a.e(r5));
            if (r9 >= 0) goto L23;
            this.c -= Math.min(r4, -r9);
            return;
        L23:
            return;
        }

        boolean d(View r2, RecyclerView.x r3) {
            RecyclerView.LayoutParams r4 = (RecyclerView.LayoutParams) r2.getLayoutParams();
            if (r4.isItemRemoved() == false) goto L5;
        L9:
            return false;
        L5:
            if (r4.getViewLayoutPosition() < 0) goto L9;
            if (r4.getViewLayoutPosition() >= r3.c()) goto L9;
            return true;
        }

        void e() {
            this.b = -1;
            this.c = Integer.MIN_VALUE;
            this.d = false;
            this.e = false;
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.b + ", mCoordinate=" + this.c + ", mLayoutFromEnd=" + this.d + ", mValid=" + this.e + '}';
        }
    }

    protected static class b {
        public int a;
        public boolean b;
        public boolean c;
        public boolean d;

        protected b() {
        }

        void a() {
            this.a = 0;
            this.b = false;
            this.c = false;
            this.d = false;
        }
    }

    static class c {
        boolean a;
        int b;
        int c;
        int d;
        int e;
        int f;
        int g;
        int h;
        int i;
        boolean j;
        int k;
        List<RecyclerView.a0> l;
        boolean m;

        c() {
            this.a = true;
        }

        private View e() {
            int r0 = this.l.size();
            int r1 = 0;
        L3:
            if (r1 >= r0) goto L12;
            View r2 = this.l.get(r1).itemView;
            RecyclerView.LayoutParams r3 = (RecyclerView.LayoutParams) r2.getLayoutParams();
            if (r3.isItemRemoved() == true) goto L11;
            if (this.d != r3.getViewLayoutPosition()) goto L11;
            b(r2);
            return r2;
        L11:
            r1 = r1 + 1;
            goto L3
        L12:
            return null;
        }

        public void a() {
            b(null);
        }

        public void b(View r1) {
            View r2 = f(r1);
            if (r2 != null) goto L5;
            int r3 = -1;
        L6:
            this.d = r3;
            return;
        L5:
            r3 = ((RecyclerView.LayoutParams) r2.getLayoutParams()).getViewLayoutPosition();
            goto L6
        }

        boolean c(RecyclerView.x r2) {
            int r0 = this.d;
            if (r0 >= 0) goto L5;
        L7:
            return false;
        L5:
            if (r0 >= r2.c()) goto L7;
            return true;
        }

        View d(RecyclerView.s r3) {
            if (this.l != null) goto L5;
            View r4 = r3.o(this.d);
            this.d += this.e;
            return r4;
        L5:
            return e();
        }

        public View f(View r8) {
            int r0 = this.l.size();
            View r1 = null;
            int r2 = Integer.MAX_VALUE;
            int r3 = 0;
        L3:
            if (r3 >= r0) goto L18;
            View r4 = this.l.get(r3).itemView;
            RecyclerView.LayoutParams r5 = (RecyclerView.LayoutParams) r4.getLayoutParams();
            if (r4 == r8) goto L17;
            if (r5.isItemRemoved() == true) goto L17;
            int r6 = (r5.getViewLayoutPosition() - this.d) * this.e;
            if (r6 < 0) goto L17;
            if (r6 >= r2) goto L17;
            r1 = r4;
            if (r6 == 0) goto L18;
            r2 = r6;
        L17:
            r3 = r3 + 1;
        L18:
            return r1;
        }
    }

    public LinearLayoutManager(Context r3) {
        this(r3, 1, false);
    }

    public LinearLayoutManager(Context r1, int r2, boolean r3) {
        this.mOrientation = 1;
        this.mSmoothScrollbarEnabled = true;
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mAnchorInfo = new a();
        this.mLayoutChunkResult = new b();
        this.mInitialPrefetchItemCount = 2;
        this.mReusableIntPair = new int[2];
        setOrientation(r2);
        setReverseLayout(r3);
    }

    public LinearLayoutManager(Context r2, AttributeSet r3, int r4, int r5) {
        this.mOrientation = 1;
        this.mSmoothScrollbarEnabled = true;
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mAnchorInfo = new a();
        this.mLayoutChunkResult = new b();
        this.mInitialPrefetchItemCount = 2;
        this.mReusableIntPair = new int[2];
        RecyclerView.m.d r6 = RecyclerView.m.getProperties(r2, r3, r4, r5);
        setOrientation(r6.a);
        setReverseLayout(r6.c);
        setStackFromEnd(r6.d);
    }

    private int computeScrollExtent(RecyclerView.x r7) {
        if (getChildCount() != 0) goto L6;
        return 0;
    L6:
        ensureLayoutState();
        return x.a(r7, this.mOrientationHelper, findFirstVisibleChildClosestToStart(!this.mSmoothScrollbarEnabled, true), findFirstVisibleChildClosestToEnd(!this.mSmoothScrollbarEnabled, true), this, this.mSmoothScrollbarEnabled);
    }

    private int computeScrollOffset(RecyclerView.x r8) {
        if (getChildCount() != 0) goto L6;
        return 0;
    L6:
        ensureLayoutState();
        return x.b(r8, this.mOrientationHelper, findFirstVisibleChildClosestToStart(!this.mSmoothScrollbarEnabled, true), findFirstVisibleChildClosestToEnd(!this.mSmoothScrollbarEnabled, true), this, this.mSmoothScrollbarEnabled, this.mShouldReverseLayout);
    }

    private int computeScrollRange(RecyclerView.x r7) {
        if (getChildCount() != 0) goto L6;
        return 0;
    L6:
        ensureLayoutState();
        return x.c(r7, this.mOrientationHelper, findFirstVisibleChildClosestToStart(!this.mSmoothScrollbarEnabled, true), findFirstVisibleChildClosestToEnd(!this.mSmoothScrollbarEnabled, true), this, this.mSmoothScrollbarEnabled);
    }

    private View findFirstPartiallyOrCompletelyInvisibleChild() {
        return findOnePartiallyOrCompletelyInvisibleChild(0, getChildCount());
    }

    private View findLastPartiallyOrCompletelyInvisibleChild() {
        return findOnePartiallyOrCompletelyInvisibleChild(getChildCount() - 1, -1);
    }

    private View findPartiallyOrCompletelyInvisibleChildClosestToEnd() {
        if (this.mShouldReverseLayout == false) goto L6;
        return findFirstPartiallyOrCompletelyInvisibleChild();
    L6:
        return findLastPartiallyOrCompletelyInvisibleChild();
    }

    private View findPartiallyOrCompletelyInvisibleChildClosestToStart() {
        if (this.mShouldReverseLayout == false) goto L6;
        return findLastPartiallyOrCompletelyInvisibleChild();
    L6:
        return findFirstPartiallyOrCompletelyInvisibleChild();
    }

    private int fixLayoutEndGap(int r2, RecyclerView.s r3, RecyclerView.x r4, boolean r5) {
        int r0 = this.mOrientationHelper.i() - r2;
        if (r0 <= 0) goto L11;
        int r6 = -scrollBy(-r0, r3, r4);
        int r7 = r2 + r6;
        if (r5 == false) goto L10;
        int r8 = this.mOrientationHelper.i() - r7;
        if (r8 <= 0) goto L10;
        this.mOrientationHelper.s(r8);
        return r8 + r6;
    L10:
        return r6;
    L11:
        return 0;
    }

    private int fixLayoutStartGap(int r2, RecyclerView.s r3, RecyclerView.x r4, boolean r5) {
        int r0 = r2 - this.mOrientationHelper.n();
        if (r0 <= 0) goto L10;
        int r6 = -scrollBy(r0, r3, r4);
        int r7 = r2 + r6;
        if (r5 == false) goto L12;
        int r8 = r7 - this.mOrientationHelper.n();
        if (r8 <= 0) goto L13;
        this.mOrientationHelper.s(-r8);
        return r6 - r8;
    L13:
        return r6;
    L12:
        return r6;
    L10:
        return 0;
    }

    private View getChildClosestToEnd() {
        if (this.mShouldReverseLayout == false) goto L5;
        int r0 = 0;
    L7:
        return getChildAt(r0);
    L5:
        r0 = getChildCount() - 1;
        goto L7
    }

    private View getChildClosestToStart() {
        if (this.mShouldReverseLayout == false) goto L5;
        int r0 = getChildCount() - 1;
    L7:
        return getChildAt(r0);
    L5:
        r0 = 0;
        goto L7
    }

    private void layoutForPredictiveAnimations(RecyclerView.s r16, RecyclerView.x r17, int r18, int r19) {
        if (r17.h() == true) goto L5;
        return;
    L5:
        if (getChildCount() != 0) goto L7;
        return;
    L7:
        if (r17.f() == false) goto L9;
        return;
    L9:
        if (supportsPredictiveItemAnimations() == false) goto L42;
        List<RecyclerView.a0> r3 = r16.k();
        int r4 = r3.size();
        int r6 = getPosition(getChildAt(0));
        int r7 = 0;
        int r8 = 0;
        int r9 = 0;
    L12:
        if (r7 >= r4) goto L28;
        RecyclerView.a0 r10 = r3.get(r7);
        if (r10.isRemoved() == true) goto L27;
        byte r12 = 1;
        if (r10.getLayoutPosition() >= r6) goto L19;
        boolean r11 = true;
    L21:
        if (r11 == this.mShouldReverseLayout) goto L23;
        r12 = -1;
    L23:
        int r13 = this.mOrientationHelper.e(r10.itemView);
        if (r12 != (-1)) goto L26;
        r8 = r8 + r13;
        goto L27
    L26:
        r9 = r9 + r13;
        goto L27
    L19:
        r11 = false;
    L27:
        r7 = r7 + 1;
        goto L12
    L28:
        this.mLayoutState.l = r3;
        if (r8 <= 0) goto L31;
        updateLayoutStateToFillStart(getPosition(getChildClosestToStart()), r18);
        c r5 = this.mLayoutState;
        r5.h = r8;
        r5.c = 0;
        r5.a();
        fill(r16, this.mLayoutState, r17, false);
    L31:
        if (r9 <= 0) goto L33;
        updateLayoutStateToFillEnd(getPosition(getChildClosestToEnd()), r19);
        c r14 = this.mLayoutState;
        r14.h = r9;
        r14.c = 0;
        r14.a();
        fill(r16, this.mLayoutState, r17, false);
    L33:
        this.mLayoutState.l = null;
        return;
    }

    private void logChildren() {
        int r0 = 0;
    L4:
        if (r0 >= getChildCount()) goto L6;
        getChildAt(r0);
        r0 = r0 + 1;
        goto L4
    }

    private void recycleByLayoutState(RecyclerView.s r4, c r5) {
        if (r5.a == true) goto L5;
        return;
    L5:
        if (r5.m == true) goto L14;
        int r0 = r5.g;
        int r1 = r5.i;
        if (r5.f != (-1)) goto L10;
        recycleViewsFromEnd(r4, r0, r1);
        return;
    L10:
        recycleViewsFromStart(r4, r0, r1);
        return;
    }

    private void recycleChildren(RecyclerView.s r1, int r2, int r3) {
        if (r2 != r3) goto L4;
        return;
    L4:
        if (r3 <= r2) goto L8;
        int r4 = r3 - 1;
    L6:
        if (r4 < r2) goto L10;
        removeAndRecycleViewAt(r4, r1);
        r4 = r4 - 1;
        goto L6
    L10:
        return;
    L8:
        if (r2 <= r3) goto L13;
        removeAndRecycleViewAt(r2, r1);
        r2 = r2 - 1;
        goto L8
    }

    private void recycleViewsFromEnd(RecyclerView.s r5, int r6, int r7) {
        int r0 = getChildCount();
        if (r6 >= 0) goto L5;
        return;
    L5:
        int r1 = (this.mOrientationHelper.h() - r6) + r7;
        if (this.mShouldReverseLayout == false) goto L17;
        int r8 = 0;
    L8:
        if (r8 >= r0) goto L33;
        View r2 = getChildAt(r8);
        if (this.mOrientationHelper.g(r2) < r1) goto L15;
        if (this.mOrientationHelper.r(r2) < r1) goto L15;
        r8 = r8 + 1;
    L15:
        recycleChildren(r5, 0, r8);
        return;
    L33:
        return;
    L17:
        int r3 = r0 - 1;
        int r9 = r3;
    L18:
        if (r9 < 0) goto L34;
        View r10 = getChildAt(r9);
        if (this.mOrientationHelper.g(r10) < r1) goto L25;
        if (this.mOrientationHelper.r(r10) < r1) goto L25;
        r9 = r9 - 1;
    L25:
        recycleChildren(r5, r3, r9);
        return;
    }

    private void recycleViewsFromStart(RecyclerView.s r5, int r6, int r7) {
        if (r6 >= 0) goto L4;
        return;
    L4:
        int r8 = r6 - r7;
        int r9 = getChildCount();
        if (this.mShouldReverseLayout == false) goto L16;
        int r10 = r9 - 1;
        int r0 = r10;
    L7:
        if (r0 < 0) goto L32;
        View r1 = getChildAt(r0);
        if (this.mOrientationHelper.d(r1) > r8) goto L14;
        if (this.mOrientationHelper.q(r1) > r8) goto L14;
        r0 = r0 - 1;
    L14:
        recycleChildren(r5, r10, r0);
        return;
    L32:
        return;
    L16:
        int r2 = 0;
    L17:
        if (r2 >= r9) goto L33;
        View r3 = getChildAt(r2);
        if (this.mOrientationHelper.d(r3) > r8) goto L24;
        if (this.mOrientationHelper.q(r3) > r8) goto L24;
        r2 = r2 + 1;
    L24:
        recycleChildren(r5, 0, r2);
        return;
    }

    private void resolveShouldLayoutReverse() {
        if (this.mOrientation != 1) goto L5;
    L8:
        boolean r0 = this.mReverseLayout;
    L9:
        this.mShouldReverseLayout = r0;
        return;
    L5:
        if (isLayoutRTL() == false) goto L8;
        r0 = !this.mReverseLayout;
        goto L9
    }

    private boolean updateAnchorFromChildren(RecyclerView.s r6, RecyclerView.x r7, a r8) {
        boolean r1 = false;
        if (getChildCount() != 0) goto L5;
        return false;
    L5:
        View r0 = getFocusedChild();
        if (r0 != null) goto L8;
    L11:
        boolean r2 = this.mLastStackFromEnd;
        boolean r3 = this.mStackFromEnd;
        if (r2 == r3) goto L14;
        return false;
    L14:
        View r9 = findReferenceChild(r6, r7, r8.d, r3);
        if (r9 == null) goto L35;
        r8.b(r9, getPosition(r9));
        if (r7.f() == false) goto L19;
    L34:
        return true;
    L19:
        if (supportsPredictiveItemAnimations() == false) goto L34;
        int r10 = this.mOrientationHelper.g(r9);
        int r11 = this.mOrientationHelper.d(r9);
        int r4 = this.mOrientationHelper.n();
        int r5 = this.mOrientationHelper.i();
        if (r11 > r4) goto L24;
        if (r10 >= r4) goto L24;
        boolean r12 = true;
    L25:
        if (r10 < r5) goto L28;
        if (r11 <= r5) goto L28;
        r1 = true;
    L28:
        if (r12 == true) goto L31;
        if (r1 == false) goto L34;
    L31:
        if (r8.d == false) goto L33;
        r4 = r5;
    L33:
        r8.c = r4;
    L24:
        r12 = false;
        goto L25
    L35:
        return false;
    L8:
        if (r8.d(r0, r7) == false) goto L11;
        r8.c(r0, getPosition(r0));
        return true;
    }

    private boolean updateAnchorFromPendingData(RecyclerView.x r5, a r6) {
        boolean r1 = false;
        if (r5.f() == true) goto L62;
        int r0 = this.mPendingScrollPosition;
        if (r0 == (-1)) goto L62;
        if (r0 >= 0) goto L10;
    L61:
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        goto L62
    L10:
        if (r0 >= r5.c()) goto L61;
        r6.b = this.mPendingScrollPosition;
        SavedState r7 = this.mPendingSavedState;
        if (r7 == null) goto L23;
        if (r7.hasValidAnchor() == false) goto L23;
        boolean r8 = this.mPendingSavedState.mAnchorLayoutFromEnd;
        r6.d = r8;
        if (r8 == false) goto L19;
        int r9 = this.mOrientationHelper.i() - this.mPendingSavedState.mAnchorOffset;
    L20:
        r6.c = r9;
        return true;
    L19:
        r9 = this.mOrientationHelper.n() + this.mPendingSavedState.mAnchorOffset;
    L23:
        if (this.mPendingScrollPositionOffset != Integer.MIN_VALUE) goto L55;
        View r10 = findViewByPosition(this.mPendingScrollPosition);
        if (r10 == null) goto L44;
        if (this.mOrientationHelper.e(r10) <= this.mOrientationHelper.o()) goto L31;
        r6.a();
        return true;
    L31:
        if ((this.mOrientationHelper.g(r10) - this.mOrientationHelper.n()) >= 0) goto L35;
        r6.c = this.mOrientationHelper.n();
        r6.d = false;
        return true;
    L35:
        if ((this.mOrientationHelper.i() - this.mOrientationHelper.d(r10)) >= 0) goto L39;
        r6.c = this.mOrientationHelper.i();
        r6.d = true;
        return true;
    L39:
        if (r6.d == false) goto L41;
        int r11 = this.mOrientationHelper.d(r10) + this.mOrientationHelper.p();
    L42:
        r6.c = r11;
    L54:
        return true;
    L41:
        r11 = this.mOrientationHelper.g(r10);
        goto L42
    L44:
        if (getChildCount() <= 0) goto L53;
        int r12 = getPosition(getChildAt(0));
        if (this.mPendingScrollPosition >= r12) goto L48;
        boolean r13 = true;
    L50:
        if (r13 != this.mShouldReverseLayout) goto L52;
        r1 = true;
    L52:
        r6.d = r1;
        goto L53
    L48:
        r13 = false;
    L53:
        r6.a();
        goto L54
    L55:
        boolean r14 = this.mShouldReverseLayout;
        r6.d = r14;
        if (r14 == false) goto L58;
        int r15 = this.mOrientationHelper.i() - this.mPendingScrollPositionOffset;
    L59:
        r6.c = r15;
        return true;
    L58:
        r15 = this.mOrientationHelper.n() + this.mPendingScrollPositionOffset;
    L62:
        return false;
    }

    private void updateAnchorInfoForLayout(RecyclerView.s r2, RecyclerView.x r3, a r4) {
        if (updateAnchorFromPendingData(r3, r4) == false) goto L6;
        return;
    L6:
        if (updateAnchorFromChildren(r2, r3, r4) == false) goto L8;
        return;
    L8:
        r4.a();
        if (this.mStackFromEnd == false) goto L11;
        int r5 = r3.c() - 1;
    L12:
        r4.b = r5;
        return;
    L11:
        r5 = 0;
        goto L12
    }

    private void updateLayoutState(int r5, int r6, boolean r7, RecyclerView.x r8) {
        this.mLayoutState.m = resolveIsInfinite();
        this.mLayoutState.f = r5;
        int[] r0 = this.mReusableIntPair;
        boolean r1 = false;
        r0[0] = 0;
        int r2 = 1;
        r0[1] = 0;
        calculateExtraLayoutSpace(r8, r0);
        int r9 = Math.max(0, this.mReusableIntPair[0]);
        int r3 = Math.max(0, this.mReusableIntPair[1]);
        if (r5 != 1) goto L5;
        r1 = true;
    L5:
        c r10 = this.mLayoutState;
        if (r1 == false) goto L8;
        int r4 = r3;
    L9:
        r10.h = r4;
        if (r1 == true) goto L13;
        r9 = r3;
    L13:
        r10.i = r9;
        if (r1 == false) goto L19;
        r10.h = r4 + this.mOrientationHelper.j();
        View r11 = getChildClosestToEnd();
        c r12 = this.mLayoutState;
        if (this.mShouldReverseLayout == false) goto L18;
        r2 = -1;
    L18:
        r12.e = r2;
        int r13 = getPosition(r11);
        c r14 = this.mLayoutState;
        r12.d = r13 + r14.e;
        r14.b = this.mOrientationHelper.d(r11);
        int r15 = this.mOrientationHelper.d(r11) - this.mOrientationHelper.i();
    L24:
        c r16 = this.mLayoutState;
        r16.c = r6;
        if (r7 == false) goto L27;
        r16.c = r6 - r15;
    L27:
        r16.g = r15;
        return;
    L19:
        View r17 = getChildClosestToStart();
        this.mLayoutState.h += this.mOrientationHelper.n();
        c r18 = this.mLayoutState;
        if (this.mShouldReverseLayout == true) goto L23;
        r2 = -1;
    L23:
        r18.e = r2;
        int r19 = getPosition(r17);
        c r20 = this.mLayoutState;
        r18.d = r19 + r20.e;
        r20.b = this.mOrientationHelper.g(r17);
        r15 = (-this.mOrientationHelper.g(r17)) + this.mOrientationHelper.n();
        goto L24
    L8:
        r4 = r9;
        goto L9
    }

    private void updateLayoutStateToFillEnd(int r4, int r5) {
        c r0 = this.mLayoutState;
        r0.c = this.mOrientationHelper.i() - r5;
        c r1 = this.mLayoutState;
        if (this.mShouldReverseLayout == false) goto L5;
        int r2 = -1;
    L6:
        r1.e = r2;
        r1.d = r4;
        r1.f = 1;
        r1.b = r5;
        r1.g = Integer.MIN_VALUE;
        return;
    L5:
        r2 = 1;
        goto L6
    }

    private void updateLayoutStateToFillEnd(a r2) {
        updateLayoutStateToFillEnd(r2.b, r2.c);
    }

    private void updateLayoutStateToFillStart(int r3, int r4) {
        c r0 = this.mLayoutState;
        r0.c = r4 - this.mOrientationHelper.n();
        c r1 = this.mLayoutState;
        r1.d = r3;
        if (this.mShouldReverseLayout == false) goto L5;
        int r5 = 1;
    L6:
        r1.e = r5;
        r1.f = -1;
        r1.b = r4;
        r1.g = Integer.MIN_VALUE;
        return;
    L5:
        r5 = -1;
        goto L6
    }

    private void updateLayoutStateToFillStart(a r2) {
        updateLayoutStateToFillStart(r2.b, r2.c);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void assertNotInLayoutOrScroll(String r2) {
        if (this.mPendingSavedState != null) goto L6;
        super.assertNotInLayoutOrScroll(r2);
        return;
    }

    protected void calculateExtraLayoutSpace(@NonNull RecyclerView.x r4, @NonNull int[] r5) {
        int r6 = getExtraLayoutSpace(r4);
        if (this.mLayoutState.f != (-1)) goto L5;
        int r0 = 0;
    L6:
        r5[0] = r6;
        r5[1] = r0;
        return;
    L5:
        r0 = r6;
        r6 = 0;
        goto L6
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean canScrollHorizontally() {
        if (this.mOrientation != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean canScrollVertically() {
        if (this.mOrientation == 1) goto L7;
        return false;
    L7:
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void collectAdjacentPrefetchPositions(int r2, int r3, RecyclerView.x r4, RecyclerView.m.c r5) {
        if (this.mOrientation == 0) goto L7;
        r2 = r3;
    L7:
        if (getChildCount() == 0) goto L16;
        if (r2 == 0) goto L17;
        ensureLayoutState();
        if (r2 <= 0) goto L13;
        int r0 = 1;
    L14:
        updateLayoutState(r0, Math.abs(r2), true, r4);
        collectPrefetchPositionsForLayoutState(r4, this.mLayoutState, r5);
        return;
    L13:
        r0 = -1;
        goto L14
    L17:
        return;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void collectInitialPrefetchPositions(int r6, RecyclerView.m.c r7) {
        SavedState r0 = this.mPendingSavedState;
        int r1 = -1;
        if (r0 != null) goto L5;
    L7:
        resolveShouldLayoutReverse();
        boolean r3 = this.mShouldReverseLayout;
        int r2 = this.mPendingScrollPosition;
        if (r2 != (-1)) goto L12;
        if (r3 == false) goto L11;
        r2 = r6 - 1;
        goto L12
    L11:
        r2 = 0;
    L12:
        if (r3 == true) goto L15;
        r1 = 1;
    L15:
        int r4 = 0;
    L17:
        if (r4 >= this.mInitialPrefetchItemCount) goto L21;
        if (r2 < 0) goto L25;
        if (r2 >= r6) goto L26;
        r7.a(r2, 0);
        r2 = r2 + r1;
        r4 = r4 + 1;
        goto L17
    L26:
        return;
    L25:
        return;
    L21:
        return;
    L5:
        if (r0.hasValidAnchor() == false) goto L7;
        SavedState r5 = this.mPendingSavedState;
        r3 = r5.mAnchorLayoutFromEnd;
        r2 = r5.mAnchorPosition;
        goto L12
    }

    void collectPrefetchPositionsForLayoutState(RecyclerView.x r2, c r3, RecyclerView.m.c r4) {
        int r0 = r3.d;
        if (r0 >= 0) goto L5;
        return;
    L5:
        if (r0 >= r2.c()) goto L9;
        r4.a(r0, Math.max(0, r3.g));
        return;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int computeHorizontalScrollExtent(RecyclerView.x r1) {
        return computeScrollExtent(r1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int computeHorizontalScrollOffset(RecyclerView.x r1) {
        return computeScrollOffset(r1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int computeHorizontalScrollRange(RecyclerView.x r1) {
        return computeScrollRange(r1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.w.b
    public PointF computeScrollVectorForPosition(int r4) {
        if (getChildCount() != 0) goto L6;
        return null;
    L6:
        boolean r0 = false;
        int r2 = 1;
        if (r4 >= getPosition(getChildAt(0))) goto L10;
        r0 = true;
    L10:
        if (r0 == this.mShouldReverseLayout) goto L13;
        r2 = -1;
    L13:
        if (this.mOrientation != 0) goto L17;
        return new PointF(r2, 0.0f);
    L17:
        return new PointF(0.0f, r2);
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

    int convertFocusDirectionToLayoutDirection(int r5) {
        if (r5 == 1) goto L43;
        if (r5 == 2) goto L36;
        if (r5 == 17) goto L31;
        if (r5 == 33) goto L26;
        if (r5 == 66) goto L21;
        if (r5 == 130) goto L16;
        return Integer.MIN_VALUE;
    L16:
        if (this.mOrientation == 1) goto L49;
        return Integer.MIN_VALUE;
    L49:
        return 1;
    L21:
        if (this.mOrientation == 0) goto L50;
        return Integer.MIN_VALUE;
    L50:
        return 1;
    L26:
        if (this.mOrientation == 1) goto L51;
        return Integer.MIN_VALUE;
    L51:
        return -1;
    L31:
        if (this.mOrientation == 0) goto L52;
        return Integer.MIN_VALUE;
    L52:
        return -1;
    L36:
        if (this.mOrientation != 1) goto L39;
        return 1;
    L39:
        if (isLayoutRTL() == false) goto L41;
        return -1;
    L41:
        return 1;
    L43:
        if (this.mOrientation != 1) goto L46;
        return -1;
    L46:
        if (isLayoutRTL() == false) goto L48;
        return 1;
    L48:
        return -1;
    }

    c createLayoutState() {
        return new c();
    }

    void ensureLayoutState() {
        if (this.mLayoutState != null) goto L6;
        this.mLayoutState = createLayoutState();
        return;
    }

    int fill(RecyclerView.s r8, c r9, RecyclerView.x r10, boolean r11) {
        int r0 = r9.c;
        int r1 = r9.g;
        if (r1 == Integer.MIN_VALUE) goto L7;
        if (r0 >= 0) goto L6;
        r9.g = r1 + r0;
    L6:
        recycleByLayoutState(r8, r9);
    L7:
        int r2 = r9.c + r9.h;
        b r3 = this.mLayoutChunkResult;
    L9:
        if (r9.m == true) goto L12;
        if (r2 > 0) goto L12;
    L33:
        return r0 - r9.c;
    L12:
        if (r9.c(r10) == false) goto L33;
        r3.a();
        layoutChunk(r8, r10, r9, r3);
        if (r3.b == true) goto L33;
        r9.b += r3.a * r9.f;
        if (r3.c == true) goto L19;
    L22:
        int r4 = r9.c;
        int r5 = r3.a;
        r9.c = r4 - r5;
        r2 = r2 - r5;
    L23:
        int r6 = r9.g;
        if (r6 == Integer.MIN_VALUE) goto L29;
        int r7 = r6 + r3.a;
        r9.g = r7;
        int r12 = r9.c;
        if (r12 >= 0) goto L28;
        r9.g = r7 + r12;
    L28:
        recycleByLayoutState(r8, r9);
    L29:
        if (r11 == false) goto L9;
        if (r3.d == false) goto L9;
    L19:
        if (r9.l != null) goto L22;
        if (r10.f() == true) goto L23;
        goto L22
    }

    public int findFirstCompletelyVisibleItemPosition() {
        View r0 = findOneVisibleChild(0, getChildCount(), true, false);
        if (r0 != null) goto L6;
        return -1;
    L6:
        return getPosition(r0);
    }

    View findFirstVisibleChildClosestToEnd(boolean r3, boolean r4) {
        if (this.mShouldReverseLayout == false) goto L7;
        int r0 = 0;
        int r1 = getChildCount();
    L6:
        return findOneVisibleChild(r0, r1, r3, r4);
    L7:
        r0 = getChildCount() - 1;
        r1 = -1;
        goto L6
    }

    View findFirstVisibleChildClosestToStart(boolean r3, boolean r4) {
        if (this.mShouldReverseLayout == false) goto L7;
        int r0 = getChildCount() - 1;
        int r1 = -1;
    L6:
        return findOneVisibleChild(r0, r1, r3, r4);
    L7:
        r0 = 0;
        r1 = getChildCount();
        goto L6
    }

    public int findFirstVisibleItemPosition() {
        View r0 = findOneVisibleChild(0, getChildCount(), false, true);
        if (r0 != null) goto L6;
        return -1;
    L6:
        return getPosition(r0);
    }

    public int findLastCompletelyVisibleItemPosition() {
        View r0 = findOneVisibleChild(getChildCount() - 1, -1, true, false);
        if (r0 != null) goto L6;
        return -1;
    L6:
        return getPosition(r0);
    }

    public int findLastVisibleItemPosition() {
        View r0 = findOneVisibleChild(getChildCount() - 1, -1, false, true);
        if (r0 != null) goto L6;
        return -1;
    L6:
        return getPosition(r0);
    }

    View findOnePartiallyOrCompletelyInvisibleChild(int r4, int r5) {
        ensureLayoutState();
        if (r5 <= r4) goto L5;
        byte r0 = 1;
    L8:
        if (r0 != 0) goto L12;
        return getChildAt(r4);
    L12:
        if (this.mOrientationHelper.g(getChildAt(r4)) >= this.mOrientationHelper.n()) goto L14;
        int r1 = 16644;
        int r2 = 16388;
    L16:
        if (this.mOrientation != 0) goto L18;
        ViewBoundsCheck r3 = this.mHorizontalBoundCheck;
    L20:
        return r3.a(r4, r5, r1, r2);
    L18:
        r3 = this.mVerticalBoundCheck;
        goto L20
    L14:
        r1 = 4161;
        r2 = 4097;
        goto L16
    L5:
        if (r5 >= r4) goto L7;
        r0 = -1;
        goto L8
    L7:
        r0 = 0;
        goto L8
    }

    View findOneVisibleChild(int r2, int r3, boolean r4, boolean r5) {
        ensureLayoutState();
        int r0 = 320;
        if (r4 == false) goto L5;
        int r6 = 24579;
    L6:
        if (r5 == true) goto L10;
        r0 = 0;
    L10:
        if (this.mOrientation != 0) goto L12;
        ViewBoundsCheck r7 = this.mHorizontalBoundCheck;
    L14:
        return r7.a(r2, r3, r6, r0);
    L12:
        r7 = this.mVerticalBoundCheck;
        goto L14
    L5:
        r6 = 320;
        goto L6
    }

    View findReferenceChild(RecyclerView.s r17, RecyclerView.x r18, boolean r19, boolean r20) {
        ensureLayoutState();
        int r1 = getChildCount();
        int r2 = -1;
        if (r20 == false) goto L5;
        int r3 = getChildCount() - 1;
        int r5 = -1;
    L6:
        int r6 = r18.c();
        int r7 = this.mOrientationHelper.n();
        int r8 = this.mOrientationHelper.i();
        View r9 = null;
        View r10 = null;
        View r11 = null;
    L7:
        if (r3 == r2) goto L37;
        View r12 = getChildAt(r3);
        int r13 = getPosition(r12);
        int r14 = this.mOrientationHelper.g(r12);
        int r15 = this.mOrientationHelper.d(r12);
        if (r13 < 0) goto L36;
        if (r13 >= r6) goto L36;
        if (((RecyclerView.LayoutParams) r12.getLayoutParams()).isItemRemoved() == false) goto L15;
        if (r11 != null) goto L36;
        r11 = r12;
        goto L36
    L15:
        if (r15 > r7) goto L18;
        if (r14 >= r7) goto L18;
        boolean r16 = true;
    L19:
        if (r14 < r8) goto L22;
        if (r15 <= r8) goto L22;
        boolean r110 = true;
    L23:
        if (r16 == true) goto L27;
        if (r110 == true) goto L27;
        return r12;
    L27:
        if (r19 == false) goto L32;
        if (r110 == true) goto L33;
        if (r9 != null) goto L36;
    L35:
        r9 = r12;
    L33:
        r10 = r12;
        goto L36
    L32:
        if (r16 == true) goto L33;
        if (r9 != null) goto L36;
    L22:
        r110 = false;
    L18:
        r16 = false;
    L36:
        r3 = r3 + r5;
        goto L7
    L37:
        if (r9 != null) goto L54;
        if (r10 == null) goto L42;
        return r10;
    L42:
        return r11;
    L54:
        return r9;
    L5:
        r2 = r1;
        r3 = 0;
        r5 = 1;
        goto L6
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public View findViewByPosition(int r3) {
        int r0 = getChildCount();
        if (r0 != 0) goto L6;
        return null;
    L6:
        int r1 = r3 - getPosition(getChildAt(0));
        if (r1 < 0) goto L13;
        if (r1 >= r0) goto L13;
        View r2 = getChildAt(r1);
        if (getPosition(r2) != r3) goto L13;
        return r2;
    L13:
        return super.findViewByPosition(r3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    @Deprecated
    protected int getExtraLayoutSpace(RecyclerView.x r1) {
        if (r1.e() == true) goto L5;
        return 0;
    L5:
        return this.mOrientationHelper.o();
    }

    public int getInitialPrefetchItemCount() {
        return this.mInitialPrefetchItemCount;
    }

    public int getOrientation() {
        return this.mOrientation;
    }

    public boolean getRecycleChildrenOnDetach() {
        return this.mRecycleChildrenOnDetach;
    }

    public boolean getReverseLayout() {
        return this.mReverseLayout;
    }

    public boolean getStackFromEnd() {
        return this.mStackFromEnd;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean isAutoMeasureEnabled() {
        return true;
    }

    protected boolean isLayoutRTL() {
        if (getLayoutDirection() == 1) goto L7;
        return false;
    L7:
        return true;
    }

    public boolean isSmoothScrollbarEnabled() {
        return this.mSmoothScrollbarEnabled;
    }

    void layoutChunk(RecyclerView.s r8, RecyclerView.x r9, c r10, b r11) {
        View r12 = r10.d(r8);
        if (r12 != null) goto L6;
        r11.b = true;
        return;
    L6:
        RecyclerView.LayoutParams r6 = (RecyclerView.LayoutParams) r12.getLayoutParams();
        if (r10.l != null) goto L15;
        boolean r0 = this.mShouldReverseLayout;
        if (r10.f != (-1)) goto L11;
        boolean r3 = true;
    L12:
        if (r0 != r3) goto L14;
        addView(r12);
    L22:
        measureChildWithMargins(r12, 0, 0);
        r11.a = this.mOrientationHelper.e(r12);
        if (this.mOrientation == 1) goto L25;
        int r1 = getPaddingTop();
        int r2 = this.mOrientationHelper.f(r12) + r1;
        int r4 = r10.f;
        int r13 = r10.b;
        if (r4 != (-1)) goto L35;
        int r5 = r13;
        int r7 = r1;
        int r14 = r2;
        int r15 = r13 - r11.a;
    L36:
        layoutDecoratedWithMargins(r12, r15, r7, r5, r14);
        if (r6.isItemRemoved() == false) goto L39;
    L40:
        r11.c = true;
    L41:
        r11.d = r12.hasFocusable();
        return;
    L39:
        if (r6.isItemChanged() == false) goto L41;
    L35:
        r7 = r1;
        r5 = r11.a + r13;
        r14 = r2;
        r15 = r13;
        goto L36
    L25:
        if (isLayoutRTL() == false) goto L27;
        int r16 = getWidth() - getPaddingRight();
        r15 = r16 - this.mOrientationHelper.f(r12);
    L28:
        int r17 = r10.f;
        int r18 = r10.b;
        if (r17 != (-1)) goto L31;
        r14 = r18;
        r5 = r16;
        r7 = r18 - r11.a;
        goto L36
    L31:
        r7 = r18;
        r5 = r16;
        r14 = r11.a + r18;
        goto L36
    L27:
        r15 = getPaddingLeft();
        r16 = this.mOrientationHelper.f(r12) + r15;
        goto L28
    L14:
        addView(r12, 0);
        goto L22
    L11:
        r3 = false;
        goto L12
    L15:
        boolean r19 = this.mShouldReverseLayout;
        if (r10.f != (-1)) goto L18;
        boolean r20 = true;
    L19:
        if (r19 != r20) goto L21;
        addDisappearingView(r12);
        goto L22
    L21:
        addDisappearingView(r12, 0);
        goto L22
    L18:
        r20 = false;
        goto L19
    }

    void onAnchorReady(RecyclerView.s r1, RecyclerView.x r2, a r3, int r4) {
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
    public View onFocusSearchFailed(View r4, int r5, RecyclerView.s r6, RecyclerView.x r7) {
        resolveShouldLayoutReverse();
        if (getChildCount() != 0) goto L5;
        return null;
    L5:
        int r8 = convertFocusDirectionToLayoutDirection(r5);
        if (r8 != Integer.MIN_VALUE) goto L8;
        return null;
    L8:
        ensureLayoutState();
        updateLayoutState(r8, (int) (this.mOrientationHelper.o() * 0.33333334f), false, r7);
        c r1 = this.mLayoutState;
        r1.g = Integer.MIN_VALUE;
        r1.a = false;
        fill(r6, r1, r7, true);
        if (r8 != (-1)) goto L11;
        View r9 = findPartiallyOrCompletelyInvisibleChildClosestToStart();
    L12:
        if (r8 != (-1)) goto L14;
        View r10 = getChildClosestToStart();
    L16:
        if (r10.hasFocusable() == false) goto L20;
        if (r9 != null) goto L19;
        return null;
    L19:
        return r10;
    L20:
        return r9;
    L14:
        r10 = getChildClosestToEnd();
        goto L16
    L11:
        r9 = findPartiallyOrCompletelyInvisibleChildClosestToEnd();
        goto L12
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onInitializeAccessibilityEvent(AccessibilityEvent r2) {
        super.onInitializeAccessibilityEvent(r2);
        if (getChildCount() <= 0) goto L6;
        r2.setFromIndex(findFirstVisibleItemPosition());
        r2.setToIndex(findLastVisibleItemPosition());
        return;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onLayoutChildren(RecyclerView.s r9, RecyclerView.x r10) {
        int r1 = -1;
        if (this.mPendingSavedState != null) goto L7;
        if (this.mPendingScrollPosition != (-1)) goto L7;
    L10:
        SavedState r0 = this.mPendingSavedState;
        if (r0 != null) goto L13;
    L15:
        ensureLayoutState();
        this.mLayoutState.a = false;
        resolveShouldLayoutReverse();
        View r2 = getFocusedChild();
        a r3 = this.mAnchorInfo;
        if (r3.e == true) goto L18;
    L28:
        r3.e();
        a r4 = this.mAnchorInfo;
        r4.d = this.mShouldReverseLayout ^ this.mStackFromEnd;
        updateAnchorInfoForLayout(r9, r10, r4);
        this.mAnchorInfo.e = true;
    L29:
        c r5 = this.mLayoutState;
        if (r5.k < 0) goto L32;
        int r6 = 1;
    L33:
        r5.f = r6;
        int[] r7 = this.mReusableIntPair;
        r7[0] = 0;
        r7[1] = 0;
        calculateExtraLayoutSpace(r10, r7);
        int r8 = Math.max(0, this.mReusableIntPair[0]) + this.mOrientationHelper.n();
        int r11 = Math.max(0, this.mReusableIntPair[1]) + this.mOrientationHelper.j();
        if (r10.f() == false) goto L49;
        int r12 = this.mPendingScrollPosition;
        if (r12 == (-1)) goto L49;
        if (this.mPendingScrollPositionOffset == Integer.MIN_VALUE) goto L49;
        View r13 = findViewByPosition(r12);
        if (r13 == null) goto L49;
        if (this.mShouldReverseLayout == false) goto L44;
        int r14 = this.mOrientationHelper.i() - this.mOrientationHelper.d(r13);
        int r15 = this.mPendingScrollPositionOffset;
    L45:
        int r16 = r14 - r15;
        if (r16 <= 0) goto L48;
        r8 = r8 + r16;
        goto L49
    L48:
        r11 = r11 - r16;
        goto L49
    L44:
        r15 = this.mOrientationHelper.g(r13) - this.mOrientationHelper.n();
        r14 = this.mPendingScrollPositionOffset;
    L49:
        a r17 = this.mAnchorInfo;
        if (r17.d == false) goto L55;
        if (this.mShouldReverseLayout == false) goto L56;
    L53:
        r1 = 1;
    L56:
        onAnchorReady(r9, r10, r17, r1);
        detachAndScrapAttachedViews(r9);
        this.mLayoutState.m = resolveIsInfinite();
        this.mLayoutState.j = r10.f();
        this.mLayoutState.i = 0;
        a r18 = this.mAnchorInfo;
        if (r18.d == false) goto L64;
        updateLayoutStateToFillStart(r18);
        c r19 = this.mLayoutState;
        r19.h = r8;
        fill(r9, r19, r10, false);
        c r20 = this.mLayoutState;
        int r21 = r20.b;
        int r22 = r20.d;
        int r23 = r20.c;
        if (r23 <= 0) goto L61;
        r11 = r11 + r23;
    L61:
        updateLayoutStateToFillEnd(this.mAnchorInfo);
        c r24 = this.mLayoutState;
        r24.h = r11;
        r24.d += r24.e;
        fill(r9, r24, r10, false);
        c r25 = this.mLayoutState;
        int r26 = r25.b;
        int r27 = r25.c;
        if (r27 <= 0) goto L71;
        updateLayoutStateToFillStart(r22, r21);
        c r28 = this.mLayoutState;
        r28.h = r27;
        fill(r9, r28, r10, false);
        r21 = this.mLayoutState.b;
    L71:
        if (getChildCount() > 0) goto L73;
    L77:
        layoutForPredictiveAnimations(r9, r10, r21, r26);
        if (r10.f() == true) goto L80;
        this.mOrientationHelper.t();
    L81:
        this.mLastStackFromEnd = this.mStackFromEnd;
        return;
    L80:
        this.mAnchorInfo.e();
        goto L81
    L73:
        if ((this.mShouldReverseLayout ^ this.mStackFromEnd) == false) goto L75;
        int r29 = fixLayoutEndGap(r26, r9, r10, true);
        int r30 = r21 + r29;
        int r31 = r26 + r29;
        int r32 = fixLayoutStartGap(r30, r9, r10, false);
    L76:
        r21 = r30 + r32;
        r26 = r31 + r32;
        goto L77
    L75:
        int r33 = fixLayoutStartGap(r21, r9, r10, true);
        r30 = r21 + r33;
        r31 = r26 + r33;
        r32 = fixLayoutEndGap(r31, r9, r10, false);
        goto L76
    L64:
        updateLayoutStateToFillEnd(r18);
        c r34 = this.mLayoutState;
        r34.h = r11;
        fill(r9, r34, r10, false);
        c r35 = this.mLayoutState;
        r26 = r35.b;
        int r36 = r35.d;
        int r37 = r35.c;
        if (r37 <= 0) goto L67;
        r8 = r8 + r37;
    L67:
        updateLayoutStateToFillStart(this.mAnchorInfo);
        c r38 = this.mLayoutState;
        r38.h = r8;
        r38.d += r38.e;
        fill(r9, r38, r10, false);
        c r39 = this.mLayoutState;
        r21 = r39.b;
        int r40 = r39.c;
        if (r40 <= 0) goto L71;
        updateLayoutStateToFillEnd(r36, r26);
        c r41 = this.mLayoutState;
        r41.h = r40;
        fill(r9, r41, r10, false);
        r26 = this.mLayoutState.b;
        goto L71
    L55:
        if (this.mShouldReverseLayout == false) goto L53;
    L32:
        r6 = -1;
        goto L33
    L18:
        if (this.mPendingScrollPosition != (-1)) goto L28;
        if (this.mPendingSavedState != null) goto L28;
        if (r2 == null) goto L29;
        if (this.mOrientationHelper.g(r2) < this.mOrientationHelper.i()) goto L26;
    L27:
        this.mAnchorInfo.c(r2, getPosition(r2));
        goto L29
    L26:
        if (this.mOrientationHelper.d(r2) > this.mOrientationHelper.n()) goto L29;
    L13:
        if (r0.hasValidAnchor() == false) goto L15;
        this.mPendingScrollPosition = this.mPendingSavedState.mAnchorPosition;
    L7:
        if (r10.c() != 0) goto L10;
        removeAndRecycleAllViews(r9);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onLayoutCompleted(RecyclerView.x r1) {
        super.onLayoutCompleted(r1);
        this.mPendingSavedState = null;
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mAnchorInfo.e();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onRestoreInstanceState(Parcelable r3) {
        if ((r3 instanceof SavedState) == false) goto L9;
        SavedState r4 = (SavedState) r3;
        this.mPendingSavedState = r4;
        if (this.mPendingScrollPosition == (-1)) goto L7;
        r4.invalidateAnchor();
    L7:
        requestLayout();
        return;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public Parcelable onSaveInstanceState() {
        if (this.mPendingSavedState != null) goto L5;
        SavedState r0 = new SavedState();
        if (getChildCount() <= 0) goto L12;
        ensureLayoutState();
        boolean r1 = this.mLastStackFromEnd ^ this.mShouldReverseLayout;
        r0.mAnchorLayoutFromEnd = r1;
        if (r1 == false) goto L11;
        View r2 = getChildClosestToEnd();
        r0.mAnchorOffset = this.mOrientationHelper.i() - this.mOrientationHelper.d(r2);
        r0.mAnchorPosition = getPosition(r2);
    L13:
        return r0;
    L11:
        View r3 = getChildClosestToStart();
        r0.mAnchorPosition = getPosition(r3);
        r0.mAnchorOffset = this.mOrientationHelper.g(r3) - this.mOrientationHelper.n();
        goto L13
    L12:
        r0.invalidateAnchor();
        goto L13
    L5:
        return new SavedState(this.mPendingSavedState);
    }

    @Override // androidx.recyclerview.widget.l.i
    public void prepareForDrop(@NonNull View r4, @NonNull View r5, int r6, int r7) {
        assertNotInLayoutOrScroll("Cannot drop a view during a scroll or layout calculation");
        ensureLayoutState();
        resolveShouldLayoutReverse();
        int r8 = getPosition(r4);
        int r9 = getPosition(r5);
        if (r8 >= r9) goto L5;
        byte r10 = 1;
    L7:
        if (this.mShouldReverseLayout == false) goto L11;
        if (r10 != 1) goto L10;
        scrollToPositionWithOffset(r9, this.mOrientationHelper.i() - (this.mOrientationHelper.g(r5) + this.mOrientationHelper.e(r4)));
        return;
    L10:
        int r11 = this.mOrientationHelper.i() - this.mOrientationHelper.d(r5);
    L13:
        scrollToPositionWithOffset(r9, r11);
        return;
    L11:
        if (r10 != (-1)) goto L14;
        r11 = this.mOrientationHelper.g(r5);
        goto L13
    L14:
        scrollToPositionWithOffset(r9, this.mOrientationHelper.d(r5) - this.mOrientationHelper.e(r4));
        return;
    L5:
        r10 = -1;
        goto L7
    }

    boolean resolveIsInfinite() {
        if (this.mOrientationHelper.l() == 0) goto L5;
    L7:
        return false;
    L5:
        if (this.mOrientationHelper.h() != 0) goto L7;
        return true;
    }

    int scrollBy(int r6, RecyclerView.s r7, RecyclerView.x r8) {
        if (getChildCount() == 0) goto L17;
        if (r6 == 0) goto L17;
        ensureLayoutState();
        this.mLayoutState.a = true;
        if (r6 <= 0) goto L9;
        int r0 = 1;
    L10:
        int r3 = Math.abs(r6);
        updateLayoutState(r0, r3, true, r8);
        c r2 = this.mLayoutState;
        int r4 = r2.g + fill(r7, r2, r8, false);
        if (r4 >= 0) goto L13;
        return 0;
    L13:
        if (r3 <= r4) goto L15;
        r6 = r0 * r4;
    L15:
        this.mOrientationHelper.s(-r6);
        this.mLayoutState.k = r6;
        return r6;
    L9:
        r0 = -1;
    L17:
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int scrollHorizontallyBy(int r3, RecyclerView.s r4, RecyclerView.x r5) {
        if (this.mOrientation != 1) goto L7;
        return 0;
    L7:
        return scrollBy(r3, r4, r5);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void scrollToPosition(int r1) {
        this.mPendingScrollPosition = r1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        SavedState r2 = this.mPendingSavedState;
        if (r2 == null) goto L5;
        r2.invalidateAnchor();
    L5:
        requestLayout();
    }

    public void scrollToPositionWithOffset(int r1, int r2) {
        this.mPendingScrollPosition = r1;
        this.mPendingScrollPositionOffset = r2;
        SavedState r3 = this.mPendingSavedState;
        if (r3 == null) goto L5;
        r3.invalidateAnchor();
    L5:
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int scrollVerticallyBy(int r2, RecyclerView.s r3, RecyclerView.x r4) {
        if (this.mOrientation != 0) goto L7;
        return 0;
    L7:
        return scrollBy(r2, r3, r4);
    }

    public void setInitialPrefetchItemCount(int r1) {
        this.mInitialPrefetchItemCount = r1;
    }

    public void setOrientation(int r4) {
        if (r4 != 0) goto L4;
    L8:
        assertNotInLayoutOrScroll(null);
        if (r4 == this.mOrientation) goto L11;
    L12:
        u r0 = u.b(this, r4);
        this.mOrientationHelper = r0;
        this.mAnchorInfo.a = r0;
        this.mOrientation = r4;
        requestLayout();
        return;
    L11:
        if (this.mOrientationHelper == null) goto L12;
        return;
    L4:
        if (r4 == 1) goto L8;
        throw new IllegalArgumentException("invalid orientation:" + r4);
    }

    public void setRecycleChildrenOnDetach(boolean r1) {
        this.mRecycleChildrenOnDetach = r1;
    }

    public void setReverseLayout(boolean r2) {
        assertNotInLayoutOrScroll(null);
        if (r2 != this.mReverseLayout) goto L5;
        return;
    L5:
        this.mReverseLayout = r2;
        requestLayout();
    }

    public void setSmoothScrollbarEnabled(boolean r1) {
        this.mSmoothScrollbarEnabled = r1;
    }

    public void setStackFromEnd(boolean r2) {
        assertNotInLayoutOrScroll(null);
        if (this.mStackFromEnd != r2) goto L5;
        return;
    L5:
        this.mStackFromEnd = r2;
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    boolean shouldMeasureTwice() {
        if (getHeightMode() != 1073741824) goto L5;
    L9:
        return false;
    L5:
        if (getWidthMode() == 1073741824) goto L9;
        if (hasFlexibleChildInBothOrientations() == false) goto L9;
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void smoothScrollToPosition(RecyclerView r1, RecyclerView.x r2, int r3) {
        p r4 = new p(r1.getContext());
        r4.setTargetPosition(r3);
        startSmoothScroll(r4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean supportsPredictiveItemAnimations() {
        if (this.mPendingSavedState == null) goto L5;
    L7:
        return false;
    L5:
        if (this.mLastStackFromEnd != this.mStackFromEnd) goto L7;
        return true;
    }

    void validateChildOrder() {
        boolean r1 = true;
        if (getChildCount() >= 1) goto L5;
        return;
    L5:
        int r2 = getPosition(getChildAt(0));
        int r3 = this.mOrientationHelper.g(getChildAt(0));
        if (this.mShouldReverseLayout == false) goto L22;
        int r4 = 1;
    L9:
        if (r4 >= getChildCount()) goto L37;
        View r7 = getChildAt(r4);
        int r8 = getPosition(r7);
        int r9 = this.mOrientationHelper.g(r7);
        if (r8 < r2) goto L12;
        if (r9 > r3) goto L20;
        r4 = r4 + 1;
        goto L9
    L20:
        logChildren();
        throw new RuntimeException("detected invalid location");
    L12:
        logChildren();
        StringBuilder r5 = new StringBuilder();
        r5.append("detected invalid position. loc invalid? ");
        if (r9 < r3) goto L16;
        r1 = false;
    L16:
        r5.append(r1);
        throw new RuntimeException(r5.toString());
    L37:
        return;
    L22:
        int r6 = 1;
    L24:
        if (r6 >= getChildCount()) goto L44;
        View r10 = getChildAt(r6);
        int r11 = getPosition(r10);
        int r12 = this.mOrientationHelper.g(r10);
        if (r11 < r2) goto L27;
        if (r12 < r3) goto L35;
        r6 = r6 + 1;
        goto L24
    L35:
        logChildren();
        throw new RuntimeException("detected invalid location");
    L27:
        logChildren();
        StringBuilder r13 = new StringBuilder();
        r13.append("detected invalid position. loc invalid? ");
        if (r12 < r3) goto L31;
        r1 = false;
    L31:
        r13.append(r1);
        throw new RuntimeException(r13.toString());
    }
}
