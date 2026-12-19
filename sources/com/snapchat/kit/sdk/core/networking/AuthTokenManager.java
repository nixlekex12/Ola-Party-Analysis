package com.snapchat.kit.sdk.core.networking;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public interface AuthTokenManager {
    void clearToken();

    @Nullable
    String getAccessToken();

    boolean hasAccessToScope(@NonNull String r1);

    boolean isUserLoggedIn();

    void refreshAccessToken(RefreshAccessTokenResult r1);

    void startTokenGrant();
}
