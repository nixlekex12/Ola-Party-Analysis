package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgqa {
    private final Map zza;
    private final Map zzb;

    private zzgqa() {
        this.zza = new HashMap();
        this.zzb = new HashMap();
    }

    /* synthetic */ zzgqa(zzgpz r1) {
        this.zza = new HashMap();
        this.zzb = new HashMap();
    }

    /* synthetic */ zzgqa(zzgqe r2, zzgpz r3) {
        this.zza = new HashMap(zzgqe.zzd(r2));
        this.zzb = new HashMap(zzgqe.zze(r2));
    }

    static /* bridge */ /* synthetic */ Map zzc(zzgqa r0) {
        return r0.zza;
    }

    static /* bridge */ /* synthetic */ Map zzd(zzgqa r0) {
        return r0.zzb;
    }

    public final zzgqa zza(zzgpy r5) throws GeneralSecurityException {
        if (r5 == null) goto L15;
        zzgqc r0 = new zzgqc(r5.zzc(), r5.zzd(), null);
        if (this.zza.containsKey(r0) == false) goto L12;
        zzgpy r1 = (zzgpy) this.zza.get(r0);
        if (r1.equals(r5) == false) goto L11;
        if (r5.equals(r1) == false) goto L11;
    L13:
        return this;
    L11:
        throw new GeneralSecurityException("Attempt to register non-equal PrimitiveConstructor object for already existing object of type: ".concat(r0.toString()));
    L12:
        this.zza.put(r0, r5);
        goto L13
    L15:
        throw new NullPointerException("primitive constructor must be non-null");
    }

    public final zzgqa zzb(zzghy r4) throws GeneralSecurityException {
        Map r0 = this.zzb;
        Class r1 = r4.zzb();
        if (r0.containsKey(r1) == false) goto L11;
        zzghy r2 = (zzghy) this.zzb.get(r1);
        if (r2.equals(r4) == false) goto L10;
        if (r4.equals(r2) == false) goto L10;
    L12:
        return this;
    L10:
        throw new GeneralSecurityException("Attempt to register non-equal PrimitiveWrapper object or input class object for already existing object of type".concat(r1.toString()));
    L11:
        this.zzb.put(r1, r4);
        goto L12
    }
}
