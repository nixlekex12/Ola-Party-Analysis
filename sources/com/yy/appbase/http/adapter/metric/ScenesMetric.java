package com.yy.appbase.http.adapter.metric;

/* JADX INFO: loaded from: classes5.dex */
public interface ScenesMetric {
    void onCancel(String r1, String r2, long r3);

    void onError(String r1, String r2, long r3, Exception r5);

    void onSuccess(String r1, String r2, long r3);
}
