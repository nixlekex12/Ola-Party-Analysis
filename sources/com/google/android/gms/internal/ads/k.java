package com.google.android.gms.internal.ads;

import android.webkit.SafeBrowsingResponse;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class k {
    public static /* bridge */ /* synthetic */ void a(WebViewClient r0, WebView r1, WebResourceRequest r2, int r3, SafeBrowsingResponse r4) {
        r0.onSafeBrowsingHit(r1, r2, r3, r4);
    }
}
