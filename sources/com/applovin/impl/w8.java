package com.applovin.impl;

import com.inmobi.commons.core.configs.AdConfig;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class w8 extends dl {
    private y8 n;
    private a o;

    private static final class a implements gg {
        private y8 a;
        private y8.a b;
        private long c;
        private long d;

        public a(y8 r1, y8.a r2) {
            this.a = r1;
            this.b = r2;
            this.c = -1;
            this.d = -1;
        }

        @Override // com.applovin.impl.gg
        public long a(j8 r7) {
            long r0 = this.d;
            if (r0 < 0) goto L6;
            long r1 = -(r0 + 2);
            this.d = -1;
            return r1;
        L6:
            return -1;
        }

        @Override // com.applovin.impl.gg
        public ej a() {
            if (this.c == (-1)) goto L5;
            boolean r0 = true;
        L6:
            a1.b(r0);
            return new x8(this.a, this.c);
        L5:
            r0 = false;
            goto L6
        }

        @Override // com.applovin.impl.gg
        public void a(long r3) {
            long[] r0 = this.b.a;
            this.d = r0[yp.b(r0, r3, true, true)];
        }

        public void b(long r1) {
            this.c = r1;
        }
    }

    w8() {
    }

    private static boolean a(byte[] r2) {
        if (r2[0] != (-1)) goto L6;
        return true;
    L6:
        return false;
    }

    private int b(yg r4) {
        int r0 = (r4.c()[2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> 4;
        if (r0 != 6) goto L5;
    L6:
        r4.g(4);
        r4.D();
    L7:
        int r1 = u8.b(r4, r0);
        r4.f(0);
        return r1;
    L5:
        if (r0 != 7) goto L7;
        goto L6
    }

    public static boolean c(yg r4) {
        if (r4.a() >= 5) goto L5;
    L9:
        return false;
    L5:
        if (r4.w() != 127) goto L9;
        if (r4.y() != 1179402563) goto L9;
        return true;
    }

    @Override // com.applovin.impl.dl
    protected long a(yg r3) {
        if (a(r3.c()) == true) goto L7;
        return -1;
    L7:
        return b(r3);
    }

    @Override // com.applovin.impl.dl
    protected void a(boolean r1) {
        super.a(r1);
        if (r1 == false) goto L6;
        this.n = null;
        this.o = null;
        return;
    }

    @Override // com.applovin.impl.dl
    protected boolean a(yg r7, long r8, dl.b r10) {
        byte[] r0 = r7.c();
        y8 r1 = this.n;
        if (r1 != null) goto L7;
        y8 r9 = new y8(r0, 17);
        this.n = r9;
        r10.a = r9.a(Arrays.copyOfRange(r0, 9, r7.e()), null);
        return true;
    L7:
        if ((r0[0] & 127) != 3) goto L11;
        y8.a r11 = v8.a(r7);
        y8 r12 = r1.a(r11);
        this.n = r12;
        this.o = new a(r12, r11);
        return true;
    L11:
        if (a(r0) == false) goto L17;
        a r13 = this.o;
        if (r13 == null) goto L15;
        r13.b(r8);
        r10.b = this.o;
    L15:
        a1.a(r10.a);
        return false;
    L17:
        return true;
    }
}
