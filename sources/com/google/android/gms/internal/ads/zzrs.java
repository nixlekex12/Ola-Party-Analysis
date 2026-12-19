package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzrs {

    @Nullable
    private Exception zza;
    private long zzb;

    public zzrs(long r1) {
    }

    public final void zza() {
        this.zza = null;
    }

    public final void zzb(Exception r6) throws Exception {
        long r0 = SystemClock.elapsedRealtime();
        if (this.zza != null) goto L6;
        this.zza = r6;
        this.zzb = 100 + r0;
    L6:
        if (r0 < this.zzb) goto L12;
        Exception r1 = this.zza;
        if (r1 == r6) goto L10;
        r1.addSuppressed(r6);
    L10:
        Exception r7 = this.zza;
        this.zza = null;
        throw r7;
    }
}
