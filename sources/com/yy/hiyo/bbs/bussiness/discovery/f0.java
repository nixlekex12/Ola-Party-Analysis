package com.yy.hiyo.bbs.bussiness.discovery;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.yy.hiyo.bbs.bussiness.discovery.holder.BaseDiscoverHolder;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import net.ihago.bbs.srv.mgr.ReadDiscoverReq;
import net.ihago.bbs.srv.mgr.ReadDiscoverRes;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class f0 extends RecyclerView.q implements View.OnAttachStateChangeListener {

    @NotNull
    private final RecyclerView a;

    public static final class a extends com.yy.hiyo.proto.callback.k<ReadDiscoverRes> {
        a() {
            super("reportDiscoverPeopleShow");
        }
    }

    public f0(@NotNull RecyclerView r2) {
        Intrinsics.checkNotNullParameter(r2, "recyclerView");
        this.a = r2;
        r2.addOnScrollListener(this);
        r2.addOnAttachStateChangeListener(this);
    }

    public static /* synthetic */ void d(f0 r0) {
        m(r0);
    }

    public static /* synthetic */ void e(f0 r0) {
        k(r0);
    }

    private final IntRange f(RecyclerView r6, IntRange r7) {
        int r0 = r7.d();
        int r1 = r7.e();
        int r3 = -1;
        if (r0 > r1) goto L14;
    L4:
        RecyclerView.a0 r4 = r6.findViewHolderForAdapterPosition(r0);
        if (r4 == null) goto L12;
        View r5 = r4.itemView;
        if (r5 == null) goto L12;
        if (h(r5) < 0.6f) goto L12;
    L15:
        int r2 = r7.d();
        int r8 = r7.e();
        if (r2 > r8) goto L27;
    L17:
        RecyclerView.a0 r9 = r6.findViewHolderForAdapterPosition(r8);
        if (r9 == null) goto L25;
        View r10 = r9.itemView;
        if (r10 == null) goto L25;
        if (h(r10) < 0.6f) goto L25;
        r3 = r8;
    L25:
        if (r8 == r2) goto L27;
        r8 = r8 - 1;
    L27:
        com.yy.base.logger.m.l("DiscoverPeopleScrollHelper", "filterInvalidRange startPosition: " + r0 + ", endPosition : " + r3, new Object[0]);
        return new IntRange(r0, r3);
    L12:
        if (r0 == r1) goto L14;
        r0 = r0 + 1;
    L14:
        r0 = -1;
        goto L15
    }

    private final IntRange g(RecyclerView r6) {
        RecyclerView.m r0 = r6.getLayoutManager();
        if ((r0 instanceof LinearLayoutManager) == false) goto L7;
        LinearLayoutManager r1 = (LinearLayoutManager) r0;
        return f(r6, new IntRange(r1.findFirstVisibleItemPosition(), r1.findLastVisibleItemPosition()));
    L7:
        if ((r0 instanceof GridLayoutManager) == false) goto L11;
        GridLayoutManager r2 = (GridLayoutManager) r0;
        return f(r6, new IntRange(r2.findFirstVisibleItemPosition(), r2.findLastVisibleItemPosition()));
    L11:
        if ((r0 instanceof StaggeredGridLayoutManager) == false) goto L15;
        StaggeredGridLayoutManager r3 = (StaggeredGridLayoutManager) r0;
        int r4 = r3.E();
        int[] r5 = new int[r4];
        r3.m(r5);
        int[] r7 = new int[r4];
        r3.s(r7);
        return f(r6, new IntRange(r5[0], r7[r4 - 1]));
    L15:
        return IntRange.f.a();
    }

    private final float h(View r3) {
        Rect r0 = new Rect();
        r3.getGlobalVisibleRect(r0);
        if (r3.getWidth() > 0) goto L5;
        return 0.0f;
    L5:
        if (r3.getHeight() > 0) goto L7;
        return 0.0f;
    L7:
        return (r0.width() * r0.height()) / (r3.getWidth() * r3.getHeight());
    }

    private static final void k(f0 r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.n(r1.a);
    }

    private static final void m(f0 r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.n(r1.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void n(RecyclerView r8) {
        IntRange r0 = g(r8);
        com.yy.base.logger.m.l("DiscoverPeopleScrollHelper", "reportCurrentShowingUidList visiblePositions: " + r0, new Object[0]);
        if (r0.isEmpty() == false) goto L5;
        return;
    L5:
        ArrayList r1 = new ArrayList();
        int r3 = r0.d();
        int r2 = r0.e();
        if (r3 > r2) goto L16;
    L7:
        RecyclerView.a0 r5 = r8.findViewHolderForAdapterPosition(r3);
        if ((r5 instanceof BaseDiscoverHolder) == false) goto L10;
        BaseDiscoverHolder r6 = (BaseDiscoverHolder) r5;
    L11:
        if (r6 == null) goto L14;
        r1.add(Long.valueOf(((com.yy.hiyo.bbs.base.bean.c) r6.getData()).h().uid));
    L14:
        if (r3 == r2) goto L16;
        r3 = r3 + 1;
        goto L7
    L10:
        r6 = null;
    L16:
        com.yy.base.logger.m.l("DiscoverPeopleScrollHelper", "reportCurrentShowingUidList currentShowingUidList: " + r1.size(), new Object[0]);
        if ((!r1.isEmpty()) == false) goto L21;
        o(r1);
        return;
    }

    public final void i() {
    }

    public final void j() {
        com.yy.base.taskexecutor.u.X(new e0(this), 50);
    }

    public final void l() {
        com.yy.base.taskexecutor.u.X(new d0(this), 50);
    }

    public final void o(@NotNull List<Long> r3) {
        Intrinsics.checkNotNullParameter(r3, "uids");
        ReadDiscoverReq r4 = new ReadDiscoverReq.Builder().uids(r3).build();
        com.yy.hiyo.proto.r.o().H(r4, new a());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void onScrollStateChanged(@NotNull RecyclerView r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "recyclerView");
        super.onScrollStateChanged(r2, r3);
        if (r3 != 0) goto L6;
        n(r2);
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
