package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class BS extends AbstractC3557Pu {
    public static byte[] A01;
    public static String[] A02;
    public final /* synthetic */ UA A00;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 86);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        byte[] r3 = {17, 4, -1, 0, 10, -28, 9, 15, 0, 13, 14, 15, 4, 15, -4, 7, -32, 17, 0, 9, 15};
        String[] r2 = A02;
        String r1 = r2[6];
        String r4 = r2[3];
        if (r1.charAt(4) != r4.charAt(4)) goto L5;
        A02[2] = "e0kN46odqljBIthjpUkTXG9hdDsWHsKW";
        A01 = r3;
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A02 = new String[]{"OtZHHid0c6Ryk9CDDBq47ngXcNldIUWH", "JwrlVwQ54E2WwwQvkywQUOYHwL6g1bho", "WFiM5IPZvaQ4xMZm5xgvQ3FNROoMY2Kr", "al6ZIECO6LO12zMiuvYELaWNpYKDhozx", "wYAPbQwhGVteNN6MGdL8gA6824n9AnKf", "jTihIhEYsz4XSFMEjn7OlZEBUOzI3KNS", "mXaQIkSzTCVxPQuz9HLogqhmhIjgMyMR", "pEgzTi4rZbqmTwficQat67UuNHBZNbaD"};
        A01();
    }

    public BS(UA r1) {
        this.A00 = r1;
    }

    private final void A02(C9H r5) {
        UA.A00(this.A00).A44(A00(0, 21, 69), r5);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC31428s
    public final /* bridge */ /* synthetic */ void A03(C31408q r1) {
        A02((C9H) r1);
    }
}
