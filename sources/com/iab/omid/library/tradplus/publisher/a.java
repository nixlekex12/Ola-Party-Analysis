package com.iab.omid.library.tradplus.publisher;

import android.annotation.SuppressLint;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes4.dex */
public class a extends AdSessionStatePublisher {
    @SuppressLint({"SetJavaScriptEnabled"})
    public a(String r2, WebView r3) {
        super(r2);
        if (r3 != null) goto L5;
    L7:
        a(r3);
        return;
    L5:
        if (r3.getSettings().getJavaScriptEnabled() == true) goto L7;
        r3.getSettings().setJavaScriptEnabled(true);
        goto L7
    }
}
