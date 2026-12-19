package com.google.android.gms.common;

import android.content.Intent;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public class GooglePlayServicesRepairableException extends UserRecoverableException {
    private final int zza;

    public GooglePlayServicesRepairableException(int r1, @NonNull String r2, @NonNull Intent r3) {
        super(r2, r3);
        this.zza = r1;
    }

    public int getConnectionStatusCode() {
        return this.zza;
    }
}
