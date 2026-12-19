package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhi implements zzha {
    private final Context zza;
    private final zzha zzb;

    public zzhi(Context r2) {
        zzhk r0 = new zzhk();
        this.zza = r2.getApplicationContext();
        this.zzb = r0;
    }

    @Override // com.google.android.gms.internal.ads.zzha
    public final /* bridge */ /* synthetic */ zzhb zza() {
        zzhp r1 = ((zzhk) this.zzb).zzg();
        return new zzhj(this.zza, r1);
    }
}
