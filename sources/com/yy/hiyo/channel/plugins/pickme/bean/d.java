package com.yy.hiyo.channel.plugins.pickme.bean;

/* JADX INFO: loaded from: classes7.dex */
public class d {
    private long a;
    private long b;
    private int c;

    public d() {
    }

    public long a() {
        return this.b;
    }

    public int b() {
        return this.c;
    }

    public long c() {
        return this.a;
    }

    public void d(long r1) {
        this.b = r1;
    }

    public void e(int r1) {
        this.c = r1;
    }

    public void f(long r1) {
        this.a = r1;
    }

    public String toString() {
        return "PlayerInfo{uid=" + this.a + ", choosedUid=" + this.b + ", status=" + this.c + '}';
    }
}
