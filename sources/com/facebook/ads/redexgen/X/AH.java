package com.facebook.ads.redexgen.X;

import android.util.Pair;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AH {
    public static String[] A00;
    public static final AH A01 = null;

    public abstract int A00();

    public abstract int A01();

    public abstract int A04(Object r1);

    public abstract AF A0A(int r1, AF r2, boolean r3);

    public abstract AG A0D(int r1, AG r2, boolean r3, long r4);

    static {
        A00 = new String[]{"PM7DSx0y0lrec1UT4WPnkT9xVE7xO4Q3", "BEgdeY8scYjWDgLVGs4ZUut3Hirr2MX3", "ZAPPhI63uMybzXuqxrZ5dKdt3S18BPE9", "MM2rXOZDxF7k2VlV9Dcr24aSmfbMyxXV", "eywYp4IUfN7s09w4sjk3CdaIEMxiykZ2", "eISkZjTp9yJ8vcJJgc2cD29HnvZjEHrc", "bxIeMq2jLgGDMU", "MX4WpiU2EnoJ87vmil9r758WOfjNIsLN"};
        A01 = new Y3();
    }

    public AH() {
    }

    public int A02(int r2, int r3, boolean r4) {
        switch(r3) {
            case 0: goto L12;
            case 1: goto L10;
            case 2: goto L6;
            default: goto L4;
        };
    L10:
        return r2;
    L4:
        throw new IllegalStateException();
    L6:
        if (r2 != A06(r4)) goto L16;
        return A05(r4);
    L16:
        return r2 + 1;
    L12:
        if (r2 != A06(r4)) goto L17;
        return -1;
    L17:
        return r2 + 1;
    }

    public final int A03(int r5, AF r6, AG r7, int r8, boolean r9) {
        int r1 = A09(r5, r6).A00;
        int windowIndex = A0B(r1, r7).A01;
        if (windowIndex != r5) goto L17;
        int r3 = A02(r1, r8, r9);
        if (A00[1].charAt(27) != 'r') goto L7;
        A00[5] = "vHlQRfGLACzPc9SqhGGMQS9yx8mDrtQw";
        if (r3 != (-1)) goto L11;
        return -1;
    L11:
        AG r4 = A0B(r3, r7);
        int nextWindowIndex = A00[6].length();
        if (nextWindowIndex == 14) goto L15;
        String[] r2 = A00;
        r2[4] = "oJT8BcC7iC9ashzghnGVZpN5rOviRVye";
        r2[3] = "BXJ5tQfk704SS2XTm0iOlKfvNFhc4WVf";
        int windowIndex2 = r4.A00;
        return windowIndex2;
    L15:
        A00[5] = "g3EvwHO3x67yk3ScCmOHXM9FC4inpbOU";
        int windowIndex3 = r4.A00;
        return windowIndex3;
    L7:
        throw new RuntimeException();
    L17:
        int windowIndex4 = r5 + 1;
        return windowIndex4;
    }

    public int A05(boolean r2) {
        if (A0E() == false) goto L6;
        return -1;
    L6:
        return 0;
    }

    public int A06(boolean r2) {
        if (A0E() == false) goto L7;
        return -1;
    L7:
        return A01() - 1;
    }

    public final Pair<Integer, Long> A07(AG r9, AF r10, int r11, long r12) {
        return A08(r9, r10, r11, r12, 0);
    }

    public final Pair<Integer, Long> A08(AG r18, AF r19, int r20, long r21, long r23) {
        AbstractC3336Ha.A00(r20, 0, A01());
        A0D(r20, r18, false, r23);
        if (r21 != (-9223372036854775807L)) goto L12;
        r21 = r18.A01();
        if (A00[5].charAt(22) != '9') goto L7;
        A00[0] = "jYNh2aRlntxjcST03zipQODHWrcZ3Q9N";
        if (r21 != (-9223372036854775807L)) goto L12;
        return null;
    L7:
        throw new RuntimeException();
    L12:
        int r4 = r18.A00;
        long r9 = r18.A03() + r21;
        long r7 = A09(r4, r19).A07();
    L14:
        if (r7 == (-9223372036854775807L)) goto L25;
        if (r9 < r7) goto L25;
        int r6 = r18.A01;
        if (A00[1].charAt(27) != 'r') goto L20;
        String[] r2 = A00;
        r2[7] = "IuvzXoPM3cIs3JU7ThgGmV6LQ39mYtz4";
        r2[2] = "DGRaGmTIVAXEwTC12jYPgBDTgoVWDlIc";
        if (r4 >= r6) goto L25;
        r9 = r9 - r7;
        r4 = r4 + 1;
        r7 = A09(r4, r19).A07();
        goto L14
    L20:
        throw new RuntimeException();
    L25:
        return Pair.create(Integer.valueOf(r4), Long.valueOf(r9));
    }

    public final AF A09(int r2, AF r3) {
        return A0A(r2, r3, false);
    }

    public final AG A0B(int r2, AG r3) {
        return A0C(r2, r3, false);
    }

    public final AG A0C(int r7, AG r8, boolean r9) {
        return A0D(r7, r8, r9, 0);
    }

    public final boolean A0E() {
        if (A01() != 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean A0F(int r3, AF r4, AG r5, int r6, boolean r7) {
        if (A03(r3, r4, r5, r6, r7) != (-1)) goto L6;
        return true;
    L6:
        return false;
    }
}
