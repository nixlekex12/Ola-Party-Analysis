package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzebe implements zzebg {
    private final Map zza;
    private final zzgge zzb;
    private final zzdce zzc;

    public zzebe(Map r1, zzgge r2, zzdce r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    static /* bridge */ /* synthetic */ zzdce zza(zzebe r0) {
        return r0.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzebg
    public final com.google.common.util.concurrent.m zzb(final zzbxu r8) {
        this.zzc.zzdn(r8);
        com.google.common.util.concurrent.m r0 = zzgft.zzg(new zzdzd(3));
        zzbeg r1 = zzbep.zzin;
        String[] r2 = ((String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).split(",");
        int r3 = r2.length;
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L8;
        String r5 = r2[r4];
        final zzhlg r6 = (zzhlg) this.zza.get(r5.trim());
        if (r6 == null) goto L7;
        r0 = zzgft.zzf(r0, zzdzd.class, new zzebc(r6, r8), this.zzb);
    L7:
        r4 = r4 + 1;
        goto L3
    L8:
        zzgft.zzr(r0, new zzebd(this), zzcci.zzf);
        return r0;
    }
}
