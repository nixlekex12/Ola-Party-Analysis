package com.google.android.gms.auth.api;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.auth.api.proxy.ProxyApi;
import com.google.android.gms.auth.api.proxy.ProxyClient;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.internal.auth.zzbo;
import com.google.android.gms.internal.auth.zzbt;

/* JADX INFO: loaded from: classes2.dex */
@ShowFirstParty
@KeepForSdk
public final class AuthProxy {

    @NonNull
    @ShowFirstParty
    @KeepForSdk
    public static final Api<AuthProxyOptions> API = null;

    @NonNull
    @ShowFirstParty
    @KeepForSdk
    public static final ProxyApi ProxyApi = null;

    @NonNull
    public static final Api.ClientKey zza = null;
    private static final Api.AbstractClientBuilder zzb = null;

    static {
        Api.ClientKey r0 = new Api.ClientKey();
        zza = r0;
        zza r1 = new zza();
        zzb = r1;
        API = new Api("Auth.PROXY_API", r1, r0);
        ProxyApi = new zzbt();
    }

    public AuthProxy() {
    }

    @NonNull
    @KeepForSdk
    public static ProxyClient getClient(@NonNull Activity r1, @Nullable AuthProxyOptions r2) {
        return new zzbo(r1, r2);
    }

    @NonNull
    @KeepForSdk
    public static ProxyClient getClient(@NonNull Context r1, @Nullable AuthProxyOptions r2) {
        return new zzbo(r1, r2);
    }
}
