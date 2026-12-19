package com.google.android.gms.internal.ads;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcjk implements zzhkp {
    private final zzcjg zza;

    public zzcjk(zzcjg r1) {
        this.zza = r1;
    }

    public final WeakReference zza() {
        WeakReference r0 = this.zza.zzg();
        zzhkx.zzb(r0);
        return r0;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* synthetic */ Object zzb() {
        WeakReference r0 = this.zza.zzg();
        zzhkx.zzb(r0);
        return r0;
    }
}
