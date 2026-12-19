package com.yy.hiyo.loginrequest;

import com.yy.hiyo.login.account.n;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class c implements Runnable {
    public final /* synthetic */ i a;
    public final /* synthetic */ n b;

    public /* synthetic */ c(i r1, n r2) {
        this.a = r1;
        this.b = r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d.d(this.a, this.b);
    }
}
