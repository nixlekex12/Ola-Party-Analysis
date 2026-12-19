package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Qi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final enum EnumC3571Qi extends Enum<EnumC3571Qi> {
    public static byte[] A00;
    public static String[] A01;
    public static final /* synthetic */ EnumC3571Qi[] A02 = null;
    public static final EnumC3571Qi A03 = null;
    public static final EnumC3571Qi A04 = null;
    public static final EnumC3571Qi A05 = null;
    public static final EnumC3571Qi A06 = null;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 76);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        byte[] r3 = {41, 38, 33, 37, 41, 60, 45, 44, 85, 90, 93, 89, 85, 64, 93, 90, 83, 70, 81, 66, 81, 70, 71, 81, 75, 85, 90, 93, 89, 85, 64, 81, 80, 81, 70, 85, 70, 81, 80, 70, 92, 66, 77, 74, 78, 66, 87, 74, 77, 68};
        String[] r2 = A01;
        String r1 = r2[3];
        String r0 = r2[7];
        if (r1.length() != r0.length()) goto L5;
        String[] r4 = A01;
        r4[3] = "Z";
        r4[7] = "Z";
        A00 = r3;
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A01 = new String[]{"DteKWBudESjDtqSUyoTC5E", "I5FSM6v9D3qkRXnarws6dVsmQqtQoJdF", "2aIeIMdS22Kqsjw8nHnHH5KV6oj1373E", "g", "GOJ9oRRABJfcwjAA770tm42MgykplS5Q", "ccCRkU4tJU1cPhlyS12s2rOBaxNg0sA2", "PEuaDw0tTVC0zIT2D0mW6", "B"};
        A01();
        EnumC3571Qi r7 = new EnumC3571Qi(A00(8, 9, 88), 0);
        A04 = r7;
        EnumC3571Qi r5 = new EnumC3571Qi(A00(0, 8, 36), 1);
        A03 = r5;
        EnumC3571Qi r3 = new EnumC3571Qi(A00(33, 17, 79), 2);
        A06 = r3;
        EnumC3571Qi r1 = new EnumC3571Qi(A00(17, 16, 88), 3);
        A05 = r1;
        A02 = new EnumC3571Qi[]{r7, r5, r3, r1};
    }

    public EnumC3571Qi(String r1, int r2) {
        super(r1, r2);
    }

    public static EnumC3571Qi valueOf(String r1) {
        return (EnumC3571Qi) Enum.valueOf(EnumC3571Qi.class, r1);
    }

    public static EnumC3571Qi[] values() {
        return (EnumC3571Qi[]) A02.clone();
    }
}
