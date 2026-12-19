package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.HashSet;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdky implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;

    public zzdky(zzhlg r1, zzhlg r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        Context r0 = (Context) this.zza.zzb();
        zzfgt r1 = ((zzcvg) this.zzb).zza();
        return new zzdhc(r0, new HashSet(), r1);
    }
}
