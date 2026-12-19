package com.yy.hiyo.wallet.ai;

import com.yy.base.logger.m;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import net.ihago.money.api.aipack.GetConfigRes;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
final class AiCimService$reqAiPackConfig$1 extends Lambda implements Function1<GetConfigRes, Unit> {
    final /* synthetic */ com.yy.appbase.callback.b<GetConfigRes> $callback;
    final /* synthetic */ AiCimService this$0;

    AiCimService$reqAiPackConfig$1(AiCimService r1, com.yy.appbase.callback.b<GetConfigRes> r2) {
        this.this$0 = r1;
        this.$callback = r2;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(GetConfigRes r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull GetConfigRes r5) {
        Intrinsics.checkNotNullParameter(r5, "it");
        m.l("AiCimService", "reqAiPackConfig doOnSuccess pack size: " + r5.pack.size(), new Object[0]);
        AiCimService.i(this.this$0, r5);
        com.yy.appbase.callback.b<GetConfigRes> r0 = this.$callback;
        if (r0 == null) goto L6;
        r0.O1(r5, new Object[0]);
        return;
    }
}
