package com.bytedance.sdk.openadsdk.utils;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes2.dex */
public class bNS {
    public static String pvs(WebView r2, int r3) {
        if (r2 != null) goto L5;
        return "";
    L5:
        String r4 = r2.getSettings().getUserAgentString();
        if (TextUtils.isEmpty(r4) == false) goto L9;
        return "";
    L9:
        return r4 + " open_news open_news_u_s/" + r3;
    }

    public static void pvs(Uri r1, com.bytedance.sdk.openadsdk.core.CvL r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.pvs(r1) == false) goto L13;
        r2.icD(r1);     // Catch: Exception -> L7
        return;
    L7:
        e = move-exception;
        e.toString();
        return;
    }
}
