package com.applovin.impl;

import com.inmobi.commons.core.configs.AdConfig;

/* JADX INFO: loaded from: classes.dex */
final class ci extends h2 {

    static /* synthetic */ class a {
    }

    private static final class b implements h2.f {
        private final io a;
        private final yg b;

        private b(io r1) {
            this.a = r1;
            this.b = new yg();
        }

        /* synthetic */ b(io r1, a r2) {
            this(r1);
        }

        private h2.e a(yg r10, long r11, long r13) {
            int r0 = -1;
            long r4 = -9223372036854775807L;
            int r3 = -1;
        L4:
            if (r10.a() < 4) goto L25;
            if (ci.a(r10.c(), r10.d()) != 442) goto L7;
            r10.g(4);
            long r6 = di.c(r10);
            if (r6 == (-9223372036854775807L)) goto L23;
            long r7 = this.a.b(r6);
            if (r7 > r11) goto L13;
            if ((100000 + r7) > r11) goto L21;
            r3 = r10.d();
            r4 = r7;
            goto L23
        L21:
            return h2.e.a(r13 + ((long) r10.d()));
        L13:
            if (r4 != (-9223372036854775807L)) goto L17;
            return h2.e.a(r7, r13);
        L17:
            return h2.e.a(r13 + ((long) r3));
        L23:
            a(r10);
            r0 = r10.d();
            goto L4
        L7:
            r10.g(1);
            goto L4
        L25:
            if (r4 == (-9223372036854775807L)) goto L29;
            return h2.e.b(r4, r13 + ((long) r0));
        L29:
            return h2.e.d;
        }

        private static void a(yg r5) {
            int r0 = r5.e();
            if (r5.a() >= 10) goto L6;
            r5.f(r0);
            return;
        L6:
            r5.g(9);
            int r1 = r5.w() & 7;
            if (r5.a() >= r1) goto L10;
            r5.f(r0);
            return;
        L10:
            r5.g(r1);
            if (r5.a() >= 4) goto L15;
            r5.f(r0);
            return;
        L15:
            if (ci.a(r5.c(), r5.d()) != 443) goto L22;
            r5.g(4);
            int r2 = r5.C();
            if (r5.a() >= r2) goto L20;
            r5.f(r0);
            return;
        L20:
            r5.g(r2);
        L22:
            if (r5.a() < 4) goto L36;
            int r3 = ci.a(r5.c(), r5.d());
            if (r3 == 442) goto L43;
            if (r3 == 441) goto L44;
            if ((r3 >>> 8) != 1) goto L45;
            r5.g(4);
            if (r5.a() < 2) goto L33;
            int r4 = r5.C();
            r5.f(Math.min(r5.e(), r5.d() + r4));
            goto L22
        L33:
            r5.f(r0);
            return;
        L45:
            return;
        L44:
            return;
        L43:
            return;
        }

        @Override // com.applovin.impl.h2.f
        public h2.e a(j8 r7, long r8) {
            long r4 = r7.f();
            int r1 = (int) Math.min(20000, r7.a() - r4);
            this.b.d(r1);
            r7.c(this.b.c(), 0, r1);
            return a(this.b, r8, r4);
        }

        @Override // com.applovin.impl.h2.f
        public void a() {
            this.b.a(yp.f);
        }
    }

    public ci(io r17, long r18, long r20) {
        super(new h2.b(), new b(r17, null), r18, 0, r18 + 1, 0, r20, 188, 1000);
    }

    static /* synthetic */ int a(byte[] r0, int r1) {
        return b(r0, r1);
    }

    private static int b(byte[] r2, int r3) {
        int r0 = (((r2[r3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | ((r2[r3 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16)) | ((r2[r3 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
        return (r2[r3 + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | r0;
    }
}
