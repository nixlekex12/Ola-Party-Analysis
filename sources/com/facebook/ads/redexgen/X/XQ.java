package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class XQ implements CL {
    public static String[] A05;
    public int A00;
    public int A01;
    public final int A02;
    public final int A03;
    public final C3361Hz A04;

    static {
        A05 = new String[]{"YO3Mv", "DxVAQWWu8j9i6k1h5ZfxybzoYJdsy2xl", "vXk7alCMSJGdJNe2n8WQkC5NRefPTIq", "ZV", "S8Uid7BWM3mGwyARzsRqwPOCPslD34Eg", "BP", "k4eI01zMPbHAOvERg49f6jW6RoPQTjCj", "LVriLWZDKqqvbv6paz1EHGa9qDGzRuUD"};
    }

    public XQ(XS r3) {
        C3361Hz r1 = r3.A00;
        this.A04 = r1;
        r1.A0Y(12);
        this.A02 = r1.A0H() & 255;
        this.A03 = r1.A0H();
    }

    @Override // com.facebook.ads.redexgen.X.CL
    public final int A7o() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.X.CL
    public final boolean A93() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.CL
    public final int AEN() {
        int r1 = this.A02;
        if (r1 != 8) goto L7;
        return this.A04.A0E();
    L7:
        if (r1 != 16) goto L14;
        C3361Hz r3 = this.A04;
        if (A05[4].charAt(8) == 'Z') goto L13;
        A05[2] = "dItPwdgOkLJrEcAMKiFMJfVFB7ycDui";
        return r3.A0I();
    L13:
        throw new RuntimeException();
    L14:
        int r2 = this.A01;
        this.A01 = r2 + 1;
        if ((r2 % 2) != 0) goto L19;
        int r0 = this.A04.A0E();
        this.A00 = r0;
        return (r0 & 240) >> 4;
    L19:
        return this.A00 & 15;
    }
}
