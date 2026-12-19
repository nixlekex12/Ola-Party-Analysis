package com.snapchat.kit.sdk.core.networking;

/* JADX INFO: loaded from: classes4.dex */
public interface RefreshAccessTokenResult {
    void onRefreshAccessTokenFailure(RefreshAccessTokenResultError r1);

    void onRefreshAccessTokenSuccess(String r1);
}
