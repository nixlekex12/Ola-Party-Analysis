package com.yy.hiidostatis.message.provider;

/* JADX INFO: loaded from: classes5.dex */
public class a implements com.yy.hiidostatis.provider.d<com.yy.hiidostatis.message.a> {
    private com.yy.hiidostatis.message.a a;

    public a() {
    }

    @Override // com.yy.hiidostatis.provider.d
    public /* bridge */ /* synthetic */ com.yy.hiidostatis.message.a a(com.yy.hiidostatis.provider.b r1) {
        return b(r1);
    }

    public com.yy.hiidostatis.message.a b(com.yy.hiidostatis.provider.b r2) {
        com.yy.hiidostatis.message.a r0 = this.a;
        if (r0 == null) goto L5;
        return r0;
    L5:
        monitor-enter(this);
        com.yy.hiidostatis.message.a r1 = this.a;     // Catch: Throwable -> L13
        if (r1 == null) goto L10;
        monitor-exit(this);     // Catch: Throwable -> L13
        return r1;
    L10:
        com.yy.hiidostatis.message.sender.a r3 = new com.yy.hiidostatis.message.sender.a(r2.d());     // Catch: Throwable -> L13
        this.a = r3;     // Catch: Throwable -> L13
        monitor-exit(this);     // Catch: Throwable -> L13
        return r3;
    L13:
        th = move-exception;
        throw th;
    }
}
