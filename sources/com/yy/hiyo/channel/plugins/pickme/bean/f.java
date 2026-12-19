package com.yy.hiyo.channel.plugins.pickme.bean;

import java.util.List;
import net.ihago.room.srv.makefriend.CPData;

/* JADX INFO: loaded from: classes7.dex */
public class f {
    private boolean a;
    private int b;
    private List<d> c;
    private List<CPData> d;
    private boolean e;

    public f() {
    }

    public List<CPData> a() {
        return this.d;
    }

    public List<d> b() {
        return this.c;
    }

    public int c() {
        return this.b;
    }

    public boolean d() {
        return this.e;
    }

    public boolean e() {
        return this.a;
    }

    public void f(List<CPData> r1) {
        this.d = r1;
    }

    public void g(boolean r1) {
        this.e = r1;
    }

    public void h(List<d> r1) {
        this.c = r1;
    }

    public void i(int r1) {
        this.b = r1;
    }

    public void j(boolean r1) {
        this.a = r1;
    }

    public String toString() {
        return "RoundInfo{roundStatus=" + this.b + ", playerList=" + this.c + ", isNewPickMe=" + this.e + '}';
    }
}
