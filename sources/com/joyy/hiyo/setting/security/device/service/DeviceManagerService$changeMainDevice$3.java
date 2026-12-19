package com.joyy.hiyo.setting.security.device.service;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
final class DeviceManagerService$changeMainDevice$3 extends Lambda implements kotlin.jvm.functions.n<m, Long, String, Unit> {
    final /* synthetic */ Function1<Integer, Unit> $onError;

    /* JADX WARN: Multi-variable type inference failed */
    DeviceManagerService$changeMainDevice$3(Function1<? super Integer, Unit> r1) {
        this.$onError = r1;
        super(3);
    }

    @Override // kotlin.jvm.functions.n
    public /* bridge */ /* synthetic */ Unit invoke(m r3, Long r4, String r5) {
        invoke(r3, r4.longValue(), r5);
        return Unit.a;
    }

    public final void invoke(@Nullable m r1, long r2, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
        this.$onError.invoke(Integer.valueOf((int) r2));
    }
}
