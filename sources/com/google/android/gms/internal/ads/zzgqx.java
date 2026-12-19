package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgqx {
    private final Map zza;
    private final Map zzb;
    private final Map zzc;
    private final Map zzd;

    /* synthetic */ zzgqx(zzgqr r2, zzgqw r3) {
        this.zza = new HashMap(zzgqr.zzf(r2));
        this.zzb = new HashMap(zzgqr.zze(r2));
        this.zzc = new HashMap(zzgqr.zzh(r2));
        this.zzd = new HashMap(zzgqr.zzg(r2));
    }

    static /* bridge */ /* synthetic */ Map zze(zzgqx r0) {
        return r0.zzb;
    }

    static /* bridge */ /* synthetic */ Map zzf(zzgqx r0) {
        return r0.zza;
    }

    static /* bridge */ /* synthetic */ Map zzg(zzgqx r0) {
        return r0.zzd;
    }

    static /* bridge */ /* synthetic */ Map zzh(zzgqx r0) {
        return r0.zzc;
    }

    public final zzghi zza(zzgqq r5, @Nullable zzgic r6) throws GeneralSecurityException {
        zzgqt r0 = new zzgqt(r5.getClass(), r5.zzd(), null);
        if (this.zzb.containsKey(r0) == false) goto L7;
        return ((zzgon) this.zzb.get(r0)).zza(r5, r6);
    L7:
        throw new GeneralSecurityException("No Key Parser for requested key type " + r0.toString() + " available");
    }

    public final zzghx zzb(zzgqq r5) throws GeneralSecurityException {
        zzgqt r0 = new zzgqt(r5.getClass(), r5.zzd(), null);
        if (this.zzd.containsKey(r0) == false) goto L7;
        return ((zzgpq) this.zzd.get(r0)).zza(r5);
    L7:
        throw new GeneralSecurityException("No Parameters Parser for requested key type " + r0.toString() + " available");
    }

    public final zzgqq zzc(zzghi r4, Class r5, @Nullable zzgic r6) throws GeneralSecurityException {
        zzgqv r0 = new zzgqv(r4.getClass(), r5, null);
        if (this.zza.containsKey(r0) == false) goto L7;
        return ((zzgor) this.zza.get(r0)).zza(r4, r6);
    L7:
        throw new GeneralSecurityException("No Key serializer for " + r0.toString() + " available");
    }

    public final zzgqq zzd(zzghx r4, Class r5) throws GeneralSecurityException {
        zzgqv r0 = new zzgqv(r4.getClass(), r5, null);
        if (this.zzc.containsKey(r0) == false) goto L7;
        return ((zzgpu) this.zzc.get(r0)).zza(r4);
    L7:
        throw new GeneralSecurityException("No Key Format serializer for " + r0.toString() + " available");
    }

    public final boolean zzi(zzgqq r4) {
        zzgqt r0 = new zzgqt(r4.getClass(), r4.zzd(), null);
        return this.zzb.containsKey(r0);
    }

    public final boolean zzj(zzgqq r4) {
        zzgqt r0 = new zzgqt(r4.getClass(), r4.zzd(), null);
        return this.zzd.containsKey(r0);
    }
}
