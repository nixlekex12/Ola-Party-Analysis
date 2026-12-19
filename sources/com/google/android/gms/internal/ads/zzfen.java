package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfen implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;
    private final zzhlg zzc;

    public zzfen(zzhlg r1, zzhlg r2, zzhlg r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    public final zzfek zza() {
        Context r0 = (Context) this.zza.zzb();
        zzfiy r1 = (zzfiy) this.zzb.zzb();
        zzfjq r2 = (zzfjq) this.zzc.zzb();
        zzbeg r3 = zzbep.zzgA;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r3)).booleanValue() == false) goto L5;
        zzcbs r4 = com.google.android.gms.ads.internal.zzu.zzo().zzi().zzh();
    L6:
        boolean r5 = false;
        if (r4 != null) goto L9;
    L11:
        zzbeg r6 = zzbep.zzgC;
        if (((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r6)).intValue() <= 0) goto L18;
        zzbeg r7 = zzbep.zzgz;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r7)).booleanValue() == false) goto L16;
        if (r5 == false) goto L18;
    L16:
        zzfdl r8 = new zzfdl();
        zzfjp r9 = r2.zza(zzfjg.zza, r0, r1, new zzfdo(r8));
        zzfea r10 = new zzfea(new zzfdz());
        zzfjc r11 = r9.zza;
        zzgge r12 = zzcci.zza;
        return new zzfdq(r10, new zzfdw(r11, r12), r9.zzb, r9.zza.zza().zzf, r12);
    L18:
        return new zzfdz();
    L9:
        if (r4.zzh() == false) goto L11;
        r5 = true;
        goto L11
    L5:
        r4 = com.google.android.gms.ads.internal.zzu.zzo().zzi().zzi();
        goto L6
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        return zza();
    }
}
