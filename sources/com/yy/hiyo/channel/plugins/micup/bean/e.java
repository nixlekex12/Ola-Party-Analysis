package com.yy.hiyo.channel.plugins.micup.bean;

/* JADX INFO: loaded from: classes7.dex */
public class e {
    private int a;
    private int b;
    private f c;
    private long d;
    private PlayerInfo e;
    private int f;
    private int g;

    public e() {
    }

    public PlayerInfo a() {
        return this.e;
    }

    public int b() {
        return this.a;
    }

    public int c() {
        return this.g;
    }

    public int d() {
        return this.f;
    }

    public f e() {
        return this.c;
    }

    public int f() {
        return this.b;
    }

    public long g() {
        return this.d;
    }

    public void h(PlayerInfo r1) {
        this.e = r1;
    }

    public void i(int r1) {
        this.a = r1;
    }

    public void j(int r1) {
        this.g = r1;
    }

    public void k(int r1) {
        this.f = r1;
    }

    public void l(f r1) {
        this.c = r1;
    }

    public void m(int r1) {
        this.b = r1;
    }

    public void n(long r1) {
        this.d = r1;
    }

    public String toString() {
        return "RoundInfo{round=" + this.a + ", totalRound=" + this.b + ", songInfo=" + this.c + ", uid=" + this.d + ", playerInfo=" + this.e + ", songIdentifyState=" + this.f + ", roundState=" + this.g + '}';
    }
}
