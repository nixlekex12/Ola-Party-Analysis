package com.yy.hiidostatis.message.provider;

import com.yy.hiidostatis.provider.GlobalProvider;

/* JADX INFO: loaded from: classes5.dex */
public class g implements com.yy.hiidostatis.provider.d<com.yy.hiidostatis.message.g> {
    private com.yy.hiidostatis.message.g a;

    public g() {
    }

    @Override // com.yy.hiidostatis.provider.d
    public /* bridge */ /* synthetic */ com.yy.hiidostatis.message.g a(com.yy.hiidostatis.provider.b r1) {
        return b(r1);
    }

    public com.yy.hiidostatis.message.g b(com.yy.hiidostatis.provider.b r5) {
        com.yy.hiidostatis.message.g r0 = this.a;
        if (r0 == null) goto L5;
        return r0;
    L5:
        monitor-enter(this);
        com.yy.hiidostatis.message.g r1 = this.a;     // Catch: Throwable -> L13
        if (r1 == null) goto L10;
        monitor-exit(this);     // Catch: Throwable -> L13
        return r1;
    L10:
        GlobalProvider r2 = GlobalProvider.instance;     // Catch: Throwable -> L13
        com.yy.hiidostatis.inner.implementation.e r3 = (com.yy.hiidostatis.inner.implementation.e) r2.get(com.yy.hiidostatis.inner.implementation.e.class, r5);     // Catch: Throwable -> L13
        com.yy.hiidostatis.message.c r4 = (com.yy.hiidostatis.message.c) r2.get(com.yy.hiidostatis.message.c.class, r5);     // Catch: Throwable -> L13
        com.yy.hiidostatis.message.storage.b r6 = new com.yy.hiidostatis.message.storage.b(r5.d(), r5, r3, r4);     // Catch: Throwable -> L13
        this.a = r6;     // Catch: Throwable -> L13
        monitor-exit(this);     // Catch: Throwable -> L13
        return r6;
    L13:
        th = move-exception;
        throw th;
    }
}
