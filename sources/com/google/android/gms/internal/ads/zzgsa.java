package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgsa {
    private static final zzgpy zza = null;
    private static final zzgpy zzb = null;
    private static final zzghj zzc = null;
    private static final zzgpc zzd = null;
    private static final zzgpa zze = null;
    private static final int zzf = 0;

    static {
        zza = zzgpy.zzb(new zzgrw(), zzgrv.class, zzgro.class);
        zzb = zzgpy.zzb(new zzgrx(), zzgrv.class, zzghw.class);
        zzc = zzgos.zzd("type.googleapis.com/google.crypto.tink.HmacKey", zzghw.class, zzgwg.zzb, zzgvw.zzi());
        zzd = new zzgry();
        zze = new zzgrz();
        zzf = 2;
    }

    public static void zza(boolean r12) throws GeneralSecurityException {
        int r0 = zzf;
        if (zzgoc.zza(r0) == false) goto L7;
        int r1 = zzgtg.zza;
        zzgtg.zze(zzgpl.zzc());
        zzgpi.zza().zze(zza);
        zzgpi.zza().zze(zzb);
        zzgph r2 = zzgph.zzb();
        HashMap r3 = new HashMap();
        r3.put("HMAC_SHA256_128BITTAG", zzgst.zza);
        zzgsc r4 = new zzgsc(null);
        r4.zzb(32);
        r4.zzc(16);
        zzgse r7 = zzgse.zzd;
        r4.zzd(r7);
        zzgsd r8 = zzgsd.zzc;
        r4.zza(r8);
        r3.put("HMAC_SHA256_128BITTAG_RAW", r4.zze());
        zzgsc r5 = new zzgsc(null);
        r5.zzb(32);
        r5.zzc(32);
        zzgse r9 = zzgse.zza;
        r5.zzd(r9);
        r5.zza(r8);
        r3.put("HMAC_SHA256_256BITTAG", r5.zze());
        zzgsc r6 = new zzgsc(null);
        r6.zzb(32);
        r6.zzc(32);
        r6.zzd(r7);
        r6.zza(r8);
        r3.put("HMAC_SHA256_256BITTAG_RAW", r6.zze());
        zzgsc r10 = new zzgsc(null);
        r10.zzb(64);
        r10.zzc(16);
        r10.zzd(r9);
        zzgsd r11 = zzgsd.zze;
        r10.zza(r11);
        r3.put("HMAC_SHA512_128BITTAG", r10.zze());
        zzgsc r13 = new zzgsc(null);
        r13.zzb(64);
        r13.zzc(16);
        r13.zzd(r7);
        r13.zza(r11);
        r3.put("HMAC_SHA512_128BITTAG_RAW", r13.zze());
        zzgsc r14 = new zzgsc(null);
        r14.zzb(64);
        r14.zzc(32);
        r14.zzd(r9);
        r14.zza(r11);
        r3.put("HMAC_SHA512_256BITTAG", r14.zze());
        zzgsc r15 = new zzgsc(null);
        r15.zzb(64);
        r15.zzc(32);
        r15.zzd(r7);
        r15.zza(r11);
        r3.put("HMAC_SHA512_256BITTAG_RAW", r15.zze());
        r3.put("HMAC_SHA512_512BITTAG", zzgst.zzd);
        zzgsc r16 = new zzgsc(null);
        r16.zzb(64);
        r16.zzc(64);
        r16.zzd(r7);
        r16.zza(r11);
        r3.put("HMAC_SHA512_512BITTAG_RAW", r16.zze());
        r2.zzd(Collections.unmodifiableMap(r3));
        zzgpb.zzb().zzc(zze, zzgsg.class);
        zzgpd.zza().zzb(zzd, zzgsg.class);
        zzgoj.zzc().zzf(zzc, r0, true);
        return;
    L7:
        throw new GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
    }
}
