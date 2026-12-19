package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgsc {

    @Nullable
    private Integer zza;

    @Nullable
    private Integer zzb;
    private zzgsd zzc;
    private zzgse zzd;

    private zzgsc() {
        this.zzd = zzgse.zzd;
    }

    /* synthetic */ zzgsc(zzgsb r1) {
        this.zzd = zzgse.zzd;
    }

    public final zzgsc zza(zzgsd r1) {
        this.zzc = r1;
        return this;
    }

    public final zzgsc zzb(int r1) throws GeneralSecurityException {
        this.zza = Integer.valueOf(r1);
        return this;
    }

    public final zzgsc zzc(int r1) throws GeneralSecurityException {
        this.zzb = Integer.valueOf(r1);
        return this;
    }

    public final zzgsc zzd(zzgse r1) {
        this.zzd = r1;
        return this;
    }

    public final zzgsg zze() throws GeneralSecurityException {
        Integer r0 = this.zza;
        if (r0 == null) goto L63;
        if (this.zzb == null) goto L61;
        if (this.zzc == null) goto L59;
        if (this.zzd == null) goto L57;
        if (r0.intValue() < 16) goto L55;
        int r1 = this.zzb.intValue();
        zzgsd r2 = this.zzc;
        if (r1 < 10) goto L53;
        if (r2 != zzgsd.zza) goto L22;
        if (r1 <= 20) goto L47;
        throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 20 bytes for SHA1", new Object[]{Integer.valueOf(r1)}));
    L47:
        return new zzgsg(this.zza.intValue(), this.zzb.intValue(), this.zzd, this.zzc, null);
    L22:
        if (r2 != zzgsd.zzb) goto L29;
        if (r1 <= 28) goto L47;
        throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 28 bytes for SHA224", new Object[]{Integer.valueOf(r1)}));
    L29:
        if (r2 != zzgsd.zzc) goto L36;
        if (r1 <= 32) goto L47;
        throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 32 bytes for SHA256", new Object[]{Integer.valueOf(r1)}));
    L36:
        if (r2 != zzgsd.zzd) goto L43;
        if (r1 <= 48) goto L47;
        throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 48 bytes for SHA384", new Object[]{Integer.valueOf(r1)}));
    L43:
        if (r2 != zzgsd.zze) goto L51;
        if (r1 <= 64) goto L47;
        throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 64 bytes for SHA512", new Object[]{Integer.valueOf(r1)}));
    L51:
        throw new GeneralSecurityException("unknown hash type; must be SHA256, SHA384 or SHA512");
    L53:
        throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; must be at least 10 bytes", new Object[]{Integer.valueOf(r1)}));
    L55:
        throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; must be at least 16 bytes", new Object[]{this.zza}));
    L57:
        throw new GeneralSecurityException("variant is not set");
    L59:
        throw new GeneralSecurityException("hash type is not set");
    L61:
        throw new GeneralSecurityException("tag size is not set");
    L63:
        throw new GeneralSecurityException("key size is not set");
    }
}
