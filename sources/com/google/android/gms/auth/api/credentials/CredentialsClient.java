package com.google.android.gms.auth.api.credentials;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.auth.api.Auth;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.internal.ApiExceptionMapper;
import com.google.android.gms.common.internal.PendingResultUtil;
import com.google.android.gms.internal.p000authapi.zbn;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class CredentialsClient extends GoogleApi<Auth.AuthCredentialsOptions> {
    CredentialsClient(@NonNull Activity r3, @NonNull Auth.AuthCredentialsOptions r4) {
        super(r3, Auth.CREDENTIALS_API, r4, new ApiExceptionMapper());
    }

    CredentialsClient(@NonNull Context r4, @NonNull Auth.AuthCredentialsOptions r5) {
        super(r4, Auth.CREDENTIALS_API, r5, new GoogleApi.Settings.Builder().setMapper(new ApiExceptionMapper()).build());
    }

    @NonNull
    @Deprecated
    public Task<Void> delete(@NonNull Credential r3) {
        return PendingResultUtil.toVoidTask(Auth.CredentialsApi.delete(asGoogleApiClient(), r3));
    }

    @NonNull
    @Deprecated
    public Task<Void> disableAutoSignIn() {
        return PendingResultUtil.toVoidTask(Auth.CredentialsApi.disableAutoSignIn(asGoogleApiClient()));
    }

    @NonNull
    @Deprecated
    public PendingIntent getHintPickerIntent(@NonNull HintRequest r4) {
        return zbn.zba(getApplicationContext(), getApiOptions(), r4, getApiOptions().zbd());
    }

    @NonNull
    @Deprecated
    public Task<CredentialRequestResponse> request(@NonNull CredentialRequest r3) {
        return PendingResultUtil.toResponseTask(Auth.CredentialsApi.request(asGoogleApiClient(), r3), new CredentialRequestResponse());
    }

    @NonNull
    @Deprecated
    public Task<Void> save(@NonNull Credential r3) {
        return PendingResultUtil.toVoidTask(Auth.CredentialsApi.save(asGoogleApiClient(), r3));
    }
}
