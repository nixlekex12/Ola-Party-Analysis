package com.joyy.hiyo.setting.security.device.service;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
final class DeviceManagerService$canChangeMainDevice$1 extends Lambda implements Function1<n, Unit> {
    final /* synthetic */ Function2<Boolean, Long, Unit> $onSuccess;

    /* JADX WARN: Multi-variable type inference failed */
    DeviceManagerService$canChangeMainDevice$1(Function2<? super Boolean, ? super Long, Unit> r1) {
        this.$onSuccess = r1;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(n r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull n r4) {
        Intrinsics.checkNotNullParameter(r4, "it");
        com.yy.base.logger.m.l("AccountSecurity.DeviceManagerService", "canChangeMainDevice res " + r4, new Object[0]);
        this.$onSuccess.invoke(Boolean.TRUE, 0L);
    }
}
