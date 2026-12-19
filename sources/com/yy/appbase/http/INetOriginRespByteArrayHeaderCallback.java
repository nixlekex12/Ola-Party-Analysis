package com.yy.appbase.http;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public interface INetOriginRespByteArrayHeaderCallback extends INetOriginRespByteArrayCallback {
    void onResponse(String r1, BaseResponseBean<byte[]> r2, int r3, Map<String, List<String>> r4);
}
