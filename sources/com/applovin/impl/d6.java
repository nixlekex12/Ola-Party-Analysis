package com.applovin.impl;

import com.inmobi.commons.core.configs.AdConfig;

/* JADX INFO: loaded from: classes.dex */
public class d6 implements gc {
    private final p5 a;
    private final long b;
    private final long c;
    private final long d;
    private final long e;
    private final int f;
    private final boolean g;
    private final long h;
    private final boolean i;
    private int j;
    private boolean k;

    public d6() {
        this(new p5(true, 65536), 50000, 50000, 2500, AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL, -1, false, 0, false);
    }

    protected d6(p5 r6, int r7, int r8, int r9, int r10, int r11, boolean r12, int r13, boolean r14) {
        a(r9, 0, "bufferForPlaybackMs", "0");
        a(r10, 0, "bufferForPlaybackAfterRebufferMs", "0");
        a(r7, r9, "minBufferMs", "bufferForPlaybackMs");
        a(r7, r10, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        a(r8, r7, "maxBufferMs", "minBufferMs");
        a(r13, 0, "backBufferDurationMs", "0");
        this.a = r6;
        this.b = r2.a(r7);
        this.c = r2.a(r8);
        this.d = r2.a(r9);
        this.e = r2.a(r10);
        this.f = r11;
        if (r11 != (-1)) goto L6;
        r11 = 13107200;
    L6:
        this.j = r11;
        this.g = r12;
        this.h = r2.a(r13);
        this.i = r14;
    }

    private static int a(int r1) {
        switch(r1) {
            case -2: goto L13;
            case -1: goto L5;
            case 0: goto L11;
            case 1: goto L9;
            case 2: goto L7;
            case 3: goto L6;
            case 4: goto L6;
            case 5: goto L6;
            case 6: goto L6;
            default: goto L5;
        };
    L6:
        return 131072;
    L7:
        return 131072000;
    L9:
        return 13107200;
    L11:
        return 144310272;
    L13:
        return 0;
    L5:
        throw new IllegalArgumentException();
    }

    private static void a(int r0, int r1, String r2, String r3) {
        if (r0 < r1) goto L4;
        boolean r4 = true;
    L5:
        a1.a(r4, r2 + " cannot be less than " + r3);
        return;
    L4:
        r4 = false;
        goto L5
    }

    private void a(boolean r3) {
        int r0 = this.f;
        if (r0 != (-1)) goto L5;
        r0 = 13107200;
    L5:
        this.j = r0;
        this.k = false;
        if (r3 == false) goto L9;
        this.a.e();
        return;
    }

    protected int a(li[] r4, f8[] r5) {
        int r0 = 0;
        int r1 = 0;
    L4:
        if (r0 >= r4.length) goto L10;
        if (r5[r0] == null) goto L8;
        r1 = r1 + a(r4[r0].e());
    L8:
        r0 = r0 + 1;
        goto L4
    L10:
        return Math.max(13107200, r1);
    }

    @Override // com.applovin.impl.gc
    public void a(li[] r2, qo r3, f8[] r4) {
        int r5 = this.f;
        if (r5 != (-1)) goto L5;
        r5 = a(r2, r4);
    L5:
        this.j = r5;
        this.a.a(r5);
    }

    @Override // com.applovin.impl.gc
    public boolean a() {
        return this.i;
    }

    @Override // com.applovin.impl.gc
    public boolean a(long r4, float r6, boolean r7, long r8) {
        long r5 = yp.b(r4, r6);
        if (r7 == false) goto L5;
        long r9 = this.e;
    L7:
        if (r8 == (-9223372036854775807L)) goto L10;
        r9 = Math.min(r8 / 2, r9);
    L10:
        if (r9 > 0) goto L12;
    L19:
        return true;
    L12:
        if (r5 >= r9) goto L19;
        if (this.g == false) goto L16;
    L18:
        return false;
    L16:
        if (this.a.d() < this.j) goto L18;
    L5:
        r9 = this.d;
        goto L7
    }

    @Override // com.applovin.impl.gc
    public boolean a(long r7, long r9, float r11) {
        boolean r0 = true;
        if (this.a.d() < this.j) goto L5;
        boolean r8 = true;
    L6:
        long r2 = this.b;
        if (r11 <= 1.0f) goto L10;
        r2 = Math.min(yp.a(r2, r11), this.c);
    L10:
        if (r9 >= Math.max(r2, 500000)) goto L22;
        if (this.g == true) goto L16;
        if (r8 == false) goto L16;
        r0 = false;
    L16:
        this.k = r0;
        if (r0 == true) goto L26;
        if (r9 >= 500000) goto L26;
        kc.d("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
    L26:
        return this.k;
    L22:
        if (r9 >= this.c) goto L24;
        if (r8 == false) goto L26;
    L24:
        this.k = false;
        goto L26
    L5:
        r8 = false;
        goto L6
    }

    @Override // com.applovin.impl.gc
    public n0 b() {
        return this.a;
    }

    @Override // com.applovin.impl.gc
    public void c() {
        a(true);
    }

    @Override // com.applovin.impl.gc
    public long d() {
        return this.h;
    }

    @Override // com.applovin.impl.gc
    public void e() {
        a(true);
    }

    @Override // com.applovin.impl.gc
    public void f() {
        a(false);
    }
}
