package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Nm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final enum EnumC3497Nm extends Enum<EnumC3497Nm> {
    public static byte[] A01;
    public static String[] A02;
    public static final /* synthetic */ EnumC3497Nm[] A03 = null;
    public static final EnumC3497Nm A04 = null;
    public static final EnumC3497Nm A05 = null;
    public static final EnumC3497Nm A06 = null;
    public int A00;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 67);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A01 = new byte[]{46, 35, 44, 38, 49, 33, 35, 50, 39, 77, 82, 79, 73, 79, 92, 84, 73, 102, 125, 96, 99, 118, 112, 122, 117, 122, 118, 119};
    }

    static {
        A02 = new String[]{"rZGvvZMI6I", "wpdicw5jfWUP9Cs9nncu65zzvPXSjTXh", "qXEMgnv7Ct425l7In8PWxhOPFYVbEYpB", "dTodKdBY68fO6HNBSU3LN7qZJ4nOCEpk", "Hkjhu", "mY7TKQYFYXm3BBS2pDypGTbdY20sKsEk", "u0FGaDIimXxXG0l3UqPLAtx16Sc8Y059", "GEphX9PDUn8ir5euMIdeMTZrm9gVIFzw"};
        A02();
        EnumC3497Nm r5 = new EnumC3497Nm(A01(17, 11, 112), 0, 0);
        A06 = r5;
        EnumC3497Nm r3 = new EnumC3497Nm(A01(9, 8, 94), 1, 1);
        A05 = r3;
        EnumC3497Nm r1 = new EnumC3497Nm(A01(0, 9, 33), 2, 2);
        A04 = r1;
        A03 = new EnumC3497Nm[]{r5, r3, r1};
    }

    public EnumC3497Nm(String r1, int r2, int r3) {
        super(r1, r2);
        this.A00 = r3;
    }

    public static EnumC3497Nm A00(int r5) {
        EnumC3497Nm[] r4 = values();
        int r3 = r4.length;
        int r2 = 0;
    L3:
        if (r2 >= r3) goto L9;
        EnumC3497Nm r1 = r4[r2];
        if (r1.A00 == r5) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return r1;
    L9:
        return A05;
    }

    public final int A03() {
        return this.A00;
    }

    public static EnumC3497Nm valueOf(String r1) {
        return (EnumC3497Nm) Enum.valueOf(EnumC3497Nm.class, r1);
    }

    public static EnumC3497Nm[] values() {
        Object r3 = A03.clone();
        if (A02[4].length() == 18) goto L7;
        A02[4] = "9YF3oPenjmVnddjujEMQmJq4m";
        return (EnumC3497Nm[]) r3;
    L7:
        throw new RuntimeException();
    }
}
