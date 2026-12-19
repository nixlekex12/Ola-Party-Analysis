package com.google.android.gms.auth.api;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.ShowFirstParty;

/* JADX INFO: loaded from: classes2.dex */
@ShowFirstParty
@KeepForSdk
public final class AuthProxyOptions implements Api.ApiOptions.Optional {

    @NonNull
    public static final AuthProxyOptions zza = null;
    private final Bundle zzb;

    static {
        zza = new AuthProxyOptions(new Bundle(), null);
    }

    /* synthetic */ AuthProxyOptions(Bundle r1, zzb r2) {
        this.zzb = r1;
    }

    public final boolean equals(@Nullable Object r2) {
        if (r2 != this) goto L6;
        return true;
    L6:
        if ((r2 instanceof AuthProxyOptions) == true) goto L10;
        return false;
    L10:
        return Objects.checkBundlesEquality(this.zzb, ((AuthProxyOptions) r2).zzb);
    }

    public final int hashCode() {
        return Objects.hashCode(new Object[]{this.zzb});
    }

    @NonNull
    public final Bundle zza() {
        return new Bundle(this.zzb);
    }
}
