package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzcde implements Runnable {
    final /* synthetic */ int zza;
    final /* synthetic */ int zzb;
    final /* synthetic */ zzcdi zzc;

    zzcde(zzcdi r1, int r2, int r3) {
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzcdi r0 = this.zzc;
        if (zzcdi.zzi(r0) == null) goto L6;
        int r1 = this.zza;
        int r2 = this.zzb;
        zzcdi.zzi(r0).zzj(r1, r2);
        return;
    }
}
