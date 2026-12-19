package com.google.android.gms.auth.api.identity;

import android.app.PendingIntent;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.HasApiKey;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes2.dex */
public interface SignInClient extends HasApiKey<zbu> {
    @NonNull
    Task<BeginSignInResult> beginSignIn(@NonNull BeginSignInRequest r1);

    @NonNull
    String getPhoneNumberFromIntent(@Nullable Intent r1) throws ApiException;

    @NonNull
    Task<PendingIntent> getPhoneNumberHintIntent(@NonNull GetPhoneNumberHintIntentRequest r1);

    @NonNull
    SignInCredential getSignInCredentialFromIntent(@Nullable Intent r1) throws ApiException;

    @NonNull
    Task<PendingIntent> getSignInIntent(@NonNull GetSignInIntentRequest r1);

    @NonNull
    Task<Void> signOut();
}
