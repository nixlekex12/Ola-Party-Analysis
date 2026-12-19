package com.google.android.gms.internal.consent_sdk;

import android.annotation.TargetApi;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/* JADX INFO: loaded from: classes3.dex */
final class zzbt extends WebViewClient {
    final /* synthetic */ zzbu zza;

    /* synthetic */ zzbt(zzbu r1, zzbs r2) {
        this.zza = r1;
    }

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(WebView r1, String r2) {
        if (zzbu.zzf(this.zza, r2) == false) goto L6;
        zzbu.zza(this.zza).zze(r2);
        return;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView r1, String r2) {
        if (zzbu.zze(this.zza) == true) goto L6;
        zzbu.zzb(this.zza, true);
        return;
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView r1, int r2, String r3, String r4) {
        zzbu.zza(this.zza).zzf(r2, r3, r4);
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(24)
    public final boolean shouldOverrideUrlLoading(WebView r1, WebResourceRequest r2) {
        String r3 = r2.getUrl().toString();
        if (zzbu.zzf(this.zza, r3) == false) goto L6;
        zzbu.zza(this.zza).zze(r3);
        return true;
    L6:
        return false;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView r1, String r2) {
        if (zzbu.zzf(this.zza, r2) == false) goto L6;
        zzbu.zza(this.zza).zze(r2);
        return true;
    L6:
        return false;
    }
}
