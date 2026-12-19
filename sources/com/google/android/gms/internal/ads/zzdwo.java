package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdwo implements zzdwc {
    private final long zza;
    private final zzepk zzb;

    zzdwo(long r1, Context r3, zzdwh r4, zzcjd r5, String r6) {
        this.zza = r1;
        zzfey r2 = r5.zzv();
        r2.zzc(r3);
        r2.zza(new com.google.android.gms.ads.internal.client.zzq());
        r2.zzb(r6);
        zzepk r7 = r2.zzd().zza();
        this.zzb = r7;
        r7.zzD(new zzdwn(this, r4));
    }

    static /* bridge */ /* synthetic */ long zzd(zzdwo r2) {
        return r2.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzdwc
    public final void zza() {
        this.zzb.zzx();
    }

    @Override // com.google.android.gms.internal.ads.zzdwc
    public final void zzb(com.google.android.gms.ads.internal.client.zzl r2) {
        this.zzb.zzab(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzdwc
    public final void zzc() {
        this.zzb.zzW(ObjectWrapper.wrap(null));
    }
}
