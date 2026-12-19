package com.yy.hiyo.channel.component.profile.profilecard.base;

/* JADX INFO: loaded from: classes6.dex */
public class u {
    private long a;

    public u() {
    }

    public long a() {
        return this.a;
    }

    public boolean b() {
        if ((this.a & 4) <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean c() {
        if ((this.a & 8) <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean d() {
        if ((this.a & 16) <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean e() {
        if ((this.a & 32) <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    public void f(long r1) {
        this.a = r1;
    }
}
