package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgkn extends zzgih {
    private final zzgks zza;
    private final zzgzf zzb;
    private final zzgze zzc;

    @Nullable
    private final Integer zzd;

    private zzgkn(zzgks r1, zzgzf r2, zzgze r3, @Nullable Integer r4) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
    }

    public static zzgkn zza(zzgkr r3, zzgzf r4, @Nullable Integer r5) throws GeneralSecurityException {
        zzgkr r0 = zzgkr.zzc;
        if (r3 == r0) goto L8;
        if (r5 != null) goto L8;
        throw new GeneralSecurityException("For given Variant " + r3.toString() + " the value of idRequirement must be non-null");
    L8:
        if (r3 != r0) goto L14;
        if (r5 == null) goto L14;
        throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
    L14:
        if (r4.zza() != 32) goto L29;
        zzgks r6 = zzgks.zzc(r3);
        if (r6.zzb() != r0) goto L19;
        zzgze r1 = zzgpm.zza;
    L25:
        return new zzgkn(r6, r4, r1, r5);
    L19:
        if (r6.zzb() != zzgkr.zzb) goto L22;
        r1 = zzgpm.zza(r5.intValue());
        goto L25
    L22:
        if (r6.zzb() != zzgkr.zza) goto L27;
        r1 = zzgpm.zzb(r5.intValue());
        goto L25
    L27:
        throw new IllegalStateException("Unknown Variant: ".concat(r6.zzb().toString()));
    L29:
        throw new GeneralSecurityException("ChaCha20Poly1305 key must be constructed with key of length 32 bytes, not " + r4.zza());
    }

    public final zzgks zzb() {
        return this.zza;
    }

    public final zzgze zzc() {
        return this.zzc;
    }

    public final zzgzf zzd() {
        return this.zzb;
    }

    @Nullable
    public final Integer zze() {
        return this.zzd;
    }
}
