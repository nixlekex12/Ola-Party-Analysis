package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgqe {
    private final Map zza;
    private final Map zzb;

    /* synthetic */ zzgqe(zzgqa r2, zzgqd r3) {
        this.zza = new HashMap(zzgqa.zzc(r2));
        this.zzb = new HashMap(zzgqa.zzd(r2));
    }

    static /* bridge */ /* synthetic */ Map zzd(zzgqe r0) {
        return r0.zza;
    }

    static /* bridge */ /* synthetic */ Map zze(zzgqe r0) {
        return r0.zzb;
    }

    public final Class zza(Class r4) throws GeneralSecurityException {
        if (this.zzb.containsKey(r4) == false) goto L7;
        return ((zzghy) this.zzb.get(r4)).zza();
    L7:
        throw new GeneralSecurityException("No input primitive class for " + r4.toString() + " available");
    }

    public final Object zzb(zzghi r4, Class r5) throws GeneralSecurityException {
        zzgqc r0 = new zzgqc(r4.getClass(), r5, null);
        if (this.zza.containsKey(r0) == false) goto L7;
        return ((zzgpy) this.zza.get(r0)).zza(r4);
    L7:
        throw new GeneralSecurityException("No PrimitiveConstructor for " + r0.toString() + " available");
    }

    public final Object zzc(zzgqk r3, Class r4) throws GeneralSecurityException {
        if (this.zzb.containsKey(r4) == false) goto L13;
        zzghy r5 = (zzghy) this.zzb.get(r4);
        if (r3.zzd().equals(r5.zza()) == false) goto L11;
        if (r5.zza().equals(r3.zzd()) == false) goto L11;
        return r5.zzc(r3);
    L11:
        throw new GeneralSecurityException("Input primitive type of the wrapper doesn't match the type of primitives in the provided PrimitiveSet");
    L13:
        throw new GeneralSecurityException("No wrapper found for ".concat(r4.toString()));
    }
}
