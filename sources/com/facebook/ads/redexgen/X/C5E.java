package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5E, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C5E {
    public static byte[] A02;
    public static String[] A03;
    public final C3821a5<AnonymousClass56, C5C> A00;
    public final C29992s<AnonymousClass56> A01;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A02, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 71);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A02 = new byte[]{-99, -59, -61, -60, 112, -64, -62, -65, -58, -71, -76, -75, 112, -74, -68, -79, -73, 112, -96, -94, -107, 112, -65, -62, 112, -96, -97, -93, -92};
    }

    static {
        A03 = new String[]{"WXpxlTya5H7kpLIT7UUfzIgXOYds4Vfk", "JVDNa5tAOP", "C1CZfaM4quGDjTOWU4x6KBGTC5pPu33J", "VymAVHyd", "K8p7KG0zsDoAf7GmBTiUCUpdPzk9iS4o", "MydLOSuorekD0WEADrXIrTB2aFx1Ufvf", "1zIVUT6Fxq52O6VZbnoN9TsXnO1jN3fj", "z9Q03TMU5lxkReREt3I6AE4mCa6N3G46"};
        A02();
    }

    public C5E() {
        this.A00 = new C3821a5();
        this.A01 = new C29992s();
    }

    private C30414j A00(AnonymousClass56 r8, int r9) {
        int r4 = this.A00.A08(r8);
        if (r4 >= 0) goto L5;
        return null;
    L5:
        C3821a5<AnonymousClass56, C5C> r3 = this.A00;
        if (A03[5].charAt(20) == 'R') goto L38;
        A03[5] = "RHZyqyNxFTR6m1AGKtHrgUPkGPlMmpqW";
        C5C r5 = r3.A0B(r4);
        if (r5 == null) goto L36;
        int r6 = r5.A00 & r9;
        String[] r2 = A03;
        String r1 = r2[0];
        String r7 = r2[6];
        int r10 = r1.charAt(30);
        int index = r7.charAt(30);
        if (r10 == index) goto L31;
        if (r6 == 0) goto L36;
    L12:
        int index2 = r9 ^ (-1);
        r5.A00 &= index2;
        if (r9 != 4) goto L24;
        C30414j r11 = r5.A02;
    L15:
        int r12 = r5.A00;
        if (A03[5].charAt(20) == 'R') goto L21;
        String[] r13 = A03;
        r13[0] = "LDlhycQGZBtlD6IMRSONBH11SqKxQWfy";
        r13[6] = "DCgYh9gvbnrpKHe96mnmPCff01xTtOfJ";
        int index3 = r12 & 12;
        if (index3 != 0) goto L20;
    L19:
        this.A00.A0A(r4);
        C5C.A02(r5);
    L20:
        return r11;
    L21:
        String[] r14 = A03;
        r14[7] = "9mfdPnfY5V3FVy8Q2gQ6uDsmmOIXndsz";
        r14[2] = "ekMjHGebRREBiMI4gT56rHDvbCCByAvd";
        int index4 = r12 & 12;
        if (index4 != 0) goto L20;
    L24:
        String[] r15 = A03;
        String r16 = r15[7];
        String r17 = r15[2];
        int r18 = r16.charAt(19);
        int index5 = r17.charAt(19);
        if (r18 != index5) goto L27;
        String[] r19 = A03;
        r19[1] = "AZoo0ocwP6";
        r19[3] = "Mxzo3dXJ";
        if (r9 != 8) goto L35;
        r11 = r5.A01;
        goto L15
    L35:
        throw new IllegalArgumentException(A01(0, 29, 9));
    L27:
        throw new RuntimeException();
    L31:
        String[] r20 = A03;
        r20[0] = "nmlFinlgwywloeecjd6T2DESHLiwmDf9";
        r20[6] = "PTtZpiu630HNHwiWHX52cLnM9FmNSlfo";
        if (r6 != 0) goto L12;
    L36:
        return null;
    L38:
        throw new RuntimeException();
    }

    public final C30414j A03(AnonymousClass56 r2) {
        return A00(r2, 8);
    }

    public final C30414j A04(AnonymousClass56 r2) {
        return A00(r2, 4);
    }

    public final AnonymousClass56 A05(long r2) {
        return this.A01.A08(r2);
    }

    public final void A06() {
        this.A00.clear();
        this.A01.A09();
    }

    public final void A07() {
        C5C.A01();
    }

    public final void A08(long r2, AnonymousClass56 r4) {
        this.A01.A0B(r2, r4);
    }

    public final void A09(AnonymousClass56 r3) {
        C5C r1 = this.A00.get(r3);
        if (r1 != null) goto L5;
        r1 = C5C.A00();
        this.A00.put(r3, r1);
    L5:
        r1.A00 |= 1;
    }

    public final void A0A(AnonymousClass56 r3) {
        C5C r1 = this.A00.get(r3);
        if (r1 != null) goto L5;
        return;
    L5:
        r1.A00 &= -2;
    }

    public final void A0B(AnonymousClass56 r3) {
        int r1 = this.A01.A06() - 1;
    L3:
        if (r1 < 0) goto L7;
        if (r3 == this.A01.A07(r1)) goto L6;
        r1 = r1 - 1;
        goto L3
    L6:
        this.A01.A0A(r1);
    L7:
        C5C info = this.A00.remove(r3);
        if (info == null) goto L14;
        C5C.A02(info);
        return;
    }

    public final void A0C(AnonymousClass56 r1) {
        A0A(r1);
    }

    public final void A0D(AnonymousClass56 r3, C30414j r4) {
        C5C r1 = this.A00.get(r3);
        if (r1 != null) goto L5;
        r1 = C5C.A00();
        this.A00.put(r3, r1);
    L5:
        r1.A00 |= 2;
        r1.A02 = r4;
    }

    public final void A0E(AnonymousClass56 r3, C30414j r4) {
        C5C r1 = this.A00.get(r3);
        if (r1 != null) goto L5;
        r1 = C5C.A00();
        this.A00.put(r3, r1);
    L5:
        r1.A01 = r4;
        r1.A00 |= 8;
    }

    public final void A0F(AnonymousClass56 r3, C30414j r4) {
        C5C r1 = this.A00.get(r3);
        if (r1 != null) goto L5;
        r1 = C5C.A00();
        this.A00.put(r3, r1);
    L5:
        r1.A02 = r4;
        r1.A00 |= 4;
    }

    public final void A0G(C5D r9) {
        int r5 = this.A00.size() - 1;
    L3:
        if (r5 < 0) goto L30;
        AnonymousClass56 r4 = this.A00.A09(r5);
        C5C r3 = this.A00.A0A(r5);
        if ((r3.A00 & 3) != 3) goto L8;
        r9.AGo(r4);
    L7:
        C5C.A02(r3);
        r5 = r5 - 1;
        goto L3
    L8:
        int index = r3.A00;
        if ((index & 1) == 0) goto L17;
        if (r3.A02 != null) goto L13;
        r9.AGo(r4);
        goto L7
    L13:
        C30414j r7 = r3.A02;
        C30414j r6 = r3.A01;
        if (A03[5].charAt(20) == 'R') goto L29;
        String[] r2 = A03;
        r2[1] = "fJVAe19tdP";
        r2[3] = "3fJsXDGb";
        r9.AEB(r4, r7, r6);
        goto L7
    L29:
        throw new RuntimeException();
    L17:
        if ((r3.A00 & 14) != 14) goto L20;
        r9.AE9(r4, r3.A02, r3.A01);
        goto L7
    L20:
        if ((r3.A00 & 12) != 12) goto L22;
        r9.AED(r4, r3.A02, r3.A01);
        goto L7
    L22:
        int index2 = r3.A00;
        if ((index2 & 4) == 0) goto L25;
        r9.AEB(r4, r3.A02, null);
        goto L7
    L25:
        int index3 = r3.A00;
        if ((index3 & 8) == 0) goto L7;
        r9.AE9(r4, r3.A02, r3.A01);
        goto L7
    }

    public final boolean A0H(AnonymousClass56 r3) {
        C5C record = this.A00.get(r3);
        if (record != null) goto L5;
    L7:
        return false;
    L5:
        if ((record.A00 & 1) == 0) goto L7;
        return true;
    }

    public final boolean A0I(AnonymousClass56 r2) {
        C5C record = this.A00.get(r2);
        if (record != null) goto L5;
    L8:
        return false;
    L5:
        if ((record.A00 & 4) == 0) goto L8;
        return true;
    }
}
