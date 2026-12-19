package com.google.android.gms.common.internal.service;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Api;

/* JADX INFO: loaded from: classes2.dex */
public final class Common {

    @NonNull
    @KeepForSdk
    public static final Api<Api.ApiOptions.NoOptions> API = null;

    @NonNull
    @KeepForSdk
    public static final Api.ClientKey<zah> CLIENT_KEY = null;
    public static final zae zaa = null;
    private static final Api.AbstractClientBuilder zab = null;

    static {
        Api.ClientKey<zah> r0 = new Api.ClientKey();
        CLIENT_KEY = r0;
        zab r1 = new zab();
        zab = r1;
        API = new Api("Common.API", r1, r0);
        zaa = new zae();
    }

    public Common() {
    }
}
