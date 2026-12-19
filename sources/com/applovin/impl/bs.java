package com.applovin.impl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class bs implements kl {
    private final List a;
    private final long[] b;
    private final long[] c;

    public bs(List r7) {
        this.a = Collections.unmodifiableList(new ArrayList(r7));
        this.b = new long[r7.size() * 2];
        int r0 = 0;
    L4:
        if (r0 >= r7.size()) goto L6;
        xr r1 = (xr) r7.get(r0);
        int r2 = r0 * 2;
        long[] r3 = this.b;
        r3[r2] = r1.b;
        r3[r2 + 1] = r1.c;
        r0 = r0 + 1;
        goto L4
    L6:
        long[] r8 = this.b;
        long[] r9 = Arrays.copyOf(r8, r8.length);
        this.c = r9;
        Arrays.sort(r9);
    }

    private static /* synthetic */ int a(xr r2, xr r3) {
        return Long.compare(r2.b, r3.b);
    }

    public static /* synthetic */ int b(xr r0, xr r1) {
        return a(r0, r1);
    }

    @Override // com.applovin.impl.kl
    public int a() {
        return this.c.length;
    }

    @Override // com.applovin.impl.kl
    public int a(long r3) {
        int r4 = yp.a(this.c, r3, false, false);
        if (r4 < this.c.length) goto L7;
        return -1;
    L7:
        return r4;
    }

    @Override // com.applovin.impl.kl
    public long a(int r4) {
        boolean r0 = true;
        if (r4 < 0) goto L5;
        boolean r2 = true;
    L6:
        a1.a(r2);
        if (r4 < this.c.length) goto L10;
        r0 = false;
    L10:
        a1.a(r0);
        return this.c[r4];
    L5:
        r2 = false;
        goto L6
    }

    @Override // com.applovin.impl.kl
    public List b(long r10) {
        ArrayList r0 = new ArrayList();
        ArrayList r1 = new ArrayList();
        int r2 = 0;
        int r3 = 0;
    L4:
        if (r3 >= this.a.size()) goto L14;
        long[] r4 = this.b;
        int r5 = r3 * 2;
        if (r4[r5] > r10) goto L13;
        if (r10 >= r4[r5 + 1]) goto L13;
        xr r6 = (xr) this.a.get(r3);
        z4 r7 = r6.a;
        if (r7.f != (-3.4028235E38f)) goto L12;
        r1.add(r6);
        goto L13
    L12:
        r0.add(r7);
    L13:
        r3 = r3 + 1;
        goto L4
    L14:
        Collections.sort(r1, new qv());
    L16:
        if (r2 >= r1.size()) goto L18;
        r0.add(((xr) r1.get(r2)).a.a().a((-1) - r2, 1).a());
        r2 = r2 + 1;
        goto L16
    L18:
        return r0;
    }
}
