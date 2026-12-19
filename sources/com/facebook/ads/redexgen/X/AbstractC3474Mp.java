package com.facebook.ads.redexgen.X;

import com.facebook.ads.NativeAdLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Mp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC3474Mp {
    public static String[] A00;
    public static final int A01 = 0;
    public static final int A02 = 0;
    public static final int A03 = 0;

    static {
        A00 = new String[]{"Mh7OQPY25mJ4xZdJdnJU4lIWxnSb2W80", "uMvQGqYS2R9kLiwAhxbB5gyg9uPLoFmG", "JD8RnvPxGeaTxsc34jN0O6vhnDfoaLvm", "v", "yiVoJ6", "bh6EDcFJy1WMlrC6ew5uNV", "HsXTYL", "k"};
        A01 = (int) (LD.A02 * 200.0f);
        A03 = (int) (LD.A02 * 200.0f);
        A02 = (int) (LD.A02 * 50.0f);
    }

    public static AnonymousClass13 A00(NativeAdLayout r0) {
        if (r0 != null) goto L6;
        return AnonymousClass13.A05;
    L6:
        if (A03(r0) == false) goto L10;
        return AnonymousClass13.A06;
    L10:
        return AnonymousClass13.A04;
    }

    public static AbstractC3473Mo A01(C3780Yn r4, J2 r5, String r6, NativeAdLayout r7) {
        if (r7 != null) goto L5;
        return null;
    L5:
        int h = r7.getWidth();
        int w = r7.getHeight();
        int r0 = A01;
        if (h < r0) goto L11;
        if (w < r0) goto L11;
        return new U4(r4, r5, r6);
    L11:
        if (h >= A03) goto L13;
    L16:
        return null;
    L13:
        if (w < A02) goto L16;
        return new U5(r4, r5, r6);
    }

    public static U6 A02(C3780Yn r1, J2 r2, String r3, C29551a r4, MD r5, MC r6) {
        return new U6(r1, r2, r3, r4, r5, r6);
    }

    public static boolean A03(NativeAdLayout r4) {
        int h = r4.getWidth();
        int r5 = r4.getHeight();
        int w = A01;
        if (h < w) goto L6;
        if (r5 < w) goto L6;
    L11:
        return false;
    L6:
        if (h < A03) goto L14;
        int r3 = A02;
        if (A00[5].length() != 22) goto L10;
        A00[5] = "hhrIY4o6fKEkU42z4UVpb3";
        if (r5 >= r3) goto L11;
    L10:
        throw new RuntimeException();
    L14:
        return true;
    }
}
