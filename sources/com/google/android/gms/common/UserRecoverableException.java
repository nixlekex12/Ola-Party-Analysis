package com.google.android.gms.common;

import android.content.Intent;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public class UserRecoverableException extends Exception {
    private final Intent zza;

    public UserRecoverableException(@NonNull String r1, @NonNull Intent r2) {
        super(r1);
        this.zza = r2;
    }

    @NonNull
    public Intent getIntent() {
        return new Intent(this.zza);
    }
}
