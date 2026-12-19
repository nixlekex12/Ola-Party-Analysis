package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzakx implements zzald {
    private final zzaeg zza;
    private final zzaef zzb;
    private long zzc;
    private long zzd;

    public zzakx(zzaeg r1, zzaef r2) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = -1;
        this.zzd = -1;
    }

    public final void zza(long r1) {
        this.zzc = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzald
    public final long zzd(zzadv r7) {
        long r0 = this.zzd;
        if (r0 < 0) goto L6;
        this.zzd = -1;
        return -(r0 + 2);
    L6:
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzald
    public final zzaet zze() {
        if (this.zzc == (-1)) goto L5;
        boolean r0 = true;
    L6:
        zzeq.zzf(r0);
        long r1 = this.zzc;
        return new zzaee(this.zza, r1);
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.google.android.gms.internal.ads.zzald
    public final void zzg(long r3) {
        long[] r0 = this.zzb.zza;
        this.zzd = r0[zzgd.zzc(r0, r3, true, true)];
    }
}
