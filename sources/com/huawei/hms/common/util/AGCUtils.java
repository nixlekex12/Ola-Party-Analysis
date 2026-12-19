package com.huawei.hms.common.util;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.huawei.agconnect.AGConnectInstance;
import com.huawei.agconnect.AGConnectOptionsBuilder;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.HMSPackageManager;
import com.huawei.hms.utils.IOUtils;
import java.io.IOException;
import java.io.InputStream;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
public class AGCUtils {
    public AGCUtils() {
    }

    public static String a(Context r5) {
        PackageManager r1 = r5.getPackageManager();
        if (r1 != null) goto L23;
        HMSLog.e("AGCUtils", "In getMetaDataAppId, Failed to get 'PackageManager' instance.");
        return "";
    L23:
        ApplicationInfo r6 = r1.getPackageInfo(r5.getPackageName(), TJ.FLAG_FORCESSE3).applicationInfo;     // Catch: RuntimeException -> L18 PackageManager.NameNotFoundException -> L21
        if (r6 == null) goto L16;
        Bundle r7 = r6.metaData;     // Catch: RuntimeException -> L18 PackageManager.NameNotFoundException -> L21
        if (r7 == null) goto L16;
        Object r8 = r7.get("com.huawei.hms.client.appid");     // Catch: RuntimeException -> L18 PackageManager.NameNotFoundException -> L21
        if (r8 == null) goto L16;
        String r9 = String.valueOf(r8);     // Catch: RuntimeException -> L18 PackageManager.NameNotFoundException -> L21
        if (r9.startsWith("appid=") == true) goto L15;
        return r9;
    L15:
        return r9.substring(6);
    L16:
        HMSLog.e("AGCUtils", "In getMetaDataAppId, Failed to read meta data for the AppID.");     // Catch: RuntimeException -> L18 PackageManager.NameNotFoundException -> L21
        return "";
    L21:
        HMSLog.e("AGCUtils", "In getMetaDataAppId, Failed to read meta data for the AppID.");
        return "";
    L18:
        e = move-exception;
        HMSLog.e("AGCUtils", "In getMetaDataAppId, Failed to read meta data for the AppID.", e);
        return "";
    }

    public static String a(Context r7, String r8) {
        InputStream r3 = null;
        AGConnectOptionsBuilder r4 = new AGConnectOptionsBuilder();     // Catch: Throwable -> L5 NullPointerException -> L7 IOException -> L10
        r3 = r7.getResources().getAssets().open("agconnect-services.json");     // Catch: Throwable -> L5 NullPointerException -> L7 IOException -> L10
        r4.setInputStream(r3);     // Catch: Throwable -> L5 NullPointerException -> L7 IOException -> L10
        String r9 = r4.build(r7).getString(r8);     // Catch: Throwable -> L5 NullPointerException -> L7 IOException -> L10
    L14:
        IOUtils.closeQuietly(r3);
        if (TextUtils.isEmpty(r9) == true) goto L17;
        return r9;
    L17:
        HMSLog.e("AGCUtils", "The " + r8 + " is null.");
        return "";
    L5:
        th = move-exception;
        IOUtils.closeQuietly(r3);
        throw th;
    L10:
        e = move-exception;
        String r10 = "Get " + r8 + " failed: " + e;     // Catch: Throwable -> L5
    L9:
        HMSLog.e("AGCUtils", r10);     // Catch: Throwable -> L5
        r9 = "";
    L7:
        e = move-exception;
        r10 = "Get " + r8 + " with AGConnectServicesConfig failed: " + e;     // Catch: Throwable -> L5
        goto L9
    }

    public static String b(Context r5) {
        PackageManager r1 = r5.getPackageManager();
        if (r1 != null) goto L23;
        HMSLog.e("AGCUtils", "In getMetaDataCpId, Failed to get 'PackageManager' instance.");
        return "";
    L23:
        ApplicationInfo r6 = r1.getPackageInfo(r5.getPackageName(), TJ.FLAG_FORCESSE3).applicationInfo;     // Catch: RuntimeException -> L18 PackageManager.NameNotFoundException -> L21
        if (r6 == null) goto L16;
        Bundle r7 = r6.metaData;     // Catch: RuntimeException -> L18 PackageManager.NameNotFoundException -> L21
        if (r7 == null) goto L16;
        Object r8 = r7.get("com.huawei.hms.client.cpid");     // Catch: RuntimeException -> L18 PackageManager.NameNotFoundException -> L21
        if (r8 == null) goto L16;
        String r9 = String.valueOf(r8);     // Catch: RuntimeException -> L18 PackageManager.NameNotFoundException -> L21
        if (r9.startsWith("cpid=") == true) goto L15;
        return r9;
    L15:
        return r9.substring(5);
    L16:
        HMSLog.i("AGCUtils", "In getMetaDataCpId, Failed to read meta data for the CpId.");     // Catch: RuntimeException -> L18 PackageManager.NameNotFoundException -> L21
        return "";
    L21:
        HMSLog.e("AGCUtils", "In getMetaDataCpId, Failed to read meta data for the CpId.");
        return "";
    L18:
        e = move-exception;
        HMSLog.e("AGCUtils", "In getMetaDataCpId, Failed to read meta data for the CpId.", e);
        return "";
    }

    public static boolean c(Context r1) {
        return r1.getPackageName().equals(HMSPackageManager.getInstance(r1).getHMSPackageNameForMultiService());
    }

    public static String getAppId(Context r4) {
        if (c(r4) == false) goto L7;
        String r0 = a(r4, "client/app_id");
        if (TextUtils.isEmpty(r0) == true) goto L22;
        return r0;
    L22:
        AGConnectInstance r2 = AGConnectInstance.getInstance();     // Catch: NullPointerException -> L13
        if (r2.getContext() == r4) goto L11;
        r2 = AGConnectInstance.buildInstance(new AGConnectOptionsBuilder().build(r4));     // Catch: NullPointerException -> L13
    L11:
        r0 = r2.getOptions().getString("client/app_id");     // Catch: NullPointerException -> L13
    L15:
        if (TextUtils.isEmpty(r0) == true) goto L17;
        return r0;
    L17:
        String r1 = a(r4);
        if (TextUtils.isEmpty(r1) == true) goto L21;
        return r1;
    L21:
        return a(r4, "client/app_id");
    L13:
        HMSLog.e("AGCUtils", "Get appId with AGConnectServicesConfig failed");
        goto L15
    L7:
        r0 = null;
        goto L22
    }

    public static String getCpId(Context r4) {
        if (c(r4) == true) goto L5;
        String r0 = null;
        AGConnectInstance r2 = AGConnectInstance.getInstance();     // Catch: NullPointerException -> L12
        if (r2.getContext() == r4) goto L10;
        r2 = AGConnectInstance.buildInstance(new AGConnectOptionsBuilder().build(r4));     // Catch: NullPointerException -> L12
    L10:
        r0 = r2.getOptions().getString("client/cp_id");     // Catch: NullPointerException -> L12
    L14:
        if (TextUtils.isEmpty(r0) == true) goto L16;
        return r0;
    L16:
        String r1 = b(r4);
        if (TextUtils.isEmpty(r1) == true) goto L20;
        return r1;
    L20:
        return a(r4, "client/cp_id");
    L12:
        HMSLog.e("AGCUtils", "Get cpid with AGConnectServicesConfig failed");
        goto L14
    L5:
        return a(r4, "client/cp_id");
    }
}
