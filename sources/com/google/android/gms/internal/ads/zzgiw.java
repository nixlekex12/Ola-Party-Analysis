package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgiw {

    @Nullable
    private Integer zza;

    @Nullable
    private Integer zzb;

    @Nullable
    private Integer zzc;

    @Nullable
    private Integer zzd;
    private zzgix zze;
    private zzgiy zzf;

    private zzgiw() {
        this.zzf = zzgiy.zzc;
    }

    /* synthetic */ zzgiw(zzgiv r1) {
        this.zzf = zzgiy.zzc;
    }

    public final zzgiw zza(int r4) throws GeneralSecurityException {
        if (r4 != 16) goto L5;
    L11:
        this.zza = Integer.valueOf(r4);
        return this;
    L5:
        if (r4 == 24) goto L11;
        if (r4 == 32) goto L11;
        throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", new Object[]{Integer.valueOf(r4)}));
    }

    public final zzgiw zzb(zzgix r1) {
        this.zze = r1;
        return this;
    }

    public final zzgiw zzc(int r4) throws GeneralSecurityException {
        if (r4 < 16) goto L7;
        this.zzb = Integer.valueOf(r4);
        return this;
    L7:
        throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; HMAC key must be at least 16 bytes", new Object[]{Integer.valueOf(r4)}));
    }

    public final zzgiw zzd(int r4) throws GeneralSecurityException {
        if (r4 < 12) goto L9;
        if (r4 > 16) goto L9;
        this.zzc = Integer.valueOf(r4);
        return this;
    L9:
        throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d; IV size must be between 12 and 16 bytes", new Object[]{Integer.valueOf(r4)}));
    }

    public final zzgiw zze(int r4) throws GeneralSecurityException {
        if (r4 < 10) goto L7;
        this.zzd = Integer.valueOf(r4);
        return this;
    L7:
        throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; must be at least 10 bytes", new Object[]{Integer.valueOf(r4)}));
    }

    public final zzgiw zzf(zzgiy r1) {
        this.zzf = r1;
        return this;
    }

    public final zzgja zzg() throws GeneralSecurityException {
        if (this.zza == null) goto L63;
        if (this.zzb == null) goto L61;
        if (this.zzc == null) goto L59;
        Integer r0 = this.zzd;
        if (r0 == null) goto L57;
        if (this.zze == null) goto L55;
        if (this.zzf == null) goto L53;
        int r1 = r0.intValue();
        zzgix r2 = this.zze;
        if (r2 != zzgix.zza) goto L22;
        if (r1 <= 20) goto L47;
        throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 20 bytes for SHA1", new Object[]{Integer.valueOf(r1)}));
    L47:
        return new zzgja(this.zza.intValue(), this.zzb.intValue(), this.zzc.intValue(), this.zzd.intValue(), this.zzf, this.zze, null);
    L22:
        if (r2 != zzgix.zzb) goto L29;
        if (r1 <= 28) goto L47;
        throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 28 bytes for SHA224", new Object[]{Integer.valueOf(r1)}));
    L29:
        if (r2 != zzgix.zzc) goto L36;
        if (r1 <= 32) goto L47;
        throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 32 bytes for SHA256", new Object[]{Integer.valueOf(r1)}));
    L36:
        if (r2 != zzgix.zzd) goto L43;
        if (r1 <= 48) goto L47;
        throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 48 bytes for SHA384", new Object[]{Integer.valueOf(r1)}));
    L43:
        if (r2 != zzgix.zze) goto L51;
        if (r1 <= 64) goto L47;
        throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 64 bytes for SHA512", new Object[]{Integer.valueOf(r1)}));
    L51:
        throw new GeneralSecurityException("unknown hash type; must be SHA1, SHA224, SHA256, SHA384 or SHA512");
    L53:
        throw new GeneralSecurityException("variant is not set");
    L55:
        throw new GeneralSecurityException("hash type is not set");
    L57:
        throw new GeneralSecurityException("tag size is not set");
    L59:
        throw new GeneralSecurityException("iv size is not set");
    L61:
        throw new GeneralSecurityException("HMAC key size is not set");
    L63:
        throw new GeneralSecurityException("AES key size is not set");
    }
}
