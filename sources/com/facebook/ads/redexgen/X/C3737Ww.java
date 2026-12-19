package com.facebook.ads.redexgen.X;

import android.util.Log;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ww, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3737Ww implements DD {
    public static byte[] A0C;
    public static String[] A0D;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public long A04;
    public IB A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public final InterfaceC3244Cy A0A;
    public final C3360Hy A0B;

    public static String A00(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A0C, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        String[] r2 = A0D;
        if (r2[6].length() == r2[4].length()) goto L11;
        String[] r9 = A0D;
        r9[6] = "tGST5WGrXasfnynKry2Y";
        r9[4] = "X7BCEDGkhqj2a0M";
        if (r7 >= r8) goto L9;
        r3[r7] = (byte) ((r3[r7] - r6) - 105);
        r7 = r7 + 1;
        goto L3
    L9:
        return new String(r3);
    L11:
        throw new RuntimeException();
    }

    public static void A02() {
        A0C = new byte[]{-37, 40, 42, 45, 32, -37, 29, 52, 47, 32, 46, -44, -23, -9, -42, -23, -27, -24, -23, -10, -14, 11, 2, 21, 13, 2, 0, 17, 2, 1, -67, 16, 17, -2, 15, 17, -67, 0, 12, 1, 2, -67, 13, 15, 2, 3, 6, 21, -41, -67, 40, 65, 56, 75, 67, 56, 54, 71, 56, 55, -13, 70, 71, 52, 69, 71, -13, 60, 65, 55, 60, 54, 52, 71, 66, 69, -13, 69, 56, 52, 55, 60, 65, 58, -13, 56, 75, 71, 56, 65, 55, 56, 55, -13, 59, 56, 52, 55, 56, 69, -2, 23, 14, 33, 25, 14, 12, 29, 14, 13, -55, 28, 29, 10, 27, 29, -55, 18, 23, 13, 18, 12, 10, 29, 24, 27, -29, -55, 14, 33, 25, 14, 12, 29, 14, 13, -55};
    }

    static {
        A0D = new String[]{"wYbCHe4PqE0rUTWdo8mFq0UBpfkRDoC", "CuNoFwrXbx7Fup1Bnz4crpheboHEAq61", "i4a35YUA6bJnEiUQjLdSeulU0LA5VC2", "DQj4nZO33GsRRuNygGqDxWwIbU", "NTzjfKAdqL5R4ni", "Zn", "9Rh66LtnIoGSEkHARJ7O", "nCQ56kMXgmV4b9DPw80w9mtudgrGO1uA"};
        A02();
    }

    public C3737Ww(InterfaceC3244Cy r3) {
        this.A0A = r3;
        this.A0B = new C3360Hy(new byte[10]);
        this.A03 = 0;
    }

    private void A01() {
        this.A0B.A07(0);
        this.A04 = -9223372036854775807L;
        if (this.A08 == false) goto L11;
        this.A0B.A08(4);
        long r1 = ((long) this.A0B.A04(3)) << 30;
        this.A0B.A08(1);
        long pts = this.A0B.A04(15) << 15;
        long r2 = r1 | pts;
        this.A0B.A08(1);
        long pts2 = this.A0B.A04(15);
        long r3 = r2 | pts2;
        this.A0B.A08(1);
        if (this.A09 == false) goto L7;
    L9:
        this.A04 = this.A05.A07(r3);
        return;
    L7:
        if (this.A07 == false) goto L9;
        this.A0B.A08(4);
        long pts3 = this.A0B.A04(3);
        this.A0B.A08(1);
        long pts4 = (pts3 << 30) | ((long) (this.A0B.A04(15) << 15));
        this.A0B.A08(1);
        long pts5 = pts4 | ((long) this.A0B.A04(15));
        this.A0B.A08(1);
        this.A05.A07(pts5);
        this.A09 = true;
        goto L9
    }

    private void A03(int r2) {
        this.A03 = r2;
        this.A00 = 0;
    }

    private boolean A04() {
        this.A0B.A07(0);
        int r6 = this.A0B.A04(24);
        if (r6 == 1) goto L6;
        Log.w(A00(11, 9, 27), A00(20, 30, 52) + r6);
        this.A02 = -1;
        return false;
    L6:
        this.A0B.A08(8);
        int r5 = this.A0B.A04(16);
        this.A0B.A08(5);
        this.A06 = this.A0B.A0F();
        this.A0B.A08(2);
        this.A08 = this.A0B.A0F();
        this.A07 = this.A0B.A0F();
        this.A0B.A08(6);
        int packetLength = this.A0B.A04(8);
        this.A01 = packetLength;
        if (r5 != 0) goto L10;
        this.A02 = -1;
    L9:
        return true;
    L10:
        int startCodePrefix = r5 + 6;
        this.A02 = (startCodePrefix - 9) - packetLength;
        goto L9
    }

    private boolean A05(C3361Hz r4, byte[] r5, int r6) {
        int r2 = Math.min(r4.A04(), r6 - this.A00);
        if (r2 > 0) goto L5;
        return true;
    L5:
        if (r5 != null) goto L11;
        r4.A0Z(r2);
    L7:
        int bytesToRead = this.A00;
        int bytesToRead2 = bytesToRead + r2;
        this.A00 = bytesToRead2;
        if (bytesToRead2 != r6) goto L10;
        return true;
    L10:
        return false;
    L11:
        int bytesToRead3 = this.A00;
        r4.A0c(r5, bytesToRead3, r2);
        goto L7
    }

    @Override // com.facebook.ads.redexgen.X.DD
    public final void A4S(C3361Hz r8, boolean r9) throws C31699v {
        if (r9 == false) goto L8;
        int r6 = this.A03;
        String r5 = A00(11, 9, 27);
        switch(r6) {
            case 0: goto L6;
            case 1: goto L6;
            case 2: goto L47;
            case 3: goto L38;
            default: goto L6;
        };
    L6:
        A03(1);
        goto L8
    L38:
        int r7 = this.A02;
        String[] r2 = A0D;
        if (r2[1].charAt(7) == r2[7].charAt(7)) goto L44;
        A0D[3] = "iT6qZLxrsL5nFXzA5eMWRbmPpry";
        if (r7 == (-1)) goto L43;
    L42:
        Log.w(r5, A00(100, 37, 64) + this.A02 + A00(0, 11, 82));
    L43:
        this.A0A.ADs();
        goto L6
    L44:
        String[] r3 = A0D;
        r3[6] = "yVWHAKGbYqdJQnId175P";
        r3[4] = "7JSMzt33eVYw0UR";
        if (r7 == (-1)) goto L43;
    L47:
        Log.w(r5, A00(50, 50, 106));
    L8:
        if (r8.A04() <= 0) goto L48;
        int r10 = 0;
        switch(this.A03) {
            case 0: goto L37;
            case 1: goto L32;
            case 2: goto L27;
            case 3: goto L12;
            default: goto L8;
        };
    L12:
        int r11 = r8.A04();
        String[] r4 = A0D;
        if (r4[0].length() != r4[2].length()) goto L15;
        A0D[3] = "hjut4LIYfO6UEnzCC4LSiWMZuOq2ZkQ";
        int r0 = this.A02;
        if (r0 != (-1)) goto L25;
    L18:
        if (r10 <= 0) goto L20;
        r11 = r11 - r10;
        r8.A0X(r8.A06() + r11);
    L20:
        this.A0A.A4R(r8);
        int r1 = this.A02;
        if (r1 == (-1)) goto L8;
        int r12 = r1 - r11;
        this.A02 = r12;
        if (r12 != 0) goto L8;
        this.A0A.ADs();
        A03(1);
        goto L8
    L25:
        r10 = r11 - r0;
        goto L18
    L15:
        throw new RuntimeException();
    L27:
        if (A05(r8, this.A0B.A00, Math.min(10, this.A01)) == false) goto L8;
        if (A05(r8, null, this.A01) == false) goto L8;
        A01();
        this.A0A.ADt(this.A04, this.A06);
        A03(3);
        goto L8
    L32:
        if (A05(r8, this.A0B.A00, 9) == false) goto L8;
        if (A04() == false) goto L36;
        r10 = 2;
    L36:
        A03(r10);
        goto L8
    L37:
        r8.A0Z(r8.A04());
        goto L8
    }

    @Override // com.facebook.ads.redexgen.X.DD
    public final void A8q(IB r2, InterfaceC3220Bu r3, DC r4) {
        this.A05 = r2;
        this.A0A.A4p(r3, r4);
    }

    @Override // com.facebook.ads.redexgen.X.DD
    public final void AFg() {
        this.A03 = 0;
        this.A00 = 0;
        this.A09 = false;
        this.A0A.AFg();
    }
}
