package com.google.android.gms.internal.fido;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbf {
    private static final zzbf zza = null;
    private static final zzbf zzb = null;
    private static final zzbf zzc = null;
    private static final zzbf zzd = null;
    private static final zzbf zze = null;

    static {
        zza = new zzbd("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", '=');
        zzb = new zzbd("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_", '=');
        zzc = new zzbe("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567", '=');
        zzd = new zzbe("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV", '=');
        zze = new zzbc("base16()", "0123456789ABCDEF");
    }

    zzbf() {
    }

    public static zzbf zzd() {
        return zze;
    }

    abstract void zza(Appendable r1, byte[] r2, int r3, int r4) throws IOException;

    abstract int zzb(int r1);

    public final String zze(byte[] r3, int r4, int r5) {
        zzam.zze(0, r5, r3.length);
        StringBuilder r6 = new StringBuilder(zzb(r5));
        zza(r6, r3, 0, r5);     // Catch: IOException -> L6
        return r6.toString();
    L6:
        e = move-exception;
        throw new AssertionError(e);
    }
}
