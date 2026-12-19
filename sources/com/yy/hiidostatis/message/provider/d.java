package com.yy.hiidostatis.message.provider;

/* JADX INFO: loaded from: classes5.dex */
public class d implements com.yy.hiidostatis.provider.d<com.yy.hiidostatis.message.c> {
    public com.yy.hiidostatis.message.c a;

    public d() {
    }

    @Override // com.yy.hiidostatis.provider.d
    public /* bridge */ /* synthetic */ com.yy.hiidostatis.message.c a(com.yy.hiidostatis.provider.b r1) {
        return b(r1);
    }

    public com.yy.hiidostatis.message.c b(com.yy.hiidostatis.provider.b r2) {
        com.yy.hiidostatis.message.c r0 = this.a;
        if (r0 == null) goto L5;
        return r0;
    L5:
        monitor-enter(this);
        com.yy.hiidostatis.message.c r1 = this.a;     // Catch: Throwable -> L13
        if (r1 == null) goto L10;
        monitor-exit(this);     // Catch: Throwable -> L13
        return r1;
    L10:
        com.yy.hiidostatis.message.monitor.a r3 = new com.yy.hiidostatis.message.monitor.a(r2);     // Catch: Throwable -> L13
        this.a = r3;     // Catch: Throwable -> L13
        monitor-exit(this);     // Catch: Throwable -> L13
        return r3;
    L13:
        th = move-exception;
        throw th;
    }
}
