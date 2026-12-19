package com.google.android.gms.internal.ads;

import android.util.Base64;

/* JADX INFO: loaded from: classes3.dex */
public final class zzavo {
    public static String zza(byte[] r1, boolean r2) {
        if (true == r2) goto L5;
        int r3 = 2;
    L7:
        return Base64.encodeToString(r1, r3);
    L5:
        r3 = 11;
        goto L7
    }

    public static byte[] zzb(String r1, boolean r2) throws IllegalArgumentException {
        byte[] r3 = Base64.decode(r1, 2);
        if (r3.length == 0) goto L5;
    L9:
        return r3;
    L5:
        if (r1.length() <= 0) goto L9;
        throw new IllegalArgumentException("Unable to decode ".concat(r1));
    }
}
