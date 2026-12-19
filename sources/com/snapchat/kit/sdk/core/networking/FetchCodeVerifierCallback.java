package com.snapchat.kit.sdk.core.networking;

/* JADX INFO: loaded from: classes4.dex */
public interface FetchCodeVerifierCallback {
    void onCodeVerifierFetchFailed(Throwable r1);

    void onCodeVerifierFetchedSuccessfully(String r1);
}
