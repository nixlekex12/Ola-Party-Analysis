package com.bytedance.sdk.component.widget;

import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b {
    public static /* bridge */ /* synthetic */ void a(WebViewClient r0, WebView r1, WebResourceRequest r2, WebResourceError r3) {
        r0.onReceivedError(r1, r2, r3);
    }
}
