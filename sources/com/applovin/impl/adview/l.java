package com.applovin.impl.adview;

import android.content.Context;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.applovin.impl.h3;
import com.applovin.impl.sr;
import com.applovin.impl.x3;

/* JADX INFO: loaded from: classes.dex */
public class l extends h3 {
    private final String c;

    public l(String r3, com.applovin.impl.sdk.ad.b r4, sr r5, Context r6) {
        super(r6);
        this.c = r3;
        setBackgroundColor(0);
        WebSettings r7 = getSettings();
        r7.setSupportMultipleWindows(false);
        r7.setJavaScriptEnabled(true);
        if (r4.L0() == false) goto L5;
        applySettings(r4);
    L10:
        setWebViewClient(r5);
        setWebChromeClient(new WebChromeClient());
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        setScrollBarStyle(33554432);
        return;
    L5:
        r7.setAllowFileAccess(true);
        if (x3.e() == false) goto L10;
        if (r4.H0() == false) goto L10;
        WebView.setWebContentsDebuggingEnabled(true);
        goto L10
    }

    public void a(String r7) {
        loadDataWithBaseURL(this.c, r7, "text/html", null, "");
    }
}
