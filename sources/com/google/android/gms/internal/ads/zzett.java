package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public final class zzett implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;

    public zzett(zzhlg r1, zzhlg r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzeut r0 = ((zzeuv) this.zza).zza();
        Context r1 = ((zzcjj) this.zzb).zza();
        zzbeg r2 = zzbep.zzlr;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r2)).booleanValue() == false) goto L7;
        com.google.android.gms.ads.internal.zzu.zzp();
        if (com.google.android.gms.ads.internal.util.zzt.zzB(r1) == false) goto L7;
        zzgbh r3 = zzgbh.zzo(r0);
    L8:
        zzhkx.zzb(r3);
        return r3;
    L7:
        r3 = zzgbh.zzn();
        goto L8
    }
}
