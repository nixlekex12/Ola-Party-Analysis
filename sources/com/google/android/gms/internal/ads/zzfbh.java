package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfbh {
    public static zzexw zza(zzfal r3, zzevw r4, ScheduledExecutorService r5, int r6) {
        zzexw r7 = r3;
        if (r6 != 0) goto L7;
        r7 = r4;
    L7:
        return new zzewe(r7, 0, r5);
    }

    public static zzexw zzb(zzfav r3, ScheduledExecutorService r4) {
        zzbeg r1 = zzbep.zzee;
        return new zzewe(r3, ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).longValue(), r4);
    }

    public static zzexw zzc(zzfbq r3, ScheduledExecutorService r4) {
        return new zzewe(r3, 0, r4);
    }
}
