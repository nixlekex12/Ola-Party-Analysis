package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import javax.crypto.Cipher;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgkh {
    private static final zzgpy zza = null;
    private static final zzgpa zzb = null;
    private static final zzgpc zzc = null;
    private static final zzghj zzd = null;

    static {
        zza = zzgpy.zzb(new zzgke(), zzgkd.class, zzggy.class);
        zzb = new zzgkf();
        zzc = new zzgkg();
        zzd = zzgos.zzd("type.googleapis.com/google.crypto.tink.AesGcmSivKey", zzggy.class, zzgwg.zzb, zzgvi.zzg());
    }

    public static void zza(boolean r8) throws GeneralSecurityException {
        if (zzgoc.zza(1) == false) goto L9;
        int r1 = zzgnb.zza;
        zzgnb.zze(zzgpl.zzc());
        if (zzb() == false) goto L10;
        zzgpi.zza().zze(zza);
        zzgph r2 = zzgph.zzb();
        HashMap r3 = new HashMap();
        zzgkj r4 = new zzgkj(null);
        r4.zza(16);
        zzgkk r6 = zzgkk.zza;
        r4.zzb(r6);
        r3.put("AES128_GCM_SIV", r4.zzc());
        zzgkj r5 = new zzgkj(null);
        r5.zza(16);
        zzgkk r7 = zzgkk.zzc;
        r5.zzb(r7);
        r3.put("AES128_GCM_SIV_RAW", r5.zzc());
        zzgkj r9 = new zzgkj(null);
        r9.zza(32);
        r9.zzb(r6);
        r3.put("AES256_GCM_SIV", r9.zzc());
        zzgkj r10 = new zzgkj(null);
        r10.zza(32);
        r10.zzb(r7);
        r3.put("AES256_GCM_SIV_RAW", r10.zzc());
        r2.zzd(Collections.unmodifiableMap(r3));
        zzgpd.zza().zzb(zzc, zzgkm.class);
        zzgpb.zzb().zzc(zzb, zzgkm.class);
        zzgoj.zzc().zzd(zzd, true);
        return;
    L10:
        return;
    L9:
        throw new GeneralSecurityException("Registering AES GCM SIV is not supported in FIPS mode");
    }

    private static boolean zzb() {
        Cipher.getInstance("AES/GCM-SIV/NoPadding");     // Catch: Throwable -> L5
        return true;
    L5:
        return false;
    }
}
