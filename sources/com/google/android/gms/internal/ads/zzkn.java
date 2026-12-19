package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.metrics.LogSessionId;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes3.dex */
@RequiresApi
final class zzkn {
    @DoNotInline
    public static zzpj zza(Context r0, zzkw r1, boolean r2, String r3) {
        zzpf r4 = zzpf.zzb(r0);
        if (r4 != null) goto L6;
        zzfk.zzf("ExoPlayerImpl", "MediaMetricsService unavailable.");
        return new zzpj(LogSessionId.LOG_SESSION_ID_NONE, r3);
    L6:
        if (r2 == false) goto L9;
        r1.zzz(r4);
    L9:
        return new zzpj(r4.zza(), r3);
    }
}
