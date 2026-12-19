package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzghl {
    public static final zzghx zza(zzghx r0) throws GeneralSecurityException {
        if (r0 == null) goto L5;
        return r0;
    L5:
        return zzgie.zza(zzb(null).zzaV());
    }

    static final zzgwm zzb(zzghx r3) {
        return ((zzgqm) zzgpl.zzc().zze(null, zzgqm.class)).zzc();
    L4:
        e = move-exception;
        throw new zzgqz("Parsing parameters failed in getProto(). You probably want to call some Tink register function for ".concat("null"), e);
    }
}
