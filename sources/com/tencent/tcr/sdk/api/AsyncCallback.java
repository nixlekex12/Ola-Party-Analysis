package com.tencent.tcr.sdk.api;

/* JADX INFO: loaded from: classes4.dex */
public interface AsyncCallback<T> {
    void onFailure(int r1, String r2);

    void onSuccess(T r1);
}
