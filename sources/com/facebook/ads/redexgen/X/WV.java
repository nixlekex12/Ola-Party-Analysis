package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.io.IOException;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class WV implements FB {
    public static String[] A03;
    public boolean A00;
    public final FB A01;
    public final /* synthetic */ CI A02;

    static {
        A03 = new String[]{"2iJQWlRsUDoPLtxxhE0wL9Cx9C7nOBrU", "oJgjoNY6hjjHJmelHDlI5xZuIY2b67h", "lPiJTezOZt4yDoox6bX3l7R6F2XzCVNN", "wrWzKGBonHGMzL1uPVOM3eUURFaMzKwB", "aBcbXNoo2m3wtFqQFSiOk3RFoevM7GVG", "GcCP7ZOQcwM7LeXwSBQclRy3S6aYmmD", "JUPsbTU3PQNYOt9vjPoPUzbQPtEFF22Q", "21kt6KXNgOdDUktVBInrV9GyhB6eLfYq"};
    }

    public WV(CI r1, FB r2) {
        this.A02 = r1;
        this.A01 = r2;
    }

    public final void A00() {
        this.A00 = false;
    }

    @Override // com.facebook.ads.redexgen.X.FB
    public final boolean A9C() {
        if (this.A02.A03() == false) goto L5;
    L8:
        return false;
    L5:
        if (this.A01.A9C() == false) goto L8;
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.FB
    public final void AAM() throws IOException {
        this.A01.AAM();
    }

    @Override // com.facebook.ads.redexgen.X.FB
    public final int AEK(C31639p r13, C3758Xr r14, boolean r15) {
        if (this.A02.A03() == false) goto L6;
        return -3;
    L6:
        if (this.A00 == false) goto L9;
        r14.A02(4);
        return -4;
    L9:
        int r7 = this.A01.AEK(r13, r14, r15);
        if (r7 != (-5)) goto L25;
        Format r8 = r13.A00;
        int result = r8.A06;
        if (result != 0) goto L15;
        int result2 = r8.A07;
        if (result2 != 0) goto L15;
    L21:
        return -5;
    L15:
        int r4 = 0;
        if (this.A02.A01 == 0) goto L23;
        int encoderPadding = 0;
    L19:
        if (this.A02.A00 == Long.MIN_VALUE) goto L22;
    L20:
        r13.A00 = r8.A0G(encoderPadding, r4);
        goto L21
    L22:
        r4 = r8.A07;
        goto L20
    L23:
        encoderPadding = r8.A06;
        goto L19
    L25:
        if (this.A02.A00 == Long.MIN_VALUE) goto L34;
        if (r7 == (-4)) goto L28;
    L29:
        if (r7 != (-3)) goto L34;
        if (this.A02.A6D() != Long.MIN_VALUE) goto L34;
    L32:
        r14.A07();
        r14.A02(4);
        this.A00 = true;
        return -4;
    L28:
        if (r14.A00 >= this.A02.A00) goto L32;
    L34:
        return r7;
    }

    @Override // com.facebook.ads.redexgen.X.FB
    public final int AGO(long r5) {
        if (this.A02.A03() == false) goto L11;
        if (A03[7].charAt(6) == 'T') goto L9;
        A03[0] = "I7Vle9theSHJs2vfg5SYnPGKFT8j8RVM";
        return -3;
    L9:
        throw new RuntimeException();
    L11:
        return this.A01.AGO(r5);
    }
}
