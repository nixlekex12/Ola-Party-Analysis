package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3 {
    public static String[] A04;
    public final int A00;
    public final int A01;
    public final int A02;
    public final byte[] A03;

    static {
        A04 = new String[]{"h73SRN04xx9GKM0Q116IBzLVfoAHdt6S", "61WNQ6jcFYZeo4haiLT", "EyZhmJMsuDDThnYHJcpUVdPGrs5jP", "TnJHvhzl2eIFPCvspzGh2UrXG1fvsdQe", "l4BIQ9QQurpAuznw483RtfLanfJA913P", "gUiFEUth", "CESv2iJEZOXF88qxXwTFJw16ZR0ZYHcV", "lPNbV4orIJCU5KxXMzdOHz5Kw4N4woU7"};
    }

    public C3(int r1, byte[] r2, int r3, int r4) {
        this.A01 = r1;
        this.A03 = r2;
        this.A02 = r3;
        this.A00 = r4;
    }

    public final boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 == null) goto L11;
        Class<?> r3 = getClass();
        if (A04[5].length() == 24) goto L23;
        A04[5] = "ISIjD6Kq";
        if (r3 != r7.getClass()) goto L11;
        C3 r8 = (C3) r7;
        if (this.A01 == r8.A01) goto L15;
    L21:
        return false;
    L15:
        if (this.A02 != r8.A02) goto L21;
        if (this.A00 != r8.A00) goto L21;
        if (Arrays.equals(this.A03, r8.A03) == false) goto L21;
        return true;
    L23:
        throw new RuntimeException();
    L11:
        return false;
    }

    public final int hashCode() {
        int result = this.A01;
        int r1 = result * 31;
        int result2 = Arrays.hashCode(this.A03);
        int result3 = (((r1 + result2) * 31) + this.A02) * 31;
        int result4 = this.A00;
        return result3 + result4;
    }
}
