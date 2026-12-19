package com.google.android.gms.common.util;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.inmobi.commons.core.configs.AdConfig;

/* JADX INFO: loaded from: classes2.dex */
@ShowFirstParty
@KeepForSdk
public class Hex {
    private static final char[] zza = null;
    private static final char[] zzb = null;

    static {
        zza = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
        zzb = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    }

    public Hex() {
    }

    @NonNull
    @KeepForSdk
    public static String bytesToStringLowercase(@NonNull byte[] r7) {
        int r0 = r7.length;
        char[] r1 = new char[r0 + r0];
        int r2 = 0;
        int r3 = 0;
    L4:
        if (r2 >= r7.length) goto L7;
        int r4 = r7[r2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r5 = r3 + 1;
        char[] r6 = zzb;
        r1[r3] = r6[r4 >>> 4];
        r1[r5] = r6[r4 & 15];
        r3 = r5 + 1;
        r2 = r2 + 1;
        goto L4
    L7:
        return new String(r1);
    }

    @NonNull
    @KeepForSdk
    public static String bytesToStringUppercase(@NonNull byte[] r1) {
        return bytesToStringUppercase(r1, false);
    }

    @NonNull
    @KeepForSdk
    public static String bytesToStringUppercase(@NonNull byte[] r5, boolean r6) {
        int r0 = r5.length;
        StringBuilder r2 = new StringBuilder(r0 + r0);
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L11;
        if (r6 == false) goto L9;
        if (r1 != (r0 - 1)) goto L9;
        if ((r5[r1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) == 0) goto L11;
    L9:
        char[] r3 = zza;
        r2.append(r3[(r5[r1] & 240) >>> 4]);
        r2.append(r3[r5[r1] & 15]);
        r1 = r1 + 1;
    L11:
        return r2.toString();
    }

    @NonNull
    @KeepForSdk
    public static byte[] stringToBytes(@NonNull String r6) throws IllegalArgumentException {
        int r0 = r6.length();
        if ((r0 % 2) != 0) goto L9;
        byte[] r1 = new byte[r0 / 2];
        int r2 = 0;
    L5:
        if (r2 >= r0) goto L7;
        int r4 = r2 + 2;
        r1[r2 / 2] = (byte) Integer.parseInt(r6.substring(r2, r4), 16);
        r2 = r4;
        goto L5
    L7:
        return r1;
    L9:
        throw new IllegalArgumentException("Hex string has odd number of characters");
    }
}
