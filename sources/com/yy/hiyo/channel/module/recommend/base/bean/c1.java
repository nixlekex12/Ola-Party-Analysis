package com.yy.hiyo.channel.module.recommend.base.bean;

/* JADX INFO: loaded from: classes7.dex */
public class c1 {
    boolean a;
    String b;
    boolean c;
    boolean d;

    public c1() {
    }

    public String a() {
        return this.b;
    }

    public boolean b() {
        return this.c;
    }

    public boolean c() {
        return this.a;
    }

    public boolean d(boolean r2, String r3, boolean r4, boolean r5) {
        if (this.a == r2) goto L5;
    L11:
        return false;
    L5:
        if (com.yy.base.utils.r.k(this.b, r3) == false) goto L11;
        if (this.c != r4) goto L11;
        if (this.d != r5) goto L11;
        return true;
    }

    public void e(boolean r1) {
        this.c = r1;
    }

    public void f(boolean r1) {
        this.d = r1;
    }

    public void g(boolean r1) {
        this.a = r1;
    }

    public void h(String r1) {
        this.b = r1;
    }

    public String toString() {
        return "RoomCreatePermitBean{permit=" + this.a + ", roomid='" + this.b + "', canCreateMulti=" + this.c + ", canUseVideo=" + this.d + '}';
    }
}
