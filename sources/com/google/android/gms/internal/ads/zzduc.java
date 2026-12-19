package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.Collections;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class zzduc implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;
    private final zzhlg zzc;
    private final zzhlg zzd;

    public zzduc(zzhlg r1, zzhlg r2, zzhlg r3, zzhlg r4) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        final String r0 = (String) this.zza.zzb();
        Context r1 = ((zzcjj) this.zzb).zza();
        zzgge r2 = zzcci.zza;
        zzhkx.zzb(r2);
        Map r3 = ((zzhkt) this.zzd).zzd();
        zzbeg r4 = zzbep.zzeT;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r4)).booleanValue() == false) goto L5;
        zzbdm r5 = new zzbdm(new zzbdu(r1));
        r5.zzc(new zzdud(r0));
        Set r6 = Collections.singleton(new zzdha(new zzduf(r5, r3), r2));
    L6:
        zzhkx.zzb(r6);
        return r6;
    L5:
        r6 = Collections.emptySet();
        goto L6
    }
}
