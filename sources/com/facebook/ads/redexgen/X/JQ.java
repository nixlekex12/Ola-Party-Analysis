package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.api.NativeAdRatingApi;
import java.util.Arrays;
import org.json.JSONObject;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class JQ implements NativeAdRatingApi {
    public static byte[] A02;
    public static String[] A03;
    public final double A00;
    public final double A01;

    public static String A01(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A02, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        String[] r2 = A03;
        String r1 = r2[3];
        String r9 = r2[0];
        if (r1.charAt(20) == r9.charAt(20)) goto L11;
        String[] r10 = A03;
        r10[6] = "2hoOF1EBiwOhqbt1DT56iNDNNWb8yQHz";
        r10[2] = "W6hI53UtRDHSRmbx8lgXTECIFUbvBxjr";
        if (r7 >= r8) goto L9;
        r3[r7] = (byte) ((r3[r7] ^ r6) ^ 92);
        r7 = r7 + 1;
        goto L3
    L9:
        return new String(r3);
    L11:
        throw new RuntimeException();
    }

    public static void A02() {
        A02 = new byte[]{113, 97, 99, 110, 103, 100, 115, 126, 103, 119};
    }

    static {
        A03 = new String[]{"toY9r3GQ2V7oewvjptOzxrS3bXTXc0RA", "sNtoNgmSnc6mPwk", "sqn4euFoJMrOy6w1WzpNZbp0V46mSpuW", "EIfja0hemr4BNawwCcQfaPCPd3YJxnrU", "sMAw2w80fDiQYhU2W3UNXvphSzhcHd9d", "R2iCm9V8pMi0V4JYCgbimpTTwdawvKsh", "0MIfAaRYFlqcluCsT0Dbw6pT1oX0sCn1", "WyAiIZ6R26Fzk5qwkokaejcEGkdnjEqF"};
        A02();
    }

    public JQ(double r1, double r3) {
        this.A01 = r1;
        this.A00 = r3;
    }

    public static JQ A00(JSONObject r10) {
        if (r10 != null) goto L5;
        return null;
    L5:
        String r3 = A01(5, 5, 78);
        if (A03[1].length() != 15) goto L8;
        A03[5] = "RjFVMQXNPaplscouVMfMFZlHjMQAuEdy";
        double r2 = r10.optDouble(r3, 0.0d);
        double mValue = r10.optDouble(A01(0, 5, 94), 0.0d);
        if (r2 != 0.0d) goto L12;
    L16:
        return null;
    L12:
        if (A03[5].charAt(0) != 'R') goto L8;
        String[] r6 = A03;
        r6[6] = "dPMTjBEXFaKbbBBBm4MCfcS4F7X28Hbr";
        r6[2] = "0dli5ldtNE7riKXsyOdCpznATSfs344b";
        if (mValue == 0.0d) goto L16;
        return new JQ(r2, mValue);
    L8:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.internal.api.NativeAdRatingApi
    public final double getScale() {
        return this.A00;
    }

    @Override // com.facebook.ads.internal.api.NativeAdRatingApi
    public final double getValue() {
        return this.A01;
    }
}
