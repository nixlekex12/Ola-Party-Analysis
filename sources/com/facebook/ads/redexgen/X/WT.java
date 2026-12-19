package com.facebook.ads.redexgen.X;

import android.net.Uri;
import java.io.IOException;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class WT implements H8 {
    public static String[] A0C;
    public long A00;
    public long A01;
    public long A02;
    public C3335Gy A03;
    public boolean A04;
    public final Uri A05;
    public final C3223Bz A06;
    public final C3272Ek A07;
    public final InterfaceC3331Gu A08;
    public final C3342Hg A09;
    public volatile boolean A0A;
    public final /* synthetic */ CD A0B;

    static {
        A0C = new String[]{"G7jWD6ulf4YNSZyKFTHtDKYEexnehBFD", "eAcypqsPfTTSG9tYkNPVa4Ur1OSgM6nM", "x", "tNQG44GENbPBCr6MlCIr3t4n4NF0MmxZ", "OwErIGDXAeY1H11Nt9UmuNZTMubue4sT", "f", "eBkibdjxFKT4WmP6H51EPZ9055c0bCkp", "0Ce9TygyYiJS1KV85oyrWWiGz76nCu"};
    }

    public WT(CD r3, Uri r4, InterfaceC3331Gu r5, C3272Ek r6, C3342Hg r7) {
        this.A0B = r3;
        this.A05 = (Uri) AbstractC3336Ha.A01(r4);
        this.A08 = (InterfaceC3331Gu) AbstractC3336Ha.A01(r5);
        this.A07 = (C3272Ek) AbstractC3336Ha.A01(r6);
        this.A09 = r7;
        this.A06 = new C3223Bz();
        this.A04 = true;
        this.A01 = -1;
    }

    public static /* synthetic */ long A00(WT r1) {
        return r1.A02;
    }

    public static /* synthetic */ long A01(WT r1) {
        return r1.A00;
    }

    public static /* synthetic */ long A02(WT r1) {
        return r1.A01;
    }

    public static /* synthetic */ C3335Gy A03(WT r0) {
        return r0.A03;
    }

    public final void A04(long r2, long r4) {
        this.A06.A00 = r2;
        this.A02 = r4;
        this.A04 = true;
    }

    @Override // com.facebook.ads.redexgen.X.H8
    public final void A4A() {
        this.A0A = true;
    }

    @Override // com.facebook.ads.redexgen.X.H8
    public final void A9P() throws IOException, InterruptedException {
        int result = 0;
    L3:
        if (result != 0) goto L36;
        if (this.A0A == true) goto L51;
        InterfaceC3219Bt r3 = null;
        long r10 = this.A06.A00;     // Catch: Throwable -> L25
        C3335Gy r8 = new C3335Gy(this.A05, r10, -1, CD.A08(this.A0B));     // Catch: Throwable -> L25
        this.A03 = r8;     // Catch: Throwable -> L25
        long r1 = this.A08.ADl(r8);     // Catch: Throwable -> L25
        this.A01 = r1;     // Catch: Throwable -> L25
        if (r1 == (-1)) goto L10;
        this.A01 = r1 + r10;     // Catch: Throwable -> L25
    L10:
        C3754Xn r9 = new C3754Xn(this.A08, r10, this.A01);     // Catch: Throwable -> L25
        InterfaceC3218Bs extractor = this.A07.A02(r9, this.A08.A8E());     // Catch: Throwable -> L25
        if (this.A04 == false) goto L13;
        extractor.AFh(r10, this.A02);     // Catch: Throwable -> L25
        this.A04 = false;     // Catch: Throwable -> L25
    L13:
        if (result != 0) goto L19;
        if (this.A0A == true) goto L19;
        this.A09.A00();     // Catch: Throwable -> L25
        result = extractor.AEH(r9, this.A06);     // Catch: Throwable -> L25
        if (r9.A7i() <= (CD.A03(this.A0B) + r10)) goto L13;
        r10 = r9.A7i();     // Catch: Throwable -> L25
        this.A09.A01();     // Catch: Throwable -> L25
        CD.A04(this.A0B).post(CD.A06(this.A0B));     // Catch: Throwable -> L25
    L19:
        if (result != 1) goto L22;
        result = 0;
    L21:
        IF.A0W(this.A08);
        goto L3
    L22:
        C3223Bz r5 = this.A06;
        if (A0C[7].length() == 32) goto L35;
        A0C[7] = "RP5F3MQdpmYGlMxTR22UmyqYUd";
        r5.A00 = r9.A7i();
        this.A00 = this.A06.A00 - this.A03.A01;
    L35:
        throw new RuntimeException();
    L25:
        th = move-exception;
        String[] r6 = A0C;
        String r2 = r6[3];
        String r7 = r6[0];
        if (r2.charAt(18) == r7.charAt(18)) goto L35;
        String[] r11 = A0C;
        r11[1] = "eRCRzQ7PqS4RXHh1qWIeZ2INrCYp7IVM";
        r11[6] = "eZFPNfTqDUJk6uZFjeWmQVerr07XVEhG";
        if (result == 1) goto L32;
        if (0 == 0) goto L32;
        C3223Bz r4 = this.A06;
        r4.A00 = r3.A7i();
        this.A00 = this.A06.A00 - this.A03.A01;
    L32:
        IF.A0W(this.A08);
        throw th;
    L51:
        return;
    }
}
