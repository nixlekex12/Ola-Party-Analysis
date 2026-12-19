package com.huawei.hms.common.api;

import com.huawei.hms.support.api.client.Result;

/* JADX INFO: loaded from: classes4.dex */
public class Response<T extends Result> {
    protected T result;

    public Response() {
    }

    protected Response(T r1) {
        this.result = r1;
    }

    protected T getResult() {
        return this.result;
    }

    public void setResult(T r1) {
        this.result = r1;
    }
}
