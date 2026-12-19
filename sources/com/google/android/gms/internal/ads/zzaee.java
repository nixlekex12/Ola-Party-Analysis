package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaee implements zzaet {
    private final zzaeg zza;
    private final long zzb;

    public zzaee(zzaeg r1, long r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    private final zzaeu zzb(long r4, long r6) {
        return new zzaeu((r4 * 1000000) / ((long) this.zza.zze), this.zzb + r6);
    }

    @Override // com.google.android.gms.internal.ads.zzaet
    public final long zza() {
        return this.zza.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzaet
    public final zzaer zzg(long r10) {
        zzeq.zzb(this.zza.zzk);
        zzaeg r0 = this.zza;
        zzaef r1 = r0.zzk;
        long[] r2 = r1.zza;
        long[] r3 = r1.zzb;
        int r4 = zzgd.zzc(r2, r0.zzb(r10), true, false);
        long r5 = 0;
        if (r4 != (-1)) goto L5;
        long r7 = 0;
    L6:
        if (r4 == (-1)) goto L9;
        r5 = r3[r4];
    L9:
        zzaeu r6 = zzb(r7, r5);
        if (r6.zzb == r10) goto L17;
        if (r4 == (r2.length - 1)) goto L17;
        int r8 = r4 + 1;
        return new zzaer(r6, zzb(r2[r8], r3[r8]));
    L17:
        return new zzaer(r6, r6);
    L5:
        r7 = r2[r4];
        goto L6
    }

    @Override // com.google.android.gms.internal.ads.zzaet
    public final boolean zzh() {
        return true;
    }
}
