package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3298Fl extends AbstractC3916bc<EnumC29340e> {
    public static byte[] A00;
    public static String[] A01;

    public static String A00(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A00, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        String[] r2 = A01;
        if (r2[1].length() != r2[3].length()) goto L6;
        A01[5] = "VLAsB6FpgF6HHUeMgZV0uCFNDiYuOANh";
        if (r7 >= r8) goto L11;
        r3[r7] = (byte) ((r3[r7] - r6) - 46);
        r7 = r7 + 1;
        goto L3
    L11:
        return new String(r3);
    L6:
        throw new RuntimeException();
    }

    public static void A01() {
        A00 = new byte[]{19, 26, 17, 17};
    }

    static {
        A01 = new String[]{"nfOmdPRKy6dJXhDeozy3bec4eprLIoSQ", "SpNSu", "KnwtHm0RppTzgOMyhwsp1PpmZykcOlps", "rm2Q4", "VxhbZsLUCIIY3eK9iwu", "VDpaDUxovSHskE3K7Rzj9CiAPD6OjiUH", "VHZOT7bXdVoDaPP", "SrW2lLCi4fFkH4TY8LZz6iOiSZQwKo1F"};
        A01();
    }

    public C3298Fl(String r1) {
        super(r1);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3916bc
    public final /* bridge */ /* synthetic */ C0Y A04(EnumC29340e r2) {
        return A05(r2);
    }

    public final C0Y A05(EnumC29340e r5) {
        if (r5 == null) goto L4;
        String r0 = r5.A02();
    L7:
        return new C0Y(this, r0);
    L4:
        if (A01[0].charAt(24) == 'c') goto L10;
        A01[2] = "FtIMifYPiEAUkOQozBm9Vw11LGuuRK56";
        r0 = A00(0, 4, 119);
        goto L7
    L10:
        throw new RuntimeException();
    }
}
