package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final enum RV extends Enum<RV> {
    public static byte[] A02;
    public static String[] A03;
    public static final /* synthetic */ RV[] A04 = null;
    public static final RV A05 = null;
    public static final RV A06 = null;
    public boolean A00;
    public boolean A01;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A02, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L11;
        r6[r7] = (byte) ((r6[r7] - r5) - 69);
        if (A03[6].length() != 31) goto L8;
        A03[1] = "x5tPmx47tzICoGkmwmxxU8TFYjneGYu3";
        r7 = r7 + 1;
        goto L4
    L8:
        throw new RuntimeException();
    L11:
        return new String(r6);
    }

    public static void A01() {
        A02 = new byte[]{4, 2, 17, -56, -57, -53, -52};
    }

    static {
        A03 = new String[]{"O", "EV50HHvcjD7YLIyebT4WEIV5yebebm0n", "F", "5eKOX", "rITyk", "abzOrFl3CNxf2rC8XtUXLAElYVzjlriN", "oaymDZ7pAEcbNFhv7Y0pKv8En2RbSAw", "1P4e8Svw6pgZkfS1AU7Ku11MIWhAZ0aY"};
        A01();
        RV r3 = new RV(A00(0, 3, 120), 0, true, false);
        A05 = r3;
        RV r1 = new RV(A00(3, 4, 51), 1, true, true);
        A06 = r1;
        A04 = new RV[]{r3, r1};
    }

    public RV(String r1, int r2, boolean r3, boolean r4) {
        super(r1, r2);
        this.A00 = r3;
        this.A01 = r4;
    }

    public final String A02() {
        return toString();
    }

    public final boolean A03() {
        return this.A00;
    }

    public final boolean A04() {
        return this.A01;
    }

    public static RV valueOf(String r1) {
        return (RV) Enum.valueOf(RV.class, r1);
    }

    public static RV[] values() {
        return (RV[]) A04.clone();
    }
}
