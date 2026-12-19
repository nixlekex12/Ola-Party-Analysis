package com.joyy.hiyo.setting.security.device.service;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
final class DeviceManagerService$approveLogin$2 extends Lambda implements kotlin.jvm.functions.n<a, Long, String, Unit> {
    final /* synthetic */ Function1<Boolean, Unit> $callback;

    /* JADX WARN: Multi-variable type inference failed */
    DeviceManagerService$approveLogin$2(Function1<? super Boolean, Unit> r1) {
        this.$callback = r1;
        super(3);
    }

    @Override // kotlin.jvm.functions.n
    public /* bridge */ /* synthetic */ Unit invoke(a r3, Long r4, String r5) {
        invoke(r3, r4.longValue(), r5);
        return Unit.a;
    }

    public final void invoke(@Nullable a r3, long r4, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.MSG);
        com.yy.base.logger.m.l("AccountSecurity.DeviceManagerService", "approveLogin fail, " + r3 + ", " + r4 + ", " + r6, new Object[0]);
        this.$callback.invoke(Boolean.FALSE);
    }
}
