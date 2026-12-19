package com.applovin.impl;

import android.content.Intent;
import android.webkit.ConsoleMessage;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.utils.CollectionUtils;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class f0 extends WebChromeClient {
    private final com.applovin.impl.sdk.k a;
    private final com.applovin.impl.sdk.t b;
    private final com.applovin.impl.adview.a c;

    public f0(com.applovin.impl.adview.a r1, com.applovin.impl.sdk.k r2) {
        this.a = r2;
        this.b = r2.L();
        this.c = r1;
    }

    private void a(ConsoleMessage r6) {
        AppLovinBroadcastManager.sendBroadcast(new Intent("com.applovin.al_onPoststitialShow_evaluation_error"), null);
        com.applovin.impl.sdk.ad.b r0 = this.c.i();
        if (r0 == null) goto L6;
        String r1 = r6.messageLevel() + ": " + r6.sourceId() + ": " + r6.lineNumber();
        HashMap r2 = new HashMap();
        r2.put("source", "AdWebView:onPoststitialShowEvaluationError");
        r2.put("top_main_method", r1);
        r2.put("error_message", r6.message());
        CollectionUtils.putStringIfValid("ad_size", r0.getSize().toString(), r2);
        CollectionUtils.putStringIfValid("ad_id", String.valueOf(r0.getAdIdNumber()), r2);
        CollectionUtils.putStringIfValid("dsp_name", r0.getDspName(), r2);
        this.a.B().a(com.applovin.impl.sdk.o.b.r, r2);
        return;
    }

    @Override // android.webkit.WebChromeClient
    public void onConsoleMessage(String r3, int r4, String r5) {
        if (com.applovin.impl.sdk.t.a() == false) goto L6;
        this.b.k("AdWebView", "console.log[" + r4 + "] :" + r3);
        return;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onConsoleMessage(ConsoleMessage r4) {
        String r0 = r4.messageLevel() + ": " + r4.sourceId() + ": " + r4.lineNumber() + ": " + r4.message();
        if (com.applovin.impl.sdk.t.a() == false) goto L6;
        this.b.a("AdWebView", r0);
    L6:
        if (r4.messageLevel() == ConsoleMessage.MessageLevel.ERROR) goto L8;
        return true;
    L8:
        if (r4.message().contains("al_onPoststitialShow") == false) goto L10;
    L11:
        a(r4);
        return true;
    L10:
        if (r4.message().contains("al_showPostitial") == true) goto L11;
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsAlert(WebView r1, String r2, String r3, JsResult r4) {
        if (com.applovin.impl.sdk.t.a() == false) goto L7;
        this.b.k("AdWebView", "Alert attempted: " + r3);
        return true;
    L7:
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsBeforeUnload(WebView r1, String r2, String r3, JsResult r4) {
        if (com.applovin.impl.sdk.t.a() == false) goto L7;
        this.b.k("AdWebView", "JS onBeforeUnload attempted: " + r3);
        return true;
    L7:
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsConfirm(WebView r1, String r2, String r3, JsResult r4) {
        if (com.applovin.impl.sdk.t.a() == false) goto L7;
        this.b.k("AdWebView", "JS confirm attempted: " + r3);
        return true;
    L7:
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView r2, int r3) {
        if (r3 != 100) goto L8;
        com.applovin.impl.adview.a r4 = this.c;
        if (r4 == null) goto L9;
        r4.c(r2);
        return;
    L9:
        return;
    }
}
