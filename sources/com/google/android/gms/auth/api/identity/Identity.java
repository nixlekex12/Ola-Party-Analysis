package com.google.android.gms.auth.api.identity;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.p000authapi.zbaq;
import com.google.android.gms.internal.p000authapi.zbaw;
import com.google.android.gms.internal.p000authapi.zbbg;

/* JADX INFO: loaded from: classes2.dex */
public final class Identity {
    private Identity() {
    }

    @NonNull
    public static AuthorizationClient getAuthorizationClient(@NonNull Activity r3) {
        return new zbaq((Activity) Preconditions.checkNotNull(r3), new zbb(null).zbb());
    }

    @NonNull
    public static AuthorizationClient getAuthorizationClient(@NonNull Context r3) {
        return new zbaq((Context) Preconditions.checkNotNull(r3), new zbb(null).zbb());
    }

    @NonNull
    public static CredentialSavingClient getCredentialSavingClient(@NonNull Activity r2) {
        return new zbaw((Activity) Preconditions.checkNotNull(r2), new zbh());
    }

    @NonNull
    public static CredentialSavingClient getCredentialSavingClient(@NonNull Context r2) {
        return new zbaw((Context) Preconditions.checkNotNull(r2), new zbh());
    }

    @NonNull
    public static SignInClient getSignInClient(@NonNull Activity r2) {
        return new zbbg((Activity) Preconditions.checkNotNull(r2), new zbu());
    }

    @NonNull
    public static SignInClient getSignInClient(@NonNull Context r2) {
        return new zbbg((Context) Preconditions.checkNotNull(r2), new zbu());
    }
}
