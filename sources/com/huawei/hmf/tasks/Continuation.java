package com.huawei.hmf.tasks;

/* JADX INFO: loaded from: classes4.dex */
public interface Continuation<TResult, TContinuationResult> {
    TContinuationResult then(Task<TResult> r1) throws Exception;
}
