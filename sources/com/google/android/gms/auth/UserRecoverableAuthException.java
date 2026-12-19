package com.google.android.gms.auth;

import android.content.Intent;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepName;

/* JADX INFO: loaded from: classes2.dex */
@KeepName
public class UserRecoverableAuthException extends GoogleAuthException {

    @Nullable
    private final Intent zza;

    public UserRecoverableAuthException(@Nullable String r1, @Nullable Intent r2) {
        super(r1);
        this.zza = r2;
    }

    @Nullable
    public Intent getIntent() {
        Intent r0 = this.zza;
        if (r0 != null) goto L7;
        return null;
    L7:
        return new Intent(r0);
    }
}
