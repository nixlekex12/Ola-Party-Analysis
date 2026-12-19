package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Rk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final enum EnumC3599Rk extends Enum<EnumC3599Rk> {
    public static byte[] A03;
    public static String[] A04;
    public static final /* synthetic */ EnumC3599Rk[] A05 = null;
    public static final EnumC3599Rk A06 = null;
    public static final EnumC3599Rk A07 = null;
    public static final EnumC3599Rk A08 = null;
    public static final EnumC3599Rk A09 = null;
    public static final EnumC3599Rk A0A = null;
    public static final EnumC3599Rk A0B = null;
    public EnumC3601Rm A00;
    public String A01;
    public boolean A02;

    public static String A00(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A03, r4, r4 + r5);
        int r8 = 0;
    L3:
        int r3 = r7.length;
        if (A04[0].length() == 21) goto L11;
        A04[6] = "L2okF1EslEaalsNeHTyc5h4gzS7LeSXc";
        if (r8 >= r3) goto L9;
        r7[r8] = (byte) ((r7[r8] - r6) - 64);
        r8 = r8 + 1;
        goto L3
    L9:
        return new String(r7);
    L11:
        throw new RuntimeException();
    }

    public static void A01() {
        A03 = new byte[]{-84, -77, -82, -82, -81, -68, -55, -66, -71, -75, -81, -72, -55, -77, -72, -80, -71, -24, -25, -29, -10, -9, -12, -25, 1, -27, -15, -16, -24, -21, -23, -102, -106, -117, -115, -113, -105, -113, -104, -98, -87, -112, -103, -100, -105, -117, -98, -99, -57, -61, -72, -70, -68, -60, -68, -59, -53, -42, -64, -69, -54, -6, -4, -17, -16, -17, -2, -19, -14, -17, -18, 9, -21, -18, 9, -4, -17, -3, -6, -7, -8, -3, -17, -3, -71, -69, -82, -81, -82, -67, -84, -79, -56, -66, -69, -75, -68, 16, 23, 18, 18, 19, 32, 13, 34, 29, 25, 19, 28, 13, 23, 28, 20, 29, -21, -22, -26, -7, -6, -9, -22, -28, -24, -12, -13, -21, -18, -20, -73, -77, -88, -86, -84, -76, -84, -75, -69, 116, -83, -74, -71, -76, -88, -69, -70, -15, -19, -30, -28, -26, -18, -26, -17, -11, -82, -22, -27, -12, -10, -8, -21, -20, -21, -6, -23, -18, -27, -5, -8, -14, -7, -69, -67, -80, -79, -80, -65, -82, -77, -80, -81, 120, -84, -81, 120, -67, -80, -66, -69, -70, -71, -66, -80, -66};
    }

    static {
        A04 = new String[]{"5nlxAwyA", "XE2Zsycz8fD7h8FgdoKIBt2o6qMFmPIY", "ofhaw7uVp81FR8wRHHXoQVmraV", "Aw6MVAVF6astqfly", "IHvRq", "3UILp2hbsByEPqyl", "Bb0lGURQLUOEhbLX0rukWyrGFqKWpMNP", "bqLym"};
        A01();
        EnumC3599Rk r3 = new EnumC3599Rk(A00(48, 13, 55), 0, A00(145, 13, 65), EnumC3601Rm.A02, true);
        A09 = r3;
        EnumC3599Rk r4 = new EnumC3599Rk(A00(31, 17, 10), 1, A00(org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3, 17, 7), EnumC3601Rm.A03, true);
        A08 = r4;
        EnumC3599Rk r5 = new EnumC3599Rk(A00(17, 14, 98), 2, A00(114, 14, 69), EnumC3601Rm.A03, false);
        A07 = r5;
        EnumC3599Rk r6 = new EnumC3599Rk(A00(61, 23, 106), 3, A00(171, 23, 11), EnumC3601Rm.A03, false);
        A0A = r6;
        EnumC3599Rk r12 = new EnumC3599Rk(A00(84, 13, 41), 4, A00(158, 13, 70), EnumC3601Rm.A03, true);
        A0B = r12;
        EnumC3599Rk r13 = new EnumC3599Rk(A00(0, 17, 42), 5, A00(97, 17, 110), EnumC3601Rm.A03, false);
        A06 = r13;
        A05 = new EnumC3599Rk[]{r3, r4, r5, r6, r12, r13};
    }

    public EnumC3599Rk(String r1, int r2, String r3, EnumC3601Rm r4, boolean r5) {
        super(r1, r2);
        this.A01 = r3;
        this.A00 = r4;
        this.A02 = r5;
    }

    public final EnumC3601Rm A02() {
        return this.A00;
    }

    public final String A03() {
        return this.A01;
    }

    public final boolean A04() {
        return this.A02;
    }

    public static EnumC3599Rk valueOf(String r1) {
        return (EnumC3599Rk) Enum.valueOf(EnumC3599Rk.class, r1);
    }

    public static EnumC3599Rk[] values() {
        return (EnumC3599Rk[]) A05.clone();
    }
}
