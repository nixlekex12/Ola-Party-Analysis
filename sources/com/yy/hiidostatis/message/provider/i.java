package com.yy.hiidostatis.message.provider;

import com.yy.hiidostatis.provider.GlobalProvider;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class i implements com.yy.hiidostatis.provider.d<com.yy.hiidostatis.message.k> {
    private com.yy.hiidostatis.message.sender.e a;

    public i() {
    }

    @Override // com.yy.hiidostatis.provider.d
    public /* bridge */ /* synthetic */ com.yy.hiidostatis.message.k a(com.yy.hiidostatis.provider.b r1) {
        return b(r1);
    }

    public com.yy.hiidostatis.message.k b(com.yy.hiidostatis.provider.b r7) {
        if (this.a != null) goto L14;
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L6:
        if (this.a != null) goto L8;
        GlobalProvider r0 = GlobalProvider.instance;     // Catch: Throwable -> L10
        com.yy.hiidostatis.message.g r1 = (com.yy.hiidostatis.message.g) r0.get(com.yy.hiidostatis.message.g.class, r7);     // Catch: Throwable -> L10
        com.yy.hiidostatis.message.e r2 = (com.yy.hiidostatis.message.e) r0.get(com.yy.hiidostatis.message.e.class, r7);     // Catch: Throwable -> L10
        com.yy.hiidostatis.message.processor.c r3 = new com.yy.hiidostatis.message.processor.c();     // Catch: Throwable -> L10
        com.yy.hiidostatis.message.processor.b r4 = new com.yy.hiidostatis.message.processor.b();     // Catch: Throwable -> L10
        com.yy.hiidostatis.message.processor.a r5 = new com.yy.hiidostatis.message.processor.a();     // Catch: Throwable -> L10
        ArrayList r6 = new ArrayList();     // Catch: Throwable -> L10
        r6.add(r5);     // Catch: Throwable -> L10
        r6.add(r3);     // Catch: Throwable -> L10
        r6.add(r4);     // Catch: Throwable -> L10
        r6.add(r5);     // Catch: Throwable -> L10
        this.a = new com.yy.hiidostatis.message.sender.e(r1, r2, r6);     // Catch: Throwable -> L10
    L8:
        monitor-exit(this);     // Catch: Throwable -> L10
    L14:
        if (r7.p() == false) goto L17;
        this.a.c(r7);
    L17:
        return this.a;
    }
}
