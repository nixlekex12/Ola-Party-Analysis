package com.yy.game.module.share;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@DebugMetadata(c = "com.yy.game.module.share.CoopGameShareDataProvider", f = "CoopGameShareDataProvider.kt", l = {46}, m = "getGameConfig")
final class CoopGameShareDataProvider$getGameConfig$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CoopGameShareDataProvider this$0;

    CoopGameShareDataProvider$getGameConfig$1(CoopGameShareDataProvider r1, kotlin.coroutines.c<? super CoopGameShareDataProvider$getGameConfig$1> r2) {
        this.this$0 = r1;
        super(r2);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r2) {
        this.result = r2;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.d(null, this);
    }
}
