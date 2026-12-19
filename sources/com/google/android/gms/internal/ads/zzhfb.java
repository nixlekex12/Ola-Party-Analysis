package com.google.android.gms.internal.ads;

import okio.Utf8;

/* JADX INFO: loaded from: classes3.dex */
final class zzhfb {
    static /* bridge */ /* synthetic */ void zza(byte r2, byte r3, byte r4, byte r5, char[] r6, int r7) {
        if (zzg(r3) == true) goto L13;
        if ((((r2 << 28) + (r3 + 112)) >> 30) != 0) goto L13;
        if (zzg(r4) == true) goto L13;
        if (zzg(r5) == true) goto L13;
        int r8 = r3 & Utf8.REPLACEMENT_BYTE;
        int r9 = r4 & Utf8.REPLACEMENT_BYTE;
        int r10 = (((r2 & 7) << 18) | (r8 << 12)) | (r9 << 6);
        int r11 = r10 | (r5 & Utf8.REPLACEMENT_BYTE);
        r6[r7] = (char) ((r11 >>> 10) + Utf8.HIGH_SURROGATE_HEADER);
        r6[r7 + 1] = (char) ((r11 & 1023) + Utf8.LOG_SURROGATE_HEADER);
        return;
    L13:
        throw zzhcd.zzd();
    }

    static /* bridge */ /* synthetic */ void zzb(byte r2, byte r3, byte r4, char[] r5, int r6) {
        if (zzg(r3) == true) goto L17;
        if (r2 != (-32)) goto L9;
        if (r3 < (-96)) goto L17;
        r2 = -32;
    L9:
        if (r2 != (-19)) goto L13;
        if (r3 >= (-96)) goto L17;
        r2 = -19;
    L13:
        if (zzg(r4) == true) goto L17;
        int r7 = r3 & Utf8.REPLACEMENT_BYTE;
        int r8 = ((r2 & 15) << 12) | (r7 << 6);
        r5[r6] = (char) (r8 | (r4 & Utf8.REPLACEMENT_BYTE));
        return;
    L17:
        throw zzhcd.zzd();
    }

    static /* bridge */ /* synthetic */ void zzc(byte r1, byte r2, char[] r3, int r4) {
        if (r1 < (-62)) goto L9;
        if (zzg(r2) == true) goto L9;
        r3[r4] = (char) (((r1 & 31) << 6) | (r2 & Utf8.REPLACEMENT_BYTE));
        return;
    L9:
        throw zzhcd.zzd();
    }

    static /* bridge */ /* synthetic */ boolean zzd(byte r0) {
        if (r0 < 0) goto L5;
        return true;
    L5:
        return false;
    }

    static /* bridge */ /* synthetic */ boolean zze(byte r1) {
        if (r1 >= (-16)) goto L6;
        return true;
    L6:
        return false;
    }

    static /* bridge */ /* synthetic */ boolean zzf(byte r1) {
        if (r1 >= (-32)) goto L6;
        return true;
    L6:
        return false;
    }

    private static boolean zzg(byte r1) {
        if (r1 <= (-65)) goto L6;
        return true;
    L6:
        return false;
    }
}
