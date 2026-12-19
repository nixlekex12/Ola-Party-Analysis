package com.facebook.ads.redexgen.X;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class JN implements InterfaceC3589Ra {
    public static byte[] A01;
    public static String[] A02;
    public final boolean A00;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 63);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A01 = new byte[]{18, 74, 110, 66, 67, 89, 72, 67, 89, 23, 13, 19, 36, 34, 36, 40, 55, 36, 97, 52, 51, 45, 123, 97, 12, 43, 62, 43, 42, 44, 101, 127};
    }

    static {
        A02 = new String[]{"pV4qaXw6VxHe7sBZO1Jm7", "tYmmDZR", "QxtgKachTN194eYcwGU9LkTJFmNVHEQq", "xizWbh8OYfs2b3YS4RQSAfdZXrf", "ZGXkvbP8ihMVuHVBPcyrpbYPgwlZhzIP", "8ikrsMyeeixNpMm9GyoBY2XQC58AAuyp", "5oOpXt9UGuRFEd", "RP1a17xo5hy9tsnm95xYo1Dg0S3kboh6"};
        A01();
    }

    public JN(boolean r1) {
        this.A00 = r1;
    }

    private void A02(Map<String, List<String>> r9) {
        if (r9 == null) goto L10;
        Iterator<String> r7 = r9.keySet().iterator();
    L5:
        if (r7.hasNext() == false) goto L13;
        String r6 = r7.next();
        Iterator<String> r5 = r9.get(r6).iterator();
    L8:
        if (r5.hasNext() == false) goto L5;
        String header = r5.next();
        String r0 = r6 + A00(1, 1, 79) + header;
        goto L8
    L13:
        return;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3589Ra
    public final boolean A98() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3589Ra
    public final void A9y(HttpURLConnection r5, Object r6) throws IOException {
        String r0 = r5.getRequestMethod() + A00(0, 1, 13) + r5.getURL().toString();
        if ((r6 instanceof String) == false) goto L5;
        String r1 = A00(2, 9, 18) + ((String) r6);
    L5:
        Map<String, List<String>> r3 = r5.getRequestProperties();
        String[] r2 = A02;
        if (r2[4].length() == r2[1].length()) goto L10;
        String[] r4 = A02;
        r4[7] = "GaHF5freueg6l7URhKCrm47FqBCtqYBi";
        r4[5] = "OrzNjk0gyiryng1un1TYaQe8BXJyjneo";
        A02(r3);
        return;
    L10:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3589Ra
    public final void A9z(RJ r5) {
        if (r5 == null) goto L5;
        String r0 = A00(11, 13, 126) + r5.getUrl();
        String r1 = A00(24, 8, 96) + r5.A83();
        A02(r5.A79());
        return;
    }
}
