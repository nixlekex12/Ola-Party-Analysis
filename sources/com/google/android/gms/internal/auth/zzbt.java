package com.google.android.gms.internal.auth;

import com.google.android.gms.auth.api.proxy.ProxyApi;
import com.google.android.gms.auth.api.proxy.ProxyRequest;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbt implements ProxyApi {
    public zzbt() {
    }

    @Override // com.google.android.gms.auth.api.proxy.ProxyApi
    public final PendingResult<ProxyApi.SpatulaHeaderResult> getSpatulaHeader(GoogleApiClient r2) {
        Preconditions.checkNotNull(r2);
        return r2.execute(new zzbs(this, r2));
    }

    @Override // com.google.android.gms.auth.api.proxy.ProxyApi
    public final PendingResult<ProxyApi.ProxyResult> performProxyRequest(GoogleApiClient r2, ProxyRequest r3) {
        Preconditions.checkNotNull(r2);
        Preconditions.checkNotNull(r3);
        return r2.execute(new zzbq(this, r2, r3));
    }
}
