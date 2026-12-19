package com.google.android.gms.internal.measurement;

import okio.Utf8;

/* JADX INFO: loaded from: classes3.dex */
final class zzmw {
    static /* bridge */ /* synthetic */ void zza(byte r2, byte r3, byte r4, byte r5, char[] r6, int r7) {
        if (zze(r3) == true) goto L13;
        if ((((r2 << 28) + (r3 + 112)) >> 30) != 0) goto L13;
        if (zze(r4) == true) goto L13;
        if (zze(r5) == true) goto L13;
        int r8 = ((((r2 & 7) << 18) | ((r3 & Utf8.REPLACEMENT_BYTE) << 12)) | ((r4 & Utf8.REPLACEMENT_BYTE) << 6)) | (r5 & Utf8.REPLACEMENT_BYTE);
        r6[r7] = (char) ((r8 >>> 10) + Utf8.HIGH_SURROGATE_HEADER);
        r6[r7 + 1] = (char) ((r8 & 1023) + Utf8.LOG_SURROGATE_HEADER);
        return;
    L13:
        throw zzkm.zzc();
    }

    static /* bridge */ /* synthetic */ void zzb(byte r2, byte r3, byte r4, char[] r5, int r6) {
        if (zze(r3) == true) goto L17;
        if (r2 != (-32)) goto L9;
        if (r3 < (-96)) goto L17;
        r2 = -32;
    L9:
        if (r2 != (-19)) goto L13;
        if (r3 >= (-96)) goto L17;
        r2 = -19;
    L13:
        if (zze(r4) == true) goto L17;
        r5[r6] = (char) ((((r2 & 15) << 12) | ((r3 & Utf8.REPLACEMENT_BYTE) << 6)) | (r4 & Utf8.REPLACEMENT_BYTE));
        return;
    L17:
        throw zzkm.zzc();
    }

    static /* bridge */ /* synthetic */ void zzc(byte r1, byte r2, char[] r3, int r4) {
        if (r1 < (-62)) goto L9;
        if (zze(r2) == true) goto L9;
        r3[r4] = (char) (((r1 & 31) << 6) | (r2 & Utf8.REPLACEMENT_BYTE));
        return;
    L9:
        throw zzkm.zzc();
    }

    static /* bridge */ /* synthetic */ boolean zzd(byte r0) {
        if (r0 < 0) goto L5;
        return true;
    L5:
        return false;
    }

    private static boolean zze(byte r1) {
        if (r1 <= (-65)) goto L6;
        return true;
    L6:
        return false;
    }
}
