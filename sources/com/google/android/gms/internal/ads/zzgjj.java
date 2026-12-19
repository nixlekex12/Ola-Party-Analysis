package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgjj {

    @Nullable
    private Integer zza;

    @Nullable
    private Integer zzb;

    @Nullable
    private Integer zzc;
    private zzgjk zzd;

    private zzgjj() {
        this.zzd = zzgjk.zzc;
    }

    /* synthetic */ zzgjj(zzgji r1) {
        this.zzd = zzgjk.zzc;
    }

    public final zzgjj zza(int r4) throws GeneralSecurityException {
        if (r4 != 12) goto L5;
    L9:
        this.zzb = Integer.valueOf(r4);
        return this;
    L5:
        if (r4 == 16) goto L9;
        throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d; acceptable values have 12 or 16 bytes", new Object[]{Integer.valueOf(r4)}));
    }

    public final zzgjj zzb(int r4) throws GeneralSecurityException {
        if (r4 != 16) goto L5;
    L11:
        this.zza = Integer.valueOf(r4);
        return this;
    L5:
        if (r4 == 24) goto L11;
        if (r4 == 32) goto L11;
        throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", new Object[]{Integer.valueOf(r4)}));
    }

    public final zzgjj zzc(int r1) throws GeneralSecurityException {
        this.zzc = 16;
        return this;
    }

    public final zzgjj zzd(zzgjk r1) {
        this.zzd = r1;
        return this;
    }

    public final zzgjm zze() throws GeneralSecurityException {
        Integer r0 = this.zza;
        if (r0 == null) goto L19;
        if (this.zzb == null) goto L17;
        if (this.zzd == null) goto L15;
        if (this.zzc == null) goto L13;
        int r3 = r0.intValue();
        int r4 = this.zzb.intValue();
        this.zzc.intValue();
        return new zzgjm(r3, r4, 16, this.zzd, null);
    L13:
        throw new GeneralSecurityException("Tag size is not set");
    L15:
        throw new GeneralSecurityException("Variant is not set");
    L17:
        throw new GeneralSecurityException("IV size is not set");
    L19:
        throw new GeneralSecurityException("Key size is not set");
    }
}
