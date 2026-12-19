package com.google.firebase.remoteconfig;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class FirebaseRemoteConfigServerException extends FirebaseRemoteConfigException {
    private final int httpStatusCode;

    public FirebaseRemoteConfigServerException(int r1, @NonNull String r2) {
        super(r2);
        this.httpStatusCode = r1;
    }

    public FirebaseRemoteConfigServerException(int r1, @NonNull String r2, @Nullable Throwable r3) {
        super(r2, r3);
        this.httpStatusCode = r1;
    }

    public int getHttpStatusCode() {
        return this.httpStatusCode;
    }
}
