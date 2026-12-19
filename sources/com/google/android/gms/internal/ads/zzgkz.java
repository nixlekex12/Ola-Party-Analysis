package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgkz {
    public static final /* synthetic */ int zza = 0;
    private static final zzghj zzb = null;
    private static final zzgpa zzc = null;
    private static final zzgpy zzd = null;

    static {
        zzb = zzgos.zzd("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey", zzggy.class, zzgwg.zzb, zzgxi.zzg());
        zzc = new zzgkx();
        zzd = zzgpy.zzb(new zzgky(), zzgli.class, zzggy.class);
    }

    public static void zza(boolean r3) throws GeneralSecurityException {
        if (zzgoc.zza(1) == false) goto L7;
        int r0 = zzglt.zza;
        zzglt.zze(zzgpl.zzc());
        zzgpb.zzb().zzc(zzc, zzglo.class);
        zzgpi.zza().zze(zzd);
        zzgoj.zzc().zzd(zzb, true);
        return;
    L7:
        throw new GeneralSecurityException("Registering KMS Envelope AEAD is not supported in FIPS mode");
    }
}
