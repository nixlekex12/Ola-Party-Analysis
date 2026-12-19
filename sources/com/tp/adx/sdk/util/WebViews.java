package com.tp.adx.sdk.util;

import android.webkit.CookieManager;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes4.dex */
public class WebViews {

    public class a extends WebChromeClient {
        public a() {
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsAlert(WebView r1, String r2, String r3, JsResult r4) {
            r4.confirm();
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsBeforeUnload(WebView r1, String r2, String r3, JsResult r4) {
            r4.confirm();
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsConfirm(WebView r1, String r2, String r3, JsResult r4) {
            r4.confirm();
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsPrompt(WebView r1, String r2, String r3, String r4, JsPromptResult r5) {
            r5.confirm();
            return true;
        }
    }

    public WebViews() {
    }

    public static void manageThirdPartyCookies(WebView r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        CookieManager.getInstance().setAcceptThirdPartyCookies(r2, true);
    }

    public static void onPause(WebView r0, boolean r1) {
        if (r1 == false) goto L4;
        r0.stopLoading();
        r0.loadUrl("");
    L4:
        r0.onPause();
    }

    public static void onResume(WebView r0) {
        r0.onResume();
    }

    public static void setDisableJSChromeClient(WebView r1) {
        r1.setWebChromeClient(new a());
    }
}
