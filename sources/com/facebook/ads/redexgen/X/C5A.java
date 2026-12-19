package com.facebook.ads.redexgen.X;

import com.applovin.mediation.MaxErrorCodes;
import com.google.android.gms.location.LocationRequest;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5A, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C5A extends AbstractC3216Bq {
    public static byte[] A0C;
    public static String[] A0D;
    public static final int[] A0E = null;
    public static final int[] A0F = null;
    public static final int[] A0G = null;
    public static final int[] A0H = null;
    public static final int[] A0I = null;
    public static final int[] A0J = null;
    public static final int[] A0K = null;
    public byte A00;
    public byte A01;
    public int A02;
    public int A03;
    public C3306Fu A04;
    public List<C3299Fn> A05;
    public List<C3299Fn> A06;
    public boolean A07;
    public final int A08;
    public final int A09;
    public final C3361Hz A0A;
    public final ArrayList<C3306Fu> A0B;

    public static String A04(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0C, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 55);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A07() {
        byte[] r3 = {-18, -3, -3, -7, -10, -16, -18, 1, -10, -4, -5, -68, 5, -70, -6, -3, -63, -70, -16, -14, -18, -70, -61, -67, -59};
        if (A0D[3].length() == 21) goto L7;
        A0D[5] = "Dii1DZOZQfkEzXA6fYCCVz7kQ8ZnR11r";
        A0C = r3;
        return;
    L7:
        throw new RuntimeException();
    }

    static {
        A0D = new String[]{"", "UOqHcTLtEs7RiTmy1QusyMeFEB23VRO4", "RTk1kBX5PmCwF3vSKDHM5RpxSToEVllh", "JV0f3puRHBuDT0TwlUq0wFp", "x2su64Hvd39hRMCT3aa5nJ2s0reV8jFq", "Uq5EuILG8kpYquwld9Hd2RiG7wrTKtDW", "n7d5UKOeFpSokQbO2p0B5", "QmvZ7EzKQdyrN87iPZyE0qt0G2nn9i3V"};
        A07();
        A0G = new int[]{11, 1, 3, 12, 14, 5, 7, 9};
        A0F = new int[]{0, 4, 8, 12, 16, 20, 24, 28};
        A0K = new int[]{-1, -16711936, -16776961, -16711681, -65536, -256, -65281};
        A0E = new int[]{32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, 250, 97, 98, 99, 100, 101, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, 103, LocationRequest.PRIORITY_LOW_POWER, LocationRequest.PRIORITY_NO_POWER, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 231, 247, 209, 241, 9632};
        A0H = new int[]{174, 176, 189, 191, 8482, 162, 163, 9834, 224, 32, 232, 226, 234, 238, 244, 251};
        A0I = new int[]{193, 201, 211, 218, 220, 252, 8216, 161, 42, 39, 8212, 169, 8480, 8226, 8220, 8221, 192, 194, 199, CrashConfig.DEFAULT_MAX_NO_OF_LINES, 202, 203, 235, 206, 207, 239, 212, 217, 249, 219, 171, 187};
        A0J = new int[]{195, 227, 205, MaxErrorCodes.NO_FILL, 236, 210, 242, 213, 245, 123, 125, 92, 94, 95, 124, 126, 196, 228, 214, 246, 223, 165, 164, 9474, 197, 229, 216, 248, 9484, 9488, 9492, 9496};
    }

    public C5A(String r5, int r6) {
        this.A0A = new C3361Hz();
        this.A0B = new ArrayList();
        this.A04 = new C3306Fu(0, 4);
        if (A04(0, 25, 86).equals(r5) == false) goto L11;
        int r0 = 2;
    L5:
        this.A08 = r0;
        switch(r6) {
            case 3: goto L10;
            case 4: goto L10;
            default: goto L7;
        };
    L7:
        this.A09 = 1;
    L8:
        A0B(0);
        A06();
        return;
    L10:
        this.A09 = 2;
        goto L8
    L11:
        r0 = 3;
        goto L5
    }

    public static char A00(byte r1) {
        int index = A0E[(r1 & 127) - 32];
        return (char) index;
    }

    public static char A01(byte r1) {
        int[] r0 = A0I;
        int index = r0[r1 & 31];
        return (char) index;
    }

    public static char A02(byte r1) {
        int[] r0 = A0J;
        int index = r0[r1 & 31];
        return (char) index;
    }

    public static char A03(byte r1) {
        int[] r0 = A0H;
        int index = r0[r1 & 15];
        return (char) index;
    }

    private List<C3299Fn> A05() {
        ArrayList r2 = new ArrayList();
        int i = 0;
    L4:
        if (i >= this.A0B.size()) goto L9;
        C3299Fn r0 = this.A0B.get(i).A05();
        if (r0 == null) goto L8;
        r2.add(r0);
    L8:
        i = i + 1;
        goto L4
    L9:
        return r2;
    }

    private void A06() {
        this.A04.A09(this.A02);
        this.A0B.clear();
        this.A0B.add(this.A04);
    }

    private void A08(byte r4) {
        this.A04.A08(' ');
        boolean r2 = true;
        if ((r4 & 1) != 1) goto L6;
    L4:
        int style = (r4 >> 1) & 7;
        this.A04.A0E(style, r2);
        return;
    L6:
        r2 = false;
        goto L4
    }

    private void A09(byte r5) {
        switch(r5) {
            case 32: goto L36;
            case 33: goto L4;
            case 34: goto L4;
            case 35: goto L4;
            case 36: goto L4;
            case 37: goto L34;
            case 38: goto L28;
            case 39: goto L26;
            case 40: goto L4;
            case 41: goto L20;
            default: goto L4;
        };
    L4:
        int r1 = this.A02;
        if (r1 != 0) goto L7;
        return;
    L7:
        switch(r5) {
            case 33: goto L19;
            case 36: goto L8;
            case 44: goto L15;
            case 45: goto L11;
            case 46: goto L10;
            case 47: goto L9;
            default: goto L8;
        };
    L8:
        return;
    L9:
        this.A05 = A05();
        A06();
        return;
    L10:
        A06();
        return;
    L11:
        if (r1 == 1) goto L13;
        return;
    L13:
        if (this.A04.A0F() == true) goto L41;
        this.A04.A07();
        return;
    L41:
        return;
    L15:
        this.A05 = null;
        if (r1 == 1) goto L18;
        if (r1 == 3) goto L18;
        return;
    L18:
        A06();
        return;
    L19:
        this.A04.A06();
        return;
    L20:
        A0B(3);
        if (A0D[5].charAt(21) == 'k') goto L25;
        A0D[3] = "pIRkBqgh";
        return;
    L25:
        throw new RuntimeException();
    L26:
        A0B(1);
        A0C(4);
        return;
    L28:
        A0B(1);
        String[] r2 = A0D;
        String r3 = r2[7];
        String r4 = r2[1];
        if (r3.charAt(23) == r4.charAt(23)) goto L32;
        A0D[3] = "7AFdC54jnBMcb1fQALYn1FmxfK";
        A0C(3);
        return;
    L32:
        String[] r6 = A0D;
        r6[6] = "j0BFBVzEby1MIwgBQMEQk";
        r6[0] = "";
        A0C(3);
        return;
    L34:
        A0B(1);
        A0C(2);
        return;
    L36:
        A0B(2);
    }

    private void A0A(byte r7, byte r8) {
        int r3 = A0G[r7 & 7];
        int row = r8 & 32;
        boolean isCursor = false;
        if (row == 0) goto L30;
        int row2 = 1;
    L5:
        if (row2 == 0) goto L7;
        r3 = r3 + 1;
    L7:
        int row3 = this.A04.A04();
        if (r3 == row3) goto L16;
        int row4 = this.A02;
        if (row4 != 1) goto L12;
    L14:
        this.A04.A0C(r3);
        goto L16
    L12:
        if (this.A04.A0F() == true) goto L14;
        int r2 = this.A02;
        int row5 = this.A03;
        C3306Fu r1 = new C3306Fu(r2, row5);
        this.A04 = r1;
        this.A0B.add(r1);
    L16:
        if ((r8 & 16) != 16) goto L29;
        int cursorOrStyle = 1;
    L18:
        int row6 = r8 & 1;
        if (row6 != 1) goto L21;
        isCursor = true;
    L21:
        int row7 = r8 >> 1;
        int r4 = row7 & 7;
        C3306Fu r5 = this.A04;
        if (cursorOrStyle == 0) goto L28;
        int row8 = 8;
    L24:
        r5.A0E(row8, isCursor);
        if (cursorOrStyle == 0) goto L31;
        C3306Fu r6 = this.A04;
        int row9 = A0F[r4];
        r6.A0B(row9);
        return;
    L31:
        return;
    L28:
        row8 = r4;
        goto L24
    L29:
        cursorOrStyle = 0;
        goto L18
    L30:
        row2 = 0;
        goto L5
    }

    private void A0B(int r6) {
        if (this.A02 != r6) goto L5;
        return;
    L5:
        int r4 = this.A02;
        this.A02 = r6;
        A06();
        String[] r2 = A0D;
        String r1 = r2[6];
        String r0 = r2[0];
        int r3 = r1.length();
        int oldCaptionMode = r0.length();
        if (r3 == oldCaptionMode) goto L15;
        String[] r5 = A0D;
        r5[7] = "ABJBOr9tpuOfw3WTn1dkaeDCVhgUjFFd";
        r5[1] = "d4G6TzBMILcpXDpqIyaB8VlXWHVbvB7r";
        if (r4 != 3) goto L10;
    L12:
        this.A05 = null;
        return;
    L10:
        if (r6 == 1) goto L12;
        if (r6 == 0) goto L12;
        return;
    L15:
        throw new RuntimeException();
    }

    private void A0C(int r2) {
        this.A03 = r2;
        this.A04.A0A(r2);
    }

    public static boolean A0D(byte r1) {
        if ((r1 & 240) != 16) goto L6;
        return true;
    L6:
        return false;
    }

    private boolean A0E(byte r6, byte r7) {
        boolean r4 = A0D(r6);
        if (r4 == false) goto L17;
        boolean isRepeatableControl = this.A07;
        if (isRepeatableControl == true) goto L7;
    L16:
        this.A07 = true;
        this.A00 = r6;
        this.A01 = r7;
        goto L17
    L7:
        if (this.A00 != r6) goto L16;
        if (this.A01 != r7) goto L16;
        this.A07 = false;
        if (A0D[3].length() == 21) goto L15;
        String[] r2 = A0D;
        r2[7] = "tLHt8UhnxX3deh7O9w8vVVmAo0sQxALm";
        r2[1] = "EbP4Ke60ENtBy2kbmKo88ltRhFojrrj9";
        return true;
    L15:
        throw new RuntimeException();
    L17:
        boolean isRepeatableControl2 = A0F(r6, r7);
        if (isRepeatableControl2 == false) goto L21;
        A08(r7);
    L20:
        return r4;
    L21:
        boolean isRepeatableControl3 = A0H(r6, r7);
        if (isRepeatableControl3 == false) goto L24;
        A0A(r6, r7);
        goto L20
    L24:
        boolean isRepeatableControl4 = A0I(r6, r7);
        if (isRepeatableControl4 == false) goto L27;
        this.A04.A0D(r7 - 32);
        goto L20
    L27:
        boolean r3 = A0G(r6, r7);
        String[] r5 = A0D;
        if (r5[6].length() == r5[0].length()) goto L32;
        A0D[5] = "swbvKOmcGgaLmVTPPwnrE4ARixZyKCFo";
        if (r3 == false) goto L20;
    L31:
        A09(r7);
        goto L20
    L32:
        String[] r8 = A0D;
        r8[7] = "bB00fVvIMETGp28QmAgSrtQi1elcPeSe";
        r8[1] = "LRx4WR8VImivhrBFvPxZGhVFm5yp8QMB";
        if (r3 == false) goto L20;
        goto L20
    }

    public static boolean A0F(byte r1, byte r2) {
        if ((r1 & 247) == 17) goto L5;
    L8:
        return false;
    L5:
        if ((r2 & 240) != 32) goto L8;
        return true;
    }

    public static boolean A0G(byte r1, byte r2) {
        if ((r1 & 247) == 20) goto L5;
    L8:
        return false;
    L5:
        if ((r2 & 240) != 32) goto L8;
        return true;
    }

    public static boolean A0H(byte r1, byte r2) {
        if ((r1 & 240) == 16) goto L5;
    L8:
        return false;
    L5:
        if ((r2 & 192) != 64) goto L8;
        return true;
    }

    public static boolean A0I(byte r1, byte r2) {
        if ((r1 & 247) == 23) goto L5;
    L10:
        return false;
    L5:
        if (r2 < 33) goto L10;
        if (r2 > 35) goto L10;
        return true;
    }

    public static /* synthetic */ int[] A0J() {
        return A0K;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3216Bq
    public final /* bridge */ /* synthetic */ C5 A0L() throws C3301Fp {
        return super.A0L();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3216Bq
    public final /* bridge */ /* synthetic */ AbstractC3217Br A0M() throws C3301Fp {
        return super.A0M();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3216Bq
    public final WI A0N() {
        List<C3299Fn> r1 = this.A05;
        this.A06 = r1;
        return new WI(r1);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3216Bq
    public final /* bridge */ /* synthetic */ void A0O(C5 r1) throws C3301Fp {
        super.A0O(r1);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3216Bq
    public final void A0P(C5 r10) {
        this.A0A.A0b(r10.A01.array(), r10.A01.limit());
        boolean r8 = false;
        boolean r7 = false;
    L3:
        int r1 = this.A0A.A04();
        int r0 = this.A08;
        if (r1 < r0) goto L48;
        if (r0 != 2) goto L45;
        byte ccData2 = -4;
    L8:
        byte r4 = (byte) (this.A0A.A0E() & 127);
        byte ccDataHeader = (byte) (this.A0A.A0E() & 127);
        if ((ccData2 & 6) != 4) goto L3;
        int r2 = this.A09;
        if (r2 != 1) goto L15;
        if ((ccData2 & 1) != 0) goto L3;
    L15:
        if (r2 != 2) goto L19;
        if ((ccData2 & 1) != 1) goto L3;
    L19:
        if (r4 != 0) goto L22;
        if (ccDataHeader == 0) goto L3;
    L22:
        r8 = true;
        if ((r4 & 247) != 17) goto L30;
        int r5 = ccDataHeader & 240;
        if (A0D[3].length() == 21) goto L47;
        A0D[5] = "eaZSvvtKQ377g5qz65V0guECH3aHDc35";
        if (r5 != 48) goto L30;
        this.A04.A08(A03(ccDataHeader));
    L47:
        throw new RuntimeException();
    L30:
        if ((r4 & 246) != 18) goto L40;
        if ((ccDataHeader & 224) != 32) goto L40;
        C3306Fu r6 = this.A04;
        if (A0D[3].length() == 21) goto L47;
        String[] r3 = A0D;
        r3[6] = "seUeLqtTdSBoap5Vmsj4c";
        r3[0] = "";
        r6.A06();
        if ((r4 & 1) == 0) goto L37;
        this.A04.A08(A02(ccDataHeader));
        goto L3
    L37:
        this.A04.A08(A01(ccDataHeader));
    L40:
        if ((r4 & 224) == 0) goto L41;
        this.A04.A08(A00(r4));
        if ((ccDataHeader & 224) == 0) goto L3;
        this.A04.A08(A00(ccDataHeader));
        goto L3
    L41:
        r7 = A0E(r4, ccDataHeader);
        goto L3
    L45:
        ccData2 = (byte) this.A0A.A0E();
        goto L8
    L48:
        if (r8 == false) goto L89;
        if (r7 == true) goto L51;
        this.A07 = false;
    L51:
        int r9 = this.A02;
        if (r9 != 1) goto L54;
    L55:
        this.A05 = A05();
        return;
    L54:
        if (r9 == 3) goto L55;
        return;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3216Bq
    public final boolean A0R() {
        if (this.A05 == this.A06) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3216Bq, com.facebook.ads.redexgen.X.BB
    public final void AEV() {
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3216Bq, com.facebook.ads.redexgen.X.WL
    public final /* bridge */ /* synthetic */ void AGB(long r1) {
        super.AGB(r1);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3216Bq, com.facebook.ads.redexgen.X.BB
    public final void flush() {
        super.flush();
        this.A05 = null;
        this.A06 = null;
        A0B(0);
        A0C(4);
        A06();
        this.A07 = false;
        this.A00 = 0;
        this.A01 = 0;
    }
}
