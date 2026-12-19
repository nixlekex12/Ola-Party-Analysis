package com.yy.appbase.http;

import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public interface IHttpRequestPreventDuplicater {
    <T> void httpReq(String r1, byte[] r2, Map<String, String> r3, int r4, INetRespCallback<T> r5, Map<String, String> r6, IHttpRequestSender r7);
}
