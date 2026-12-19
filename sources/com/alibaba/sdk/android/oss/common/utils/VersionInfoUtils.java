package com.alibaba.sdk.android.oss.common.utils;

import android.os.Build;
import com.alibaba.sdk.android.oss.common.OSSLog;
import com.alibaba.sdk.android.oss_android_sdk.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public class VersionInfoUtils {
    private static String userAgent;

    static {
    }

    public VersionInfoUtils() {
    }

    private static String getSystemInfo() {
        StringBuilder r0 = new StringBuilder();
        r0.append("(");
        r0.append(System.getProperty("os.name"));
        r0.append("/Android " + Build.VERSION.RELEASE);
        r0.append("/");
        r0.append(HttpUtil.urlEncode(Build.MODEL, "utf-8") + ";" + HttpUtil.urlEncode(Build.ID, "utf-8"));
        r0.append(")");
        String r1 = r0.toString();
        OSSLog.logDebug("user agent : " + r1);
        if (OSSUtils.isEmptyString(r1) == true) goto L5;
        return r1;
    L5:
        return System.getProperty("http.agent").replaceAll("[^\\p{ASCII}]", "?");
    }

    public static String getUserAgent(String r2) {
        if (OSSUtils.isEmptyString(userAgent) == false) goto L6;
        userAgent = "aliyun-sdk-android/" + getVersion() + getSystemInfo();
    L6:
        if (OSSUtils.isEmptyString(r2) == false) goto L10;
        return userAgent;
    L10:
        return userAgent + "/" + r2;
    }

    public static String getVersion() {
        return BuildConfig.VERSION_NAME;
    }
}
