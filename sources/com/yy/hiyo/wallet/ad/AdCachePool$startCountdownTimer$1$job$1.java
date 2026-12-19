package com.yy.hiyo.wallet.ad;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.g0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@DebugMetadata(c = "com.yy.hiyo.wallet.ad.AdCachePool$startCountdownTimer$1$job$1", f = "AdCachePool.kt", l = {130}, m = "invokeSuspend")
final class AdCachePool$startCountdownTimer$1$job$1 extends SuspendLambda implements Function2<g0, kotlin.coroutines.c<? super Unit>, Object> {
    final /* synthetic */ int $adPlatformId;
    final /* synthetic */ AdCachePool $this_run;
    int label;

    AdCachePool$startCountdownTimer$1$job$1(AdCachePool r1, int r2, kotlin.coroutines.c<? super AdCachePool$startCountdownTimer$1$job$1> r3) {
        this.$this_run = r1;
        this.$adPlatformId = r2;
        super(2, r3);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r3, @NotNull kotlin.coroutines.c<?> r4) {
        return new AdCachePool$startCountdownTimer$1$job$1(this.$this_run, this.$adPlatformId, r4);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(g0 r1, kotlin.coroutines.c<? super Unit> r2) {
        return invoke2(r1, r2);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull g0 r1, @Nullable kotlin.coroutines.c<? super Unit> r2) {
        return ((AdCachePool$startCountdownTimer$1$job$1) create(r1, r2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r7) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        if (r1 == 0) goto L8;
        if (r1 != 1) goto L7;
        kotlin.n.b(r7);
    L11:
        AdCachePool.a(this.$this_run, this.$adPlatformId);
        return Unit.a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        kotlin.n.b(r7);
        long r3 = AdCachePool.b(this.$this_run, this.$adPlatformId);
        com.yy.base.logger.m.l("FTAdv.AdCachePool", "start delay job " + r3 + " platformId:" + this.$adPlatformId, new Object[0]);
        this.label = 1;
        if (DelayKt.b(r3, this) != r0) goto L11;
        return r0;
    }
}
