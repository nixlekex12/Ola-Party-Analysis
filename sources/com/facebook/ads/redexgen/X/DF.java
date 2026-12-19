package com.facebook.ads.redexgen.X;

import android.util.Log;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class DF {
    public static byte[] A00;

    static {
        A02();
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static C3726Wl A00(InterfaceC3219Bt r19) throws IOException, InterruptedException {
        AbstractC3336Ha.A01(r19);
        C3361Hz r7 = new C3361Hz(16);
        if (DE.A00(r19, r7).A00 == IF.A08(A01(111, 4, 112))) goto L5;
        return null;
    L5:
        int r8 = 0;
        r19.ADv(r7.A00, 0, 4);
        r7.A0Y(0);
        int r4 = r7.A08();
        int r3 = IF.A08(A01(195, 4, 13));
        String r5 = A01(199, 15, 13);
        if (r4 == r3) goto L9;
        Log.e(r5, A01(115, 25, 27) + r4);
        return null;
    L9:
        DE r1 = DE.A00(r19, r7);
    L11:
        if (r1.A00 == IF.A08(A01(218, 4, 32))) goto L14;
        r19.A3W((int) r1.A01);
        r1 = DE.A00(r19, r7);
        goto L11
    L14:
        if (r1.A01 < 16) goto L21;
        boolean r0 = true;
    L16:
        AbstractC3336Ha.A04(r0);
        r19.ADv(r7.A00, 0, 16);
        r7.A0Y(0);
        int r6 = r7.A0C();
        int r14 = r7.A0C();
        int r15 = r7.A0B();
        int r16 = r7.A0B();
        int r9 = r7.A0C();
        int r10 = r7.A0C();
        int r11 = (r14 * r10) / 8;
        if (r9 != r11) goto L32;
        switch(r6) {
            case 1: goto L25;
            case 3: goto L23;
            case 65534: goto L25;
            default: goto L19;
        };
    L19:
        Log.e(r5, A01(166, 29, 30) + r6);
        return null;
    L25:
        r8 = IF.A02(r10);
    L26:
        if (r8 != 0) goto L29;
        Log.e(r5, A01(140, 26, 101) + r10 + A01(0, 10, 35) + r6);
        return null;
    L29:
        r19.A3W(((int) r1.A01) - 16);
        return new C3726Wl(r14, r15, r16, r9, r10, r8);
    L23:
        if (r10 != 32) goto L26;
        r8 = 4;
        goto L26
    L32:
        throw new C31699v(A01(57, 26, 48) + r11 + A01(10, 7, 62) + r9);
    L21:
        r0 = false;
        goto L16
    }

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 36);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A00 = new byte[]{39, 97, 104, 117, 39, 115, 126, 119, 98, 39, 33, 58, 125, 117, 110, 32, 58, 123, 80, 77, 86, 83, 24, 81, 75, 24, 76, 87, 87, 24, 84, 89, 74, 95, 93, 24, 16, 70, 10, 127, 122, 19, 17, 24, 76, 87, 24, 75, 83, 81, 72, 3, 24, 81, 92, 2, 24, 81, 108, 100, 113, 119, 96, 113, 112, 52, 118, 120, 123, 119, 127, 52, 117, 120, 125, 115, 122, 121, 113, 122, 96, 46, 52, 103, 73, 64, 65, 92, 71, 64, 73, 14, 91, 64, 69, 64, 65, 89, 64, 14, 121, 111, 120, 14, 77, 70, 91, 64, 69, 20, 14, 6, 29, 18, 18, 106, 81, 76, 74, 79, 79, 80, 77, 75, 90, 91, 31, 109, 118, 121, 121, 31, 89, 80, 77, 82, 94, 75, 5, 31, 20, 47, 50, 52, 49, 49, 46, 51, 53, 36, 37, 97, 22, 0, 23, 97, 35, 40, 53, 97, 37, 36, 49, 53, 41, 97, 111, 84, 73, 79, 74, 74, 85, 72, 78, 95, 94, 26, 109, 123, 108, 26, 92, 85, 72, 87, 91, 78, 26, 78, 67, 74, 95, 0, 26, 126, 104, 127, 108, 126, 72, 95, 97, 76, 72, 77, 76, 91, 123, 76, 72, 77, 76, 91, 10, 15, 26, 15, 98, 105, 112, 36};
    }

    public static void A03(InterfaceC3219Bt r9, C3726Wl r10) throws IOException, InterruptedException {
        AbstractC3336Ha.A01(r9);
        AbstractC3336Ha.A01(r10);
        r9.AFM();
        C3361Hz r6 = new C3361Hz(8);
        DE r5 = DE.A00(r9, r6);
    L4:
        if (r5.A00 == IF.A08(A01(214, 4, 74))) goto L13;
        Log.w(A01(199, 15, 13), A01(83, 28, 10) + r5.A00);
        long r3 = r5.A01 + 8;
        if (r5.A00 != IF.A08(A01(111, 4, 112))) goto L9;
        r3 = 12;
    L9:
        if (r3 > 2147483647L) goto L12;
        r9.AGP((int) r3);
        r5 = DE.A00(r9, r6);
        goto L4
    L12:
        throw new C31699v(A01(17, 40, 28) + r5.A00);
    L13:
        r9.AGP(8);
        r10.A06(r9.A7i(), r5.A01);
    }
}
