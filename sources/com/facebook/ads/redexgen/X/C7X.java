package com.facebook.ads.redexgen.X;

import com.google.android.gms.location.LocationRequest;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7X, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final enum C7X extends Enum<C7X> {
    public static byte[] A00;
    public static String[] A01;
    public static final /* synthetic */ C7X[] A02 = null;
    public static final C7X A03 = null;
    public static final C7X A04 = null;
    public static final C7X A05 = null;
    public static final C7X A06 = null;
    public static final C7X A07 = null;
    public static final C7X A08 = null;
    public static final C7X A09 = null;
    public static final C7X A0A = null;
    public static final C7X A0B = null;
    public static final C7X A0C = null;
    public static final C7X A0D = null;
    public static final C7X A0E = null;
    public static final C7X A0F = null;
    public static final C7X A0G = null;
    public static final C7X A0H = null;
    public static final C7X A0I = null;
    public static final C7X A0J = null;
    public static final C7X A0K = null;
    public static final C7X A0L = null;
    public static final C7X A0M = null;
    public static final C7X A0N = null;

    public static String A00(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A00, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        String[] r2 = A01;
        String r1 = r2[1];
        String r9 = r2[7];
        if (r1.charAt(11) == r9.charAt(11)) goto L11;
        String[] r10 = A01;
        r10[4] = "W4gBMubxKiZM5LLivtLPs396PBqN8ReM";
        r10[0] = "lPif8zo0BCGymIa9nsJJXRn9Vdfcrwfz";
        if (r7 >= r8) goto L9;
        r3[r7] = (byte) ((r3[r7] ^ r6) ^ 99);
        r7 = r7 + 1;
        goto L3
    L9:
        return new String(r3);
    L11:
        throw new RuntimeException();
    }

    public static void A01() {
        byte[] r3 = {103, 116, 116, 103, 127, 20, 25, 25, 26, 19, 23, 24, 64, 91, 86, 71, 122, 113, 120, 107, 84, 85, 83, 92, 81, 66, 85, 84, 48, 59, 33, 54, 56, 49, 21, 2, 2, 31, 2, 15, 18, 15, 9, 31, 30, 11, 8, 6, 15, 73, 67, 64, 78, 91, 11, 12, 22, 100, 99, 121, 104, 127, 126, 104, 110, 121, 100, 98, 99, 102, 101, 100, 109, 78, 79, 78, 69, 84, 79, 86, 86, 95, 68, 88, 85, 66, 28, 13, 15, 7, 13, 11, 9, 55, 44, 43, 54, 48, 20, 25, 16, 5, 22, 1, 18, 97, 122, 125, 123, 122, 64, 89, 95, 82, 90, 68, 65, 73, 78, 76, 95, 73};
        String[] r2 = A01;
        String r1 = r2[4];
        String r4 = r2[0];
        if (r1.charAt(5) == r4.charAt(5)) goto L7;
        A01[6] = "Uq";
        A00 = r3;
        return;
    L7:
        throw new RuntimeException();
    }

    static {
        A01 = new String[]{"SXlbL1CY1HnlFue4Epuvc3q4430g41ka", "Q7EHaqXEYxiQEOiIyqjopxzkHRhZVKtw", "xNF", "uYQgnyI7xn5N5GOR4jmA1ry4yxIflSMQ", "rwtSlkdLuH5KaJR0oY6wYi8G8Rc4X5Yb", "KhrHqa8env5LHobs7dTfjp4HGZPf1i5f", "07o3NElFbIdfTqORF47AUY47", "YWtiaLPvBkX5SyS9ALyLBNGqlxgBLMMn"};
        A01();
        C7X r23 = new C7X(A00(5, 7, 53), 0);
        A04 = r23;
        C7X r22 = new C7X(A00(12, 4, 97), 1);
        A05 = r22;
        C7X r21 = new C7X(A00(93, 5, 7), 2);
        A0J = r21;
        C7X r20 = new C7X(A00(54, 3, 33), 3);
        A0C = r20;
        C7X r19 = new C7X(A00(69, 4, 73), 4);
        A0E = r19;
        C7X r18 = new C7X(A00(16, 4, 90), 5);
        A06 = r18;
        C7X r17 = new C7X(A00(49, 5, 108), 6);
        A0B = r17;
        C7X r14 = new C7X(A00(28, 6, 23), 7);
        A08 = r14;
        C7X r13 = new C7X(A00(110, 4, 117), 8);
        A0M = r13;
        C7X r12 = new C7X(A00(73, 4, 99), 9);
        A0F = r12;
        C7X r11 = new C7X(A00(77, 4, 121), 10);
        A0G = r11;
        C7X r10 = new C7X(A00(0, 5, 69), 11);
        A03 = r10;
        C7X r9 = new C7X(A00(20, 8, 115), 12);
        A07 = r9;
        C7X r8 = new C7X(A00(34, 5, 51), 13);
        A09 = r8;
        C7X r7 = new C7X(A00(98, 7, 35), 14);
        A0K = r7;
        C7X r6 = new C7X(A00(114, 8, 110), 15);
        A0N = r6;
        C7X r5 = new C7X(A00(86, 7, 47), 16);
        A0I = r5;
        C7X r4 = new C7X(A00(39, 10, 41), 17);
        A0A = r4;
        C7X r3 = new C7X(A00(81, 5, 115), 18);
        A0H = r3;
        C7X r2 = new C7X(A00(LocationRequest.PRIORITY_NO_POWER, 5, 87), 19);
        A0L = r2;
        C7X r15 = new C7X(A00(57, 12, 78), 20);
        A0D = r15;
        A02 = new C7X[]{r23, r22, r21, r20, r19, r18, r17, r14, r13, r12, r11, r10, r9, r8, r7, r6, r5, r4, r3, r2, r15};
    }

    public C7X(String r1, int r2) {
        super(r1, r2);
    }

    public static C7X valueOf(String r1) {
        return (C7X) Enum.valueOf(C7X.class, r1);
    }

    public static C7X[] values() {
        return (C7X[]) A02.clone();
    }
}
