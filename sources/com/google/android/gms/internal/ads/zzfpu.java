package com.google.android.gms.internal.ads;

import android.util.Log;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/* JADX INFO: loaded from: classes3.dex */
final class zzfpu extends WebViewClient {
    final /* synthetic */ zzfpw zza;

    zzfpu(zzfpw r1) {
        this.zza = r1;
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView r4, RenderProcessGoneDetail r5) {
        Log.w("NativeBridge", "WebView renderer gone: " + r5.toString() + "for WebView: " + String.valueOf(r4));
        if (this.zza.zza() != r4) goto L5;
        Log.w("NativeBridge", "Deallocating the Native bridge as it is unusable. No further events will be generated for this session.");
        this.zza.zzm(null);
    L5:
        r4.destroy();
        return true;
    }
}
