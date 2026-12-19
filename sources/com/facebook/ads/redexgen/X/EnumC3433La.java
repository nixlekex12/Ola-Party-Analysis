package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.La, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final enum EnumC3433La extends Enum<EnumC3433La> {
    public static byte[] A00;
    public static String[] A01;
    public static final /* synthetic */ EnumC3433La[] A02 = null;
    public static final EnumC3433La A03 = null;
    public static final EnumC3433La A04 = null;

    public static String A00(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A00, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        String[] r2 = A01;
        String r1 = r2[1];
        String r9 = r2[6];
        if (r1.charAt(25) == r9.charAt(25)) goto L11;
        String[] r10 = A01;
        r10[2] = "hPRl6mewzDLtDRePFgVGGzDpOousDsET";
        r10[7] = "1PTlaN9o47ZvO5QWBq3tjVop340dHI6h";
        if (r7 >= r8) goto L9;
        r3[r7] = (byte) ((r3[r7] ^ r6) ^ 123);
        r7 = r7 + 1;
        goto L3
    L9:
        return new String(r3);
    L11:
        throw new RuntimeException();
    }

    public static void A01() {
        A00 = new byte[]{81, 80, 83, 84, 64, 89, 65, 20, 7, 30, 30, 13, 1, 17, 0, 23, 23, 28};
    }

    static {
        A01 = new String[]{"hc6LTHWh34", "SocWGKvTrb27mU7I6HYZWtCOqe8vN7We", "SUbP7E1EvcCOTKHRfbpGBIuCA1WKWIWl", "9BnvDMswfYYU8yfKe5BUnKeiNTL", "L0vmRAARTPtPdmY", "U1b0Njqb3LWazyJmLiNcKHMDagE8OpYs", "PuJNFUDLlE3IV59JGDcXhgchNVuNoa4b", "exdb2ky9NstGP6elq11NgBzvOAGjRaxw"};
        A01();
        EnumC3433La r3 = new EnumC3433La(A00(0, 7, 110), 0);
        A03 = r3;
        EnumC3433La r1 = new EnumC3433La(A00(7, 11, 41), 1);
        A04 = r1;
        A02 = new EnumC3433La[]{r3, r1};
    }

    public EnumC3433La(String r1, int r2) {
        super(r1, r2);
    }

    public static EnumC3433La valueOf(String r1) {
        return (EnumC3433La) Enum.valueOf(EnumC3433La.class, r1);
    }

    public static EnumC3433La[] values() {
        return (EnumC3433La[]) A02.clone();
    }
}
