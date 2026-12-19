package com.snapchat.kit.sdk;

import androidx.annotation.NonNull;
import com.snapchat.kit.sdk.core.networking.FetchCodeVerifierCallback;

/* JADX INFO: loaded from: classes4.dex */
public interface ConnectFromSnapchatHandler {
    void fetchCodeVerifier(@NonNull String r1, @NonNull FetchCodeVerifierCallback r2);

    boolean needsLoginRedirect();
}
