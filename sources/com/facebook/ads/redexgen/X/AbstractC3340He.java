package com.facebook.ads.redexgen.X;

import android.util.Pair;
import com.google.android.gms.location.LocationRequest;
import com.huawei.hms.support.api.entity.core.JosStatusCodes;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.He, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC3340He {
    public static byte[] A00;
    public static String[] A01;
    public static final byte[] A02 = null;
    public static final int[] A03 = null;
    public static final int[] A04 = null;

    public static String A04(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L11;
        r6[r7] = (byte) ((r6[r7] - r5) - 120);
        String[] r2 = A01;
        if (r2[6].length() != r2[3].length()) goto L8;
        String[] r8 = A01;
        r8[1] = "Dt6";
        r8[2] = "OnDLvfdZPAa4wnGN2lHsysDkDPPP1";
        r7 = r7 + 1;
        goto L4
    L8:
        throw new RuntimeException();
    L11:
        return new String(r6);
    }

    public static void A05() {
        A00 = new byte[]{56, 81, 86, 88, 83, 83, 82, 85, 87, 72, 71, 3, 68, 88, 71, 76, 82, 3, 82, 69, 77, 72, 70, 87, 3, 87, 92, 83, 72, 29, 3, 53, 78, 83, 85, 80, 80, 79, 82, 84, 69, 68, 0, 69, 80, 35, 79, 78, 70, 73, 71, 26, 0};
        String[] r2 = A01;
        String r1 = r2[0];
        String r0 = r2[4];
        if (r1.length() == r0.length()) goto L7;
        String[] r3 = A01;
        r3[1] = "c3c";
        r3[2] = "iYeoIjHtwrae0f23gr6EBkw9G0Kfv";
        return;
    L7:
        throw new RuntimeException();
    }

    static {
        A01 = new String[]{"hLuAeVo", "xAd", "BycTw1zmUt42SK9Tl7PmiYbTXOv2h", "PsetfG6yciY5a2BvCaZ", "D9JCYa2SYwqlcDmoI8QxkPMLQh1jrwYx", "z42CWN0IsG1EBL", "CLFdSzfEbp5p3IaxEHP", "w1O1Tcjq0FMnxE"};
        A05();
        A02 = new byte[]{0, 0, 0, 1};
        A04 = new int[]{96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, JosStatusCodes.RTN_CODE_COMMON_ERROR, 7350};
        A03 = new int[]{0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};
    }

    public static int A00(C3360Hy r2) {
        int r1 = r2.A04(5);
        if (r1 != 31) goto L6;
        int audioObjectType = r2.A04(6);
        return audioObjectType + 32;
    L6:
        return r1;
    }

    public static int A01(C3360Hy r2) {
        int r1 = r2.A04(4);
        if (r1 != 15) goto L7;
        int frequencyIndex = r2.A04(24);
        return frequencyIndex;
    L7:
        if (r1 >= 13) goto L10;
        boolean r0 = true;
    L9:
        AbstractC3336Ha.A03(r0);
        int frequencyIndex2 = A04[r1];
        return frequencyIndex2;
    L10:
        r0 = false;
        goto L9
    }

    public static Pair<Integer, Integer> A02(C3360Hy r7, boolean r8) throws C31699v {
        int r6 = A00(r7);
        int r5 = A01(r7);
        int channelConfiguration = r7.A04(4);
        if (r6 != 5) goto L5;
    L6:
        r5 = A01(r7);
        String[] r2 = A01;
        String r1 = r2[0];
        String r0 = r2[4];
        int sampleRate = r1.length();
        int audioObjectType = r0.length();
        if (sampleRate == audioObjectType) goto L31;
        String[] r3 = A01;
        r3[7] = "JGW5XGvoVK0qP1";
        r3[5] = "AxLOy3pO6f4GWD";
        r6 = A00(r7);
        if (r6 != 22) goto L11;
        channelConfiguration = r7.A04(4);
    L11:
        if (r8 == false) goto L17;
        switch(r6) {
            case 1: goto L15;
            case 2: goto L15;
            case 3: goto L15;
            case 4: goto L15;
            case 5: goto L14;
            case 6: goto L15;
            case 7: goto L15;
            case 8: goto L14;
            case 9: goto L14;
            case 10: goto L14;
            case 11: goto L14;
            case 12: goto L14;
            case 13: goto L14;
            case 14: goto L14;
            case 15: goto L14;
            case 16: goto L14;
            case 17: goto L15;
            case 18: goto L14;
            case 19: goto L15;
            case 20: goto L15;
            case 21: goto L15;
            case 22: goto L15;
            case 23: goto L15;
            default: goto L14;
        };
    L15:
        A06(r7, r6, channelConfiguration);
        switch(r6) {
            case 17: goto L23;
            case 18: goto L17;
            case 19: goto L23;
            case 20: goto L23;
            case 21: goto L23;
            case 22: goto L23;
            case 23: goto L23;
            default: goto L17;
        };
    L23:
        int epConfig = r7.A04(2);
        if (epConfig == 2) goto L29;
        if (epConfig != 3) goto L17;
    L29:
        throw new C31699v(A04(31, 22, LocationRequest.PRIORITY_LOW_POWER) + epConfig);
    L14:
        throw new C31699v(A04(0, 31, 107) + r6);
    L17:
        int channelCount = A03[channelConfiguration];
        if (channelCount == (-1)) goto L22;
        boolean r4 = true;
    L20:
        AbstractC3336Ha.A03(r4);
        return Pair.create(Integer.valueOf(r5), Integer.valueOf(channelCount));
    L22:
        r4 = false;
        goto L20
    L31:
        throw new RuntimeException();
    L5:
        if (r6 != 29) goto L11;
        goto L6
    }

    public static Pair<Integer, Integer> A03(byte[] r2) throws C31699v {
        return A02(new C3360Hy(r2), false);
    }

    public static void A06(C3360Hy r7, int r8, int r9) {
        r7.A08(1);
        if (r7.A0F() == false) goto L5;
        r7.A08(14);
    L5:
        boolean r6 = r7.A0F();
        String[] r2 = A01;
        String r1 = r2[7];
        String r0 = r2[5];
        if (r1.length() != r0.length()) goto L8;
        String[] r3 = A01;
        r3[1] = "nlb";
        r3[2] = "S8LKkeIYdF4OoMAzerSloF9wgi0dm";
        if (r9 == 0) goto L33;
        if (r8 == 6) goto L14;
        if (r8 == 20) goto L14;
    L15:
        if (r6 == true) goto L17;
        return;
    L17:
        if (r8 != 22) goto L22;
        String[] r4 = A01;
        String r5 = r4[0];
        String r10 = r4[4];
        if (r5.length() == r10.length()) goto L31;
        String[] r11 = A01;
        r11[6] = "BiS0DBnBbJBeAmhr68B";
        r11[3] = "FFiJeWYvMIC9W9Y4RTY";
        r7.A08(16);
        goto L22
    L31:
        String[] r12 = A01;
        r12[7] = "qOSfS5LOAo7Xl2";
        r12[5] = "vocqRDobCtB3dP";
        r7.A08(16);
    L22:
        if (r8 != 17) goto L24;
    L28:
        r7.A08(3);
    L29:
        r7.A08(1);
        return;
    L24:
        if (r8 == 19) goto L28;
        if (r8 == 20) goto L28;
        if (r8 != 23) goto L29;
    L14:
        r7.A08(3);
        goto L15
    L33:
        throw new UnsupportedOperationException();
    L8:
        throw new RuntimeException();
    }

    public static byte[] A07(int r3, int r4, int r5) {
        return new byte[]{(byte) (((r3 << 3) & 248) | ((r4 >> 1) & 7)), (byte) (((r4 << 7) & org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3) | ((r5 << 3) & 120))};
    }

    public static byte[] A08(byte[] r4, int r5, int r6) {
        byte[] r3 = A02;
        byte[] r2 = new byte[r3.length + r6];
        System.arraycopy(r3, 0, r2, 0, r3.length);
        System.arraycopy(r4, r5, r2, r3.length, r6);
        return r2;
    }
}
