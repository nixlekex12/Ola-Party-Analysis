package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzajt implements zzajr {
    private final int zza;
    private final int zzb;
    private final zzfu zzc;

    public zzajt(zzajn r4, zzan r5) {
        zzfu r6 = r4.zza;
        this.zzc = r6;
        r6.zzK(12);
        int r0 = r6.zzp();
        if ("audio/raw".equals(r5.zzn) == false) goto L9;
        int r7 = zzgd.zzm(r5.zzC, r5.zzA);
        if (r0 != 0) goto L7;
    L8:
        zzfk.zzf("AtomParsers", "Audio sample size mismatch. stsd sample size: " + r7 + ", stsz sample size: " + r0);
        r0 = r7;
        goto L9
    L7:
        if ((r0 % r7) != 0) goto L8;
    L9:
        if (r0 != 0) goto L11;
        r0 = -1;
    L11:
        this.zza = r0;
        this.zzb = r6.zzp();
    }

    @Override // com.google.android.gms.internal.ads.zzajr
    public final int zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzajr
    public final int zzb() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzajr
    public final int zzc() {
        int r0 = this.zza;
        if (r0 == (-1)) goto L5;
        return r0;
    L5:
        return this.zzc.zzp();
    }
}
