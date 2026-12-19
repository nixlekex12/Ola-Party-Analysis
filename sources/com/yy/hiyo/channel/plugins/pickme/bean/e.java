package com.yy.hiyo.channel.plugins.pickme.bean;

import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class e {
    private List<d> a;
    private int b;
    private List<d> c;

    public e() {
    }

    public List<d> a() {
        return this.c;
    }

    public List<d> b() {
        return this.a;
    }

    public void c(List<d> r1) {
        this.c = r1;
    }

    public void d(List<d> r1) {
        this.a = r1;
    }

    public void e(int r1) {
        this.b = r1;
    }

    public String toString() {
        return "PublishResultInfo{publishPlayers=" + this.a + ", randomNumber=" + this.b + ", matchSuccessPlayers=" + this.c + '}';
    }
}
