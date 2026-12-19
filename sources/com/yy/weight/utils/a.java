package com.yy.weight.utils;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class a extends RecyclerView.q {
    private long a;
    private long b;
    private final float c;
    private int d;

    @NotNull
    private final ConcurrentHashMap<Integer, WeakReference<View>> f;

    @NotNull
    private final ConcurrentHashMap<Integer, Runnable> g;

    @NotNull
    private final ConcurrentHashMap<Integer, Long> h;

    @NotNull
    private final ConcurrentHashMap<Integer, Boolean> i;

    @NotNull
    private final List<Integer> j;

    @Nullable
    private RecyclerView k;

    @Nullable
    private InterfaceC2729a l;
    private boolean m;

    /* JADX INFO: renamed from: com.yy.weight.utils.a$a, reason: collision with other inner class name */
    public interface InterfaceC2729a {

        /* JADX INFO: renamed from: com.yy.weight.utils.a$a$a, reason: collision with other inner class name */
        public static final class C2730a {
            public static /* synthetic */ void a(InterfaceC2729a r0, int r1, boolean r2, long r3, int r5, Object r6) {
                if (r6 != null) goto L9;
                if ((r5 & 4) == 0) goto L6;
                r3 = 0;
            L6:
                r0.T0(r1, r2, r3);
                return;
            L9:
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: holderVisibilityChange");
            }
        }

        void T0(int r1, boolean r2, long r3);
    }

    public final class b implements Runnable {
        final /* synthetic */ a a;

        public b(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
        }
    }

    public final class c implements Runnable {
        private final int a;
        final /* synthetic */ a b;

        public c(a r1, int r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.g(this.b).put(Integer.valueOf(this.a), new b(this.b));
            Object r0 = a.f(this.b).get(Integer.valueOf(this.a));
            Boolean r1 = Boolean.TRUE;
            if (Intrinsics.c(r0, r1) == false) goto L5;
            return;
        L5:
            WeakReference r2 = (WeakReference) a.e(this.b).get(Integer.valueOf(this.a));
            if (r2 == null) goto L16;
            View r3 = (View) r2.get();
            if (r3 == null) goto L17;
            a r4 = this.b;
            if (a.d(r4, r3, this.a) == false) goto L18;
            InterfaceC2729a r5 = a.i(r4);
            if (r5 == null) goto L14;
            InterfaceC2729a.C2730a.a(r5, this.a, true, 0, 4, null);
        L14:
            a.f(r4).put(Integer.valueOf(this.a), r1);
            a.h(r4).put(Integer.valueOf(this.a), Long.valueOf(System.currentTimeMillis() - r4.o()));
            return;
        L18:
            return;
        L17:
            return;
        }
    }

    public a(long r1) {
        this.a = r1;
        this.b = -1;
        this.c = 0.5f;
        this.d = 300;
        this.f = new ConcurrentHashMap();
        this.g = new ConcurrentHashMap();
        this.h = new ConcurrentHashMap();
        this.i = new ConcurrentHashMap();
        this.j = new ArrayList();
    }

    public /* synthetic */ a(long r1, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 1) == 0) goto L5;
        r1 = 500;
    L5:
        this(r1);
    }

    public static final /* synthetic */ boolean d(a r0, View r1, int r2) {
        return r0.l(r1, r2);
    }

    public static final /* synthetic */ ConcurrentHashMap e(a r0) {
        return r0.f;
    }

    public static final /* synthetic */ ConcurrentHashMap f(a r0) {
        return r0.i;
    }

    public static final /* synthetic */ ConcurrentHashMap g(a r0) {
        return r0.g;
    }

    public static final /* synthetic */ ConcurrentHashMap h(a r0) {
        return r0.h;
    }

    public static final /* synthetic */ InterfaceC2729a i(a r0) {
        return r0.l;
    }

    private final boolean j(View r3, Rect r4) {
        if ((((r4.height() * 1.0f) * r4.width()) / (r3.getMeasuredHeight() * r3.getMeasuredWidth())) <= this.c) goto L5;
        return true;
    L5:
        return false;
    }

    private final boolean l(View r3, int r4) {
        if (r3.getVisibility() == 0) goto L5;
        return false;
    L5:
        Rect r5 = new Rect();
        if (r3.getGlobalVisibleRect(r5) == true) goto L8;
        return false;
    L8:
        return j(r3, r5);
    }

    private final List<Integer> m(RecyclerView r6, List<Integer> r7) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r8 = r7.iterator();
    L4:
        if (r8.hasNext() == false) goto L10;
        int r1 = ((Number) r8.next()).intValue();
        RecyclerView.a0 r2 = r6.findViewHolderForAdapterPosition(r1);
        if (r2 == null) goto L4;
        View r3 = r2.itemView;
        Intrinsics.checkNotNullExpressionValue(r3, "holder.itemView");
        if (l(r3, r1) == false) goto L4;
        r0.add(Integer.valueOf(r1));
        Integer r4 = Integer.valueOf(r1);
        this.f.put(r4, new WeakReference(r2.itemView));
        goto L4
    L10:
        return r0;
    }

    private final List<Integer> n(RecyclerView r5) {
        RecyclerView.m r0 = r5.getLayoutManager();
        if ((r0 instanceof LinearLayoutManager) == false) goto L7;
        LinearLayoutManager r1 = (LinearLayoutManager) r0;
        return m(r5, s(new IntRange(r1.findFirstVisibleItemPosition(), r1.findLastVisibleItemPosition())));
    L7:
        if ((r0 instanceof GridLayoutManager) == false) goto L11;
        GridLayoutManager r2 = (GridLayoutManager) r0;
        return m(r5, s(new IntRange(r2.findFirstVisibleItemPosition(), r2.findLastVisibleItemPosition())));
    L11:
        if ((r0 instanceof StaggeredGridLayoutManager) == false) goto L15;
        StaggeredGridLayoutManager r3 = (StaggeredGridLayoutManager) r0;
        int[] r4 = new int[r3.E()];
        r3.r(r4);
        int[] r6 = new int[r3.E()];
        r3.u(r6);
        return m(r5, s(new IntRange(r4[0], r6[r3.E() - 1])));
    L15:
        return new ArrayList();
    }

    private final void p(List<Integer> r11) {
        Iterator<T> r12 = r11.iterator();
    L4:
        if (r12.hasNext() == false) goto L17;
        int r0 = ((Number) r12.next()).intValue();
        if (this.i.get(Integer.valueOf(r0)) == null) goto L4;
        Boolean r1 = this.i.get(Integer.valueOf(r0));
        Boolean r2 = Boolean.FALSE;
        if (Intrinsics.c(r1, r2) == true) goto L4;
        InterfaceC2729a r3 = this.l;
        if (r3 == null) goto L16;
        long r6 = System.currentTimeMillis();
        Long r8 = this.h.get(Integer.valueOf(r0));
        if (r8 != null) goto L15;
        r8 = 0L;
    L15:
        Intrinsics.checkNotNullExpressionValue(r8, "mShowTimeMap[it] ?: 0");
        r3.T0(r0, false, r6 - r8.longValue());
    L16:
        Integer r4 = Integer.valueOf(r0);
        this.i.put(r4, r2);
        Integer r5 = Integer.valueOf(r0);
        this.h.put(r5, 0L);
        goto L4
    }

    private final void r(List<Integer> r6) {
        Iterator<T> r7 = r6.iterator();
    L4:
        if (r7.hasNext() == false) goto L11;
        int r0 = ((Number) r7.next()).intValue();
        RecyclerView r1 = this.k;
        if (r1 == null) goto L4;
        if ((this.g.get(Integer.valueOf(r0)) instanceof c) == true) goto L4;
        c r2 = new c(this, r0);
        Integer r3 = Integer.valueOf(r0);
        this.g.put(r3, r2);
        r1.postDelayed(r2, this.a);
        goto L4
    }

    private final List<Integer> s(IntRange r4) {
        ArrayList r0 = new ArrayList();
        int r1 = r4.d();
        int r5 = r4.e();
        if (r1 > r5) goto L7;
    L4:
        r0.add(Integer.valueOf(r1));
        if (r1 == r5) goto L7;
        r1 = r1 + 1;
    L7:
        return r0;
    }

    private final List<Integer> t(RecyclerView r5, List<Integer> r6) {
        if (this.j.size() == 0) goto L5;
        ArrayList r0 = new ArrayList();
        Iterator<T> r1 = this.j.iterator();
    L8:
        if (r1.hasNext() == false) goto L12;
        int r2 = ((Number) r1.next()).intValue();
        if (r6.contains(Integer.valueOf(r2)) == true) goto L8;
        r0.add(Integer.valueOf(r2));
        goto L8
    L12:
        Iterator r7 = r0.iterator();
    L14:
        if (r7.hasNext() == false) goto L16;
        int r3 = ((Number) r7.next()).intValue();
        r5.removeCallbacks(this.g.get(Integer.valueOf(r3)));
        Integer r4 = Integer.valueOf(r3);
        this.g.put(r4, new b(this));
        goto L14
    L16:
        return r0;
    L5:
        return new ArrayList();
    }

    private final void u(List<Integer> r2) {
        this.j.clear();
        this.j.addAll(r2);
    }

    public final void k(@NotNull RecyclerView r2) {
        Intrinsics.checkNotNullParameter(r2, "recyclerView");
        List<Integer> r0 = n(r2);
        p(t(r2, r0));
        r(r0);
        u(r0);
    }

    public final long o() {
        return this.a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void onScrollStateChanged(@NotNull RecyclerView r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "recyclerView");
        super.onScrollStateChanged(r2, r3);
        if (r3 != 0) goto L6;
        k(r2);
        return;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void onScrolled(@NotNull RecyclerView r6, int r7, int r8) {
        Intrinsics.checkNotNullParameter(r6, "recyclerView");
        super.onScrolled(r6, r7, r8);
        long r9 = System.currentTimeMillis();
        if ((r9 - this.b) >= this.d) goto L5;
        return;
    L5:
        this.b = r9;
        if (this.m == true) goto L9;
        k(r6);
        return;
    }

    public final void q(@NotNull RecyclerView r2, @Nullable InterfaceC2729a r3) {
        Intrinsics.checkNotNullParameter(r2, "recyclerView");
        this.l = r3;
        this.k = r2;
        r2.addOnScrollListener(this);
    }

    public final void v(boolean r1) {
        this.m = r1;
    }
}
