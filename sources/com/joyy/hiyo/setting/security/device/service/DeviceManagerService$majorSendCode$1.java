package com.joyy.hiyo.setting.security.device.service;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
final class DeviceManagerService$majorSendCode$1 extends Lambda implements Function1<n, Unit> {
    final /* synthetic */ Function0<Unit> $onSuccess;

    DeviceManagerService$majorSendCode$1(Function0<Unit> r1) {
        this.$onSuccess = r1;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(n r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull n r2) {
        Intrinsics.checkNotNullParameter(r2, "it");
        this.$onSuccess.invoke();
    }
}
