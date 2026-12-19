package com.yy.hiyo.loginrequest;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b implements Runnable {
    public final /* synthetic */ i a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ b(i r1, String r2, String r3, String r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d.e(this.a, this.b, this.c, this.d);
    }
}
