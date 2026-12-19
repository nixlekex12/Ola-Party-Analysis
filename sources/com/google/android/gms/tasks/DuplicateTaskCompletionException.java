package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class DuplicateTaskCompletionException extends IllegalStateException {
    private DuplicateTaskCompletionException(String r1, @Nullable Throwable r2) {
        super(r1, r2);
    }

    @NonNull
    public static IllegalStateException of(@NonNull Task<?> r3) {
        if (r3.isComplete() == false) goto L5;
        Exception r0 = r3.getException();
        if (r0 == null) goto L10;
        String r4 = "failure";
    L17:
        return new DuplicateTaskCompletionException("Complete with: ".concat(r4), r0);
    L10:
        if (r3.isSuccessful() == false) goto L13;
        r4 = "result ".concat(String.valueOf(r3.getResult()));
        goto L17
    L13:
        if (r3.isCanceled() == false) goto L15;
        r4 = "cancellation";
        goto L17
    L15:
        r4 = "unknown issue";
        goto L17
    L5:
        return new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
    }
}
