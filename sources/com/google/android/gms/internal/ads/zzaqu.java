package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzaqu implements Runnable {
    private final zzare zza;
    private final zzark zzb;
    private final Runnable zzc;

    public zzaqu(zzare r1, zzark r2, Runnable r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzw();
        zzark r0 = this.zzb;
        if (r0.zzc() == false) goto L5;
        this.zza.zzo(r0.zza);
    L7:
        if (this.zzb.zzd == false) goto L9;
        this.zza.zzm("intermediate-response");
    L10:
        Runnable r1 = this.zzc;
        if (r1 == null) goto L14;
        r1.run();
        return;
    L14:
        return;
    L9:
        this.zza.zzp("done");
        goto L10
    L5:
        this.zza.zzn(r0.zzc);
        goto L7
    }
}
