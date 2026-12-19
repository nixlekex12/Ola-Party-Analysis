package com.google.android.gms.signin;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.signin.internal.SignInClientImpl;

/* JADX INFO: loaded from: classes3.dex */
final class zab extends Api.AbstractClientBuilder {
    zab() {
    }

    @Override // com.google.android.gms.common.api.Api.AbstractClientBuilder
    public final /* bridge */ /* synthetic */ Api.Client buildClient(Context r1, Looper r2, ClientSettings r3, Object r4, GoogleApiClient.ConnectionCallbacks r5, GoogleApiClient.OnConnectionFailedListener r6) {
        zac r7 = (zac) r4;
        int r8 = SignInClientImpl.zaa;
        throw null;
    }
}
