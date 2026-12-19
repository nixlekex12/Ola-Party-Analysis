package com.google.android.gms.internal.p000authapi;

import android.app.PendingIntent;
import com.google.android.gms.auth.api.Auth;
import com.google.android.gms.auth.api.credentials.Credential;
import com.google.android.gms.auth.api.credentials.CredentialRequest;
import com.google.android.gms.auth.api.credentials.CredentialRequestResult;
import com.google.android.gms.auth.api.credentials.CredentialsApi;
import com.google.android.gms.auth.api.credentials.HintRequest;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
public final class zbl implements CredentialsApi {
    public zbl() {
    }

    @Override // com.google.android.gms.auth.api.credentials.CredentialsApi
    public final PendingResult<Status> delete(GoogleApiClient r2, Credential r3) {
        Preconditions.checkNotNull(r2, "client must not be null");
        Preconditions.checkNotNull(r3, "credential must not be null");
        return r2.execute(new zbi(this, r2, r3));
    }

    @Override // com.google.android.gms.auth.api.credentials.CredentialsApi
    public final PendingResult<Status> disableAutoSignIn(GoogleApiClient r2) {
        Preconditions.checkNotNull(r2, "client must not be null");
        return r2.execute(new zbj(this, r2));
    }

    @Override // com.google.android.gms.auth.api.credentials.CredentialsApi
    public final PendingIntent getHintPickerIntent(GoogleApiClient r3, HintRequest r4) {
        Preconditions.checkNotNull(r3, "client must not be null");
        Preconditions.checkNotNull(r4, "request must not be null");
        Auth.AuthCredentialsOptions r0 = ((zbo) r3.getClient(Auth.zba)).zba();
        return zbn.zba(r3.getContext(), r0, r4, r0.zbd());
    }

    @Override // com.google.android.gms.auth.api.credentials.CredentialsApi
    public final PendingResult<CredentialRequestResult> request(GoogleApiClient r2, CredentialRequest r3) {
        Preconditions.checkNotNull(r2, "client must not be null");
        Preconditions.checkNotNull(r3, "request must not be null");
        return r2.enqueue(new zbg(this, r2, r3));
    }

    @Override // com.google.android.gms.auth.api.credentials.CredentialsApi
    public final PendingResult<Status> save(GoogleApiClient r2, Credential r3) {
        Preconditions.checkNotNull(r2, "client must not be null");
        Preconditions.checkNotNull(r3, "credential must not be null");
        return r2.execute(new zbh(this, r2, r3));
    }
}
