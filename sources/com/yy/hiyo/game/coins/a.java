package com.yy.hiyo.game.coins;

import java.util.Map;
import net.ihago.act.api.goldcoingame.UserResultInfo;

/* JADX INFO: loaded from: classes8.dex */
public class a {
    private int a;
    private long b;
    private long c;
    private C1824a d;
    private long e;
    private boolean f;
    private int g;
    private Map<Long, UserResultInfo> h;

    /* JADX INFO: renamed from: com.yy.hiyo.game.coins.a$a, reason: collision with other inner class name */
    public static class C1824a {
        private boolean a;
        private int b;
        private int c;
        private int d;

        public C1824a() {
        }

        public int a() {
            return this.d;
        }

        public int b() {
            return this.b;
        }

        public int c() {
            return this.c;
        }

        public C1824a d(int r1) {
            this.d = r1;
            return this;
        }

        public C1824a e(boolean r1) {
            this.a = r1;
            return this;
        }

        public C1824a f(int r1) {
            this.b = r1;
            return this;
        }

        public C1824a g(int r1) {
            this.c = r1;
            return this;
        }

        public String toString() {
            return "SystemAward{done=" + this.a + ", times=" + this.b + ", total=" + this.c + ", coins=" + this.d + '}';
        }
    }

    public a() {
    }

    public long a() {
        return this.c;
    }

    public long b() {
        return this.b;
    }

    public int c() {
        return this.a;
    }

    public long d() {
        return this.e;
    }

    public Map<Long, UserResultInfo> e() {
        return this.h;
    }

    public int f() {
        return this.g;
    }

    public a g(long r1) {
        this.c = r1;
        return this;
    }

    public a h(long r1) {
        this.b = r1;
        return this;
    }

    public a i(boolean r1) {
        this.f = r1;
        return this;
    }

    public a j(int r1) {
        this.a = r1;
        return this;
    }

    public a k(long r1) {
        this.e = r1;
        return this;
    }

    public void l(Map<Long, UserResultInfo> r1) {
        this.h = r1;
    }

    public a m(int r1) {
        this.g = r1;
        return this;
    }

    public a n(C1824a r1) {
        this.d = r1;
        return this;
    }

    public String toString() {
        return "GameCoinResult{gameResult=" + this.a + ", currentCoins=" + this.b + ", changeCoins=" + this.c + ", systemAward=" + this.d.toString() + ", logAward=" + this.e + ", isFirstCoinGame=" + this.f + ", state=" + this.g + '}';
    }
}
