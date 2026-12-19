package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class zzms {
    private final zzjq zza;

    @Deprecated
    public zzms(Context r2, zzcgn r3) {
        this.zza = new zzjq(r2, r3);
    }

    @Deprecated
    public final zzms zza(final zzlk r3) {
        zzjq r0 = this.zza;
        zzeq.zzf(!r0.zzq);
        r3.getClass();
        r0.zzf = new zzji(r3);
        return this;
    }

    @Deprecated
    public final zzms zzb(final zzzm r3) {
        zzjq r0 = this.zza;
        zzeq.zzf(!r0.zzq);
        r3.getClass();
        r0.zze = new zzjp(r3);
        return this;
    }

    @Deprecated
    public final zzmt zzc() {
        zzjq r0 = this.zza;
        zzeq.zzf(!r0.zzq);
        r0.zzq = true;
        return new zzmt(r0);
    }
}
