package com.alibaba.sdk.android.oss.network;

import java.io.InputStream;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes.dex */
public class NetworkProgressHelper {
    public NetworkProgressHelper() {
    }

    public static ProgressTouchableRequestBody addProgressRequestBody(InputStream r7, long r8, String r10, ExecutionContext r11) {
        return new ProgressTouchableRequestBody(r7, r8, r10, r11);
    }

    public static OkHttpClient addProgressResponseListener(OkHttpClient r1, final ExecutionContext r2) {
        return r1.newBuilder().addNetworkInterceptor(new AnonymousClass1(r2)).build();
    }
}
