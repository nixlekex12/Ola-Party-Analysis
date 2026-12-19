package com.google.android.gms.internal.ads;

import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l {
    public static /* bridge */ /* synthetic */ boolean a(WebViewClient r0, WebView r1, WebResourceRequest r2) {
        return r0.shouldOverrideUrlLoading(r1, r2);
    }
}
