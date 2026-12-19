package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzcdg implements Runnable {
    final /* synthetic */ zzcdi zza;

    zzcdg(zzcdi r1) {
        this.zza = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzcdi r0 = this.zza;
        if (zzcdi.zzi(r0) != null) goto L5;
        return;
    L5:
        if (zzcdi.zzv(r0) == true) goto L7;
        zzcdi.zzi(r0).zzg();
        zzcdi.zzk(this.zza, true);
    L7:
        zzcdi.zzi(this.zza).zze();
    }
}
