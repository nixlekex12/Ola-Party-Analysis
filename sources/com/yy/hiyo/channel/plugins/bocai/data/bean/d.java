package com.yy.hiyo.channel.plugins.bocai.data.bean;

import net.ihago.money.api.spinach.Conf;

/* JADX INFO: loaded from: classes7.dex */
public class d {
    private int a;
    private int b;

    public d() {
    }

    public static d a(Conf r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        d r0 = new d();
        r0.e(r2.id.intValue());
        r0.f(r2.diamond.intValue());
        return r0;
    }

    public static d b(int r1, int r2) {
        d r0 = new d();
        r0.f(r1);
        r0.e(r2);
        return r0;
    }

    public int c() {
        return this.a;
    }

    public int d() {
        return this.b;
    }

    public void e(int r1) {
        this.a = r1;
    }

    public void f(int r1) {
        this.b = r1;
    }

    public String toString() {
        return "WealthConfigData{configId=" + this.a + ", diamond=" + this.b + '}';
    }
}
