package com.google.firebase.installations;

import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.installations.local.PersistedInstallationEntry;

/* JADX INFO: loaded from: classes2.dex */
class GetAuthTokenListener implements StateListener {
    private final TaskCompletionSource<InstallationTokenResult> resultTaskCompletionSource;
    private final Utils utils;

    public GetAuthTokenListener(Utils r1, TaskCompletionSource<InstallationTokenResult> r2) {
        this.utils = r1;
        this.resultTaskCompletionSource = r2;
    }

    @Override // com.google.firebase.installations.StateListener
    public boolean onException(Exception r2) {
        this.resultTaskCompletionSource.trySetException(r2);
        return true;
    }

    @Override // com.google.firebase.installations.StateListener
    public boolean onStateReached(PersistedInstallationEntry r5) {
        if (r5.isRegistered() == true) goto L5;
        return false;
    L5:
        if (this.utils.isAuthTokenExpired(r5) == true) goto L10;
        this.resultTaskCompletionSource.setResult(InstallationTokenResult.builder().setToken(r5.getAuthToken()).setTokenExpirationTimestamp(r5.getExpiresInSecs()).setTokenCreationTimestamp(r5.getTokenCreationEpochInSecs()).build());
        return true;
    L10:
        return false;
    }
}
