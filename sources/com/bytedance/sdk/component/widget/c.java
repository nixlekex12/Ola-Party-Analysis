package com.bytedance.sdk.component.widget;

import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c {
    public static /* bridge */ /* synthetic */ void a(WebViewClient r0, WebView r1, WebResourceRequest r2, WebResourceResponse r3) {
        r0.onReceivedHttpError(r1, r2, r3);
    }
}
