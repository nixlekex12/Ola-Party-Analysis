package com.yy.hiyo.login.phone;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.BadParcelableException;
import android.os.Build;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class OtpErrorReceiver extends BroadcastReceiver {
    public OtpErrorReceiver() {
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(@NotNull Context r5, @NotNull Intent r6) {
        Intrinsics.checkNotNullParameter(r5, "context");
        Intrinsics.checkNotNullParameter(r6, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        m.l("PhoneLoginController.WhatsApp", "OtpErrorReceiver onReceive, intent: " + r6, new Object[0]);
    L16:
        e = move-exception;
        m.c("PhoneLoginController.WhatsApp", "OtpErrorReceiver onReceive error", e, new Object[0]);
        return;
    L5:
        if (Build.VERSION.SDK_INT < 33) goto L8;
        Object r7 = r6.getParcelableExtra("_ci_", PendingIntent.class);     // Catch: BadParcelableException -> L16
    L7:
        PendingIntent r8 = (PendingIntent) r7;     // Catch: BadParcelableException -> L16
        if (r8 == null) goto L21;
        String r9 = r8.getCreatorPackage();     // Catch: BadParcelableException -> L16
        if (kotlin.text.h.z(r9, "com.whatsapp", true) == false) goto L13;
    L14:
        String r10 = r6.getStringExtra("error");     // Catch: BadParcelableException -> L16
        String r11 = r6.getStringExtra("error_message");     // Catch: BadParcelableException -> L16
        m.l("PhoneLoginController.WhatsApp", "OtpErrorReceiver onReceive, otpErrorKey: " + r10 + ", otpErrorMessage: " + r11, new Object[0]);     // Catch: BadParcelableException -> L16
        ToastUtils.r(r11);     // Catch: BadParcelableException -> L16
        return;
    L13:
        if (kotlin.text.h.z(r9, "com.whatsapp.w4b", true) == true) goto L14;
        return;
    L21:
        return;
    L8:
        r7 = r6.getParcelableExtra("_ci_");     // Catch: BadParcelableException -> L16
        goto L7
    }
}
