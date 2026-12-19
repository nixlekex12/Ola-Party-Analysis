package com.yy.hiyo.gamelist.home.adapter.item.more;

import androidx.recyclerview.widget.RecyclerView;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.hiyo.gamelist.home.adapter.module.recommend.RecommendGameModuleData;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.n;
import kotlinx.coroutines.g0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@DebugMetadata(c = "com.yy.hiyo.gamelist.home.adapter.item.more.HomeMorePage_RecommendGameKt$initData$2$1", f = "HomeMorePage.RecommendGame.kt", l = {43}, m = "invokeSuspend")
final class HomeMorePage_RecommendGameKt$initData$2$1 extends SuspendLambda implements Function2<g0, kotlin.coroutines.c<? super Unit>, Object> {
    final /* synthetic */ RecommendGameModuleData $module;
    final /* synthetic */ RecyclerView $recyclerView;
    final /* synthetic */ SmartRefreshLayout $refreshLayout;
    final /* synthetic */ b $this_initData;
    int label;

    HomeMorePage_RecommendGameKt$initData$2$1(b r1, RecommendGameModuleData r2, RecyclerView r3, SmartRefreshLayout r4, kotlin.coroutines.c<? super HomeMorePage_RecommendGameKt$initData$2$1> r5) {
        this.$this_initData = r1;
        this.$module = r2;
        this.$recyclerView = r3;
        this.$refreshLayout = r4;
        super(2, r5);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r7, @NotNull kotlin.coroutines.c<?> r8) {
        return new HomeMorePage_RecommendGameKt$initData$2$1(this.$this_initData, this.$module, this.$recyclerView, this.$refreshLayout, r8);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(g0 r1, kotlin.coroutines.c<? super Unit> r2) {
        return invoke2(r1, r2);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull g0 r1, @Nullable kotlin.coroutines.c<? super Unit> r2) {
        return ((HomeMorePage_RecommendGameKt$initData$2$1) create(r1, r2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r6) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        if (r1 == 0) goto L8;
        if (r1 != 1) goto L7;
        n.b(r6);
    L12:
        return Unit.a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        n.b(r6);
        b r7 = this.$this_initData;
        RecommendGameModuleData r2 = this.$module;
        RecyclerView r3 = this.$recyclerView;
        SmartRefreshLayout r4 = this.$refreshLayout;
        this.label = 1;
        if (HomeMorePage_RecommendGameKt.e(r7, r2, r3, r4, this) != r0) goto L12;
        return r0;
    }
}
