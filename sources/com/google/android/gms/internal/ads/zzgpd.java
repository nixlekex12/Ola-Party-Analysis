package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgpd {
    private static final zzgpd zza = null;
    private final Map zzb;

    static {
        zza = new zzgpd();
    }

    public zzgpd() {
        this.zzb = new HashMap();
    }

    public static zzgpd zza() {
        return zza;
    }

    public final synchronized void zzb(zzgpc r2, Class r3) throws GeneralSecurityException {
        monitor-enter(this);
        zzgpc r0 = (zzgpc) this.zzb.get(r3);     // Catch: Throwable -> L13
        if (r0 != null) goto L6;
    L10:
        this.zzb.put(r3, r2);     // Catch: Throwable -> L13
        monitor-exit(this);
        return;
    L6:
        if (r0.equals(r2) == true) goto L10;
        throw new GeneralSecurityException("Different key creator for parameters class already inserted");     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        throw th;
    }
}
