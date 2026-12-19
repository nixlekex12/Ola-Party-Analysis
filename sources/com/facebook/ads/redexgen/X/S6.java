package com.facebook.ads.redexgen.X;

import com.google.android.gms.location.LocationRequest;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final enum S6 extends Enum<S6> {
    public static byte[] A01;
    public static final /* synthetic */ S6[] A02 = null;
    public static final S6 A03 = null;
    public static final S6 A04 = null;
    public String A00;

    public static String A01(int r2, int r3, int r4) {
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

    public static void A02() {
        A01 = new byte[]{-99, -84, -93, -93, -22, 15, 23, 2, 13, 10, 5, -63, 20, 6, 19, 23, 6, 19, -63, 19, 6, 20, 17, 16, 15, 20, 6, -37, -63, -58, 20, -34, -40, -40, -29, 36, 51, 42, 42, 50, 44, 44, 55};
    }

    static {
        A02();
        S6 r4 = new S6(A01(0, 4, 1), 0, A01(35, 4, LocationRequest.PRIORITY_LOW_POWER));
        A03 = r4;
        S6 r1 = new S6(A01(31, 4, 61), 1, A01(39, 4, 113));
        A04 = r1;
        A02 = new S6[]{r4, r1};
    }

    public S6(String r1, int r2, String r3) {
        super(r1, r2);
        this.A00 = r3;
    }

    public static S6 A00(String r6) {
        S6[] r4 = values();
        int r3 = r4.length;
        int r2 = 0;
    L3:
        if (r2 >= r3) goto L9;
        S6 r1 = r4[r2];
        if (r1.A00.equals(r6) == true) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return r1;
    L9:
        throw new IllegalArgumentException(String.format(Locale.US, A01(4, 27, 75), new Object[]{r6}));
    }

    public static S6 valueOf(String r1) {
        return (S6) Enum.valueOf(S6.class, r1);
    }

    public static S6[] values() {
        return (S6[]) A02.clone();
    }
}
