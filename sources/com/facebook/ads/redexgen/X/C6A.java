package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6A, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final enum C6A extends Enum<C6A> {
    public static byte[] A01;
    public static String[] A02;
    public static final /* synthetic */ C6A[] A03 = null;
    public static final C6A A04 = null;
    public static final C6A A05 = null;
    public static final C6A A06 = null;
    public final String A00;

    public static String A01(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A01, r4, r4 + r5);
        int r8 = 0;
    L3:
        int r3 = r7.length;
        if (A02[3].charAt(7) != 'N') goto L6;
        A02[4] = "tSWii36WTWypzTcQeixtwPDDv3BIvAiF";
        if (r8 >= r3) goto L11;
        r7[r8] = (byte) ((r7[r8] - r6) - 119);
        r8 = r8 + 1;
        goto L3
    L11:
        return new String(r7);
    L6:
        throw new RuntimeException();
    }

    public static void A02() {
        A01 = new byte[]{-51, -47, -59, -53, -55, 11, -1, 16, 9, 19, 14, 25, 12, 7, 8, 18, 18, 22, 10, 16, 14, 65, 53, 70, Utf8.REPLACEMENT_BYTE, 73, 68, 10, -3, -8, -7, 3};
    }

    static {
        A02 = new String[]{"k9IbPcfog7a2vud71ZD1yiSptuKC", "7LgXLJxVBX0dpNGH2cpdo2FqGbwHr2dh", "LRipwKypnEKMqg6PamR7G8YuQckBwe", "JMyIsM6N3mQ5xBBSQQoIEfTakpln9APf", "n5EonvV2d0ynVphuWIfrU3PhJk0DBM6W", "TLMtZWSWcMyBHKhNGVy3rrDPFywR", "JEnYl3ig6b1G3QZnd7pVPdvbWtuLiuax", "SOFQxOre1ZQqrgpFIrPfi6IMKTKD0s"};
        A02();
        C6A r6 = new C6A(A01(0, 5, 13), 0, A01(16, 5, 50));
        A04 = r6;
        C6A r4 = new C6A(A01(11, 5, 76), 1, A01(27, 5, 29));
        A06 = r4;
        C6A r1 = new C6A(A01(5, 6, 71), 2, A01(21, 6, 93));
        A05 = r1;
        A03 = new C6A[]{r6, r4, r1};
    }

    public C6A(String r1, int r2, String r3) {
        super(r1, r2);
        this.A00 = r3;
    }

    public static C6A A00(String r5) {
        C6A[] r4 = values();
        int r3 = r4.length;
        int r2 = 0;
    L3:
        if (r2 >= r3) goto L8;
        C6A r1 = r4[r2];
        if (r1.A00.equals(r5) == true) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return r1;
    L8:
        return null;
    }

    public static C6A valueOf(String r1) {
        return (C6A) Enum.valueOf(C6A.class, r1);
    }

    public static C6A[] values() {
        return (C6A[]) A03.clone();
    }
}
