package com.applovin.impl.adview;

import android.webkit.WebView;
import android.webkit.WebViewRenderProcess;
import android.webkit.WebViewRenderProcessClient;

/* JADX INFO: loaded from: classes.dex */
class d {
    private final com.applovin.impl.sdk.k a;
    private final WebViewRenderProcessClient b;

    class a extends WebViewRenderProcessClient {
        final /* synthetic */ d a;

        a(d r1) {
            this.a = r1;
        }

        public void onRenderProcessResponsive(WebView r1, WebViewRenderProcess r2) {
        }

        public void onRenderProcessUnresponsive(WebView r3, WebViewRenderProcess r4) {
            if ((r3 instanceof b) == false) goto L8;
            com.applovin.impl.sdk.ad.b r5 = ((b) r3).getCurrentAd();
            d.a(this.a).L();
            if (com.applovin.impl.sdk.t.a() == false) goto L9;
            d.a(this.a).L().b("AdWebViewRenderProcessClient", "WebView render process unresponsive for ad: " + r5);
            return;
        L9:
            return;
        }
    }

    d(com.applovin.impl.sdk.k r2) {
        this.b = new a(this);
        this.a = r2;
    }

    static /* synthetic */ com.applovin.impl.sdk.k a(d r0) {
        return r0.a;
    }

    WebViewRenderProcessClient a() {
        return this.b;
    }
}
