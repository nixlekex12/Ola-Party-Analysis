package com.google.android.gms.auth;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class GoogleAuthException extends Exception {
    public GoogleAuthException() {
    }

    public GoogleAuthException(@Nullable String r1) {
        super(r1);
    }

    public GoogleAuthException(@Nullable String r1, @NonNull Throwable r2) {
        super(r1, r2);
    }

    public GoogleAuthException(@NonNull Throwable r1) {
        super(r1);
    }
}
