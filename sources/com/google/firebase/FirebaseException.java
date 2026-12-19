package com.google.firebase;

import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
public class FirebaseException extends Exception {
    @Deprecated
    protected FirebaseException() {
    }

    public FirebaseException(@NonNull String r2) {
        Preconditions.checkNotEmpty(r2, "Detail message must not be empty");
        super(r2);
    }

    public FirebaseException(@NonNull String r2, @NonNull Throwable r3) {
        Preconditions.checkNotEmpty(r2, "Detail message must not be empty");
        super(r2, r3);
    }
}
