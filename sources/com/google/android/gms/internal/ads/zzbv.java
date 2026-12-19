package com.google.android.gms.internal.ads;

import java.util.HashSet;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbv {
    private static final HashSet zza = null;
    private static String zzb;

    static {
        zza = new HashSet();
        zzb = "media3.common";
    }

    public static synchronized String zza() {
        monitor-enter(zzbv.class);
        String r1 = zzb;     // Catch: Throwable -> L7
        monitor-exit(zzbv.class);
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    public static synchronized void zzb(String r3) {
        monitor-enter(zzbv.class);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (zza.add(r3) == false) goto L9;
        zzb = zzb + ", " + r3;     // Catch: Throwable -> L11
        monitor-exit(zzbv.class);
        return;
    L9:
        monitor-exit(zzbv.class);
    }
}
