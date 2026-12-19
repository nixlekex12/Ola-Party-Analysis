package com.snapchat.kit.sdk.login.networking;

import androidx.annotation.Nullable;
import com.snapchat.kit.sdk.login.models.UserDataResponse;

/* JADX INFO: loaded from: classes4.dex */
public interface FetchUserDataCallback extends SnapLoginClientCallback<UserDataResponse> {
    @Override // com.snapchat.kit.sdk.login.networking.SnapLoginClientCallback
    void onFailure(boolean r1, int r2);

    void onSuccess(@Nullable UserDataResponse r1);
}
