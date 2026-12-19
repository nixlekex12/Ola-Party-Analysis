package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgkv {
    public static final /* synthetic */ int zza = 0;
    private static final zzgpy zzb = null;
    private static final zzghj zzc = null;
    private static final zzgpa zzd = null;

    static {
        zzb = zzgpy.zzb(new zzgkt(), zzgla.class, zzggy.class);
        zzc = zzgos.zzd("type.googleapis.com/google.crypto.tink.KmsAeadKey", zzggy.class, zzgwg.zze, zzgxc.zzg());
        zzd = new zzgku();
    }

    public static void zza(boolean r3) throws GeneralSecurityException {
        if (zzgoc.zza(1) == false) goto L7;
        int r0 = zzglh.zza;
        zzglh.zze(zzgpl.zzc());
        zzgpi.zza().zze(zzb);
        zzgpb.zzb().zzc(zzd, zzglc.class);
        zzgoj.zzc().zzd(zzc, true);
        return;
    L7:
        throw new GeneralSecurityException("Registering KMS AEAD is not supported in FIPS mode");
    }
}
