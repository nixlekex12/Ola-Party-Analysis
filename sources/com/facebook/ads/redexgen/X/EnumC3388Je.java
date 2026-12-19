package com.facebook.ads.redexgen.X;

import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Je, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final enum EnumC3388Je extends Enum<EnumC3388Je> implements Serializable {
    public static byte[] A02 = null;
    public static final /* synthetic */ EnumC3388Je[] A03 = null;

    @Deprecated
    public static final EnumC3388Je A04 = null;
    public static final EnumC3388Je A05 = null;
    public static final EnumC3388Je A06 = null;
    public static final EnumC3388Je A07 = null;
    public static final EnumC3388Je A08 = null;
    public static final long serialVersionUID = 42;
    public final int A00;
    public final int A01;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A02, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 61);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A02 = new byte[]{-31, -32, -19, -19, -28, -15, -2, -46, -47, -49, -2, -44, -49, -54, -55, -42, -42, -51, -38, -25, -48, -51, -47, -49, -48, -36, -25, -67, -72, -78, -79, -66, -66, -75, -62, -49, -72, -75, -71, -73, -72, -60, -49, -87, -96, -40, -35, -29, -44, -31, -30, -29, -40, -29, -40, -48, -37, -94, -107, -109, -92, -111, -98, -105, -100, -107, -81, -104, -107, -103, -105, -104, -92, -81, -126, -123, -128};
    }

    static {
        A01();
        EnumC3388Je r9 = new EnumC3388Je(A00(0, 13, 98), 0, 320, 50);
        A04 = r9;
        EnumC3388Je r7 = new EnumC3388Je(A00(45, 12, 82), 1, 0, 0);
        A07 = r7;
        EnumC3388Je r5 = new EnumC3388Je(A00(13, 16, 75), 2, -1, 50);
        A05 = r5;
        EnumC3388Je r3 = new EnumC3388Je(A00(29, 16, 51), 3, -1, 90);
        A06 = r3;
        EnumC3388Je r1 = new EnumC3388Je(A00(57, 20, 19), 4, -1, 250);
        A08 = r1;
        A03 = new EnumC3388Je[]{r9, r7, r5, r3, r1};
    }

    public EnumC3388Je(String r1, int r2, int r3, int r4) {
        super(r1, r2);
        this.A01 = r3;
        this.A00 = r4;
    }

    public final int A02() {
        return this.A00;
    }

    public final int A03() {
        return this.A01;
    }

    public static EnumC3388Je valueOf(String r1) {
        return (EnumC3388Je) Enum.valueOf(EnumC3388Je.class, r1);
    }

    public static EnumC3388Je[] values() {
        return (EnumC3388Je[]) A03.clone();
    }
}
