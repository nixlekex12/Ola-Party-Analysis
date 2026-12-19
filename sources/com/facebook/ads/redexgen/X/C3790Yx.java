package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3790Yx implements AnonymousClass69 {
    public static byte[] A02;
    public static String[] A03;
    public final C6A A00;
    public final String A01;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A02, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 124);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A02 = new byte[]{5, 10, 1, -10, 78, 75, 69};
    }

    static {
        A03 = new String[]{"TFthAsyh9DXeOXmOSrI", "6fWFj2GuIp8edYChPrJEmZ0EGdAH52zr", "1W8BLXCecsGswLg5J6ItB4TJ0IeP92", "LJOYl73w1qtKK7uJcnV", "z6IkqPokH6efARGWKazebLzdy8d5mCY", "2wZEZTk79zqBVt75gMVieTbdYLiT7Zir", "bDoQVkMDKn3JHFmlXSVDRiBYbpx4sGCA", "L28Z4g4sdLlGf5SKMowSfgQKz11TtxJ4"};
        A02();
    }

    public C3790Yx(C6A r1, String r2) {
        this.A00 = r1;
        this.A01 = r2;
    }

    public static C3790Yx A00(JSONObject r4) {
        C6A r3 = C6A.A00(r4.optString(A01(0, 4, 21)));
        String url = r4.optString(A01(4, 3, 93));
        if (r3 == null) goto L5;
        if (url == null) goto L5;
        return new C3790Yx(r3, url);
    L5:
        String[] r2 = A03;
        String url2 = r2[7];
        String r5 = r2[5];
        if (url2.charAt(27) != r5.charAt(27)) goto L8;
        A03[2] = "YX1kth4";
        return null;
    L8:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass69
    public final C6A A8D() {
        return this.A00;
    }

    public final boolean equals(Object r7) {
        if (this == r7) goto L4;
        String[] r2 = A03;
        String r1 = r2[7];
        String r3 = r2[5];
        if (r1.charAt(27) != r3.charAt(27)) goto L12;
        String[] r4 = A03;
        r4[0] = "CUYUmjEQroJXgi3huLe";
        r4[3] = "AnYHMDp1ebtK81SsggF";
        if (r7 == null) goto L19;
        Class<?> r5 = getClass();
        Class<?> r6 = r7.getClass();
        if (A03[2].length() == 31) goto L20;
        A03[4] = "McBoxOwAJvKvGI9HKqBnGpNAZAcduNL";
        if (r5 != r6) goto L19;
    L22:
        C3790Yx r8 = (C3790Yx) r7;
        if (this.A00 == r8.A00) goto L26;
        return false;
    L26:
        return this.A01.equals(r8.A01);
    L20:
        if (r5 == r6) goto L22;
    L19:
        return false;
    L12:
        throw new RuntimeException();
    L4:
        if (A03[4].length() != 31) goto L6;
        String[] r9 = A03;
        r9[0] = "7vOCIJjJCX9CoY0eg8O";
        r9[3] = "3BsZIpiI9Segj8T9GPE";
        return true;
    L6:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass69
    public final String getUrl() {
        return this.A01;
    }

    public final int hashCode() {
        int result = this.A00.hashCode();
        int r1 = result * 31;
        int result2 = this.A01.hashCode();
        return r1 + result2;
    }
}
