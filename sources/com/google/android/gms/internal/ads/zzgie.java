package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgie {
    public static zzghx zza(byte[] r2) throws GeneralSecurityException {
        zzgwm r3 = zzgwm.zzf(r2, zzhay.zza());     // Catch: IOException -> L8
        zzgpl r0 = zzgpl.zzc();
        zzgqm r4 = zzgqm.zza(r3);
        if (r0.zzk(r4) == true) goto L7;
        return new zzgov(r4);
    L7:
        return r0.zzb(r4);
    L8:
        e = move-exception;
        throw new GeneralSecurityException("Failed to parse proto", e);
    }

    public static byte[] zzb(zzghx r2) throws GeneralSecurityException {
        return ((zzgqm) zzgpl.zzc().zze(r2, zzgqm.class)).zzc().zzaV();
    }
}
