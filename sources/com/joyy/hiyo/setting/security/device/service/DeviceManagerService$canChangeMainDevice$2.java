package com.joyy.hiyo.setting.security.device.service;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
final class DeviceManagerService$canChangeMainDevice$2 extends Lambda implements kotlin.jvm.functions.n<n, Long, String, Unit> {
    final /* synthetic */ Function1<Integer, Unit> $onError;
    final /* synthetic */ Function2<Boolean, Long, Unit> $onSuccess;

    /* JADX WARN: Multi-variable type inference failed */
    DeviceManagerService$canChangeMainDevice$2(Function2<? super Boolean, ? super Long, Unit> r1, Function1<? super Integer, Unit> r2) {
        this.$onSuccess = r1;
        this.$onError = r2;
        super(3);
    }

    @Override // kotlin.jvm.functions.n
    public /* bridge */ /* synthetic */ Unit invoke(n r3, Long r4, String r5) {
        invoke(r3, r4.longValue(), r5);
        return Unit.a;
    }

    public final void invoke(@Nullable n r3, long r4, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.MSG);
        com.yy.base.logger.m.d("AccountSecurity.DeviceManagerService", "canChangeMainDevice fail " + r3 + ", " + r4 + ", " + r6, new Object[0]);
        if (r4 != 77777) goto L6;
        if (r3 == null) goto L6;
        this.$onSuccess.invoke(Boolean.FALSE, Long.valueOf(r3.d()));
        return;
    L6:
        this.$onError.invoke(Integer.valueOf((int) r4));
    }
}
