package com.yy.hiyo.wallet.base.revenue.redpacket.room;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes9.dex */
public class c {
    private int a;
    private String b;
    private int c;
    private CharSequence d;
    private long e;
    private String f;
    private WeakReference<InterfaceC2468c> g;

    static /* synthetic */ class a {
    }

    public static final class b {
        private int a;
        private String b;
        private int c;
        private CharSequence d;
        private long e;
        private String f;
        private InterfaceC2468c g;

        private b() {
        }

        /* synthetic */ b(a r1) {
            this();
        }

        static /* synthetic */ int a(b r0) {
            return r0.a;
        }

        static /* synthetic */ String b(b r0) {
            return r0.b;
        }

        static /* synthetic */ int c(b r0) {
            return r0.c;
        }

        static /* synthetic */ CharSequence d(b r0) {
            return r0.d;
        }

        static /* synthetic */ long e(b r2) {
            return r2.e;
        }

        static /* synthetic */ String f(b r0) {
            return r0.f;
        }

        static /* synthetic */ InterfaceC2468c g(b r0) {
            return r0.g;
        }

        public c h() {
            return new c(this, null);
        }

        public b i(int r1) {
            this.c = r1;
            return this;
        }

        public b j(String r1) {
            this.b = r1;
            return this;
        }

        public b k(InterfaceC2468c r1) {
            this.g = r1;
            return this;
        }

        public b l(CharSequence r1) {
            this.d = r1;
            return this;
        }

        public b m(String r1) {
            this.f = r1;
            return this;
        }

        public b n(int r1) {
            this.a = r1;
            return this;
        }

        public b o(long r1) {
            this.e = r1;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.base.revenue.redpacket.room.c$c, reason: collision with other inner class name */
    public interface InterfaceC2468c {
        boolean e(String r1);

        void g(c r1);
    }

    private c(b r3) {
        this.a = b.a(r3);
        this.b = b.b(r3);
        this.c = b.c(r3);
        this.d = b.d(r3);
        this.e = b.e(r3);
        this.f = b.f(r3);
        if (b.g(r3) == null) goto L5;
        WeakReference<InterfaceC2468c> r0 = new WeakReference(b.g(r3));
    L6:
        this.g = r0;
        return;
    L5:
        r0 = null;
        goto L6
    }

    /* synthetic */ c(b r1, a r2) {
        this(r1);
    }

    public static b h() {
        return new b(null);
    }

    public int a() {
        return this.c;
    }

    public String b() {
        return this.b;
    }

    public InterfaceC2468c c() {
        WeakReference<InterfaceC2468c> r0 = this.g;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.get();
    }

    public CharSequence d() {
        return this.d;
    }

    public String e() {
        return this.f;
    }

    public int f() {
        return this.a;
    }

    public long g() {
        return this.e;
    }
}
