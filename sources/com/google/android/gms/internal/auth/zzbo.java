package com.google.android.gms.internal.auth;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.auth.api.AuthProxy;
import com.google.android.gms.auth.api.AuthProxyOptions;
import com.google.android.gms.auth.api.proxy.ProxyClient;
import com.google.android.gms.auth.api.proxy.ProxyRequest;
import com.google.android.gms.auth.api.proxy.ProxyResponse;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbo extends GoogleApi implements ProxyClient {
    public zzbo(@NonNull Activity r3, @Nullable AuthProxyOptions r4) {
        Api<AuthProxyOptions> r0 = AuthProxy.API;
        if (r4 != null) goto L5;
        r4 = AuthProxyOptions.zza;
    L5:
        super(r3, r0, r4, GoogleApi.Settings.DEFAULT_SETTINGS);
    }

    public zzbo(@NonNull Context r3, @Nullable AuthProxyOptions r4) {
        Api<AuthProxyOptions> r0 = AuthProxy.API;
        if (r4 != null) goto L5;
        r4 = AuthProxyOptions.zza;
    L5:
        super(r3, r0, r4, GoogleApi.Settings.DEFAULT_SETTINGS);
    }

    @Override // com.google.android.gms.auth.api.proxy.ProxyClient
    public final Task<String> getSpatulaHeader() {
        return doRead(TaskApiCall.builder().run(new zzbk(this)).setMethodKey(1520).build());
    }

    @Override // com.google.android.gms.auth.api.proxy.ProxyClient
    public final Task<ProxyResponse> performProxyRequest(@NonNull final ProxyRequest r3) {
        return doWrite(TaskApiCall.builder().run(new zzbl(this, r3)).setMethodKey(1518).build());
    }
}
