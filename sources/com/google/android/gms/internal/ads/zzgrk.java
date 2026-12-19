package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgrk {

    @Nullable
    private Integer zza;

    @Nullable
    private Integer zzb;
    private zzgrl zzc;

    private zzgrk() {
        this.zzc = zzgrl.zzd;
    }

    /* synthetic */ zzgrk(zzgrj r1) {
        this.zzc = zzgrl.zzd;
    }

    public final zzgrk zza(int r4) throws GeneralSecurityException {
        if (r4 != 16) goto L5;
    L9:
        this.zza = Integer.valueOf(r4);
        return this;
    L5:
        if (r4 == 32) goto L9;
        throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 128-bit and 256-bit AES keys are supported", new Object[]{Integer.valueOf(r4 * 8)}));
    }

    public final zzgrk zzb(int r4) throws GeneralSecurityException {
        if (r4 < 10) goto L9;
        if (r4 > 16) goto L9;
        this.zzb = Integer.valueOf(r4);
        return this;
    L9:
        throw new GeneralSecurityException("Invalid tag size for AesCmacParameters: " + r4);
    }

    public final zzgrk zzc(zzgrl r1) {
        this.zzc = r1;
        return this;
    }

    public final zzgrn zzd() throws GeneralSecurityException {
        Integer r0 = this.zza;
        if (r0 == null) goto L15;
        if (this.zzb == null) goto L13;
        if (this.zzc == null) goto L11;
        return new zzgrn(r0.intValue(), this.zzb.intValue(), this.zzc, null);
    L11:
        throw new GeneralSecurityException("variant not set");
    L13:
        throw new GeneralSecurityException("tag size not set");
    L15:
        throw new GeneralSecurityException("key size not set");
    }
}
