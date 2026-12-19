package com.yy.hiidostatis.message.processor;

import com.yy.hiidostatis.message.d;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class c implements d {
    public c() {
    }

    @Override // com.yy.hiidostatis.message.d
    public com.yy.hiidostatis.message.bean.a a(com.yy.hiidostatis.message.bean.a r2) {
        if (r2.f() == false) goto L9;
        return r2;
    L9:
        System.currentTimeMillis();     // Catch: IOException -> L7
        byte[] r0 = com.hiido.snappy.a.a(r2.b());     // Catch: IOException -> L7
        r2.g(r0);     // Catch: IOException -> L7
        r2.h(r0.length);     // Catch: IOException -> L7
        return r2;
    L7:
        return null;
    }
}
