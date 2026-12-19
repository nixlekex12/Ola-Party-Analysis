package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;
import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.SecureRandom;
import org.conscrypt.Conscrypt;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgqo {
    private static final ThreadLocal zza = null;

    static {
        zza = new zzgqn();
    }

    static /* synthetic */ SecureRandom zza() {
        SecureRandom r0 = zzc();
        r0.nextLong();
        return r0;
    }

    public static byte[] zzb(int r1) {
        byte[] r2 = new byte[r1];
        ((SecureRandom) zza.get()).nextBytes(r2);
        return r2;
    }

    private static SecureRandom zzc() {
        return SecureRandom.getInstance("SHA1PRNG", "GmsCore_OpenSSL");
    L5:
        return SecureRandom.getInstance("SHA1PRNG", "AndroidOpenSSL");
    L7:
        return SecureRandom.getInstance("SHA1PRNG", "Conscrypt");
    L9:
        int r2 = Conscrypt.a;     // Catch: IllegalAccessException -> L12 InvocationTargetException -> L14 IllegalArgumentException -> L16 NoSuchMethodException -> L18 ClassNotFoundException -> L20 GeneralSecurityException -> L23
    L11:
        return SecureRandom.getInstance("SHA1PRNG", (Provider) Conscrypt.class.getMethod("newProvider", new Class[0]).invoke(null, new Object[0]));
    L20:
        e = e;
    L22:
        throw new GeneralSecurityException("Failed to get Conscrypt provider", e);     // Catch: GeneralSecurityException -> L23
    L12:
        e = e;
    L16:
        e = e;
    L18:
        e = e;
    L14:
        e = e;
    L24:
        return new SecureRandom();
    }
}
