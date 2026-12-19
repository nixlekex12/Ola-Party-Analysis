package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzhfc {
    zzhfc() {
    }

    static final String zzd(ByteBuffer r10, int r11, int r12) throws zzhcd {
        if ((((r10.limit() - r11) - r12) | (r11 | r12)) < 0) goto L40;
        int r0 = r11 + r12;
        char[] r13 = new char[r12];
        int r2 = 0;
    L5:
        if (r11 >= r0) goto L9;
        byte r3 = r10.get(r11);
        if (zzhfb.zzd(r3) == false) goto L9;
        r11 = r11 + 1;
        r13[r2] = (char) r3;
        r2 = r2 + 1;
    L9:
        int r8 = r2;
    L10:
        if (r11 >= r0) goto L38;
        int r4 = r11 + 1;
        byte r14 = r10.get(r11);
        if (zzhfb.zzd(r14) == true) goto L13;
        if (zzhfb.zzf(r14) == true) goto L21;
        if (zzhfb.zze(r14) == true) goto L28;
        if (r4 >= (r0 - 2)) goto L36;
        int r5 = r4 + 1;
        byte r6 = r10.get(r4);
        int r7 = r5 + 1;
        zzhfb.zza(r14, r6, r10.get(r5), r10.get(r7), r13, r8);
        r8 = r8 + 2;
        r11 = r7 + 1;
        goto L10
    L36:
        throw zzhcd.zzd();
    L28:
        if (r4 >= (r0 - 1)) goto L31;
        int r9 = r4 + 1;
        zzhfb.zzb(r14, r10.get(r4), r10.get(r9), r13, r8);
        r8 = r8 + 1;
        r11 = r9 + 1;
        goto L10
    L31:
        throw zzhcd.zzd();
    L21:
        if (r4 >= r0) goto L24;
        zzhfb.zzc(r14, r10.get(r4), r13, r8);
        r8 = r8 + 1;
        r11 = r4 + 1;
        goto L10
    L24:
        throw zzhcd.zzd();
    L13:
        int r15 = r8 + 1;
        r13[r8] = (char) r14;
        r11 = r4;
    L14:
        r8 = r15;
        if (r11 >= r0) goto L10;
        byte r16 = r10.get(r11);
        if (zzhfb.zzd(r16) == false) goto L10;
        r11 = r11 + 1;
        r15 = r8 + 1;
        r13[r8] = (char) r16;
        goto L14
    L38:
        return new String(r13, 0, r8);
    L40:
        throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", new Object[]{Integer.valueOf(r10.limit()), Integer.valueOf(r11), Integer.valueOf(r12)}));
    }

    abstract int zza(int r1, byte[] r2, int r3, int r4);

    abstract String zzb(byte[] r1, int r2, int r3) throws zzhcd;

    final boolean zzc(byte[] r2, int r3, int r4) {
        if (zza(0, r2, r3, r4) != 0) goto L6;
        return true;
    L6:
        return false;
    }
}
