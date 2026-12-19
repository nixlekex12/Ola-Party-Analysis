package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzhfd extends zzhfc {
    zzhfd() {
    }

    @Override // com.google.android.gms.internal.ads.zzhfc
    final int zza(int r12, byte[] r13, int r14, int r15) {
        if (r12 == 0) goto L53;
        if (r14 < r15) goto L6;
        return r12;
    L6:
        byte r8 = (byte) r12;
        if (r8 >= (-32)) goto L13;
        if (r8 < (-62)) goto L12;
        int r16 = r14 + 1;
        if (r13[r14] > (-65)) goto L12;
    L11:
        r14 = r16;
    L12:
        return -1;
    L13:
        int r9 = ~(r12 >> 8);
        if (r8 >= (-16)) goto L31;
        byte r17 = (byte) r9;
        if (r17 != 0) goto L22;
        int r18 = r14 + 1;
        byte r19 = r13[r14];
        if (r18 >= r15) goto L21;
        r14 = r18;
        r17 = r19;
        goto L22
    L21:
        return zzhff.zza(r8, r19);
    L22:
        if (r17 > (-65)) goto L30;
        if (r8 != (-32)) goto L25;
        if (r17 < (-96)) goto L30;
    L25:
        if (r8 != (-19)) goto L27;
        if (r17 >= (-96)) goto L30;
    L27:
        r16 = r14 + 1;
        if (r13[r14] <= (-65)) goto L11;
    L30:
        return -1;
    L31:
        byte r10 = (byte) r9;
        if (r10 != 0) goto L38;
        int r110 = r14 + 1;
        r10 = r13[r14];
        if (r110 >= r15) goto L37;
        r14 = r110;
        int r111 = 0;
    L39:
        if (r111 != 0) goto L45;
        int r112 = r14 + 1;
        byte r113 = r13[r14];
        if (r112 >= r15) goto L44;
        r14 = r112;
        r111 = r113;
        goto L45
    L44:
        return zzhff.zzb(r8, r10, r113);
    L45:
        if (r10 <= (-65)) goto L47;
    L52:
        return -1;
    L47:
        if ((((r8 << 28) + (r10 + 112)) >> 30) != 0) goto L52;
        if (r111 > (-65)) goto L52;
        r16 = r14 + 1;
        if (r13[r14] > (-65)) goto L52;
    L37:
        return zzhff.zza(r8, r10);
    L38:
        r111 = r12 >> 16;
    L53:
        if (r14 >= r15) goto L57;
        if (r13[r14] < 0) goto L57;
        r14 = r14 + 1;
    L57:
        if (r14 >= r15) goto L127;
    L59:
        if (r14 >= r15) goto L128;
        int r114 = r14 + 1;
        byte r115 = r13[r14];
        if (r115 < 0) goto L63;
        r14 = r114;
        goto L59
    L63:
        if (r115 < (-32)) goto L64;
        if (r115 < (-16)) goto L72;
        if (r114 >= (r15 - 2)) goto L126;
        int r11 = r114 + 1;
        byte r116 = r13[r114];
        if (r116 > (-65)) goto L69;
        if ((((r115 << 28) + (r116 + 112)) >> 30) != 0) goto L69;
        int r117 = r11 + 1;
        if (r13[r11] > (-65)) goto L69;
        r14 = r117 + 1;
        if (r13[r117] <= (-65)) goto L59;
    L69:
        return -1;
    L126:
        return zzhff.zzc(r13, r114, r15);
    L72:
        if (r114 >= (r15 - 1)) goto L126;
        int r20 = r114 + 1;
        byte r118 = r13[r114];
        if (r118 > (-65)) goto L69;
        if (r115 != (-32)) goto L78;
        if (r118 < (-96)) goto L69;
    L78:
        if (r115 != (-19)) goto L80;
        if (r118 >= (-96)) goto L69;
    L80:
        r14 = r20 + 1;
        if (r13[r20] <= (-65)) goto L59;
    L64:
        if (r114 >= r15) goto L95;
        if (r115 < (-62)) goto L69;
        r14 = r114 + 1;
        if (r13[r114] <= (-65)) goto L59;
    L95:
        return r115;
    L128:
        return 0;
    L127:
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzhfc
    final String zzb(byte[] r11, int r12, int r13) throws zzhcd {
        int r0 = r11.length;
        if ((((r0 - r12) - r13) | (r12 | r13)) < 0) goto L39;
        int r1 = r12 + r13;
        char[] r14 = new char[r13];
        int r2 = 0;
    L5:
        if (r12 >= r1) goto L9;
        byte r3 = r11[r12];
        if (zzhfb.zzd(r3) == false) goto L9;
        r12 = r12 + 1;
        r14[r2] = (char) r3;
        r2 = r2 + 1;
    L9:
        if (r12 >= r1) goto L37;
        int r4 = r12 + 1;
        byte r15 = r11[r12];
        if (zzhfb.zzd(r15) == true) goto L12;
        if (zzhfb.zzf(r15) == true) goto L20;
        if (zzhfb.zze(r15) == true) goto L27;
        if (r4 >= (r1 - 2)) goto L35;
        int r5 = r4 + 1;
        byte r6 = r11[r4];
        int r7 = r5 + 1;
        zzhfb.zza(r15, r6, r11[r5], r11[r7], r14, r2);
        r2 = r2 + 2;
        r12 = r7 + 1;
        goto L9
    L35:
        throw zzhcd.zzd();
    L27:
        if (r4 >= (r1 - 1)) goto L30;
        int r8 = r4 + 1;
        zzhfb.zzb(r15, r11[r4], r11[r8], r14, r2);
        r2 = r2 + 1;
        r12 = r8 + 1;
        goto L9
    L30:
        throw zzhcd.zzd();
    L20:
        if (r4 >= r1) goto L23;
        zzhfb.zzc(r15, r11[r4], r14, r2);
        r2 = r2 + 1;
        r12 = r4 + 1;
        goto L9
    L23:
        throw zzhcd.zzd();
    L12:
        int r9 = r2 + 1;
        r14[r2] = (char) r15;
        r12 = r4;
    L13:
        r2 = r9;
        if (r12 >= r1) goto L9;
        byte r10 = r11[r12];
        if (zzhfb.zzd(r10) == false) goto L9;
        r12 = r12 + 1;
        r9 = r2 + 1;
        r14[r2] = (char) r10;
        goto L13
    L37:
        return new String(r14, 0, r2);
    L39:
        throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", new Object[]{Integer.valueOf(r0), Integer.valueOf(r12), Integer.valueOf(r13)}));
    }
}
