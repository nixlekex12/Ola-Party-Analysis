package com.facebook.ads.redexgen.X;

import android.util.Pair;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.util.Arrays;
import java.util.Collections;
import okio.Segment;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3739Wy implements InterfaceC3244Cy {
    public static byte[] A0K;
    public static String[] A0L;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public long A09;
    public long A0A;
    public long A0B;
    public Format A0C;
    public C4 A0D;
    public String A0E;
    public boolean A0F;
    public boolean A0G;
    public final C3360Hy A0H;
    public final C3361Hz A0I;
    public final String A0J;

    public static String A03(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A0K, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        if (A0L[1].charAt(8) != 'b') goto L6;
        String[] r2 = A0L;
        r2[6] = "y88DdvbFX6MPRa9z5ZeTPeJlbkGd2RA6";
        r2[4] = "7eDKdIkFThzm8wa04NY5bFVXWVarNGHW";
        if (r7 >= r8) goto L11;
        r3[r7] = (byte) ((r3[r7] ^ r6) ^ 112);
        r7 = r7 + 1;
        goto L3
    L11:
        return new String(r3);
    L6:
        throw new RuntimeException();
    }

    public static void A04() {
        A0K = new byte[]{57, 45, 60, 49, 55, 119, 53, 40, 108, 57, 117, 52, 57, 44, 53};
    }

    static {
        A0L = new String[]{"UXkay4rUGskktYzxNvudWKkCsEVxw", "TbZCK2AobFbud3dzlhL4ME6xz6dWV35u", "g54hQOaX", "Hzwenjp7P2fY81mJ8QBm2GDgQOuz90wV", "pL9ldBQtoqrc20elRWolxWe4zjdgoW6T", "TPLjBFOallz6251M1W6TB1HqEI4wd", "DLwQdeQQFfiBx7iMVYuUh1sumwfdr4oM", "y7d3scFL40rvPqI5TaUsSswOsLgzDZPi"};
        A04();
    }

    public C3739Wy(String r3) {
        this.A0J = r3;
        C3361Hz r0 = new C3361Hz(Segment.SHARE_MINIMUM);
        this.A0I = r0;
        this.A0H = new C3360Hy(r0.A00);
    }

    private int A00(C3360Hy r4) throws C31699v {
        int r2 = r4.A01();
        Pair<Integer, Integer> config = AbstractC3340He.A02(r4, true);
        int bitsLeft = ((Integer) config.first).intValue();
        this.A05 = bitsLeft;
        int bitsLeft2 = ((Integer) config.second).intValue();
        this.A02 = bitsLeft2;
        int bitsLeft3 = r4.A01();
        return r2 - bitsLeft3;
    }

    private int A01(C3360Hy r4) throws C31699v {
        int r2 = 0;
        int muxSlotLengthBytes = this.A03;
        if (muxSlotLengthBytes != 0) goto L8;
    L4:
        int tmp = r4.A04(8);
        r2 = r2 + tmp;
        if (tmp == 255) goto L4;
        return r2;
    L8:
        throw new C31699v();
    }

    public static long A02(C3360Hy r1) {
        int bytesForValue = r1.A04(2);
        return r1.A04((bytesForValue + 1) * 8);
    }

    private void A05(int r3) {
        this.A0I.A0W(r3);
        this.A0H.A0B(this.A0I.A00);
    }

    private void A06(C3360Hy r5) throws C31699v {
        boolean useSameStreamMux = r5.A0F();
        if (useSameStreamMux == true) goto L9;
        this.A0G = true;
        A08(r5);
    L5:
        int r3 = this.A00;
        if (A0L[2].length() != 8) goto L8;
        A0L[1] = "yEjpzXBGbjL6zW81s4nwg5Kx41FgkglX";
        if (r3 != 0) goto L23;
        if (this.A04 != 0) goto L21;
        A09(r5, A01(r5));
        boolean useSameStreamMux2 = this.A0F;
        if (useSameStreamMux2 == false) goto L24;
        r5.A08((int) this.A09);
        return;
    L24:
        return;
    L21:
        throw new C31699v();
    L23:
        throw new C31699v();
    L8:
        throw new RuntimeException();
    L9:
        boolean useSameStreamMux3 = this.A0G;
        if (useSameStreamMux3 == true) goto L5;
    }

    private void A07(C3360Hy r2) {
        int r0 = r2.A04(3);
        this.A03 = r0;
        switch(r0) {
            case 0: goto L8;
            case 1: goto L7;
            case 2: goto L4;
            case 3: goto L6;
            case 4: goto L6;
            case 5: goto L6;
            case 6: goto L5;
            case 7: goto L5;
            default: goto L4;
        };
    L4:
        return;
    L5:
        r2.A08(1);
        return;
    L6:
        r2.A08(6);
        return;
    L7:
        r2.A08(9);
        return;
    L8:
        r2.A08(8);
    }

    private void A08(C3360Hy r19) throws C31699v {
        int r2 = r19.A04(1);
        if (r2 != 1) goto L32;
        int r0 = r19.A04(1);
    L5:
        this.A00 = r0;
        if (r0 != 0) goto L38;
        if (r2 != 1) goto L10;
        A02(r19);
    L10:
        if (r19.A0F() == false) goto L36;
        this.A04 = r19.A04(6);
        int r1 = r19.A04(4);
        int r3 = r19.A04(3);
        if (r1 != 0) goto L34;
        if (r3 != 0) goto L34;
        if (r2 != 0) goto L31;
        int r4 = r19.A03();
        int r5 = A00(r19);
        r19.A07(r4);
        byte[] r6 = new byte[(r5 + 7) / 8];
        r19.A0D(r6, 0, r5);
        Format r7 = Format.A07(this.A0E, A03(0, 15, 40), null, -1, -1, this.A02, this.A05, Collections.singletonList(r6), null, 0, this.A0J);
        if (r7.equals(this.A0C) == true) goto L19;
        this.A0C = r7;
        this.A0A = 1024000000 / ((long) r7.A0C);
        this.A0D.A5n(r7);
    L19:
        A07(r19);
        boolean r8 = r19.A0F();
        this.A0F = r8;
        this.A09 = 0;
        if (r8 == false) goto L25;
        if (r2 != 1) goto L28;
        this.A09 = A02(r19);
    L28:
        boolean otherDataLenEsc = r19.A0F();
        this.A09 = (this.A09 << 8) + ((long) r19.A04(8));
        if (otherDataLenEsc == true) goto L28;
    L25:
        if (r19.A0F() == false) goto L41;
        r19.A08(8);
        return;
    L41:
        return;
    L31:
        r19.A08(((int) A02(r19)) - A00(r19));
    L34:
        throw new C31699v();
    L36:
        throw new C31699v();
    L38:
        throw new C31699v();
    L32:
        r0 = 0;
        goto L5
    }

    private void A09(C3360Hy r9, int r10) {
        int r2 = r9.A03();
        int bitPosition = r2 & 7;
        if (bitPosition != 0) goto L7;
        int bitPosition2 = r2 >> 3;
        this.A0I.A0Y(bitPosition2);
    L5:
        this.A0D.AFR(this.A0I, r10);
        this.A0D.AFS(this.A0B, 1, r10, 0, null);
        this.A0B += this.A0A;
        return;
    L7:
        int bitPosition3 = r10 * 8;
        r9.A0D(this.A0I.A00, 0, bitPosition3);
        C3361Hz r4 = this.A0I;
        String[] r3 = A0L;
        String r1 = r3[6];
        String r5 = r3[4];
        int r6 = r1.charAt(4);
        int bitPosition4 = r5.charAt(4);
        if (r6 != bitPosition4) goto L10;
        String[] r7 = A0L;
        r7[6] = "hISKdmFcBvkt3UkKbTRUxOfzbLN5RWYH";
        r7[4] = "PVNedBTwWz01jOulB5OdqyWGI6cUIeHW";
        r4.A0Y(0);
        goto L5
    L10:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3244Cy
    public final void A4R(C3361Hz r6) throws C31699v {
    L2:
        int r3 = r6.A04();
        if (A0L[1].charAt(8) != 'b') goto L5;
        String[] r2 = A0L;
        r2[3] = "OUH24t4ef0Bd1TNZZrzghovIx2sIzWi9";
        r2[7] = "WHKixNlsxExZUks5bFrxsUMqOnC83dmQ";
        if (r3 <= 0) goto L35;
        switch(this.A08) {
            case 0: goto L27;
            case 1: goto L18;
            case 2: goto L14;
            case 3: goto L11;
            default: goto L2;
        };
    L11:
        int r4 = Math.min(r6.A04(), this.A06 - this.A01);
        byte[] r1 = this.A0H.A00;
        int bytesToRead = this.A01;
        r6.A0c(r1, bytesToRead, r4);
        int r5 = this.A01 + r4;
        this.A01 = r5;
        int bytesToRead2 = this.A06;
        if (r5 != bytesToRead2) goto L2;
        this.A0H.A07(0);
        A06(this.A0H);
        this.A08 = 0;
        goto L2
    L14:
        int bytesToRead3 = this.A07;
        int r7 = ((bytesToRead3 & (-225)) << 8) | r6.A0E();
        this.A06 = r7;
        if (r7 <= this.A0I.A00.length) goto L17;
        A05(this.A06);
    L17:
        this.A01 = 0;
        this.A08 = 3;
        goto L2
    L18:
        int r8 = r6.A0E();
        if ((r8 & 224) == 224) goto L20;
        if (r8 == 86) goto L2;
        this.A08 = 0;
        goto L2
    L20:
        this.A07 = r8;
        if (A0L[2].length() != 8) goto L23;
        A0L[2] = "GLemk9OP";
        this.A08 = 2;
        goto L2
    L23:
        throw new RuntimeException();
    L27:
        int r9 = r6.A0E();
        if (A0L[2].length() != 8) goto L29;
        A0L[2] = "lkshyeX1";
        if (r9 != 86) goto L2;
    L31:
        this.A08 = 1;
        goto L2
    L29:
        A0L[2] = "GS3bIWmA";
        if (r9 != 86) goto L2;
    L35:
        return;
    L5:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3244Cy
    public final void A4p(InterfaceC3220Bu r3, DC r4) {
        r4.A05();
        this.A0D = r3.AGi(r4.A03(), 1);
        this.A0E = r4.A04();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3244Cy
    public final void ADs() {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3244Cy
    public final void ADt(long r1, boolean r3) {
        this.A0B = r1;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3244Cy
    public final void AFg() {
        this.A08 = 0;
        this.A0G = false;
    }
}
