package com.applovin.impl;

import com.inmobi.commons.core.configs.AdConfig;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
final class jk {
    private final yg a;
    private int b;

    public jk() {
        this.a = new yg(8);
    }

    private long a(j8 r7) {
        int r1 = 0;
        r7.c(this.a.c(), 0, 1);
        int r0 = this.a.c()[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (r0 != 0) goto L6;
        return Long.MIN_VALUE;
    L6:
        int r3 = TJ.FLAG_FORCESSE3;
        int r4 = 0;
    L8:
        if ((r0 & r3) != 0) goto L10;
        r3 = r3 >> 1;
        r4 = r4 + 1;
        goto L8
    L10:
        int r2 = r0 & (~r3);
        r7.c(this.a.c(), 1, r4);
    L11:
        if (r1 >= r4) goto L13;
        r1 = r1 + 1;
        r2 = (this.a.c()[r1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) + (r2 << 8);
        goto L11
    L13:
        this.b += r4 + 1;
        return r2;
    }

    public boolean b(j8 r15) {
        long r0 = r15.a();
        long r2 = 1024;
        if (r0 != (-1)) goto L5;
    L8:
        int r3 = (int) r2;
        r15.c(this.a.c(), 0, 4);
        long r7 = this.a.y();
        this.b = 4;
    L10:
        if (r7 == 440786851) goto L15;
        int r5 = this.b + 1;
        this.b = r5;
        if (r5 == r3) goto L13;
        r15.c(this.a.c(), 0, 1);
        r7 = ((r7 << 8) & (-256)) | ((long) (this.a.c()[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
        goto L10
    L13:
        return false;
    L15:
        long r8 = a(r15);
        long r9 = this.b;
        if (r8 == Long.MIN_VALUE) goto L48;
        if (r0 == (-1)) goto L21;
        if ((r9 + r8) < r0) goto L21;
        return false;
    L21:
        long r1 = this.b;
        long r6 = r9 + r8;
        if (r1 >= r6) goto L34;
        if (a(r15) == Long.MIN_VALUE) goto L25;
        long r4 = a(r15);
        if (r4 < 0) goto L33;
        if (r4 > 2147483647L) goto L33;
        if (r4 == 0) goto L21;
        int r10 = (int) r4;
        r15.c(r10);
        this.b += r10;
    L33:
        return false;
    L25:
        return false;
    L34:
        if (r1 != r6) goto L49;
        return true;
    L49:
        return false;
    L48:
        return false;
    L5:
        if (r0 > 1024) goto L8;
        r2 = r0;
        goto L8
    }
}
