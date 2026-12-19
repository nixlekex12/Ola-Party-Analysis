package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final enum J4 extends Enum<J4> {
    public static byte[] A01;
    public static String[] A02;
    public static final /* synthetic */ J4[] A03 = null;
    public static final J4 A04 = null;
    public static final J4 A05 = null;
    public final int A00;

    public static String A00(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A01, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        int r3 = (r7[r8] - r6) - 117;
        String[] r2 = A02;
        if (r2[0].charAt(4) != r2[4].charAt(4)) goto L8;
        A02[3] = "h3cU3OwhzzGY5RqiQjzUPbB5XZb13N8z";
        r7[r8] = (byte) r3;
        r8 = r8 + 1;
        goto L4
    L8:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A01() {
        A01 = new byte[]{-62, -61, -60, -61, -48, -48, -61, -62, -7, -3, -3, -11, -12, -7, -15, 4, -11};
    }

    static {
        A02 = new String[]{"oiwcgQDD2Kh2jNi2Ca2cNMgwHOvPe1SO", "yCbh3JWABSPWXJzi8IqNfGSw4JUwRc1Z", "TDKikcySDZ1IILIigFVmatsXCwa", "mxQFgn0FH0MMkOxHpkkDQyVpPhA2Zhda", "dru3glT9ekJ0g4QSSusKvICYyzfTBGaa", "dAZiojPQaZCECwqg1LvdEmP9Ue6", "ejQSO991EpDhDVu4zMofsruN7P1", "5bejy9B"};
        A01();
        J4 r3 = new J4(A00(8, 9, 59), 0, 0);
        A05 = r3;
        J4 r1 = new J4(A00(0, 8, 9), 1, 1);
        A04 = r1;
        A03 = new J4[]{r3, r1};
    }

    public J4(String r1, int r2, int r3) {
        super(r1, r2);
        this.A00 = r3;
    }

    public static J4 valueOf(String r1) {
        return (J4) Enum.valueOf(J4.class, r1);
    }

    public static J4[] values() {
        return (J4[]) A03.clone();
    }
}
