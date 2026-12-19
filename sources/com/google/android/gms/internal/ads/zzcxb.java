package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcxb implements zzhkp {
    private final zzcxa zza;
    private final zzhlg zzb;
    private final zzhlg zzc;

    public zzcxb(zzcxa r1, zzhlg r2, zzhlg r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new com.google.android.gms.ads.internal.zzb((Context) this.zzb.zzb(), (zzcaf) this.zzc.zzb(), null);
    }
}
