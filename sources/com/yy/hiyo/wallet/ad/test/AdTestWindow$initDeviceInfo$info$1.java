package com.yy.hiyo.wallet.ad.test;

import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.yy.base.logger.m;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.n;
import kotlinx.coroutines.g0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@DebugMetadata(c = "com.yy.hiyo.wallet.ad.test.AdTestWindow$initDeviceInfo$info$1", f = "AdTestWindow.kt", l = {}, m = "invokeSuspend")
final class AdTestWindow$initDeviceInfo$info$1 extends SuspendLambda implements Function2<g0, kotlin.coroutines.c<? super AdvertisingIdClient.Info>, Object> {
    int label;
    final /* synthetic */ AdTestWindow this$0;

    AdTestWindow$initDeviceInfo$info$1(AdTestWindow r1, kotlin.coroutines.c<? super AdTestWindow$initDeviceInfo$info$1> r2) {
        this.this$0 = r1;
        super(2, r2);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r2, @NotNull kotlin.coroutines.c<?> r3) {
        return new AdTestWindow$initDeviceInfo$info$1(this.this$0, r3);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(g0 r1, kotlin.coroutines.c<? super AdvertisingIdClient.Info> r2) {
        return invoke2(r1, r2);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull g0 r1, @Nullable kotlin.coroutines.c<? super AdvertisingIdClient.Info> r2) {
        return ((AdTestWindow$initDeviceInfo$info$1) create(r1, r2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r3) {
        kotlin.coroutines.intrinsics.a.d();
        if (this.label != 0) goto L11;
        n.b(r3);
        return AdvertisingIdClient.getAdvertisingIdInfo(this.this$0.getContext());
    L7:
        e = move-exception;
        m.d("AdTestWindow", "getAdvertisingIdInfo failed: " + e, new Object[0]);
        return null;
    L11:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
