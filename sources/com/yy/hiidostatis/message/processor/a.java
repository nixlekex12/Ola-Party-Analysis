package com.yy.hiidostatis.message.processor;

import com.yy.hiidostatis.message.d;

/* JADX INFO: loaded from: classes5.dex */
public class a implements d {
    public a() {
    }

    @Override // com.yy.hiidostatis.message.d
    public com.yy.hiidostatis.message.bean.a a(com.yy.hiidostatis.message.bean.a r7) {
        com.yy.hiidostatis.inner.util.log.c.m(r7, "id:%s \n urlParams:%s \n content:%s \n", new Object[]{r7.d(), r7.e(), new String(r7.b(), "utf-8")});     // Catch: Throwable -> L4
    L3:
        return r7;
    }
}
