package com.yy.appbase.screen;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.yy.base.logger.m;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class ScreenBroadcastReceiver extends BroadcastReceiver {

    @Nullable
    private final c a;

    @Nullable
    private String b;

    public ScreenBroadcastReceiver(@Nullable c r1) {
        this.a = r1;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(@NotNull Context r4, @NotNull Intent r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        String r6 = r5.getAction();
        this.b = r6;
        if (this.a != null) goto L6;
        return;
    L6:
        if (Intrinsics.c("android.intent.action.SCREEN_ON", r6) == false) goto L9;
        m.l("ScreenBroadcastService", "开屏", new Object[0]);
        this.a.c(r4);
        return;
    L9:
        if (Intrinsics.c("android.intent.action.SCREEN_OFF", this.b) == false) goto L12;
        m.l("ScreenBroadcastService", "锁屏", new Object[0]);
        this.a.a(r4);
        return;
    L12:
        if (Intrinsics.c("android.intent.action.USER_PRESENT", this.b) == false) goto L17;
        m.l("ScreenBroadcastService", "解锁", new Object[0]);
        this.a.b(r4);
        return;
    }
}
