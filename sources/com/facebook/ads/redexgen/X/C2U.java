package com.facebook.ads.redexgen.X;

import com.google.android.gms.location.LocationRequest;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2U, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final enum C2U extends Enum<C2U> {
    public static byte[] A01;
    public static final /* synthetic */ C2U[] A02 = null;
    public static final C2U A03 = null;
    public static final C2U A04 = null;
    public static final C2U A05 = null;
    public final String A00;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 99);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A01 = new byte[]{66, 67, 78, 79, 15, 14, 15, 4, 91, 76, 89, 70, 91, 93, 119, 118, 123, 122, 21, 20, 21, 30, 23, 0, 21, 10, 23, 17};
    }

    static {
        A01();
        C2U r6 = new C2U(A00(8, 6, 106), 0, A00(22, 6, 6));
        A05 = r6;
        C2U r4 = new C2U(A00(0, 4, LocationRequest.PRIORITY_NO_POWER), 1, A00(14, 4, 124));
        A03 = r4;
        C2U r1 = new C2U(A00(4, 4, 34), 2, A00(18, 4, 24));
        A04 = r1;
        A02 = new C2U[]{r6, r4, r1};
    }

    public C2U(String r1, int r2, String r3) {
        super(r1, r2);
        this.A00 = r3;
    }

    public final String A02() {
        return this.A00;
    }

    public static C2U valueOf(String r1) {
        return (C2U) Enum.valueOf(C2U.class, r1);
    }

    public static C2U[] values() {
        return (C2U[]) A02.clone();
    }
}
