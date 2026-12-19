package com.applovin.impl;

import android.util.Pair;

/* JADX INFO: loaded from: classes.dex */
final class ff implements hj {
    private final long[] a;
    private final long[] b;
    private final long c;

    private ff(long[] r3, long[] r4, long r5) {
        this.a = r3;
        this.b = r4;
        if (r5 != (-9223372036854775807L)) goto L6;
        r5 = r2.a(r4[r4.length - 1]);
    L6:
        this.c = r5;
    }

    private static Pair a(long r10, long[] r12, long[] r13) {
        int r1 = yp.b(r12, r10, true, true);
        long r2 = r12[r1];
        long r4 = r13[r1];
        int r3 = r1 + 1;
        if (r3 != r12.length) goto L7;
        Long r11 = Long.valueOf(r2);
        Long r14 = Long.valueOf(r4);
    L6:
        return Pair.create(r11, r14);
    L7:
        long r6 = r12[r3];
        long r15 = r13[r3];
        if (r6 != r2) goto L10;
        double r0 = 0.0d;
    L11:
        r11 = Long.valueOf(r10);
        r14 = Long.valueOf(((long) (r0 * (r15 - r4))) + r4);
        goto L6
    L10:
        r0 = (r10 - r2) / (r6 - r2);
        goto L11
    }

    public static ff a(long r9, ef r11, long r12) {
        int r0 = r11.f.length;
        int r1 = r0 + 1;
        long[] r2 = new long[r1];
        long[] r3 = new long[r1];
        r2[0] = r9;
        long r4 = 0;
        r3[0] = 0;
        int r5 = 1;
    L3:
        if (r5 > r0) goto L6;
        int r8 = r5 - 1;
        r9 = r9 + ((long) (r11.c + r11.f[r8]));
        r4 = r4 + ((long) (r11.d + r11.g[r8]));
        r2[r5] = r9;
        r3[r5] = r4;
        r5 = r5 + 1;
        goto L3
    L6:
        return new ff(r2, r3, r12);
    }

    @Override // com.applovin.impl.hj
    public long a(long r3) {
        return r2.a(((Long) a(r3, this.a, this.b).second).longValue());
    }

    @Override // com.applovin.impl.ej
    public ej.a b(long r7) {
        Pair r8 = a(r2.b(yp.b(r7, 0, this.c)), this.b, this.a);
        return new ej.a(new gj(r2.a(((Long) r8.first).longValue()), ((Long) r8.second).longValue()));
    }

    @Override // com.applovin.impl.ej
    public boolean b() {
        return true;
    }

    @Override // com.applovin.impl.hj
    public long c() {
        return -1;
    }

    @Override // com.applovin.impl.ej
    public long d() {
        return this.c;
    }
}
