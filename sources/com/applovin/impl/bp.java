package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
final class bp extends h2 {

    private static final class a implements h2.f {
        private final io a;
        private final yg b;
        private final int c;
        private final int d;

        public a(int r1, io r2, int r3) {
            this.c = r1;
            this.a = r2;
            this.d = r3;
            this.b = new yg();
        }

        private h2.e a(yg r17, long r18, long r20) {
            int r4 = r17.e();
            long r5 = -1;
            long r9 = -1;
            long r11 = -9223372036854775807L;
        L4:
            if (r17.a() < 188) goto L25;
            int r13 = fp.a(r17.c(), r17.d(), r4);
            int r14 = r13 + 188;
            if (r14 > r4) goto L25;
            long r6 = fp.a(r17, r13, this.c);
            if (r6 == (-9223372036854775807L)) goto L23;
            long r7 = this.a.b(r6);
            if (r7 > r18) goto L13;
            if ((100000 + r7) > r18) goto L21;
            r9 = r13;
            r11 = r7;
            goto L23
        L21:
            return h2.e.a(r20 + ((long) r13));
        L13:
            if (r11 != (-9223372036854775807L)) goto L17;
            return h2.e.a(r7, r20);
        L17:
            return h2.e.a(r20 + r9);
        L23:
            r17.f(r14);
            r5 = r14;
        L25:
            if (r11 == (-9223372036854775807L)) goto L29;
            return h2.e.b(r11, r20 + r5);
        L29:
            return h2.e.d;
        }

        @Override // com.applovin.impl.h2.f
        public h2.e a(j8 r7, long r8) {
            long r4 = r7.f();
            int r1 = (int) Math.min(this.d, r7.a() - r4);
            this.b.d(r1);
            r7.c(this.b.c(), 0, r1);
            return a(this.b, r8, r4);
        }

        @Override // com.applovin.impl.h2.f
        public void a() {
            this.b.a(yp.f);
        }
    }

    public bp(io r17, long r18, long r20, int r22, int r23) {
        super(new h2.b(), new a(r22, r17, r23), r18, 0, r18 + 1, 0, r20, 188, 940);
    }
}
