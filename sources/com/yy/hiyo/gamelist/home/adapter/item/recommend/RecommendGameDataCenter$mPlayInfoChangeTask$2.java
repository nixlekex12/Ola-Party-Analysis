package com.yy.hiyo.gamelist.home.adapter.item.recommend;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
final class RecommendGameDataCenter$mPlayInfoChangeTask$2 extends Lambda implements Function0<Runnable> {
    final /* synthetic */ RecommendGameDataCenter this$0;

    RecommendGameDataCenter$mPlayInfoChangeTask$2(RecommendGameDataCenter r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(RecommendGameDataCenter r0) {
        invoke$lambda$0(r0);
    }

    private static final void invoke$lambda$0(RecommendGameDataCenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        RecommendGameDataCenter.x(r1, 1);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Runnable invoke() {
        return invoke2();
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Runnable invoke2() {
        final RecommendGameDataCenter r0 = this.this$0;
        return new l(r0);
    }
}
