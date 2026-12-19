package com.bykv.vk.openvk.preload.falconx.a;

import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebResourceResponse;
import com.huawei.hms.framework.common.ContainerUtils;
import com.inmobi.commons.core.configs.CrashConfig;
import java.io.InputStream;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static WebResourceResponse a(InputStream r12, Map<String, String> r13) {
        if (r12 == null) goto L39;
        String r0 = r13.get("content-type");     // Catch: Throwable -> L28
        boolean r1 = false;
        String[] r2 = new String[0];     // Catch: Throwable -> L28
        if (TextUtils.isEmpty(r0) == false) goto L8;
        r0 = r13.get("Content-Type");     // Catch: Throwable -> L28
    L8:
        if (TextUtils.isEmpty(r0) == true) goto L11;
        if (r0 == null) goto L11;
        r0 = r0.replace(" ", "");     // Catch: Throwable -> L28
        r2 = r0.split(";");     // Catch: Throwable -> L28
    L11:
        int r3 = r2.length;     // Catch: Throwable -> L28
        String r6 = "";
        String r7 = r6;
        int r4 = 0;
    L12:
        if (r4 >= r3) goto L22;
        String r5 = r2[r4];     // Catch: Throwable -> L28
        if (TextUtils.isEmpty(r5) == true) goto L21;
        int r8 = r5.indexOf(ContainerUtils.KEY_VALUE_DELIMITER);     // Catch: Throwable -> L28
        if (r8 != (-1)) goto L19;
        r6 = r5;
        goto L21
    L19:
        if (r5.contains("charset") == false) goto L21;
        r7 = r5.substring(r8 + 1);     // Catch: Throwable -> L28
    L21:
        r4 = r4 + 1;     // Catch: Throwable -> L28
        goto L12
    L22:
        if (r0 == null) goto L24;
        r1 = r0.contains("font/ttf");     // Catch: Throwable -> L28
    L24:
        if (r1 == true) goto L38;
        WebResourceResponse r9 = new WebResourceResponse(r6, r7, r12);     // Catch: Throwable -> L28
        r9.setResponseHeaders(r13);     // Catch: Throwable -> L28
        return r9;
    L38:
        return new WebResourceResponse(r6, r7, CrashConfig.DEFAULT_MAX_NO_OF_LINES, "OK", r13, r12);
    L28:
        th = move-exception;
        Log.e("WebResourceUtils", "getResponseWithHeaders error", th);
        return null;
    L39:
        return null;
    }
}
