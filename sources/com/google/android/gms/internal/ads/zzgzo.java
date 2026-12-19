package com.google.android.gms.internal.ads;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzgzo {
    static int zza(byte[] r2, int r3, zzgzn r4) throws zzhcd {
        int r5 = zzh(r2, r3, r4);
        int r0 = r4.zza;
        if (r0 < 0) goto L14;
        if (r0 > (r2.length - r5)) goto L12;
        if (r0 != 0) goto L9;
        r4.zzc = zzhac.zzb;
        return r5;
    L9:
        r4.zzc = zzhac.zzv(r2, r5, r0);
        return r5 + r0;
    L12:
        throw zzhcd.zzj();
    L14:
        throw zzhcd.zzf();
    }

    static int zzb(byte[] r3, int r4) {
        int r0 = r3[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r1 = r3[r4 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r2 = r3[r4 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r5 = r3[r4 + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r6 = r5 << 24;
        return r6 | (((r1 << 8) | r0) | (r2 << 16));
    }

    static int zzc(zzhdz r8, byte[] r9, int r10, int r11, int r12, zzgzn r13) throws IOException {
        Object r7 = r8.zze();
        int r14 = zzl(r7, r8, r9, r10, r11, r12, r13);
        r8.zzf(r7);
        r13.zzc = r7;
        return r14;
    }

    static int zzd(zzhdz r7, byte[] r8, int r9, int r10, zzgzn r11) throws IOException {
        Object r6 = r7.zze();
        int r12 = zzm(r6, r7, r8, r9, r10, r11);
        r7.zzf(r6);
        r11.zzc = r6;
        return r12;
    }

    static int zze(zzhdz r2, int r3, byte[] r4, int r5, int r6, zzhca r7, zzgzn r8) throws IOException {
        int r9 = zzd(r2, r4, r5, r6, r8);
    L3:
        r7.add(r8.zzc);
        if (r9 >= r6) goto L9;
        int r0 = zzh(r4, r9, r8);
        if (r3 != r8.zza) goto L9;
        r9 = zzd(r2, r4, r0, r6, r8);
    L9:
        return r9;
    }

    static int zzf(byte[] r2, int r3, zzhca r4, zzgzn r5) throws IOException {
        zzhbp r6 = (zzhbp) r4;
        int r7 = zzh(r2, r3, r5);
        int r0 = r5.zza + r7;
    L3:
        if (r7 >= r0) goto L5;
        r7 = zzh(r2, r7, r5);
        r6.zzi(r5.zza);
        goto L3
    L5:
        if (r7 != r0) goto L8;
        return r7;
    L8:
        throw zzhcd.zzj();
    }

    static int zzg(int r9, byte[] r10, int r11, int r12, zzher r13, zzgzn r14) throws zzhcd {
        if ((r9 >>> 3) == 0) goto L48;
        int r0 = r9 & 7;
        if (r0 != 0) goto L7;
        int r15 = zzk(r10, r11, r14);
        r13.zzj(r9, Long.valueOf(r14.zzb));
        return r15;
    L7:
        if (r0 != 1) goto L9;
        r13.zzj(r9, Long.valueOf(zzn(r10, r11)));
        return r11 + 8;
    L9:
        if (r0 != 2) goto L11;
        int r16 = zzh(r10, r11, r14);
        int r17 = r14.zza;
        if (r17 < 0) goto L42;
        if (r17 > (r10.length - r16)) goto L40;
        if (r17 != 0) goto L36;
        Object r18 = zzhac.zzb;
    L37:
        r13.zzj(r9, r18);
        return r16 + r17;
    L36:
        r18 = zzhac.zzv(r10, r16, r17);
        goto L37
    L40:
        throw zzhcd.zzj();
    L42:
        throw zzhcd.zzf();
    L11:
        if (r0 != 3) goto L13;
        int r1 = (r9 & (-8)) | 4;
        zzher r7 = zzher.zzf();
        int r2 = 0;
    L19:
        if (r11 >= r12) goto L24;
        int r3 = zzh(r10, r11, r14);
        int r19 = r14.zza;
        r2 = r19;
        if (r19 == r1) goto L23;
        int r4 = zzg(r2, r10, r3, r12, r7, r14);
        r2 = r19;
        r11 = r4;
        goto L19
    L23:
        r11 = r3;
    L24:
        if (r11 > r12) goto L29;
        if (r2 != r1) goto L29;
        r13.zzj(r9, r7);
        return r11;
    L29:
        throw zzhcd.zzg();
    L13:
        if (r0 != 5) goto L17;
        r13.zzj(r9, Integer.valueOf(zzb(r10, r11)));
        return r11 + 4;
    L17:
        throw zzhcd.zzc();
    L48:
        throw zzhcd.zzc();
    }

    static int zzh(byte[] r1, int r2, zzgzn r3) {
        int r0 = r2 + 1;
        byte r4 = r1[r2];
        if (r4 < 0) goto L7;
        r3.zza = r4;
        return r0;
    L7:
        return zzi(r4, r1, r0, r3);
    }

    static int zzi(int r1, byte[] r2, int r3, zzgzn r4) {
        byte r0 = r2[r3];
        int r5 = r3 + 1;
        int r6 = r1 & 127;
        if (r0 < 0) goto L7;
        int r7 = r0 << 7;
    L5:
        r4.zza = r6 | r7;
        return r5;
    L7:
        int r8 = r6 | ((r0 & 127) << 7);
        int r9 = r5 + 1;
        byte r10 = r2[r5];
        if (r10 < 0) goto L12;
        int r11 = r10 << 14;
    L10:
        r4.zza = r8 | r11;
        return r9;
    L12:
        r6 = r8 | ((r10 & 127) << 14);
        r5 = r9 + 1;
        byte r12 = r2[r9];
        if (r12 < 0) goto L15;
        r7 = r12 << 21;
        goto L5
    L15:
        r8 = r6 | ((r12 & 127) << 21);
        r9 = r5 + 1;
        byte r13 = r2[r5];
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

    static int zzj(int r2, byte[] r3, int r4, int r5, zzhca r6, zzgzn r7) {
        zzhbp r8 = (zzhbp) r6;
        int r9 = zzh(r3, r4, r7);
    L3:
        r8.zzi(r7.zza);
        if (r9 >= r5) goto L9;
        int r0 = zzh(r3, r9, r7);
        if (r2 != r7.zza) goto L9;
        r9 = zzh(r3, r0, r7);
    L9:
        return r9;
    }

    static int zzk(byte[] r9, int r10, zzgzn r11) {
        long r0 = r9[r10];
        int r12 = r10 + 1;
        if (r0 < 0) goto L6;
        r11.zzb = r0;
        return r12;
    L6:
        int r2 = r12 + 1;
        byte r13 = r9[r12];
        long r1 = (r0 & 127) | (((long) (r13 & 127)) << 7);
        int r3 = 7;
    L7:
        if (r13 >= 0) goto L9;
        int r14 = r2 + 1;
        byte r4 = r9[r2];
        r3 = r3 + 7;
        r1 = r1 | (((long) (r4 & 127)) << r3);
        r2 = r14;
        r13 = r4;
        goto L7
    L9:
        r11.zzb = r1;
        return r2;
    }

    static int zzl(Object r7, zzhdz r8, byte[] r9, int r10, int r11, int r12, zzgzn r13) throws IOException {
        int r14 = ((zzhdh) r8).zzc(r7, r9, r10, r11, r12, r13);
        r13.zzc = r7;
        return r14;
    }

    static int zzm(Object r6, zzhdz r7, byte[] r8, int r9, int r10, zzgzn r11) throws IOException {
        int r0 = r9 + 1;
        int r12 = r8[r9];
        if (r12 >= 0) goto L5;
        r0 = zzi(r12, r8, r0, r11);
        r12 = r11.zza;
    L5:
        int r3 = r0;
        if (r12 < 0) goto L12;
        if (r12 > (r10 - r3)) goto L12;
        int r13 = r12 + r3;
        r7.zzi(r6, r8, r3, r13, r11);
        r11.zzc = r6;
        return r13;
    L12:
        throw zzhcd.zzj();
    }

    static long zzn(byte[] r18, int r19) {
        return (((((((r18[r19] & 255) | ((r18[r19 + 1] & 255) << 8)) | ((r18[r19 + 2] & 255) << 16)) | ((r18[r19 + 3] & 255) << 24)) | ((r18[r19 + 4] & 255) << 32)) | ((r18[r19 + 5] & 255) << 40)) | ((r18[r19 + 6] & 255) << 48)) | ((((long) r18[r19 + 7]) & 255) << 56);
    }
}
