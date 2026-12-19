package com.google.android.gms.internal.auth;

/* JADX INFO: loaded from: classes3.dex */
final class zzhm {
    private static final zzhk zza = null;

    static {
        if (zzhi.zzu() == true) goto L5;
    L7:
        zza = new zzhl();
        return;
    L5:
        if (zzhi.zzv() == false) goto L7;
        int r0 = zzdr.zza;
        goto L7
    }

    static /* bridge */ /* synthetic */ int zza(byte[] r6, int r7, int r8) {
        byte r0 = r6[r7 - 1];
        int r9 = r8 - r7;
        if (r9 != 0) goto L5;
        if (r0 <= (-12)) goto L26;
    L22:
        return -1;
    L26:
        return r0;
    L5:
        if (r9 != 1) goto L7;
        byte r10 = r6[r7];
        if (r0 > (-12)) goto L22;
        if (r10 > (-65)) goto L22;
        return r0 ^ (r10 << 8);
    L7:
        if (r9 != 2) goto L15;
        byte r11 = r6[r7];
        byte r12 = r6[r7 + 1];
        if (r0 > (-12)) goto L22;
        if (r11 > (-65)) goto L22;
        if (r12 > (-65)) goto L22;
        return ((r11 << 8) ^ r0) ^ (r12 << 16);
    L15:
        throw new AssertionError();
    }

    static String zzb(byte[] r10, int r11, int r12) throws zzfa {
        int r0 = r10.length;
        if (((r11 | r12) | ((r0 - r11) - r12)) < 0) goto L41;
        int r1 = r11 + r12;
        char[] r13 = new char[r12];
        int r2 = 0;
    L5:
        if (r11 >= r1) goto L10;
        byte r3 = r10[r11];
        if (zzhj.zzd(r3) == false) goto L10;
        r11 = r11 + 1;
        r13[r2] = (char) r3;
        r2 = r2 + 1;
    L10:
        if (r11 >= r1) goto L39;
        int r4 = r11 + 1;
        byte r14 = r10[r11];
        if (zzhj.zzd(r14) == true) goto L13;
        if (r14 < (-32)) goto L22;
        if (r14 < (-16)) goto L29;
        if (r4 >= (r1 - 2)) goto L37;
        int r5 = r4 + 1;
        int r6 = r5 + 1;
        zzhj.zza(r14, r10[r4], r10[r5], r10[r6], r13, r2);
        r2 = r2 + 2;
        r11 = r6 + 1;
        goto L10
    L37:
        throw zzfa.zzb();
    L29:
        if (r4 >= (r1 - 1)) goto L32;
        int r7 = r4 + 1;
        zzhj.zzb(r14, r10[r4], r10[r7], r13, r2);
        r11 = r7 + 1;
        r2 = r2 + 1;
        goto L10
    L32:
        throw zzfa.zzb();
    L22:
        if (r4 >= r1) goto L25;
        zzhj.zzc(r14, r10[r4], r13, r2);
        r11 = r4 + 1;
        r2 = r2 + 1;
        goto L10
    L25:
        throw zzfa.zzb();
    L13:
        int r8 = r2 + 1;
        r13[r2] = (char) r14;
        r11 = r4;
    L14:
        r2 = r8;
        if (r11 >= r1) goto L10;
        byte r9 = r10[r11];
        if (zzhj.zzd(r9) == false) goto L10;
        r11 = r11 + 1;
        r8 = r2 + 1;
        r13[r2] = (char) r9;
        goto L14
    L39:
        return new String(r13, 0, r2);
    L41:
        throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", new Object[]{Integer.valueOf(r0), Integer.valueOf(r11), Integer.valueOf(r12)}));
    }

    static boolean zzc(byte[] r3) {
        return zza.zzb(r3, 0, r3.length);
    }

    static boolean zzd(byte[] r1, int r2, int r3) {
        return zza.zzb(r1, r2, r3);
    }
}
