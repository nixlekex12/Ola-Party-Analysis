package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;
import com.google.android.gms.location.LocationRequest;
import com.huawei.hms.api.ConnectionResult;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7q, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final enum C7q extends Enum<C7q> {
    public static byte[] A02;
    public static String[] A03;
    public static final /* synthetic */ C7q[] A04 = null;
    public static final C7q A05 = null;
    public static final C7q A06 = null;
    public static final C7q A07 = null;
    public static final C7q A08 = null;
    public static final C7q A09 = null;
    public final int A00;
    public final String A01;

    public static String A00(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A02, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        if (A03[4].length() != 26) goto L6;
        A03[5] = "61vyGPsquycEeLbb0w4";
        if (r7 >= r8) goto L14;
        byte r9 = r3[r7];
        if (A03[6].charAt(17) != '3') goto L11;
        A03[3] = "7Eu";
        r3[r7] = (byte) ((r9 ^ r6) ^ LocationRequest.PRIORITY_NO_POWER);
        r7 = r7 + 0;
        goto L3
    L11:
        A03[3] = "XBx";
        r3[r7] = (byte) ((r9 ^ r6) ^ LocationRequest.PRIORITY_NO_POWER);
        r7 = r7 + 1;
        goto L3
    L14:
        return new String(r3);
    L6:
        throw new RuntimeException();
    }

    public static void A01() {
        A02 = new byte[]{92, 115, 61, 104, 115, 118, 115, 114, 106, 115, 61, 120, 111, 111, 114, 111, 61, 117, 124, 110, 61, 114, 126, 126, 104, 111, 111, 120, 121, 51, 116, 113, 100, 113, 114, 113, 99, 117, 111, 116, 117, 124, 117, 100, 117, 56, 61, 40, 61, 62, 61, 47, 57, 35, 53, 50, 47, 57, 46, 40, 39, 34, 55, 34, 33, 34, 48, 38, 60, 48, 38, 47, 38, 32, 55, 92, 89, 76, 89, 90, 89, 75, 93, 71, 77, 72, 92, 89, 76, 93, 104, 79, 71, 66, 75, 74, 14, 90, 65, 14, 74, 75, 66, 75, 90, 75, 14, 92, 65, 89, 14, 72, 92, 65, 67, 14, 74, 79, 90, 79, 76, 79, 93, 75, 0, 41, 14, 6, 3, 10, 11, 79, 27, 0, 79, 6, 1, 28, 10, 29, 27, 79, 29, 0, 24, 79, 6, 1, 27, 0, 79, 11, 14, 27, 14, 13, 14, 28, 10, 65, 23, 48, 56, 61, 52, 53, 113, 37, 62, 113, 35, 52, 48, 53, 113, 55, 35, 62, 60, 113, 53, 48, 37, 48, 51, 48, 34, 52, 127, 11, 44, 36, 33, 40, 41, 109, 57, 34, 109, 56, 61, 41, 44, 57, 40, 109, Utf8.REPLACEMENT_BYTE, 34, 58, 109, 36, 35, 109, 41, 44, 57, 44, 47, 44, 62, 40, 99, 98, 121, 124, 121, 120, 96, 121};
    }

    static {
        A03 = new String[]{"dUypCp5ZH75", "x5Qm8f9lc", "sq2W39eKqgwqqOWlIAV", "igK", "bv2fGbu4PZe4QDTt94R09bPmX6", "Gs0WF5WWQbMJ1GPXWCa", "E1e7Uw5ci0LxHvCHKGZ7MMTImO0krz0e", "59L0PM8TZSDfga3AwgwmMzwLrxdyp45T"};
        A01();
        C7q r9 = new C7q(A00(222, 7, 94), 0, ConnectionResult.NETWORK_ERROR, A00(0, 30, 116));
        A09 = r9;
        C7q r7 = new C7q(A00(60, 15, 10), 1, AdError.MEDIATION_ERROR_CODE, A00(160, 29, 56));
        A07 = r7;
        C7q r5 = new C7q(A00(45, 15, 21), 2, 3002, A00(125, 35, 6));
        A06 = r5;
        C7q r3 = new C7q(A00(75, 15, 113), 3, 3003, A00(189, 33, 36));
        A08 = r3;
        C7q r1 = new C7q(A00(30, 15, 89), 4, 3004, A00(90, 35, 71));
        A05 = r1;
        A04 = new C7q[]{r9, r7, r5, r3, r1};
    }

    public C7q(String r1, int r2, int r3, String r4) {
        super(r1, r2);
        this.A00 = r3;
        this.A01 = r4;
    }

    public final int A02() {
        return this.A00;
    }

    public final String A03() {
        return this.A01;
    }

    public static C7q valueOf(String r1) {
        return (C7q) Enum.valueOf(C7q.class, r1);
    }

    public static C7q[] values() {
        return (C7q[]) A04.clone();
    }
}
