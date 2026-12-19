package com.google.android.gms.internal.ads;

import android.webkit.ValueCallback;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes3.dex */
final class zzbbk implements Runnable {
    final ValueCallback zza;
    final /* synthetic */ zzbbc zzb;
    final /* synthetic */ WebView zzc;
    final /* synthetic */ boolean zzd;
    final /* synthetic */ zzbbm zze;

    zzbbk(zzbbm r1, final zzbbc r2, final WebView r3, final boolean r4) {
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r1;
        this.zza = new zzbbj(this, r2, r3, r4);
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.zzc.getSettings().getJavaScriptEnabled() == false) goto L10;
        this.zzc.evaluateJavascript("(function() { return  {text:document.body.innerText}})();", this.zza);     // Catch: Throwable -> L6
        return;
    L6:
        this.zza.onReceiveValue("");
        return;
    }
}
