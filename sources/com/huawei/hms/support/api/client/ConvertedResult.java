package com.huawei.hms.support.api.client;

import com.huawei.hms.support.api.client.Result;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ConvertedResult<R extends Result> {
    public ConvertedResult() {
    }

    public abstract <S extends Result> ConvertedResult<S> convertResult(ResultConvert<? super R, ? extends S> r1);

    public abstract void finalExec(ResultCallbacks<? super R> r1);
}
