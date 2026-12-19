package com.yy.hiidostatis.message.provider;

import com.yy.hiidostatis.provider.GlobalProvider;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public class j implements com.yy.hiidostatis.provider.d<com.yy.hiidostatis.message.i> {
    Map<String, com.yy.hiidostatis.message.i> a;

    public j() {
        this.a = new ConcurrentHashMap();
    }

    @Override // com.yy.hiidostatis.provider.d
    public /* bridge */ /* synthetic */ com.yy.hiidostatis.message.i a(com.yy.hiidostatis.provider.b r1) {
        return b(r1);
    }

    public synchronized com.yy.hiidostatis.message.i b(com.yy.hiidostatis.provider.b r3) {
        monitor-enter(this);
        com.yy.hiidostatis.message.i r0 = this.a.get(r3.c());     // Catch: Throwable -> L9
        if (r0 != null) goto L7;
        com.yy.hiidostatis.message.module.sessionreport.f r1 = new com.yy.hiidostatis.message.module.sessionreport.f(r3, (com.yy.hiidostatis.message.h) GlobalProvider.instance.get(com.yy.hiidostatis.message.h.class, r3));     // Catch: Throwable -> L9
        this.a.put(r3.c(), r1);     // Catch: Throwable -> L9
        r0 = r1;
    L7:
        monitor-exit(this);
        return r0;
    L9:
        th = move-exception;
        throw th;
    }
}
