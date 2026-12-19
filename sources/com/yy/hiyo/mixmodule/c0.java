package com.yy.hiyo.mixmodule;

/* JADX INFO: loaded from: classes8.dex */
public final class c0 {
    public static /* synthetic */ void a(long r0, boolean r2) {
        b(r0, r2);
    }

    private static /* synthetic */ void b(long r1, boolean r3) {
        if (r3 == false) goto L4;
        String r4 = "0";
    L5:
        com.yy.yylite.commonbase.hiido.i.I("OSS/total", r1, r4);
        return;
    L4:
        r4 = "1";
        goto L5
    }

    public static void c(final boolean r4, String r5, final long r6) {
        if (com.yy.appbase.account.b.n() > 0) goto L5;
        return;
    L5:
        com.yy.base.taskexecutor.u.q(new b0(r6, r4));
    }
}
