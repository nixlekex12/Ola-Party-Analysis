package com.yy.hiyo.gamelist.home.adapter.module.recommend;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@DebugMetadata(c = "com.yy.hiyo.gamelist.home.adapter.module.recommend.RecommendGameModuleDataKt", f = "RecommendGameModuleData.kt", l = {109}, m = "loadMoreModule")
final class RecommendGameModuleDataKt$loadMoreModule$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    RecommendGameModuleDataKt$loadMoreModule$1(kotlin.coroutines.c<? super RecommendGameModuleDataKt$loadMoreModule$1> r1) {
        super(r1);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r2) {
        this.result = r2;
        this.label |= Integer.MIN_VALUE;
        return RecommendGameModuleDataKt.a(null, null, this);
    }
}
