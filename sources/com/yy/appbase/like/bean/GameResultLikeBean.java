package com.yy.appbase.like.bean;

import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class GameResultLikeBean {
    String id;
    long ltype;
    long tuid;

    static /* synthetic */ class a {
    }

    public static final class b {
        private long a;
        private long b;
        private String c;

        private b() {
        }

        /* synthetic */ b(a r1) {
            this();
        }

        static /* synthetic */ long a(b r2) {
            return r2.a;
        }

        static /* synthetic */ long b(b r0, long r1) {
            r0.a = r1;
            return r1;
        }

        static /* synthetic */ long c(b r2) {
            return r2.b;
        }

        static /* synthetic */ long d(b r0, long r1) {
            r0.b = r1;
            return r1;
        }

        static /* synthetic */ String e(b r0) {
            return r0.c;
        }

        static /* synthetic */ String f(b r0, String r1) {
            r0.c = r1;
            return r1;
        }

        public GameResultLikeBean g() {
            return new GameResultLikeBean(this, null);
        }

        public b h(String r1) {
            this.c = r1;
            return this;
        }

        public b i(long r1) {
            this.b = r1;
            return this;
        }

        public b j(long r1) {
            this.a = r1;
            return this;
        }
    }

    private GameResultLikeBean(b r3) {
        setTuid(b.a(r3));
        setLtype(b.c(r3));
        setId(b.e(r3));
    }

    /* synthetic */ GameResultLikeBean(b r1, a r2) {
        this(r1);
    }

    public static b newBuilder() {
        return new b(null);
    }

    public static b newBuilder(GameResultLikeBean r3) {
        b r0 = new b(null);
        b.b(r0, r3.getTuid());
        b.d(r0, r3.getLtype());
        b.f(r0, r3.getId());
        return r0;
    }

    public String getId() {
        return this.id;
    }

    public long getLtype() {
        return this.ltype;
    }

    public long getTuid() {
        return this.tuid;
    }

    public void setId(String r1) {
        this.id = r1;
    }

    public void setLtype(long r1) {
        this.ltype = r1;
    }

    public void setTuid(long r1) {
        this.tuid = r1;
    }
}
