package com.joyy.hiyo.setting.security.device.service;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class DeviceManagerServiceKt {

    @NotNull
    private static final kotlin.j a = null;

    static {
        a = kotlin.k.b(DeviceManagerServiceKt$myDeviceHdid$2.INSTANCE);
    }

    @NotNull
    public static final String a() {
        Object r0 = a.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-myDeviceHdid>(...)");
        return (String) r0;
    }
}
