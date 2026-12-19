package com.facebook.ads.internal.protocol;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final enum AdPlacementType extends Enum<AdPlacementType> {
    public static byte[] A01;
    public static final /* synthetic */ AdPlacementType[] A02 = null;
    public static final AdPlacementType BANNER = null;
    public static final AdPlacementType INTERSTITIAL = null;
    public static final AdPlacementType NATIVE = null;
    public static final AdPlacementType NATIVE_BANNER = null;
    public static final AdPlacementType REWARDED_VIDEO = null;
    public static final AdPlacementType UNKNOWN = null;
    public String A00;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 99);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A01 = new byte[]{20, 19, 32, 32, 23, 36, 35, 40, 46, 31, 44, 45, 46, 35, 46, 35, 27, 38, 38, 25, 44, 33, 46, 29, 4, -9, 10, -1, 12, -5, 21, -8, -9, 4, 4, -5, 8, -40, -53, -35, -57, -40, -54, -53, -54, -27, -36, -49, -54, -53, -43, 22, 15, 12, 15, 16, 24, 15, -44, -45, -32, -32, -41, -28, -35, -30, -24, -39, -26, -25, -24, -35, -24, -35, -43, -32, 30, 17, 36, 25, 38, 21, -32, -45, -26, -37, -24, -41, -47, -44, -45, -32, -32, -41, -28, 57, 44, 62, 40, 57, 43, 44, 43, 38, 61, 48, 43, 44, 54, -25, -32, -35, -32, -31, -23, -32};
    }

    static {
        A01();
        AdPlacementType r11 = new AdPlacementType(A00(0, 6, 111), 0, A00(58, 6, 15));
        BANNER = r11;
        AdPlacementType r9 = new AdPlacementType(A00(6, 12, 119), 1, A00(64, 12, 17));
        INTERSTITIAL = r9;
        AdPlacementType r7 = new AdPlacementType(A00(18, 6, 117), 2, A00(76, 6, 77));
        NATIVE = r7;
        AdPlacementType r5 = new AdPlacementType(A00(24, 13, 83), 3, A00(82, 13, 15));
        NATIVE_BANNER = r5;
        AdPlacementType r3 = new AdPlacementType(A00(37, 14, 35), 4, A00(95, 14, 100));
        REWARDED_VIDEO = r3;
        AdPlacementType r1 = new AdPlacementType(A00(51, 7, 94), 5, A00(109, 7, 15));
        UNKNOWN = r1;
        A02 = new AdPlacementType[]{r11, r9, r7, r5, r3, r1};
    }

    public AdPlacementType(String r1, int r2, String r3) {
        super(r1, r2);
        this.A00 = r3;
    }

    public static AdPlacementType fromString(String r1) {
        if (TextUtils.isEmpty(r1) == true) goto L5;
        return valueOf(r1.toUpperCase(Locale.US));
    L9:
        return UNKNOWN;
    L5:
        return UNKNOWN;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.A00;
    }

    public static AdPlacementType valueOf(String r1) {
        return (AdPlacementType) Enum.valueOf(AdPlacementType.class, r1);
    }

    public static AdPlacementType[] values() {
        return (AdPlacementType[]) A02.clone();
    }
}
