package com.joyy.hiyo.setting.security.device.service;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
final class DeviceManagerService$approveLogin$1 extends Lambda implements Function1<a, Unit> {
    final /* synthetic */ Function1<Boolean, Unit> $callback;
    final /* synthetic */ com.yy.hiyo.login.security.setting.b $type;
    final /* synthetic */ DeviceManagerService this$0;

    /* JADX WARN: Multi-variable type inference failed */
    DeviceManagerService$approveLogin$1(com.yy.hiyo.login.security.setting.b r1, DeviceManagerService r2, Function1<? super Boolean, Unit> r3) {
        this.$type = r1;
        this.this$0 = r2;
        this.$callback = r3;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(a r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull a r3) {
        Intrinsics.checkNotNullParameter(r3, "it");
        if (Intrinsics.c(this.$type, com.yy.hiyo.login.security.setting.b.a.b) == true) goto L5;
        com.yy.base.logger.m.l("AccountSecurity.DeviceManagerService", "approveLogin success logout", new Object[0]);
        DeviceManagerService.c(this.this$0);
    L5:
        this.$callback.invoke(Boolean.TRUE);
    }
}
