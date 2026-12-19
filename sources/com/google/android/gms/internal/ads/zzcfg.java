package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzcfg implements Runnable {
    final /* synthetic */ zzcfh zza;

    zzcfg(zzcfh r1) {
        this.zza = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.android.gms.ads.internal.zzu.zzy().zzc(this.zza);
    }
}
