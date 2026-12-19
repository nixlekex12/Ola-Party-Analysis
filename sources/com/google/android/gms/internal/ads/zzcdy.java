package com.google.android.gms.internal.ads;

import android.graphics.SurfaceTexture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcdy {
    private final long zza;
    private long zzb;
    private boolean zzc;

    zzcdy() {
        TimeUnit r0 = TimeUnit.MILLISECONDS;
        zzbeg r1 = zzbep.zzD;
        this.zza = r0.toNanos(((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).longValue());
        this.zzc = true;
    }

    public final void zza(SurfaceTexture r7, final zzcdj r8) {
        if (r8 == null) goto L12;
        long r0 = r7.getTimestamp();
        if (this.zzc == true) goto L10;
        long r2 = r0 - this.zzb;
        long r4 = this.zza;
        if (Math.abs(r2) >= r4) goto L10;
        return;
    L10:
        this.zzc = false;
        this.zzb = r0;
        com.google.android.gms.ads.internal.util.zzt.zza.post(new zzcdx(r8));
        return;
    }

    public final void zzb() {
        this.zzc = true;
    }
}
