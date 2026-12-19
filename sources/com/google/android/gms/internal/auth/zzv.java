package com.google.android.gms.internal.auth;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.internal.ConnectionCallbacks;
import com.google.android.gms.common.api.internal.OnConnectionFailedListener;
import com.google.android.gms.common.internal.ClientSettings;

/* JADX INFO: loaded from: classes3.dex */
final class zzv extends Api.AbstractClientBuilder {
    zzv() {
    }

    @Override // com.google.android.gms.common.api.Api.AbstractClientBuilder
    public final /* synthetic */ Api.Client buildClient(Context r7, Looper r8, ClientSettings r9, Object r10, ConnectionCallbacks r11, OnConnectionFailedListener r12) {
        Api.ApiOptions.NoOptions r13 = (Api.ApiOptions.NoOptions) r10;
        return new zzi(r7, r8, r9, r11, r12);
    }
}
