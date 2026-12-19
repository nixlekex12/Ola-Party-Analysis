package com.facebook.ads.redexgen.X;

import android.util.Log;
import java.util.Arrays;
import java.util.UUID;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Cb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC3225Cb {
    public static byte[] A00;
    public static String[] A01;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 50);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A03() {
        A00 = new byte[]{-28, 7, 7, -4, -43, 8, 3, 1, -23, 8, -3, 0, -85, -60, -55, -53, -58, -58, -59, -56, -54, -69, -70, 118, -58, -55, -55, -66, 118, -52, -69, -56, -55, -65, -59, -60, -112, 118};
    }

    static {
        A01 = new String[]{"vniJFRP", "oJtPNZwcQG6hLH64wW6tXvk3sbQ9WwGW", "zry57w6QfhfaFpFxdZgKHC1xYn", "fo4QeY", "i9CLNlynjhorIFu8zs9NEh7lWGRKe1E6", "M5SbcVIJ6zX6bTvbAFwxovtl6mtBjy6T", "O1VKgn8XNf4GQEXWcT9RCCs6YBao3Pp0", "jcDd8FEzgCzhSc3FOh8Nko0kxmmUpCTh"};
        A03();
    }

    public static C3224Ca A00(byte[] r9) {
        C3361Hz r7 = new C3361Hz(r9);
        if (r7.A07() >= 32) goto L5;
        return null;
    L5:
        r7.A0Y(0);
        if (r7.A08() == (r7.A04() + 4)) goto L9;
        return null;
    L9:
        if (r7.A08() == CJ.A0s) goto L11;
        return null;
    L11:
        int dataSize = CJ.A01(r7.A08());
        if (dataSize <= 1) goto L15;
        Log.w(A01(0, 12, 98), A01(12, 26, 36) + dataSize);
        return null;
    L15:
        UUID r3 = new UUID(r7.A0L(), r7.A0L());
        if (dataSize != 1) goto L20;
        int atomType = r7.A0H() * 16;
        if (A01[0].length() == 21) goto L26;
        String[] r2 = A01;
        r2[3] = "thpi9L";
        r2[2] = "TMAT5NZ1bWTkNSNpNaLonMSfAF";
        r7.A0Z(atomType);
        goto L20
    L26:
        throw new RuntimeException();
    L20:
        int atomSize = r7.A0H();
        if (atomSize == r7.A04()) goto L23;
        return null;
    L23:
        byte[] r1 = new byte[atomSize];
        r7.A0c(r1, 0, atomSize);
        return new C3224Ca(r3, dataSize, r1);
    }

    public static UUID A02(byte[] r0) {
        C3224Ca parsedAtom = A00(r0);
        if (parsedAtom != null) goto L7;
        return null;
    L7:
        return C3224Ca.A00(parsedAtom);
    }
}
