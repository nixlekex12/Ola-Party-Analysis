package com.applovin.impl;

import android.util.Pair;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class m3 {
    private static final byte[] a = null;
    private static final String[] b = null;

    static {
        a = new byte[]{0, 0, 0, 1};
        b = new String[]{"", "A", "B", "C"};
    }

    public static Pair a(byte[] r2) {
        yg r0 = new yg(r2);
        r0.f(9);
        int r3 = r0.w();
        r0.f(20);
        return Pair.create(Integer.valueOf(r0.A()), Integer.valueOf(r3));
    }

    public static String a(int r2, int r3, int r4) {
        return String.format("avc1.%02X%02X%02X", new Object[]{Integer.valueOf(r2), Integer.valueOf(r3), Integer.valueOf(r4)});
    }

    public static String a(zg r12) {
        r12.d(24);
        int r1 = r12.b(2);
        boolean r2 = r12.c();
        int r4 = r12.b(5);
        int r6 = 0;
        int r7 = 0;
    L4:
        if (r6 >= 32) goto L9;
        if (r12.c() == false) goto L8;
        r7 = r7 | (1 << r6);
    L8:
        r6 = r6 + 1;
        goto L4
    L9:
        int r8 = 6;
        int[] r9 = new int[6];
        int r10 = 0;
    L11:
        if (r10 >= 6) goto L13;
        r9[r10] = r12.b(8);
        r10 = r10 + 1;
        goto L11
    L13:
        int r13 = r12.b(8);
        Object[] r3 = new Object[5];
        r3[0] = b[r1];
        r3[1] = Integer.valueOf(r4);
        r3[2] = Integer.valueOf(r7);
        if (r2 == false) goto L16;
        char r5 = 'H';
    L17:
        r3[3] = Character.valueOf(r5);
        r3[4] = Integer.valueOf(r13);
        StringBuilder r11 = new StringBuilder(yp.a("hvc1.%s%d.%X.%c%d", r3));
    L18:
        if (r8 <= 0) goto L22;
        if (r9[r8 - 1] != 0) goto L22;
        r8 = r8 - 1;
    L22:
        int r14 = 0;
    L23:
        if (r14 >= r8) goto L26;
        r11.append(String.format(".%02X", new Object[]{Integer.valueOf(r9[r14])}));
        r14 = r14 + 1;
        goto L23
    L26:
        return r11.toString();
    L16:
        r5 = 'L';
        goto L17
    }

    public static List a(boolean r2) {
        if (r2 == false) goto L5;
        byte[] r3 = {1};
    L7:
        return Collections.singletonList(r3);
    L5:
        r3 = new byte[]{0};
        goto L7
    }

    public static boolean a(List r3) {
        if (r3.size() == 1) goto L5;
        return false;
    L5:
        if (((byte[]) r3.get(0)).length == 1) goto L7;
        return false;
    L7:
        if (((byte[]) r3.get(0))[0] != 1) goto L12;
        return true;
    L12:
        return false;
    }

    public static byte[] a(byte[] r4, int r5, int r6) {
        byte[] r0 = a;
        byte[] r1 = new byte[r0.length + r6];
        System.arraycopy(r0, 0, r1, 0, r0.length);
        System.arraycopy(r4, r5, r1, r0.length, r6);
        return r1;
    }
}
