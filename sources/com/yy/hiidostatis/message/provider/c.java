package com.yy.hiidostatis.message.provider;

/* JADX INFO: loaded from: classes5.dex */
public class c implements com.yy.hiidostatis.provider.d<com.yy.hiidostatis.message.b> {
    private com.yy.hiidostatis.message.sender.b a;

    public c() {
    }

    @Override // com.yy.hiidostatis.provider.d
    public /* bridge */ /* synthetic */ com.yy.hiidostatis.message.b a(com.yy.hiidostatis.provider.b r1) {
        return b(r1);
    }

    public com.yy.hiidostatis.message.b b(com.yy.hiidostatis.provider.b r1) {
        com.yy.hiidostatis.message.sender.b r2 = this.a;
        if (r2 == null) goto L5;
        return r2;
    L5:
        monitor-enter(this);
        com.yy.hiidostatis.message.sender.b r3 = this.a;     // Catch: Throwable -> L13
        if (r3 == null) goto L10;
        monitor-exit(this);     // Catch: Throwable -> L13
        return r3;
    L10:
        com.yy.hiidostatis.message.sender.b r4 = new com.yy.hiidostatis.message.sender.b();     // Catch: Throwable -> L13
        this.a = r4;     // Catch: Throwable -> L13
        monitor-exit(this);     // Catch: Throwable -> L13
        return r4;
    L13:
        th = move-exception;
        throw th;
    }
}
