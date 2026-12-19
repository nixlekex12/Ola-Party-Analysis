package com.yy.hiidostatis.message.provider;

import com.yy.hiidostatis.provider.GlobalProvider;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public class k implements com.yy.hiidostatis.provider.d<com.yy.hiidostatis.message.j> {
    Map<String, com.yy.hiidostatis.message.j> a;

    public k() {
        this.a = new ConcurrentHashMap();
    }

    @Override // com.yy.hiidostatis.provider.d
    public /* bridge */ /* synthetic */ com.yy.hiidostatis.message.j a(com.yy.hiidostatis.provider.b r1) {
        return b(r1);
    }

    public com.yy.hiidostatis.message.j b(com.yy.hiidostatis.provider.b r3) {
        com.yy.hiidostatis.message.j r0 = this.a.get(r3.c());
        if (r0 != null) goto L6;
        com.yy.hiidostatis.message.module.sessionreport.g r1 = new com.yy.hiidostatis.message.module.sessionreport.g((com.yy.hiidostatis.message.i) GlobalProvider.instance.get(com.yy.hiidostatis.message.i.class, r3));
        this.a.put(r3.c(), r1);
        return r1;
    L6:
        return r0;
    }
}
