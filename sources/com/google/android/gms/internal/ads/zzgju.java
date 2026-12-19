package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgju {
    public static final /* synthetic */ int zza = 0;
    private static final zzgpy zzb = null;
    private static final zzghj zzc = null;
    private static final zzgpc zzd = null;
    private static final zzgpa zze = null;
    private static final int zzf = 0;

    static {
        zzb = zzgpy.zzb(new zzgjr(), zzgjq.class, zzggy.class);
        zzc = zzgos.zzd("type.googleapis.com/google.crypto.tink.AesGcmKey", zzggy.class, zzgwg.zzb, zzgvc.zzg());
        zzd = new zzgjs();
        zze = new zzgjt();
        zzf = 2;
    }

    public static void zza(boolean r9) throws GeneralSecurityException {
        int r0 = zzf;
        if (zzgoc.zza(r0) == false) goto L7;
        int r1 = zzgmw.zza;
        zzgmw.zze(zzgpl.zzc());
        zzgpi.zza().zze(zzb);
        zzgph r2 = zzgph.zzb();
        HashMap r3 = new HashMap();
        r3.put("AES128_GCM", zzgma.zza);
        zzgjw r4 = new zzgjw(null);
        r4.zza(12);
        r4.zzb(16);
        r4.zzc(16);
        zzgjx r7 = zzgjx.zzc;
        r4.zzd(r7);
        r3.put("AES128_GCM_RAW", r4.zze());
        r3.put("AES256_GCM", zzgma.zzb);
        zzgjw r5 = new zzgjw(null);
        r5.zza(12);
        r5.zzb(32);
        r5.zzc(16);
        r5.zzd(r7);
        r3.put("AES256_GCM_RAW", r5.zze());
        r2.zzd(Collections.unmodifiableMap(r3));
        zzgpd.zza().zzb(zzd, zzgjz.class);
        zzgpb.zzb().zzc(zze, zzgjz.class);
        zzgoj.zzc().zzf(zzc, r0, true);
        return;
    L7:
        throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
    }
}
