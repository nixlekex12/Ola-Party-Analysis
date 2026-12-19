package com.google.android.gms.common.api;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class ApiException extends Exception {

    @NonNull
    @Deprecated
    protected final Status mStatus;

    public ApiException(@NonNull Status r4) {
        int r0 = r4.getStatusCode();
        if (r4.getStatusMessage() == null) goto L5;
        String r1 = r4.getStatusMessage();
    L6:
        super(r0 + ": " + r1);
        this.mStatus = r4;
        return;
    L5:
        r1 = "";
        goto L6
    }

    @NonNull
    public Status getStatus() {
        return this.mStatus;
    }

    public int getStatusCode() {
        return this.mStatus.getStatusCode();
    }

    @Nullable
    @Deprecated
    public String getStatusMessage() {
        return this.mStatus.getStatusMessage();
    }
}
