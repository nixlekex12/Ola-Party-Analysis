package com.facebook.ads.redexgen.X;

import android.app.Activity;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class M7 {
    public static byte[] A00;
    public static String[] A01;

    public static String A00(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A00, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        if (A01[4].length() == 15) goto L11;
        String[] r2 = A01;
        r2[6] = "rGVas5AoEaq3cBsrCvDeMYMBThCVzhB5";
        r2[5] = "o0fRmV5yhDY9KCH9v50URkZ7Eg4hKean";
        if (r7 >= r8) goto L9;
        r3[r7] = (byte) ((r3[r7] - r6) - 117);
        r7 = r7 + 1;
        goto L3
    L9:
        return new String(r3);
    L11:
        throw new RuntimeException();
    }

    public static void A01() {
        A00 = new byte[]{43, 41, 50, 41, 54, 45, 39};
    }

    static {
        A01 = new String[]{"hdV441LwjlNtZv1709qxF0pnny4fVUPp", "ei12BejVo1CHpgyzoQPUfc", "Ngx5CnSLKehr5gInaBo3fbR58cj0cWuD", "KjX1pG4Uk1LfU8Dcrr9VX", "a0G5nH", "Lj0Juqqdj67gjngfjpTqdTQ77lTPdRGa", "RNVdSSMaTLUgDkR28FbRvDpDNW12NXcx", "b5BIPohyMmnUdzrQJ3rYHZFdjlu3USou"};
        A01();
    }

    public static void A02(Activity r3, int r4, C3780Yn r5) {
        r3.setRequestedOrientation(r4);     // Catch: IllegalStateException -> L3
        return;
    L3:
        e = move-exception;
        AnonymousClass89 r6 = r5.A07();
        int r7 = C8A.A0H;
        C8B r8 = new C8B(e);
        r6.AA2(A00(0, 7, 79), r7, r8);
    }
}
