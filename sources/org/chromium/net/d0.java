package org.chromium.net;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes10.dex */
public abstract class d0 {
    private Object a;

    public static abstract class a {
        public a() {
        }

        public abstract a a(String r1, String r2);

        public abstract d0 b();

        public abstract a c(String r1);

        public abstract a d(int r1);
    }

    public static abstract class b {
        public b() {
        }

        public void a(d0 r1, e0 r2) {
        }

        public abstract void b(d0 r1, e0 r2, CronetException r3);

        public abstract void c(d0 r1, e0 r2, ByteBuffer r3) throws Exception;

        public abstract void d(d0 r1, e0 r2, String r3) throws Exception;

        public abstract void e(d0 r1, e0 r2) throws Exception;

        public abstract void f(d0 r1, e0 r2);
    }

    public static abstract class c {
        public abstract void a(int r1);
    }

    public d0() {
    }

    public abstract void a();

    public abstract void b();

    public abstract void c();

    public Object d() {
        return this.a;
    }

    public abstract void e(ByteBuffer r1);

    public abstract void f();
}
