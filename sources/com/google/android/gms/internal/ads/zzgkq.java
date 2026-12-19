package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgkq {
    public static final /* synthetic */ int zza = 0;
    private static final zzgpy zzb = null;
    private static final zzgpa zzc = null;
    private static final zzghj zzd = null;

    static {
        zzb = zzgpy.zzb(new zzgko(), zzgkn.class, zzggy.class);
        zzc = new zzgkp();
        zzd = zzgos.zzd("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key", zzggy.class, zzgwg.zzb, zzgvo.zzg());
    }

    public static void zza(boolean r4) throws GeneralSecurityException {
        if (zzgoc.zza(1) == false) goto L7;
        int r0 = zzgni.zza;
        zzgni.zze(zzgpl.zzc());
        zzgpi.zza().zze(zzb);
        zzgpb.zzb().zzc(zzc, zzgks.class);
        zzgph r1 = zzgph.zzb();
        HashMap r2 = new HashMap();
        r2.put("CHACHA20_POLY1305", zzgks.zzc(zzgkr.zza));
        r2.put("CHACHA20_POLY1305_RAW", zzgks.zzc(zzgkr.zzc));
        r1.zzd(Collections.unmodifiableMap(r2));
        zzgoj.zzc().zzd(zzd, true);
        return;
    L7:
        throw new GeneralSecurityException("Registering ChaCha20Poly1305 is not supported in FIPS mode");
    }
}
