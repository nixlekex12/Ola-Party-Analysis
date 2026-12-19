package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaos implements zzapb {
    private zzan zza;
    private zzgb zzb;
    private zzafa zzc;

    public zzaos(String r2) {
        zzal r0 = new zzal();
        r0.zzX(r2);
        this.zza = r0.zzad();
    }

    @Override // com.google.android.gms.internal.ads.zzapb
    public final void zza(zzfu r9) {
        zzeq.zzb(this.zzb);
        int r0 = zzgd.zza;
        long r2 = this.zzb.zze();
        long r1 = this.zzb.zzf();
        if (r2 != (-9223372036854775807L)) goto L5;
        return;
    L5:
        if (r1 == (-9223372036854775807L)) goto L13;
        zzan r4 = this.zza;
        if (r1 == r4.zzr) goto L10;
        zzal r5 = r4.zzb();
        r5.zzab(r1);
        zzan r3 = r5.zzad();
        this.zza = r3;
        this.zzc.zzl(r3);
    L10:
        int r6 = r9.zzb();
        this.zzc.zzq(r9, r6);
        this.zzc.zzs(r2, 1, r6, 0, null);
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzapb
    public final void zzb(zzgb r1, zzadx r2, zzapo r3) {
        this.zzb = r1;
        r3.zzc();
        zzafa r4 = r2.zzw(r3.zza(), 5);
        this.zzc = r4;
        r4.zzl(this.zza);
    }
}
