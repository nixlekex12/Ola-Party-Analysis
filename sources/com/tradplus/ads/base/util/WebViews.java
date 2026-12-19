package com.tradplus.ads.base.util;

import android.webkit.CookieManager;
import android.webkit.WebView;
import com.tradplus.ads.base.TradPlus;

/* JADX INFO: loaded from: classes4.dex */
public class WebViews {
    public WebViews() {
    }

    public static void manageThirdPartyCookies(WebView r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        CookieManager r0 = CookieManager.getInstance();
        if (PrivacyDataInfo.getInstance().getOSVersion() < 21) goto L8;
        r0.setAcceptThirdPartyCookies(r3, TradPlus.invoker().isAllowTracking());
        return;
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
        r1.setWebChromeClient(new AnonymousClass1());
    }
}
