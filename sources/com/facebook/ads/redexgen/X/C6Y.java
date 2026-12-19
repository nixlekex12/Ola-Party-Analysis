package com.facebook.ads.redexgen.X;

import com.google.android.gms.location.LocationRequest;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6Y, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C6Y {
    public static byte[] A09;
    public long A00;
    public Integer A01;
    public String A02;
    public String A03;
    public boolean A04;
    public boolean A05;
    public final String A06;
    public final String A07;
    public final String A08;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A09, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 16);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A09 = new byte[]{-77, -74, -88, -85};
    }

    public C6Y(String r4, String r5, String r6) {
        this.A03 = A00(0, 0, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY);
        this.A02 = A00(0, 4, 55);
        this.A00 = -1;
        this.A08 = r4;
        this.A07 = r5;
        this.A06 = r6;
        this.A01 = null;
    }

    public C6Y(String r4, String r5, String r6, long r7) {
        this.A03 = A00(0, 0, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY);
        this.A02 = A00(0, 4, 55);
        this.A00 = -1;
        this.A08 = r4;
        this.A07 = r5;
        this.A06 = r6;
        this.A01 = null;
        this.A00 = r7;
    }
}
