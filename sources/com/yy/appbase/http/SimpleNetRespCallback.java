package com.yy.appbase.http;

import com.hiyo.grace.v1;
import com.yy.base.logger.m;

/* JADX INFO: loaded from: classes5.dex */
public class SimpleNetRespCallback<T> implements INetRespCallback<T> {
    private final String subTag;

    public SimpleNetRespCallback(String r1) {
        this.subTag = r1;
    }

    @Override // com.yy.appbase.http.INetRespCallback
    public /* synthetic */ long getCacheEffectiveTime() {
        return f.a(this);
    }

    @Override // com.yy.appbase.http.INetRespCallback
    public /* synthetic */ v1 getRetryStrategy() {
        return f.b(this);
    }

    @Override // com.yy.appbase.http.INetRespCallback
    public /* synthetic */ boolean needToken() {
        return f.c(this);
    }

    @Override // com.yy.appbase.http.INetRespCallback
    public void onError(com.hiyo.grace.g r4, Exception r5, int r6) {
        if (r4 != null) goto L5;
    L7:
        String r1 = "SimpleNetRespCallback_" + this.subTag;
        Object[] r0 = new Object[1];
        if (r4 == null) goto L10;
        Object r7 = r4.request();
    L11:
        r0[0] = r7;
        m.c(r1, "onError request: %s", r5, r0);
        return;
    L10:
        r7 = "null";
        goto L11
    L5:
        if ((r4 instanceof DefaultNullCall) == false) goto L7;
        m.c("SimpleNetRespCallback_" + this.subTag, "onError:%s!", r5, new Object[]{((DefaultNullCall) r4).getUrl()});
    }

    @Override // com.yy.appbase.http.INetRespCallback
    public void onResponse(String r1, BaseResponseBean<T> r2, int r3) {
    }
}
