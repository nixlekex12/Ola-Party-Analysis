package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
final class k implements Runnable {
    static final ThreadLocal<k> f = null;
    static Comparator<c> g;
    ArrayList<RecyclerView> a;
    long b;
    long c;
    private ArrayList<c> d;

    class a implements Comparator<c> {
        a() {
        }

        public int a(c r7, c r8) {
            RecyclerView r0 = r7.d;
            if (r0 != null) goto L5;
            boolean r3 = true;
        L7:
            if (r8.d != null) goto L9;
            boolean r4 = true;
        L11:
            if (r3 == r4) goto L16;
            if (r0 == null) goto L28;
            return -1;
        L28:
            return 1;
        L16:
            boolean r1 = r7.a;
            if (r1 == r8.a) goto L21;
            if (r1 == false) goto L29;
            return -1;
        L29:
            return 1;
        L21:
            int r2 = r8.b - r7.b;
            if (r2 == 0) goto L24;
            return r2;
        L24:
            int r9 = r7.c - r8.c;
            if (r9 == 0) goto L27;
            return r9;
        L27:
            return 0;
        L9:
            r4 = false;
            goto L11
        L5:
            r3 = false;
            goto L7
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(c r1, c r2) {
            return a(r1, r2);
        }
    }

    @SuppressLint({"VisibleForTests"})
    static class b implements RecyclerView.m.c {
        int a;
        int b;
        int[] c;
        int d;

        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.m.c
        public void a(int r6, int r7) {
            if (r6 < 0) goto L15;
            if (r7 < 0) goto L13;
            int r0 = this.d * 2;
            int[] r1 = this.c;
            if (r1 != null) goto L8;
            int[] r2 = new int[4];
            this.c = r2;
            Arrays.fill(r2, -1);
        L10:
            int[] r3 = this.c;
            r3[r0] = r6;
            r3[r0 + 1] = r7;
            this.d++;
            return;
        L8:
            if (r0 < r1.length) goto L10;
            int[] r4 = new int[r0 * 2];
            this.c = r4;
            System.arraycopy(r1, 0, r4, 0, r1.length);
            goto L10
        L13:
            throw new IllegalArgumentException("Pixel distance must be non-negative");
        L15:
            throw new IllegalArgumentException("Layout positions must be non-negative");
        }

        void b() {
            int[] r0 = this.c;
            if (r0 == null) goto L5;
            Arrays.fill(r0, -1);
        L5:
            this.d = 0;
        }

        void c(RecyclerView r5, boolean r6) {
            this.d = 0;
            int[] r0 = this.c;
            if (r0 == null) goto L5;
            Arrays.fill(r0, -1);
        L5:
            RecyclerView.m r1 = r5.mLayout;
            if (r5.mAdapter == null) goto L21;
            if (r1 != null) goto L9;
            return;
        L9:
            if (r1.isItemPrefetchEnabled() == false) goto L23;
            if (r6 == false) goto L15;
            if (r5.mAdapterHelper.p() == true) goto L17;
            r1.collectInitialPrefetchPositions(r5.mAdapter.getItemCount(), this);
        L17:
            int r2 = this.d;
            if (r2 <= r1.mPrefetchMaxCountObserved) goto L24;
            r1.mPrefetchMaxCountObserved = r2;
            r1.mPrefetchMaxObservedInInitialPrefetch = r6;
            r5.mRecycler.K();
            return;
        L24:
            return;
        L15:
            if (r5.hasPendingAdapterUpdates() == true) goto L17;
            r1.collectAdjacentPrefetchPositions(this.a, this.b, r5.mState, this);
            goto L17
        L23:
            return;
        }

        boolean d(int r5) {
            if (this.c == null) goto L11;
            int r0 = this.d * 2;
            int r2 = 0;
        L5:
            if (r2 >= r0) goto L11;
            if (this.c[r2] == r5) goto L8;
            r2 = r2 + 2;
            goto L5
        L8:
            return true;
        L11:
            return false;
        }

        void e(int r1, int r2) {
            this.a = r1;
            this.b = r2;
        }
    }

    static class c {
        public boolean a;
        public int b;
        public int c;
        public RecyclerView d;
        public int e;

        c() {
        }

        public void a() {
            this.a = false;
            this.b = 0;
            this.c = 0;
            this.d = null;
            this.e = 0;
        }
    }

    static {
        f = new ThreadLocal();
        g = new a();
    }

    k() {
        this.a = new ArrayList();
        this.d = new ArrayList();
    }

    private void b() {
        int r0 = this.a.size();
        int r2 = 0;
        int r3 = 0;
    L3:
        if (r2 >= r0) goto L8;
        RecyclerView r4 = this.a.get(r2);
        if (r4.getWindowVisibility() != 0) goto L7;
        r4.mPrefetchRegistry.c(r4, false);
        r3 = r3 + r4.mPrefetchRegistry.d;
    L7:
        r2 = r2 + 1;
        goto L3
    L8:
        this.d.ensureCapacity(r3);
        int r5 = 0;
        int r6 = 0;
    L9:
        if (r5 >= r0) goto L26;
        RecyclerView r7 = this.a.get(r5);
        if (r7.getWindowVisibility() != 0) goto L25;
        b r8 = r7.mPrefetchRegistry;
        int r9 = Math.abs(r8.a) + Math.abs(r8.b);
        int r10 = 0;
    L15:
        if (r10 >= (r8.d * 2)) goto L25;
        if (r6 < this.d.size()) goto L19;
        c r11 = new c();
        this.d.add(r11);
    L20:
        int[] r12 = r8.c;
        int r13 = r12[r10 + 1];
        if (r13 > r9) goto L23;
        boolean r14 = true;
    L24:
        r11.a = r14;
        r11.b = r9;
        r11.c = r13;
        r11.d = r7;
        r11.e = r12[r10];
        r6 = r6 + 1;
        r10 = r10 + 2;
        goto L15
    L23:
        r14 = false;
        goto L24
    L19:
        r11 = this.d.get(r6);
    L25:
        r5 = r5 + 1;
        goto L9
    L26:
        Collections.sort(this.d, g);
    }

    private void c(c r4, long r5) {
        if (r4.a == false) goto L5;
        long r0 = Long.MAX_VALUE;
    L6:
        RecyclerView.a0 r6 = i(r4.d, r4.e, r0);
        if (r6 != null) goto L9;
        return;
    L9:
        if (r6.mNestedRecyclerView != null) goto L11;
        return;
    L11:
        if (r6.isBound() == true) goto L13;
        return;
    L13:
        if (r6.isInvalid() == true) goto L19;
        h(r6.mNestedRecyclerView.get(), r5);
        return;
    L19:
        return;
    L5:
        r0 = r5;
        goto L6
    }

    private void d(long r4) {
        int r0 = 0;
    L4:
        if (r0 >= this.d.size()) goto L9;
        c r1 = this.d.get(r0);
        if (r1.d == null) goto L12;
        c(r1, r4);
        r1.a();
        r0 = r0 + 1;
        goto L4
    L12:
        return;
    }

    static boolean e(RecyclerView r5, int r6) {
        int r0 = r5.mChildHelper.j();
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L11;
        RecyclerView.a0 r3 = RecyclerView.getChildViewHolderInt(r5.mChildHelper.i(r2));
        if (r3.mPosition != r6) goto L10;
        if (r3.isInvalid() == true) goto L10;
        return true;
    L10:
        r2 = r2 + 1;
        goto L3
    L11:
        return false;
    }

    private void h(@Nullable RecyclerView r4, long r5) {
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.mDataSetHasChangedAfterLayout == true) goto L7;
    L9:
        b r0 = r4.mPrefetchRegistry;
        r0.c(r4, true);
        if (r0.d != 0) goto L21;
        return;
    L21:
        androidx.core.os.o.a("RV Nested Prefetch");     // Catch: Throwable -> L17
        r4.mState.g(r4.mAdapter);     // Catch: Throwable -> L17
        int r1 = 0;
    L13:
        if (r1 >= (r0.d * 2)) goto L16;
        i(r4, r0.c[r1], r5);     // Catch: Throwable -> L17
        r1 = r1 + 2;
        goto L13
    L16:
        androidx.core.os.o.b();
        return;
    L17:
        th = move-exception;
        androidx.core.os.o.b();
        throw th;
    L7:
        if (r4.mChildHelper.j() == 0) goto L9;
        r4.removeAndRecycleViews();
        goto L9
    }

    private RecyclerView.a0 i(RecyclerView r3, int r4, long r5) {
        if (e(r3, r4) == false) goto L6;
        return null;
    L6:
        RecyclerView.s r0 = r3.mRecycler;
        r3.onEnterLayoutOrScroll();     // Catch: Throwable -> L17
        RecyclerView.a0 r6 = r0.I(r4, false, r5);     // Catch: Throwable -> L17
        if (r6 != null) goto L10;
    L15:
        r3.onExitLayoutOrScroll(false);
        return r6;
    L10:
        if (r6.isBound() == true) goto L12;
    L14:
        r0.a(r6, false);     // Catch: Throwable -> L17
        goto L15
    L12:
        if (r6.isInvalid() == true) goto L14;
        r0.B(r6.itemView);     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        r3.onExitLayoutOrScroll(false);
        throw th;
    }

    public void a(RecyclerView r2) {
        this.a.add(r2);
    }

    void f(RecyclerView r6, int r7, int r8) {
        if (r6.isAttachedToWindow() == true) goto L5;
    L7:
        r6.mPrefetchRegistry.e(r7, r8);
        return;
    L5:
        if (this.b != 0) goto L7;
        this.b = r6.getNanoTime();
        r6.post(this);
        goto L7
    }

    void g(long r1) {
        b();
        d(r1);
    }

    public void j(RecyclerView r2) {
        this.a.remove(r2);
    }

    @Override // java.lang.Runnable
    public void run() {
        androidx.core.os.o.a("RV Prefetch");     // Catch: Throwable -> L19
        if (this.a.isEmpty() == false) goto L7;
    L5:
        this.b = 0;
        androidx.core.os.o.b();
        return;
    L7:
        int r2 = this.a.size();     // Catch: Throwable -> L19
        int r3 = 0;
        long r4 = 0;
    L8:
        if (r3 >= r2) goto L14;
        RecyclerView r6 = this.a.get(r3);     // Catch: Throwable -> L19
        if (r6.getWindowVisibility() != 0) goto L12;
        r4 = Math.max(r6.getDrawingTime(), r4);     // Catch: Throwable -> L19
    L12:
        r3 = r3 + 1;     // Catch: Throwable -> L19
        goto L8
    L14:
        if (r4 == 0) goto L5;
        g(TimeUnit.MILLISECONDS.toNanos(r4) + this.c);     // Catch: Throwable -> L19
        this.b = 0;
        androidx.core.os.o.b();
        return;
    L19:
        th = move-exception;
        this.b = 0;
        androidx.core.os.o.b();
        throw th;
    }
}
