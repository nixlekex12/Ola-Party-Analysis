package com.yy.hiyo.bbs.bussiness.common;

import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.hiyo.bbs.b1;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class e0 extends RecyclerView.q implements RecyclerView.n, View.OnAttachStateChangeListener {

    @NotNull
    public static final a h = null;

    @NotNull
    private final RecyclerView a;
    private int b;
    private int c;
    private boolean d;

    @NotNull
    private final HashMap<BaseItemBinder.ViewHolder<?>, Long> f;

    @NotNull
    private final HashMap<View, Long> g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        h = new a(null);
    }

    public e0(@NotNull RecyclerView r2) {
        Intrinsics.checkNotNullParameter(r2, "mRecyclerView");
        this.a = r2;
        this.c = 1;
        r2.addOnScrollListener(this);
        r2.addOnChildAttachStateChangeListener(this);
        r2.addOnAttachStateChangeListener(this);
        this.f = new HashMap();
        this.g = new HashMap();
    }

    public static /* synthetic */ void d(e0 r0) {
        l(r0);
    }

    private final IntRange e(RecyclerView r8, float r9, IntRange r10) {
        int r0 = r10.d();
        int r1 = r10.e();
        int r4 = -1;
        if (r0 > r1) goto L14;
    L4:
        RecyclerView.a0 r5 = r8.findViewHolderForAdapterPosition(r0);
        if (r5 == null) goto L7;
        View r6 = r5.itemView;
    L8:
        if (r6 == null) goto L12;
        com.yy.appbase.common.helper.h r7 = com.yy.appbase.common.helper.h.a;
        View r11 = r5.itemView;
        Intrinsics.checkNotNullExpressionValue(r11, "holder.itemView");
        if (r7.d(r11) < r9) goto L12;
    L15:
        int r2 = r10.d();
        int r12 = r10.e();
        if (r2 > r12) goto L28;
    L17:
        RecyclerView.a0 r13 = r8.findViewHolderForAdapterPosition(r12);
        if (r13 == null) goto L20;
        View r14 = r13.itemView;
    L21:
        if (r14 == null) goto L25;
        com.yy.appbase.common.helper.h r15 = com.yy.appbase.common.helper.h.a;
        View r16 = r13.itemView;
        Intrinsics.checkNotNullExpressionValue(r16, "holder.itemView");
        if (r15.d(r16) < r9) goto L25;
        r4 = r12;
    L25:
        if (r12 == r2) goto L28;
        r12 = r12 - 1;
        goto L17
    L20:
        r14 = null;
    L28:
        return new IntRange(r0, r4);
    L12:
        if (r0 == r1) goto L14;
        r0 = r0 + 1;
        goto L4
    L7:
        r6 = null;
    L14:
        r0 = -1;
        goto L15
    }

    private final IntRange f(RecyclerView r5, float r6) {
        RecyclerView.m r0 = r5.getLayoutManager();
        if ((r0 instanceof LinearLayoutManager) == false) goto L7;
        LinearLayoutManager r1 = (LinearLayoutManager) r0;
        return e(r5, r6, new IntRange(r1.findFirstVisibleItemPosition(), r1.findLastVisibleItemPosition()));
    L7:
        if ((r0 instanceof GridLayoutManager) == false) goto L11;
        GridLayoutManager r2 = (GridLayoutManager) r0;
        return e(r5, r6, new IntRange(r2.findFirstVisibleItemPosition(), r2.findLastVisibleItemPosition()));
    L11:
        if ((r0 instanceof StaggeredGridLayoutManager) == false) goto L15;
        StaggeredGridLayoutManager r3 = (StaggeredGridLayoutManager) r0;
        int[] r4 = new int[r3.E()];
        r3.m(r4);
        int[] r7 = new int[r3.E()];
        r3.u(r7);
        return e(r5, r6, new IntRange(r4[0], r7[r3.E() - 1]));
    L15:
        return IntRange.f.a();
    }

    private final void g(Object r8, long r9) {
        if ((r8 instanceof BasePostInfo) == false) goto L6;
        b1.a.r0(this.b, r9, this.c, (BasePostInfo) r8);
        return;
    }

    private final void h(Object r1) {
        boolean r2 = r1 instanceof BasePostInfo;
    }

    private static final void l(e0 r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.o(r1.a);
    }

    private final void o(RecyclerView r9) {
        IntRange r0 = f(r9, 0.9f);
        if (r0.isEmpty() == false) goto L5;
        return;
    L5:
        HashMap r1 = new HashMap();
        int r2 = r0.d();
        int r3 = r0.e();
        if (r2 > r3) goto L12;
    L7:
        RecyclerView.a0 r4 = r9.findViewHolderForAdapterPosition(r2);
        if ((r4 instanceof BaseItemBinder.ViewHolder) == false) goto L10;
        r1.put(r4, Long.valueOf(System.currentTimeMillis()));
    L10:
        if (r2 == r3) goto L12;
        r2 = r2 + 1;
    L12:
        Iterator<Map.Entry<BaseItemBinder.ViewHolder<?>, Long>> r10 = this.f.entrySet().iterator();
    L14:
        if (r10.hasNext() == false) goto L18;
        Map.Entry<BaseItemBinder.ViewHolder<?>, Long> r5 = r10.next();
        if (((Long) r1.remove(r5.getKey())) != null) goto L14;
        Object r6 = r5.getKey().getData();
        Intrinsics.checkNotNullExpressionValue(r6, "entry.key.data");
        g(r6, System.currentTimeMillis() - r5.getValue().longValue());
        r10.remove();
        goto L14
    L18:
        Iterator r11 = r1.entrySet().iterator();
    L20:
        if (r11.hasNext() == false) goto L22;
        Map.Entry r7 = (Map.Entry) r11.next();
        HashMap<BaseItemBinder.ViewHolder<?>, Long> r8 = this.f;
        Object r12 = r7.getKey();
        r8.put((BaseItemBinder.ViewHolder<?>) r12, (Long) r7.getValue());
        Object r13 = ((BaseItemBinder.ViewHolder) r7.getKey()).getData();
        Intrinsics.checkNotNullExpressionValue(r13, "entry.key.data");
        h(r13);
        goto L20
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public void a(@NotNull View r9) {
        Intrinsics.checkNotNullParameter(r9, "view");
        this.g.remove(r9);
        Iterator<Map.Entry<BaseItemBinder.ViewHolder<?>, Long>> r0 = this.f.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L21;
        Map.Entry<BaseItemBinder.ViewHolder<?>, Long> r1 = r0.next();
        BaseItemBinder.ViewHolder<?> r2 = r1.getKey();
        if ((r2 instanceof RecyclerView.a0) == false) goto L4;
        if (Intrinsics.c(r2.itemView, r9) == false) goto L4;
        if (r1.getValue().longValue() <= 0) goto L4;
        Object r10 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r10, "holder.data");
        g(r10, System.currentTimeMillis() - r1.getValue().longValue());
        this.f.remove(r2);
        return;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public void c(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "view");
        this.g.put(r4, Long.valueOf(System.currentTimeMillis()));
    }

    public final void i() {
        this.d = false;
        Iterator<Map.Entry<BaseItemBinder.ViewHolder<?>, Long>> r0 = this.f.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        Map.Entry<BaseItemBinder.ViewHolder<?>, Long> r1 = r0.next();
        Object r2 = r1.getKey().getData();
        Intrinsics.checkNotNullExpressionValue(r2, "entry.key.data");
        g(r2, System.currentTimeMillis() - r1.getValue().longValue());
        goto L4
    L6:
        this.f.clear();
    }

    public final void j() {
        this.d = true;
        o(this.a);
    }

    public final void k() {
        if (this.d == true) goto L5;
        return;
    L5:
        com.yy.base.taskexecutor.u.W(new d0(this));
    }

    public final void m(int r1) {
        this.b = r1;
    }

    public final void n(int r1) {
        this.c = r1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void onScrollStateChanged(@NotNull RecyclerView r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "recyclerView");
        super.onScrollStateChanged(r2, r3);
        if (r3 != 0) goto L6;
        o(r2);
        return;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "v");
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "v");
        i();
    }
}
