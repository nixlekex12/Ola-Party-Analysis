package com.google.android.gms.internal.ads;

import android.content.Context;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.gms.ads.h5.H5AdsRequestHandler;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbmx extends zzbmk {
    public static final /* synthetic */ int zza = 0;

    @Nullable
    private WebViewClient zzb;
    private final H5AdsRequestHandler zzc;
    private final WebView zzd;

    public zzbmx(Context r3, final WebView r4) {
        r3.getClass();
        r4.getClass();
        zzfyg.zzf(r4.getSettings().getJavaScriptEnabled(), "JavaScript must be enabled on the WebView.");
        this.zzd = r4;
        this.zzc = new H5AdsRequestHandler(r3, new zzbmw(r4));
    }

    private final boolean zzc(WebView r2) {
        if (this.zzd.equals(r2) == false) goto L6;
        return true;
    L6:
        com.google.android.gms.ads.internal.util.client.zzm.zzg("H5AdsWebViewClient must be attached to the same WebVew which was passed in the constructor.");
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzbmk
    @Nullable
    public final WebViewClient getDelegate() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbmk, android.webkit.WebViewClient
    public final void onLoadResource(WebView r2, String r3) {
        if (zzc(r2) == true) goto L6;
        return;
    L6:
        if (this.zzc.handleH5AdsRequest(r3) == true) goto L9;
        super.onLoadResource(r2, r3);
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzbmk, android.webkit.WebViewClient
    @RequiresApi
    public final boolean shouldOverrideUrlLoading(WebView r3, WebResourceRequest r4) {
        if (zzc(this.zzd) == true) goto L6;
        return false;
    L6:
        String r0 = r4.getUrl().toString();
        if (this.zzc.handleH5AdsRequest(r0) == false) goto L11;
        return true;
    L11:
        return super.shouldOverrideUrlLoading(r3, r4);
    }

    @Override // com.google.android.gms.internal.ads.zzbmk, android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView r2, String r3) {
        if (zzc(r2) == true) goto L7;
        return false;
    L7:
        if (this.zzc.handleH5AdsRequest(r3) == false) goto L11;
        return true;
    L11:
        return super.shouldOverrideUrlLoading(r2, r3);
    }

    public final void zza() {
        this.zzc.clearAdObjects();
    }

    public final void zzb(@Nullable WebViewClient r3) {
        if (r3 == this) goto L4;
        boolean r0 = true;
    L5:
        zzfyg.zzf(r0, "Delegate cannot be itself.");
        this.zzb = r3;
        return;
    L4:
        r0 = false;
        goto L5
    }
}
