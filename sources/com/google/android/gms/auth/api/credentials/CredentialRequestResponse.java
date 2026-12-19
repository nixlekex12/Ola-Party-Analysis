package com.google.android.gms.auth.api.credentials;

import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Response;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class CredentialRequestResponse extends Response<CredentialRequestResult> {
    public CredentialRequestResponse() {
    }

    @Nullable
    public Credential getCredential() {
        return getResult().getCredential();
    }
}
