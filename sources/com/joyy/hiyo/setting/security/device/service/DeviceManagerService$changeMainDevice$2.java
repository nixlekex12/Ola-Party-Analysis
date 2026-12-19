package com.joyy.hiyo.setting.security.device.service;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
final class DeviceManagerService$changeMainDevice$2 extends Lambda implements Function1<m, Unit> {
    final /* synthetic */ Function0<Unit> $onSuccess;
    final /* synthetic */ DeviceManagerService this$0;

    DeviceManagerService$changeMainDevice$2(DeviceManagerService r1, Function0<Unit> r2) {
        this.this$0 = r1;
        this.$onSuccess = r2;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(m r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "it");
        DeviceManagerService.d(this.this$0);
        this.$onSuccess.invoke();
    }
}
