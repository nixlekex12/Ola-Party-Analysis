package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.common.util.Clock;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcak {
    private final Clock zza;
    private final zzcai zzb;

    zzcak(Clock r1, zzcai r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    public static zzcak zza(Context r0) {
        return zzcav.zzd(r0).zzb();
    }

    public final void zzb(int r2, long r3) {
        this.zzb.zza(r2, r3);
    }

    public final void zzc(com.google.android.gms.ads.internal.client.zzff r4) {
        long r0 = this.zza.currentTimeMillis();
        this.zzb.zza(-1, r0);
    }

    public final void zzd() {
        long r0 = this.zza.currentTimeMillis();
        this.zzb.zza(-1, r0);
    }
}
