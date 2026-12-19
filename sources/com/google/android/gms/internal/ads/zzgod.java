package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.conscrypt.Conscrypt;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgod {
    private static final Logger zza = null;
    private static final AtomicBoolean zzb = null;

    static {
        zza = Logger.getLogger(zzgod.class.getName());
        zzb = new AtomicBoolean(false);
    }

    private zzgod() {
    }

    static Boolean zza() {
        int r1 = Conscrypt.a;     // Catch: Exception -> L4
        return (Boolean) Conscrypt.class.getMethod("isBoringSslFIPSBuild", new Class[0]).invoke(null, new Object[0]);
    L4:
        zza.logp(Level.INFO, "com.google.crypto.tink.config.internal.TinkFipsUtil", "checkConscryptIsAvailableAndUsesFipsBoringSsl", "Conscrypt is not available or does not support checking for FIPS build.");
        return Boolean.FALSE;
    }

    public static boolean zzb() {
        if (zzb.get() == false) goto L6;
        return true;
    L6:
        return false;
    }
}
