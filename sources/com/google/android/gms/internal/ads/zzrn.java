package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzrn {
    private final zzdz[] zza;
    private final zzsh zzb;
    private final zzec zzc;

    public zzrn(zzdz... r5) {
        zzsh r0 = new zzsh();
        zzec r1 = new zzec();
        zzdz[] r2 = {r0, r1};
        this.zza = r2;
        System.arraycopy(r5, 0, r2, 0, 0);
        this.zzb = r0;
        this.zzc = r1;
    }

    public final long zza(long r2) {
        return this.zzc.zzi(r2);
    }

    public final long zzb() {
        return this.zzb.zzo();
    }

    public final zzcl zzc(zzcl r3) {
        this.zzc.zzk(r3.zzc);
        this.zzc.zzj(r3.zzd);
        return r3;
    }

    public final boolean zzd(boolean r2) {
        this.zzb.zzp(r2);
        return r2;
    }

    public final zzdz[] zze() {
        return this.zza;
    }
}
