package com.facebook.ads.redexgen.X;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3745Xe implements InterfaceC3218Bs {
    public static byte[] A0F;
    public static String[] A0G;
    public static final InterfaceC3221Bv A0H = null;
    public static final int A0I = 0;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public long A04;
    public long A05;
    public InterfaceC3220Bu A06;
    public C3747Xg A07;
    public C3742Xb A08;
    public boolean A09;
    public final C3744Xd A0A;
    public final C3361Hz A0B;
    public final C3361Hz A0C;
    public final C3361Hz A0D;
    public final C3361Hz A0E;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0F, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 84);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A03() {
        A0F = new byte[]{-41, -35, -25};
    }

    static {
        A0G = new String[]{"QnLOeuXESrCaGCWmeMmr3ccgSJivirlh", "YhzsmTzzzxhtyY2gbPt9z7nrByNpJ8AG", "zwujZ5tU8kb2uxp5tp3MFQMZqwl6Xl8T", "kc6RUJmY0MGel4Ws9MlGHroinjQjp2AB", "ZiGWNZua4Zts1sNsjYBSU4OXsNo5k01z", "vZczIWNBPrLvTkXGahgR3lrPVHA61MAE", "WEnNwLMqAaXyN6vSaeVfRhJYgSEHaora", "u0NJWOpvT5UyzhfOPQB88kiisy6mVL7a"};
        A03();
        A0H = new C3746Xf();
        A0I = IF.A08(A01(0, 3, 61));
    }

    public C3745Xe() {
        this.A0C = new C3361Hz(4);
        this.A0B = new C3361Hz(9);
        this.A0E = new C3361Hz(11);
        this.A0D = new C3361Hz();
        this.A0A = new C3744Xd();
        this.A01 = 1;
        this.A04 = -9223372036854775807L;
    }

    private C3361Hz A00(InterfaceC3219Bt r5) throws IOException, InterruptedException {
        if (this.A02 <= this.A0D.A05()) goto L7;
        C3361Hz r2 = this.A0D;
        r2.A0b(new byte[Math.max(r2.A05() * 2, this.A02)], 0);
    L5:
        this.A0D.A0X(this.A02);
        r5.readFully(this.A0D.A00, 0, this.A02);
        return this.A0D;
    L7:
        this.A0D.A0Y(0);
        goto L5
    }

    private void A02() {
        if (this.A09 == true) goto L6;
        this.A06.AFi(new C3750Xj(-9223372036854775807L));
        this.A09 = true;
    L6:
        if (this.A04 == (-9223372036854775807L)) goto L8;
        return;
    L8:
        if (this.A0A.A0D() != (-9223372036854775807L)) goto L13;
        long r2 = this.A05;
        String[] r4 = A0G;
        String r1 = r4[5];
        String r5 = r4[0];
        if (r1.charAt(20) != r5.charAt(20)) goto L12;
        String[] r6 = A0G;
        r6[7] = "L5UStG7DYoKpX710PXz3zQwSbfDogpGa";
        r6[6] = "NY6hXsIFzv8ItyXdU8z07IBZswL3MGXa";
        long r0 = -r2;
    L15:
        this.A04 = r0;
        return;
    L12:
        throw new RuntimeException();
    L13:
        r0 = 0;
        goto L15
    }

    private void A04(InterfaceC3219Bt r2) throws IOException, InterruptedException {
        r2.AGP(this.A00);
        this.A00 = 0;
        this.A01 = 3;
    }

    private boolean A05(InterfaceC3219Bt r8) throws IOException, InterruptedException {
        boolean r6 = false;
        if (r8.AEM(this.A0B.A00, 0, 9, true) == true) goto L5;
        return false;
    L5:
        this.A0B.A0Y(0);
        this.A0B.A0Z(4);
        int r2 = this.A0B.A0E();
        int flags = r2 & 4;
        if (flags == 0) goto L22;
        boolean hasVideo = true;
    L8:
        int flags2 = r2 & 1;
        if (flags2 == 0) goto L11;
        r6 = true;
    L11:
        if (hasVideo == false) goto L16;
        if (this.A07 != null) goto L16;
        this.A07 = new C3747Xg(this.A06.AGi(8, 1));
    L16:
        if (r6 == true) goto L18;
    L20:
        this.A06.A5Y();
        int flags3 = this.A0B.A08();
        this.A00 = (flags3 - 9) + 4;
        this.A01 = 2;
        return true;
    L18:
        if (this.A08 != null) goto L20;
        this.A08 = new C3742Xb(this.A06.AGi(9, 2));
        goto L20
    L22:
        hasVideo = false;
        goto L8
    }

    private boolean A06(InterfaceC3219Bt r9) throws IOException, InterruptedException {
        boolean r7 = true;
        int r1 = this.A03;
        if (r1 != 8) goto L12;
        if (this.A07 == null) goto L12;
        A02();
        C3747Xg r5 = this.A07;
        C3361Hz r6 = A00(r9);
        long r2 = this.A04;
        String[] r4 = A0G;
        String r3 = r4[2];
        String r8 = r4[1];
        if (r3.charAt(9) == r8.charAt(9)) goto L25;
        A0G[4] = "14LyfFoDFqyov0bzU05kIxDiosYU9C09";
        r5.A00(r6, r2 + this.A05);
    L9:
        this.A00 = 4;
        this.A01 = 2;
        return r7;
    L25:
        throw new RuntimeException();
    L12:
        if (r1 != 9) goto L17;
        if (this.A08 == null) goto L17;
        A02();
        this.A08.A00(A00(r9), this.A04 + this.A05);
    L17:
        if (r1 != 18) goto L23;
        boolean wasConsumed = this.A09;
        if (wasConsumed == true) goto L23;
        this.A0A.A00(A00(r9), this.A05);
        long r10 = this.A0A.A0D();
        if (r10 == (-9223372036854775807L)) goto L9;
        this.A06.AFi(new C3750Xj(r10));
        this.A09 = true;
    L23:
        r9.AGP(this.A02);
        r7 = false;
        goto L9
    }

    private boolean A07(InterfaceC3219Bt r6) throws IOException, InterruptedException {
        if (r6.AEM(this.A0E.A00, 0, 11, true) == true) goto L5;
        return false;
    L5:
        this.A0E.A0Y(0);
        this.A03 = this.A0E.A0E();
        this.A02 = this.A0E.A0G();
        this.A05 = this.A0E.A0G();
        this.A05 = (((long) (this.A0E.A0E() << 24)) | this.A05) * 1000;
        this.A0E.A0Z(3);
        this.A01 = 4;
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3218Bs
    public final void A8o(InterfaceC3220Bu r1) {
        this.A06 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3218Bs
    public final int AEH(InterfaceC3219Bt r3, C3223Bz r4) throws IOException, InterruptedException {
    L3:
        switch(this.A01) {
            case 1: goto L15;
            case 2: goto L13;
            case 3: goto L11;
            case 4: goto L7;
            default: goto L5;
        };
    L5:
        throw new IllegalStateException();
    L11:
        if (A07(r3) == true) goto L3;
        return -1;
    L13:
        A04(r3);
        goto L3
    L15:
        if (A05(r3) == true) goto L3;
        return -1;
    L7:
        if (A06(r3) == false) goto L3;
        return 0;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3218Bs
    public final void AFh(long r3, long r5) {
        this.A01 = 1;
        this.A04 = -9223372036854775807L;
        this.A00 = 0;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3218Bs
    public final boolean AGR(InterfaceC3219Bt r4) throws IOException, InterruptedException {
        r4.ADv(this.A0C.A00, 0, 3);
        this.A0C.A0Y(0);
        if (this.A0C.A0G() == A0I) goto L5;
        return false;
    L5:
        r4.ADv(this.A0C.A00, 0, 2);
        this.A0C.A0Y(0);
        if ((this.A0C.A0I() & 250) == 0) goto L8;
        return false;
    L8:
        r4.ADv(this.A0C.A00, 0, 4);
        this.A0C.A0Y(0);
        int dataOffset = this.A0C.A08();
        r4.AFM();
        r4.A3W(dataOffset);
        r4.ADv(this.A0C.A00, 0, 4);
        this.A0C.A0Y(0);
        int dataOffset2 = this.A0C.A08();
        if (dataOffset2 != 0) goto L12;
        return true;
    L12:
        return false;
    }
}
