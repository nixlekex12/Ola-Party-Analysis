package com.facebook.ads.redexgen.X;

import com.google.android.gms.location.LocationRequest;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7Y, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final enum C7Y extends Enum<C7Y> {
    public static byte[] A00;
    public static String[] A01;
    public static final /* synthetic */ C7Y[] A02 = null;
    public static final C7Y A03 = null;
    public static final C7Y A04 = null;
    public static final C7Y A05 = null;
    public static final C7Y A06 = null;
    public static final C7Y A07 = null;
    public static final C7Y A08 = null;
    public static final C7Y A09 = null;
    public static final C7Y A0A = null;
    public static final C7Y A0B = null;
    public static final C7Y A0C = null;
    public static final C7Y A0D = null;
    public static final C7Y A0E = null;
    public static final C7Y A0F = null;
    public static final C7Y A0G = null;
    public static final C7Y A0H = null;
    public static final C7Y A0I = null;

    public static String A00(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A00, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        if (A01[1].length() == 7) goto L11;
        String[] r2 = A01;
        r2[5] = "N6xF9rR52YV8YEOBA61RWKACjwLFpOal";
        r2[0] = "9lI84e7XMJCEHu7uA5OKUKZwzRXjipC4";
        if (r7 >= r8) goto L9;
        r3[r7] = (byte) ((r3[r7] - r6) - 41);
        r7 = r7 + 1;
        goto L3
    L9:
        return new String(r3);
    L11:
        throw new RuntimeException();
    }

    public static void A01() {
        A00 = new byte[]{-97, -86, -86, 123, -121, -122, -117, -116, -118, -115, 123, -116, -121, -118, -105, -118, 125, -117, -115, -124, -116, -114, -95, -116, -114, -103, -99, -110, -104, -105, -88, -103, -118, -101, -118, -106, -114, -99, -114, -101, -105, -86, -94, -98, -101, -107, -101, -90, -79, -98, -95, -87, -105, -92, -79, -108, -95, -89, -96, -106, -69, -50, -58, -62, -65, -71, -65, -54, -43, -53, -58, -58, -69, -56, -43, -72, -59, -53, -60, -70, -56, -53, -57, -50, -58, -91, -87, -84, -88, -91, -97, -91, -80, -69, -88, -85, -77, -95, -82, -69, -98, -85, -79, -86, -96, -29, -25, -22, -26, -29, -35, -29, -18, -7, -17, -22, -22, -33, -20, -7, -36, -23, -17, -24, -34, -120, -117, 127, 125, -120, -101, -110, 125, -114, -123, 125, 126, -120, -127, -67, -64, -56, -74, -61, -48, -77, -64, -58, -65, -75, -125, -120, 124, 121, -122, -117, 125, -121, 121, -79, -94, -77, -94, -82, -90, -75, -90, -77, -104, -117, -119, -117, -113, -100, -117, -104, -54, -67, -53, -57, -51, -54, -69, -67, -41, -50, -71, -54, -63, -71, -70, -60, -67, -44, -57, -42, -41, -44, -48, -65, -70, -70, -81, -68, -55, -84, -71, -65, -72, -82};
    }

    static {
        A01 = new String[]{"ErY0P3cLXtwrTQQ8AaevOJsLoOIjf8Vw", "5r0t8dyi", "9auVm36bokeF7hBifK", "Yb4G3rkI5nMioq4UjOOwWhO2qlazISB5", "UwkWzl2MRtUAPiPmZ2pCt01Egbad", "smzz0KdPRXZYPP4XACCeK52FLPVIfRsV", "AKjKXgMsYucWUUC1InTc", "yyhqIOp1fbaB9n9gzG"};
        A01();
        C7Y r18 = new C7Y(A00(80, 5, 89), 0);
        A08 = r18;
        C7Y r17 = new C7Y(A00(125, 14, 19), 1);
        A0B = r17;
        C7Y r14 = new C7Y(A00(176, 17, 79), 2);
        A0G = r14;
        C7Y r13 = new C7Y(A00(21, 19, 32), 3);
        A05 = r13;
        C7Y r12 = new C7Y(A00(168, 8, 29), 4);
        A0F = r12;
        C7Y r11 = new C7Y(A00(159, 9, 56), 5);
        A0E = r11;
        C7Y r10 = new C7Y(A00(193, 6, 89), 6);
        A0H = r10;
        C7Y r9 = new C7Y(A00(3, 18, 15), 7);
        A04 = r9;
        C7Y r8 = new C7Y(A00(139, 11, 72), 8);
        A0C = r8;
        C7Y r7 = new C7Y(A00(40, 20, 41), 9);
        A06 = r7;
        C7Y r6 = new C7Y(A00(85, 20, 51), 10);
        A09 = r6;
        C7Y r5 = new C7Y(A00(199, 11, 65), 11);
        A0I = r5;
        C7Y r4 = new C7Y(A00(60, 20, 77), 12);
        A07 = r4;
        C7Y r3 = new C7Y(A00(LocationRequest.PRIORITY_NO_POWER, 20, 113), 13);
        A0A = r3;
        C7Y r2 = new C7Y(A00(150, 9, 11), 14);
        A0D = r2;
        C7Y r15 = new C7Y(A00(0, 3, 53), 15);
        A03 = r15;
        A02 = new C7Y[]{r18, r17, r14, r13, r12, r11, r10, r9, r8, r7, r6, r5, r4, r3, r2, r15};
    }

    public C7Y(String r1, int r2) {
        super(r1, r2);
    }

    public static C7Y valueOf(String r1) {
        return (C7Y) Enum.valueOf(C7Y.class, r1);
    }

    public static C7Y[] values() {
        return (C7Y[]) A02.clone();
    }
}
