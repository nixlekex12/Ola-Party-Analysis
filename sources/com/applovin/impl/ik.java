package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
abstract class ik {
    private static final int[] a = null;

    static {
        a = new int[]{1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};
    }

    private static boolean a(int r5, boolean r6) {
        if ((r5 >>> 8) != 3368816) goto L6;
        return true;
    L6:
        if (r5 != 1751476579) goto L9;
        if (r6 == false) goto L9;
        return true;
    L9:
        int[] r7 = a;
        int r0 = r7.length;
        int r3 = 0;
    L10:
        if (r3 >= r0) goto L15;
        if (r7[r3] == r5) goto L13;
        r3 = r3 + 1;
        goto L10
    L13:
        return true;
    L15:
        return false;
    }

    public static boolean a(j8 r2) {
        return a(r2, true, false);
    }

    public static boolean a(j8 r1, boolean r2) {
        return a(r1, false, r2);
    }

    private static boolean a(j8 r22, boolean r23, boolean r24) {
        long r1 = r22.a();
        long r3 = 4096;
        long r5 = -1;
        if (r1 != (-1)) goto L5;
    L8:
        int r4 = (int) r3;
        yg r6 = new yg(64);
        boolean r8 = false;
        int r9 = 0;
        boolean r10 = false;
    L10:
        if (r9 >= r4) goto L65;
        r6.d(8);
        if (r22.b(r6.c(), r8 ? 1 : 0, 8, true) == false) goto L65;
        long r13 = r6.y();
        int r15 = r6.j();
        int r11 = 16;
        if (r13 != 1) goto L18;
        r22.c(r6.c(), 8, 8);
        r6.e(16);
        r13 = r6.s();
    L23:
        long r7 = r11;
        if (r13 < r7) goto L25;
        r9 = r9 + r11;
        if (r15 == 1836019574) goto L28;
        if (r15 == 1836019558) goto L64;
        if (r15 == 1836475768) goto L64;
        long r18 = r1;
        if (((((long) r9) + r13) - r7) >= r4) goto L65;
        int r2 = (int) (r13 - r7);
        r9 = r9 + r2;
        if (r15 != 1718909296) goto L61;
        if (r2 < 8) goto L46;
        r6.d(r2);
        r22.c(r6.c(), 0, r2);
        int r12 = r2 / 4;
        int r14 = 0;
    L48:
        if (r14 >= r12) goto L58;
        if (r14 != 1) goto L53;
        r6.g(4);
    L55:
        r14 = r14 + 1;
        goto L48
    L53:
        if (a(r6.j(), r24) == false) goto L55;
        r10 = true;
    L58:
        if (r10 == false) goto L59;
    L63:
        r1 = r18;
        r5 = -1;
        r8 = false;
        goto L10
    L59:
        return false;
    L46:
        return false;
    L61:
        if (r2 == 0) goto L63;
        r22.c(r2);
    L64:
        boolean r0 = true;
    L66:
        if (r10 == true) goto L68;
    L70:
        return false;
    L68:
        if (r23 != r0) goto L70;
        return true;
    L28:
        r4 = r4 + ((int) r13);
        if (r1 != (-1)) goto L31;
    L33:
        r5 = -1;
        goto L10
    L31:
        if (r4 <= r1) goto L33;
        r4 = (int) r1;
        goto L33
    L25:
        return r8;
    L18:
        if (r13 != 0) goto L22;
        long r16 = r22.a();
        if (r16 == r5) goto L22;
        r13 = (r16 - r22.d()) + ((long) 8);
    L22:
        r11 = 8;
    L65:
        r0 = false;
        goto L66
    L5:
        if (r1 > 4096) goto L8;
        r3 = r1;
        goto L8
    }
}
