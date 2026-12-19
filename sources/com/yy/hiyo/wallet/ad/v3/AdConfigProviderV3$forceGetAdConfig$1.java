package com.yy.hiyo.wallet.ad.v3;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@DebugMetadata(c = "com.yy.hiyo.wallet.ad.v3.AdConfigProviderV3", f = "AdConfigProviderV3.kt", l = {106}, m = "forceGetAdConfig")
final class AdConfigProviderV3$forceGetAdConfig$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AdConfigProviderV3 this$0;

    AdConfigProviderV3$forceGetAdConfig$1(AdConfigProviderV3 r1, kotlin.coroutines.c<? super AdConfigProviderV3$forceGetAdConfig$1> r2) {
        this.this$0 = r1;
        super(r2);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r2) {
        this.result = r2;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.l(0, this);
    }
}
