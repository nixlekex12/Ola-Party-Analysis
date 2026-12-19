package com.google.android.gms.auth.api.credentials;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class Credentials {
    public Credentials() {
    }

    @NonNull
    public static CredentialsClient getClient(@NonNull Activity r2) {
        return new CredentialsClient(r2, CredentialsOptions.DEFAULT);
    }

    @NonNull
    public static CredentialsClient getClient(@NonNull Activity r1, @NonNull CredentialsOptions r2) {
        return new CredentialsClient(r1, r2);
    }

    @NonNull
    public static CredentialsClient getClient(@NonNull Context r2) {
        return new CredentialsClient(r2, CredentialsOptions.DEFAULT);
    }

    @NonNull
    public static CredentialsClient getClient(@NonNull Context r1, @NonNull CredentialsOptions r2) {
        return new CredentialsClient(r1, r2);
    }
}
