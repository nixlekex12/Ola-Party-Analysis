package com.zing.zalo.zalosdk.core.http;

/* JADX INFO: loaded from: classes10.dex */
public class HttpClientFactory {
    public HttpClientFactory() {
    }

    public HttpClientRequest newRequest(HttpClientRequest.Type r2, String r3) {
        return new HttpClientRequest(r2, r3);
    }
}
