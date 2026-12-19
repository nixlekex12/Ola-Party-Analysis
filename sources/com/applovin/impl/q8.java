package com.applovin.impl;

import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
abstract class q8 {

    static /* synthetic */ class a {
    }

    public static final class b {
        public final long[] a;
        public final int[] b;
        public final int c;
        public final long[] d;
        public final int[] e;
        public final long f;

        private b(long[] r1, int[] r2, int r3, long[] r4, int[] r5, long r6) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
            this.f = r6;
        }

        /* synthetic */ b(long[] r1, int[] r2, int r3, long[] r4, int[] r5, long r6, a r8) {
            this(r1, r2, r3, r4, r5, r6);
        }
    }

    public static b a(int r16, long[] r17, int[] r18, long r19) {
        int r1 = Segment.SIZE / r16;
        int r2 = r18.length;
        int r3 = 0;
        int r4 = 0;
        int r5 = 0;
    L3:
        if (r4 >= r2) goto L5;
        r5 = r5 + yp.a(r18[r4], r1);
        r4 = r4 + 1;
        goto L3
    L5:
        long[] r7 = new long[r5];
        int[] r8 = new int[r5];
        long[] r10 = new long[r5];
        int[] r11 = new int[r5];
        int r6 = 0;
        int r9 = 0;
        int r12 = 0;
    L7:
        if (r3 >= r18.length) goto L13;
        int r13 = r18[r3];
        long r14 = r17[r3];
    L9:
        if (r13 <= 0) goto L11;
        int r15 = Math.min(r1, r13);
        r7[r9] = r14;
        int r110 = r16 * r15;
        r8[r9] = r110;
        r12 = Math.max(r12, r110);
        r10[r9] = ((long) r6) * r19;
        r11[r9] = 1;
        r14 = r14 + ((long) r8[r9]);
        r6 = r6 + r15;
        r13 = r13 - r15;
        r9 = r9 + 1;
        goto L9
    L11:
        r3 = r3 + 1;
        goto L7
    L13:
        return new b(r7, r8, r12, r10, r11, r19 * ((long) r6), null);
    }
}
