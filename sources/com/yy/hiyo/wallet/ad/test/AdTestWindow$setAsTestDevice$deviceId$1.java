package com.yy.hiyo.wallet.ad.test;

import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.n;
import kotlinx.coroutines.g0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@DebugMetadata(c = "com.yy.hiyo.wallet.ad.test.AdTestWindow$setAsTestDevice$deviceId$1", f = "AdTestWindow.kt", l = {}, m = "invokeSuspend")
final class AdTestWindow$setAsTestDevice$deviceId$1 extends SuspendLambda implements Function2<g0, kotlin.coroutines.c<? super String>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AdTestWindow this$0;

    AdTestWindow$setAsTestDevice$deviceId$1(AdTestWindow r1, kotlin.coroutines.c<? super AdTestWindow$setAsTestDevice$deviceId$1> r2) {
        this.this$0 = r1;
        super(2, r2);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r3, @NotNull kotlin.coroutines.c<?> r4) {
        AdTestWindow$setAsTestDevice$deviceId$1 r0 = new AdTestWindow$setAsTestDevice$deviceId$1(this.this$0, r4);
        r0.L$0 = r3;
        return r0;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(g0 r1, kotlin.coroutines.c<? super String> r2) {
        return invoke2(r1, r2);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull g0 r1, @Nullable kotlin.coroutines.c<? super String> r2) {
        return ((AdTestWindow$setAsTestDevice$deviceId$1) create(r1, r2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r2) {
        kotlin.coroutines.intrinsics.a.d();
        if (this.label != 0) goto L14;
        n.b(r2);
        g0 r3 = (g0) this.L$0;
        AdTestWindow r4 = this.this$0;
        Result.a r0 = Result.Companion;     // Catch: Throwable -> L7
        Object r5 = Result.m826constructorimpl(AdvertisingIdClient.getAdvertisingIdInfo(r4.getContext()).getId());     // Catch: Throwable -> L7
    L10:
        if (Result.m832isFailureimpl(r5) == false) goto L17;
        return null;
    L17:
        return r5;
    L7:
        th = move-exception;
        Result.a r1 = Result.Companion;
        r5 = Result.m826constructorimpl(n.a(th));
        goto L10
    L14:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
