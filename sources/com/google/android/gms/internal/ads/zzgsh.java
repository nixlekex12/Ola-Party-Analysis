package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgsh {

    @Deprecated
    static final zzgxq zza = null;

    @Deprecated
    static final zzgxq zzb = null;

    @Deprecated
    static final zzgxq zzc = null;

    static {
        zzgxq r0 = zzgxq.zzc();
        zza = r0;
        zzb = r0;
        zzc = r0;
        zza();     // Catch: GeneralSecurityException -> L5
        return;
    L5:
        e = move-exception;
        throw new ExceptionInInitializerError(e);
    }

    public static void zza() throws GeneralSecurityException {
        zzgsn.zzd();
        zzgrr.zzd();
        zzgsa.zza(true);
        if (zzgod.zzb() == false) goto L5;
        return;
    L5:
        zzgri.zzd(true);
    }
}
