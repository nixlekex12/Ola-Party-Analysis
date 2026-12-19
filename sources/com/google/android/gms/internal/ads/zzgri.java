package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgri {
    private static final zzgpa zza = null;
    private static final zzgpy zzb = null;
    private static final zzgpy zzc = null;
    private static final zzghj zzd = null;

    static {
        zza = new zzgrf();
        zzb = zzgpy.zzb(new zzgrg(), zzgre.class, zzgro.class);
        zzc = zzgpy.zzb(new zzgrh(), zzgre.class, zzghw.class);
        zzd = zzgos.zzd("type.googleapis.com/google.crypto.tink.AesCmacKey", zzghw.class, zzgwg.zzb, zzgtv.zzh());
    }

    public static /* synthetic */ zzghw zza(zzgre r1) {
        zze(r1.zzb());
        return zzgzb.zza(r1);
    }

    public static /* synthetic */ zzgre zzb(zzgrn r2, Integer r3) {
        zze(r2);
        zzgrc r0 = new zzgrc(null);
        r0.zzc(r2);
        r0.zza(zzgzf.zzc(r2.zzc()));
        r0.zzb(r3);
        return r0.zzd();
    }

    public static /* synthetic */ zzgro zzc(zzgre r1) {
        zze(r1.zzb());
        return new zzgta(r1);
    }

    public static void zzd(boolean r4) throws GeneralSecurityException {
        if (zzgoc.zza(1) == false) goto L7;
        int r0 = zzgsy.zza;
        zzgsy.zze(zzgpl.zzc());
        zzgpb.zzb().zzc(zza, zzgrn.class);
        zzgpi.zza().zze(zzb);
        zzgpi.zza().zze(zzc);
        zzgph r1 = zzgph.zzb();
        HashMap r2 = new HashMap();
        zzgrn r3 = zzgst.zze;
        r2.put("AES_CMAC", r3);
        r2.put("AES256_CMAC", r3);
        zzgrk r5 = new zzgrk(null);
        r5.zza(32);
        r5.zzb(16);
        r5.zzc(zzgrl.zzd);
        r2.put("AES256_CMAC_RAW", r5.zzd());
        r1.zzd(Collections.unmodifiableMap(r2));
        zzgoj.zzc().zzd(zzd, true);
        return;
    L7:
        throw new GeneralSecurityException("Registering AES CMAC is not supported in FIPS mode");
    }

    private static void zze(zzgrn r1) throws GeneralSecurityException {
        if (r1.zzc() != 32) goto L6;
        return;
    L6:
        throw new GeneralSecurityException("AesCmacKey size wrong, must be 32 bytes");
    }
}
