package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgkj {

    @Nullable
    private Integer zza;
    private zzgkk zzb;

    private zzgkj() {
        this.zzb = zzgkk.zzc;
    }

    /* synthetic */ zzgkj(zzgki r1) {
        this.zzb = zzgkk.zzc;
    }

    public final zzgkj zza(int r4) throws GeneralSecurityException {
        if (r4 != 16) goto L5;
    L9:
        this.zza = Integer.valueOf(r4);
        return this;
    L5:
        if (r4 == 32) goto L9;
        throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte and 32-byte AES keys are supported", new Object[]{Integer.valueOf(r4)}));
    }

    public final zzgkj zzb(zzgkk r1) {
        this.zzb = r1;
        return this;
    }

    public final zzgkm zzc() throws GeneralSecurityException {
        Integer r0 = this.zza;
        if (r0 == null) goto L11;
        if (this.zzb == null) goto L9;
        return new zzgkm(r0.intValue(), this.zzb, null);
    L9:
        throw new GeneralSecurityException("Variant is not set");
    L11:
        throw new GeneralSecurityException("Key size is not set");
    }
}
