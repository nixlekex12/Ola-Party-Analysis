package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzcdc implements Runnable {
    final /* synthetic */ String zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzcdi zzc;

    zzcdc(zzcdi r1, String r2, String r3) {
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzcdi r0 = this.zzc;
        if (zzcdi.zzi(r0) == null) goto L6;
        String r1 = this.zza;
        String r2 = this.zzb;
        zzcdi.zzi(r0).zzb(r1, r2);
        return;
    }
}
