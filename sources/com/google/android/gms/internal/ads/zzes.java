package com.google.android.gms.internal.ads;

import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class zzes {
    public static final /* synthetic */ int zza = 0;
    private static final byte[] zzb = null;
    private static final String[] zzc = null;

    static {
        zzb = new byte[]{0, 0, 0, 1};
        zzc = new String[]{"", "A", "B", "C"};
    }

    public static String zza(int r2, int r3, int r4) {
        return String.format("avc1.%02X%02X%02X", new Object[]{Integer.valueOf(r2), Integer.valueOf(r3), Integer.valueOf(r4)});
    }

    public static String zzb(int r3, boolean r4, int r5, int r6, int[] r7, int r8) {
        Object[] r1 = new Object[5];
        r1[0] = zzc[r3];
        r1[1] = Integer.valueOf(r5);
        r1[2] = Integer.valueOf(r6);
        if (true == r4) goto L5;
        char r9 = 'L';
    L6:
        r1[3] = Character.valueOf(r9);
        r1[4] = Integer.valueOf(r8);
        StringBuilder r0 = new StringBuilder(String.format(Locale.US, "hvc1.%s%d.%X.%c%d", r1));
        int r10 = 6;
    L7:
        if (r10 <= 0) goto L11;
        int r11 = r10 - 1;
        if (r7[r11] != 0) goto L11;
        r10 = r11;
    L11:
        int r12 = 0;
    L12:
        if (r12 >= r10) goto L15;
        r0.append(String.format(".%02X", new Object[]{Integer.valueOf(r7[r12])}));
        r12 = r12 + 1;
        goto L12
    L15:
        return r0.toString();
    L5:
        r9 = 'H';
        goto L6
    }

    public static byte[] zzc(byte[] r4, int r5, int r6) {
        byte[] r0 = new byte[r6 + 4];
        System.arraycopy(zzb, 0, r0, 0, 4);
        System.arraycopy(r4, r5, r0, 4, r6);
        return r0;
    }
}
