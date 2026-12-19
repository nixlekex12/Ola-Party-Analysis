package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhlc {
    private final List zza;
    private final List zzb;

    /* synthetic */ zzhlc(int r1, int r2, zzhlb r3) {
        this.zza = zzhkm.zzc(r1);
        this.zzb = zzhkm.zzc(r2);
    }

    public final zzhlc zza(zzhky r2) {
        this.zzb.add(r2);
        return this;
    }

    public final zzhlc zzb(zzhky r2) {
        this.zza.add(r2);
        return this;
    }

    public final zzhld zzc() {
        return new zzhld(this.zza, this.zzb, null);
    }
}
