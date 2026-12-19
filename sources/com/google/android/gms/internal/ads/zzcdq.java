package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzcdq implements Runnable {
    final /* synthetic */ zzcds zza;

    zzcdq(zzcds r1) {
        this.zza = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzcds.zzm(this.zza, "surfaceDestroyed", new String[0]);
    }
}
