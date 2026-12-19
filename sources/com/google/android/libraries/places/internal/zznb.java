package com.google.android.libraries.places.internal;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zznb {
    private static final zznb zza = null;
    private static final zznb zzb = null;
    private static final zznb zzc = null;
    private static final zznb zzd = null;
    private static final zznb zze = null;

    static {
        zza = new zzmz("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", '=');
        zzb = new zzmz("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_", '=');
        zzc = new zzna("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567", '=');
        zzd = new zzna("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV", '=');
        zze = new zzmy("base16()", "0123456789ABCDEF");
    }

    zznb() {
    }

    public static zznb zzd() {
        return zze;
    }

    abstract void zza(Appendable r1, byte[] r2, int r3, int r4) throws IOException;

    abstract int zzb(int r1);

    public final String zze(byte[] r3, int r4, int r5) {
        zziy.zzi(0, r5, r3.length);
        StringBuilder r6 = new StringBuilder(zzb(r5));
        zza(r6, r3, 0, r5);     // Catch: IOException -> L6
        return r6.toString();
    L6:
        e = move-exception;
        throw new AssertionError(e);
    }
}
