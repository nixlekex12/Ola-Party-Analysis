package com.yy.hiyo.channel.base.service;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c1 {
    public static boolean a(d1 r2) {
        return r2.ig(com.yy.appbase.account.b.n());
    }

    public static boolean b(d1 r2) {
        return r2.I8(com.yy.appbase.account.b.n());
    }

    public static boolean c(d1 r2) {
        return r2.G8(com.yy.appbase.account.b.n());
    }

    public static boolean d(d1 r0, long r1) {
        if (r0.H1(r1) != 15) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean e(d1 r0, long r1) {
        int r2 = r0.H1(r1);
        if (r2 != 10) goto L5;
    L8:
        return true;
    L5:
        if (r2 == 15) goto L8;
        return false;
    }
}
