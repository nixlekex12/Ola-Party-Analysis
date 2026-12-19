package com.facebook.ads.redexgen.X;

import com.applovin.mediation.MaxErrorCodes;
import com.google.android.gms.location.LocationRequest;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class CJ {
    public static byte[] A01;
    public static String[] A02;
    public static final int A03 = 0;
    public static final int A04 = 0;
    public static final int A05 = 0;
    public static final int A06 = 0;
    public static final int A07 = 0;
    public static final int A08 = 0;
    public static final int A09 = 0;
    public static final int A0A = 0;
    public static final int A0B = 0;
    public static final int A0C = 0;
    public static final int A0D = 0;
    public static final int A0E = 0;
    public static final int A0F = 0;
    public static final int A0G = 0;
    public static final int A0H = 0;
    public static final int A0I = 0;
    public static final int A0J = 0;
    public static final int A0K = 0;
    public static final int A0L = 0;
    public static final int A0M = 0;
    public static final int A0N = 0;
    public static final int A0O = 0;
    public static final int A0P = 0;
    public static final int A0Q = 0;
    public static final int A0R = 0;
    public static final int A0S = 0;
    public static final int A0T = 0;
    public static final int A0U = 0;
    public static final int A0V = 0;
    public static final int A0W = 0;
    public static final int A0X = 0;
    public static final int A0Y = 0;
    public static final int A0Z = 0;
    public static final int A0a = 0;
    public static final int A0b = 0;
    public static final int A0c = 0;
    public static final int A0d = 0;
    public static final int A0e = 0;
    public static final int A0f = 0;
    public static final int A0g = 0;
    public static final int A0h = 0;
    public static final int A0i = 0;
    public static final int A0j = 0;
    public static final int A0k = 0;
    public static final int A0l = 0;
    public static final int A0m = 0;
    public static final int A0n = 0;
    public static final int A0o = 0;
    public static final int A0p = 0;
    public static final int A0q = 0;
    public static final int A0r = 0;
    public static final int A0s = 0;
    public static final int A0t = 0;
    public static final int A0u = 0;
    public static final int A0v = 0;
    public static final int A0w = 0;
    public static final int A0x = 0;
    public static final int A0y = 0;
    public static final int A0z = 0;
    public static final int A10 = 0;
    public static final int A11 = 0;
    public static final int A12 = 0;
    public static final int A13 = 0;
    public static final int A14 = 0;
    public static final int A15 = 0;
    public static final int A16 = 0;
    public static final int A17 = 0;
    public static final int A18 = 0;
    public static final int A19 = 0;
    public static final int A1A = 0;
    public static final int A1B = 0;
    public static final int A1C = 0;
    public static final int A1D = 0;
    public static final int A1E = 0;
    public static final int A1F = 0;
    public static final int A1G = 0;
    public static final int A1H = 0;
    public static final int A1I = 0;
    public static final int A1J = 0;
    public static final int A1K = 0;
    public static final int A1L = 0;
    public static final int A1M = 0;
    public static final int A1N = 0;
    public static final int A1O = 0;
    public static final int A1P = 0;
    public static final int A1Q = 0;
    public static final int A1R = 0;
    public static final int A1S = 0;
    public static final int A1T = 0;
    public static final int A1U = 0;
    public static final int A1V = 0;
    public static final int A1W = 0;
    public static final int A1X = 0;
    public final int A00;

    public static String A03(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 48);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A04() {
        byte[] r3 = {74, 9, 20, 87, 15, 15, 22, 23, 32, 34, 108, 114, 0, 13, 0, 2, 115, 100, 113, 35, 76, 91, 78, 30, 54, 33, 52, 20, 101, 48, 54, 62, 49, 51, Utf8.REPLACEMENT_BYTE, Utf8.REPLACEMENT_BYTE, 88, 84, 13, 15, 65, 86, 86, 81, 14, 88, 92, 89, Utf8.REPLACEMENT_BYTE, 58, 56, 104, 46, 43, 62, 43, 59, 59, 43, 44, 41, 40, 46, 126, 23, 7, 0, 16, 47, Utf8.REPLACEMENT_BYTE, 56, 46, 67, 83, 84, 79, 80, 64, 71, 88, 115, 117, 59, 37, 82, 83, 67, 68, 106, 99, 124, 123, 73, 65, 95, 75, 102, 109, 96, 98, 47, 36, 41, 60, 75, 93, 74, 93, 17, 5, 26, 22, 62, 44, 33, 40, 76, 64, 72, 86, 1, 12, 31, 88, 104, 118, 99, 49, 118, 104, 125, 93, 37, 32, Utf8.REPLACEMENT_BYTE, 56, 118, 106, 121, 119, 57, 48, 53, 32, 74, 67, 79, 67, 51, 58, 55, Utf8.REPLACEMENT_BYTE, 75, 67, 71, 72, 22, 30, 19, 31, 61, 53, 36, 49, 72, 76, 75, 67, 84, 86, 86, 95, 122, 120, 120, 97, 18, 15, 75, 30, 13, 16, 84, 22, 54, 45, 62, 35, 114, 105, 119, 123, 125, 114, 126, 118, 117, 100, 118, 117, 85, 87, 74, 79, 18, 17, 17, 10, 58, 123, 127, 122, 109, 127, 119, 113, 0, 18, 26, 9, 75, 89, 85, 74, 113, 99, 117, 96, 118, 103, 98, 117, 16, 0, 11, 10, 100, 116, 127, 122, 0, 22, 29, 16, 89, 77, 90, 78, 25, 3, 14, 18, 70, 92, 91, 83, 10, 22, 14, 13, 28, 27, 92, 11, 52, 51, 37, 43, 43, 44, 59, 55, 5, 2, 6, 6, 31, 24, 31, 15, 87, 80, 87, 64, 41, 46, 41, 41, 7, 0, 7, 14, 110, 105, 105, 110, 7, 0, 14, 70, 38, 35, 102, 49, 40, 57, 50, Utf8.REPLACEMENT_BYTE, 122, 104, 106, 122, 90, 72, 70, 74, 55, 40, 43, 39, 114, 116, 103, 96, 48, 54, 37, 47, 113, 119, 96, 125, 20, 18, 21, 14, 60, 48, 123, 47, 13, 28, 12, 25, 3, 3, 31, 18, 67, 88, 93, 81, 113, 119, 55, Utf8.REPLACEMENT_BYTE, 94, 88, 24, 17, 112, 118, 101, 69, 66, 84, 67, 80, 127, 126, 124, 124};
        if (A02[1].length() != 1) goto L5;
        String[] r2 = A02;
        r2[0] = "9urlqVBgzNu2lPEtqyYfCO2dhYlEYkJ4";
        r2[5] = "Fy8yYmAF0GIgc5OhzJupzMhc6ob0RfIG";
        A01 = r3;
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A02 = new String[]{"2XyxPCiilzljguSsu4pGvmSFqHuWkoJe", "g", "wMW4OPeJECh2ZkwoYiApXMXnqUEtQuPd", "GR", "EhJM0Q80CeiIJrlXNLqbcFQzRLxkFlf7", "fAR2mqBd5uVx168qVX1Rgp4rBcKV4sud", "wZX2QCQ2RNkLqVcCCrLrgFB2S", "I3UDOxEYE9hNMyKmBrAakA4JcdpMHPAe"};
        A04();
        A0V = IF.A08(A03(112, 4, LocationRequest.PRIORITY_LOW_POWER));
        A07 = IF.A08(A03(16, 4, 34));
        A08 = IF.A08(A03(20, 4, 29));
        A0Y = IF.A08(A03(124, 4, 48));
        A0X = IF.A08(A03(120, 4, 89));
        A0t = IF.A08(A03(208, 4, 121));
        A0E = IF.A08(A03(44, 4, 90));
        A0c = IF.A08(A03(140, 4, 100));
        A0l = IF.A08(A03(176, 4, 79));
        A04 = IF.A08(A03(0, 4, 84));
        A1W = IF.A08(A03(364, 4, 5));
        A0b = IF.A08(A03(136, 4, 42));
        A15 = IF.A08(A03(256, 4, 73));
        A05 = IF.A08(A03(8, 4, 113));
        A0F = IF.A08(A03(48, 4, 107));
        A0N = IF.A08(A03(80, 4, 38));
        A0I = IF.A08(A03(60, 4, 125));
        A0J = IF.A08(A03(64, 4, 67));
        A0L = IF.A08(A03(72, 4, 23));
        A0M = IF.A08(A03(76, 4, 4));
        A0K = IF.A08(A03(68, 4, 123));
        A0H = IF.A08(A03(56, 4, 111));
        A1I = IF.A08(A03(308, 4, 62));
        A1J = IF.A08(A03(312, 4, 30));
        A1N = IF.A08(A03(328, 4, 53));
        A1O = IF.A08(A03(332, 4, 80));
        A13 = IF.A08(A03(248, 4, 90));
        A0k = IF.A08(A03(172, 4, 39));
        A0o = IF.A08(A03(188, 4, 47));
        A1M = IF.A08(A03(324, 4, 116));
        A0e = IF.A08(A03(148, 4, 110));
        A0i = IF.A08(A03(164, 4, 21));
        A17 = IF.A08(A03(264, 4, 119));
        A09 = IF.A08(A03(24, 4, 103));
        A0Z = IF.A08(A03(org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3, 4, 46));
        A0T = IF.A08(A03(LocationRequest.PRIORITY_LOW_POWER, 4, 30));
        A0j = IF.A08(A03(168, 4, 9));
        A1L = IF.A08(A03(320, 4, 54));
        A0n = IF.A08(A03(184, 4, 107));
        A0g = IF.A08(A03(156, 4, 75));
        A1K = IF.A08(A03(316, 4, 115));
        A0O = IF.A08(A03(84, 4, 7));
        A0P = IF.A08(A03(88, 4, 63));
        A0d = IF.A08(A03(144, 4, 23));
        A0W = IF.A08(A03(116, 4, 20));
        A1B = IF.A08(A03(280, 4, 20));
        A0s = IF.A08(A03(MaxErrorCodes.NO_FILL, 4, 82));
        A14 = IF.A08(A03(252, 4, 5));
        A10 = IF.A08(A03(236, 4, 39));
        A0z = IF.A08(A03(232, 4, 83));
        A1H = IF.A08(A03(304, 4, 108));
        A0S = IF.A08(A03(100, 4, 122));
        A0R = IF.A08(A03(96, 4, 51));
        A0U = IF.A08(A03(108, 4, 71));
        A0v = IF.A08(A03(216, 4, 67));
        A0u = IF.A08(A03(212, 4, 46));
        A0y = IF.A08(A03(228, 4, 53));
        A12 = IF.A08(A03(244, 4, 26));
        A1R = IF.A08(A03(344, 4, 70));
        A11 = IF.A08(A03(240, 4, 67));
        A0q = IF.A08(A03(196, 4, 53));
        A03 = IF.A08(A03(4, 4, 107));
        A1S = IF.A08(A03(348, 4, 5));
        A0m = IF.A08(A03(180, 4, 80));
        A1E = IF.A08(A03(292, 4, 45));
        A1C = IF.A08(A03(284, 4, 106));
        A0D = IF.A08(A03(40, 4, 18));
        A1A = IF.A08(A03(276, 4, 92));
        A1D = IF.A08(A03(288, 4, 68));
        A1F = IF.A08(A03(296, 4, 68));
        A18 = IF.A08(A03(268, 4, LocationRequest.PRIORITY_LOW_POWER));
        A0C = IF.A08(A03(36, 4, 11));
        A1P = IF.A08(A03(336, 4, 120));
        A1X = IF.A08(A03(368, 4, 56));
        A19 = IF.A08(A03(272, 4, 70));
        A0A = IF.A08(A03(28, 4, 54));
        A0w = IF.A08(A03(220, 4, 8));
        A0x = IF.A08(A03(224, 4, 50));
        A1Q = IF.A08(A03(340, 4, 72));
        A0h = IF.A08(A03(160, 4, 96));
        A0a = IF.A08(A03(132, 4, 124));
        A0f = IF.A08(A03(152, 4, 22));
        A0p = IF.A08(A03(192, 4, 35));
        A0G = IF.A08(A03(52, 4, 122));
        A0Q = IF.A08(A03(92, 4, 28));
        A16 = IF.A08(A03(260, 4, 95));
        A1G = IF.A08(A03(300, 4, 101));
        A0r = IF.A08(A03(CrashConfig.DEFAULT_MAX_NO_OF_LINES, 4, 21));
        A1T = IF.A08(A03(352, 4, 55));
        A1U = IF.A08(A03(356, 4, 24));
        A1V = IF.A08(A03(360, 4, 54));
        A0B = IF.A08(A03(32, 4, 98));
        A06 = IF.A08(A03(12, 4, 81));
    }

    public CJ(int r1) {
        this.A00 = r1;
    }

    public static int A00(int r1) {
        return 16777215 & r1;
    }

    public static int A01(int r0) {
        return (r0 >> 24) & 255;
    }

    public static String A02(int r4) {
        return A03(0, 0, 81) + ((char) ((r4 >> 24) & 255)) + ((char) ((r4 >> 16) & 255)) + ((char) ((r4 >> 8) & 255)) + ((char) (r4 & 255));
    }

    public String toString() {
        return A02(this.A00);
    }
}
