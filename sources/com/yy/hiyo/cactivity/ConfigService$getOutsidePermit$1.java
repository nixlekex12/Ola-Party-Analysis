package com.yy.hiyo.cactivity;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import net.ihago.channel.srv.callact.GetPermitRes;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
final class ConfigService$getOutsidePermit$1 extends Lambda implements Function1<GetPermitRes, Unit> {
    final /* synthetic */ com.yy.appbase.callback.b<GetPermitRes> $callback;
    final /* synthetic */ ConfigService this$0;

    ConfigService$getOutsidePermit$1(ConfigService r1, com.yy.appbase.callback.b<GetPermitRes> r2) {
        this.this$0 = r1;
        this.$callback = r2;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(GetPermitRes r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull GetPermitRes r3) {
        Intrinsics.checkNotNullParameter(r3, "permitRes");
        ConfigService.j(this.this$0, r3);
        com.yy.appbase.callback.b<GetPermitRes> r0 = this.$callback;
        if (r0 == null) goto L6;
        r0.O1(r3, new Object[0]);
        return;
    }
}
