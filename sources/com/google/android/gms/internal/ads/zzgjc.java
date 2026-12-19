package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgjc {

    @Nullable
    private zzgjm zza;

    @Nullable
    private zzgzf zzb;

    @Nullable
    private Integer zzc;

    private zzgjc() {
    }

    /* synthetic */ zzgjc(zzgjb r1) {
    }

    public final zzgjc zza(@Nullable Integer r1) {
        this.zzc = r1;
        return this;
    }

    public final zzgjc zzb(zzgzf r1) {
        this.zzb = r1;
        return this;
    }

    public final zzgjc zzc(zzgjm r1) {
        this.zza = r1;
        return this;
    }

    public final zzgje zzd() throws GeneralSecurityException {
        zzgjm r0 = this.zza;
        if (r0 == null) goto L39;
        zzgzf r1 = this.zzb;
        if (r1 == null) goto L39;
        if (r0.zzc() != r1.zza()) goto L37;
        if (r0.zza() == false) goto L16;
        if (this.zzc != null) goto L16;
        throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
    L16:
        if (this.zza.zza() == true) goto L23;
        if (this.zzc == null) goto L23;
        throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
    L23:
        if (this.zza.zze() != zzgjk.zzc) goto L27;
        zzgze r2 = zzgpm.zza;
    L25:
        zzgze r4 = r2;
        return new zzgje(this.zza, this.zzb, r4, this.zzc, null);
    L27:
        if (this.zza.zze() != zzgjk.zzb) goto L30;
        r2 = zzgpm.zza(this.zzc.intValue());
        goto L25
    L30:
        if (this.zza.zze() != zzgjk.zza) goto L35;
        r2 = zzgpm.zzb(this.zzc.intValue());
        goto L25
    L35:
        throw new IllegalStateException("Unknown AesEaxParameters.Variant: ".concat(String.valueOf(this.zza.zze())));
    L37:
        throw new GeneralSecurityException("Key size mismatch");
    L39:
        throw new GeneralSecurityException("Cannot build without parameters and/or key material");
    }
}
