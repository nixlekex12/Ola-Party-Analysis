package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgmf {
    public static final /* synthetic */ int zza = 0;
    private static final zzgpy zzb = null;
    private static final zzghj zzc = null;
    private static final zzgpc zzd = null;
    private static final zzgpa zze = null;

    static {
        zzb = zzgpy.zzb(new zzgmc(), zzgmb.class, zzggy.class);
        zzc = zzgos.zzd("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key", zzggy.class, zzgwg.zzb, zzgxt.zzg());
        zzd = new zzgmd();
        zze = new zzgme();
    }

    public static void zza(boolean r5) throws GeneralSecurityException {
        if (zzgoc.zza(1) == false) goto L7;
        int r1 = zzgnz.zza;
        zzgnz.zze(zzgpl.zzc());
        zzgpi.zza().zze(zzb);
        zzgph r2 = zzgph.zzb();
        HashMap r3 = new HashMap();
        r3.put("XCHACHA20_POLY1305", zzgmh.zzc(zzgmg.zza));
        r3.put("XCHACHA20_POLY1305_RAW", zzgmh.zzc(zzgmg.zzc));
        r2.zzd(Collections.unmodifiableMap(r3));
        zzgpb.zzb().zzc(zze, zzgmh.class);
        zzgpd.zza().zzb(zzd, zzgmh.class);
        zzgoj.zzc().zzd(zzc, true);
        return;
    L7:
        throw new GeneralSecurityException("Registering XChaCha20Poly1305 is not supported in FIPS mode");
    }
}
