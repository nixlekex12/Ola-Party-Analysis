package com.google.android.gms.auth;

import android.content.Intent;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class GooglePlayServicesAvailabilityException extends UserRecoverableAuthException {
    private final int zza;

    GooglePlayServicesAvailabilityException(int r1, @Nullable String r2, @Nullable Intent r3) {
        super(r2, r3);
        this.zza = r1;
    }

    public int getConnectionStatusCode() {
        return this.zza;
    }
}
