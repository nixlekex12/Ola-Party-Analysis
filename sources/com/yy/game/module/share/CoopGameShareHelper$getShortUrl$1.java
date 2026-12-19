package com.yy.game.module.share;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@DebugMetadata(c = "com.yy.game.module.share.CoopGameShareHelper", f = "CoopGameShareHelper.kt", l = {79}, m = "getShortUrl")
final class CoopGameShareHelper$getShortUrl$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CoopGameShareHelper this$0;

    CoopGameShareHelper$getShortUrl$1(CoopGameShareHelper r1, kotlin.coroutines.c<? super CoopGameShareHelper$getShortUrl$1> r2) {
        this.this$0 = r1;
        super(r2);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r2) {
        this.result = r2;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.d(null, null, null, this);
    }
}
