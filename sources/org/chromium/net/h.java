package org.chromium.net;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes10.dex */
public abstract class h extends d0 {

    public static abstract class a extends d0.a {
        public a() {
        }

        @Override // org.chromium.net.d0.a
        public /* bridge */ /* synthetic */ d0.a a(String r1, String r2) {
            return e(r1, r2);
        }

        @Override // org.chromium.net.d0.a
        public /* bridge */ /* synthetic */ d0 b() {
            return f();
        }

        @Override // org.chromium.net.d0.a
        public /* bridge */ /* synthetic */ d0.a c(String r1) {
            return h(r1);
        }

        @Override // org.chromium.net.d0.a
        public /* bridge */ /* synthetic */ d0.a d(int r1) {
            return i(r1);
        }

        public abstract a e(String r1, String r2);

        public abstract h f();

        public abstract a g();

        public abstract a h(String r1);

        public abstract a i(int r1);

        public a j(x.a r1) {
            return this;
        }

        public a k(int r1) {
            return this;
        }

        public a l(int r1) {
            return this;
        }

        public abstract a m(z r1, Executor r2);
    }

    public h() {
    }
}
