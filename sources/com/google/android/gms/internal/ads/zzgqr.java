package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgqr {
    private final Map zza;
    private final Map zzb;
    private final Map zzc;
    private final Map zzd;

    public zzgqr() {
        this.zza = new HashMap();
        this.zzb = new HashMap();
        this.zzc = new HashMap();
        this.zzd = new HashMap();
    }

    public zzgqr(zzgqx r3) {
        this.zza = new HashMap(zzgqx.zzf(r3));
        this.zzb = new HashMap(zzgqx.zze(r3));
        this.zzc = new HashMap(zzgqx.zzh(r3));
        this.zzd = new HashMap(zzgqx.zzg(r3));
    }

    static /* bridge */ /* synthetic */ Map zze(zzgqr r0) {
        return r0.zzb;
    }

    static /* bridge */ /* synthetic */ Map zzf(zzgqr r0) {
        return r0.zza;
    }

    static /* bridge */ /* synthetic */ Map zzg(zzgqr r0) {
        return r0.zzd;
    }

    static /* bridge */ /* synthetic */ Map zzh(zzgqr r0) {
        return r0.zzc;
    }

    public final zzgqr zza(zzgon r5) throws GeneralSecurityException {
        zzgqt r0 = new zzgqt(r5.zzd(), r5.zzc(), null);
        if (this.zzb.containsKey(r0) == false) goto L11;
        zzgon r1 = (zzgon) this.zzb.get(r0);
        if (r1.equals(r5) == false) goto L10;
        if (r5.equals(r1) == false) goto L10;
    L12:
        return this;
    L10:
        throw new GeneralSecurityException("Attempt to register non-equal parser for already existing object of type: ".concat(r0.toString()));
    L11:
        this.zzb.put(r0, r5);
        goto L12
    }

    public final zzgqr zzb(zzgor r5) throws GeneralSecurityException {
        zzgqv r0 = new zzgqv(r5.zzc(), r5.zzd(), null);
        if (this.zza.containsKey(r0) == false) goto L11;
        zzgor r1 = (zzgor) this.zza.get(r0);
        if (r1.equals(r5) == false) goto L10;
        if (r5.equals(r1) == false) goto L10;
    L12:
        return this;
    L10:
        throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: ".concat(r0.toString()));
    L11:
        this.zza.put(r0, r5);
        goto L12
    }

    public final zzgqr zzc(zzgpq r5) throws GeneralSecurityException {
        zzgqt r0 = new zzgqt(r5.zzd(), r5.zzc(), null);
        if (this.zzd.containsKey(r0) == false) goto L11;
        zzgpq r1 = (zzgpq) this.zzd.get(r0);
        if (r1.equals(r5) == false) goto L10;
        if (r5.equals(r1) == false) goto L10;
    L12:
        return this;
    L10:
        throw new GeneralSecurityException("Attempt to register non-equal parser for already existing object of type: ".concat(r0.toString()));
    L11:
        this.zzd.put(r0, r5);
        goto L12
    }

    public final zzgqr zzd(zzgpu r5) throws GeneralSecurityException {
        zzgqv r0 = new zzgqv(r5.zzc(), r5.zzd(), null);
        if (this.zzc.containsKey(r0) == false) goto L11;
        zzgpu r1 = (zzgpu) this.zzc.get(r0);
        if (r1.equals(r5) == false) goto L10;
        if (r5.equals(r1) == false) goto L10;
    L12:
        return this;
    L10:
        throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: ".concat(r0.toString()));
    L11:
        this.zzc.put(r0, r5);
        goto L12
    }
}
