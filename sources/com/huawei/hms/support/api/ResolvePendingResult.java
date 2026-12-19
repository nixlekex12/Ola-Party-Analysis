package com.huawei.hms.support.api;

import com.huawei.hms.core.aidl.IMessageEntity;
import com.huawei.hms.support.api.client.ApiClient;
import com.huawei.hms.support.api.client.Result;
import com.huawei.hms.support.api.client.Status;

/* JADX INFO: loaded from: classes4.dex */
public class ResolvePendingResult<T extends IMessageEntity> extends PendingResultImpl<ResolveResult<T>, T> {
    protected ResolvePendingResult(ApiClient r1, String r2, IMessageEntity r3, Class<T> r4) {
        super(r1, r2, r3, r4);
    }

    public static <R extends IMessageEntity> ResolvePendingResult<R> build(ApiClient r1, String r2, IMessageEntity r3, Class<R> r4) {
        return new ResolvePendingResult(r1, r2, r3, r4);
    }

    public T get() {
        return (T) await().getValue();
    }

    @Override // com.huawei.hms.support.api.PendingResultImpl
    public ResolveResult<T> onComplete(T r3) {
        ResolveResult<T> r0 = new ResolveResult(r3);
        r0.setStatus(new Status(0));
        return r0;
    }

    @Override // com.huawei.hms.support.api.PendingResultImpl
    public /* bridge */ /* synthetic */ Result onComplete(IMessageEntity r1) {
        return onComplete(r1);
    }
}
