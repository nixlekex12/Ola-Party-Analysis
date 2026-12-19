package com.bytedance.sdk.openadsdk.kj;

import android.os.Build;
import android.webkit.WebSettings;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes2.dex */
public class Mxy {
    private static void icD(WebView r2) {
        r2.removeJavascriptInterface("searchBoxJavaBridge_");     // Catch: Throwable -> L4
        r2.removeJavascriptInterface("accessibility");     // Catch: Throwable -> L4
        r2.removeJavascriptInterface("accessibilityTraversal");     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        yiw.pvs("WebViewSettings", "removeJavascriptInterfacesSafe error", th);
    }

    private static void pvs(WebSettings r2) {
        r2.setMediaPlaybackRequiresUserGesture(false);     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        yiw.pvs("WebViewSettings", "allowMediaPlayWithoutUserGesture error", th);
    }

    public static void pvs(WebView r6) {
        icD(r6);
        WebSettings r1 = r6.getSettings();
        pvs(r1);
        if (r1 != null) goto L5;
        return;
    L5:
        boolean r2 = true;
        r1.setJavaScriptEnabled(true);     // Catch: Throwable -> L8
    L35:
        r1.setSupportZoom(false);     // Catch: Throwable -> L13
    L15:
        r1.setLoadWithOverviewMode(true);
        r1.setUseWideViewPort(true);
        r1.setDomStorageEnabled(true);
        r1.setAllowFileAccess(false);
        r1.setBlockNetworkImage(false);
        r1.setDisplayZoomControls(false);
        int r4 = Build.VERSION.SDK_INT;
        r1.setAllowFileAccessFromFileURLs(false);
        r1.setAllowUniversalAccessFromFileURLs(false);
        r1.setSavePassword(false);
        if (r4 >= 28) goto L33;
        r2 = false;
    L33:
        if (r2 == true) goto L24;
        r6.setLayerType(0, null);     // Catch: Throwable -> L22
    L32:
    L28:
        r6.getSettings().setMixedContentMode(0);
        return;
    L24:
        if (r2 == false) goto L28;
        r6.setLayerType(2, null);     // Catch: Throwable -> L22
    L22:
        th = move-exception;
        yiw.pvs("WebViewSettings", "setLayerType error", th);
    L13:
        th = move-exception;
        yiw.pvs("WebViewSettings", "setSupportZoom error", th);
    L8:
        th = move-exception;
        yiw.pvs("WebViewSettings", "setJavaScriptEnabled error", th);
        goto L35
    }
}
