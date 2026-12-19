package com.google.android.gms.auth.api.identity;

import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.HasApiKey;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes2.dex */
public interface CredentialSavingClient extends HasApiKey<zbh> {
    @NonNull
    Status getStatusFromIntent(@Nullable Intent r1);

    @NonNull
    Task<SaveAccountLinkingTokenResult> saveAccountLinkingToken(@NonNull SaveAccountLinkingTokenRequest r1);

    @NonNull
    Task<SavePasswordResult> savePassword(@NonNull SavePasswordRequest r1);
}
