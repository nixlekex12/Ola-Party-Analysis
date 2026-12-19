package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzmk extends zzvc {
    private final zzdb zzd;

    zzmk(zzml r1, zzdc r2) {
        super(r2);
        this.zzd = new zzdb();
    }

    @Override // com.google.android.gms.internal.ads.zzvc, com.google.android.gms.internal.ads.zzdc
    public final zzcz zzd(int r12, zzcz r13, boolean r14) {
        zzcz r15 = this.zzc.zzd(r12, r13, r14);
        int r16 = r15.zzd;
        zzdb r0 = this.zzd;
        if (this.zzc.zze(r16, r0, 0).zzb() == false) goto L5;
        r15.zzl(r13.zzb, r13.zzc, r13.zzd, r13.zze, 0, zzd.zza, true);
    L6:
        return r15;
    L5:
        r15.zzg = true;
        goto L6
    }
}
