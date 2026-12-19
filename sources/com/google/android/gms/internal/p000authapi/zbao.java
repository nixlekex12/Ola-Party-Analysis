package com.google.android.gms.internal.p000authapi;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.auth.api.identity.zbc;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.internal.ConnectionCallbacks;
import com.google.android.gms.common.api.internal.OnConnectionFailedListener;
import com.google.android.gms.common.internal.ClientSettings;

/* JADX INFO: loaded from: classes3.dex */
final class zbao extends Api.AbstractClientBuilder {
    zbao() {
    }

    @Override // com.google.android.gms.common.api.Api.AbstractClientBuilder
    public final /* synthetic */ Api.Client buildClient(Context r8, Looper r9, ClientSettings r10, Object r11, ConnectionCallbacks r12, OnConnectionFailedListener r13) {
        return new zbw(r8, r9, (zbc) r11, r10, r12, r13);
    }
}
