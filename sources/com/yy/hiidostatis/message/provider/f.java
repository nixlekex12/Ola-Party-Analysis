package com.yy.hiidostatis.message.provider;

import com.yy.hiidostatis.provider.GlobalProvider;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public class f implements com.yy.hiidostatis.provider.d<com.yy.hiidostatis.message.f> {
    private ConcurrentHashMap<String, com.yy.hiidostatis.message.f> a;

    public f() {
        this.a = new ConcurrentHashMap();
    }

    @Override // com.yy.hiidostatis.provider.d
    public /* bridge */ /* synthetic */ com.yy.hiidostatis.message.f a(com.yy.hiidostatis.provider.b r1) {
        return b(r1);
    }

    public com.yy.hiidostatis.message.f b(com.yy.hiidostatis.provider.b r4) {
        com.yy.hiidostatis.message.f r0 = this.a.get(r4.c());
        if (r0 == null) goto L5;
        return r0;
    L5:
        monitor-enter(this);
        com.yy.hiidostatis.message.f r1 = this.a.get(r4.c());     // Catch: Throwable -> L13
        if (r1 == null) goto L10;
        monitor-exit(this);     // Catch: Throwable -> L13
        return r1;
    L10:
        com.yy.hiidostatis.inner.implementation.e r2 = (com.yy.hiidostatis.inner.implementation.e) GlobalProvider.instance.get(com.yy.hiidostatis.inner.implementation.e.class, r4);     // Catch: Throwable -> L13
        com.yy.hiidostatis.message.storage.a r3 = new com.yy.hiidostatis.message.storage.a(r4.d(), r2);     // Catch: Throwable -> L13
        this.a.put(r4.g(), r3);     // Catch: Throwable -> L13
        monitor-exit(this);     // Catch: Throwable -> L13
        return r3;
    L13:
        th = move-exception;
        throw th;
    }
}
