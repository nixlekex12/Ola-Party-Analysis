package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmInitData;
import com.google.android.gms.location.LocationRequest;
import com.huawei.hms.support.api.entity.core.JosStatusCodes;
import com.inmobi.commons.core.configs.AdConfig;
import java.nio.ByteBuffer;
import java.util.Arrays;
import okio.Segment;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class B1 {
    public static byte[] A00;
    public static String[] A01;
    public static final int[] A02 = null;
    public static final int[] A03 = null;
    public static final int[] A04 = null;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static Format A03(byte[] r9, String r10, String r11, DrmInitData r12) {
        C3360Hy r4 = A04(r9);
        r4.A08(60);
        int r1 = r4.A04(6);
        int r5 = A02[r1];
        int r2 = r4.A04(4);
        int r6 = A03[r2];
        int r3 = r4.A04(5);
        int[] r7 = A04;
        if (r3 < r7.length) goto L11;
        int r8 = -1;
    L5:
        r4.A08(10);
        if (r4.A04(2) <= 0) goto L10;
        int r0 = 1;
    L8:
        String r13 = A05(0, 13, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY);
        return Format.A07(r10, r13, null, r8, -1, r5 + r0, r6, null, r12, 0, r11);
    L10:
        r0 = 0;
        goto L8
    L11:
        r8 = (r7[r3] * 1000) / 2;
        goto L5
    }

    public static String A05(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 70);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A06() {
        A00 = new byte[]{65, 85, 68, 73, 79, 15, 86, 78, 68, 14, 68, 84, 83};
    }

    static {
        A01 = new String[]{"LgmYw98W3bgowMYQY6Q3BawqAxXNUuUl", "GpzgTRDYOaIyAt6xSJRYAk3b6rAdzkZ0", "RtCZFOI40BGARGfB2sOg6MLybkAs9Fzf", "Gx3YqKVlWhsXJsTGKtjglmBlxW0pOlYg", "tq174XAFZe", "aVWuh4A2S2MgQagwT", "vwD2gnTxyUihDEDfn", "xhuYGO7iBGvSpDZMcS9LxFC"};
        A06();
        A02 = new int[]{1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};
        A03 = new int[]{-1, JosStatusCodes.RTN_CODE_COMMON_ERROR, 16000, 32000, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, 48000, -1, -1};
        A04 = new int[]{64, 112, org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3, 192, 224, 256, 384, 448, 512, 640, 768, 896, Segment.SHARE_MINIMUM, 1152, 1280, 1536, 1920, 2048, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};
    }

    public static int A00(ByteBuffer r3) {
        int r2 = r3.position();
        int position = r3.get(r2);
        switch(position) {
            case -2: goto L9;
            case -1: goto L8;
            case 31: goto L7;
            default: goto L4;
        };
    L4:
        int position2 = r2 + 4;
        int r1 = (r3.get(position2) & 1) << 6;
        int position3 = r2 + 5;
        int nblks = r1 | ((r3.get(position3) & 252) >> 2);
    L5:
        int position4 = nblks + 1;
        return position4 * 32;
    L7:
        int position5 = r2 + 5;
        int r4 = (r3.get(position5) & 7) << 4;
        int position6 = r2 + 6;
        nblks = r4 | ((r3.get(position6) & 60) >> 2);
        goto L5
    L8:
        int position7 = r2 + 4;
        int r5 = (r3.get(position7) & 7) << 4;
        int position8 = r2 + 7;
        nblks = r5 | ((r3.get(position8) & 60) >> 2);
        goto L5
    L9:
        int position9 = r2 + 5;
        int r6 = (r3.get(position9) & 1) << 6;
        int position10 = r2 + 4;
        nblks = r6 | ((r3.get(position10) & 252) >> 2);
        goto L5
    }

    public static int A01(byte[] r6) {
        boolean r4 = false;
        switch(r6[0]) {
            case -2: goto L17;
            case -1: goto L13;
            case 31: goto L8;
            default: goto L4;
        };
    L4:
        int r0 = ((((r6[5] & 3) << 12) | ((r6[6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 4)) | ((r6[7] & 240) >> 4)) + 1;
    L5:
        if (r4 == true) goto L7;
        return r0;
    L7:
        return (r0 * 16) / 14;
    L8:
        int r5 = (r6[6] & 3) << 12;
        byte r3 = r6[7];
        String[] r2 = A01;
        String r1 = r2[5];
        String r7 = r2[6];
        if (r1.length() != r7.length()) goto L11;
        A01[0] = "meKDaeVMRSRS1vVcwwYXxolxpiaSquNW";
        r0 = ((r5 | ((r3 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 4)) | ((r6[8] & 60) >> 2)) + 1;
        r4 = true;
        goto L5
    L11:
        throw new RuntimeException();
    L13:
        int r8 = (r6[7] & 3) << 12;
        int r9 = (r6[6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 4;
        if (A01[1].charAt(17) == 'C') goto L16;
        A01[2] = "MBjMF3o66WyYJ7fC9eQP49KWn3JCWQGt";
        r0 = ((r8 | r9) | ((r6[9] & 60) >> 2)) + 1;
        r4 = true;
        goto L5
    L16:
        r0 = ((r8 | r9) | ((r6[9] & 60) >> 2)) + 1;
        r4 = true;
        goto L5
    L17:
        r0 = ((((r6[4] & 3) << 12) | ((r6[7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 4)) | ((r6[6] & 240) >> 4)) + 1;
        goto L5
    }

    public static int A02(byte[] r6) {
        switch(r6[0]) {
            case -2: goto L10;
            case -1: goto L9;
            case 31: goto L8;
            default: goto L4;
        };
    L4:
        byte r3 = r6[4];
        String[] r2 = A01;
        String r1 = r2[5];
        String r0 = r2[6];
        if (r1.length() != r0.length()) goto L7;
        String[] r4 = A01;
        r4[5] = "0rS52mmndmktv37b0";
        r4[6] = "cQepkBNQqnKQzzIfS";
        int r5 = ((r3 & 1) << 6) | ((r6[5] & 252) >> 2);
    L12:
        int nblks = r5 + 1;
        return nblks * 32;
    L7:
        throw new RuntimeException();
    L8:
        r5 = ((r6[5] & 7) << 4) | ((r6[6] & 60) >> 2);
        goto L12
    L9:
        r5 = ((r6[4] & 7) << 4) | ((r6[7] & 60) >> 2);
        goto L12
    L10:
        r5 = ((r6[5] & 1) << 6) | ((r6[4] & 252) >> 2);
        goto L12
    }

    public static C3360Hy A04(byte[] r6) {
        if (r6[0] == 127) goto L5;
        byte[] r4 = Arrays.copyOf(r6, r6.length);
        if (A08(r4) == false) goto L12;
        int r2 = 0;
    L10:
        if (r2 >= (r4.length - 1)) goto L12;
        byte r1 = r4[r2];
        r4[r2] = r4[r2 + 1];
        r4[r2 + 1] = r1;
        r2 = r2 + 2;
    L12:
        C3360Hy r3 = new C3360Hy(r4);
        if (r4[0] != 31) goto L18;
        C3360Hy r5 = new C3360Hy(r4);
    L16:
        if (r5.A01() < 16) goto L18;
        r5.A08(2);
        r3.A0A(r5.A04(14), 14);
    L18:
        r3.A0B(r4);
        return r3;
    L5:
        return new C3360Hy(r6);
    }

    public static boolean A07(int r1) {
        if (r1 != 2147385345) goto L5;
    L10:
        return true;
    L5:
        if (r1 == (-25230976)) goto L10;
        if (r1 == 536864768) goto L10;
        if (r1 == (-14745368)) goto L10;
        return false;
    }

    public static boolean A08(byte[] r3) {
        if (r3[0] != (-2)) goto L5;
    L6:
        return true;
    L5:
        if (r3[0] == (-1)) goto L6;
        return false;
    }
}
