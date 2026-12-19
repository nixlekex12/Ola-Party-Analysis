package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import okio.Utf8;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class YQ implements C0T {
    public static byte[] A01;
    public static String[] A02;
    public final C31087f A00;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 90);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        String[] r2 = A02;
        String r1 = r2[1];
        String r0 = r2[4];
        if (r1.length() != r0.length()) goto L5;
        String[] r3 = A02;
        r3[0] = "mKsg4hxQhHaV0fiKABuoeRg1A6SJU8YP";
        r3[2] = "TgUrCFxQKf96ICwhyLjRHk1rYV6JKdAm";
        A01 = new byte[]{-91, -111, -94, -120, -18, 29, 22, 22, 13, 20, -12, 35, 28, 28, 19, 26, -24, -50, -3, 12, 34, -16, 33, 16, 25, 31, 10, -37, -22, -29, -29, -38, -31, 57, 72, 65, 65, 56, Utf8.REPLACEMENT_BYTE, 50, Utf8.REPLACEMENT_BYTE, 66, 58, 58, 56, 55};
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A02 = new String[]{"EcOoOPxvgIM5VM8gU5MNIX90mja3CaI7", "nhJ", "HCYDUCxXnFbS3htlRPDiG7BoiyzyMxIV", "Fv3YAwH75PiBj9X6AN971g", "yIx", "", "9xkhFmOksAfwag3lVFNPfz", "xjMRz"};
        A01();
    }

    public YQ(C31087f r1) {
        this.A00 = r1;
    }

    private void A02(int r7, String r8, JSONObject r9, boolean r10, int r11) {
        C8B r5 = new C8B(A00(4, 6, 78));
        r5.A07(r9);
        r5.A05(1);
        r5.A09(r10);
        r5.A04(r11);
        r9.put(A00(33, 13, 121), AnonymousClass84.A0H(this.A00));     // Catch: JSONException -> L8
    L4:
        this.A00.A07().A9b(A00(27, 6, 27), r7 + 4000, r5);
        if (this.A00.A04().A8z() == false) goto L11;
        String r0 = A00(10, 8, 84) + r8 + A00(0, 1, 35) + r7 + A00(1, 3, 14) + r9.toString();
        return;
    }

    public static boolean A03(C0V r5) {
        C0V[] r4 = YI.A06;
        int r3 = r4.length;
        int r1 = 0;
    L3:
        if (r1 >= r3) goto L13;
        if (r4[r1].equals(r5) == true) goto L6;
        r1 = r1 + 1;
        goto L3
    L6:
        String[] r2 = A02;
        String r6 = r2[5];
        String r0 = r2[7];
        if (r6.length() == r0.length()) goto L12;
        String[] r7 = A02;
        r7[0] = "Wnbl1SxbPUMoFXuq6aB18pNeXqZWWzDi";
        r7[2] = "Lc0ARXxjXBXBpMD71LOao0gY4EKFysHu";
        return true;
    L12:
        throw new RuntimeException();
    L13:
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.C0T
    public final void A9c(C0V r7, JSONObject r8, int r9) {
        boolean r4 = A03(r7);
        A02(r7.A02(), r7.toString(), r8, r4, r9);
    }

    @Override // com.facebook.ads.redexgen.X.C0T
    public final void A9x(int r7, JSONObject r8) {
        A02(r7, A00(18, 9, 81) + r7, r8, false, 0);
    }
}
