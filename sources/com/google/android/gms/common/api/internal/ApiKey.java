package com.google.android.gms.common.api.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Api.ApiOptions;
import com.google.android.gms.common.internal.Objects;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public final class ApiKey<O extends Api.ApiOptions> {
    private final int zaa;
    private final Api zab;

    @Nullable
    private final Api.ApiOptions zac;

    @Nullable
    private final String zad;

    private ApiKey(Api r3, @Nullable Api.ApiOptions r4, @Nullable String r5) {
        this.zab = r3;
        this.zac = r4;
        this.zad = r5;
        this.zaa = Objects.hashCode(new Object[]{r3, r4, r5});
    }

    @NonNull
    @KeepForSdk
    public static <O extends Api.ApiOptions> ApiKey<O> getSharedApiKey(@NonNull Api<O> r1, @Nullable O r2, @Nullable String r3) {
        return new ApiKey(r1, r2, r3);
    }

    public final boolean equals(@Nullable Object r5) {
        if (r5 != null) goto L6;
        return false;
    L6:
        if (r5 != this) goto L9;
        return true;
    L9:
        if ((r5 instanceof ApiKey) == true) goto L11;
        return false;
    L11:
        ApiKey r6 = (ApiKey) r5;
        if (Objects.equal(this.zab, r6.zab) == true) goto L14;
    L18:
        return false;
    L14:
        if (Objects.equal(this.zac, r6.zac) == false) goto L18;
        if (Objects.equal(this.zad, r6.zad) == false) goto L18;
        return true;
    }

    public final int hashCode() {
        return this.zaa;
    }

    @NonNull
    public final String zaa() {
        return this.zab.zad();
    }
}
