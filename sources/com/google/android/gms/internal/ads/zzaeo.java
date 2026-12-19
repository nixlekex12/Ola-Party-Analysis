package com.google.android.gms.internal.ads;

import com.huawei.hms.support.api.entity.core.JosStatusCodes;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaeo {
    private static final String[] zza = null;
    private static final int[] zzb = null;
    private static final int[] zzc = null;
    private static final int[] zzd = null;
    private static final int[] zze = null;
    private static final int[] zzf = null;
    private static final int[] zzg = null;

    static {
        zza = new String[]{"audio/mpeg-L1", "audio/mpeg-L2", "audio/mpeg"};
        zzb = new int[]{44100, 48000, 32000};
        zzc = new int[]{32000, 64000, 96000, 128000, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000};
        zzd = new int[]{32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000};
        zze = new int[]{32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 384000};
        zzf = new int[]{32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000};
        zzg = new int[]{JosStatusCodes.RTN_CODE_COMMON_ERROR, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000};
    }

    static /* bridge */ /* synthetic */ int zza(int r0, int r1) {
        return zzl(r0, r1);
    }

    public static int zzb(int r7) {
        if (zzm(r7) == false) goto L39;
        int r0 = (r7 >>> 19) & 3;
        if (r0 == 1) goto L39;
        int r4 = (r7 >>> 17) & 3;
        if (r4 == 0) goto L39;
        int r5 = (r7 >>> 12) & 15;
        if (r5 == 0) goto L39;
        if (r5 == 15) goto L39;
        int r6 = (r7 >>> 10) & 3;
        if (r6 == 3) goto L39;
        int r8 = r5 - 1;
        int r1 = zzb[r6];
        if (r0 != 2) goto L17;
        r1 = r1 / 2;
    L19:
        int r9 = (r7 >>> 9) & 1;
        if (r4 != 3) goto L26;
        if (r0 != 3) goto L23;
        int r2 = zzc[r8];
    L25:
        return (((r2 * 12) / r1) + r9) * 4;
    L23:
        r2 = zzd[r8];
        goto L25
    L26:
        if (r0 != 3) goto L30;
        if (r4 != 2) goto L29;
        int r10 = zze[r8];
    L31:
        int r11 = 144;
        if (r0 == 3) goto L34;
        if (r4 != 1) goto L38;
        r11 = 72;
    L38:
        return ((r11 * r10) / r1) + r9;
    L34:
        return ((r10 * 144) / r1) + r9;
    L29:
        r10 = zzf[r8];
        goto L31
    L30:
        r10 = zzg[r8];
        goto L31
    L17:
        if (r0 != 0) goto L19;
        r1 = r1 / 4;
    L39:
        return -1;
    }

    public static int zzc(int r5) {
        if (zzm(r5) == false) goto L21;
        int r0 = (r5 >>> 19) & 3;
        if (r0 == 1) goto L15;
        int r2 = (r5 >>> 17) & 3;
        if (r2 == 0) goto L17;
        int r3 = r5 >>> 12;
        int r6 = (r5 >>> 10) & 3;
        int r4 = r3 & 15;
        if (r4 == 0) goto L18;
        if (r4 == 15) goto L19;
        if (r6 != 3) goto L14;
        return -1;
    L14:
        return zzl(r0, r2);
    L19:
        return -1;
    L18:
        return -1;
    L17:
        return -1;
    L15:
        return -1;
    L21:
        return -1;
    }

    static /* bridge */ /* synthetic */ boolean zzd(int r0) {
        return zzm(r0);
    }

    static /* bridge */ /* synthetic */ int[] zze() {
        return zzc;
    }

    static /* bridge */ /* synthetic */ int[] zzf() {
        return zze;
    }

    static /* bridge */ /* synthetic */ int[] zzg() {
        return zzf;
    }

    static /* bridge */ /* synthetic */ int[] zzh() {
        return zzg;
    }

    static /* bridge */ /* synthetic */ int[] zzi() {
        return zzd;
    }

    static /* bridge */ /* synthetic */ int[] zzj() {
        return zzb;
    }

    static /* bridge */ /* synthetic */ String[] zzk() {
        return zza;
    }

    private static int zzl(int r2, int r3) {
        if (r3 == 1) goto L10;
        if (r3 == 2) goto L8;
        return 384;
    L8:
        return 1152;
    L10:
        if (r2 != 3) goto L12;
        return 1152;
    L12:
        return 576;
    }

    private static boolean zzm(int r1) {
        if ((r1 & (-2097152)) != (-2097152)) goto L6;
        return true;
    L6:
        return false;
    }
}
