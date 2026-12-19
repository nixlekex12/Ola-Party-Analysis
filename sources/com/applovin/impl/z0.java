package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Charsets;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class z0 extends ak {
    public z0() {
    }

    private static we a(xg r14) {
        r14.d(12);
        int r2 = (r14.d() + r14.a(12)) - 4;
        r14.d(44);
        r14.e(r14.a(12));
        r14.d(16);
        ArrayList r4 = new ArrayList();
    L3:
        String r6 = null;
        if (r14.d() >= r2) goto L26;
        r14.d(48);
        int r7 = r14.a(8);
        r14.d(4);
        int r9 = r14.d() + r14.a(12);
        String r8 = null;
    L7:
        if (r14.d() >= r9) goto L21;
        int r10 = r14.a(8);
        int r11 = r14.a(8);
        int r12 = r14.d() + r11;
        if (r10 != 2) goto L18;
        int r13 = r14.a(16);
        r14.d(8);
        if (r13 != 3) goto L20;
    L13:
        if (r14.d() >= r12) goto L20;
        r6 = r14.a(r14.a(8), Charsets.US_ASCII);
        int r15 = r14.a(8);
        int r16 = 0;
    L15:
        if (r16 >= r15) goto L13;
        r14.e(r14.a(8));
        r16 = r16 + 1;
    L20:
        r14.c(r12 * 8);
        goto L7
    L18:
        if (r10 != 21) goto L20;
        r8 = r14.a(r11, Charsets.US_ASCII);
        goto L20
    L21:
        r14.c(r9 * 8);
        if (r6 == null) goto L3;
        if (r8 == null) goto L3;
        r4.add(new y0(r7, r6 + r8));
        goto L3
    L26:
        if (r4.isEmpty() == false) goto L29;
        return null;
    L29:
        return new we(r4);
    }

    @Override // com.applovin.impl.ak
    protected we a(ze r2, ByteBuffer r3) {
        if (r3.get() == 116) goto L7;
        return null;
    L7:
        return a(new xg(r3.array(), r3.limit()));
    }
}
