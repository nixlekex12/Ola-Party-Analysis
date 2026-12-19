package com.yy.hiyo.gamelist.home.adapter.module.recommend;

import com.google.android.gms.location.LocationRequest;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@DebugMetadata(c = "com.yy.hiyo.gamelist.home.adapter.module.recommend.RecommendGameService", f = "RecommendGameService.kt", l = {99, 100, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY}, m = "requestGames")
final class RecommendGameService$requestGames$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RecommendGameService this$0;

    RecommendGameService$requestGames$1(RecommendGameService r1, kotlin.coroutines.c<? super RecommendGameService$requestGames$1> r2) {
        this.this$0 = r1;
        super(r2);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r2) {
        this.result = r2;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.MF(null, this);
    }
}
