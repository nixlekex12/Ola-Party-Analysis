package com.yy.hiidostatis.message.provider;

import com.yy.hiidostatis.provider.GlobalProvider;

/* JADX INFO: loaded from: classes5.dex */
public class b implements com.yy.hiidostatis.provider.d<com.yy.hiidostatis.inner.implementation.e> {
    private com.yy.hiidostatis.inner.implementation.e a;

    public b() {
    }

    @Override // com.yy.hiidostatis.provider.d
    public /* bridge */ /* synthetic */ com.yy.hiidostatis.inner.implementation.e a(com.yy.hiidostatis.provider.b r1) {
        return b(r1);
    }

    public com.yy.hiidostatis.inner.implementation.e b(com.yy.hiidostatis.provider.b r4) {
        com.yy.hiidostatis.inner.implementation.e r0 = this.a;
        if (r0 == null) goto L5;
        return r0;
    L5:
        monitor-enter(this);
        com.yy.hiidostatis.inner.implementation.e r1 = this.a;     // Catch: Throwable -> L13
        if (r1 == null) goto L10;
        monitor-exit(this);     // Catch: Throwable -> L13
        return r1;
    L10:
        com.yy.hiidostatis.message.c r2 = (com.yy.hiidostatis.message.c) GlobalProvider.instance.get(com.yy.hiidostatis.message.c.class, r4);     // Catch: Throwable -> L13
        com.yy.hiidostatis.inner.implementation.e r3 = new com.yy.hiidostatis.inner.implementation.e(r4.d(), r4.g(), r2);     // Catch: Throwable -> L13
        this.a = r3;     // Catch: Throwable -> L13
        monitor-exit(this);     // Catch: Throwable -> L13
        return r3;
    L13:
        th = move-exception;
        throw th;
    }
}
