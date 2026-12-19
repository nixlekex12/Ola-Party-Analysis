package com.yy.hiyo.wallet.moneyreport;

/* JADX INFO: loaded from: classes9.dex */
public final class a {
    private long a;
    private long b;

    public a() {
    }

    public boolean a() {
        if (this.b > 0) goto L5;
    L8:
        return true;
    L5:
        if ((System.currentTimeMillis() - this.a) >= this.b) goto L8;
        return false;
    }

    public final void b(long r1) {
        this.b = r1;
    }

    public final void c(long r1) {
        this.a = r1;
    }
}
