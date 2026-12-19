package com.google.android.gms.auth.api.credentials;

import android.accounts.Account;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class IdentityProviders {
    private IdentityProviders() {
    }

    @Nullable
    public static final String getIdentityProviderForAccount(@NonNull Account r2) {
        Preconditions.checkNotNull(r2, "account cannot be null");
        if ("com.google".equals(r2.type) == false) goto L7;
        return "https://accounts.google.com";
    L7:
        if ("com.facebook.auth.login".equals(r2.type) == false) goto L10;
        return "https://www.facebook.com";
    L10:
        return null;
    }
}
