package com.yy.hiyo.http;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.base.logger.m;
import com.yy.base.utils.z0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class b {
    @NotNull
    public static final String a(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "openId");
        String r3 = z0.g(r2);
        String r4 = com.yy.base.utils.k.b(String.valueOf(System.currentTimeMillis()), r3);
        Intrinsics.checkNotNullExpressionValue(r4, "encrypt(\"${System.curren…illis()}\", sessionSecret)");
        return r4;
    }

    @NotNull
    public static final String b(@NotNull String r1, @NotNull String r2, @NotNull String r3, long r4) {
        Intrinsics.checkNotNullParameter(r1, "mobile");
        Intrinsics.checkNotNullParameter(r2, "verifyCode");
        Intrinsics.checkNotNullParameter(r3, "appId");
        String r5 = com.yy.base.utils.k.b(r1 + ':' + r3 + ':' + r4, z0.g(r2));     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r5, "{\n    DES3Utils.encrypt(….getSHA256(verifyCode))\n}");     // Catch: Exception -> L5
        return r5;
    L5:
        e = move-exception;
        m.c("CodeEncrypt", "encryptSmsCodeToTs", e, new Object[0]);
        return "";
    }

    public static /* synthetic */ String c(String r0, String r1, String r2, long r3, int r5, Object r6) {
        if ((r5 & 4) == 0) goto L6;
        r2 = "ikxd";
    L6:
        if ((r5 & 8) == 0) goto L9;
        r3 = com.yy.appbase.account.b.n();
    L9:
        return b(r0, r1, r2, r3);
    }

    @NotNull
    public static final String d(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
        Intrinsics.checkNotNullParameter(r3, "smsCode");
        String r4 = com.yy.base.utils.k.b(r2, z0.g(r3));     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r4, "{\n    DES3Utils.encrypt(…ils.getSHA256(smsCode))\n}");     // Catch: Exception -> L5
        return r4;
    L5:
        e = move-exception;
        m.c("CodeEncrypt", "encryptSmsCodeToTsNonLogin", e, new Object[0]);
        return "";
    }
}
