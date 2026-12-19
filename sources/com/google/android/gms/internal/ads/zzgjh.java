package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgjh {
    public static final /* synthetic */ int zza = 0;
    private static final zzgpy zzb = null;
    private static final zzghj zzc = null;
    private static final zzgpa zzd = null;

    static {
        zzb = zzgpy.zzb(new zzgjf(), zzgje.class, zzggy.class);
        zzc = zzgos.zzd("type.googleapis.com/google.crypto.tink.AesEaxKey", zzggy.class, zzgwg.zzb, zzgut.zzh());
        zzd = new zzgjg();
    }

    public static void zza(boolean r7) throws GeneralSecurityException {
        if (zzgoc.zza(1) == false) goto L7;
        int r0 = zzgmr.zza;
        zzgmr.zze(zzgpl.zzc());
        zzgpi.zza().zze(zzb);
        zzgph r1 = zzgph.zzb();
        HashMap r2 = new HashMap();
        r2.put("AES128_EAX", zzgma.zzc);
        zzgjj r3 = new zzgjj(null);
        r3.zza(16);
        r3.zzb(16);
        r3.zzc(16);
        zzgjk r5 = zzgjk.zzc;
        r3.zzd(r5);
        r2.put("AES128_EAX_RAW", r3.zze());
        r2.put("AES256_EAX", zzgma.zzd);
        zzgjj r4 = new zzgjj(null);
        r4.zza(16);
        r4.zzb(32);
        r4.zzc(16);
        r4.zzd(r5);
        r2.put("AES256_EAX_RAW", r4.zze());
        r1.zzd(Collections.unmodifiableMap(r2));
        zzgpb.zzb().zzc(zzd, zzgjm.class);
        zzgoj.zzc().zzd(zzc, true);
        return;
    L7:
        throw new GeneralSecurityException("Registering AES EAX is not supported in FIPS mode");
    }
}
