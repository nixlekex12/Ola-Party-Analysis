package com.google.android.gms.internal.auth;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzdt {
    static int zza(byte[] r2, int r3, zzds r4) throws zzfa {
        int r5 = zzj(r2, r3, r4);
        int r0 = r4.zza;
        if (r0 < 0) goto L14;
        if (r0 > (r2.length - r5)) goto L12;
        if (r0 != 0) goto L9;
        r4.zzc = zzee.zzb;
        return r5;
    L9:
        r4.zzc = zzee.zzk(r2, r5, r0);
        return r5 + r0;
    L12:
        throw zzfa.zzf();
    L14:
        throw zzfa.zzc();
    }

    static int zzb(byte[] r2, int r3) {
        int r0 = ((r2[r3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((r2[r3 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) | ((r2[r3 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
        return ((r2[r3 + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | r0;
    }

    static int zzc(zzgh r8, byte[] r9, int r10, int r11, int r12, zzds r13) throws IOException {
        zzfz r14 = (zzfz) r8;
        Object r7 = r14.zzd();
        int r15 = r14.zzb(r7, r9, r10, r11, r12, r13);
        r14.zze(r7);
        r13.zzc = r7;
        return r15;
    }

    static int zzd(zzgh r6, byte[] r7, int r8, int r9, zzds r10) throws IOException {
        int r0 = r8 + 1;
        int r11 = r7[r8];
        if (r11 >= 0) goto L5;
        r0 = zzk(r11, r7, r0, r10);
        r11 = r10.zza;
    L5:
        int r3 = r0;
        if (r11 < 0) goto L12;
        if (r11 > (r9 - r3)) goto L12;
        Object r12 = r6.zzd();
        int r13 = r11 + r3;
        r6.zzg(r12, r7, r3, r13, r10);
        r6.zze(r12);
        r10.zzc = r12;
        return r13;
    L12:
        throw zzfa.zzf();
    }

    static int zze(zzgh r2, int r3, byte[] r4, int r5, int r6, zzey r7, zzds r8) throws IOException {
        int r9 = zzd(r2, r4, r5, r6, r8);
    L3:
        r7.add(r8.zzc);
        if (r9 >= r6) goto L9;
        int r0 = zzj(r4, r9, r8);
        if (r3 != r8.zza) goto L9;
        r9 = zzd(r2, r4, r0, r6, r8);
    L9:
        return r9;
    }

    static int zzf(byte[] r2, int r3, zzey r4, zzds r5) throws IOException {
        zzev r6 = (zzev) r4;
        int r7 = zzj(r2, r3, r5);
        int r0 = r5.zza + r7;
    L3:
        if (r7 >= r0) goto L5;
        r7 = zzj(r2, r7, r5);
        r6.zze(r5.zza);
        goto L3
    L5:
        if (r7 != r0) goto L8;
        return r7;
    L8:
        throw zzfa.zzf();
    }

    static int zzg(byte[] r3, int r4, zzds r5) throws zzfa {
        int r6 = zzj(r3, r4, r5);
        int r0 = r5.zza;
        if (r0 < 0) goto L10;
        if (r0 != 0) goto L7;
        r5.zzc = "";
        return r6;
    L7:
        r5.zzc = new String(r3, r6, r0, zzez.zzb);
        return r6 + r0;
    L10:
        throw zzfa.zzc();
    }

    static int zzh(byte[] r1, int r2, zzds r3) throws zzfa {
        int r4 = zzj(r1, r2, r3);
        int r0 = r3.zza;
        if (r0 < 0) goto L10;
        if (r0 != 0) goto L7;
        r3.zzc = "";
        return r4;
    L7:
        r3.zzc = zzhm.zzb(r1, r4, r0);
        return r4 + r0;
    L10:
        throw zzfa.zzc();
    }

    static int zzi(int r9, byte[] r10, int r11, int r12, zzgz r13, zzds r14) throws zzfa {
        if ((r9 >>> 3) == 0) goto L48;
        int r0 = r9 & 7;
        if (r0 != 0) goto L7;
        int r15 = zzm(r10, r11, r14);
        r13.zzf(r9, Long.valueOf(r14.zzb));
        return r15;
    L7:
        if (r0 != 1) goto L9;
        r13.zzf(r9, Long.valueOf(zzn(r10, r11)));
        return r11 + 8;
    L9:
        if (r0 != 2) goto L11;
        int r16 = zzj(r10, r11, r14);
        int r17 = r14.zza;
        if (r17 < 0) goto L42;
        if (r17 > (r10.length - r16)) goto L40;
        if (r17 != 0) goto L36;
        Object r18 = zzee.zzb;
    L37:
        r13.zzf(r9, r18);
        return r16 + r17;
    L36:
        r18 = zzee.zzk(r10, r16, r17);
        goto L37
    L40:
        throw zzfa.zzf();
    L42:
        throw zzfa.zzc();
    L11:
        if (r0 != 3) goto L13;
        int r1 = (r9 & (-8)) | 4;
        zzgz r7 = zzgz.zzc();
        int r2 = 0;
    L19:
        if (r11 >= r12) goto L24;
        int r3 = zzj(r10, r11, r14);
        int r19 = r14.zza;
        r2 = r19;
        if (r19 == r1) goto L22;
        int r4 = zzi(r2, r10, r3, r12, r7, r14);
        r2 = r19;
        r11 = r4;
        goto L19
    L22:
        r11 = r3;
    L24:
        if (r11 > r12) goto L29;
        if (r2 != r1) goto L29;
        r13.zzf(r9, r7);
        return r11;
    L29:
        throw zzfa.zzd();
    L13:
        if (r0 != 5) goto L17;
        r13.zzf(r9, Integer.valueOf(zzb(r10, r11)));
        return r11 + 4;
    L17:
        throw zzfa.zza();
    L48:
        throw zzfa.zza();
    }

    static int zzj(byte[] r1, int r2, zzds r3) {
        int r0 = r2 + 1;
        byte r4 = r1[r2];
        if (r4 < 0) goto L7;
        r3.zza = r4;
        return r0;
    L7:
        return zzk(r4, r1, r0, r3);
    }

    static int zzk(int r1, byte[] r2, int r3, zzds r4) {
        int r5 = r1 & 127;
        int r0 = r3 + 1;
        byte r6 = r2[r3];
        if (r6 < 0) goto L7;
        int r7 = r6 << 7;
    L5:
        r4.zza = r5 | r7;
        return r0;
    L7:
        int r8 = r5 | ((r6 & 127) << 7);
        int r9 = r0 + 1;
        byte r10 = r2[r0];
        if (r10 < 0) goto L12;
        int r11 = r10 << 14;
    L10:
        r4.zza = r8 | r11;
        return r9;
    L12:
        r5 = r8 | ((r10 & 127) << 14);
        r0 = r9 + 1;
        byte r12 = r2[r9];
        if (r12 < 0) goto L15;
        r7 = r12 << 21;
        goto L5
    L15:
        r8 = r5 | ((r12 & 127) << 21);
        r9 = r0 + 1;
        byte r13 = r2[r0];
        if (r13 < 0) goto L18;
        r11 = r13 << 28;
        goto L10
    L18:
        int r14 = r8 | ((r13 & 127) << 28);
    L19:
        int r15 = r9 + 1;
        if (r2[r9] >= 0) goto L22;
        r9 = r15;
        goto L19
    L22:
        r4.zza = r14;
        return r15;
    }

    static int zzl(int r2, byte[] r3, int r4, int r5, zzey r6, zzds r7) {
        zzev r8 = (zzev) r6;
        int r9 = zzj(r3, r4, r7);
    L3:
        r8.zze(r7.zza);
        if (r9 >= r5) goto L9;
        int r0 = zzj(r3, r9, r7);
        if (r2 != r7.zza) goto L9;
        r9 = zzj(r3, r0, r7);
    L9:
        return r9;
    }

    static int zzm(byte[] r9, int r10, zzds r11) {
        int r0 = r10 + 1;
        long r1 = r9[r10];
        if (r1 < 0) goto L6;
        r11.zzb = r1;
        return r0;
    L6:
        int r12 = r0 + 1;
        byte r2 = r9[r0];
        long r3 = (r1 & 127) | (((long) (r2 & 127)) << 7);
        int r4 = 7;
    L7:
        if (r2 >= 0) goto L9;
        int r5 = r12 + 1;
        byte r13 = r9[r12];
        r4 = r4 + 7;
        r3 = r3 | (((long) (r13 & 127)) << r4);
        r2 = r13;
        r12 = r5;
        goto L7
    L9:
        r11.zzb = r3;
        return r12;
    }

    static long zzn(byte[] r7, int r8) {
        long r0 = ((((((((long) r7[r8]) & 255) | ((((long) r7[r8 + 1]) & 255) << 8)) | ((((long) r7[r8 + 2]) & 255) << 16)) | ((((long) r7[r8 + 3]) & 255) << 24)) | ((((long) r7[r8 + 4]) & 255) << 32)) | ((((long) r7[r8 + 5]) & 255) << 40)) | ((((long) r7[r8 + 6]) & 255) << 48);
        return ((((long) r7[r8 + 7]) & 255) << 56) | r0;
    }
}
