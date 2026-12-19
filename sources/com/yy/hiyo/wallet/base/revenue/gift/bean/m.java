package com.yy.hiyo.wallet.base.revenue.gift.bean;

import net.ihago.active.api.activity.Platform;
import net.ihago.active.api.activity.RecvUserType;

/* JADX INFO: loaded from: classes9.dex */
public class m {
    private int a;
    private long b;
    private String c;
    private int d;
    private int e;

    static /* synthetic */ class a {
    }

    public static final class b {
        private int a;
        private long b;
        private String c;
        private int d;
        private int e;

        private b() {
            this.c = "";
        }

        /* synthetic */ b(a r1) {
            this();
        }

        static /* synthetic */ int a(b r0) {
            return r0.a;
        }

        static /* synthetic */ long b(b r2) {
            return r2.b;
        }

        static /* synthetic */ String c(b r0) {
            return r0.c;
        }

        static /* synthetic */ int d(b r0) {
            return r0.d;
        }

        static /* synthetic */ int e(b r0) {
            return r0.e;
        }

        public m f() {
            return new m(this);
        }

        public b g(int r1) {
            this.a = r1;
            return this;
        }

        public b h(int r1) {
            this.d = r1;
            return this;
        }

        public b i(long r1) {
            this.b = r1;
            return this;
        }

        public b j(int r1) {
            this.e = r1;
            return this;
        }

        public b k(String r1) {
            this.c = r1;
            return this;
        }
    }

    public interface c {
        public static final int a = 0;
        public static final int b = 0;

        static {
            a = Platform.Android.getValue();
            b = Platform.Ios.getValue();
        }
    }

    public interface d {
        public static final int a = 0;
        public static final int b = 0;
        public static final int c = 0;

        static {
            a = RecvUserType.NoUser.getValue();
            b = RecvUserType.Friend.getValue();
            c = RecvUserType.Attention.getValue();
        }
    }

    public m(b r3) {
        this.c = "";
        this.a = b.a(r3);
        this.b = b.b(r3);
        this.c = b.c(r3);
        this.d = b.d(r3);
        this.e = b.e(r3);
    }

    public static b f() {
        return new b(null);
    }

    public int a() {
        return this.a;
    }

    public int b() {
        return this.d;
    }

    public long c() {
        return this.b;
    }

    public int d() {
        return this.e;
    }

    public String e() {
        return this.c;
    }

    public String toString() {
        return String.format("{giftType=%s\nreceiveUid=%s\ntoken=%s\nignorePlatform=%s\nrecvType=%s", new Object[]{Integer.valueOf(this.a), Long.valueOf(this.b), this.c, Integer.valueOf(this.d), Integer.valueOf(this.e)});
    }
}
