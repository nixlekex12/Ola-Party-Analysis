package com.applovin.impl;

import com.inmobi.commons.core.configs.AdConfig;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public final class zg {
    private byte[] a;
    private int b;
    private int c;
    private int d;

    public zg(byte[] r1, int r2, int r3) {
        a(r1, r2, r3);
    }

    private void a() {
        int r0 = this.c;
        if (r0 < 0) goto L10;
        int r1 = this.b;
        if (r0 < r1) goto L9;
        if (r0 != r1) goto L10;
        if (this.d != 0) goto L10;
    L9:
        boolean r2 = true;
    L11:
        a1.b(r2);
        return;
    L10:
        r2 = false;
        goto L11
    }

    private boolean c(int r5) {
        if (2 <= r5) goto L5;
    L13:
        return false;
    L5:
        if (r5 >= this.b) goto L13;
        byte[] r1 = this.a;
        if (r1[r5] != 3) goto L13;
        if (r1[r5 - 2] != 0) goto L13;
        if (r1[r5 - 1] != 0) goto L13;
        return true;
    }

    private int d() {
        int r0 = 0;
        int r1 = 0;
    L4:
        if (c() == true) goto L6;
        r1 = r1 + 1;
        goto L4
    L6:
        int r3 = (1 << r1) - 1;
        if (r1 <= 0) goto L10;
        r0 = b(r1);
    L10:
        return r3 + r0;
    }

    public void a(byte[] r1, int r2, int r3) {
        this.a = r1;
        this.c = r2;
        this.b = r3;
        this.d = 0;
        a();
    }

    public boolean a(int r5) {
        int r0 = this.c;
        int r1 = r5 / 8;
        int r2 = r0 + r1;
        int r3 = (this.d + r5) - (r1 * 8);
        if (r3 <= 7) goto L5;
        r2 = r2 + 1;
        r3 = r3 - 8;
    L5:
        r0 = r0 + 1;
        if (r0 > r2) goto L12;
        if (r2 >= this.b) goto L12;
        if (c(r0) == false) goto L5;
        r2 = r2 + 1;
        r0 = r0 + 2;
    L12:
        int r4 = this.b;
        if (r2 < r4) goto L26;
        if (r2 != r4) goto L17;
        if (r3 != 0) goto L17;
        return true;
    L17:
        return false;
    L26:
        return true;
    }

    public int b(int r10) {
        this.d += r10;
        int r1 = 0;
    L3:
        int r2 = this.d;
        int r3 = 2;
        if (r2 <= 8) goto L10;
        int r4 = r2 - 8;
        this.d = r4;
        byte[] r5 = this.a;
        int r6 = this.c;
        r1 = r1 | ((r5[r6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << r4);
        if (c(r6 + 1) == true) goto L9;
        r3 = 1;
    L9:
        this.c = r6 + r3;
        goto L3
    L10:
        byte[] r7 = this.a;
        int r8 = this.c;
        int r11 = ((-1) >>> (32 - r10)) & (r1 | ((r7[r8] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> (8 - r2)));
        if (r2 != 8) goto L17;
        this.d = 0;
        if (c(r8 + 1) == true) goto L16;
        r3 = 1;
    L16:
        this.c = r8 + r3;
    L17:
        a();
        return r11;
    }

    public boolean b() {
        int r0 = this.c;
        int r1 = this.d;
        int r3 = 0;
    L4:
        if (this.c >= this.b) goto L9;
        if (c() == true) goto L9;
        r3 = r3 + 1;
    L9:
        if (this.c != this.b) goto L11;
        boolean r4 = true;
    L12:
        this.c = r0;
        this.d = r1;
        if (r4 == false) goto L15;
        return false;
    L15:
        if (a((r3 * 2) + 1) == false) goto L21;
        return true;
    L21:
        return false;
    L11:
        r4 = false;
        goto L12
    }

    public boolean c() {
        if ((this.a[this.c] & (TJ.FLAG_FORCESSE3 >> this.d)) == 0) goto L5;
        boolean r0 = true;
    L6:
        g();
        return r0;
    L5:
        r0 = false;
        goto L6
    }

    public void d(int r5) {
        int r0 = this.c;
        int r1 = r5 / 8;
        int r2 = r0 + r1;
        this.c = r2;
        int r3 = this.d + (r5 - (r1 * 8));
        this.d = r3;
        if (r3 <= 7) goto L5;
        this.c = r2 + 1;
        this.d = r3 - 8;
    L5:
        r0 = r0 + 1;
        if (r0 > this.c) goto L10;
        if (c(r0) == false) goto L5;
        this.c++;
        r0 = r0 + 2;
        goto L5
    L10:
        a();
    }

    public int e() {
        int r0 = d();
        if ((r0 % 2) != 0) goto L5;
        int r1 = -1;
    L7:
        return r1 * ((r0 + 1) / 2);
    L5:
        r1 = 1;
        goto L7
    }

    public int f() {
        return d();
    }

    public void g() {
        int r1 = 1;
        int r0 = this.d + 1;
        this.d = r0;
        if (r0 != 8) goto L8;
        this.d = 0;
        int r2 = this.c;
        if (c(r2 + 1) == false) goto L7;
        r1 = 2;
    L7:
        this.c = r2 + r1;
    L8:
        a();
    }
}
