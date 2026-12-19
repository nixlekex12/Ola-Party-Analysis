package com.yy.hiidostatis.provider;

import com.yy.hiidostatis.message.e;
import com.yy.hiidostatis.message.f;
import com.yy.hiidostatis.message.g;
import com.yy.hiidostatis.message.h;
import com.yy.hiidostatis.message.provider.i;
import com.yy.hiidostatis.message.provider.j;
import com.yy.hiidostatis.message.provider.k;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    private static boolean a;

    static {
    }

    public static synchronized void a() {
        monitor-enter(a.class);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (a == false) goto L8;
        monitor-exit(a.class);
        return;
    L8:
        GlobalProvider r1 = GlobalProvider.instance;     // Catch: Throwable -> L11
        r1.registerProvider(g.class, new com.yy.hiidostatis.message.provider.g());     // Catch: Throwable -> L11
        r1.registerProvider(e.class, new com.yy.hiidostatis.message.provider.e());     // Catch: Throwable -> L11
        r1.registerProvider(com.yy.hiidostatis.inner.implementation.e.class, new com.yy.hiidostatis.message.provider.b());     // Catch: Throwable -> L11
        r1.registerProvider("SEND_MODULE_TASK", new i());     // Catch: Throwable -> L11
        r1.registerProvider(com.yy.hiidostatis.message.b.class, new com.yy.hiidostatis.message.provider.c());     // Catch: Throwable -> L11
        r1.registerProvider(h.class, new com.yy.hiidostatis.message.provider.h());     // Catch: Throwable -> L11
        r1.registerProvider(f.class, new com.yy.hiidostatis.message.provider.f());     // Catch: Throwable -> L11
        r1.registerProvider(com.yy.hiidostatis.message.c.class, new com.yy.hiidostatis.message.provider.d());     // Catch: Throwable -> L11
        r1.registerProvider(com.yy.hiidostatis.message.i.class, new j());     // Catch: Throwable -> L11
        r1.registerProvider(com.yy.hiidostatis.message.j.class, new k());     // Catch: Throwable -> L11
        r1.registerProvider(com.yy.hiidostatis.message.a.class, new com.yy.hiidostatis.message.provider.a());     // Catch: Throwable -> L11
        a = true;     // Catch: Throwable -> L11
        monitor-exit(a.class);
    }
}
