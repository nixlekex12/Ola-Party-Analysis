package com.applovin.impl;

import com.inmobi.commons.core.configs.AdConfig;

/* JADX INFO: loaded from: classes.dex */
public abstract class u8 {

    public static final class a {
        public long a;

        public a() {
        }
    }

    public static long a(j8 r5, y8 r6) {
        r5.b();
        boolean r0 = true;
        r5.c(1);
        byte[] r1 = new byte[1];
        r5.c(r1, 0, 1);
        if ((r1[0] & 1) == 1) goto L6;
        r0 = false;
    L6:
        r5.c(2);
        if (r0 == false) goto L9;
        int r2 = 7;
    L10:
        yg r3 = new yg(r2);
        r3.e(l8.a(r5, r3.c(), 0, r2));
        r5.b();
        a r7 = new a();
        if (a(r3, r6, r0, r7) == false) goto L15;
        return r7.a;
    L15:
        throw ah.a(null, null);
    L9:
        r2 = 6;
        goto L10
    }

    private static boolean a(int r1, y8 r2) {
        if (r1 != 0) goto L6;
        return true;
    L6:
        if (r1 == r2.i) goto L10;
        return false;
    L10:
        return true;
    }

    public static boolean a(j8 r7, y8 r8, int r9, a r10) {
        long r0 = r7.d();
        byte[] r3 = new byte[2];
        r7.c(r3, 0, 2);
        if ((((r3[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (r3[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) == r9) goto L6;
        r7.b();
        r7.c((int) (r0 - r7.f()));
        return false;
    L6:
        yg r5 = new yg(16);
        System.arraycopy(r3, 0, r5.c(), 0, 2);
        r5.e(l8.a(r7, r5.c(), 2, 14));
        r7.b();
        r7.c((int) (r0 - r7.f()));
        return a(r5, r8, r9, r10);
    }

    private static boolean a(yg r4, int r5) {
        int r0 = r4.w();
        int r1 = r4.d();
        if (r0 == yp.b(r4.c(), r5, r1 - 1, 0)) goto L7;
        return false;
    L7:
        return true;
    }

    private static boolean a(yg r0, y8 r1, int r2) {
        int r3 = b(r0, r2);
        if (r3 != (-1)) goto L5;
    L7:
        return false;
    L5:
        if (r3 > r1.b) goto L7;
        return true;
    }

    public static boolean a(yg r17, y8 r18, int r19, a r20) {
        int r2 = r17.d();
        long r3 = r17.y();
        long r5 = r3 >>> 16;
        if (r5 == r19) goto L6;
        return false;
    L6:
        if ((r5 & 1) != 1) goto L8;
        boolean r6 = true;
    L9:
        int r7 = (int) ((r3 >> 12) & 15);
        int r12 = (int) ((r3 >> 8) & 15);
        int r11 = (int) (15 & (r3 >> 4));
        int r14 = (int) ((r3 >> 1) & 7);
        if ((r3 & 1) != 1) goto L12;
        boolean r4 = true;
    L14:
        if (b(r11, r18) == true) goto L16;
        return false;
    L16:
        if (a(r14, r18) == false) goto L29;
        if (r4 == false) goto L19;
        return false;
    L19:
        if (a(r17, r18, r6, r20) == true) goto L21;
        return false;
    L21:
        if (a(r17, r18, r7) == true) goto L23;
        return false;
    L23:
        if (b(r17, r18, r12) == true) goto L25;
        return false;
    L25:
        if (a(r17, r2) == false) goto L34;
        return true;
    L34:
        return false;
    L29:
        return false;
    L12:
        r4 = false;
        goto L14
    L8:
        r6 = false;
        goto L9
    }

    private static boolean a(yg r2, y8 r3, boolean r4, a r5) {
        long r0 = r2.D();     // Catch: NumberFormatException -> L8
        if (r4 == true) goto L6;
        r0 = r0 * ((long) r3.b);
    L6:
        r5.a = r0;
        return true;
    L8:
        return false;
    }

    public static int b(yg r0, int r1) {
        switch(r1) {
            case 1: goto L13;
            case 2: goto L12;
            case 3: goto L12;
            case 4: goto L12;
            case 5: goto L12;
            case 6: goto L10;
            case 7: goto L8;
            case 8: goto L6;
            case 9: goto L6;
            case 10: goto L6;
            case 11: goto L6;
            case 12: goto L6;
            case 13: goto L6;
            case 14: goto L6;
            case 15: goto L6;
            default: goto L3;
        };
    L3:
        return -1;
    L13:
        return 192;
    L6:
        return 256 << (r1 - 8);
    L8:
        return r0.C() + 1;
    L10:
        return r0.w() + 1;
    L12:
        return 576 << (r1 - 2);
    }

    private static boolean b(int r3, y8 r4) {
        if (r3 > 7) goto L9;
        if (r3 != (r4.g - 1)) goto L14;
        return true;
    L14:
        return false;
    L9:
        if (r3 <= 10) goto L11;
        return false;
    L11:
        if (r4.g != 2) goto L16;
        return true;
    L16:
        return false;
    }

    private static boolean b(yg r4, y8 r5, int r6) {
        int r0 = r5.e;
        if (r6 != 0) goto L6;
        return true;
    L6:
        if (r6 > 11) goto L13;
        if (r6 == r5.f) goto L29;
        return false;
    L29:
        return true;
    L13:
        if (r6 != 12) goto L20;
        if ((r4.w() * 1000) == r0) goto L30;
        return false;
    L30:
        return true;
    L20:
        if (r6 > 14) goto L28;
        int r7 = r4.C();
        if (r6 != 14) goto L24;
        r7 = r7 * 10;
    L24:
        if (r7 == r0) goto L31;
        return false;
    L31:
        return true;
    L28:
        return false;
    }
}
