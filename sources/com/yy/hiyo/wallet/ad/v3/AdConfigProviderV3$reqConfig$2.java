package com.yy.hiyo.wallet.ad.v3;

import com.applovin.mediation.MaxErrorCodes;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@DebugMetadata(c = "com.yy.hiyo.wallet.ad.v3.AdConfigProviderV3", f = "AdConfigProviderV3.kt", l = {MaxErrorCodes.NO_FILL, 213, 214}, m = "reqConfig")
final class AdConfigProviderV3$reqConfig$2 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AdConfigProviderV3 this$0;

    AdConfigProviderV3$reqConfig$2(AdConfigProviderV3 r1, kotlin.coroutines.c<? super AdConfigProviderV3$reqConfig$2> r2) {
        this.this$0 = r1;
        super(r2);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r3) {
        this.result = r3;
        this.label |= Integer.MIN_VALUE;
        return AdConfigProviderV3.h(this.this$0, null, 0, null, this);
    }
}
