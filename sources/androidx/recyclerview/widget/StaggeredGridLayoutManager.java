package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class StaggeredGridLayoutManager extends RecyclerView.m implements RecyclerView.w.b {
    private int a;
    c[] b;

    @NonNull
    u c;

    @NonNull
    u d;
    private int f;
    private int g;

    @NonNull
    private final o h;
    boolean i;
    boolean j;
    private BitSet k;
    int l;
    int m;
    LazySpanLookup n;
    private int o;
    private boolean p;
    private boolean q;
    private SavedState r;
    private int s;
    private final Rect t;
    private final b u;
    private boolean v;
    private boolean w;
    private int[] x;
    private final Runnable y;

    public static class LayoutParams extends RecyclerView.LayoutParams {
        c a;
        boolean b;

        public LayoutParams(int r1, int r2) {
            super(r1, r2);
        }

        public LayoutParams(Context r1, AttributeSet r2) {
            super(r1, r2);
        }

        public LayoutParams(ViewGroup.LayoutParams r1) {
            super(r1);
        }

        public LayoutParams(ViewGroup.MarginLayoutParams r1) {
            super(r1);
        }

        public final int c() {
            c r0 = this.a;
            if (r0 != null) goto L7;
            return -1;
        L7:
            return r0.e;
        }

        public boolean d() {
            return this.b;
        }

        public void e(boolean r1) {
            this.b = r1;
        }
    }

    static class LazySpanLookup {
        int[] a;
        List<FullSpanItem> b;

        @SuppressLint({"BanParcelableUsage"})
        static class FullSpanItem implements Parcelable {
            public static final Parcelable.Creator<FullSpanItem> CREATOR = null;
            int mGapDir;
            int[] mGapPerSpan;
            boolean mHasUnwantedGapAfter;
            int mPosition;

            class a implements Parcelable.Creator<FullSpanItem> {
                a() {
                }

                public FullSpanItem a(Parcel r2) {
                    return new FullSpanItem(r2);
                }

                public FullSpanItem[] b(int r1) {
                    return new FullSpanItem[r1];
                }

                @Override // android.os.Parcelable.Creator
                public /* bridge */ /* synthetic */ FullSpanItem createFromParcel(Parcel r1) {
                    return a(r1);
                }

                @Override // android.os.Parcelable.Creator
                public /* bridge */ /* synthetic */ FullSpanItem[] newArray(int r1) {
                    return b(r1);
                }
            }

            static {
                CREATOR = new a();
            }

            FullSpanItem() {
            }

            FullSpanItem(Parcel r3) {
                this.mPosition = r3.readInt();
                this.mGapDir = r3.readInt();
                boolean r1 = true;
                if (r3.readInt() == 1) goto L6;
                r1 = false;
            L6:
                this.mHasUnwantedGapAfter = r1;
                int r0 = r3.readInt();
                if (r0 <= 0) goto L10;
                int[] r2 = new int[r0];
                this.mGapPerSpan = r2;
                r3.readIntArray(r2);
                return;
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            int getGapForSpan(int r2) {
                int[] r0 = this.mGapPerSpan;
                if (r0 != null) goto L6;
                return 0;
            L6:
                return r0[r2];
            }

            public String toString() {
                return "FullSpanItem{mPosition=" + this.mPosition + ", mGapDir=" + this.mGapDir + ", mHasUnwantedGapAfter=" + this.mHasUnwantedGapAfter + ", mGapPerSpan=" + Arrays.toString(this.mGapPerSpan) + '}';
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel r2, int r3) {
                r2.writeInt(this.mPosition);
                r2.writeInt(this.mGapDir);
                r2.writeInt(this.mHasUnwantedGapAfter ? 1 : 0);
                int[] r4 = this.mGapPerSpan;
                if (r4 != null) goto L5;
            L7:
                r2.writeInt(0);
                return;
            L5:
                if (r4.length <= 0) goto L7;
                r2.writeInt(r4.length);
                r2.writeIntArray(this.mGapPerSpan);
            }
        }

        LazySpanLookup() {
        }

        private int i(int r5) {
            if (this.b != null) goto L5;
            return -1;
        L5:
            FullSpanItem r0 = f(r5);
            if (r0 == null) goto L8;
            this.b.remove(r0);
        L8:
            int r1 = this.b.size();
            int r2 = 0;
        L9:
            if (r2 >= r1) goto L14;
            if (this.b.get(r2).mPosition >= r5) goto L15;
            r2 = r2 + 1;
        L15:
            if (r2 == (-1)) goto L18;
            FullSpanItem r6 = this.b.get(r2);
            this.b.remove(r2);
            return r6.mPosition;
        L18:
            return -1;
        L14:
            r2 = -1;
            goto L15
        }

        private void l(int r4, int r5) {
            List<FullSpanItem> r0 = this.b;
            if (r0 != null) goto L5;
            return;
        L5:
            int r1 = r0.size() - 1;
        L6:
            if (r1 < 0) goto L12;
            FullSpanItem r2 = this.b.get(r1);
            int r3 = r2.mPosition;
            if (r3 < r4) goto L11;
            r2.mPosition = r3 + r5;
        L11:
            r1 = r1 - 1;
            goto L6
        }

        private void m(int r5, int r6) {
            List<FullSpanItem> r0 = this.b;
            if (r0 != null) goto L5;
            return;
        L5:
            int r1 = r5 + r6;
            int r2 = r0.size() - 1;
        L6:
            if (r2 < 0) goto L14;
            FullSpanItem r3 = this.b.get(r2);
            int r4 = r3.mPosition;
            if (r4 < r5) goto L13;
            if (r4 >= r1) goto L12;
            this.b.remove(r2);
            goto L13
        L12:
            r3.mPosition = r4 - r6;
        L13:
            r2 = r2 - 1;
            goto L6
        }

        public void a(FullSpanItem r6) {
            if (this.b != null) goto L5;
            this.b = new ArrayList();
        L5:
            int r0 = this.b.size();
            int r1 = 0;
        L6:
            if (r1 >= r0) goto L15;
            FullSpanItem r2 = this.b.get(r1);
            if (r2.mPosition != r6.mPosition) goto L11;
            this.b.remove(r1);
        L11:
            if (r2.mPosition >= r6.mPosition) goto L12;
            r1 = r1 + 1;
            goto L6
        L12:
            this.b.add(r1, r6);
            return;
        L15:
            this.b.add(r6);
        }

        void b() {
            int[] r0 = this.a;
            if (r0 == null) goto L5;
            Arrays.fill(r0, -1);
        L5:
            this.b = null;
        }

        void c(int r5) {
            int[] r0 = this.a;
            if (r0 != null) goto L6;
            int[] r6 = new int[Math.max(r5, 10) + 1];
            this.a = r6;
            Arrays.fill(r6, -1);
            return;
        L6:
            if (r5 < r0.length) goto L10;
            int[] r7 = new int[o(r5)];
            this.a = r7;
            System.arraycopy(r0, 0, r7, 0, r0.length);
            int[] r8 = this.a;
            Arrays.fill(r8, r0.length, r8.length, -1);
            return;
        }

        int d(int r3) {
            List<FullSpanItem> r0 = this.b;
            if (r0 == null) goto L11;
            int r1 = r0.size() - 1;
        L5:
            if (r1 < 0) goto L11;
            if (this.b.get(r1).mPosition < r3) goto L9;
            this.b.remove(r1);
        L9:
            r1 = r1 - 1;
        L11:
            return h(r3);
        }

        public FullSpanItem e(int r6, int r7, int r8, boolean r9) {
            List<FullSpanItem> r0 = this.b;
            if (r0 != null) goto L5;
            return null;
        L5:
            int r1 = r0.size();
            int r2 = 0;
        L6:
            if (r2 >= r1) goto L19;
            FullSpanItem r3 = this.b.get(r2);
            int r4 = r3.mPosition;
            if (r4 >= r7) goto L9;
            if (r4 < r6) goto L18;
            if (r8 == 0) goto L17;
            if (r3.mGapDir == r8) goto L17;
            if (r9 == false) goto L18;
            if (r3.mHasUnwantedGapAfter == false) goto L18;
        L17:
            return r3;
        L18:
            r2 = r2 + 1;
            goto L6
        L9:
            return null;
        L19:
            return null;
        }

        public FullSpanItem f(int r5) {
            List<FullSpanItem> r0 = this.b;
            if (r0 != null) goto L5;
            return null;
        L5:
            int r1 = r0.size() - 1;
        L6:
            if (r1 < 0) goto L11;
            FullSpanItem r2 = this.b.get(r1);
            if (r2.mPosition == r5) goto L9;
            r1 = r1 - 1;
            goto L6
        L9:
            return r2;
        L11:
            return null;
        }

        int g(int r3) {
            int[] r0 = this.a;
            if (r0 != null) goto L5;
            return -1;
        L5:
            if (r3 < r0.length) goto L8;
            return -1;
        L8:
            return r0[r3];
        }

        int h(int r4) {
            int[] r0 = this.a;
            if (r0 != null) goto L6;
            return -1;
        L6:
            if (r4 < r0.length) goto L8;
            return -1;
        L8:
            int r1 = i(r4);
            if (r1 != (-1)) goto L12;
            int[] r2 = this.a;
            Arrays.fill(r2, r4, r2.length, -1);
            return this.a.length;
        L12:
            int r3 = Math.min(r1 + 1, this.a.length);
            Arrays.fill(this.a, r4, r3, -1);
            return r3;
        }

        void j(int r4, int r5) {
            int[] r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            if (r4 >= r0.length) goto L10;
            int r1 = r4 + r5;
            c(r1);
            int[] r2 = this.a;
            System.arraycopy(r2, r4, r2, r1, (r2.length - r4) - r5);
            Arrays.fill(this.a, r4, r1, -1);
            l(r4, r5);
            return;
        }

        void k(int r5, int r6) {
            int[] r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            if (r5 >= r0.length) goto L10;
            int r1 = r5 + r6;
            c(r1);
            int[] r2 = this.a;
            System.arraycopy(r2, r1, r2, r5, (r2.length - r5) - r6);
            int[] r3 = this.a;
            Arrays.fill(r3, r3.length - r6, r3.length, -1);
            m(r5, r6);
            return;
        }

        void n(int r2, c r3) {
            c(r2);
            this.a[r2] = r3.e;
        }

        int o(int r2) {
            int r0 = this.a.length;
        L3:
            if (r0 > r2) goto L5;
            r0 = r0 * 2;
            goto L3
        L5:
            return r0;
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    @RestrictTo
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = null;
        boolean mAnchorLayoutFromEnd;
        int mAnchorPosition;
        List<LazySpanLookup.FullSpanItem> mFullSpanItems;
        boolean mLastLayoutRTL;
        boolean mReverseLayout;
        int[] mSpanLookup;
        int mSpanLookupSize;
        int[] mSpanOffsets;
        int mSpanOffsetsSize;
        int mVisibleAnchorPosition;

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

        SavedState(Parcel r4) {
            this.mAnchorPosition = r4.readInt();
            this.mVisibleAnchorPosition = r4.readInt();
            int r0 = r4.readInt();
            this.mSpanOffsetsSize = r0;
            if (r0 <= 0) goto L5;
            int[] r1 = new int[r0];
            this.mSpanOffsets = r1;
            r4.readIntArray(r1);
        L5:
            int r2 = r4.readInt();
            this.mSpanLookupSize = r2;
            if (r2 <= 0) goto L8;
            int[] r3 = new int[r2];
            this.mSpanLookup = r3;
            r4.readIntArray(r3);
        L8:
            boolean r5 = false;
            if (r4.readInt() != 1) goto L11;
            boolean r6 = true;
        L12:
            this.mReverseLayout = r6;
            if (r4.readInt() != 1) goto L15;
            boolean r7 = true;
        L16:
            this.mAnchorLayoutFromEnd = r7;
            if (r4.readInt() != 1) goto L19;
            r5 = true;
        L19:
            this.mLastLayoutRTL = r5;
            this.mFullSpanItems = r4.readArrayList(LazySpanLookup.FullSpanItem.class.getClassLoader());
            return;
        L15:
            r7 = false;
            goto L16
        L11:
            r6 = false;
            goto L12
        }

        public SavedState(SavedState r2) {
            this.mSpanOffsetsSize = r2.mSpanOffsetsSize;
            this.mAnchorPosition = r2.mAnchorPosition;
            this.mVisibleAnchorPosition = r2.mVisibleAnchorPosition;
            this.mSpanOffsets = r2.mSpanOffsets;
            this.mSpanLookupSize = r2.mSpanLookupSize;
            this.mSpanLookup = r2.mSpanLookup;
            this.mReverseLayout = r2.mReverseLayout;
            this.mAnchorLayoutFromEnd = r2.mAnchorLayoutFromEnd;
            this.mLastLayoutRTL = r2.mLastLayoutRTL;
            this.mFullSpanItems = r2.mFullSpanItems;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        void invalidateAnchorPositionInfo() {
            this.mSpanOffsets = null;
            this.mSpanOffsetsSize = 0;
            this.mAnchorPosition = -1;
            this.mVisibleAnchorPosition = -1;
        }

        void invalidateSpanInfo() {
            this.mSpanOffsets = null;
            this.mSpanOffsetsSize = 0;
            this.mSpanLookupSize = 0;
            this.mSpanLookup = null;
            this.mFullSpanItems = null;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel r1, int r2) {
            r1.writeInt(this.mAnchorPosition);
            r1.writeInt(this.mVisibleAnchorPosition);
            r1.writeInt(this.mSpanOffsetsSize);
            if (this.mSpanOffsetsSize <= 0) goto L5;
            r1.writeIntArray(this.mSpanOffsets);
        L5:
            r1.writeInt(this.mSpanLookupSize);
            if (this.mSpanLookupSize <= 0) goto L8;
            r1.writeIntArray(this.mSpanLookup);
        L8:
            r1.writeInt(this.mReverseLayout ? 1 : 0);
            r1.writeInt(this.mAnchorLayoutFromEnd ? 1 : 0);
            r1.writeInt(this.mLastLayoutRTL ? 1 : 0);
            r1.writeList(this.mFullSpanItems);
        }
    }

    class a implements Runnable {
        final /* synthetic */ StaggeredGridLayoutManager a;

        a(StaggeredGridLayoutManager r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.g();
        }
    }

    class b {
        int a;
        int b;
        boolean c;
        boolean d;
        boolean e;
        int[] f;
        final /* synthetic */ StaggeredGridLayoutManager g;

        b(StaggeredGridLayoutManager r1) {
            this.g = r1;
            c();
        }

        void a() {
            if (this.c == false) goto L5;
            int r0 = this.g.c.i();
        L6:
            this.b = r0;
            return;
        L5:
            r0 = this.g.c.n();
            goto L6
        }

        void b(int r2) {
            if (this.c == false) goto L5;
            int r0 = this.g.c.i() - r2;
        L6:
            this.b = r0;
            return;
        L5:
            r0 = this.g.c.n() + r2;
            goto L6
        }

        void c() {
            this.a = -1;
            this.b = Integer.MIN_VALUE;
            this.c = false;
            this.d = false;
            this.e = false;
            int[] r1 = this.f;
            if (r1 == null) goto L6;
            Arrays.fill(r1, -1);
            return;
        }

        void d(c[] r6) {
            int r0 = r6.length;
            int[] r1 = this.f;
            if (r1 != null) goto L5;
        L6:
            this.f = new int[this.g.b.length];
        L7:
            int r2 = 0;
        L8:
            if (r2 >= r0) goto L10;
            this.f[r2] = r6[r2].u(Integer.MIN_VALUE);
            r2 = r2 + 1;
            goto L8
        L10:
            return;
        L5:
            if (r1.length >= r0) goto L7;
            goto L6
        }
    }

    class c {
        ArrayList<View> a;
        int b;
        int c;
        int d;
        final int e;
        final /* synthetic */ StaggeredGridLayoutManager f;

        c(StaggeredGridLayoutManager r1, int r2) {
            this.f = r1;
            this.a = new ArrayList();
            this.b = Integer.MIN_VALUE;
            this.c = Integer.MIN_VALUE;
            this.d = 0;
            this.e = r2;
        }

        void A(int r1) {
            this.b = r1;
            this.c = r1;
        }

        void a(View r5) {
            LayoutParams r0 = s(r5);
            r0.a = this;
            this.a.add(r5);
            this.c = Integer.MIN_VALUE;
            if (this.a.size() != 1) goto L6;
            this.b = Integer.MIN_VALUE;
        L6:
            if (r0.isItemRemoved() == false) goto L8;
        L9:
            this.d += this.f.c.e(r5);
            return;
        L8:
            if (r0.isItemChanged() == true) goto L9;
        }

        void b(boolean r4, int r5) {
            if (r4 == false) goto L5;
            int r1 = q(Integer.MIN_VALUE);
        L6:
            e();
            if (r1 != Integer.MIN_VALUE) goto L9;
            return;
        L9:
            if (r4 == true) goto L11;
        L12:
            if (r4 == false) goto L14;
        L16:
            if (r5 == Integer.MIN_VALUE) goto L18;
            r1 = r1 + r5;
        L18:
            this.c = r1;
            this.b = r1;
            return;
        L14:
            if (r1 <= this.f.c.n()) goto L16;
            return;
        L11:
            if (r1 >= this.f.c.i()) goto L12;
            return;
        L5:
            r1 = u(Integer.MIN_VALUE);
            goto L6
        }

        void c() {
            ArrayList<View> r0 = this.a;
            View r1 = r0.get(r0.size() - 1);
            LayoutParams r2 = s(r1);
            this.c = this.f.c.d(r1);
            if (r2.b == false) goto L10;
            LazySpanLookup.FullSpanItem r3 = this.f.n.f(r2.getViewLayoutPosition());
            if (r3 != null) goto L7;
            return;
        L7:
            if (r3.mGapDir != 1) goto L12;
            this.c += r3.getGapForSpan(this.e);
            return;
        L12:
            return;
        }

        void d() {
            View r0 = this.a.get(0);
            LayoutParams r1 = s(r0);
            this.b = this.f.c.g(r0);
            if (r1.b == false) goto L10;
            LazySpanLookup.FullSpanItem r2 = this.f.n.f(r1.getViewLayoutPosition());
            if (r2 != null) goto L7;
            return;
        L7:
            if (r2.mGapDir != (-1)) goto L12;
            this.b -= r2.getGapForSpan(this.e);
            return;
        L12:
            return;
        }

        void e() {
            this.a.clear();
            v();
            this.d = 0;
        }

        public int f() {
            if (this.f.i == false) goto L5;
            int r0 = this.a.size() - 1;
            int r2 = -1;
        L7:
            return n(r0, r2, true);
        L5:
            r0 = 0;
            r2 = this.a.size();
            goto L7
        }

        public int g() {
            if (this.f.i == false) goto L5;
            int r0 = this.a.size() - 1;
            int r2 = -1;
        L7:
            return m(r0, r2, true);
        L5:
            r0 = 0;
            r2 = this.a.size();
            goto L7
        }

        public int h() {
            if (this.f.i == false) goto L6;
            return n(this.a.size() - 1, -1, false);
        L6:
            return n(0, this.a.size(), false);
        }

        public int i() {
            if (this.f.i == false) goto L5;
            int r0 = 0;
            int r2 = this.a.size();
        L7:
            return n(r0, r2, true);
        L5:
            r0 = this.a.size() - 1;
            r2 = -1;
            goto L7
        }

        public int j() {
            if (this.f.i == false) goto L5;
            int r0 = 0;
            int r2 = this.a.size();
        L7:
            return m(r0, r2, true);
        L5:
            r0 = this.a.size() - 1;
            r2 = -1;
            goto L7
        }

        public int k() {
            if (this.f.i == false) goto L6;
            return n(0, this.a.size(), false);
        L6:
            return n(this.a.size() - 1, -1, false);
        }

        int l(int r11, int r12, boolean r13, boolean r14, boolean r15) {
            int r0 = this.f.c.n();
            int r1 = this.f.c.i();
            if (r12 <= r11) goto L5;
            int r4 = 1;
        L6:
            if (r11 == r12) goto L33;
            View r5 = this.a.get(r11);
            int r6 = this.f.c.g(r5);
            int r7 = this.f.c.d(r5);
            boolean r8 = false;
            if (r15 == false) goto L11;
            if (r6 <= r1) goto L12;
        L13:
            boolean r9 = false;
        L14:
            if (r15 == false) goto L17;
            if (r7 >= r0) goto L18;
        L19:
            if (r9 == false) goto L32;
            if (r8 == false) goto L32;
            if (r13 == false) goto L27;
            if (r14 == false) goto L27;
            if (r6 < r0) goto L32;
            if (r7 > r1) goto L32;
        L26:
            return this.f.getPosition(r5);
        L27:
            if (r14 == true) goto L26;
            if (r6 < r0) goto L26;
            if (r7 > r1) goto L26;
        L32:
            r11 = r11 + r4;
        L18:
            r8 = true;
            goto L19
        L17:
            if (r7 <= r0) goto L19;
        L12:
            r9 = true;
            goto L14
        L11:
            if (r6 >= r1) goto L13;
        L33:
            return -1;
        L5:
            r4 = -1;
            goto L6
        }

        int m(int r7, int r8, boolean r9) {
            return l(r7, r8, false, false, r9);
        }

        int n(int r7, int r8, boolean r9) {
            return l(r7, r8, r9, true, false);
        }

        public int o() {
            return this.d;
        }

        int p() {
            int r0 = this.c;
            if (r0 == Integer.MIN_VALUE) goto L5;
            return r0;
        L5:
            c();
            return this.c;
        }

        int q(int r3) {
            int r0 = this.c;
            if (r0 == Integer.MIN_VALUE) goto L6;
            return r0;
        L6:
            if (this.a.size() != 0) goto L8;
            return r3;
        L8:
            c();
            return this.c;
        }

        public View r(int r6, int r7) {
            View r1 = null;
            if (r7 != (-1)) goto L18;
            int r8 = this.a.size();
            int r0 = 0;
        L5:
            if (r0 >= r8) goto L32;
            View r2 = this.a.get(r0);
            StaggeredGridLayoutManager r3 = this.f;
            if (r3.i == true) goto L9;
        L10:
            StaggeredGridLayoutManager r4 = this.f;
            if (r4.i == true) goto L16;
            if (r4.getPosition(r2) >= r6) goto L32;
        L16:
            if (r2.hasFocusable() == false) goto L32;
            r0 = r0 + 1;
            r1 = r2;
            goto L5
        L9:
            if (r3.getPosition(r2) > r6) goto L10;
        L32:
            return r1;
        L18:
            int r9 = this.a.size() - 1;
        L19:
            if (r9 < 0) goto L32;
            View r5 = this.a.get(r9);
            StaggeredGridLayoutManager r10 = this.f;
            if (r10.i == true) goto L23;
        L24:
            StaggeredGridLayoutManager r11 = this.f;
            if (r11.i == true) goto L30;
            if (r11.getPosition(r5) <= r6) goto L32;
        L30:
            if (r5.hasFocusable() == false) goto L32;
            r9 = r9 - 1;
            r1 = r5;
            goto L19
        L23:
            if (r10.getPosition(r5) >= r6) goto L32;
            goto L24
        }

        LayoutParams s(View r1) {
            return (LayoutParams) r1.getLayoutParams();
        }

        int t() {
            int r0 = this.b;
            if (r0 == Integer.MIN_VALUE) goto L5;
            return r0;
        L5:
            d();
            return this.b;
        }

        int u(int r3) {
            int r0 = this.b;
            if (r0 == Integer.MIN_VALUE) goto L6;
            return r0;
        L6:
            if (this.a.size() != 0) goto L8;
            return r3;
        L8:
            d();
            return this.b;
        }

        void v() {
            this.b = Integer.MIN_VALUE;
            this.c = Integer.MIN_VALUE;
        }

        void w(int r3) {
            int r0 = this.b;
            if (r0 == Integer.MIN_VALUE) goto L5;
            this.b = r0 + r3;
        L5:
            int r1 = this.c;
            if (r1 == Integer.MIN_VALUE) goto L9;
            this.c = r1 + r3;
            return;
        }

        void x() {
            int r0 = this.a.size();
            View r1 = this.a.remove(r0 - 1);
            LayoutParams r2 = s(r1);
            r2.a = null;
            if (r2.isItemRemoved() == false) goto L5;
        L6:
            this.d -= this.f.c.e(r1);
        L8:
            if (r0 != 1) goto L10;
            this.b = Integer.MIN_VALUE;
        L10:
            this.c = Integer.MIN_VALUE;
            return;
        L5:
            if (r2.isItemChanged() == false) goto L8;
            goto L6
        }

        void y() {
            View r0 = this.a.remove(0);
            LayoutParams r1 = s(r0);
            r1.a = null;
            if (this.a.size() != 0) goto L6;
            this.c = Integer.MIN_VALUE;
        L6:
            if (r1.isItemRemoved() == false) goto L8;
        L9:
            this.d -= this.f.c.e(r0);
        L10:
            this.b = Integer.MIN_VALUE;
            return;
        L8:
            if (r1.isItemChanged() == false) goto L10;
            goto L9
        }

        void z(View r5) {
            LayoutParams r0 = s(r5);
            r0.a = this;
            this.a.add(0, r5);
            this.b = Integer.MIN_VALUE;
            if (this.a.size() != 1) goto L6;
            this.c = Integer.MIN_VALUE;
        L6:
            if (r0.isItemRemoved() == false) goto L8;
        L9:
            this.d += this.f.c.e(r5);
            return;
        L8:
            if (r0.isItemChanged() == true) goto L9;
        }
    }

    public StaggeredGridLayoutManager(int r2, int r3) {
        this.a = -1;
        this.l = -1;
        this.m = Integer.MIN_VALUE;
        this.n = new LazySpanLookup();
        this.o = 2;
        this.t = new Rect();
        this.u = new b(this);
        this.v = false;
        this.w = true;
        this.y = new a(this);
        this.f = r3;
        T(r2);
        this.h = new o();
        k();
    }

    public StaggeredGridLayoutManager(Context r2, AttributeSet r3, int r4, int r5) {
        this.a = -1;
        this.l = -1;
        this.m = Integer.MIN_VALUE;
        this.n = new LazySpanLookup();
        this.o = 2;
        this.t = new Rect();
        this.u = new b(this);
        this.v = false;
        this.w = true;
        this.y = new a(this);
        RecyclerView.m.d r6 = RecyclerView.m.getProperties(r2, r3, r4, r5);
        setOrientation(r6.a);
        T(r6.b);
        setReverseLayout(r6.c);
        this.h = new o();
        k();
    }

    private int A(int r4) {
        int r0 = this.b[0].u(r4);
        int r1 = 1;
    L4:
        if (r1 >= this.a) goto L9;
        int r2 = this.b[r1].u(r4);
        if (r2 <= r0) goto L8;
        r0 = r2;
    L8:
        r1 = r1 + 1;
        goto L4
    L9:
        return r0;
    }

    private int B(int r4) {
        int r0 = this.b[0].q(r4);
        int r1 = 1;
    L4:
        if (r1 >= this.a) goto L9;
        int r2 = this.b[r1].q(r4);
        if (r2 >= r0) goto L8;
        r0 = r2;
    L8:
        r1 = r1 + 1;
        goto L4
    L9:
        return r0;
    }

    private int C(int r4) {
        int r0 = this.b[0].u(r4);
        int r1 = 1;
    L4:
        if (r1 >= this.a) goto L9;
        int r2 = this.b[r1].u(r4);
        if (r2 >= r0) goto L8;
        r0 = r2;
    L8:
        r1 = r1 + 1;
        goto L4
    L9:
        return r0;
    }

    private c D(o r8) {
        int r1 = -1;
        if (L(r8.e) == false) goto L5;
        int r0 = this.a - 1;
        int r3 = -1;
    L6:
        c r4 = null;
        if (r8.e != 1) goto L15;
        int r9 = Integer.MAX_VALUE;
        int r2 = this.c.n();
    L9:
        if (r0 == r1) goto L14;
        c r5 = this.b[r0];
        int r6 = r5.q(r2);
        if (r6 >= r9) goto L13;
        r4 = r5;
        r9 = r6;
    L13:
        r0 = r0 + r3;
        goto L9
    L14:
        return r4;
    L15:
        int r10 = Integer.MIN_VALUE;
        int r7 = this.c.i();
    L16:
        if (r0 == r1) goto L21;
        c r11 = this.b[r0];
        int r12 = r11.u(r7);
        if (r12 <= r10) goto L20;
        r4 = r11;
        r10 = r12;
    L20:
        r0 = r0 + r3;
        goto L16
    L21:
        return r4;
    L5:
        r0 = 0;
        r1 = this.a;
        r3 = 1;
        goto L6
    }

    private void F(int r7, int r8, int r9) {
        if (this.j == false) goto L5;
        int r0 = y();
    L7:
        if (r9 != 8) goto L11;
        if (r7 >= r8) goto L10;
        int r2 = r8 + 1;
    L12:
        int r3 = r7;
    L13:
        this.n.h(r3);
        if (r9 != 1) goto L16;
        this.n.j(r7, r8);
    L22:
        if (r2 > r0) goto L25;
        return;
    L25:
        if (this.j == false) goto L27;
        int r10 = x();
    L28:
        if (r3 > r10) goto L31;
        requestLayout();
        return;
    L31:
        return;
    L27:
        r10 = y();
        goto L28
    L16:
        if (r9 == 2) goto L20;
        if (r9 != 8) goto L22;
        this.n.k(r7, 1);
        this.n.j(r8, 1);
        goto L22
    L20:
        this.n.k(r7, r8);
        goto L22
    L10:
        r2 = r7 + 1;
        r3 = r8;
        goto L13
    L11:
        r2 = r7 + r8;
        goto L12
    L5:
        r0 = x();
        goto L7
    }

    private void I(View r5, int r6, int r7, boolean r8) {
        calculateItemDecorationsForChild(r5, this.t);
        LayoutParams r0 = (LayoutParams) r5.getLayoutParams();
        int r1 = ((ViewGroup.MarginLayoutParams) r0).leftMargin;
        Rect r2 = this.t;
        int r9 = b0(r6, r1 + r2.left, ((ViewGroup.MarginLayoutParams) r0).rightMargin + r2.right);
        int r3 = ((ViewGroup.MarginLayoutParams) r0).topMargin;
        Rect r4 = this.t;
        int r10 = b0(r7, r3 + r4.top, ((ViewGroup.MarginLayoutParams) r0).bottomMargin + r4.bottom);
        if (r8 == false) goto L5;
        boolean r11 = shouldReMeasureChild(r5, r9, r10, r0);
    L6:
        if (r11 == false) goto L9;
        r5.measure(r9, r10);
        return;
    L9:
        return;
    L5:
        r11 = shouldMeasureChild(r5, r9, r10, r0);
        goto L6
    }

    private void J(View r7, LayoutParams r8, boolean r9) {
        if (r8.b == false) goto L9;
        if (this.f != 1) goto L7;
        int r0 = this.s;
    L11:
        int r10 = RecyclerView.m.getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom(), ((ViewGroup.MarginLayoutParams) r8).height, true);
    L13:
        I(r7, r0, r10, r9);
        return;
    L7:
        I(r7, RecyclerView.m.getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight(), ((ViewGroup.MarginLayoutParams) r8).width, true), this.s, r9);
        return;
    L9:
        if (this.f != 1) goto L12;
        r0 = RecyclerView.m.getChildMeasureSpec(this.g, getWidthMode(), 0, ((ViewGroup.MarginLayoutParams) r8).width, false);
        goto L11
    L12:
        r0 = RecyclerView.m.getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight(), ((ViewGroup.MarginLayoutParams) r8).width, true);
        r10 = RecyclerView.m.getChildMeasureSpec(this.g, getHeightMode(), 0, ((ViewGroup.MarginLayoutParams) r8).height, false);
        goto L13
    }

    private void K(RecyclerView.s r9, RecyclerView.x r10, boolean r11) {
        b r0 = this.u;
        if (this.r != null) goto L7;
        if (this.l != (-1)) goto L7;
    L10:
        boolean r4 = true;
        if (r0.e == true) goto L13;
    L18:
        boolean r1 = true;
    L19:
        if (r1 == false) goto L26;
        r0.c();
        if (this.r == null) goto L23;
        b(r0);
    L24:
        X(r10, r0);
        r0.e = true;
        goto L26
    L23:
        resolveShouldLayoutReverse();
        r0.c = this.j;
    L26:
        if (this.r != null) goto L35;
        if (this.l != (-1)) goto L35;
        if (r0.c == this.p) goto L32;
    L33:
        this.n.b();
        r0.d = true;
        goto L35
    L32:
        if (isLayoutRTL() != this.q) goto L33;
    L35:
        if (getChildCount() <= 0) goto L62;
        SavedState r5 = this.r;
        if (r5 == null) goto L41;
        if (r5.mSpanOffsetsSize >= 1) goto L62;
    L41:
        if (r0.d == false) goto L49;
        int r2 = 0;
    L44:
        if (r2 >= this.a) goto L62;
        this.b[r2].e();
        int r6 = r0.b;
        if (r6 == Integer.MIN_VALUE) goto L48;
        this.b[r2].A(r6);
    L48:
        r2 = r2 + 1;
        goto L44
    L49:
        if (r1 == false) goto L51;
    L57:
        int r3 = 0;
    L59:
        if (r3 >= this.a) goto L61;
        this.b[r3].b(this.j, r0.b);
        r3 = r3 + 1;
        goto L59
    L61:
        this.u.d(this.b);
        goto L62
    L51:
        if (this.u.f == null) goto L57;
        int r7 = 0;
    L55:
        if (r7 >= this.a) goto L62;
        c r8 = this.b[r7];
        r8.e();
        r8.A(this.u.f[r7]);
        r7 = r7 + 1;
    L62:
        detachAndScrapAttachedViews(r9);
        this.h.a = false;
        this.v = false;
        Z(this.d.o());
        Y(r0.a, r10);
        if (r0.c == false) goto L65;
        S(-1);
        l(r9, this.h, r10);
        S(1);
    L66:
        o r12 = this.h;
        r12.c = r0.a + r12.d;
        l(r9, r12, r10);
        R();
        if (getChildCount() > 0) goto L69;
    L72:
        if (r11 == true) goto L74;
    L89:
        r4 = false;
    L91:
        if (r10.f() == false) goto L93;
        this.u.c();
    L93:
        this.p = r0.c;
        this.q = isLayoutRTL();
        if (r4 == false) goto L102;
        this.u.c();
        K(r9, r10, false);
        return;
    L102:
        return;
    L74:
        if (r10.f() == true) goto L89;
        if (this.o != 0) goto L78;
    L84:
        boolean r13 = false;
    L85:
        if (r13 == false) goto L89;
        removeCallbacks(this.y);
        if (g() == false) goto L89;
    L78:
        if (getChildCount() <= 0) goto L84;
        if (this.v == false) goto L82;
    L83:
        r13 = true;
        goto L85
    L82:
        if (G() == null) goto L84;
    L69:
        if (this.j == false) goto L71;
        v(r9, r10, true);
        w(r9, r10, false);
        goto L72
    L71:
        w(r9, r10, true);
        v(r9, r10, false);
        goto L72
    L65:
        S(1);
        l(r9, this.h, r10);
        S(-1);
        goto L66
    L13:
        if (this.l != (-1)) goto L18;
        if (this.r != null) goto L18;
        r1 = false;
    L7:
        if (r10.c() != 0) goto L10;
        removeAndRecycleAllViews(r9);
        r0.c();
    }

    private boolean L(int r5) {
        if (this.f != 0) goto L12;
        if (r5 != (-1)) goto L6;
        boolean r6 = true;
    L8:
        if (r6 != this.j) goto L24;
        return false;
    L24:
        return true;
    L6:
        r6 = false;
        goto L8
    L12:
        if (r5 != (-1)) goto L14;
        boolean r7 = true;
    L16:
        if (r7 != this.j) goto L18;
        boolean r8 = true;
    L20:
        if (r8 == isLayoutRTL()) goto L25;
        return false;
    L25:
        return true;
    L18:
        r8 = false;
        goto L20
    L14:
        r7 = false;
        goto L16
    }

    private void N(View r3) {
        int r0 = this.a - 1;
    L3:
        if (r0 < 0) goto L5;
        this.b[r0].z(r3);
        r0 = r0 - 1;
        goto L3
    }

    private void O(RecyclerView.s r3, o r4) {
        if (r4.a == true) goto L5;
        return;
    L5:
        if (r4.i == false) goto L8;
        return;
    L8:
        if (r4.b != 0) goto L16;
        if (r4.e != (-1)) goto L13;
    L11:
        int r5 = r4.g;
    L12:
        P(r3, r5);
        return;
    L13:
        int r6 = r4.f;
    L14:
        Q(r3, r6);
        return;
    L16:
        if (r4.e != (-1)) goto L21;
        int r0 = r4.f;
        int r1 = r0 - A(r0);
        if (r1 < 0) goto L11;
        r5 = r4.g - Math.min(r1, r4.b);
        goto L12
    L21:
        int r2 = B(r4.g) - r4.g;
        if (r2 < 0) goto L13;
        int r7 = r4.f;
        r6 = Math.min(r2, r4.b) + r7;
        goto L14
    }

    private void P(RecyclerView.s r7, int r8) {
        int r0 = getChildCount() - 1;
    L3:
        if (r0 < 0) goto L25;
        View r2 = getChildAt(r0);
        if (this.c.g(r2) < r8) goto L34;
        if (this.c.r(r2) < r8) goto L35;
        LayoutParams r3 = (LayoutParams) r2.getLayoutParams();
        if (r3.b == false) goto L21;
        int r4 = 0;
        int r5 = 0;
    L12:
        if (r5 >= this.a) goto L18;
        if (this.b[r5].a.size() == 1) goto L15;
        r5 = r5 + 1;
        goto L12
    L15:
        return;
    L18:
        if (r4 >= this.a) goto L24;
        this.b[r4].x();
        r4 = r4 + 1;
    L24:
        removeAndRecycleView(r2, r7);
        r0 = r0 - 1;
        goto L3
    L21:
        if (r3.a.a.size() == 1) goto L22;
        r3.a.x();
        goto L24
    L22:
        return;
    L35:
        return;
    L34:
        return;
    }

    private void Q(RecyclerView.s r6, int r7) {
    L3:
        if (getChildCount() <= 0) goto L25;
        int r0 = 0;
        View r1 = getChildAt(0);
        if (this.c.d(r1) > r7) goto L34;
        if (this.c.q(r1) > r7) goto L35;
        LayoutParams r2 = (LayoutParams) r1.getLayoutParams();
        if (r2.b == false) goto L21;
        int r3 = 0;
    L12:
        if (r3 >= this.a) goto L18;
        if (this.b[r3].a.size() == 1) goto L15;
        r3 = r3 + 1;
        goto L12
    L15:
        return;
    L18:
        if (r0 >= this.a) goto L24;
        this.b[r0].y();
        r0 = r0 + 1;
    L24:
        removeAndRecycleView(r1, r6);
        goto L3
    L21:
        if (r2.a.a.size() == 1) goto L22;
        r2.a.y();
        goto L24
    L22:
        return;
    L35:
        return;
    L34:
        return;
    }

    private void R() {
        if (this.d.l() != 1073741824) goto L5;
        return;
    L5:
        float r0 = 0.0f;
        int r1 = getChildCount();
        int r2 = 0;
        int r3 = 0;
    L6:
        if (r3 >= r1) goto L15;
        View r4 = getChildAt(r3);
        float r5 = this.d.e(r4);
        if (r5 < r0) goto L14;
        if (((LayoutParams) r4.getLayoutParams()).d() == false) goto L13;
        r5 = (r5 * 1.0f) / this.a;
    L13:
        r0 = Math.max(r0, r5);
    L14:
        r3 = r3 + 1;
        goto L6
    L15:
        int r6 = this.g;
        int r7 = Math.round(r0 * this.a);
        if (this.d.l() != Integer.MIN_VALUE) goto L18;
        r7 = Math.min(r7, this.d.o());
    L18:
        Z(r7);
        if (this.g != r6) goto L21;
        return;
    L21:
        if (r2 >= r1) goto L35;
        View r8 = getChildAt(r2);
        LayoutParams r9 = (LayoutParams) r8.getLayoutParams();
        if (r9.b == true) goto L34;
        if (isLayoutRTL() == true) goto L28;
    L30:
        int r10 = r9.a.e;
        int r11 = this.f;
        int r12 = (this.g * r10) - (r10 * r6);
        if (r11 != 1) goto L33;
        r8.offsetLeftAndRight(r12);
        goto L34
    L33:
        r8.offsetTopAndBottom(r12);
        goto L34
    L28:
        if (this.f != 1) goto L30;
        int r13 = this.a;
        int r14 = r9.a.e;
        r8.offsetLeftAndRight(((-((r13 - 1) - r14)) * this.g) - ((-((r13 - 1) - r14)) * r6));
    L34:
        r2 = r2 + 1;
        goto L21
    }

    private void S(int r5) {
        o r0 = this.h;
        r0.e = r5;
        boolean r1 = this.j;
        int r2 = 1;
        if (r5 != (-1)) goto L5;
        boolean r6 = true;
    L6:
        if (r1 == r6) goto L9;
        r2 = -1;
    L9:
        r0.d = r2;
        return;
    L5:
        r6 = false;
        goto L6
    }

    private void U(int r3, int r4) {
        int r0 = 0;
    L4:
        if (r0 >= this.a) goto L10;
        if (this.b[r0].a.isEmpty() == true) goto L9;
        a0(this.b[r0], r3, r4);
    L9:
        r0 = r0 + 1;
        goto L4
    }

    private boolean V(RecyclerView.x r2, b r3) {
        boolean r0 = this.p;
        int r4 = r2.c();
        if (r0 == false) goto L5;
        int r5 = t(r4);
    L6:
        r3.a = r5;
        r3.b = Integer.MIN_VALUE;
        return true;
    L5:
        r5 = n(r4);
        goto L6
    }

    private void Y(int r5, RecyclerView.x r6) {
        o r0 = this.h;
        boolean r1 = false;
        r0.b = 0;
        r0.c = r5;
        if (isSmoothScrolling() == false) goto L13;
        int r7 = r6.d();
        if (r7 == (-1)) goto L13;
        boolean r2 = this.j;
        if (r7 >= r5) goto L9;
        boolean r8 = true;
    L10:
        if (r2 != r8) goto L12;
        int r9 = this.c.o();
    L14:
        int r10 = 0;
    L16:
        if (getClipToPadding() == false) goto L18;
        o r3 = this.h;
        r3.f = this.c.n() - r10;
        o r11 = this.h;
        r11.g = this.c.i() + r9;
    L19:
        o r12 = this.h;
        r12.h = false;
        r12.a = true;
        if (this.c.l() == 0) goto L22;
    L24:
        r12.i = r1;
        return;
    L22:
        if (this.c.h() != 0) goto L24;
        r1 = true;
        goto L24
    L18:
        o r4 = this.h;
        r4.g = this.c.h() + r9;
        int r13 = -r10;
        this.h.f = r13;
        goto L19
    L12:
        r10 = this.c.o();
        r9 = 0;
        goto L16
    L9:
        r8 = false;
    L13:
        r9 = 0;
        goto L14
    }

    private void a(View r3) {
        int r0 = this.a - 1;
    L3:
        if (r0 < 0) goto L5;
        this.b[r0].a(r3);
        r0 = r0 - 1;
        goto L3
    }

    private void a0(c r4, int r5, int r6) {
        int r0 = r4.o();
        if (r5 != (-1)) goto L8;
        if ((r4.t() + r0) > r6) goto L11;
    L9:
        this.k.set(r4.e, false);
        return;
    L11:
        return;
    L8:
        if ((r4.p() - r0) >= r6) goto L9;
    }

    private void b(b r5) {
        SavedState r0 = this.r;
        int r1 = r0.mSpanOffsetsSize;
        if (r1 > 0) goto L5;
    L18:
        SavedState r2 = this.r;
        this.q = r2.mLastLayoutRTL;
        setReverseLayout(r2.mReverseLayout);
        resolveShouldLayoutReverse();
        SavedState r3 = this.r;
        int r4 = r3.mAnchorPosition;
        if (r4 == (-1)) goto L21;
        this.l = r4;
        boolean r6 = r3.mAnchorLayoutFromEnd;
    L22:
        r5.c = r6;
        if (r3.mSpanLookupSize <= 1) goto L29;
        LazySpanLookup r7 = this.n;
        r7.a = r3.mSpanLookup;
        r7.b = r3.mFullSpanItems;
        return;
    L29:
        return;
    L21:
        r6 = this.j;
        goto L22
    L5:
        if (r1 != this.a) goto L17;
        int r8 = 0;
    L8:
        if (r8 >= this.a) goto L18;
        this.b[r8].e();
        SavedState r9 = this.r;
        int r10 = r9.mSpanOffsets[r8];
        if (r10 == Integer.MIN_VALUE) goto L16;
        if (r9.mAnchorLayoutFromEnd == false) goto L14;
        int r11 = this.c.i();
    L15:
        r10 = r10 + r11;
        goto L16
    L14:
        r11 = this.c.n();
    L16:
        this.b[r8].A(r10);
        r8 = r8 + 1;
        goto L8
    L17:
        r0.invalidateSpanInfo();
        SavedState r12 = this.r;
        r12.mAnchorPosition = r12.mVisibleAnchorPosition;
        goto L18
    }

    private int b0(int r3, int r4, int r5) {
        if (r4 != 0) goto L5;
        if (r5 != 0) goto L5;
        return r3;
    L5:
        int r0 = View.MeasureSpec.getMode(r3);
        if (r0 == Integer.MIN_VALUE) goto L12;
        if (r0 == 1073741824) goto L12;
        return r3;
    L12:
        return View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(r3) - r4) - r5), r0);
    }

    private int computeScrollExtent(RecyclerView.x r7) {
        if (getChildCount() != 0) goto L7;
        return 0;
    L7:
        return x.a(r7, this.c, p(!this.w), o(!this.w), this, this.w);
    }

    private int computeScrollOffset(RecyclerView.x r8) {
        if (getChildCount() != 0) goto L7;
        return 0;
    L7:
        return x.b(r8, this.c, p(!this.w), o(!this.w), this, this.w, this.j);
    }

    private int computeScrollRange(RecyclerView.x r7) {
        if (getChildCount() != 0) goto L7;
        return 0;
    L7:
        return x.c(r7, this.c, p(!this.w), o(!this.w), this, this.w);
    }

    private int convertFocusDirectionToLayoutDirection(int r5) {
        if (r5 == 1) goto L43;
        if (r5 == 2) goto L36;
        if (r5 == 17) goto L31;
        if (r5 == 33) goto L26;
        if (r5 == 66) goto L21;
        if (r5 == 130) goto L16;
        return Integer.MIN_VALUE;
    L16:
        if (this.f == 1) goto L49;
        return Integer.MIN_VALUE;
    L49:
        return 1;
    L21:
        if (this.f == 0) goto L50;
        return Integer.MIN_VALUE;
    L50:
        return 1;
    L26:
        if (this.f == 1) goto L51;
        return Integer.MIN_VALUE;
    L51:
        return -1;
    L31:
        if (this.f == 0) goto L52;
        return Integer.MIN_VALUE;
    L52:
        return -1;
    L36:
        if (this.f != 1) goto L39;
        return 1;
    L39:
        if (isLayoutRTL() == false) goto L41;
        return -1;
    L41:
        return 1;
    L43:
        if (this.f != 1) goto L46;
        return -1;
    L46:
        if (isLayoutRTL() == false) goto L48;
        return 1;
    L48:
        return -1;
    }

    private void e(View r2, LayoutParams r3, o r4) {
        if (r4.e != 1) goto L9;
        if (r3.b == false) goto L7;
        a(r2);
        return;
    L7:
        r3.a.a(r2);
        return;
    L9:
        if (r3.b == false) goto L11;
        N(r2);
        return;
    L11:
        r3.a.z(r2);
    }

    private int f(int r4) {
        if (getChildCount() != 0) goto L9;
        if (this.j == false) goto L17;
        return 1;
    L17:
        return -1;
    L9:
        if (r4 >= x()) goto L11;
        boolean r5 = true;
    L13:
        if (r5 != this.j) goto L18;
        return 1;
    L18:
        return -1;
    L11:
        r5 = false;
        goto L13
    }

    private boolean h(c r4) {
        if (this.j == false) goto L9;
        if (r4.p() >= this.c.i()) goto L12;
        ArrayList<View> r0 = r4.a;
        return !r4.s(r0.get(r0.size() - 1)).b;
    L12:
        return false;
    L9:
        if (r4.t() <= this.c.n()) goto L12;
        return !r4.s(r4.a.get(0)).b;
    }

    private LazySpanLookup.FullSpanItem i(int r5) {
        LazySpanLookup.FullSpanItem r0 = new LazySpanLookup.FullSpanItem();
        r0.mGapPerSpan = new int[this.a];
        int r1 = 0;
    L4:
        if (r1 >= this.a) goto L6;
        r0.mGapPerSpan[r1] = r5 - this.b[r1].q(r5);
        r1 = r1 + 1;
        goto L4
    L6:
        return r0;
    }

    private LazySpanLookup.FullSpanItem j(int r5) {
        LazySpanLookup.FullSpanItem r0 = new LazySpanLookup.FullSpanItem();
        r0.mGapPerSpan = new int[this.a];
        int r1 = 0;
    L4:
        if (r1 >= this.a) goto L6;
        r0.mGapPerSpan[r1] = this.b[r1].u(r5) - r5;
        r1 = r1 + 1;
        goto L4
    L6:
        return r0;
    }

    private void k() {
        this.c = u.b(this, this.f);
        this.d = u.b(this, 1 - this.f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v7 */
    private int l(RecyclerView.s r17, o r18, RecyclerView.x r19) {
        ?? r9 = 0;
        this.k.set(0, this.a, true);
        if (this.h.i == false) goto L9;
        if (r18.e != 1) goto L7;
        int r11 = Integer.MAX_VALUE;
    L13:
        U(r18.e, r11);
        if (this.j == false) goto L16;
        int r0 = this.c.i();
    L17:
        int r12 = r0;
        boolean r1 = false;
    L19:
        if (r18.a(r19) == false) goto L109;
        if (this.h.i == false) goto L23;
    L24:
        View r13 = r18.b(r17);
        LayoutParams r14 = (LayoutParams) r13.getLayoutParams();
        int r2 = r14.getViewLayoutPosition();
        int r3 = this.n.g(r2);
        if (r3 != (-1)) goto L27;
        boolean r4 = true;
    L28:
        if (r4 == true) goto L30;
        c r5 = this.b[r3];
    L35:
        c r15 = r5;
        r14.a = r15;
        if (r18.e != 1) goto L38;
        addView(r13);
    L39:
        J(r13, r14, r9);
        if (r18.e != 1) goto L52;
        if (r14.b == false) goto L44;
        int r6 = z(r12);
    L45:
        int r7 = this.c.e(r13) + r6;
        if (r4 == true) goto L48;
    L50:
        int r8 = r7;
        int r10 = r6;
    L62:
        if (r14.b == true) goto L64;
    L76:
        e(r13, r14, r18);
        if (isLayoutRTL() == false) goto L86;
        if (this.f != 1) goto L86;
        if (r14.b == false) goto L83;
        int r16 = this.d.i();
    L84:
        int r20 = r16;
        int r21 = r16 - this.d.e(r13);
    L91:
        if (this.f != 1) goto L93;
        int r22 = r21;
        r21 = r10;
        int r23 = r20;
    L94:
        layoutDecoratedWithMargins(r13, r22, r21, r23, r8);
        if (r14.b == false) goto L97;
        U(this.h.e, r11);
    L98:
        O(r17, this.h);
        if (this.h.h == false) goto L107;
        if (r13.hasFocusable() == false) goto L107;
        if (r14.b == false) goto L105;
        this.k.clear();
        goto L107
    L105:
        this.k.set(r15.e, false);
    L107:
        r1 = true;
        r9 = 0;
        goto L19
    L97:
        a0(r15, this.h.e, r11);
        goto L98
    L93:
        r22 = r10;
        r23 = r8;
        r8 = r20;
        goto L94
    L83:
        r16 = this.d.i() - (((this.a - 1) - r15.e) * this.g);
    L86:
        if (r14.b == false) goto L88;
        int r24 = this.d.n();
    L89:
        r21 = r24;
        r20 = this.d.e(r13) + r24;
        goto L91
    L88:
        r24 = (r15.e * this.g) + this.d.n();
        goto L89
    L64:
        if (r18.d != (-1)) goto L76;
        if (r4 == false) goto L68;
    L66:
        this.v = true;
        goto L76
    L68:
        if (r18.e != 1) goto L70;
        boolean r25 = c();
    L72:
        if ((!r25) == false) goto L76;
        LazySpanLookup.FullSpanItem r26 = this.n.f(r2);
        if (r26 == null) goto L66;
        r26.mHasUnwantedGapAfter = true;
        goto L66
    L70:
        r25 = d();
        goto L72
    L48:
        if (r14.b == false) goto L50;
        LazySpanLookup.FullSpanItem r27 = i(r6);
        r27.mGapDir = -1;
        r27.mPosition = r2;
        this.n.a(r27);
        goto L50
    L44:
        r6 = r15.q(r12);
        goto L45
    L52:
        if (r14.b == false) goto L54;
        int r28 = C(r12);
    L55:
        r10 = r28 - this.c.e(r13);
        if (r4 == true) goto L58;
    L60:
        r8 = r28;
        goto L62
    L58:
        if (r14.b == false) goto L60;
        LazySpanLookup.FullSpanItem r29 = j(r28);
        r29.mGapDir = 1;
        r29.mPosition = r2;
        this.n.a(r29);
        goto L60
    L54:
        r28 = r15.u(r12);
        goto L55
    L38:
        addView(r13, r9);
        goto L39
    L30:
        if (r14.b == false) goto L32;
        r5 = this.b[r9];
    L33:
        this.n.n(r2, r5);
        goto L35
    L32:
        r5 = D(r18);
        goto L33
    L27:
        r4 = false;
        goto L28
    L23:
        if (this.k.isEmpty() == false) goto L24;
    L109:
        if (r1 == true) goto L112;
        O(r17, this.h);
    L112:
        if (this.h.e != (-1)) goto L114;
        int r30 = this.c.n() - C(this.c.n());
    L115:
        if (r30 > 0) goto L123;
        return 0;
    L123:
        return Math.min(r18.b, r30);
    L114:
        r30 = z(this.c.i()) - this.c.i();
        goto L115
    L16:
        r0 = this.c.n();
        goto L17
    L7:
        r11 = Integer.MIN_VALUE;
        goto L13
    L9:
        if (r18.e != 1) goto L11;
        int r31 = r18.g + r18.b;
    L12:
        r11 = r31;
        goto L13
    L11:
        r31 = r18.f - r18.b;
        goto L12
    }

    private int n(int r5) {
        int r0 = getChildCount();
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L9;
        int r3 = getPosition(getChildAt(r2));
        if (r3 < 0) goto L8;
        if (r3 >= r5) goto L8;
        return r3;
    L8:
        r2 = r2 + 1;
        goto L3
    L9:
        return 0;
    }

    private void resolveShouldLayoutReverse() {
        if (this.f != 1) goto L5;
    L8:
        boolean r0 = this.i;
    L9:
        this.j = r0;
        return;
    L5:
        if (isLayoutRTL() == false) goto L8;
        r0 = !this.i;
        goto L9
    }

    private int t(int r3) {
        int r0 = getChildCount() - 1;
    L3:
        if (r0 < 0) goto L9;
        int r1 = getPosition(getChildAt(r0));
        if (r1 < 0) goto L8;
        if (r1 >= r3) goto L8;
        return r1;
    L8:
        r0 = r0 - 1;
        goto L3
    L9:
        return 0;
    }

    private void v(RecyclerView.s r3, RecyclerView.x r4, boolean r5) {
        int r1 = z(Integer.MIN_VALUE);
        if (r1 != Integer.MIN_VALUE) goto L5;
        return;
    L5:
        int r0 = this.c.i() - r1;
        if (r0 <= 0) goto L12;
        int r2 = r0 - (-scrollBy(-r0, r3, r4));
        if (r5 == false) goto L13;
        if (r2 <= 0) goto L14;
        this.c.s(r2);
        return;
    L14:
        return;
    L13:
        return;
    }

    private void w(RecyclerView.s r3, RecyclerView.x r4, boolean r5) {
        int r1 = C(Integer.MAX_VALUE);
        if (r1 != Integer.MAX_VALUE) goto L5;
        return;
    L5:
        int r2 = r1 - this.c.n();
        if (r2 <= 0) goto L12;
        int r6 = r2 - scrollBy(r2, r3, r4);
        if (r5 == false) goto L13;
        if (r6 <= 0) goto L14;
        this.c.s(-r6);
        return;
    L14:
        return;
    L13:
        return;
    }

    private int z(int r4) {
        int r0 = this.b[0].q(r4);
        int r1 = 1;
    L4:
        if (r1 >= this.a) goto L9;
        int r2 = this.b[r1].q(r4);
        if (r2 <= r0) goto L8;
        r0 = r2;
    L8:
        r1 = r1 + 1;
        goto L4
    L9:
        return r0;
    }

    public int E() {
        return this.a;
    }

    View G() {
        int r0 = getChildCount() - 1;
        BitSet r2 = new BitSet(this.a);
        r2.set(0, this.a, true);
        int r5 = -1;
        if (this.f == 1) goto L5;
    L7:
        byte r3 = -1;
    L9:
        if (this.j == false) goto L11;
        int r6 = -1;
    L12:
        if (r0 >= r6) goto L14;
        r5 = 1;
    L14:
        if (r0 == r6) goto L50;
        View r7 = getChildAt(r0);
        LayoutParams r8 = (LayoutParams) r7.getLayoutParams();
        if (r2.get(r8.a.e) == false) goto L22;
        if (h(r8.a) == true) goto L19;
        r2.clear(r8.a.e);
        goto L22
    L19:
        return r7;
    L22:
        if (r8.b == true) goto L49;
        int r9 = r0 + r5;
        if (r9 == r6) goto L49;
        View r10 = getChildAt(r9);
        if (this.j == false) goto L33;
        int r11 = this.c.d(r7);
        int r12 = this.c.d(r10);
        if (r11 < r12) goto L30;
        if (r11 == r12) goto L37;
    L38:
        boolean r13 = false;
    L39:
        if (r13 == false) goto L49;
        LayoutParams r14 = (LayoutParams) r10.getLayoutParams();
        if ((r8.a.e - r14.a.e) >= 0) goto L43;
        boolean r15 = true;
    L44:
        if (r3 >= 0) goto L46;
        boolean r16 = true;
    L47:
        if (r15 == r16) goto L49;
        return r7;
    L46:
        r16 = false;
        goto L47
    L43:
        r15 = false;
    L37:
        r13 = true;
        goto L39
    L30:
        return r7;
    L33:
        int r17 = this.c.g(r7);
        int r18 = this.c.g(r10);
        if (r17 > r18) goto L35;
        if (r17 != r18) goto L38;
    L35:
        return r7;
    L49:
        r0 = r0 + r5;
        goto L14
    L50:
        return null;
    L11:
        r6 = r0 + 1;
        r0 = 0;
        goto L12
    L5:
        if (isLayoutRTL() == false) goto L7;
        r3 = 1;
        goto L9
    }

    public void H() {
        this.n.b();
        requestLayout();
    }

    void M(int r5, RecyclerView.x r6) {
        if (r5 <= 0) goto L5;
        int r1 = y();
        int r2 = 1;
    L6:
        this.h.a = true;
        Y(r1, r6);
        S(r2);
        o r7 = this.h;
        r7.c = r1 + r7.d;
        r7.b = Math.abs(r5);
        return;
    L5:
        r1 = x();
        r2 = -1;
        goto L6
    }

    public void T(int r3) {
        assertNotInLayoutOrScroll(null);
        if (r3 == this.a) goto L11;
        H();
        this.a = r3;
        this.k = new BitSet(this.a);
        this.b = new c[this.a];
        int r4 = 0;
    L6:
        if (r4 >= this.a) goto L8;
        this.b[r4] = new c(this, r4);
        r4 = r4 + 1;
        goto L6
    L8:
        requestLayout();
        return;
    }

    boolean W(RecyclerView.x r6, b r7) {
        boolean r1 = false;
        if (r6.f() == true) goto L61;
        int r0 = this.l;
        if (r0 == (-1)) goto L61;
        if (r0 >= 0) goto L10;
    L60:
        this.l = -1;
        this.m = Integer.MIN_VALUE;
        goto L61
    L10:
        if (r0 >= r6.c()) goto L60;
        SavedState r8 = this.r;
        if (r8 != null) goto L15;
    L20:
        View r9 = findViewByPosition(this.l);
        if (r9 != null) goto L23;
        int r10 = this.l;
        r7.a = r10;
        int r2 = this.m;
        if (r2 == Integer.MIN_VALUE) goto L54;
        r7.b(r2);
    L58:
        r7.d = true;
    L59:
        return true;
    L54:
        if (f(r10) != 1) goto L56;
        r1 = true;
    L56:
        r7.c = r1;
        r7.a();
        goto L58
    L23:
        if (this.j == false) goto L25;
        int r3 = y();
    L26:
        r7.a = r3;
        if (this.m == Integer.MIN_VALUE) goto L35;
        if (r7.c == false) goto L31;
        int r4 = this.c.i() - this.m;
        int r11 = this.c.d(r9);
    L32:
        r7.b = r4 - r11;
        return true;
    L31:
        r4 = this.c.n() + this.m;
        r11 = this.c.g(r9);
        goto L32
    L35:
        if (this.c.e(r9) > this.c.o()) goto L37;
        int r5 = this.c.g(r9) - this.c.n();
        if (r5 >= 0) goto L46;
        r7.b = -r5;
        return true;
    L46:
        int r12 = this.c.i() - this.c.d(r9);
        if (r12 >= 0) goto L50;
        r7.b = r12;
        return true;
    L50:
        r7.b = Integer.MIN_VALUE;
        goto L59
    L37:
        if (r7.c == false) goto L39;
        int r13 = this.c.i();
    L40:
        r7.b = r13;
        return true;
    L39:
        r13 = this.c.n();
        goto L40
    L25:
        r3 = x();
        goto L26
    L15:
        if (r8.mAnchorPosition == (-1)) goto L20;
        if (r8.mSpanOffsetsSize < 1) goto L20;
        r7.b = Integer.MIN_VALUE;
        r7.a = this.l;
    L61:
        return false;
    }

    void X(RecyclerView.x r2, b r3) {
        if (W(r2, r3) == false) goto L6;
        return;
    L6:
        if (V(r2, r3) == false) goto L8;
        return;
    L8:
        r3.a();
        r3.a = 0;
    }

    void Z(int r2) {
        this.g = r2 / this.a;
        this.s = View.MeasureSpec.makeMeasureSpec(r2, this.d.l());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void assertNotInLayoutOrScroll(String r2) {
        if (this.r != null) goto L6;
        super.assertNotInLayoutOrScroll(r2);
        return;
    }

    boolean c() {
        int r0 = this.b[0].q(Integer.MIN_VALUE);
        int r4 = 1;
    L4:
        if (r4 >= this.a) goto L9;
        if (this.b[r4].q(Integer.MIN_VALUE) != r0) goto L7;
        r4 = r4 + 1;
        goto L4
    L7:
        return false;
    L9:
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean canScrollHorizontally() {
        if (this.f != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean canScrollVertically() {
        if (this.f == 1) goto L7;
        return false;
    L7:
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean checkLayoutParams(RecyclerView.LayoutParams r1) {
        return r1 instanceof LayoutParams;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    @RestrictTo
    public void collectAdjacentPrefetchPositions(int r5, int r6, RecyclerView.x r7, RecyclerView.m.c r8) {
        if (this.f == 0) goto L7;
        r5 = r6;
    L7:
        if (getChildCount() == 0) goto L31;
        if (r5 == 0) goto L37;
        M(r5, r7);
        int[] r9 = this.x;
        if (r9 != null) goto L13;
    L14:
        this.x = new int[this.a];
    L15:
        int r10 = 0;
        int r11 = 0;
        int r0 = 0;
    L17:
        if (r11 >= this.a) goto L26;
        o r1 = this.h;
        if (r1.d != (-1)) goto L21;
        int r2 = r1.f;
        int r3 = this.b[r11].u(r2);
    L22:
        int r4 = r2 - r3;
        if (r4 < 0) goto L25;
        this.x[r0] = r4;
        r0 = r0 + 1;
    L25:
        r11 = r11 + 1;
        goto L17
    L21:
        r2 = this.b[r11].q(r1.g);
        r3 = this.h.g;
        goto L22
    L26:
        Arrays.sort(this.x, 0, r0);
    L27:
        if (r10 >= r0) goto L38;
        if (this.h.a(r7) == false) goto L39;
        r8.a(this.h.c, this.x[r10]);
        o r12 = this.h;
        r12.c += r12.d;
        r10 = r10 + 1;
        goto L27
    L39:
        return;
    L38:
        return;
    L13:
        if (r9.length >= this.a) goto L15;
    L37:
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
        int r5 = f(r4);
        PointF r0 = new PointF();
        if (r5 != 0) goto L7;
        return null;
    L7:
        if (this.f != 0) goto L9;
        r0.x = r5;
        r0.y = 0.0f;
    L10:
        return r0;
    L9:
        r0.x = 0.0f;
        r0.y = r5;
        goto L10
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

    boolean d() {
        int r0 = this.b[0].u(Integer.MIN_VALUE);
        int r4 = 1;
    L4:
        if (r4 >= this.a) goto L9;
        if (this.b[r4].u(Integer.MIN_VALUE) != r0) goto L7;
        r4 = r4 + 1;
        goto L4
    L7:
        return false;
    L9:
        return true;
    }

    boolean g() {
        if (getChildCount() != 0) goto L5;
    L35:
        return false;
    L5:
        if (this.o == 0) goto L35;
        if (isAttachedToWindow() == false) goto L35;
        if (this.j == false) goto L12;
        int r0 = y();
        int r2 = x();
    L14:
        if (r0 != 0) goto L21;
        if (G() == null) goto L21;
        this.n.b();
    L18:
        requestSimpleAnimationsInNextLayout();
        requestLayout();
        return true;
    L21:
        if (this.v == true) goto L24;
        return false;
    L24:
        if (this.j == false) goto L26;
        int r4 = -1;
    L27:
        int r3 = r2 + 1;
        LazySpanLookup.FullSpanItem r6 = this.n.e(r0, r3, r4, true);
        if (r6 != null) goto L31;
        this.v = false;
        this.n.d(r3);
        return false;
    L31:
        LazySpanLookup.FullSpanItem r1 = this.n.e(r0, r6.mPosition, r4 * (-1), true);
        if (r1 != null) goto L34;
        this.n.d(r6.mPosition);
        goto L18
    L34:
        this.n.d(r1.mPosition + 1);
        goto L18
    L26:
        r4 = 1;
        goto L27
    L12:
        r0 = x();
        r2 = y();
        goto L14
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        if (this.f != 0) goto L7;
        return new LayoutParams(-2, -1);
    L7:
        return new LayoutParams(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public RecyclerView.LayoutParams generateLayoutParams(Context r2, AttributeSet r3) {
        return new LayoutParams(r2, r3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public RecyclerView.LayoutParams generateLayoutParams(ViewGroup.LayoutParams r2) {
        if ((r2 instanceof ViewGroup.MarginLayoutParams) == false) goto L7;
        return new LayoutParams((ViewGroup.MarginLayoutParams) r2);
    L7:
        return new LayoutParams(r2);
    }

    public int getOrientation() {
        return this.f;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean isAutoMeasureEnabled() {
        if (this.o == 0) goto L5;
        return true;
    L5:
        return false;
    }

    boolean isLayoutRTL() {
        if (getLayoutDirection() == 1) goto L7;
        return false;
    L7:
        return true;
    }

    public int[] m(int[] r4) {
        if (r4 != null) goto L5;
        r4 = new int[this.a];
    L6:
        int r0 = 0;
    L8:
        if (r0 >= this.a) goto L10;
        r4[r0] = this.b[r0].f();
        r0 = r0 + 1;
        goto L8
    L10:
        return r4;
    L5:
        if (r4.length >= this.a) goto L6;
        throw new IllegalArgumentException("Provided int[]'s size must be more than or equal to span count. Expected:" + this.a + ", array size:" + r4.length);
    }

    View o(boolean r8) {
        int r0 = this.c.n();
        int r1 = this.c.i();
        int r2 = getChildCount() - 1;
        View r3 = null;
    L3:
        if (r2 < 0) goto L15;
        View r4 = getChildAt(r2);
        int r5 = this.c.g(r4);
        int r6 = this.c.d(r4);
        if (r6 <= r0) goto L14;
        if (r5 >= r1) goto L14;
        if (r6 <= r1) goto L13;
        if (r8 == false) goto L13;
        if (r3 != null) goto L14;
        r3 = r4;
    L13:
        return r4;
    L14:
        r2 = r2 - 1;
        goto L3
    L15:
        return r3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void offsetChildrenHorizontal(int r3) {
        super.offsetChildrenHorizontal(r3);
        int r0 = 0;
    L4:
        if (r0 >= this.a) goto L6;
        this.b[r0].w(r3);
        r0 = r0 + 1;
        goto L4
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void offsetChildrenVertical(int r3) {
        super.offsetChildrenVertical(r3);
        int r0 = 0;
    L4:
        if (r0 >= this.a) goto L6;
        this.b[r0].w(r3);
        r0 = r0 + 1;
        goto L4
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onAdapterChanged(@Nullable RecyclerView.Adapter r1, @Nullable RecyclerView.Adapter r2) {
        this.n.b();
        int r3 = 0;
    L4:
        if (r3 >= this.a) goto L6;
        this.b[r3].e();
        r3 = r3 + 1;
        goto L4
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onDetachedFromWindow(RecyclerView r2, RecyclerView.s r3) {
        super.onDetachedFromWindow(r2, r3);
        removeCallbacks(this.y);
        int r4 = 0;
    L4:
        if (r4 >= this.a) goto L6;
        this.b[r4].e();
        r4 = r4 + 1;
        goto L4
    L6:
        r2.requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    @Nullable
    public View onFocusSearchFailed(View r9, int r10, RecyclerView.s r11, RecyclerView.x r12) {
        if (getChildCount() != 0) goto L5;
        return null;
    L5:
        View r13 = findContainingItemView(r9);
        if (r13 != null) goto L8;
        return null;
    L8:
        resolveShouldLayoutReverse();
        int r14 = convertFocusDirectionToLayoutDirection(r10);
        if (r14 != Integer.MIN_VALUE) goto L11;
        return null;
    L11:
        LayoutParams r0 = (LayoutParams) r13.getLayoutParams();
        boolean r2 = r0.b;
        c r1 = r0.a;
        if (r14 != 1) goto L14;
        int r4 = y();
    L15:
        Y(r4, r12);
        S(r14);
        o r5 = this.h;
        r5.c = r5.d + r4;
        r5.b = (int) (this.c.o() * 0.33333334f);
        o r6 = this.h;
        r6.h = true;
        int r7 = 0;
        r6.a = false;
        l(r11, r6, r12);
        this.p = this.j;
        if (r2 == true) goto L22;
        View r15 = r1.r(r4, r14);
        if (r15 == null) goto L22;
        if (r15 == r13) goto L22;
        return r15;
    L22:
        if (L(r14) == false) goto L30;
        int r16 = this.a - 1;
    L24:
        if (r16 < 0) goto L38;
        View r17 = this.b[r16].r(r4, r14);
        if (r17 == null) goto L29;
        if (r17 == r13) goto L29;
        return r17;
    L29:
        r16 = r16 - 1;
    L38:
        boolean r18 = !this.i;
        if (r14 != (-1)) goto L41;
        boolean r19 = true;
    L42:
        if (r18 != r19) goto L44;
        boolean r110 = true;
    L45:
        if (r2 == true) goto L54;
        if (r110 == false) goto L48;
        int r111 = r1.g();
    L49:
        View r112 = findViewByPosition(r111);
        if (r112 == null) goto L54;
        if (r112 == r13) goto L54;
        return r112;
    L48:
        r111 = r1.j();
    L54:
        if (L(r14) == false) goto L70;
        int r113 = this.a - 1;
    L56:
        if (r113 < 0) goto L80;
        if (r113 == r1.e) goto L68;
        c[] r114 = this.b;
        if (r110 == false) goto L63;
        int r115 = r114[r113].g();
    L64:
        View r116 = findViewByPosition(r115);
        if (r116 == null) goto L68;
        if (r116 == r13) goto L68;
        return r116;
    L63:
        r115 = r114[r113].j();
    L68:
        r113 = r113 - 1;
    L80:
        return null;
    L70:
        if (r7 >= this.a) goto L80;
        c[] r117 = this.b;
        if (r110 == false) goto L74;
        int r118 = r117[r7].g();
    L75:
        View r119 = findViewByPosition(r118);
        if (r119 == null) goto L79;
        if (r119 == r13) goto L79;
        return r119;
    L79:
        r7 = r7 + 1;
        goto L70
    L74:
        r118 = r117[r7].j();
        goto L75
    L44:
        r110 = false;
        goto L45
    L41:
        r19 = false;
        goto L42
    L30:
        int r120 = 0;
    L32:
        if (r120 >= this.a) goto L38;
        View r121 = this.b[r120].r(r4, r14);
        if (r121 == null) goto L37;
        if (r121 == r13) goto L37;
        return r121;
    L37:
        r120 = r120 + 1;
        goto L32
    L14:
        r4 = x();
        goto L15
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onInitializeAccessibilityEvent(AccessibilityEvent r3) {
        super.onInitializeAccessibilityEvent(r3);
        if (getChildCount() <= 0) goto L13;
        View r1 = p(false);
        View r0 = o(false);
        if (r1 == null) goto L14;
        if (r0 == null) goto L16;
        int r2 = getPosition(r1);
        int r4 = getPosition(r0);
        if (r2 >= r4) goto L11;
        r3.setFromIndex(r2);
        r3.setToIndex(r4);
        return;
    L11:
        r3.setFromIndex(r4);
        r3.setToIndex(r2);
        return;
    L16:
        return;
    L14:
        return;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onItemsAdded(RecyclerView r1, int r2, int r3) {
        F(r2, r3, 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onItemsChanged(RecyclerView r1) {
        this.n.b();
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onItemsMoved(RecyclerView r1, int r2, int r3, int r4) {
        F(r2, r3, 8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onItemsRemoved(RecyclerView r1, int r2, int r3) {
        F(r2, r3, 2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onItemsUpdated(RecyclerView r1, int r2, int r3, Object r4) {
        F(r2, r3, 4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onLayoutChildren(RecyclerView.s r2, RecyclerView.x r3) {
        K(r2, r3, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onLayoutCompleted(RecyclerView.x r1) {
        super.onLayoutCompleted(r1);
        this.l = -1;
        this.m = Integer.MIN_VALUE;
        this.r = null;
        this.u.c();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onRestoreInstanceState(Parcelable r3) {
        if ((r3 instanceof SavedState) == false) goto L9;
        SavedState r4 = (SavedState) r3;
        this.r = r4;
        if (this.l == (-1)) goto L7;
        r4.invalidateAnchorPositionInfo();
        this.r.invalidateSpanInfo();
    L7:
        requestLayout();
        return;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public Parcelable onSaveInstanceState() {
        if (this.r != null) goto L5;
        SavedState r0 = new SavedState();
        r0.mReverseLayout = this.i;
        r0.mAnchorLayoutFromEnd = this.p;
        r0.mLastLayoutRTL = this.q;
        LazySpanLookup r1 = this.n;
        int r2 = 0;
        if (r1 == null) goto L11;
        int[] r3 = r1.a;
        if (r3 == null) goto L11;
        r0.mSpanLookup = r3;
        r0.mSpanLookupSize = r3.length;
        r0.mFullSpanItems = r1.b;
    L13:
        if (getChildCount() > 0) goto L15;
        r0.mAnchorPosition = -1;
        r0.mVisibleAnchorPosition = -1;
        r0.mSpanOffsetsSize = 0;
    L32:
        return r0;
    L15:
        if (this.p == false) goto L17;
        int r4 = y();
    L18:
        r0.mAnchorPosition = r4;
        r0.mVisibleAnchorPosition = q();
        int r5 = this.a;
        r0.mSpanOffsetsSize = r5;
        r0.mSpanOffsets = new int[r5];
    L20:
        if (r2 >= this.a) goto L32;
        if (this.p == false) goto L26;
        int r6 = this.b[r2].q(Integer.MIN_VALUE);
        if (r6 == Integer.MIN_VALUE) goto L30;
        int r7 = this.c.i();
    L29:
        r6 = r6 - r7;
    L30:
        r0.mSpanOffsets[r2] = r6;
        r2 = r2 + 1;
        goto L20
    L26:
        r6 = this.b[r2].u(Integer.MIN_VALUE);
        if (r6 == Integer.MIN_VALUE) goto L30;
        r7 = this.c.n();
        goto L29
    L17:
        r4 = x();
    L11:
        r0.mSpanLookupSize = 0;
        goto L13
    L5:
        return new SavedState(this.r);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onScrollStateChanged(int r1) {
        if (r1 != 0) goto L5;
        g();
        return;
    }

    View p(boolean r9) {
        int r0 = this.c.n();
        int r1 = this.c.i();
        int r2 = getChildCount();
        View r3 = null;
        int r4 = 0;
    L3:
        if (r4 >= r2) goto L15;
        View r5 = getChildAt(r4);
        int r6 = this.c.g(r5);
        if (this.c.d(r5) <= r0) goto L14;
        if (r6 >= r1) goto L14;
        if (r6 >= r0) goto L13;
        if (r9 == false) goto L13;
        if (r3 != null) goto L14;
        r3 = r5;
    L13:
        return r5;
    L14:
        r4 = r4 + 1;
        goto L3
    L15:
        return r3;
    }

    int q() {
        if (this.j == false) goto L5;
        View r0 = o(true);
    L6:
        if (r0 != null) goto L9;
        return -1;
    L9:
        return getPosition(r0);
    L5:
        r0 = p(true);
        goto L6
    }

    public int[] r(int[] r4) {
        if (r4 != null) goto L5;
        r4 = new int[this.a];
    L6:
        int r0 = 0;
    L8:
        if (r0 >= this.a) goto L10;
        r4[r0] = this.b[r0].h();
        r0 = r0 + 1;
        goto L8
    L10:
        return r4;
    L5:
        if (r4.length >= this.a) goto L6;
        throw new IllegalArgumentException("Provided int[]'s size must be more than or equal to span count. Expected:" + this.a + ", array size:" + r4.length);
    }

    public int[] s(int[] r4) {
        if (r4 != null) goto L5;
        r4 = new int[this.a];
    L6:
        int r0 = 0;
    L8:
        if (r0 >= this.a) goto L10;
        r4[r0] = this.b[r0].i();
        r0 = r0 + 1;
        goto L8
    L10:
        return r4;
    L5:
        if (r4.length >= this.a) goto L6;
        throw new IllegalArgumentException("Provided int[]'s size must be more than or equal to span count. Expected:" + this.a + ", array size:" + r4.length);
    }

    int scrollBy(int r3, RecyclerView.s r4, RecyclerView.x r5) {
        if (getChildCount() == 0) goto L14;
        if (r3 == 0) goto L14;
        M(r3, r5);
        int r6 = l(r4, this.h, r5);
        if (this.h.b < r6) goto L12;
        if (r3 >= 0) goto L11;
        r3 = -r6;
        goto L12
    L11:
        r3 = r6;
    L12:
        this.c.s(-r3);
        this.p = this.j;
        o r7 = this.h;
        r7.b = 0;
        O(r4, r7);
        return r3;
    L14:
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int scrollHorizontallyBy(int r1, RecyclerView.s r2, RecyclerView.x r3) {
        return scrollBy(r1, r2, r3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void scrollToPosition(int r3) {
        SavedState r0 = this.r;
        if (r0 != null) goto L5;
    L7:
        this.l = r3;
        this.m = Integer.MIN_VALUE;
        requestLayout();
        return;
    L5:
        if (r0.mAnchorPosition == r3) goto L7;
        r0.invalidateAnchorPositionInfo();
        goto L7
    }

    public void scrollToPositionWithOffset(int r2, int r3) {
        SavedState r0 = this.r;
        if (r0 == null) goto L5;
        r0.invalidateAnchorPositionInfo();
    L5:
        this.l = r2;
        this.m = r3;
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public int scrollVerticallyBy(int r1, RecyclerView.s r2, RecyclerView.x r3) {
        return scrollBy(r1, r2, r3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void setMeasuredDimension(Rect r5, int r6, int r7) {
        int r0 = getPaddingLeft() + getPaddingRight();
        int r1 = getPaddingTop() + getPaddingBottom();
        if (this.f != 1) goto L5;
        int r8 = RecyclerView.m.chooseSize(r7, r5.height() + r1, getMinimumHeight());
        int r9 = RecyclerView.m.chooseSize(r6, (this.g * this.a) + r0, getMinimumWidth());
    L6:
        setMeasuredDimension(r9, r8);
        return;
    L5:
        r9 = RecyclerView.m.chooseSize(r6, r5.width() + r0, getMinimumWidth());
        r8 = RecyclerView.m.chooseSize(r7, (this.g * this.a) + r1, getMinimumHeight());
        goto L6
    }

    public void setOrientation(int r2) {
        if (r2 != 0) goto L4;
    L8:
        assertNotInLayoutOrScroll(null);
        if (r2 != this.f) goto L11;
        return;
    L11:
        this.f = r2;
        u r3 = this.c;
        this.c = this.d;
        this.d = r3;
        requestLayout();
        return;
    L4:
        if (r2 == 1) goto L8;
        throw new IllegalArgumentException("invalid orientation.");
    }

    public void setReverseLayout(boolean r3) {
        assertNotInLayoutOrScroll(null);
        SavedState r0 = this.r;
        if (r0 != null) goto L5;
    L7:
        this.i = r3;
        requestLayout();
        return;
    L5:
        if (r0.mReverseLayout == r3) goto L7;
        r0.mReverseLayout = r3;
        goto L7
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void smoothScrollToPosition(RecyclerView r1, RecyclerView.x r2, int r3) {
        p r4 = new p(r1.getContext());
        r4.setTargetPosition(r3);
        startSmoothScroll(r4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean supportsPredictiveItemAnimations() {
        if (this.r != null) goto L5;
        return true;
    L5:
        return false;
    }

    public int[] u(int[] r4) {
        if (r4 != null) goto L5;
        r4 = new int[this.a];
    L6:
        int r0 = 0;
    L8:
        if (r0 >= this.a) goto L10;
        r4[r0] = this.b[r0].k();
        r0 = r0 + 1;
        goto L8
    L10:
        return r4;
    L5:
        if (r4.length >= this.a) goto L6;
        throw new IllegalArgumentException("Provided int[]'s size must be more than or equal to span count. Expected:" + this.a + ", array size:" + r4.length);
    }

    int x() {
        if (getChildCount() != 0) goto L6;
        return 0;
    L6:
        return getPosition(getChildAt(0));
    }

    int y() {
        int r0 = getChildCount();
        if (r0 != 0) goto L6;
        return 0;
    L6:
        return getPosition(getChildAt(r0 - 1));
    }
}
