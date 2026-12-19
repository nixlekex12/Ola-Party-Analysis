package com.yy.hiyo.game.framework.bean;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes8.dex */
public class GameResultMsgBean {
    int a;
    String b;
    CharSequence c;
    String d;

    @Retention(RetentionPolicy.SOURCE)
    public @interface GameResultMsgType {
    }

    static /* synthetic */ class a {
    }

    public static final class b {
        private String a;
        private CharSequence b;
        private String c;
        private int d;

        private b() {
            this.d = 2;
        }

        /* synthetic */ b(a r1) {
            this();
        }

        static /* synthetic */ String a(b r0) {
            return r0.a;
        }

        static /* synthetic */ CharSequence b(b r0) {
            return r0.b;
        }

        static /* synthetic */ String c(b r0) {
            return r0.c;
        }

        static /* synthetic */ int d(b r0) {
            return r0.d;
        }

        public GameResultMsgBean e() {
            return new GameResultMsgBean(this, null);
        }

        public b f(CharSequence r1) {
            this.b = r1;
            return this;
        }

        public b g(String r1) {
            this.c = r1;
            return this;
        }

        public b h(String r1) {
            this.a = r1;
            return this;
        }

        public b i(int r1) {
            this.d = r1;
            return this;
        }
    }

    private GameResultMsgBean(b r2) {
        h(b.a(r2));
        f(b.b(r2));
        g(b.c(r2));
        i(b.d(r2));
    }

    /* synthetic */ GameResultMsgBean(b r1, a r2) {
        this(r1);
    }

    public static b e() {
        return new b(null);
    }

    public CharSequence a() {
        return this.c;
    }

    public String b() {
        return this.d;
    }

    public String c() {
        return this.b;
    }

    public int d() {
        return this.a;
    }

    public void f(CharSequence r1) {
        this.c = r1;
    }

    public void g(String r1) {
        this.d = r1;
    }

    public void h(String r1) {
        this.b = r1;
    }

    public void i(int r1) {
        this.a = r1;
    }
}
