package com.applovin.impl;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class s8 extends h2 {

    static /* synthetic */ class a {
    }

    private static final class b implements h2.f {
        private final y8 a;
        private final int b;
        private final u8.a c;

        private b(y8 r1, int r2) {
            this.a = r1;
            this.b = r2;
            this.c = new u8.a();
        }

        /* synthetic */ b(y8 r1, int r2, a r3) {
            this(r1, r2);
        }

        private long a(j8 r8) {
        L3:
            if (r8.d() >= (r8.a() - 6)) goto L8;
            if (u8.a(r8, this.a, this.b, this.c) == true) goto L8;
            r8.c(1);
        L8:
            if (r8.d() < (r8.a() - 6)) goto L12;
            r8.c((int) (r8.a() - r8.d()));
            return this.a.j;
        L12:
            return this.c.a;
        }

        @Override // com.applovin.impl.h2.f
        public h2.e a(j8 r11, long r12) {
            long r0 = r11.f();
            long r2 = a(r11);
            long r4 = r11.d();
            r11.c(Math.max(6, this.a.c));
            long r6 = a(r11);
            long r8 = r11.d();
            if (r2 > r12) goto L9;
            if (r6 <= r12) goto L9;
            return h2.e.a(r4);
        L9:
            if (r6 > r12) goto L13;
            return h2.e.b(r6, r8);
        L13:
            return h2.e.a(r2, r0);
        }

        @Override // com.applovin.impl.h2.f
        public /* synthetic */ void a() {
            ay.a(this);
        }
    }

    public s8(final y8 r17, int r18, long r19, long r21) {
        Objects.requireNonNull(r17);
        super(new q60(r17), new b(r17, r18, null), r17.b(), 0, r17.j, r19, r21, r17.a(), Math.max(6, r17.c));
    }
}
