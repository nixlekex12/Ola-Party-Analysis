package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgla extends zzgih {
    private final zzglc zza;
    private final zzgze zzb;

    @Nullable
    private final Integer zzc;

    private zzgla(zzglc r1, zzgze r2, @Nullable Integer r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    public static zzgla zza(zzglc r2, @Nullable Integer r3) throws GeneralSecurityException {
        if (r2.zzb() != zzglb.zza) goto L9;
        if (r3 == null) goto L7;
        zzgze r0 = zzgze.zzb(ByteBuffer.allocate(5).put((byte) 1).putInt(r3.intValue()).array());
    L13:
        return new zzgla(r2, r0, r3);
    L7:
        throw new GeneralSecurityException("For given Variant TINK the value of idRequirement must be non-null");
    L9:
        if (r2.zzb() != zzglb.zzb) goto L17;
        if (r3 != null) goto L15;
        r0 = zzgze.zzb(new byte[0]);
        goto L13
    L15:
        throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
    L17:
        throw new GeneralSecurityException("Unknown Variant: ".concat(r2.zzb().toString()));
    }

    public final zzglc zzb() {
        return this.zza;
    }

    public final zzgze zzc() {
        return this.zzb;
    }

    public final Integer zzd() {
        return this.zzc;
    }
}
