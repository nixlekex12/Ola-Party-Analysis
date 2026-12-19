package com.google.android.gms.internal.ads;

import android.media.metrics.LogSessionId;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes3.dex */
@RequiresApi
final class zzpi {
    public static final zzpi zza = null;
    public final LogSessionId zzb;

    static {
        zza = new zzpi(LogSessionId.LOG_SESSION_ID_NONE);
    }

    public zzpi(LogSessionId r1) {
        this.zzb = r1;
    }
}
