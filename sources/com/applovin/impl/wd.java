package com.applovin.impl;

import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public interface wd {

    public static final class a extends td {
        public a(td r1) {
            super(r1);
        }

        public a(Object r1) {
            super(r1);
        }

        public a(Object r1, int r2, int r3, long r4) {
            super(r1, r2, r3, r4);
        }

        public a(Object r1, long r2, int r4) {
            super(r1, r2, r4);
        }

        public a b(Object r2) {
            return new a(super.a(r2));
        }
    }

    public interface b {
        void a(wd r1, go r2);
    }

    od a();

    rd a(a r1, n0 r2, long r3);

    void a(Handler r1, xd r2);

    void a(Handler r1, y6 r2);

    void a(rd r1);

    void a(b r1);

    void a(b r1, yo r2);

    void a(xd r1);

    void a(y6 r1);

    void b();

    void b(b r1);

    void c(b r1);

    boolean c();

    go d();
}
