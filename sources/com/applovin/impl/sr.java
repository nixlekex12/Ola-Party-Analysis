package com.applovin.impl;

import android.net.Uri;
import android.os.Bundle;
import android.webkit.WebView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class sr extends com.applovin.impl.sdk.x {
    private final com.applovin.impl.sdk.t a;
    private WeakReference b;

    public interface a {
        void a(Uri r1, com.applovin.impl.adview.l r2);

        void a(com.applovin.impl.adview.l r1);

        void a(com.applovin.impl.adview.l r1, Bundle r2);

        void b(Uri r1, com.applovin.impl.adview.l r2);

        void b(com.applovin.impl.adview.l r1);

        void c(com.applovin.impl.adview.l r1);

        void d(com.applovin.impl.adview.l r1);
    }

    public sr(com.applovin.impl.sdk.k r1) {
        this.a = r1.L();
    }

    private void a(WebView r8, String r9) {
        if (com.applovin.impl.sdk.t.a() == false) goto L5;
        this.a.d("WebViewButtonClient", "Processing click on ad URL \"" + r9 + "\"");
    L5:
        if (r9 != null) goto L7;
        return;
    L7:
        if ((r8 instanceof com.applovin.impl.adview.l) == false) goto L42;
        com.applovin.impl.adview.l r10 = (com.applovin.impl.adview.l) r8;
        Uri r0 = Uri.parse(r9);
        String r2 = r0.getScheme();
        String r3 = r0.getHost();
        String r4 = r0.getPath();
        a r5 = (a) this.b.get();
        if ("applovin".equalsIgnoreCase(r2) == true) goto L11;
        return;
    L11:
        if ("com.applovin.sdk".equalsIgnoreCase(r3) == false) goto L44;
        if (r5 != null) goto L14;
        return;
    L14:
        if ("/track_click".equals(r4) == false) goto L17;
        r5.b(r10);
        return;
    L17:
        if ("/close_ad".equals(r4) == false) goto L20;
        r5.a(r10);
        return;
    L20:
        if ("/skip_ad".equals(r4) == false) goto L23;
        r5.d(r10);
        return;
    L23:
        if ("/direct_download".equals(r4) == false) goto L26;
        r5.a(r10, up.a(r0));
        return;
    L26:
        if ("/load_url".equals(r4) == false) goto L29;
        r5.a(r0, r10);
        return;
    L29:
        if ("/template_error".equals(r4) == false) goto L32;
        r5.b(r0, r10);
        return;
    L32:
        if ("/fully_watched".equals(r4) == false) goto L35;
        r5.c(r10);
        return;
    L35:
        if (com.applovin.impl.sdk.t.a() == false) goto L38;
        this.a.k("WebViewButtonClient", "Unknown URL: " + r9);
    L38:
        if (com.applovin.impl.sdk.t.a() == false) goto L53;
        this.a.k("WebViewButtonClient", "Path: " + r4);
        return;
    L53:
        return;
    L44:
        return;
    }

    public void a(WeakReference r1) {
        this.b = r1;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView r1, String r2) {
        a(r1, r2);
        return true;
    }
}
