package com.google.android.gms.internal.ads;

import com.huawei.hms.support.api.entity.core.JosStatusCodes;

/* JADX INFO: loaded from: classes3.dex */
public final class zzacq {
    public static final /* synthetic */ int zza = 0;
    private static final int[] zzb = null;
    private static final int[] zzc = null;

    static {
        zzb = new int[]{96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, JosStatusCodes.RTN_CODE_COMMON_ERROR, 7350};
        zzc = new int[]{0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};
    }

    public static zzacp zza(byte[] r2) throws zzch {
        return zzb(new zzft(r2, r2.length), false);
    }

    public static zzacp zzb(zzft r11, boolean r12) throws zzch {
        int r0 = zzc(r11);
        int r1 = zzd(r11);
        int r3 = r11.zzd(4);
        String r4 = "mp4a.40." + r0;
        int r5 = 22;
        if (r0 != 5) goto L5;
    L6:
        r1 = zzd(r11);
        r0 = zzc(r11);
        if (r0 != 22) goto L9;
        r3 = r11.zzd(4);
    L9:
        if (r12 == false) goto L58;
        int r9 = 3;
        if (r0 == 1) goto L23;
        if (r0 == 2) goto L23;
        if (r0 == 3) goto L23;
        if (r0 == 4) goto L23;
        if (r0 == 6) goto L23;
        if (r0 == 7) goto L23;
        if (r0 == 17) goto L23;
        switch(r0) {
            case 19: goto L23;
            case 20: goto L23;
            case 21: goto L23;
            case 22: goto L23;
            case 23: goto L23;
            default: goto L21;
        };
    L21:
        throw zzch.zzc("Unsupported audio object type: " + r0);
    L23:
        if (r11.zzo() == false) goto L26;
        zzfk.zzf("AacUtil", "Unexpected frameLengthFlag = 1");
    L26:
        if (r11.zzo() == false) goto L28;
        r11.zzm(14);
    L28:
        boolean r2 = r11.zzo();
        if (r3 == 0) goto L57;
        if (r0 == 6) goto L34;
        if (r0 != 20) goto L35;
        r0 = 20;
    L35:
        if (r2 == false) goto L47;
        if (r0 != 22) goto L38;
        r11.zzm(16);
    L39:
        if (r5 != 17) goto L41;
    L45:
        r11.zzm(3);
    L46:
        r11.zzm(1);
        goto L47
    L41:
        if (r5 == 19) goto L45;
        if (r5 == 20) goto L45;
        if (r5 != 23) goto L46;
    L38:
        r5 = r0;
    L47:
        switch(r0) {
            case 17: goto L49;
            case 18: goto L58;
            case 19: goto L49;
            case 20: goto L49;
            case 21: goto L49;
            case 22: goto L49;
            case 23: goto L49;
            default: goto L58;
        };
    L49:
        int r13 = r11.zzd(2);
        if (r13 == 2) goto L53;
        if (r13 != 3) goto L58;
    L55:
        throw zzch.zzc("Unsupported epConfig: " + r9);
    L53:
        r9 = r13;
    L34:
        r11.zzm(3);
        goto L35
    L57:
        throw new UnsupportedOperationException();
    L58:
        int r14 = zzc[r3];
        if (r14 == (-1)) goto L63;
        return new zzacp(r1, r14, r4, null);
    L63:
        throw zzch.zza(null, null);
    L5:
        if (r0 != 29) goto L9;
        goto L6
    }

    private static int zzc(zzft r2) {
        int r0 = r2.zzd(5);
        if (r0 == 31) goto L5;
        return r0;
    L5:
        return r2.zzd(6) + 32;
    }

    private static int zzd(zzft r3) throws zzch {
        int r0 = r3.zzd(4);
        if (r0 != 15) goto L10;
        if (r3.zza() < 24) goto L8;
        return r3.zzd(24);
    L8:
        throw zzch.zza("AAC header insufficient data", null);
    L10:
        if (r0 >= 13) goto L14;
        return zzb[r0];
    L14:
        throw zzch.zza("AAC header wrong Sampling Frequency Index", null);
    }
}
