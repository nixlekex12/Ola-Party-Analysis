package com.google.android.gms.auth.api.signin;

import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.OptionalPendingResult;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes2.dex */
public interface GoogleSignInApi {
    @NonNull
    Intent getSignInIntent(@NonNull GoogleApiClient r1);

    @Nullable
    GoogleSignInResult getSignInResultFromIntent(@NonNull Intent r1);

    @NonNull
    PendingResult<Status> revokeAccess(@NonNull GoogleApiClient r1);

    @NonNull
    PendingResult<Status> signOut(@NonNull GoogleApiClient r1);

    @NonNull
    OptionalPendingResult<GoogleSignInResult> silentSignIn(@NonNull GoogleApiClient r1);
}
