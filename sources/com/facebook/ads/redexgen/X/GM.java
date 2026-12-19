package com.facebook.ads.redexgen.X;

import android.text.Layout;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class GM {
    public static byte[] A0G;
    public static String[] A0H;
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public Layout.Alignment A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public List<String> A0D;
    public boolean A0E;
    public boolean A0F;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0G, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 20);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A0G = new byte[]{117, -108, -106, -98, -102, -91, -94, -88, -95, -105, 83, -106, -94, -97, -94, -91, 83, -95, -94, -89, 83, -105, -104, -103, -100, -95, -104, -105, 97, -126, -85, -86, -80, 92, -97, -85, -88, -85, -82, 92, -86, -85, -80, 92, -96, -95, -94, -91, -86, -95, -96};
    }

    static {
        A0H = new String[]{"a0j0pjJovXsqGpLV", "nOyRGrgn0RrQrx8RLh1IVysMIGGZ9zSU", "HhM8cHVoe7oP095HvM3MDl3FTOytY8Nt", "qV96UZYP0XVtF", "KdjCZLvvBrBGDDTWJomEgtFOXhZQvXq0q", "EURW7oGImTlyr4LdZ1NjIT6oNREHOO5j", "RHBOYojiC1ffUGCaEMtUODJeCNdosg3N", "TICGsHQsoGjdDQAevjnKsbeUNwnFU3hV"};
        A02();
    }

    public GM() {
        A03();
    }

    public static int A00(int r2, String r3, String r4, int r5) {
        if (r3.isEmpty() == false) goto L5;
    L6:
        return r2;
    L5:
        if (r2 == (-1)) goto L6;
        if (r3.equals(r4) == true) goto L10;
        return -1;
    L10:
        return r2 + r5;
    }

    private final void A03() {
        String r1 = A01(0, 0, 41);
        this.A0A = r1;
        this.A0B = r1;
        this.A0D = Collections.emptyList();
        this.A0C = r1;
        this.A09 = null;
        this.A0F = false;
        this.A0E = false;
        this.A06 = -1;
        this.A07 = -1;
        this.A02 = -1;
        this.A05 = -1;
        this.A04 = -1;
        this.A08 = null;
    }

    public final float A04() {
        return this.A00;
    }

    public final int A05() {
        if (this.A0E == false) goto L7;
        return this.A01;
    L7:
        throw new IllegalStateException(A01(0, 29, 31));
    }

    public final int A06() {
        if (this.A0F == false) goto L7;
        return this.A03;
    L7:
        throw new IllegalStateException(A01(29, 22, 40));
    }

    public final int A07() {
        return this.A04;
    }

    public final int A08() {
        int r4 = this.A02;
        if (r4 == (-1)) goto L5;
    L7:
        int r3 = 0;
        if (r4 != 1) goto L15;
        int r1 = 1;
    L11:
        if (this.A05 != 1) goto L14;
        r3 = 2;
    L14:
        return r1 | r3;
    L15:
        r1 = 0;
        goto L11
    L5:
        if (this.A05 != (-1)) goto L7;
        return -1;
    }

    public final int A09(String r5, String r6, String[] r7, String r8) {
        if (this.A0A.isEmpty() == false) goto L16;
        String r3 = this.A0B;
        String[] r2 = A0H;
        String r1 = r2[5];
        String r4 = r2[1];
        if (r1.charAt(7) == r4.charAt(7)) goto L15;
        String[] r9 = A0H;
        r9[0] = "uGADXBaYz1rV8w4N";
        r9[3] = "04kRdzF0lWsSB";
        if (r3.isEmpty() == false) goto L16;
        if (this.A0D.isEmpty() == false) goto L16;
        if (this.A0C.isEmpty() == false) goto L16;
        return r6.isEmpty() ? 1 : 0;
    L15:
        throw new RuntimeException();
    L16:
        int r10 = A00(A00(A00(0, this.A0A, r5, 1073741824), this.A0B, r6, 2), this.A0C, r8, 4);
        if (r10 != (-1)) goto L19;
        return 0;
    L19:
        if (Arrays.asList(r7).containsAll(this.A0D) == true) goto L23;
        return 0;
    L23:
        return r10 + (this.A0D.size() * 4);
    }

    public final Layout.Alignment A0A() {
        return this.A08;
    }

    public final GM A0B(int r2) {
        this.A01 = r2;
        this.A0E = true;
        return this;
    }

    public final GM A0C(int r2) {
        this.A03 = r2;
        this.A0F = true;
        return this;
    }

    public final GM A0D(String r2) {
        this.A09 = IF.A0M(r2);
        return this;
    }

    public final GM A0E(boolean r1) {
        this.A02 = r1 ? 1 : 0;
        return this;
    }

    public final GM A0F(boolean r1) {
        this.A05 = r1 ? 1 : 0;
        return this;
    }

    public final GM A0G(boolean r1) {
        this.A07 = r1 ? 1 : 0;
        return this;
    }

    public final String A0H() {
        return this.A09;
    }

    public final void A0I(String r1) {
        this.A0A = r1;
    }

    public final void A0J(String r1) {
        this.A0B = r1;
    }

    public final void A0K(String r1) {
        this.A0C = r1;
    }

    public final void A0L(String[] r2) {
        this.A0D = Arrays.asList(r2);
    }

    public final boolean A0M() {
        return this.A0E;
    }

    public final boolean A0N() {
        return this.A0F;
    }

    public final boolean A0O() {
        if (this.A06 != 1) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean A0P() {
        if (this.A07 != 1) goto L5;
        return true;
    L5:
        return false;
    }
}
