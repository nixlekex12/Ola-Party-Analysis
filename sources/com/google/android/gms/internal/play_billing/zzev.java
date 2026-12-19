package com.google.android.gms.internal.play_billing;

import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
final class zzev {
    public static final /* synthetic */ int zza = 0;
    private static final zzes zzb = null;

    static {
        if (zzeq.zzx() == true) goto L5;
    L7:
        zzb = new zzet();
        return;
    L5:
        if (zzeq.zzy() == false) goto L7;
        int r0 = zzam.zza;
        goto L7
    }

    static /* bridge */ /* synthetic */ int zza(byte[] r6, int r7, int r8) {
        int r9 = r8 - r7;
        byte r0 = r6[r7 - 1];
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

    static int zzb(CharSequence r7, byte[] r8, int r9, int r10) {
        int r0 = r7.length();
        int r1 = 0;
    L3:
        int r2 = r9 + r10;
        if (r1 >= r0) goto L10;
        int r4 = r1 + r9;
        if (r4 >= r2) goto L10;
        char r5 = r7.charAt(r1);
        if (r5 >= 128) goto L10;
        r8[r4] = (byte) r5;
        r1 = r1 + 1;
    L10:
        if (r1 == r0) goto L51;
        int r11 = r9 + r1;
    L13:
        if (r1 >= r0) goto L62;
        char r12 = r7.charAt(r1);
        if (r12 >= 128) goto L20;
        if (r11 >= r2) goto L20;
        int r6 = r11 + 1;
        r8[r11] = (byte) r12;
    L18:
        r11 = r6;
    L37:
        r1 = r1 + 1;
    L20:
        if (r12 >= 2048) goto L25;
        if (r11 > (r2 - 2)) goto L25;
        int r13 = r11 + 1;
        r8[r11] = (byte) ((r12 >>> 6) | 960);
        r11 = r13 + 1;
        r8[r13] = (byte) ((r12 & '?') | TJ.FLAG_FORCESSE3);
    L25:
        if (r12 < 55296) goto L28;
        if (r12 > 57343) goto L28;
    L31:
        if (r11 > (r2 - 4)) goto L41;
        int r14 = r1 + 1;
        if (r14 == r7.length()) goto L40;
        char r3 = r7.charAt(r14);
        if (Character.isSurrogatePair(r12, r3) == false) goto L38;
        int r15 = Character.toCodePoint(r12, r3);
        int r16 = r11 + 1;
        r8[r11] = (byte) ((r15 >>> 18) | 240);
        int r17 = r16 + 1;
        r8[r16] = (byte) (((r15 >>> 12) & 63) | TJ.FLAG_FORCESSE3);
        int r18 = r17 + 1;
        r8[r17] = (byte) (((r15 >>> 6) & 63) | TJ.FLAG_FORCESSE3);
        r11 = r18 + 1;
        r8[r18] = (byte) ((r15 & 63) | TJ.FLAG_FORCESSE3);
        r1 = r14;
        goto L37
    L38:
        r1 = r14;
    L40:
        throw new zzeu(r1 - 1, r0);
    L41:
        if (r12 < 55296) goto L50;
        if (r12 > 57343) goto L50;
        int r19 = r1 + 1;
        if (r19 == r7.length()) goto L48;
        if (Character.isSurrogatePair(r12, r7.charAt(r19)) == true) goto L50;
    L48:
        throw new zzeu(r1, r0);
    L50:
        throw new ArrayIndexOutOfBoundsException("Failed writing " + r12 + " at index " + r11);
    L28:
        if (r11 > (r2 - 3)) goto L31;
        int r20 = r11 + 1;
        r8[r11] = (byte) ((r12 >>> '\f') | 480);
        int r21 = r20 + 1;
        r8[r20] = (byte) (((r12 >>> 6) & 63) | TJ.FLAG_FORCESSE3);
        r6 = r21 + 1;
        r8[r21] = (byte) ((r12 & '?') | TJ.FLAG_FORCESSE3);
        goto L18
    L62:
        return r11;
    L51:
        return r9 + r0;
    }

    static int zzc(CharSequence r8) {
        int r0 = r8.length();
        int r1 = 0;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L7;
        if (r8.charAt(r2) >= 128) goto L7;
        r2 = r2 + 1;
    L7:
        int r3 = r0;
    L8:
        if (r2 >= r0) goto L28;
        char r4 = r8.charAt(r2);
        if (r4 >= 2048) goto L12;
        r3 = r3 + ((127 - r4) >>> 31);
        r2 = r2 + 1;
        goto L8
    L12:
        int r5 = r8.length();
    L13:
        if (r2 >= r5) goto L27;
        char r6 = r8.charAt(r2);
        if (r6 >= 2048) goto L17;
        r1 = r1 + ((127 - r6) >>> 31);
    L26:
        r2 = r2 + 1;
        goto L13
    L17:
        r1 = r1 + 2;
        if (r6 < 55296) goto L26;
        if (r6 > 57343) goto L26;
        if (Character.codePointAt(r8, r2) < 65536) goto L25;
        r2 = r2 + 1;
        goto L26
    L25:
        throw new zzeu(r2, r5);
    L27:
        r3 = r3 + r1;
    L28:
        if (r3 < r0) goto L31;
        return r3;
    L31:
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (((long) r3) + 4294967296L));
    }

    static boolean zzd(byte[] r3) {
        return zzb.zzb(r3, 0, r3.length);
    }

    static boolean zze(byte[] r1, int r2, int r3) {
        return zzb.zzb(r1, r2, r3);
    }
}
