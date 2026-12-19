package com.yy.hiidostatis.message.provider;

import com.yy.hiidostatis.provider.GlobalProvider;

/* JADX INFO: loaded from: classes5.dex */
public class e implements com.yy.hiidostatis.provider.d<com.yy.hiidostatis.message.e> {
    private com.yy.hiidostatis.message.e a;

    public e() {
    }

    @Override // com.yy.hiidostatis.provider.d
    public /* bridge */ /* synthetic */ com.yy.hiidostatis.message.e a(com.yy.hiidostatis.provider.b r1) {
        return b(r1);
    }

    public com.yy.hiidostatis.message.e b(com.yy.hiidostatis.provider.b r4) {
        com.yy.hiidostatis.message.e r0 = this.a;
        if (r0 == null) goto L5;
        return r0;
    L5:
        monitor-enter(this);
        com.yy.hiidostatis.message.e r1 = this.a;     // Catch: Throwable -> L13
        if (r1 == null) goto L10;
        monitor-exit(this);     // Catch: Throwable -> L13
        return r1;
    L10:
        GlobalProvider r2 = GlobalProvider.instance;     // Catch: Throwable -> L13
        com.yy.hiidostatis.message.sender.d r3 = new com.yy.hiidostatis.message.sender.d((com.yy.hiidostatis.message.b) r2.get(com.yy.hiidostatis.message.b.class, r4), (com.yy.hiidostatis.message.a) r2.get(com.yy.hiidostatis.message.a.class, r4), r4.s());     // Catch: Throwable -> L13
        this.a = r3;     // Catch: Throwable -> L13
        monitor-exit(this);     // Catch: Throwable -> L13
        return r3;
    L13:
        th = move-exception;
        throw th;
    }
}
