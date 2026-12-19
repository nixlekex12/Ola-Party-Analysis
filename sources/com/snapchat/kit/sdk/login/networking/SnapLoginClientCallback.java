package com.snapchat.kit.sdk.login.networking;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public interface SnapLoginClientCallback<T> {
    void onFailure(boolean r1, int r2);

    void onSuccess(@Nullable T r1);
}
