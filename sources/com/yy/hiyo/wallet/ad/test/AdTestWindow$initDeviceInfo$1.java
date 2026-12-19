package com.yy.hiyo.wallet.ad.test;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@DebugMetadata(c = "com.yy.hiyo.wallet.ad.test.AdTestWindow", f = "AdTestWindow.kt", l = {100}, m = "initDeviceInfo")
final class AdTestWindow$initDeviceInfo$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AdTestWindow this$0;

    AdTestWindow$initDeviceInfo$1(AdTestWindow r1, kotlin.coroutines.c<? super AdTestWindow$initDeviceInfo$1> r2) {
        this.this$0 = r1;
        super(r2);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r2) {
        this.result = r2;
        this.label |= Integer.MIN_VALUE;
        return AdTestWindow.Ic(this.this$0, this);
    }
}
