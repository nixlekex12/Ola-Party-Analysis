package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
final class zzhff {
    private static final zzhfc zza = null;

    static {
        if (zzhfa.zzA() == true) goto L5;
    L7:
        zza = new zzhfd();
        return;
    L5:
        if (zzhfa.zzB() == false) goto L7;
        int r0 = zzgzm.zza;
        goto L7
    }

    static /* bridge */ /* synthetic */ int zza(int r0, int r1) {
        return zzk(r0, r1);
    }

    static /* bridge */ /* synthetic */ int zzb(int r0, int r1, int r2) {
        return zzl(r0, r1, r2);
    }

    static /* bridge */ /* synthetic */ int zzc(byte[] r3, int r4, int r5) {
        int r6 = r5 - r4;
        byte r0 = r3[r4 - 1];
        if (r6 == 0) goto L13;
        if (r6 == 1) goto L17;
        if (r6 != 2) goto L10;
        return zzl(r0, r3[r4], r3[r4 + 1]);
    L10:
        throw new AssertionError();
    L17:
        return zzk(r0, r3[r4]);
    L13:
        if (r0 <= (-12)) goto L18;
        return -1;
    L18:
        return r0;
    }

    static int zzd(String r8, byte[] r9, int r10, int r11) {
        int r0 = r8.length();
        int r1 = 0;
    L3:
        int r2 = r10 + r11;
        if (r1 >= r0) goto L10;
        int r4 = r1 + r10;
        if (r4 >= r2) goto L10;
        char r5 = r8.charAt(r1);
        if (r5 >= 128) goto L10;
        r9[r4] = (byte) r5;
        r1 = r1 + 1;
    L10:
        if (r1 == r0) goto L50;
        int r12 = r10 + r1;
    L13:
        if (r1 >= r0) goto L62;
        char r13 = r8.charAt(r1);
        if (r13 >= 128) goto L19;
        if (r12 >= r2) goto L19;
        r9[r12] = (byte) r13;
        r12 = r12 + 1;
    L36:
        r1 = r1 + 1;
    L19:
        if (r13 >= 2048) goto L24;
        if (r12 > (r2 - 2)) goto L24;
        int r6 = r12 + 1;
        r9[r12] = (byte) ((r13 >>> 6) | 960);
        r9[r6] = (byte) ((r13 & '?') | TJ.FLAG_FORCESSE3);
        r12 = r6 + 1;
    L24:
        if (r13 < 55296) goto L27;
        if (r13 > 57343) goto L27;
    L30:
        if (r12 > (r2 - 4)) goto L40;
        int r7 = r1 + 1;
        if (r7 == r8.length()) goto L39;
        char r3 = r8.charAt(r7);
        if (Character.isSurrogatePair(r13, r3) == false) goto L37;
        int r14 = r12 + 1;
        int r15 = r14 + 1;
        int r16 = r15 + 1;
        int r17 = Character.toCodePoint(r13, r3);
        r9[r12] = (byte) ((r17 >>> 18) | 240);
        r9[r14] = (byte) (((r17 >>> 12) & 63) | TJ.FLAG_FORCESSE3);
        r9[r15] = (byte) (((r17 >>> 6) & 63) | TJ.FLAG_FORCESSE3);
        r12 = r16 + 1;
        r9[r16] = (byte) ((r17 & 63) | TJ.FLAG_FORCESSE3);
        r1 = r7;
        goto L36
    L37:
        r1 = r7;
    L39:
        throw new zzhfe(r1 - 1, r0);
    L40:
        if (r13 < 55296) goto L49;
        if (r13 > 57343) goto L49;
        int r18 = r1 + 1;
        if (r18 == r8.length()) goto L47;
        if (Character.isSurrogatePair(r13, r8.charAt(r18)) == true) goto L49;
    L47:
        throw new zzhfe(r1, r0);
    L49:
        throw new ArrayIndexOutOfBoundsException("Failed writing " + r13 + " at index " + r12);
    L27:
        if (r12 > (r2 - 3)) goto L30;
        int r19 = r12 + 1;
        int r20 = r19 + 1;
        r9[r12] = (byte) ((r13 >>> '\f') | 480);
        r9[r19] = (byte) (((r13 >>> 6) & 63) | TJ.FLAG_FORCESSE3);
        r9[r20] = (byte) ((r13 & '?') | TJ.FLAG_FORCESSE3);
        r12 = r20 + 1;
        goto L36
    L62:
        return r12;
    L50:
        return r10 + r0;
    }

    static int zze(String r8) {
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
        throw new zzhfe(r2, r5);
    L27:
        r3 = r3 + r1;
    L28:
        if (r3 < r0) goto L31;
        return r3;
    L31:
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (((long) r3) + 4294967296L));
    }

    static int zzf(int r1, byte[] r2, int r3, int r4) {
        return zza.zza(r1, r2, r3, r4);
    }

    static String zzg(ByteBuffer r2, int r3, int r4) throws zzhcd {
        zzhfc r0 = zza;
        if (r2.hasArray() == false) goto L5;
        int r1 = r2.arrayOffset();
        return r0.zzb(r2.array(), r1 + r3, r4);
    L5:
        r2.isDirect();
        return zzhfc.zzd(r2, r3, r4);
    }

    static String zzh(byte[] r1, int r2, int r3) throws zzhcd {
        return zza.zzb(r1, r2, r3);
    }

    static boolean zzi(byte[] r3) {
        return zza.zzc(r3, 0, r3.length);
    }

    static boolean zzj(byte[] r1, int r2, int r3) {
        return zza.zzc(r1, r2, r3);
    }

    private static int zzk(int r1, int r2) {
        if (r1 <= (-12)) goto L5;
        return -1;
    L5:
        if (r2 <= (-65)) goto L8;
        return -1;
    L8:
        return r1 ^ (r2 << 8);
    }

    private static int zzl(int r1, int r2, int r3) {
        if (r1 <= (-12)) goto L5;
        return -1;
    L5:
        if (r2 > (-65)) goto L12;
        if (r3 > (-65)) goto L13;
        int r4 = r1 ^ (r2 << 8);
        return r4 ^ (r3 << 16);
    L13:
        return -1;
    L12:
        return -1;
    }
}
