package com.facebook.ads.redexgen.X;

import android.net.Uri;
import android.text.TextUtils;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3912bY extends AbstractC29370h {
    public static byte[] A02;
    public static String[] A03;
    public static final String A04 = null;
    public final Uri A00;
    public final Map<String, String> A01;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A02, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 96);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        byte[] r3 = {42, 40, 51, 53, 40, 51, 46, 35, 75, 70, 79, 90};
        String[] r2 = A03;
        String r1 = r2[4];
        String r0 = r2[1];
        if (r1.length() == r0.length()) goto L7;
        A03[5] = "wR51MZdRiuTx9tajcMEJR1ABXy";
        A02 = r3;
        return;
    L7:
        throw new RuntimeException();
    }

    static {
        A03 = new String[]{"jy5CHS8ciK95qvgyZPKNzTZ", "EsJYGwS5VmRo2OpDKfhEPxAAyWa", "TXamSNcIJ7UnME9", "aAqXHcETEDrJIQ0", "iKc7fPJ", "AeuUMR7bsIhvkygvb", "MOi5LCZvXht1yXQHfTxaoFALkw", "2sehTzR2RD89PLQKMZ0CUhyomJdrMDfZ"};
        A01();
        A04 = C3912bY.class.getSimpleName();
    }

    public C3912bY(C3780Yn r1, J2 r2, String r3, Uri r4, Map<String, String> mExtraData) {
        super(r1, r2, r3);
        this.A00 = r4;
        this.A01 = mExtraData;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC29370h
    public final EnumC29360g A0C() {
        J4 r7 = J4.A05;
        String r2 = this.A00.getQueryParameter(A00(0, 8, 58));
        if (TextUtils.isEmpty(r2) == false) goto L12;
    L5:
        J2 r6 = this.A01;
        String r5 = this.A02;
        String[] r3 = A03;
        String priorityString = r3[4];
        String r0 = r3[1];
        if (priorityString.length() == r0.length()) goto L10;
        A03[7] = "bcTdT52UhpG9HF3JMoKdCwsgb4e7WHJf";
        r6.A9v(r5, this.A01, this.A00.getQueryParameter(A00(8, 4, 95)), r7);
        return EnumC29360g.A08;
    L10:
        throw new RuntimeException();
    L12:
        r7 = J4.values()[Integer.valueOf(r2).intValue()];     // Catch: Exception -> L11
        goto L5
    }
}
