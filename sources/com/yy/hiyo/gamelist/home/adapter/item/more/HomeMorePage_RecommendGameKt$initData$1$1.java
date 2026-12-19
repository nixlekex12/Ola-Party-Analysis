package com.yy.hiyo.gamelist.home.adapter.item.more;

import androidx.recyclerview.widget.RecyclerView;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.module.recommend.RecommendGameModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.recommend.RecommendGameModuleDataKt;
import common.Page;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.n;
import kotlinx.coroutines.g0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@DebugMetadata(c = "com.yy.hiyo.gamelist.home.adapter.item.more.HomeMorePage_RecommendGameKt$initData$1$1", f = "HomeMorePage.RecommendGame.kt", l = {33}, m = "invokeSuspend")
@SourceDebugExtension
final class HomeMorePage_RecommendGameKt$initData$1$1 extends SuspendLambda implements Function2<g0, kotlin.coroutines.c<? super Unit>, Object> {
    final /* synthetic */ RecommendGameModuleData $module;
    final /* synthetic */ RecyclerView $recyclerView;
    final /* synthetic */ SmartRefreshLayout $refreshLayout;
    int label;

    HomeMorePage_RecommendGameKt$initData$1$1(RecommendGameModuleData r1, RecyclerView r2, SmartRefreshLayout r3, kotlin.coroutines.c<? super HomeMorePage_RecommendGameKt$initData$1$1> r4) {
        this.$module = r1;
        this.$recyclerView = r2;
        this.$refreshLayout = r3;
        super(2, r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r4, @NotNull kotlin.coroutines.c<?> r5) {
        return new HomeMorePage_RecommendGameKt$initData$1$1(this.$module, this.$recyclerView, this.$refreshLayout, r5);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(g0 r1, kotlin.coroutines.c<? super Unit> r2) {
        return invoke2(r1, r2);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull g0 r1, @Nullable kotlin.coroutines.c<? super Unit> r2) {
        return ((HomeMorePage_RecommendGameKt$initData$1$1) create(r1, r2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r4) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        if (r1 == 0) goto L8;
        if (r1 != 1) goto L7;
        n.b(r4);
    L11:
        Page r5 = (Page) ((Pair) r4).component1();
        List<AItemData> r2 = this.$module.itemList;
        Intrinsics.checkNotNullExpressionValue(r2, "module.itemList");
        Iterator<T> r3 = r2.iterator();
    L13:
        if (r3.hasNext() == false) goto L15;
        ((AItemData) r3.next()).gameOpenSource = "21";
        goto L13
    L15:
        RecyclerView.Adapter r6 = this.$recyclerView.getAdapter();
        Intrinsics.f(r6, "null cannot be cast to non-null type com.yy.hiyo.gamelist.home.adapter.HomeListAdapter");
        ((com.yy.hiyo.gamelist.home.adapter.b) r6).B(this.$module.itemList);
        this.$refreshLayout.K(HomeMorePage_RecommendGameKt.d(r5));
        this.$refreshLayout.w();
        return Unit.a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        n.b(r4);
        RecommendGameModuleData r7 = this.$module;
        this.label = 1;
        r4 = RecommendGameModuleDataKt.b(r7, this);
        if (r4 != r0) goto L11;
        return r0;
    }
}
