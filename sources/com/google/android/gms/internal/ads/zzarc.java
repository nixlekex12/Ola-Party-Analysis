package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzarc implements Runnable {
    final /* synthetic */ String zza;
    final /* synthetic */ long zzb;
    final /* synthetic */ zzare zzc;

    zzarc(zzare r1, String r2, long r3) {
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzare.zzi(this.zzc).zza(this.zza, this.zzb);
        zzare r0 = this.zzc;
        zzare.zzi(r0).zzb(r0.toString());
    }
}
