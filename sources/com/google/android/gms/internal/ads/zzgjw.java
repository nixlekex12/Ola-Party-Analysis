package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgjw {

    @Nullable
    private Integer zza;

    @Nullable
    private Integer zzb;

    @Nullable
    private Integer zzc;
    private zzgjx zzd;

    private zzgjw() {
        this.zzd = zzgjx.zzc;
    }

    /* synthetic */ zzgjw(zzgjv r1) {
        this.zzd = zzgjx.zzc;
    }

    public final zzgjw zza(int r1) throws GeneralSecurityException {
        this.zzb = 12;
        return this;
    }

    public final zzgjw zzb(int r4) throws GeneralSecurityException {
        if (r4 != 16) goto L5;
    L11:
        this.zza = Integer.valueOf(r4);
        return this;
    L5:
        if (r4 == 24) goto L11;
        if (r4 == 32) goto L11;
        throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", new Object[]{Integer.valueOf(r4)}));
    }

    public final zzgjw zzc(int r1) throws GeneralSecurityException {
        this.zzc = 16;
        return this;
    }

    public final zzgjw zzd(zzgjx r1) {
        this.zzd = r1;
        return this;
    }

    public final zzgjz zze() throws GeneralSecurityException {
        Integer r0 = this.zza;
        if (r0 == null) goto L19;
        if (this.zzd == null) goto L17;
        if (this.zzb == null) goto L15;
        if (this.zzc == null) goto L13;
        int r3 = r0.intValue();
        this.zzb.intValue();
        this.zzc.intValue();
        return new zzgjz(r3, 12, 16, this.zzd, null);
    L13:
        throw new GeneralSecurityException("Tag size is not set");
    L15:
        throw new GeneralSecurityException("IV size is not set");
    L17:
        throw new GeneralSecurityException("Variant is not set");
    L19:
        throw new GeneralSecurityException("Key size is not set");
    }
}
