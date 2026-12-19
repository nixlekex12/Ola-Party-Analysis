package com.yy.hiyo.gamelist.home.adapter.item.more;

import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.hiyo.gamelist.home.adapter.item.AGameItemData;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.module.recommend.RecommendGameModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.recommend.RecommendGameModuleDataKt;
import common.Page;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.n;
import kotlinx.coroutines.g0;
import kotlinx.coroutines.h0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class HomeMorePage_RecommendGameKt {

    @SourceDebugExtension
    public static final class a implements View.OnAttachStateChangeListener {
        final /* synthetic */ View a;
        final /* synthetic */ g0 b;
        final /* synthetic */ List c;

        public a(View r1, g0 r2, List r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "view");
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(@NotNull View r4) {
            Intrinsics.checkNotNullParameter(r4, "view");
            this.a.removeOnAttachStateChangeListener(this);
            h0.e(this.b, "HomeMorePage detach", null, 2, null);
            Iterator r5 = this.c.iterator();
        L4:
            if (r5.hasNext() == false) goto L6;
            ((AGameItemData) r5.next()).gameOpenSource = "20";
            goto L4
        }
    }

    public static final class b extends RecyclerView.q {

        @NotNull
        private final Runnable a;
        final /* synthetic */ com.yy.hiyo.gamelist.home.adapter.item.more.b b;

        b(final RecyclerView r1, com.yy.hiyo.gamelist.home.adapter.item.more.b r2) {
            this.b = r2;
            this.a = new f(r1);
        }

        public static /* synthetic */ void d(RecyclerView r0) {
            e(r0);
        }

        private static final void e(RecyclerView r1) {
            Intrinsics.checkNotNullParameter(r1, "$recyclerView");
            com.yy.hiyo.gamelist.statistics.d.a.a(r1);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(@NotNull RecyclerView r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "recyclerView");
            super.onScrollStateChanged(r3, r4);
            if (r4 != 0) goto L6;
            this.b.removeCallbacks(this.a);
            this.b.postDelayed(this.a, 500);
            return;
        }
    }

    public static /* synthetic */ void a(g0 r0, RecommendGameModuleData r1, RecyclerView r2, SmartRefreshLayout r3, com.scwang.smartrefresh.layout.api.i r4) {
        h(r0, r1, r2, r3, r4);
    }

    public static /* synthetic */ void b(com.yy.hiyo.gamelist.home.adapter.item.more.b r0, g0 r1, List r2) {
        j(r0, r1, r2);
    }

    public static /* synthetic */ void c(g0 r0, com.yy.hiyo.gamelist.home.adapter.item.more.b r1, RecommendGameModuleData r2, RecyclerView r3, SmartRefreshLayout r4, com.scwang.smartrefresh.layout.api.i r5) {
        i(r0, r1, r2, r3, r4, r5);
    }

    public static final /* synthetic */ boolean d(Page r0) {
        return f(r0);
    }

    public static final /* synthetic */ Object e(com.yy.hiyo.gamelist.home.adapter.item.more.b r0, RecommendGameModuleData r1, RecyclerView r2, SmartRefreshLayout r3, kotlin.coroutines.c r4) {
        return k(r0, r1, r2, r3, r4);
    }

    private static final boolean f(Page r4) {
        Long r0 = r4.total;
        Intrinsics.checkNotNullExpressionValue(r0, "this.total");
        long r1 = r0.longValue();
        Long r5 = r4.offset;
        Intrinsics.checkNotNullExpressionValue(r5, "<get-hasMore>");
        if (r1 < r5.longValue()) goto L5;
        return true;
    L5:
        return false;
    }

    public static final void g(@NotNull final com.yy.hiyo.gamelist.home.adapter.item.more.b r11, @NotNull final RecommendGameModuleData r12, @NotNull final SmartRefreshLayout r13, @NotNull final RecyclerView r14) {
        Intrinsics.checkNotNullParameter(r11, "<this>");
        Intrinsics.checkNotNullParameter(r12, "module");
        Intrinsics.checkNotNullParameter(r13, "refreshLayout");
        Intrinsics.checkNotNullParameter(r14, "recyclerView");
        final g0 r0 = h0.b();
        r13.T(new c(r0, r12, r14, r13));
        r13.R(new d(r0, r11, r12, r14, r13));
        r13.L(true);
        r13.K(f(r12.getPage()));
        if (r12.itemList.size() >= 20) goto L5;
        kotlinx.coroutines.g.d(r0, null, null, new HomeMorePage_RecommendGameKt$initData$3(r11, r12, r14, r13, null), 3, null);
    L5:
        List<AItemData> r15 = r12.itemList;
        Intrinsics.checkNotNullExpressionValue(r15, "module.itemList");
        ArrayList r16 = new ArrayList();
        Iterator<T> r17 = r15.iterator();
    L7:
        if (r17.hasNext() == false) goto L11;
        Object r1 = r17.next();
        if ((r1 instanceof AGameItemData) == false) goto L7;
        r16.add(r1);
        goto L7
    L11:
        final List r18 = r.U0(r16);
        Iterator r19 = r18.iterator();
    L13:
        if (r19.hasNext() == false) goto L15;
        ((AGameItemData) r19.next()).gameOpenSource = "21";
        goto L13
    L15:
        l(r11, r14);
        r11.post(new e(r11, r0, r18));
    }

    private static final void h(g0 r7, RecommendGameModuleData r8, RecyclerView r9, SmartRefreshLayout r10, com.scwang.smartrefresh.layout.api.i r11) {
        Intrinsics.checkNotNullParameter(r7, "$scope");
        Intrinsics.checkNotNullParameter(r8, "$module");
        Intrinsics.checkNotNullParameter(r9, "$recyclerView");
        Intrinsics.checkNotNullParameter(r10, "$refreshLayout");
        Intrinsics.checkNotNullParameter(r11, "it");
        kotlinx.coroutines.g.d(r7, null, null, new HomeMorePage_RecommendGameKt$initData$1$1(r8, r9, r10, null), 3, null);
    }

    private static final void i(g0 r7, com.yy.hiyo.gamelist.home.adapter.item.more.b r8, RecommendGameModuleData r9, RecyclerView r10, SmartRefreshLayout r11, com.scwang.smartrefresh.layout.api.i r12) {
        Intrinsics.checkNotNullParameter(r7, "$scope");
        Intrinsics.checkNotNullParameter(r8, "$this_initData");
        Intrinsics.checkNotNullParameter(r9, "$module");
        Intrinsics.checkNotNullParameter(r10, "$recyclerView");
        Intrinsics.checkNotNullParameter(r11, "$refreshLayout");
        Intrinsics.checkNotNullParameter(r12, "it");
        kotlinx.coroutines.g.d(r7, null, null, new HomeMorePage_RecommendGameKt$initData$2$1(r8, r9, r10, r11, null), 3, null);
    }

    private static final void j(com.yy.hiyo.gamelist.home.adapter.item.more.b r2, g0 r3, List r4) {
        Intrinsics.checkNotNullParameter(r2, "$this_initData");
        Intrinsics.checkNotNullParameter(r3, "$scope");
        Intrinsics.checkNotNullParameter(r4, "$copy");
        if (ViewCompat.a0(r2) == true) goto L8;
        h0.e(r3, "HomeMorePage detach", null, 2, null);
        Iterator r5 = r4.iterator();
    L6:
        if (r5.hasNext() == false) goto L11;
        ((AGameItemData) r5.next()).gameOpenSource = "20";
        goto L6
    L11:
        return;
    L8:
        r2.addOnAttachStateChangeListener(new a(r2, r3, r4));
    }

    private static final Object k(com.yy.hiyo.gamelist.home.adapter.item.more.b r3, RecommendGameModuleData r4, RecyclerView r5, SmartRefreshLayout r6, kotlin.coroutines.c<? super Unit> r7) {
        if ((r7 instanceof HomeMorePage_RecommendGameKt$loadMore$1) == false) goto L7;
        HomeMorePage_RecommendGameKt$loadMore$1 r8 = (HomeMorePage_RecommendGameKt$loadMore$1) r7;
        int r0 = r8.label;
        if ((r0 & Integer.MIN_VALUE) == 0) goto L7;
        r8.label = r0 - Integer.MIN_VALUE;
    L8:
        Object r9 = r8.result;
        Object r1 = kotlin.coroutines.intrinsics.a.d();
        int r2 = r8.label;
        if (r2 == 0) goto L14;
        if (r2 != 1) goto L13;
        r6 = (SmartRefreshLayout) r8.L$2;
        r5 = (RecyclerView) r8.L$1;
        r4 = (RecommendGameModuleData) r8.L$0;
        n.b(r9);
    L17:
        Page r10 = (Page) ((Pair) r9).component1();
        List<AItemData> r11 = r4.itemList;
        Intrinsics.checkNotNullExpressionValue(r11, "module.itemList");
        Iterator<T> r12 = r11.iterator();
    L19:
        if (r12.hasNext() == false) goto L21;
        ((AItemData) r12.next()).gameOpenSource = "21";
        goto L19
    L21:
        RecyclerView.Adapter r13 = r5.getAdapter();
        Intrinsics.f(r13, "null cannot be cast to non-null type com.yy.hiyo.gamelist.home.adapter.HomeListAdapter");
        ((com.yy.hiyo.gamelist.home.adapter.b) r13).setData(r4.itemList);
        r6.K(f(r10));
        r6.r();
        return Unit.a;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        n.b(r9);
        Page r14 = r4.getPage();
        r8.L$0 = r4;
        r8.L$1 = r5;
        r8.L$2 = r6;
        r8.label = 1;
        r9 = RecommendGameModuleDataKt.a(r4, r14, r8);
        if (r9 != r1) goto L17;
        return r1;
    L7:
        r8 = new HomeMorePage_RecommendGameKt$loadMore$1(r7);
        goto L8
    }

    private static final void l(com.yy.hiyo.gamelist.home.adapter.item.more.b r1, RecyclerView r2) {
        r2.addOnScrollListener(new b(r2, r1));
    }
}
