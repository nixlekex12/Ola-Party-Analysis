package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgiu {
    public static final /* synthetic */ int zza = 0;
    private static final zzgpy zzb = null;
    private static final zzghj zzc = null;
    private static final zzgpc zzd = null;
    private static final zzgpa zze = null;
    private static final int zzf = 0;

    static {
        zzb = zzgpy.zzb(new zzgir(), zzgiq.class, zzggy.class);
        zzc = zzgos.zzd("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey", zzggy.class, zzgwg.zzb, zzgue.zzh());
        zzd = new zzgis();
        zze = new zzgit();
        zzf = 2;
    }

    public static void zza(boolean r10) throws GeneralSecurityException {
        int r0 = zzf;
        if (zzgoc.zza(r0) == false) goto L7;
        int r1 = zzgmm.zza;
        zzgmm.zze(zzgpl.zzc());
        zzgpi.zza().zze(zzb);
        zzgph r2 = zzgph.zzb();
        HashMap r3 = new HashMap();
        r3.put("AES128_CTR_HMAC_SHA256", zzgma.zze);
        zzgiw r4 = new zzgiw(null);
        r4.zza(16);
        r4.zzc(32);
        r4.zze(16);
        r4.zzd(16);
        zzgix r7 = zzgix.zzc;
        r4.zzb(r7);
        zzgiy r8 = zzgiy.zzc;
        r4.zzf(r8);
        r3.put("AES128_CTR_HMAC_SHA256_RAW", r4.zzg());
        r3.put("AES256_CTR_HMAC_SHA256", zzgma.zzf);
        zzgiw r5 = new zzgiw(null);
        r5.zza(32);
        r5.zzc(32);
        r5.zze(32);
        r5.zzd(16);
        r5.zzb(r7);
        r5.zzf(r8);
        r3.put("AES256_CTR_HMAC_SHA256_RAW", r5.zzg());
        r2.zzd(Collections.unmodifiableMap(r3));
        zzgpd.zza().zzb(zzd, zzgja.class);
        zzgpb.zzb().zzc(zze, zzgja.class);
        zzgoj.zzc().zzf(zzc, r0, true);
        return;
    L7:
        throw new GeneralSecurityException("Can not use AES-CTR-HMAC in FIPS-mode, as BoringCrypto module is not available.");
    }
}
