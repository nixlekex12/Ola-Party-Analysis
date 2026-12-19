package com.google.android.gms.auth.api.credentials;

import android.app.PendingIntent;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public interface CredentialsApi {
    @NonNull
    PendingResult<Status> delete(@NonNull GoogleApiClient r1, @NonNull Credential r2);

    @NonNull
    PendingResult<Status> disableAutoSignIn(@NonNull GoogleApiClient r1);

    @NonNull
    PendingIntent getHintPickerIntent(@NonNull GoogleApiClient r1, @NonNull HintRequest r2);

    @NonNull
    PendingResult<CredentialRequestResult> request(@NonNull GoogleApiClient r1, @NonNull CredentialRequest r2);

    @NonNull
    PendingResult<Status> save(@NonNull GoogleApiClient r1, @NonNull Credential r2);
}
