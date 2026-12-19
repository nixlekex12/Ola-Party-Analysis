package com.facebook.ads.redexgen.X;

import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.util.Log;
import android.util.Pair;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class DG {
    public static byte[] A07;
    public static String[] A08;
    public final MediaCodecInfo.CodecCapabilities A00;
    public final String A01;
    public final String A02;
    public final boolean A03;
    public final boolean A04;
    public final boolean A05;
    public final boolean A06;

    public static String A03(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A07, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 121);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A04() {
        A07 = new byte[]{-54, 30, 25, -54, 29, 17, -39, -51, 8, 52, 102, 102, 104, 96, 88, 87, 64, 84, 107, 54, 91, 84, 97, 97, 88, 95, 52, 87, 93, 104, 102, 103, 96, 88, 97, 103, 45, 19, 56, 106, 106, 108, 100, 92, 91, 74, 108, 103, 103, 102, 105, 107, 23, 82, 53, 77, 76, 81, 73, 43, 87, 76, 77, 75, 49, 86, 78, 87, 4, 37, 9, 43, 38, 38, 37, 40, 42, -42, 17, 77, 58, -3, 56, 36, 39, 36, 51, 55, 44, 57, 40, -16, 51, 47, 36, 60, 37, 36, 38, 46, 28, 39, 36, 34, 41, -23, 30, 28, 43, 46, -31, -20, -23, -25, -18, -82, -10, -61, -31, -16, -13, 58, 78, 61, 66, 72, 8, 12, 64, 73, 73, 6, 26, 9, 14, 20, -44, 6, 8, -40, 59, 79, 62, 67, 73, 9, 59, 71, 76, 7, 81, 60, 20, 40, 23, 28, 34, -30, 24, 20, 22, -26, 68, 88, 71, 76, 82, 18, 73, 79, 68, 70, 24, 44, 27, 32, 38, -26, 30, -18, -24, -24, -28, 24, 35, 24, 46, -25, -5, -22, -17, -11, -75, -19, -67, -73, -73, -77, -13, -14, -25, -3, 36, 56, 39, 44, 50, -14, 42, 54, 48, -3, 17, 0, 5, 11, -53, 9, 12, -48, -3, -55, 8, -3, 16, 9, 7, 27, 10, 15, 21, -43, 19, 22, 11, 13, 54, 74, 57, 62, 68, 4, 68, 69, 74, 72, Utf8.REPLACEMENT_BYTE, 83, 66, 71, 77, 13, 80, Utf8.REPLACEMENT_BYTE, 85, 39, 59, 42, 47, 53, -11, 60, 53, 56, 40, 47, 57, 14, 19, 12, 25, 25, 16, 23, -18, 26, 32, 25, 31, -39, 12, -18, 12, 27, 30, 5, 10, 3, 16, 16, 7, 14, -27, 17, 23, 16, 22, -48, 5, 3, 18, 21, 44, 49, 42, 55, 55, 46, 53, 12, 56, 62, 55, 61, -9, 60, 62, 57, 57, 56, 59, 61, -11, -23, -17, -5, -16, -15, -17, -70, -7, -11, -7, -15, -84, 87, 99, 88, 89, 87, 34, 100, 102, 99, 90, 93, 96, 89, 64, 89, 106, 89, 96, 32, 20, 16, -2, 10, 13, 9, 2, -17, -2, 17, 2, -53, -2, -32, -2, 13, 16, 87, 69, 81, 84, 80, 73, 54, 69, 88, 73, 18, 71, 69, 84, 87, 46, 28, 40, 43, 39, 32, 13, 28, 47, 32, -23, 46, 48, 43, 43, 42, 45, 47, -25, -37, 20, 6, 4, 22, 19, 6, -50, 17, 13, 2, 26, 3, 2, 4, 12, 81, 71, 88, 67, 31, 76, 66, 48, Utf8.REPLACEMENT_BYTE, 82, 67, 12, 65, Utf8.REPLACEMENT_BYTE, 78, 81, 9, -1, 16, -5, -41, 4, -6, -24, -9, 10, -5, -60, 8, 5, 10, -9, 10, -5, -6, -62, -74, 80, 70, 87, 66, 30, 75, 65, 47, 62, 81, 66, 11, 80, 82, 77, 77, 76, 79, 81, 9, -3, 40, 30, 47, 26, -10, 35, 25, 7, 22, 41, 26, -29, 43, -8, 22, 37, 40, 30, 31, 24, 24, 15, 22, 15, 14, -41, 26, 22, 11, 35, 12, 11, 13, 21, 58};
    }

    static {
        A08 = new String[]{"l47F2JAJicAi7iJT7Ur8ZlCw", "pcnHbOoGzPExKCHxm2AK1l1xVYlhX3pn", "L7qDH0sZJIKjQPetVGF", "mKMCCcAhi76NHeIY7m5kov", "q39HFngYrns05eD5pjaqNYndLlzCP1N1", "S0mWvWCgmnvtEg9hs9CnV7qg", "HTiL2pHQ4MkdfTxzAGhBA6OvrbDKlrFs", "nbOKc9xHpWJnEmTOZOJWDKzO97xo4CwF"};
        A04();
    }

    public DG(String r3, String r4, MediaCodecInfo.CodecCapabilities r5, boolean r6, boolean r7, boolean r8) {
        this.A02 = (String) AbstractC3336Ha.A01(r3);
        this.A01 = r4;
        this.A00 = r5;
        this.A04 = r6;
        boolean r1 = true;
        if (r7 == true) goto L22;
        if (r5 == null) goto L22;
        if (A07(r5) == false) goto L22;
        boolean r0 = true;
    L8:
        this.A03 = r0;
        if (r5 != null) goto L11;
    L21:
        boolean r2 = false;
    L13:
        this.A06 = r2;
        if (r8 == true) goto L18;
        if (r5 != null) goto L17;
    L20:
        r1 = false;
        goto L18
    L17:
        if (A09(r5) == false) goto L20;
    L18:
        this.A05 = r1;
        return;
    L11:
        if (A0B(r5) == false) goto L21;
        r2 = true;
    L22:
        r0 = false;
        goto L8
    }

    public static int A00(String r5, String r6, int r7) {
        if (r7 <= 1) goto L5;
    L7:
        return r7;
    L5:
        if (IF.A02 < 26) goto L9;
        if (r7 > 0) goto L7;
    L9:
        if (A03(226, 10, 45).equals(r6) == false) goto L11;
    L30:
        return r7;
    L11:
        if (A03(121, 10, 96).equals(r6) == true) goto L30;
        if (A03(140, 12, 97).equals(r6) == true) goto L30;
        if (A03(211, 15, 35).equals(r6) == true) goto L30;
        if (A03(255, 12, 77).equals(r6) == true) goto L30;
        if (A03(236, 10, 92).equals(r6) == true) goto L30;
        if (A03(246, 9, 101).equals(r6) == true) goto L30;
        if (A03(162, 10, 106).equals(r6) == true) goto L30;
        if (A03(172, 15, 62).equals(r6) == true) goto L30;
        if (A03(187, 15, 13).equals(r6) == true) goto L30;
        if (A03(202, 9, 74).equals(r6) == true) goto L30;
        if (A03(131, 9, 44).equals(r6) == false) goto L36;
        int r4 = 6;
    L34:
        Log.w(A03(54, 14, 111), A03(9, 29, 122) + r5 + A03(6, 3, 52) + r7 + A03(0, 4, 49) + r4 + A03(79, 1, 119));
        return r4;
    L36:
        String r3 = A03(152, 10, 58);
        if (A08[4].charAt(25) == 'Z') goto L43;
        A08[4] = "P3Nhh7RBH5ErFPjvJQxGDiPekJNUcZJn";
        if (r3.equals(r6) == false) goto L41;
        r4 = 16;
        goto L34
    L41:
        r4 = 30;
        goto L34
    L43:
        throw new RuntimeException();
    }

    public static DG A01(String r7) {
        return new DG(r7, null, null, true, false, false);
    }

    public static DG A02(String r5, String r6, MediaCodecInfo.CodecCapabilities r7, boolean r8, boolean r9) {
        return new DG(r5, r6, r7, false, r8, r9);
    }

    private void A05(String r6) {
        StringBuilder r3 = new StringBuilder().append(A03(38, 16, 126)).append(r6);
        String r4 = A03(80, 3, 100);
        r3.append(r4).append(this.A02).append(A03(4, 2, 120)).append(this.A01).append(r4).append(IF.A04).append(A03(79, 1, 119)).toString();
    }

    private void A06(String r6) {
        StringBuilder r3 = new StringBuilder().append(A03(68, 11, 61)).append(r6);
        String r4 = A03(80, 3, 100);
        r3.append(r4).append(this.A02).append(A03(4, 2, 120)).append(this.A01).append(r4).append(IF.A04).append(A03(79, 1, 119)).toString();
    }

    public static boolean A07(MediaCodecInfo.CodecCapabilities r2) {
        if (IF.A02 >= 19) goto L5;
    L8:
        return false;
    L5:
        if (A08(r2) == false) goto L8;
        return true;
    }

    public static boolean A08(MediaCodecInfo.CodecCapabilities r3) {
        return r3.isFeatureSupported(A03(83, 17, 74));
    }

    public static boolean A09(MediaCodecInfo.CodecCapabilities r2) {
        if (IF.A02 >= 21) goto L5;
    L8:
        return false;
    L5:
        if (A0A(r2) == false) goto L8;
        return true;
    }

    public static boolean A0A(MediaCodecInfo.CodecCapabilities r3) {
        return r3.isFeatureSupported(A03(406, 15, 40));
    }

    public static boolean A0B(MediaCodecInfo.CodecCapabilities r2) {
        if (IF.A02 >= 21) goto L5;
    L8:
        return false;
    L5:
        if (A0C(r2) == false) goto L8;
        return true;
    }

    public static boolean A0C(MediaCodecInfo.CodecCapabilities r3) {
        return r3.isFeatureSupported(A03(496, 17, 49));
    }

    public static boolean A0D(MediaCodecInfo.VideoCapabilities r3, int r4, int r5, double r6) {
        if (r6 == (-1.0d)) goto L7;
        if (r6 <= 0.0d) goto L7;
        return r3.areSizeAndRateSupported(r4, r5, r6);
    L7:
        return r3.isSizeSupported(r4, r5);
    }

    public final Point A0E(int r5, int r6) {
        MediaCodecInfo.CodecCapabilities r0 = this.A00;
        if (r0 != null) goto L6;
        A06(A03(100, 10, 66));
        return null;
    L6:
        MediaCodecInfo.VideoCapabilities videoCapabilities = r0.getVideoCapabilities();
        if (videoCapabilities != null) goto L10;
        A06(A03(110, 11, 7));
        return null;
    L10:
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int r1 = videoCapabilities.getHeightAlignment();
        int heightAlignment = IF.A04(r5, widthAlignment);
        return new Point(heightAlignment * widthAlignment, IF.A04(r6, r1) * r1);
    }

    public final boolean A0F(int r6) {
        MediaCodecInfo.CodecCapabilities r0 = this.A00;
        if (r0 != null) goto L6;
        A06(A03(285, 17, 41));
        return false;
    L6:
        MediaCodecInfo.AudioCapabilities audioCapabilities = r0.getAudioCapabilities();
        if (audioCapabilities != null) goto L11;
        A06(A03(267, 18, 50));
        return false;
    L11:
        if (A00(this.A02, this.A01, audioCapabilities.getMaxInputChannelCount()) >= r6) goto L14;
        A06(A03(302, 22, 80) + r6);
        return false;
    L14:
        return true;
    }

    public final boolean A0G(int r6) {
        MediaCodecInfo.CodecCapabilities r0 = this.A00;
        if (r0 != null) goto L10;
        String r3 = A03(371, 15, 107);
        String[] r2 = A08;
        if (r2[7].charAt(27) == r2[1].charAt(27)) goto L9;
        A08[4] = "1TDMmIQfG5hcmUgl4hLs4ptEQsykv9BZ";
        A06(r3);
        return false;
    L9:
        throw new RuntimeException();
    L10:
        MediaCodecInfo.AudioCapabilities audioCapabilities = r0.getAudioCapabilities();
        if (audioCapabilities != null) goto L15;
        A06(A03(355, 16, 36));
        return false;
    L15:
        if (audioCapabilities.isSampleRateSupported(r6) == true) goto L18;
        A06(A03(386, 20, 66) + r6);
        return false;
    L18:
        return true;
    }

    public final boolean A0H(int r7, int r8, double r9) {
        MediaCodecInfo.CodecCapabilities r0 = this.A00;
        if (r0 != null) goto L6;
        A06(A03(421, 16, 101));
        return false;
    L6:
        MediaCodecInfo.VideoCapabilities r3 = r0.getVideoCapabilities();
        if (r3 != null) goto L11;
        A06(A03(479, 17, 60));
        return false;
    L11:
        if (A0D(r3, r7, r8, r9) == true) goto L21;
        String r4 = A03(513, 1, 73);
        if (r7 < r8) goto L15;
    L16:
        A06(A03(458, 21, 100) + r7 + r4 + r8 + r4 + r9);
        return false;
    L15:
        if (A0D(r3, r8, r7, r9) == false) goto L16;
        A05(A03(437, 21, 29) + r7 + r4 + r8 + r4 + r9);
        return true;
    L21:
        return true;
    }

    public final boolean A0I(String r12) {
        if (r12 != null) goto L5;
    L6:
        return true;
    L5:
        if (this.A01 == null) goto L6;
        String r3 = AbstractC3354Hs.A05(r12);
        if (A08[4].charAt(25) == 'Z') goto L32;
        String[] r2 = A08;
        r2[7] = "DCoMJKO3SQRZ9AZ8Punft1OMrNVoZ9FQ";
        r2[1] = "kGwQMpRYxL2xz4mLYOs80Kob4iU3fTuT";
        if (r3 != null) goto L12;
        return true;
    L12:
        boolean r4 = this.A01.equals(r3);
        String r5 = A03(4, 2, 120);
        String codecMimeType = A08[6];
        if (codecMimeType.charAt(14) == 'p') goto L32;
        A08[6] = "vbTHdtkviQLZpSNmsPVzchXkRABJSF9Q";
        if (r4 == true) goto L18;
        A06(A03(324, 11, 19) + r12 + r5 + r3);
        return false;
    L18:
        Pair<Integer, Integer> r8 = DR.A02(r12);
        if (r8 != null) goto L21;
        return true;
    L21:
        MediaCodecInfo.CodecProfileLevel[] r7 = A0J();
        int r6 = r7.length;
        int r9 = 0;
    L22:
        if (r9 >= r6) goto L29;
        MediaCodecInfo.CodecProfileLevel r10 = r7[r9];
        if (r10.profile != ((Integer) r8.first).intValue()) goto L28;
        if (r10.level < ((Integer) r8.second).intValue()) goto L28;
        return true;
    L28:
        r9 = r9 + 1;
        goto L22
    L29:
        A06(A03(335, 20, 123) + r12 + r5 + r3);
        return false;
    L32:
        throw new RuntimeException();
    }

    public final MediaCodecInfo.CodecProfileLevel[] A0J() {
        MediaCodecInfo.CodecCapabilities r0 = this.A00;
        if (r0 == null) goto L7;
        if (r0.profileLevels == null) goto L7;
        return this.A00.profileLevels;
    L7:
        return new MediaCodecInfo.CodecProfileLevel[0];
    }
}
