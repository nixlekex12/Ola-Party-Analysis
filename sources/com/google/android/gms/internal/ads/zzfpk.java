package com.google.android.gms.internal.ads;

import android.webkit.WebView;

/* JADX INFO: loaded from: classes3.dex */
final class zzfpk implements Runnable {
    final /* synthetic */ WebView zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzfpl zzc;

    zzfpk(zzfpl r1, WebView r2, String r3) {
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzfpl.zzj(this.zza, this.zzb);
    }
}
