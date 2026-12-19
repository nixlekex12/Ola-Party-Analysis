package com.yy.hiidostatis.message.provider;

import com.yy.hiidostatis.provider.GlobalProvider;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public class h implements com.yy.hiidostatis.provider.d<com.yy.hiidostatis.message.h> {
    private ConcurrentHashMap<String, com.yy.hiidostatis.message.h> a;

    public h() {
        this.a = new ConcurrentHashMap();
    }

    @Override // com.yy.hiidostatis.provider.d
    public /* bridge */ /* synthetic */ com.yy.hiidostatis.message.h a(com.yy.hiidostatis.provider.b r1) {
        return b(r1);
    }

    public com.yy.hiidostatis.message.h b(com.yy.hiidostatis.provider.b r3) {
        com.yy.hiidostatis.message.h r0 = this.a.get(r3.c());
        if (r0 == null) goto L5;
        return r0;
    L5:
        monitor-enter(this);
        com.yy.hiidostatis.message.h r1 = this.a.get(r3.c());     // Catch: Throwable -> L13
        if (r1 == null) goto L10;
        monitor-exit(this);     // Catch: Throwable -> L13
        return r1;
    L10:
        com.yy.hiidostatis.message.hiidoapi.a r2 = new com.yy.hiidostatis.message.hiidoapi.a(r3, (com.yy.hiidostatis.message.c) GlobalProvider.instance.get(com.yy.hiidostatis.message.c.class, r3));     // Catch: Throwable -> L13
        this.a.put(r3.c(), r2);     // Catch: Throwable -> L13
        monitor-exit(this);     // Catch: Throwable -> L13
        return r2;
    L13:
        th = move-exception;
        throw th;
    }
}
