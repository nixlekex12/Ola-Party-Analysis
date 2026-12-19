package com.google.android.gms.internal.ads;

import android.webkit.WebView;

/* JADX INFO: loaded from: classes3.dex */
final class zzfpv implements Runnable {
    final /* synthetic */ zzfpw zza;
    private final WebView zzb;

    zzfpv(zzfpw r1) {
        this.zza = r1;
        this.zzb = zzfpw.zzo(r1);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.destroy();
    }
}
