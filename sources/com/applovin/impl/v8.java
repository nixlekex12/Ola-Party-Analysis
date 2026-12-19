package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Charsets;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class v8 {

    public static final class a {
        public y8 a;

        public a(y8 r1) {
            this.a = r1;
        }
    }

    private static ih a(j8 r12, int r13) {
        yg r0 = new yg(r13);
        r12.d(r0.c(), 0, r13);
        r0.g(4);
        int r4 = r0.j();
        String r5 = r0.a(r0.j(), Charsets.US_ASCII);
        String r6 = r0.c(r0.j());
        int r7 = r0.j();
        int r8 = r0.j();
        int r9 = r0.j();
        int r10 = r0.j();
        int r14 = r0.j();
        byte[] r11 = new byte[r14];
        r0.a(r11, 0, r14);
        return new ih(r4, r5, r6, r7, r8, r9, r10, r11);
    }

    public static we a(j8 r2, boolean r3) {
        if (r3 == false) goto L5;
        ta.a r4 = null;
    L6:
        we r5 = new va().a(r2, r4);
        if (r5 != null) goto L9;
        return null;
    L9:
        if (r5.c() != 0) goto L12;
        return null;
    L12:
        return r5;
    L5:
        r4 = ta.b;
        goto L6
    }

    public static y8.a a(yg r11) {
        r11.g(1);
        int r0 = r11.z();
        long r1 = ((long) r11.d()) + ((long) r0);
        int r2 = r0 / 18;
        long[] r3 = new long[r2];
        long[] r4 = new long[r2];
        int r5 = 0;
    L3:
        if (r5 >= r2) goto L8;
        long r6 = r11.s();
        if (r6 == (-1)) goto L6;
        r3[r5] = r6;
        r4[r5] = r11.s();
        r11.g(2);
        r5 = r5 + 1;
        goto L3
    L6:
        r3 = Arrays.copyOf(r3, r5);
        r4 = Arrays.copyOf(r4, r5);
    L8:
        r11.g((int) (r1 - ((long) r11.d())));
        return new y8.a(r3, r4);
    }

    public static boolean a(j8 r6) {
        yg r0 = new yg(4);
        r6.c(r0.c(), 0, 4);
        if (r0.y() != 1716281667) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean a(j8 r6, a r7) {
        r6.b();
        xg r0 = new xg(new byte[4]);
        r6.c(r0.a, 0, 4);
        boolean r2 = r0.f();
        int r3 = r0.a(7);
        int r1 = r0.a(24) + 4;
        if (r3 != 0) goto L6;
        y8 r8 = c(r6);
    L5:
        r7.a = r8;
    L17:
        return r2;
    L6:
        y8 r4 = r7.a;
        if (r4 == null) goto L19;
        if (r3 != 3) goto L11;
        r8 = r4.a(b(r6, r1));
        goto L5
    L11:
        if (r3 != 4) goto L14;
        r8 = r4.b(c(r6, r1));
        goto L5
    L14:
        if (r3 != 6) goto L16;
        r8 = r4.a(Collections.singletonList(a(r6, r1)));
        goto L5
    L16:
        r6.a(r1);
        goto L17
    L19:
        throw new IllegalArgumentException();
    }

    public static int b(j8 r4) {
        r4.b();
        yg r0 = new yg(2);
        r4.c(r0.c(), 0, 2);
        int r1 = r0.C();
        int r2 = r1 >> 2;
        r4.b();
        if (r2 != 16382) goto L6;
        return r1;
    L6:
        throw ah.a("First frame does not start with sync code.", null);
    }

    public static we b(j8 r4, boolean r5) {
        r4.b();
        long r0 = r4.d();
        we r6 = a(r4, r5);
        r4.a((int) (r4.d() - r0));
        return r6;
    }

    private static y8.a b(j8 r3, int r4) {
        yg r0 = new yg(r4);
        r3.d(r0.c(), 0, r4);
        return a(r0);
    }

    private static y8 c(j8 r3) {
        byte[] r1 = new byte[38];
        r3.d(r1, 0, 38);
        return new y8(r1, 4);
    }

    private static List c(j8 r3, int r4) {
        yg r0 = new yg(r4);
        r3.d(r0.c(), 0, r4);
        r0.g(4);
        return Arrays.asList(gr.a(r0, false, false).b);
    }

    public static void d(j8 r4) {
        yg r0 = new yg(4);
        r4.d(r0.c(), 0, 4);
        if (r0.y() != 1716281667) goto L6;
        return;
    L6:
        throw ah.a("Failed to read FLAC stream marker.", null);
    }
}
