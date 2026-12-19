package com.huawei.secure.android.common.webview;

import android.webkit.WebSettings;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes4.dex */
public class SafeWebSettings {
    public SafeWebSettings() {
    }

    public static void disableContentAccess(WebSettings r1) {
        r1.setAllowContentAccess(false);
    }

    public static void disableFileCrossAccess(WebSettings r1) {
        r1.setAllowFileAccess(false);
        r1.setAllowFileAccessFromFileURLs(false);
        r1.setAllowUniversalAccessFromFileURLs(false);
    }

    public static void disableGeolocation(WebSettings r1) {
        r1.setGeolocationEnabled(false);
    }

    public static void disableMixedContentMode(WebSettings r1) {
        r1.setMixedContentMode(1);
    }

    public static void disablePasswordStorage(WebSettings r0) {
    }

    public static void initWebviewAndSettings(WebView r1) {
        WebSettings r0 = r1.getSettings();
        disableFileCrossAccess(r0);
        removeUnSafeJavascriptImpl(r1);
        disablePasswordStorage(r0);
        disableGeolocation(r0);
        disableMixedContentMode(r0);
        disableContentAccess(r0);
    }

    public static void removeUnSafeJavascriptImpl(WebView r1) {
        r1.removeJavascriptInterface("searchBoxJavaBridge_");
        r1.removeJavascriptInterface("accessibility");
        r1.removeJavascriptInterface("accessibilityTraversal");
    }
}
