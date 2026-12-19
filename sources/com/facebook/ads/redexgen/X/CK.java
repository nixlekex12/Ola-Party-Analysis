package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class CK {
    public static byte[] A09;
    public static String[] A0A;
    public int A00;
    public int A01;
    public long A02;
    public int A03;
    public int A04;
    public final int A05;
    public final C3361Hz A06;
    public final C3361Hz A07;
    public final boolean A08;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A09, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 43);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        byte[] r3 = {109, 98, 121, 120, 127, 84, 104, 99, 126, 101, 96, 43, 102, 126, 120, 127, 43, 105, 110, 43, 58};
        String[] r2 = A0A;
        String r1 = r2[1];
        String r0 = r2[7];
        if (r1.length() != r0.length()) goto L5;
        String[] r4 = A0A;
        r4[3] = "zNoXMjNr5peo3NkCnCQ1IuM2DM0yQ7k";
        r4[6] = "1lOT5Wh9g7SFemsLLNpHXLUAtLi5";
        A09 = r3;
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A0A = new String[]{"WDcyaL9oeoAbLzImXLrrdZNjVRrzcxRy", "ME9PFK50DMSVlKN2bxn", "gAphC5qX8pzOC3bbBnmZFpQJv5fhqgvp", "JPEMy1g84hpaqLtC7n4l8lpeHeJzlyM", "bln1Uon0G", "FjG6mf5q9yXvdNgXZQEHKWlpLPgsZNOr", "dYpTLYsEmL6RycpaLs1UjMTFbai8", "KiONmpfliC6BX3IrEZz"};
        A01();
    }

    public CK(C3361Hz r5, C3361Hz r6, boolean r7) {
        this.A07 = r5;
        this.A06 = r6;
        this.A08 = r7;
        r6.A0Y(12);
        this.A05 = r6.A0H();
        r5.A0Y(12);
        this.A04 = r5.A0H();
        boolean r3 = true;
        if (r5.A08() != 1) goto L6;
    L4:
        AbstractC3336Ha.A06(r3, A00(0, 21, 32));
        this.A00 = -1;
        return;
    L6:
        r3 = false;
        goto L4
    }

    public final boolean A02() {
        int r1 = this.A00 + 1;
        this.A00 = r1;
        if (r1 != this.A05) goto L7;
        return false;
    L7:
        if (this.A08 == false) goto L17;
        long r0 = this.A06.A0N();
    L9:
        this.A02 = r0;
        if (this.A00 != this.A03) goto L21;
        this.A01 = this.A07.A0H();
        this.A07.A0Z(4);
        int r2 = this.A04 - 1;
        this.A04 = r2;
        if (r2 <= 0) goto L18;
        int r3 = this.A07.A0H();
        if (A0A[5].charAt(17) != 'Q') goto L16;
        A0A[4] = "w3cW";
        int r4 = r3 - 1;
    L20:
        this.A03 = r4;
        goto L21
    L16:
        throw new RuntimeException();
    L18:
        r4 = -1;
    L21:
        return true;
    L17:
        r0 = this.A06.A0M();
        goto L9
    }
}
