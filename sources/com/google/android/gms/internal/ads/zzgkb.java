package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgkb {

    @Nullable
    private zzgkm zza;

    @Nullable
    private zzgzf zzb;

    @Nullable
    private Integer zzc;

    private zzgkb() {
    }

    /* synthetic */ zzgkb(zzgka r1) {
    }

    public final zzgkb zza(@Nullable Integer r1) {
        this.zzc = r1;
        return this;
    }

    public final zzgkb zzb(zzgzf r1) {
        this.zzb = r1;
        return this;
    }

    public final zzgkb zzc(zzgkm r1) {
        this.zza = r1;
        return this;
    }

    public final zzgkd zzd() throws GeneralSecurityException {
        zzgkm r0 = this.zza;
        if (r0 == null) goto L39;
        zzgzf r1 = this.zzb;
        if (r1 == null) goto L39;
        if (r0.zzb() != r1.zza()) goto L37;
        if (r0.zza() == false) goto L16;
        if (this.zzc != null) goto L16;
        throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
    L16:
        if (this.zza.zza() == true) goto L23;
        if (this.zzc == null) goto L23;
        throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
    L23:
        if (this.zza.zzd() != zzgkk.zzc) goto L27;
        zzgze r2 = zzgpm.zza;
    L25:
        zzgze r4 = r2;
        return new zzgkd(this.zza, this.zzb, r4, this.zzc, null);
    L27:
        if (this.zza.zzd() != zzgkk.zzb) goto L30;
        r2 = zzgpm.zza(this.zzc.intValue());
        goto L25
    L30:
        if (this.zza.zzd() != zzgkk.zza) goto L35;
        r2 = zzgpm.zzb(this.zzc.intValue());
        goto L25
    L35:
        throw new IllegalStateException("Unknown AesGcmSivParameters.Variant: ".concat(String.valueOf(this.zza.zzd())));
    L37:
        throw new GeneralSecurityException("Key size mismatch");
    L39:
        throw new GeneralSecurityException("Cannot build without parameters and/or key material");
    }
}
