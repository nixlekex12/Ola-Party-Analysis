package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzglk {

    @Nullable
    private zzglm zza;

    @Nullable
    private String zzb;

    @Nullable
    private zzgll zzc;

    @Nullable
    private zzgii zzd;

    private zzglk() {
        throw null;
    }

    /* synthetic */ zzglk(zzglj r1) {
    }

    public final zzglk zza(zzgii r1) {
        this.zzd = r1;
        return this;
    }

    public final zzglk zzb(zzgll r1) {
        this.zzc = r1;
        return this;
    }

    public final zzglk zzc(String r1) {
        this.zzb = r1;
        return this;
    }

    public final zzglk zzd(zzglm r1) {
        this.zza = r1;
        return this;
    }

    public final zzglo zze() throws GeneralSecurityException {
        if (this.zza != null) goto L6;
        this.zza = zzglm.zzb;
    L6:
        if (this.zzb == null) goto L48;
        zzgll r0 = this.zzc;
        if (r0 == null) goto L46;
        zzgii r1 = this.zzd;
        if (r1 == null) goto L44;
        if (r1.zza() == true) goto L42;
        if (r0.equals(zzgll.zza) == false) goto L18;
        if ((r1 instanceof zzgjz) == false) goto L18;
    L38:
        return new zzglo(this.zza, this.zzb, this.zzc, this.zzd, null);
    L18:
        if (r0.equals(zzgll.zzc) == false) goto L22;
        if ((r1 instanceof zzgks) == true) goto L38;
    L22:
        if (r0.equals(zzgll.zzb) == false) goto L26;
        if ((r1 instanceof zzgmh) == true) goto L38;
    L26:
        if (r0.equals(zzgll.zzd) == false) goto L30;
        if ((r1 instanceof zzgja) == true) goto L38;
    L30:
        if (r0.equals(zzgll.zze) == false) goto L34;
        if ((r1 instanceof zzgjm) == true) goto L38;
    L34:
        if (r0.equals(zzgll.zzf) == false) goto L40;
        if ((r1 instanceof zzgkm) == true) goto L38;
    L40:
        throw new GeneralSecurityException("Cannot use parsing strategy " + this.zzc.toString() + " when new keys are picked according to " + String.valueOf(this.zzd) + ".");
    L42:
        throw new GeneralSecurityException("dekParametersForNewKeys must not have ID Requirements");
    L44:
        throw new GeneralSecurityException("dekParametersForNewKeys must be set");
    L46:
        throw new GeneralSecurityException("dekParsingStrategy must be set");
    L48:
        throw new GeneralSecurityException("kekUri must be set");
    }
}
