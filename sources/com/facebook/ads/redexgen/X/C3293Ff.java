package com.facebook.ads.redexgen.X;

import android.net.Uri;
import android.text.TextUtils;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ff, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3293Ff extends AbstractC3913bZ {
    public static byte[] A03;
    public static String[] A04;
    public Map<String, String> A00;
    public boolean A01;
    public final Uri A02;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A03, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 16);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        byte[] r3 = {104, 109, 106, 111, 37, 34, 57, 36, 51, 9, 35, 36, 58, 9, 33, 51, 52, 9, 48, 55, 58, 58, 52, 55, 53, 61};
        if (A04[5].charAt(30) != 'u') goto L5;
        A04[5] = "82m81CO1d0OwjHPL38rD7xdABiLQ6kup";
        A03 = r3;
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A04 = new String[]{"OXbCEMjwdPN5xvU2NT0kKgep5UeL1Sqr", "SX0ygsPxRN6KiRybC8JMsMv996SDI", "L77PzfY5dGd9ppcaJeqEYdg5mL", "qaE4mxmFDXDzve4pMTR5s0xQhV", "rrEUCxltihDw1phZ7LTyezPpJ6vgfWBl", "FdpTQfSalwXKw6iuOYHl49ZbqEAaQDuv", "IFg4N7XoM6S2Rxr", "IzcF2xeWDVSzXIhxKqlgaOjlVHZ1W1Z3"};
        A01();
    }

    public C3293Ff(C3780Yn r8, J2 r9, String r10, Uri r11, Map<String, String> mExtraData) {
        super(r8, r9, r10, null, true, true);
        this.A02 = r11;
        this.A00 = mExtraData;
    }

    public C3293Ff(C3780Yn r1, J2 r2, String r3, Uri r4, Map<String, String> mExtraData, boolean r6) {
        this(r1, r2, r3, r4, mExtraData);
        this.A01 = r6;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3913bZ
    public final EnumC29360g A0D() {
        A0E(this.A00, null);
        return EnumC29360g.A08;
    }

    public final Uri A0G() {
        String r1 = this.A02.getQueryParameter(A00(4, 22, 70));
        if (this.A01 == true) goto L5;
    L8:
        Uri r3 = this.A02;
        String url = A00(0, 4, 20);
        return AbstractC3431Ky.A00(r3.getQueryParameter(url));
    L5:
        if (TextUtils.isEmpty(r1) == true) goto L8;
        return AbstractC3431Ky.A00(r1);
    }
}
