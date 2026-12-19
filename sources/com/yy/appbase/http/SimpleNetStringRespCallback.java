package com.yy.appbase.http;

import com.hiyo.grace.v1;
import com.yy.base.logger.m;

/* JADX INFO: loaded from: classes5.dex */
public class SimpleNetStringRespCallback implements INetOriginRespStringCallback {
    private String mSubTag;

    public SimpleNetStringRespCallback(String r1) {
        this.mSubTag = r1;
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
    public void onError(com.hiyo.grace.g r2, Exception r3, int r4) {
        m.c("SimpleNetStringRespCallback_" + this.mSubTag, "onError", r3, new Object[0]);
    }

    @Override // com.yy.appbase.http.INetRespCallback
    public void onResponse(String r1, BaseResponseBean<String> r2, int r3) {
    }
}
