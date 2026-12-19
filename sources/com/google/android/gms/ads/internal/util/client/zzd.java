package com.google.android.gms.ads.internal.util.client;

/* JADX INFO: loaded from: classes2.dex */
final class zzd extends Thread {
    final /* synthetic */ String zza;

    zzd(zzf r1, String r2) {
        this.zza = r2;
        super("\u200bcom.google.android.gms.ads.internal.util.client.zzd");
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        new zzr(null).zza(this.zza);
    }
}
