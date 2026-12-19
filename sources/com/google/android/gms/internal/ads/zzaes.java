package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public class zzaes implements zzaet {
    private final long zza;
    private final zzaer zzb;

    public zzaes(long r3, long r5) {
        this.zza = r3;
        if (r5 != 0) goto L5;
        zzaeu r4 = zzaeu.zza;
    L6:
        this.zzb = new zzaer(r4, r4);
        return;
    L5:
        r4 = new zzaeu(0, r5);
        goto L6
    }

    @Override // com.google.android.gms.internal.ads.zzaet
    public final long zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzaet
    public final zzaer zzg(long r1) {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzaet
    public final boolean zzh() {
        return false;
    }
}
