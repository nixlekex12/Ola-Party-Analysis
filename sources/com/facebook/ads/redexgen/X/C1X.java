package com.facebook.ads.redexgen.X;

import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1X, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1X implements Serializable {
    public static byte[] A04 = null;
    public static String[] A05 = null;
    public static final long serialVersionUID = 351643298236575729L;
    public final String A00;
    public final String A01;
    public final String A02;
    public final String A03;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A04, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 77);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A04 = new byte[]{121, -7, -31, -13, -16, -16, -29, -20, -31, -9, -5, -23, -33, -29, -49, -36, -30, -41, -30, -25, -21};
    }

    static {
        A05 = new String[]{"fMgCBjwnSPLlGmCQgsSLupdT7pqDzyp4", "yUS8gRlB2MWxUDhPAJrAYtkWaSt8qz4B", "dBasyOwTmlOZTCbIWWmvB1g7E", "RqaXhgYUvoqEq", "F0nm8JPdbdm", "Y401XUNRFDrr9SfWxNZZjZ9oz", "LA5HjnpgcUFB3", "MK9sfwjFqBk"};
        A02();
    }

    public C1X(C1W r2) {
        this.A02 = C1W.A00(r2);
        this.A03 = C1W.A01(r2);
        this.A00 = C1W.A02(r2);
        this.A01 = C1W.A03(r2);
    }

    public /* synthetic */ C1X(C1W r1, C1V r2) {
        this(r1);
    }

    public static String A01(String r3, String r4, int r5) {
        String r6 = r3.replace(A00(1, 10, 49), r4);
        String r7 = A00(0, 0, 15);
        if (r5 <= 0) goto L5;
        StringBuilder r8 = new StringBuilder().append(r5);
        String updatedString = A00(0, 1, 12);
        r7 = r8.append(updatedString).toString();
    L5:
        String updatedString2 = A00(11, 10, 33);
        String r9 = r6.replace(updatedString2, r7);
        String updatedString3 = A05[7];
        if (updatedString3.length() == 29) goto L10;
        A05[4] = "HwfJGa76I4tQ";
        return r9;
    L10:
        throw new RuntimeException();
    }

    public final String A03() {
        return this.A00;
    }

    public final String A04() {
        return this.A01;
    }

    public final String A05() {
        return this.A02;
    }

    public final String A06(String r2, int r3) {
        return A01(this.A03, r2, r3);
    }
}
