package com.huawei.secure.android.common.webview;

import android.annotation.TargetApi;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.URLUtil;
import com.huawei.secure.android.common.util.LogsUtil;
import java.net.MalformedURLException;
import java.net.URL;

/* JADX INFO: loaded from: classes4.dex */
public class UriUtil {
    public UriUtil() {
    }

    private static String a(String r1) {
        if (TextUtils.isEmpty(r1) == false) goto L7;
        LogsUtil.i("UriUtil", "whiteListUrl is null");
        return null;
    L7:
        if (URLUtil.isNetworkUrl(r1) == true) goto L10;
        return r1;
    L10:
        return getHostByURI(r1);
    }

    @TargetApi(9)
    public static String getHostByURI(String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L15;
        LogsUtil.i("UriUtil", "url is null");
        return r4;
    L15:
    L12:
        e = move-exception;
        LogsUtil.e("UriUtil", "getHostByURI error  MalformedURLException : " + e.getMessage());
        return "";
    L7:
        if (URLUtil.isNetworkUrl(r4) == true) goto L11;
        LogsUtil.e("UriUtil", "url don't starts with http or https");     // Catch: MalformedURLException -> L12
        return "";
    L11:
        return new URL(r4.replaceAll("[\\\\#]", "/")).getHost();
    }

    public static boolean isUrlHostAndPathInWhitelist(String r4, String[] r5) {
        if (r5 != null) goto L5;
    L15:
        LogsUtil.e("UriUtil", "whitelist is null");
        return false;
    L5:
        if (r5.length == 0) goto L15;
        int r1 = r5.length;
        int r2 = 0;
    L8:
        if (r2 >= r1) goto L14;
        if (isUrlHostAndPathMatchWhitelist(r4, r5[r2]) == true) goto L11;
        r2 = r2 + 1;
        goto L8
    L11:
        return true;
    L14:
        return false;
    }

    public static boolean isUrlHostAndPathMatchWhitelist(String r4, String r5) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
    L29:
        return false;
    L5:
        if (TextUtils.isEmpty(r5) == true) goto L29;
        if (r4.contains("..") == false) goto L10;
    L28:
        Log.e("UriUtil", "url contains unsafe char");
        goto L29
    L10:
        if (r4.contains("@") == true) goto L28;
        if (r5.equals(r4) == false) goto L15;
    L27:
        return true;
    L15:
        if (r4.startsWith(r5 + "?") == true) goto L27;
        if (r4.startsWith(r5 + "#") == true) goto L27;
        if (r5.endsWith("/") == true) goto L23;
        return false;
    L23:
        if ((Uri.parse(r4).getPathSegments().size() - Uri.parse(r5).getPathSegments().size()) == 1) goto L26;
        return false;
    L26:
        return r4.startsWith(r5);
    }

    public static boolean isUrlHostInWhitelist(String r4, String[] r5) {
        if (r5 != null) goto L5;
    L15:
        LogsUtil.e("UriUtil", "whitelist is null");
        return false;
    L5:
        if (r5.length == 0) goto L15;
        int r1 = r5.length;
        int r2 = 0;
    L8:
        if (r2 >= r1) goto L14;
        if (isUrlHostMatchWhitelist(r4, r5[r2]) == true) goto L11;
        r2 = r2 + 1;
        goto L8
    L11:
        return true;
    L14:
        return false;
    }

    public static boolean isUrlHostMatchWhitelist(String r3, String r4) {
        String r5 = getHostByURI(r3);
        if (TextUtils.isEmpty(r5) == false) goto L5;
    L28:
        LogsUtil.e("UriUtil", "url or whitelist is null");
        return false;
    L5:
        if (TextUtils.isEmpty(r4) == true) goto L28;
        String r6 = a(r4);
        if (TextUtils.isEmpty(r6) == false) goto L12;
        Log.e("UriUtil", "whitelist host is null");
        return false;
    L12:
        if (r6.equals(r5) == false) goto L16;
        return true;
    L16:
        if (r5.endsWith(r6) == true) goto L30;
    L27:
        return false;
    L30:
        String r7 = r5.substring(0, r5.length() - r6.length());     // Catch: Exception -> L22 IndexOutOfBoundsException -> L25
        if (r7.endsWith(".") == true) goto L20;
        return false;
    L20:
        return r7.matches("^[A-Za-z0-9.-]+$");
    L25:
        e = move-exception;
        LogsUtil.e("UriUtil", "IndexOutOfBoundsException" + e.getMessage());
    L22:
        e = move-exception;
        LogsUtil.e("UriUtil", "Exception : " + e.getMessage());
        return false;
    }

    public static boolean isUrlHostSameWhitelist(String r1, String r2) {
        if (TextUtils.isEmpty(r1) == false) goto L5;
    L9:
        Log.e("UriUtil", "isUrlHostSameWhitelist: url or host is null");
        return false;
    L5:
        if (TextUtils.isEmpty(r2) == true) goto L9;
        return TextUtils.equals(getHostByURI(r1), a(r2));
    }

    public static boolean isUrlHostSameWhitelist(String r4, String[] r5) {
        if (r5 != null) goto L5;
    L15:
        LogsUtil.e("UriUtil", "whitelist is null");
        return false;
    L5:
        if (r5.length == 0) goto L15;
        int r1 = r5.length;
        int r2 = 0;
    L8:
        if (r2 >= r1) goto L14;
        if (isUrlHostSameWhitelist(r4, r5[r2]) == true) goto L11;
        r2 = r2 + 1;
        goto L8
    L11:
        return true;
    L14:
        return false;
    }
}
