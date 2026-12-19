package com.yy.appbase.common.helper;

import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.g0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class f extends RecyclerView.q implements j {
    private final long a;
    private boolean b;

    @Nullable
    private RecyclerView c;
    private boolean d;
    private boolean f;
    private long g;

    @NotNull
    private IntRange h;

    @NotNull
    private final Map<Integer, l> i;

    @NotNull
    private final List<k> j;

    @NotNull
    private final List<c> k;

    @NotNull
    private Set<d> l;

    @NotNull
    private Set<e> m;

    public f() {
        this(0, 1, null);
    }

    public f(long r1) {
        this.a = r1;
        this.b = true;
        this.h = IntRange.f.a();
        this.i = new LinkedHashMap();
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.l = new LinkedHashSet();
        this.m = new LinkedHashSet();
    }

    public /* synthetic */ f(long r1, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 1) == 0) goto L5;
        r1 = 1000;
    L5:
        this(r1);
    }

    private final Map<Integer, l> g(IntRange r6, IntRange r7, long r8) {
        LinkedHashMap r0 = new LinkedHashMap();
        Iterator<Integer> r9 = r7.iterator();
    L4:
        if (r9.hasNext() == false) goto L11;
        int r1 = ((g0) r9).nextInt();
        int r2 = r6.d();
        boolean r4 = false;
        if (r1 > r6.e()) goto L9;
        if (r2 > r1) goto L9;
        r4 = true;
    L9:
        if (r4 == true) goto L4;
        r0.put(Integer.valueOf(r1), new l(r1, r8));
        goto L4
    L11:
        return r0;
    }

    private final boolean h(int r3) {
        RecyclerView r0 = this.c;
        if (r0 == null) goto L5;
        RecyclerView.a0 r4 = r0.findViewHolderForAdapterPosition(r3);
    L6:
        if (r4 != null) goto L9;
        return false;
    L9:
        if (this.f == false) goto L11;
        h r1 = h.a;
        View r5 = r4.itemView;
        Intrinsics.checkNotNullExpressionValue(r5, "holder.itemView");
        return r1.b(r5);
    L11:
        h r2 = h.a;
        View r6 = r4.itemView;
        Intrinsics.checkNotNullExpressionValue(r6, "holder.itemView");
        return r2.a(r6);
    L5:
        r4 = null;
        goto L6
    }

    private final void i(IntRange r10, IntRange r11) {
        long r0 = System.currentTimeMillis();
        int r2 = r10.d();
        int r3 = r10.e();
        if (r2 > r3) goto L17;
    L4:
        int r6 = r11.d();
        if (r2 > r11.e()) goto L8;
        if (r6 > r2) goto L8;
        boolean r7 = true;
    L9:
        if (r7 == true) goto L15;
        l r8 = this.i.get(Integer.valueOf(r2));
        if (r8 == null) goto L13;
        long r9 = r8.b();
    L14:
        o(r2, new a(r0 - r9));
        goto L15
    L13:
        r9 = r0;
    L15:
        if (r2 == r3) goto L17;
        r2 = r2 + 1;
    L8:
        r7 = false;
    L17:
        int r1 = r11.d();
        int r12 = r11.e();
        if (r1 > r12) goto L28;
    L19:
        int r4 = r10.d();
        if (r1 > r10.e()) goto L23;
        if (r4 > r1) goto L23;
        boolean r5 = true;
    L24:
        if (r5 == true) goto L26;
        o(r1, new b());
    L26:
        if (r1 == r12) goto L31;
        r1 = r1 + 1;
        goto L19
    L31:
        return;
    L23:
        r5 = false;
        goto L24
    }

    private final IntRange k(int r2, int r3) {
        if (r2 < 0) goto L15;
        if (r3 < 0) goto L15;
    L5:
        if (h(r2) == true) goto L9;
        if (r2 > r3) goto L9;
        r2 = r2 + 1;
    L9:
        if (h(r3) == true) goto L12;
        if (r3 < r2) goto L12;
        r3 = r3 - 1;
    L12:
        if (r2 > r3) goto L15;
        return new IntRange(r2, r3);
    L15:
        return IntRange.f.a();
    }

    private final IntRange l() {
        RecyclerView r0 = this.c;
        if (r0 == null) goto L5;
        RecyclerView.m r1 = r0.getLayoutManager();
    L7:
        if ((r1 instanceof LinearLayoutManager) == false) goto L11;
        LinearLayoutManager r2 = (LinearLayoutManager) r1;
        return k(r2.findFirstVisibleItemPosition(), r2.findLastVisibleItemPosition());
    L11:
        if ((r1 instanceof GridLayoutManager) == false) goto L15;
        GridLayoutManager r3 = (GridLayoutManager) r1;
        return k(r3.findFirstVisibleItemPosition(), r3.findLastVisibleItemPosition());
    L15:
        if ((r1 instanceof StaggeredGridLayoutManager) == false) goto L19;
        StaggeredGridLayoutManager r4 = (StaggeredGridLayoutManager) r1;
        int[] r5 = new int[r4.E()];
        r4.r(r5);
        int[] r6 = new int[r4.E()];
        r4.u(r6);
        return k(Math.min(r5[0], r5[r4.E() - 1]), Math.max(r6[0], r6[r4.E() - 1]));
    L19:
        return IntRange.f.a();
    L5:
        r1 = null;
        goto L7
    }

    private final void n(int r3, i r4) {
        com.yy.base.logger.m.o();
        Iterator<T> r0 = this.k.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((c) r0.next()).E3(r3, r4);
        goto L4
    }

    private final void o(int r3, m r4) {
        Iterator<T> r0 = this.l.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((d) r0.next()).f(r3, r4);
        goto L4
    }

    private final void p(IntRange r3, IntRange r4, long r5) {
        Iterator<T> r0 = this.m.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((e) r0.next()).j(r3, r4, r5);
        goto L4
    }

    private final void q() {
        if (this.d == true) goto L5;
        return;
    L5:
        IntRange r0 = this.h;
        IntRange r1 = l();
        long r2 = this.g;
        long r4 = System.currentTimeMillis();
        if (r0.isEmpty() == false) goto L8;
        long r3 = 0;
    L9:
        p(r1, r0, r3);
        Map<Integer, l> r5 = g(r0, r1, r4);
        Iterator<T> r6 = this.j.iterator();
    L11:
        if (r6.hasNext() == false) goto L14;
        ((k) r6.next()).b(r1);
        goto L11
    L14:
        if ((!r5.isEmpty()) == false) goto L16;
        k r7 = new k(r5, this, this.a);
        this.j.add(r7);
        r7.c();
    L16:
        i(r0, r1);
        Iterator<Map.Entry<Integer, l>> r8 = this.i.entrySet().iterator();
    L18:
        if (r8.hasNext() == false) goto L25;
        Map.Entry<Integer, l> r9 = r8.next();
        int r10 = r1.d();
        int r11 = r1.e();
        int r12 = r9.getKey().intValue();
        boolean r13 = false;
        if (r10 > r12) goto L23;
        if (r12 > r11) goto L23;
        r13 = true;
    L23:
        if (r13 == true) goto L18;
        r8.remove();
        goto L18
    L25:
        this.i.putAll(r5);
        this.g = r4;
        this.h = r1;
        return;
    L8:
        r3 = r4 - r2;
        goto L9
    }

    @Override // com.yy.appbase.common.helper.j
    public void b(@NotNull k r9, @NotNull Map<Integer, l> r10) {
        Intrinsics.checkNotNullParameter(r9, "task");
        Intrinsics.checkNotNullParameter(r10, "visibleMap");
        IntRange r0 = l();
        Iterator<T> r11 = r10.values().iterator();
    L4:
        if (r11.hasNext() == false) goto L16;
        l r1 = (l) r11.next();
        int r2 = r0.d();
        int r3 = r0.e();
        int r4 = r1.a();
        boolean r5 = false;
        if (r2 > r4) goto L9;
        if (r4 > r3) goto L9;
        r5 = true;
    L9:
        if (r5 == false) goto L4;
        int r6 = r1.a();
        i r7 = new i();
        RecyclerView r8 = this.c;
        if (r8 == null) goto L15;
        RecyclerView.a0 r12 = r8.findViewHolderForAdapterPosition(r1.a());
        if (r12 == null) goto L15;
        h r13 = h.a;
        View r14 = r12.itemView;
        Intrinsics.checkNotNullExpressionValue(r14, "holder.itemView");
        r7.d(r13.c(r14, r8));
        r7.c(r12.itemView.getMeasuredHeight());
    L15:
        Unit r15 = Unit.a;
        n(r6, r7);
        goto L4
    L16:
        this.j.remove(r9);
    }

    public final void d(@NotNull c r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.k.add(r2);
    }

    public final void e(@NotNull d r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.l.add(r2);
    }

    public final void f(@NotNull e r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.m.add(r2);
    }

    public final void j() {
        if (this.d == false) goto L5;
        u();
    L5:
        this.k.clear();
        this.l.clear();
        this.m.clear();
        RecyclerView r0 = this.c;
        if (r0 == null) goto L8;
        r0.removeOnScrollListener(this);
    L8:
        this.c = null;
    }

    public final void m(@NotNull RecyclerView r2) {
        Intrinsics.checkNotNullParameter(r2, "recyclerView");
        r2.addOnScrollListener(this);
        this.c = r2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void onScrollStateChanged(@NotNull RecyclerView r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "recyclerView");
        if (r3 != 0) goto L6;
        q();
        return;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void onScrolled(@NotNull RecyclerView r1, int r2, int r3) {
        Intrinsics.checkNotNullParameter(r1, "recyclerView");
        if (this.b == false) goto L6;
        q();
        this.b = false;
        return;
    }

    public final void r() {
        if (this.d == false) goto L6;
        u();
        t();
        return;
    }

    public final void s(boolean r1) {
        this.f = r1;
    }

    public final void t() {
        this.d = true;
        this.b = true;
        q();
    }

    public final void u() {
        i(this.h, IntRange.f.a());
        Iterator<T> r0 = this.j.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((k) r0.next()).a();
        goto L4
    L6:
        this.j.clear();
        this.g = 0;
        this.h = IntRange.f.a();
        this.i.clear();
        this.d = false;
    }
}
