package com.yy.yylite.crash;

import android.app.Application;
import android.content.Context;
import com.yy.base.utils.p1;
import java.util.HashMap;

/* JADX INFO: loaded from: classes10.dex */
public class b {
    private static String a;

    private static synchronized String a(Context r2) {
        monitor-enter(b.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (a != null) goto L7;
        a = com.mcxiaoke.packer.helper.a.a(r2);     // Catch: Throwable -> L10
    L7:
        String r3 = a;     // Catch: Throwable -> L10
        monitor-exit(b.class);
        return r3;
    }

    public static void b(Context r2, String r3, String r4) {
        com.yy.sdk.crashreport.c.i r0 = new com.yy.sdk.crashreport.c.i();
        r0.d(r2);
        r0.b(r3);
        String r5 = a(r2);
        if (p1.E(r5) == false) goto L5;
        r5 = "official";
    L5:
        r0.c(r5);
        r0.g(r4);
        com.yy.sdk.crashreport.c.l(r0);
        HashMap r6 = new HashMap();
        r6.put("proc_name", com.yy.base.env.h.c((Application) r2) + "");
        r6.put("secu_hard", com.yy.base.env.h.b("yyshellv2"));
        com.yy.sdk.crashreport.c.s(r6);
    }
}
