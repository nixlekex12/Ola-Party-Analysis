package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzcdp implements Runnable {
    final /* synthetic */ zzcds zza;

    zzcdp(zzcds r1) {
        this.zza = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzcds.zzm(this.zza, "surfaceCreated", new String[0]);
    }
}
