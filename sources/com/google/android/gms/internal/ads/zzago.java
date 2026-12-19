package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzago extends zzaei {
    final /* synthetic */ zzaet zza;
    final /* synthetic */ zzagp zzb;

    zzago(zzagp r1, zzaet r2, zzaet r3) {
        this.zza = r3;
        this.zzb = r1;
        super(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzaei, com.google.android.gms.internal.ads.zzaet
    public final zzaer zzg(long r8) {
        zzaer r9 = this.zza.zzg(r8);
        zzaeu r10 = r9.zza;
        long r0 = r10.zzc + zzagp.zza(this.zzb);
        zzaeu r4 = new zzaeu(r10.zzb, r0);
        zzaeu r11 = r9.zzb;
        long r1 = r11.zzc + zzagp.zza(this.zzb);
        return new zzaer(r4, new zzaeu(r11.zzb, r1));
    }
}
