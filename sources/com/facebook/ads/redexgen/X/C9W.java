package com.facebook.ads.redexgen.X;

import java.util.UUID;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9W, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class C9W {
    public static final int A00 = 0;
    public static final UUID A01 = null;
    public static final UUID A02 = null;
    public static final UUID A03 = null;
    public static final UUID A04 = null;
    public static final UUID A05 = null;

    static {
        if (IF.A02 >= 23) goto L7;
        int r0 = 1020;
    L5:
        A00 = r0;
        A04 = new UUID(0, 0);
        A02 = new UUID(1186680826959645954L, -5988876978535335093L);
        A01 = new UUID(-2129748144642739255L, 8654423357094679310L);
        A05 = new UUID(-1301668207276963122L, -6645017420763422227L);
        A03 = new UUID(-7348484286925749626L, -6083546864340672619L);
        return;
    L7:
        r0 = 6396;
        goto L5
    }

    public static long A00(long r3) {
        if (r3 != (-9223372036854775807L)) goto L5;
        return r3;
    L5:
        if (r3 != Long.MIN_VALUE) goto L9;
        return r3;
    L9:
        return r3 * 1000;
    }

    public static long A01(long r3) {
        if (r3 != (-9223372036854775807L)) goto L5;
        return r3;
    L5:
        if (r3 != Long.MIN_VALUE) goto L9;
        return r3;
    L9:
        return r3 / 1000;
    }
}
