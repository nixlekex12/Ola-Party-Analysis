package com.google.android.gms.ads.internal.client;

import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.LoadAdError;

/* JADX INFO: loaded from: classes2.dex */
public class zzaz extends AdListener {
    private final Object zza;
    private AdListener zzb;

    public zzaz() {
        this.zza = new Object();
    }

    @Override // com.google.android.gms.ads.AdListener, com.google.android.gms.ads.internal.client.zza
    public final void onAdClicked() {
        Object r0 = this.zza;
        monitor-enter(r0);
        AdListener r1 = this.zzb;     // Catch: Throwable -> L9
        if (r1 == null) goto L7;
        r1.onAdClicked();     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdClosed() {
        Object r0 = this.zza;
        monitor-enter(r0);
        AdListener r1 = this.zzb;     // Catch: Throwable -> L9
        if (r1 == null) goto L7;
        r1.onAdClosed();     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.AdListener
    public void onAdFailedToLoad(LoadAdError r3) {
        Object r0 = this.zza;
        monitor-enter(r0);
        AdListener r1 = this.zzb;     // Catch: Throwable -> L9
        if (r1 == null) goto L7;
        r1.onAdFailedToLoad(r3);     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdImpression() {
        Object r0 = this.zza;
        monitor-enter(r0);
        AdListener r1 = this.zzb;     // Catch: Throwable -> L9
        if (r1 == null) goto L7;
        r1.onAdImpression();     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.AdListener
    public void onAdLoaded() {
        Object r0 = this.zza;
        monitor-enter(r0);
        AdListener r1 = this.zzb;     // Catch: Throwable -> L9
        if (r1 == null) goto L7;
        r1.onAdLoaded();     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdOpened() {
        Object r0 = this.zza;
        monitor-enter(r0);
        AdListener r1 = this.zzb;     // Catch: Throwable -> L9
        if (r1 == null) goto L7;
        r1.onAdOpened();     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public final void zza(AdListener r2) {
        Object r0 = this.zza;
        monitor-enter(r0);
        this.zzb = r2;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
