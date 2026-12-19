package com.applovin.impl;

import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinPostbackListener;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class rr extends com.applovin.impl.sdk.x {
    private final com.applovin.impl.sdk.k a;
    private final com.applovin.impl.sdk.t b;
    private WebView c;
    private final Set d;

    public rr(com.applovin.impl.sdk.k r2) {
        this.d = Collections.synchronizedSet(new HashSet());
        this.a = r2;
        this.b = r2.L();
    }

    private WebView a(String r4) {
        zp.b();
        WebView r0 = zp.b(com.applovin.impl.sdk.k.k(), "web tracker");
        if (r0 != null) goto L6;
        return null;
    L6:
        r0.getSettings().setJavaScriptEnabled(true);
        r0.setWebViewClient(this);
        r0.loadData("<html><head><link rel=\"icon\" href=\"data:,\">" + r4 + "</head><body></body></html>", "text/html", "UTF-8");
        return r0;
    }

    private /* synthetic */ void a() {
        this.c.destroy();
        this.c = null;
    }

    private void a(final WebView r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (this.d.remove(r2) == false) goto L8;
        AppLovinSdkUtils.runOnUiThread(new n60(r2));
        return;
    }

    public static /* synthetic */ void a(rr r0, String r1) {
        r0.c(r1);
    }

    private /* synthetic */ void b(WebView r1) {
        a(r1);
    }

    public static /* synthetic */ void b(rr r0, WebView r1) {
        r0.b(r1);
    }

    private /* synthetic */ void b(com.applovin.impl.sdk.network.e r5, AppLovinPostbackListener r6) {
        String r7 = StringUtils.appendQueryParameters(r5.f(), r5.i(), ((Boolean) this.a.a(oj.r3)).booleanValue());
        if (this.c != null) goto L11;
        WebView r0 = a("<script>window.al_firePostback = function(url) {\n    setTimeout(function() {\n        var img = new Image();\n        img.src = url;\n    }, 100);\n}\n</script>");
        this.c = r0;
        if (r0 != null) goto L11;
        if (com.applovin.impl.sdk.t.a() == false) goto L9;
        this.b.b("WebTrackerManager", "Failed to fire postback since web view could not be created");
    L9:
        r6.onPostbackFailure(r7, -1);
        return;
    L11:
        String r1 = "al_firePostback('" + r7 + "')";
        if (x3.e() == false) goto L14;
        this.c.evaluateJavascript(r1, null);
    L15:
        r6.onPostbackSuccess(r7);
        return;
    L14:
        this.c.loadUrl("javascript:" + r1);
        goto L15
    }

    public static /* synthetic */ void c(rr r0, com.applovin.impl.sdk.network.e r1, AppLovinPostbackListener r2) {
        r0.b(r1, r2);
    }

    private /* synthetic */ void c(String r4) {
        final WebView r5 = a(r4);
        if (r5 == null) goto L5;
        this.d.add(r5);
        AppLovinSdkUtils.runOnUiThreadDelayed(new l60(this, r5), ((Integer) this.a.a(oj.X2)).intValue());
        return;
    L5:
        if (com.applovin.impl.sdk.t.a() == false) goto L10;
        this.b.b("WebTrackerManager", "Failed to fire tracker since web view could not be created");
        return;
    }

    public static /* synthetic */ void d(rr r0) {
        r0.a();
    }

    public void a(final com.applovin.impl.sdk.network.e r2, final AppLovinPostbackListener r3) {
        AppLovinSdkUtils.runOnUiThread(new o60(this, r2, r3));
    }

    public void b(final String r3) {
        if (AppLovinSdkUtils.isValidString(r3) == true) goto L9;
        if (com.applovin.impl.sdk.t.a() == false) goto L16;
        this.b.b("WebTrackerManager", "Failed to fire tracker due to empty script string");
        return;
    L16:
        return;
    L9:
        if (r3.startsWith("<script") == false) goto L11;
        AppLovinSdkUtils.runOnUiThread(new m60(this, r3));
        return;
    L11:
        if (com.applovin.impl.sdk.t.a() == false) goto L17;
        this.b.b("WebTrackerManager", "Failed to fire tracker due to improperly formatted script tag");
        return;
    }

    @Override // com.applovin.impl.sdk.x, android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView r2, RenderProcessGoneDetail r3) {
        if (r2 != this.c) goto L5;
        AppLovinSdkUtils.runOnUiThread(new k60(this));
    L7:
        return super.onRenderProcessGone(r2, r3);
    L5:
        a(r2);
        goto L7
    }
}
