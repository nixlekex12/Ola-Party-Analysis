package com.yy.hiyo.wallet.ad.v3;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.n;
import kotlinx.coroutines.g0;
import net.matrix.advert.api.mgr.LocationConfVer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@DebugMetadata(c = "com.yy.hiyo.wallet.ad.v3.AdConfigProviderV3$startVipExpiredCountdown$1$2", f = "AdConfigProviderV3.kt", l = {288}, m = "invokeSuspend")
final class AdConfigProviderV3$startVipExpiredCountdown$1$2 extends SuspendLambda implements Function2<g0, kotlin.coroutines.c<? super Unit>, Object> {
    final /* synthetic */ ArrayList<LocationConfVer> $needReRequestAdList;
    int label;
    final /* synthetic */ AdConfigProviderV3 this$0;

    AdConfigProviderV3$startVipExpiredCountdown$1$2(AdConfigProviderV3 r1, ArrayList<LocationConfVer> r2, kotlin.coroutines.c<? super AdConfigProviderV3$startVipExpiredCountdown$1$2> r3) {
        this.this$0 = r1;
        this.$needReRequestAdList = r2;
        super(2, r3);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r3, @NotNull kotlin.coroutines.c<?> r4) {
        return new AdConfigProviderV3$startVipExpiredCountdown$1$2(this.this$0, this.$needReRequestAdList, r4);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(g0 r1, kotlin.coroutines.c<? super Unit> r2) {
        return invoke2(r1, r2);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull g0 r1, @Nullable kotlin.coroutines.c<? super Unit> r2) {
        return ((AdConfigProviderV3$startVipExpiredCountdown$1$2) create(r1, r2)).invokeSuspend(Unit.a);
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
        AdConfigProviderV3 r7 = this.this$0;
        ArrayList<LocationConfVer> r2 = this.$needReRequestAdList;
        this.label = 1;
        if (AdConfigProviderV3.h(r7, r2, 0, null, this) != r0) goto L12;
        return r0;
    }
}
