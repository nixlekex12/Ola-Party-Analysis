package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class XC extends AbstractC3237Co {
    public static byte[] A05;
    public static String[] A06;
    public int A00;
    public C3239Cq A01;
    public C3241Cs A02;
    public C3242Cu A03;
    public boolean A04;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private final C3239Cq A02(C3361Hz r7) throws IOException {
        if (this.A03 != null) goto L7;
        this.A03 = AbstractC3243Cv.A04(r7);
        return null;
    L7:
        if (this.A02 != null) goto L10;
        this.A02 = AbstractC3243Cv.A03(r7);
        return null;
    L10:
        byte[] r3 = new byte[r7.A07()];
        System.arraycopy(r7.A00, 0, r3, 0, r7.A07());
        Ct[] r4 = AbstractC3243Cv.A0C(r7, this.A03.A05);
        return new C3239Cq(this.A03, this.A02, r3, r4, AbstractC3243Cv.A00(r4.length - 1));
    }

    public static String A03(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A05, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 45);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A04() {
        A05 = new byte[]{88, 76, 93, 80, 86, 22, 79, 86, 75, 91, 80, 74};
    }

    static {
        A06 = new String[]{"yJHQcBl4f4L", "G0ieIp3rn9VMbRQq", "FaSr", "diNTGhkPk6T4rZ0cbtlCtFUtzgnoDDOW", "ZsfK02RsUHO", "uQbwEIiYvgO", "fIpYaZEOmsgiiOCz2AK4PDqwDhI8GLBw", "t90Xt1PXy7A3GvR50K3KPdbeyD"};
        A04();
    }

    public XC() {
    }

    public static int A00(byte r2, int r3, int r4) {
        return (r2 >> r4) & (255 >>> (8 - r3));
    }

    public static int A01(byte r2, C3239Cq r3) {
        int r1 = A00(r2, r3.A00, 1);
        if (r3.A04[r1].A03 == true) goto L6;
        int modeNumber = r3.A02.A03;
        return modeNumber;
    L6:
        int modeNumber2 = r3.A02.A04;
        return modeNumber2;
    }

    public static void A05(C3361Hz r7, long r8) {
        r7.A0X(r7.A07() + 4);
        r7.A00[r7.A07() - 4] = (byte) (r8 & 255);
        r7.A00[r7.A07() - 3] = (byte) ((r8 >>> 8) & 255);
        r7.A00[r7.A07() - 2] = (byte) ((r8 >>> 16) & 255);
        r7.A00[r7.A07() - 1] = (byte) (255 & (r8 >>> 24));
    }

    public static boolean A06(C3361Hz r1) {
        return AbstractC3243Cv.A0A(1, r1, true);
    L5:
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3237Co
    public final long A07(C3361Hz r6) {
        int r4 = 0;
        if ((r6.A00[0] & 1) != 1) goto L6;
        return -1;
    L6:
        int r3 = A01(r6.A00[0], this.A01);
        if (this.A04 == false) goto L9;
        int packetBlockSize = this.A00;
        r4 = (packetBlockSize + r3) / 4;
    L9:
        A05(r6, r4);
        this.A04 = true;
        int samplesInPacket = A06[2].length();
        if (samplesInPacket == 7) goto L14;
        String[] r2 = A06;
        r2[6] = "lV1SPFBYbG5lxAnFlWta4jj5erMHhp00";
        r2[3] = "grWENQhpkSsLY54DCH6OLJaVWIdWM4Dq";
        this.A00 = r3;
        return r4;
    L14:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3237Co
    public final void A08(long r5) {
        super.A08(r5);
        int r1 = 0;
        if (r5 == 0) goto L10;
        boolean r0 = true;
    L5:
        this.A04 = r0;
        C3242Cu r2 = this.A03;
        if (r2 == null) goto L8;
        r1 = r2.A03;
    L8:
        this.A00 = r1;
        return;
    L10:
        r0 = false;
        goto L5
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3237Co
    public final void A09(boolean r2) {
        super.A09(r2);
        if (r2 == false) goto L5;
        this.A01 = null;
        this.A03 = null;
        this.A02 = null;
    L5:
        this.A00 = 0;
        this.A04 = false;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3237Co
    public final boolean A0A(C3361Hz r17, long r18, C3236Cn r20) throws IOException, InterruptedException {
        if (this.A01 == null) goto L6;
        return false;
    L6:
        C3239Cq r0 = A02(r17);
        this.A01 = r0;
        if (r0 != null) goto L9;
        return true;
    L9:
        ArrayList r12 = new ArrayList();
        r12.add(this.A01.A02.A09);
        r12.add(this.A01.A03);
        r20.A00 = Format.A07(null, A03(0, 12, 20), null, this.A01.A02.A02, -1, this.A01.A02.A05, (int) this.A01.A02.A06, r12, null, 0, null);
        return true;
    }
}
