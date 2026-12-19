package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgio {

    @Nullable
    private zzgja zza;

    @Nullable
    private zzgzf zzb;

    @Nullable
    private zzgzf zzc;

    @Nullable
    private Integer zzd;

    private zzgio() {
    }

    /* synthetic */ zzgio(zzgin r1) {
    }

    public final zzgio zza(zzgzf r1) {
        this.zzb = r1;
        return this;
    }

    public final zzgio zzb(zzgzf r1) {
        this.zzc = r1;
        return this;
    }

    public final zzgio zzc(@Nullable Integer r1) {
        this.zzd = r1;
        return this;
    }

    public final zzgio zzd(zzgja r1) {
        this.zza = r1;
        return this;
    }

    public final zzgiq zze() throws GeneralSecurityException {
        zzgja r0 = this.zza;
        if (r0 == null) goto L47;
        zzgzf r1 = this.zzb;
        if (r1 == null) goto L45;
        if (this.zzc == null) goto L45;
        if (r0.zzb() != r1.zza()) goto L43;
        if (r0.zzc() != this.zzc.zza()) goto L41;
        if (this.zza.zza() == false) goto L20;
        if (this.zzd != null) goto L20;
        throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
    L20:
        if (this.zza.zza() == true) goto L27;
        if (this.zzd == null) goto L27;
        throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
    L27:
        if (this.zza.zzh() != zzgiy.zzc) goto L31;
        zzgze r2 = zzgpm.zza;
    L29:
        zzgze r5 = r2;
        return new zzgiq(this.zza, this.zzb, this.zzc, r5, this.zzd, null);
    L31:
        if (this.zza.zzh() != zzgiy.zzb) goto L34;
        r2 = zzgpm.zza(this.zzd.intValue());
        goto L29
    L34:
        if (this.zza.zzh() != zzgiy.zza) goto L39;
        r2 = zzgpm.zzb(this.zzd.intValue());
        goto L29
    L39:
        throw new IllegalStateException("Unknown AesCtrHmacAeadParameters.Variant: ".concat(String.valueOf(this.zza.zzh())));
    L41:
        throw new GeneralSecurityException("HMAC key size mismatch");
    L43:
        throw new GeneralSecurityException("AES key size mismatch");
    L45:
        throw new GeneralSecurityException("Cannot build without key material");
    L47:
        throw new GeneralSecurityException("Cannot build without parameters");
    }
}
