package com.facebook.ads.redexgen.X;

import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ck, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3233Ck {
    public static byte[] A0B;
    public static final int A0C = 0;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public long A05;
    public long A06;
    public long A07;
    public long A08;
    public final int[] A09;
    public final C3361Hz A0A;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0B, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 10);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A0B = new byte[]{122, -110, -110, 126, -85, -66, -74, -85, -87, -70, -85, -86, 102, -107, -83, -83, -103, 102, -87, -89, -74, -70, -69, -72, -85, 102, -74, -89, -70, -70, -85, -72, -76, 102, -89, -70, 102, -88, -85, -83, -81, -76, 102, -75, -84, 102, -74, -89, -83, -85, -63, -70, -65, -63, -68, -68, -69, -66, -64, -79, -80, 108, -82, -75, -64, 108, -65, -64, -66, -79, -83, -71, 108, -66, -79, -62, -75, -65, -75, -69, -70};
    }

    static {
        A01();
        A0C = IF.A08(A00(0, 4, 33));
    }

    public C3233Ck() {
        this.A09 = new int[255];
        this.A0A = new C3361Hz(255);
    }

    public final void A02() {
        this.A03 = 0;
        this.A04 = 0;
        this.A05 = 0;
        this.A08 = 0;
        this.A07 = 0;
        this.A06 = 0;
        this.A02 = 0;
        this.A01 = 0;
        this.A00 = 0;
    }

    public final boolean A03(InterfaceC3219Bt r9, boolean r10) throws IOException, InterruptedException {
        this.A0A.A0V();
        A02();
        if (r9.A7I() != (-1)) goto L5;
    L6:
        boolean hasEnoughBytes = true;
    L7:
        if (hasEnoughBytes == false) goto L10;
        boolean hasEnoughBytes2 = r9.ADw(this.A0A.A00, 0, 27, true);
        if (hasEnoughBytes2 == false) goto L10;
        if (this.A0A.A0M() == A0C) goto L21;
        if (r10 == false) goto L20;
        return false;
    L20:
        throw new C31699v(A00(4, 46, 60));
    L21:
        int r0 = this.A0A.A0E();
        this.A03 = r0;
        if (r0 == 0) goto L27;
        if (r10 == false) goto L26;
        return false;
    L26:
        throw new C31699v(A00(50, 31, 66));
    L27:
        this.A04 = this.A0A.A0E();
        this.A05 = this.A0A.A0J();
        this.A08 = this.A0A.A0K();
        this.A07 = this.A0A.A0K();
        this.A06 = this.A0A.A0K();
        int r1 = this.A0A.A0E();
        this.A02 = r1;
        this.A01 = r1 + 27;
        this.A0A.A0V();
        r9.ADv(this.A0A.A00, 0, this.A02);
        int r2 = 0;
    L29:
        if (r2 >= this.A02) goto L31;
        this.A09[r2] = this.A0A.A0E();
        int i = this.A00;
        this.A00 = i + this.A09[r2];
        r2 = r2 + 1;
        goto L29
    L31:
        return true;
    L10:
        if (r10 == false) goto L14;
        return false;
    L14:
        throw new EOFException();
    L5:
        if ((r9.A7I() - r9.A7d()) >= 27) goto L6;
        hasEnoughBytes = false;
        goto L7
    }
}
