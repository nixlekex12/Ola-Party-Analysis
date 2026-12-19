package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgrt {

    @Nullable
    private zzgsg zza;

    @Nullable
    private zzgzf zzb;

    @Nullable
    private Integer zzc;

    private zzgrt() {
    }

    /* synthetic */ zzgrt(zzgrs r1) {
    }

    public final zzgrt zza(@Nullable Integer r1) {
        this.zzc = r1;
        return this;
    }

    public final zzgrt zzb(zzgzf r1) {
        this.zzb = r1;
        return this;
    }

    public final zzgrt zzc(zzgsg r1) {
        this.zza = r1;
        return this;
    }

    public final zzgrv zzd() throws GeneralSecurityException {
        zzgsg r0 = this.zza;
        if (r0 == null) goto L42;
        zzgzf r1 = this.zzb;
        if (r1 == null) goto L42;
        if (r0.zzc() != r1.zza()) goto L40;
        if (r0.zza() == false) goto L16;
        if (this.zzc != null) goto L16;
        throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
    L16:
        if (this.zza.zza() == true) goto L23;
        if (this.zzc == null) goto L23;
        throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
    L23:
        if (this.zza.zzg() != zzgse.zzd) goto L27;
        zzgze r2 = zzgpm.zza;
    L25:
        zzgze r4 = r2;
        return new zzgrv(this.zza, this.zzb, r4, this.zzc, null);
    L27:
        if (this.zza.zzg() != zzgse.zzc) goto L29;
    L36:
        r2 = zzgpm.zza(this.zzc.intValue());
        goto L25
    L29:
        if (this.zza.zzg() == zzgse.zzb) goto L36;
        if (this.zza.zzg() != zzgse.zza) goto L35;
        r2 = zzgpm.zzb(this.zzc.intValue());
        goto L25
    L35:
        throw new IllegalStateException("Unknown HmacParameters.Variant: ".concat(String.valueOf(this.zza.zzg())));
    L40:
        throw new GeneralSecurityException("Key size mismatch");
    L42:
        throw new GeneralSecurityException("Cannot build without parameters and/or key material");
    }
}
