package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class ES extends AbstractC3555Ps {
    public static String[] A01;
    public final /* synthetic */ C30645h A00;

    static {
        A01 = new String[]{"LKWkJLHWeQBpKWa7UOr", "n3GVMd2hYWvpJPgcK7G8gwhDICX0QRvF", "xWguot5bGbOrngmksJGOGVnUcrOeX8Yq", "Ofa75S47Yg9dCpk5kJ8", "1S7QAm0fWcEMmp0r33MjAmGaqGODAsQ1", "zqFnCLlNx7sTkxdlo9MHaJoU5FTNnDPM", "mLEAh1LmjQI6neJU4JsNwDaurLCI0CwU", "tuKdoZnhl5Xw"};
    }

    public ES(C30645h r1) {
        this.A00 = r1;
    }

    private final void A00(C3556Pt r4) {
        if (this.A00.A08 == null) goto L5;
        V2.A0L(this.A00.A08.getInternalNativeAd()).A1c(false, true);
    L5:
        C30645h.A00(this.A00).onError();
        String[] r2 = A01;
        String r1 = r2[6];
        String r3 = r2[2];
        if (r1.charAt(12) != r3.charAt(12)) goto L8;
        String[] r5 = A01;
        r5[0] = "vYhRUt1P8SC0fadBpCg";
        r5[3] = "IJBm98yQ9J9eGhRKk2w";
        return;
    L8:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC31428s
    public final /* bridge */ /* synthetic */ void A03(C31408q r1) {
        A00((C3556Pt) r1);
    }
}
