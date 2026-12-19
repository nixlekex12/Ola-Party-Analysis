package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class zzesu implements zzexw {
    private final AtomicReference zza;
    private final Clock zzb;
    private final zzexw zzc;
    private final long zzd;

    public zzesu(zzexw r2, long r3, Clock r5) {
        this.zza = new AtomicReference();
        this.zzb = r5;
        this.zzc = r2;
        this.zzd = r3;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final int zza() {
        return 16;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final com.google.common.util.concurrent.m zzb() {
        zzest r0 = (zzest) this.zza.get();
        if (r0 != null) goto L5;
    L6:
        zzexw r1 = this.zzc;
        long r2 = this.zzd;
        Clock r3 = this.zzb;
        zzest r4 = new zzest(r1.zzb(), r2, r3);
        this.zza.set(r4);
        r0 = r4;
    L8:
        return r0.zza;
    L5:
        if (r0.zza() == false) goto L8;
        goto L6
    }
}
