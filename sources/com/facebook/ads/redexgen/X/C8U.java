package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8U, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final enum C8U extends Enum<C8U> {
    public static byte[] A00;
    public static String[] A01;
    public static final /* synthetic */ C8U[] A02 = null;
    public static final C8U A03 = null;
    public static final C8U A04 = null;
    public static final C8U A05 = null;

    public static String A00(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A00, r4, r4 + r5);
        int r7 = 0;
    L4:
        if (r7 >= r3.length) goto L11;
        int r8 = r3[r7] - r6;
        if (A01[3].charAt(9) != 'q') goto L8;
        String[] r2 = A01;
        r2[2] = "qn8tosrMnBeOYh3nA69X7hpHPvfrKSD7";
        r2[0] = "8KW7HxISbWo03NIKRfZKM6CMMG4fzKY9";
        r3[r7] = (byte) (r8 - 96);
        r7 = r7 + 1;
        goto L4
    L8:
        throw new RuntimeException();
    L11:
        return new String(r3);
    }

    public static void A01() {
        A00 = new byte[]{18, 27, 24, 18, 26, -57, -53, -50, -48, -61, -47, -47, -57, -51, -52, -70, -83, -71, -67, -83, -69, -68};
    }

    static {
        A01 = new String[]{"PRV2czZbjjW7Ot8uaJuxnRGNdIXO90ph", "gwx3lgvxFr5Ur4U2", "dsOpW9WfLYJghusiq4Ru5jQxxgYMnVUV", "Pl2vgN3HXqbbKxjZzIk4bg0eix12xhJu", "GcMaFESaYtqWHDueobHkP3OuSFimx", "24r37uIww3uTwRKO2qndV6iCHFSPOn3z", "z2MMJP2kfG1jeTB65BQHm0", "ohb3NNZFp"};
        A01();
        C8U r5 = new C8U(A00(15, 7, 8), 0);
        A05 = r5;
        C8U r3 = new C8U(A00(5, 10, 30), 1);
        A04 = r3;
        C8U r1 = new C8U(A00(0, 5, 111), 2);
        A03 = r1;
        A02 = new C8U[]{r5, r3, r1};
    }

    public C8U(String r1, int r2) {
        super(r1, r2);
    }

    public static C8U valueOf(String r1) {
        return (C8U) Enum.valueOf(C8U.class, r1);
    }

    public static C8U[] values() {
        return (C8U[]) A02.clone();
    }
}
