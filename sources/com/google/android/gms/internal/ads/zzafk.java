package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzafk implements zzaet {
    final /* synthetic */ zzafn zza;
    private final long zzb;

    public zzafk(zzafn r1, long r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzaet
    public final long zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzaet
    public final zzaer zzg(long r9) {
        zzaer r0 = zzafn.zza(this.zza)[0].zza(r9);
        int r1 = 1;
    L3:
        zzafn r2 = this.zza;
        if (r1 >= zzafn.zza(r2).length) goto L9;
        zzaer r3 = zzafn.zza(r2)[r1].zza(r9);
        zzaeu r4 = r3.zza;
        zzaeu r5 = r0.zza;
        if (r4.zzc >= r5.zzc) goto L8;
        r0 = r3;
    L8:
        r1 = r1 + 1;
        goto L3
    L9:
        return r0;
    }

    @Override // com.google.android.gms.internal.ads.zzaet
    public final boolean zzh() {
        return true;
    }
}
