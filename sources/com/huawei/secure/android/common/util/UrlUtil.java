package com.huawei.secure.android.common.util;

import android.webkit.URLUtil;

/* JADX INFO: loaded from: classes4.dex */
public class UrlUtil {
    public UrlUtil() {
    }

    public static boolean isAboutUrl(String r0) {
        return URLUtil.isAboutUrl(r0);
    }

    public static boolean isAssetUrl(String r0) {
        return URLUtil.isAssetUrl(r0);
    }

    public static boolean isContentUrl(String r0) {
        return URLUtil.isContentUrl(r0);
    }

    public static boolean isDataUrl(String r0) {
        return URLUtil.isDataUrl(r0);
    }

    public static boolean isFileUrl(String r0) {
        return URLUtil.isFileUrl(r0);
    }

    public static boolean isHttpUrl(String r0) {
        return URLUtil.isHttpUrl(r0);
    }

    public static boolean isHttpsUrl(String r0) {
        return URLUtil.isHttpsUrl(r0);
    }

    public static boolean isJavaScriptUrl(String r0) {
        return URLUtil.isJavaScriptUrl(r0);
    }

    public static boolean isNetworkUrl(String r0) {
        return URLUtil.isNetworkUrl(r0);
    }

    public static boolean isResourceUrl(String r1) {
        if (r1 != null) goto L4;
    L6:
        return false;
    L4:
        if (r1.startsWith("file:///android_res/") == false) goto L6;
        return true;
    }

    public static boolean isValidUrl(String r0) {
        return URLUtil.isValidUrl(r0);
    }
}
