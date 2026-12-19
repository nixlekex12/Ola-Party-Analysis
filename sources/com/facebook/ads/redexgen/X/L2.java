package com.facebook.ads.redexgen.X;

import com.google.android.gms.location.LocationRequest;
import java.util.Arrays;
import org.json.JSONArray;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final enum L2 extends Enum<L2> {
    public static byte[] A01;
    public static final L2[] A02 = null;
    public static final String A03 = null;
    public static final /* synthetic */ L2[] A04 = null;
    public static final L2 A05 = null;
    public static final L2 A06 = null;
    public static final L2 A07 = null;
    public static final L2 A08 = null;
    public static final L2 A09 = null;
    public static final L2 A0A = null;
    public static final L2 A0B = null;
    public static final L2 A0C = null;
    public static final L2 A0D = null;
    public static final L2 A0E = null;
    public static final L2 A0F = null;
    public static final L2 A0G = null;
    public static final L2 A0H = null;
    public static final L2 A0I = null;
    public static final L2 A0J = null;
    public final int A00;

    public static String A02(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 14);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A03() {
        A01 = new byte[]{-77, -74, -47, -75, -70, -63, -69, -75, -73, -59, -115, -100, -100, -85, -115, -112, 98, 113, 113, -128, 98, 101, -128, 119, 83, -120, -105, -105, -90, -116, -107, -114, -120, -114, -116, -108, -116, -107, -101, -90, -120, -117, 112, 111, 124, 124, 115, -128, -115, -126, 125, -115, 119, 124, -126, 115, -128, -127, -126, 119, -126, 119, 111, 122, -68, -56, -69, -57, -53, -69, -60, -71, -49, -43, -71, -73, -58, -58, -65, -60, -67, 100, 112, 112, 108, 123, 104, 101, 106, 103, 111, 104, 109, 107, 104, 109, 100, 126, 117, 104, 99, 100, 110, 126, 96, 99, -73, -64, -52, -63, -65, -74, -76, -76, -78, -65, -122, -113, -101, -112, -114, -123, -125, -125, -127, -114, -101, -118, -117, -101, 125, -111, -112, -117, -101, -123, -119, -116, -101, -120, -117, -125, -125, -123, -118, -125, -110, -113, -108, -111, -91, -121, -118, -43, -46, -41, -44, -24, -54, -51, -24, -33, -69, -47, -60, -41, -52, -39, -56, -30, -58, -49, -46, -42, -56, -30, -59, -40, -41, -41, -46, -47, -72, -79, -84, -87, -84, -88, -89, -62, -81, -78, -86, -86, -84, -79, -86, -123, 120, 115, 116, 126, -114, 112, 115};
    }

    static {
        A03();
        L2 r19 = new L2(A02(10, 6, 62), 0, 0);
        A06 = r19;
        L2 r18 = new L2(A02(146, 7, 56), 1, 1);
        A0F = r18;
        L2 r14 = new L2(A02(16, 9, 19), 2, 2);
        A07 = r14;
        L2 r13 = new L2(A02(153, 10, 123), 3, 3);
        A0G = r13;
        L2 r12 = new L2(A02(25, 17, 57), 4, 4);
        A08 = r12;
        L2 r11 = new L2(A02(0, 10, 100), 5, 5);
        A05 = r11;
        L2 r10 = new L2(A02(106, 10, 95), 6, 6);
        A0D = r10;
        L2 r9 = new L2(A02(116, 30, 46), 7, 7);
        A0E = r9;
        L2 r8 = new L2(A02(197, 8, 33), 8, 8);
        A0J = r8;
        L2 r7 = new L2(A02(91, 15, 17), 9, 9);
        A0C = r7;
        L2 r6 = new L2(A02(42, 22, 32), 10, 10);
        A09 = r6;
        L2 r5 = new L2(A02(163, 19, 117), 11, 11);
        A0H = r5;
        L2 r4 = new L2(A02(182, 15, 85), 12, 16);
        A0I = r4;
        L2 r3 = new L2(A02(81, 10, 14), 13, 17);
        A0B = r3;
        L2 r15 = new L2(A02(64, 17, LocationRequest.PRIORITY_LOW_POWER), 14, 18);
        A0A = r15;
        A04 = new L2[]{r19, r18, r14, r13, r12, r11, r10, r9, r8, r7, r6, r5, r4, r3, r15};
        int r16 = 0;
        L2[] r17 = {r13, r12, r11, r9, r5, r4, r3, r15};
        A02 = r17;
        JSONArray array = new JSONArray();
        int r1 = r17.length;
    L3:
        if (r16 >= r1) goto L5;
        array.put(r17[r16].A00());
        r16 = r16 + 1;
        goto L3
    L5:
        A03 = array.toString();
    }

    public L2(String r1, int r2, int r3) {
        super(r1, r2);
        this.A00 = r3;
    }

    private final int A00() {
        return this.A00;
    }

    public static String A01() {
        return A03;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return String.valueOf(this.A00);
    }

    public static L2 valueOf(String r1) {
        return (L2) Enum.valueOf(L2.class, r1);
    }

    public static L2[] values() {
        return (L2[]) A04.clone();
    }
}
