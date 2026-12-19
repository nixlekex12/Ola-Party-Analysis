package com.applovin.impl;

import java.util.ArrayList;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes.dex */
abstract class ai {
    private static int a(int r1) {
        int r0 = r1 >> 1;
        return (-(r1 & 1)) ^ r0;
    }

    public static zh a(byte[] r5, int r6) {
        yg r0 = new yg(r5);
    L8:
        ArrayList r1 = null;
    L9:
        if (r1 != null) goto L11;
        return null;
    L11:
        int r2 = r1.size();
        if (r2 == 1) goto L19;
        if (r2 == 2) goto L17;
        return null;
    L17:
        return new zh((zh.a) r1.get(0), (zh.a) r1.get(1), r6);
    L19:
        return new zh((zh.a) r1.get(0), r6);
    L4:
        if (a(r0) == false) goto L6;
        r1 = d(r0);     // Catch: ArrayIndexOutOfBoundsException -> L8
    L20:
        goto L9
    L6:
        r1 = c(r0);     // Catch: ArrayIndexOutOfBoundsException -> L8
        goto L20
    }

    private static boolean a(yg r2) {
        r2.g(4);
        int r0 = r2.j();
        r2.f(0);
        if (r0 != 1886547818) goto L6;
        return true;
    L6:
        return false;
    }

    private static zh.a b(yg r23) {
        int r0 = r23.j();
        if (r0 <= 10000) goto L5;
        return null;
    L5:
        float[] r2 = new float[r0];
        int r4 = 0;
    L6:
        if (r4 >= r0) goto L8;
        r2[r4] = r23.i();
        r4 = r4 + 1;
        goto L6
    L8:
        int r5 = r23.j();
        if (r5 <= 32000) goto L11;
        return null;
    L11:
        double r6 = 2.0d;
        double r7 = Math.log(2.0d);
        int r9 = (int) Math.ceil(Math.log(((double) r0) * 2.0d) / r7);
        xg r10 = new xg(r23.c());
        int r12 = 8;
        r10.c(r23.d() * 8);
        float[] r11 = new float[r5 * 5];
        int r13 = 5;
        int[] r14 = new int[5];
        int r15 = 0;
        int r16 = 0;
    L12:
        if (r15 >= r5) goto L22;
        int r3 = 0;
    L14:
        if (r3 >= r13) goto L21;
        int r17 = r14[r3] + a(r10.a(r9));
        if (r17 >= r0) goto L20;
        if (r17 < 0) goto L20;
        r11[r16] = r2[r17];
        r14[r3] = r17;
        r3 = r3 + 1;
        r16 = r16 + 1;
        r13 = 5;
    L20:
        return null;
    L21:
        r15 = r15 + 1;
        r13 = 5;
        goto L12
    L22:
        r10.c((r10.e() + 7) & (-8));
        int r1 = 32;
        int r8 = r10.a(32);
        zh.b[] r18 = new zh.b[r8];
        int r19 = 0;
    L23:
        if (r19 >= r8) goto L37;
        int r110 = r10.a(r12);
        int r111 = r10.a(r12);
        int r112 = r10.a(r1);
        if (r112 > 128000) goto L26;
        int r113 = (int) Math.ceil(Math.log(((double) r5) * r6) / r7);
        float[] r114 = new float[r112 * 3];
        float[] r20 = new float[r112 * 2];
        int r21 = 0;
        int r22 = 0;
    L28:
        if (r21 >= r112) goto L35;
        r22 = r22 + a(r10.a(r113));
        if (r22 < 0) goto L34;
        if (r22 >= r5) goto L34;
        int r115 = r21 * 3;
        int r24 = r22 * 5;
        r114[r115] = r11[r24];
        r114[r115 + 1] = r11[r24 + 1];
        r114[r115 + 2] = r11[r24 + 2];
        int r116 = r21 * 2;
        r20[r116] = r11[r24 + 3];
        r20[r116 + 1] = r11[r24 + 4];
        r21 = r21 + 1;
    L34:
        return null;
    L35:
        r18[r19] = new zh.b(r110, r114, r20, r111);
        r19 = r19 + 1;
        r1 = 32;
        r6 = 2.0d;
        r12 = 8;
        goto L23
    L26:
        return null;
    L37:
        return new zh.a(r18);
    }

    private static ArrayList c(yg r4) {
        if (r4.w() == 0) goto L5;
        return null;
    L5:
        r4.g(7);
        int r0 = r4.j();
        if (r0 != 1684433976) goto L17;
        yg r1 = new yg();
        Inflater r2 = new Inflater(true);
        boolean r5 = yp.a(r4, r1, r2);     // Catch: Throwable -> L13
        r2.end();
        if (r5 == true) goto L12;
        return null;
    L12:
        r4 = r1;
    L20:
        return e(r4);
    L13:
        th = move-exception;
        r2.end();
        throw th;
    L17:
        if (r0 == 1918990112) goto L20;
        return null;
    }

    private static ArrayList d(yg r4) {
        r4.g(8);
        int r0 = r4.d();
        int r1 = r4.e();
    L4:
        if (r0 >= r1) goto L17;
        int r3 = r4.j() + r0;
        if (r3 <= r0) goto L17;
        if (r3 > r1) goto L17;
        int r2 = r4.j();
        if (r2 == 2037673328) goto L15;
        if (r2 == 1836279920) goto L15;
        r4.f(r3);
        r0 = r3;
    L15:
        r4.e(r3);
        return c(r4);
    L17:
        return null;
    }

    private static ArrayList e(yg r6) {
        ArrayList r0 = new ArrayList();
        int r1 = r6.d();
        int r2 = r6.e();
    L3:
        if (r1 >= r2) goto L16;
        int r3 = r6.j() + r1;
        if (r3 <= r1) goto L15;
        if (r3 > r2) goto L15;
        if (r6.j() != 1835365224) goto L14;
        zh.a r4 = b(r6);
        if (r4 == null) goto L12;
        r0.add(r4);
        goto L14
    L12:
        return null;
    L14:
        r6.f(r3);
        r1 = r3;
    L15:
        return null;
    L16:
        return r0;
    }
}
