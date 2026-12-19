package com.huawei.hms.opendevice;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.huawei.agconnect.config.AGConnectServicesConfig;
import com.huawei.hms.aaid.HmsInstanceId;
import com.huawei.hms.aaid.entity.DeleteTokenReq;
import com.huawei.hms.aaid.entity.TokenReq;
import com.huawei.hms.aaid.utils.PushPreferences;
import com.huawei.hms.push.HmsMessaging;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.Util;
import java.util.UUID;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
public class o {
    public static DeleteTokenReq a(Context r1, String r2) {
        return a(r1, null, null, r2, null);
    }

    public static DeleteTokenReq a(Context r1, String r2, String r3) {
        return a(r1, r2, null, null, r3);
    }

    public static DeleteTokenReq a(Context r2, String r3, String r4, String r5, String r6) {
        DeleteTokenReq r0 = new DeleteTokenReq();
        r0.setAppId(r3);
        r0.setScope(r6);
        r0.setProjectId(r4);
        r0.setPkgName(r2.getPackageName());
        r0.setSubjectId(r5);
        if (TextUtils.isEmpty(r3) == false) goto L6;
        r0.setAppId(Util.getAppId(r2));
    L6:
        if (TextUtils.isEmpty(r6) == false) goto L9;
        r0.setScope(HmsMessaging.DEFAULT_TOKEN_SCOPE);
    L9:
        if (TextUtils.isEmpty(r4) == false) goto L11;
        r0.setProjectId(d(r2));
    L11:
        return r0;
    }

    public static String a(Context r2) {
        PushPreferences r0 = new PushPreferences(r2, "aaid");
        if (r0.containsKey("aaid") == true) goto L5;
        return null;
    L5:
        return r0.getString("aaid");
    }

    public static DeleteTokenReq b(Context r1) {
        return a(r1, null, null, null, null);
    }

    public static TokenReq b(Context r1, String r2) {
        return b(r1, null, null, r2, null);
    }

    public static TokenReq b(Context r1, String r2, String r3) {
        return b(r1, r2, null, null, r3);
    }

    public static TokenReq b(Context r2, String r3, String r4, String r5, String r6) {
        TokenReq r0 = new TokenReq();
        r0.setPackageName(r2.getPackageName());
        r0.setAppId(r3);
        r0.setScope(r6);
        r0.setProjectId(r4);
        r0.setSubjectId(r5);
        r0.setMultiSender(false);
        if (TextUtils.isEmpty(r3) == false) goto L6;
        r0.setAppId(Util.getAppId(r2));
    L6:
        if (TextUtils.isEmpty(r4) == false) goto L9;
        r0.setProjectId(d(r2));
    L9:
        if (TextUtils.isEmpty(r6) == false) goto L11;
        r0.setScope(HmsMessaging.DEFAULT_TOKEN_SCOPE);
    L11:
        i r7 = i.a(r2);
        if (r7.getBoolean("hasRequestAgreement") == true) goto L14;
        r0.setFirstTime(true);
        r7.saveBoolean("hasRequestAgreement", true);
    L15:
        return r0;
    L14:
        r0.setFirstTime(false);
        goto L15
    }

    public static synchronized String c(Context r4) {
        monitor-enter(o.class);
        PushPreferences r1 = new PushPreferences(r4, "aaid");     // Catch: Throwable -> L10
        if (r1.containsKey("aaid") == false) goto L7;
        String r5 = r1.getString("aaid");     // Catch: Throwable -> L10
    L8:
        monitor-exit(o.class);
        return r5;
    L7:
        r5 = UUID.randomUUID().toString();     // Catch: Throwable -> L10
        r1.saveString("aaid", r5);     // Catch: Throwable -> L10
        r1.saveLong("creationTime", Long.valueOf(System.currentTimeMillis()));     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    }

    public static String d(Context r1) {
        return AGConnectServicesConfig.fromContext(r1).getString("client/project_id");
    }

    public static boolean e(Context r2) {
        ApplicationInfo r3 = r2.getPackageManager().getApplicationInfo(r2.getPackageName(), TJ.FLAG_FORCESSE3);     // Catch: PackageManager.NameNotFoundException -> L11
        if (r3 == null) goto L10;
        Bundle r4 = r3.metaData;     // Catch: PackageManager.NameNotFoundException -> L11
        if (r4 == null) goto L10;
        if (TextUtils.isEmpty(r4.getString("com.huawei.hms.client.service.name:base")) == true) goto L10;
        return true;
    L10:
        return false;
    L11:
        HMSLog.e(HmsInstanceId.TAG, "isIntegratedBaseSdk failed.");
        return true;
    }
}
