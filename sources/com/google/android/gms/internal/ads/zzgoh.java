package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgoh {
    private final Map zza;
    private final Map zzb;

    /* synthetic */ zzgoh(Map r1, Map r2, zzgog r3) {
        this.zza = r1;
        this.zzb = r2;
    }

    public static zzgof zza() {
        return new zzgof(null);
    }

    public final Enum zzb(Object r3) throws GeneralSecurityException {
        Enum r0 = (Enum) this.zzb.get(r3);
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new GeneralSecurityException("Unable to convert object enum: ".concat(String.valueOf(r3)));
    }

    public final Object zzc(Enum r3) throws GeneralSecurityException {
        Object r0 = this.zza.get(r3);
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new GeneralSecurityException("Unable to convert proto enum: ".concat(String.valueOf(r3)));
    }
}
