package com.yy.hiyo.gamelist.home.adapter.item.more;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@DebugMetadata(c = "com.yy.hiyo.gamelist.home.adapter.item.more.HomeMorePage_RecommendGameKt", f = "HomeMorePage.RecommendGame.kt", l = {83}, m = "loadMore")
final class HomeMorePage_RecommendGameKt$loadMore$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;

    HomeMorePage_RecommendGameKt$loadMore$1(kotlin.coroutines.c<? super HomeMorePage_RecommendGameKt$loadMore$1> r1) {
        super(r1);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r2) {
        this.result = r2;
        this.label |= Integer.MIN_VALUE;
        return HomeMorePage_RecommendGameKt.e(null, null, null, null, this);
    }
}
