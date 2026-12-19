package com.applovin.impl;

import android.util.Pair;

/* JADX INFO: loaded from: classes.dex */
abstract class or {

    private static final class a {
        public final int a;
        public final long b;

        private a(int r1, long r2) {
            this.a = r1;
            this.b = r2;
        }

        public static a a(j8 r3, yg r4) {
            r3.c(r4.c(), 0, 8);
            r4.f(0);
            return new a(r4.j(), r4.p());
        }
    }

    public static nr a(j8 r14) {
        a1.a(r14);
        yg r0 = new yg(16);
        if (a.a(r14, r0).a == 1380533830) goto L5;
        return null;
    L5:
        r14.c(r0.c(), 0, 4);
        r0.f(0);
        int r2 = r0.j();
        if (r2 == 1463899717) goto L9;
        kc.b("WavHeaderReader", "Unsupported RIFF format: " + r2);
        return null;
    L9:
        a r3 = a.a(r14, r0);
        if (r3.a == 1718449184) goto L13;
        r14.c((int) r3.b);
        goto L9
    L13:
        if (r3.b < 16) goto L15;
        boolean r4 = true;
    L16:
        a1.b(r4);
        r14.c(r0.c(), 0, 16);
        r0.f(0);
        int r7 = r0.r();
        int r8 = r0.r();
        int r9 = r0.q();
        int r10 = r0.q();
        int r11 = r0.r();
        int r12 = r0.r();
        int r1 = ((int) r3.b) - 16;
        if (r1 <= 0) goto L19;
        byte[] r5 = new byte[r1];
        r14.c(r5, 0, r1);
        byte[] r13 = r5;
    L21:
        return new nr(r7, r8, r9, r10, r11, r12, r13);
    L19:
        r13 = yp.f;
        goto L21
    L15:
        r4 = false;
        goto L16
    }

    public static Pair b(j8 r10) {
        a1.a(r10);
        r10.b();
        yg r0 = new yg(8);
    L3:
        a r2 = a.a(r10, r0);
        int r3 = r2.a;
        if (r3 == 1684108385) goto L18;
        if (r3 != 1380533830) goto L8;
    L10:
        long r5 = r2.b + 8;
        if (r2.a != 1380533830) goto L14;
        r5 = 12;
    L14:
        if (r5 > 2147483647L) goto L17;
        r10.a((int) r5);
        goto L3
    L17:
        throw ah.a("Chunk is too large (~2GB+) to skip; id: " + r2.a);
    L8:
        if (r3 == 1718449184) goto L10;
        kc.d("WavHeaderReader", "Ignoring unknown WAV chunk: " + r2.a);
        goto L10
    L18:
        r10.a(8);
        long r1 = r10.f();
        long r4 = r2.b + r1;
        long r6 = r10.a();
        if (r6 == (-1)) goto L24;
        if (r4 <= r6) goto L24;
        kc.d("WavHeaderReader", "Data exceeds input length: " + r4 + ", " + r6);
        r4 = r6;
    L24:
        return Pair.create(Long.valueOf(r1), Long.valueOf(r4));
    }
}
