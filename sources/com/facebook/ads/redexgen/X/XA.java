package com.facebook.ads.redexgen.X;

import com.google.android.gms.location.LocationRequest;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class XA implements InterfaceC3218Bs {
    public static byte[] A04;
    public static String[] A05;
    public static final InterfaceC3221Bv A06 = null;
    public static final int A07 = 0;
    public boolean A00;
    public final long A01;
    public final X9 A02;
    public final C3361Hz A03;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A04, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 70);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A04 = new byte[]{-8, -13, -30};
        if (A05[3].charAt(6) != 'C') goto L5;
        A05[6] = "Dcf";
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A05 = new String[]{"89ZAS4gKAvfsCOhGFLRndaPlzH5Jylu0", "WDj0w8iYShPhw5JkNLQVjMzFidij1YMB", "SZD8V9ebG6DMCxkEToUDQHseHkwYH45y", "flB69VC8Ebs69L5nDVZVAs6kLxLMfW9p", "Dc9Giep11FBAOEJK", "fiVRhSZcsaoyqUlEeIiHO4czNXpaN55t", "HHz5E2PDkz6p7na9zQig", "GASwop9kiLfFsL9tAHZWlbr16muWtU3x"};
        A01();
        A06 = new XB();
        A07 = IF.A08(A00(0, 3, LocationRequest.PRIORITY_NO_POWER));
    }

    public XA() {
        this(0);
    }

    public XA(long r3) {
        this.A01 = r3;
        this.A02 = new X9();
        this.A03 = new C3361Hz(2786);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3218Bs
    public final void A8o(InterfaceC3220Bu r5) {
        this.A02.A4p(r5, new DC(0, 1));
        r5.A5Y();
        r5.AFi(new C3750Xj(-9223372036854775807L));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3218Bs
    public final int AEH(InterfaceC3219Bt r6, C3223Bz r7) throws IOException, InterruptedException {
        int r1 = r6.read(this.A03.A00, 0, 2786);
        if (r1 != (-1)) goto L5;
        return -1;
    L5:
        this.A03.A0Y(0);
        this.A03.A0X(r1);
        if (this.A00 == true) goto L8;
        this.A02.ADt(this.A01, true);
        this.A00 = true;
    L8:
        this.A02.A4R(this.A03);
        return 0;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3218Bs
    public final void AFh(long r2, long r4) {
        this.A00 = false;
        this.A02.AFg();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3218Bs
    public final boolean AGR(InterfaceC3219Bt r8) throws IOException, InterruptedException {
        C3361Hz r3 = new C3361Hz(10);
        int startPosition = 0;
    L3:
        r8.ADv(r3.A00, 0, 10);
        r3.A0Y(0);
        if (r3.A0G() != A07) goto L5;
        r3.A0Z(3);
        int r1 = r3.A0D();
        startPosition = startPosition + (r1 + 10);
        r8.A3W(r1);
        goto L3
    L5:
        r8.AFM();
        r8.A3W(startPosition);
        int syncBytes = startPosition;
        int r4 = 0;
    L6:
        r8.ADv(r3.A00, 0, 5);
        r3.A0Y(0);
        int headerPosition = r3.A0I();
        if (headerPosition != 2935) goto L8;
        r4 = r4 + 1;
        if (r4 >= 4) goto L14;
        int headerPosition2 = AQ.A05(r3.A00);
        if (headerPosition2 == (-1)) goto L18;
        r8.A3W(headerPosition2 - 5);
        goto L6
    L18:
        return false;
    L14:
        return true;
    L8:
        r4 = 0;
        r8.AFM();
        syncBytes = syncBytes + 1;
        int headerPosition3 = syncBytes - startPosition;
        if (headerPosition3 >= 8192) goto L10;
        r8.A3W(syncBytes);
        goto L6
    L10:
        return false;
    }
}
