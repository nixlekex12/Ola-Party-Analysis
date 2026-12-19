package com.google.android.gms.ads.nonagon.signalgeneration;

import com.google.android.gms.internal.ads.zzbxu;
import com.google.android.gms.internal.ads.zzeac;
import com.google.android.gms.internal.ads.zzgfa;
import com.google.android.gms.internal.ads.zzgft;
import com.google.common.util.concurrent.m;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class zzav implements zzgfa {
    private final Executor zza;
    private final zzeac zzb;

    public zzav(Executor r1, zzeac r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzgfa
    public final /* bridge */ /* synthetic */ m zza(Object r3) throws Exception {
        final zzbxu r4 = (zzbxu) r3;
        return zzgft.zzn(this.zzb.zzc(r4), new zzau(r4), this.zza);
    }
}
