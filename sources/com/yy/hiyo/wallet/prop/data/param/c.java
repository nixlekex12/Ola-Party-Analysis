package com.yy.hiyo.wallet.prop.data.param;

/* JADX INFO: loaded from: classes9.dex */
public class c {
    public final int a;
    public final int b;
    public final long c;

    static /* synthetic */ class a {
    }

    public static final class b {
        private int a;
        private int b;
        private long c;

        private b() {
        }

        /* synthetic */ b(a r1) {
            this();
        }

        static /* synthetic */ int a(b r0) {
            return r0.a;
        }

        static /* synthetic */ long b(b r2) {
            return r2.c;
        }

        static /* synthetic */ int c(b r0) {
            return r0.b;
        }

        public c d() {
            return new c(this);
        }

        public b e(int r1) {
            this.a = r1;
            return this;
        }

        public b f(int r1) {
            this.b = r1;
            return this;
        }

        public b g(long r1) {
            this.c = r1;
            return this;
        }
    }

    public c(b r3) {
        this.a = b.a(r3);
        this.c = b.b(r3);
        this.b = b.c(r3);
    }

    public static b a() {
        return new b(null);
    }
}
