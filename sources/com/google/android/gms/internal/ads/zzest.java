package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;

/* JADX INFO: loaded from: classes3.dex */
final class zzest {
    public final com.google.common.util.concurrent.m zza;
    private final long zzb;
    private final Clock zzc;

    public zzest(com.google.common.util.concurrent.m r3, long r4, Clock r6) {
        this.zza = r3;
        this.zzc = r6;
        this.zzb = r6.elapsedRealtime() + r4;
    }

    public final boolean zza() {
        Clock r0 = this.zzc;
        if (this.zzb >= r0.elapsedRealtime()) goto L6;
        return true;
    L6:
        return false;
    }
}
