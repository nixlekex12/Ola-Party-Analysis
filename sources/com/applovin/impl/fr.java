package com.applovin.impl;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class fr extends dl {
    private a n;
    private int o;
    private boolean p;
    private gr.d q;
    private gr.b r;

    static final class a {
        public final gr.d a;
        public final gr.b b;
        public final byte[] c;
        public final gr.c[] d;
        public final int e;

        public a(gr.d r1, gr.b r2, byte[] r3, gr.c[] r4, int r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
        }
    }

    fr() {
    }

    static int a(byte r0, int r1, int r2) {
        return (r0 >> r2) & (255 >>> (8 - r1));
    }

    private static int a(byte r2, a r3) {
        int r4 = a(r2, r3.e, 1);
        if (r3.d[r4].a == true) goto L6;
        return r3.a.g;
    L6:
        return r3.a.h;
    }

    static void a(yg r6, long r7) {
        if (r6.b() >= (r6.e() + 4)) goto L5;
        r6.a(Arrays.copyOf(r6.c(), r6.e() + 4));
    L6:
        byte[] r0 = r6.c();
        r0[r6.e() - 4] = (byte) (r7 & 255);
        r0[r6.e() - 3] = (byte) ((r7 >>> 8) & 255);
        r0[r6.e() - 2] = (byte) ((r7 >>> 16) & 255);
        r0[r6.e() - 1] = (byte) ((r7 >>> 24) & 255);
        return;
    L5:
        r6.e(r6.e() + 4);
        goto L6
    }

    public static boolean c(yg r1) {
        return gr.a(1, r1, true);
    L5:
        return false;
    }

    @Override // com.applovin.impl.dl
    protected long a(yg r6) {
        int r1 = 0;
        if ((r6.c()[0] & 1) != 1) goto L6;
        return -1;
    L6:
        int r0 = a(r6.c()[0], (a) a1.b(this.n));
        if (this.p == false) goto L9;
        r1 = (this.o + r0) / 4;
    L9:
        long r3 = r1;
        a(r6, r3);
        this.p = true;
        this.o = r0;
        return r3;
    }

    @Override // com.applovin.impl.dl
    protected void a(boolean r1) {
        super.a(r1);
        if (r1 == false) goto L5;
        this.n = null;
        this.q = null;
        this.r = null;
    L5:
        this.o = 0;
        this.p = false;
    }

    @Override // com.applovin.impl.dl
    protected boolean a(yg r3, long r4, dl.b r6) {
        if (this.n == null) goto L6;
        a1.a(r6.a);
        return false;
    L6:
        a r5 = b(r3);
        this.n = r5;
        if (r5 != null) goto L9;
        return true;
    L9:
        gr.d r7 = r5.a;
        ArrayList r0 = new ArrayList();
        r0.add(r7.j);
        r0.add(r5.c);
        r6.a = new d9.b().f("audio/vorbis").b(r7.e).k(r7.d).c(r7.b).n(r7.c).a(r0).a();
        return true;
    }

    a b(yg r7) {
        gr.d r1 = this.q;
        if (r1 != null) goto L6;
        this.q = gr.b(r7);
        return null;
    L6:
        gr.b r2 = this.r;
        if (r2 != null) goto L10;
        this.r = gr.a(r7);
        return null;
    L10:
        byte[] r3 = new byte[r7.e()];
        System.arraycopy(r7.c(), 0, r3, 0, r7.e());
        gr.c[] r4 = gr.a(r7, r1.b);
        return new a(r1, r2, r3, r4, gr.a(r4.length - 1));
    }

    @Override // com.applovin.impl.dl
    protected void c(long r5) {
        super.c(r5);
        int r0 = 0;
        if (r5 == 0) goto L5;
        boolean r6 = true;
    L6:
        this.p = r6;
        gr.d r7 = this.q;
        if (r7 == null) goto L9;
        r0 = r7.g;
    L9:
        this.o = r0;
        return;
    L5:
        r6 = false;
        goto L6
    }
}
