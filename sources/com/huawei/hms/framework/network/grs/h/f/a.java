package com.huawei.hms.framework.network.grs.h.f;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.framework.common.IoUtils;
import com.huawei.hms.framework.common.Logger;
import java.io.OutputStream;
import java.net.URL;
import java.net.URLConnection;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    public static HttpsURLConnection a(String r3, Context r4, String r5) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return null;
    L5:
        URLConnection r6 = new URL(r3).openConnection();
        if ((r6 instanceof HttpsURLConnection) == false) goto L13;
        HttpsURLConnection r7 = (HttpsURLConnection) r6;
        r7.setSSLSocketFactory(com.huawei.hms.framework.network.grs.h.g.a.a(r4));     // Catch: IllegalArgumentException -> L10
        r7.setHostnameVerifier(com.huawei.hms.framework.network.grs.h.g.a.a());     // Catch: IllegalArgumentException -> L10
    L11:
        r7.setConnectTimeout(HwBuildEx.VersionCodes.CUR_DEVELOPMENT);
        r7.setReadTimeout(HwBuildEx.VersionCodes.CUR_DEVELOPMENT);
        r7.setDoOutput(true);
        r7.setUseCaches(false);
        String r8 = com.huawei.hms.framework.network.grs.h.a.b(r4, "NetworkKit-grs", r5);
        Logger.d("URLConnectionHelper", "request to grs server with a User-Agent header is:" + r8);
        r7.setRequestProperty("User-Agent", r8);
        return r7;
    L10:
        Logger.w("URLConnectionHelper", "init https ssl socket failed.");
        goto L11
    L13:
        Logger.w("URLConnectionHelper", "urlConnection is not an instance of HttpsURLConnection");
        return null;
    }

    public static void a(HttpsURLConnection r1, String r2) {
        if (r2 != null) goto L7;
        String r3 = "sendHttpBody: The Body Data is Null";
    L5:
        Logger.i("URLConnectionHelper", r3);
        return;
    L7:
        if (r1 != null) goto L9;
        r3 = "sendHttpBody: HttpsURLConnection is Null";
        goto L5
    L9:
        OutputStream r0 = null;
        r0 = r1.getOutputStream();     // Catch: Throwable -> L13
        r0.write(r2.getBytes("UTF-8"));     // Catch: Throwable -> L13
        r0.flush();     // Catch: Throwable -> L13
        IoUtils.closeSecure(r0);
        return;
    L13:
        th = move-exception;
        IoUtils.closeSecure(r0);
        throw th;
    }
}
