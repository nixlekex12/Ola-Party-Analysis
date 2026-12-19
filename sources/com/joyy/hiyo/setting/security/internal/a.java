package com.joyy.hiyo.setting.security.internal;

import com.joyy.hiyo.setting.security.device.service.DeviceManagerServiceKt;
import com.joyy.hiyo.setting.security.password.b;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.x0;
import com.yy.hiyo.login.security.setting.AccountDevice;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class a {
    public static final void a(int r1, @NotNull Function0<Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "next");
        ((b) ServiceManagerProxy.getService(b.class)).Ex(r1, r2);
    }

    @NotNull
    public static final String b(@NotNull AccountDevice r3) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        if (r3.getDevType().length() <= 0) goto L5;
        boolean r0 = true;
    L7:
        if (r0 == false) goto L13;
        if (Intrinsics.c(r3.getDevId(), DeviceManagerServiceKt.a()) == false) goto L19;
        return r3.getDevType() + '(' + x0.k(R.string.setting_device_this) + ')';
    L19:
        return r3.getDevType();
    L13:
        if (Intrinsics.c(r3.getDevId(), DeviceManagerServiceKt.a()) == false) goto L15;
        String r4 = x0.k(R.string.setting_device_this);
    L16:
        Intrinsics.checkNotNullExpressionValue(r4, "{\n            if (devId …)\n            }\n        }");
        return r4;
    L15:
        r4 = x0.k(R.string.unknown);
        goto L16
    L5:
        r0 = false;
        goto L7
    }
}
