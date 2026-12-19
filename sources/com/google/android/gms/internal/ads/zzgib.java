package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.logging.Logger;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgib {
    public static final /* synthetic */ int zza = 0;
    private static final Logger zzb = null;
    private static final ConcurrentMap zzc = null;
    private static final Set zzd = null;

    static {
        zzb = Logger.getLogger(zzgib.class.getName());
        zzc = new ConcurrentHashMap();
        HashSet r0 = new HashSet();
        r0.add(zzggy.class);
        r0.add(zzghe.class);
        r0.add(zzgid.class);
        r0.add(zzghg.class);
        r0.add(zzghf.class);
        r0.add(zzghw.class);
        r0.add(zzgts.class);
        r0.add(zzghz.class);
        r0.add(zzgia.class);
        zzd = Collections.unmodifiableSet(r0);
    }

    private zzgib() {
    }

    @Nullable
    public static Class zza(Class r1) {
        return zzgpi.zza().zzb(r1);
    L4:
        return null;
    }

    public static Object zzb(zzgwh r2, Class r3) throws GeneralSecurityException {
        String r0 = r2.zzg();
        zzhac r4 = r2.zzf();
        return zzgoj.zzc().zza(r0, r3).zzc(r4);
    }
}
