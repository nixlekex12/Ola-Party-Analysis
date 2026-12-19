package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@TargetApi(21)
public final class zzcim extends zzcil {
    public zzcim(zzchd r1, zzbdm r2, boolean r3, @Nullable zzegk r4) {
        super(r1, r2, r3, r4);
    }

    @Override // android.webkit.WebViewClient
    @Nullable
    public final WebResourceResponse shouldInterceptRequest(WebView r2, WebResourceRequest r3) {
        if (r3 != null) goto L4;
        return null;
    L4:
        if (r3.getUrl() != null) goto L7;
        return null;
    L7:
        return zzS(r2, r3.getUrl().toString(), r3.getRequestHeaders());
    }
}
