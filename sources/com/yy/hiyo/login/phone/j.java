package com.yy.hiyo.login.phone;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class j {

    @SourceDebugExtension
    public static final class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            m.l("PhoneLoginController.WhatsApp", "sendHandshakeToWhatsApp, isWhatsAppInstalled: " + j.c(), new Object[0]);
            j.a("com.whatsapp");
            j.a("com.whatsapp.w4b");
        }
    }

    public static final /* synthetic */ void a(String r0) {
        f(r0);
    }

    private static final String b(Intent r4) {
        if (Build.VERSION.SDK_INT < 33) goto L5;
        Object r0 = r4.getParcelableExtra("_ci_", PendingIntent.class);
    L6:
        PendingIntent r1 = (PendingIntent) r0;
        if (r1 == null) goto L9;
        String r2 = r1.getCreatorPackage();
    L11:
        if (r2 != null) goto L14;
        r2 = "";
    L14:
        if (Intrinsics.c("com.whatsapp", r2) == false) goto L16;
    L19:
        String r5 = r4.getStringExtra("code");
        m.l("PhoneLoginController.WhatsApp", "getCodeFromIntent, otpCode: " + r5, new Object[0]);
        if (r5 != null) goto L23;
        return "";
    L23:
        return r5;
    L16:
        if (Intrinsics.c("com.whatsapp.w4b", r2) == true) goto L19;
        return "";
    L9:
        r2 = null;
        goto L11
    L5:
        r0 = r4.getParcelableExtra("_ci_");
        goto L6
    }

    public static final boolean c() {
        long r0 = System.currentTimeMillis();
        if (com.yy.socialplatformbase.c.a(com.yy.base.g.b, "com.whatsapp") == false) goto L5;
    L8:
        boolean r2 = true;
    L9:
        m.l("PhoneLoginController.WhatsApp", "isWhatsAppInstalled, result: " + r2 + ", cost: " + (System.currentTimeMillis() - r0) + " ms", new Object[0]);
        return r2;
    L5:
        if (com.yy.socialplatformbase.c.a(com.yy.base.g.b, "com.whatsapp.w4b") == true) goto L8;
        r2 = false;
        goto L9
    }

    public static final void d(@NotNull Intent r3, @NotNull Function1<? super String, Unit> r4) {
        Intrinsics.checkNotNullParameter(r3, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        Intrinsics.checkNotNullParameter(r4, "next");
        String r5 = b(r3);
        m.l("PhoneLoginController.WhatsApp", "onWhatsAppOtpReceived, otpCode: " + r5, new Object[0]);
        r4.invoke(r5);
    }

    public static final void e() {
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new a(), 0, r0.a());
    }

    private static final void f(String r5) {
        m.l("PhoneLoginController.WhatsApp", "sendOtpIntentToWhatsApp, packageName: " + r5, new Object[0]);     // Catch: Exception -> L12
        if (Build.VERSION.SDK_INT < 31) goto L6;
        int r2 = 67108864;
    L7:
        PendingIntent r3 = PendingIntent.getActivity(org.chromium.base.c.d(), 0, new Intent(), r2);     // Catch: Exception -> L12
        Intent r4 = new Intent();     // Catch: Exception -> L12
        r4.setPackage(r5);     // Catch: Exception -> L12
        r4.setAction("com.whatsapp.otp.OTP_REQUESTED");     // Catch: Exception -> L12
        Bundle r6 = r4.getExtras();     // Catch: Exception -> L12
        if (r6 != null) goto L10;
        r6 = new Bundle();     // Catch: Exception -> L12
    L10:
        r6.putParcelable("_ci_", r3);     // Catch: Exception -> L12
        r4.putExtras(r6);     // Catch: Exception -> L12
        org.chromium.base.c.d().sendBroadcast(r4);     // Catch: Exception -> L12
        return;
    L6:
        r2 = 0;
    L12:
        e = move-exception;
        m.c("PhoneLoginController.WhatsApp", "sendOtpIntentToWhatsApp error", e, new Object[0]);
    }
}
