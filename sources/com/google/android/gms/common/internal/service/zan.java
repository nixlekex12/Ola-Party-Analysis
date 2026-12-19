package com.google.android.gms.common.internal.service;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.internal.ConnectionCallbacks;
import com.google.android.gms.common.api.internal.OnConnectionFailedListener;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.TelemetryLoggingOptions;

/* JADX INFO: loaded from: classes2.dex */
final class zan extends Api.AbstractClientBuilder {
    zan() {
    }

    @Override // com.google.android.gms.common.api.Api.AbstractClientBuilder
    public final /* synthetic */ Api.Client buildClient(Context r8, Looper r9, ClientSettings r10, Object r11, ConnectionCallbacks r12, OnConnectionFailedListener r13) {
        return new zap(r8, r9, r10, (TelemetryLoggingOptions) r11, r12, r13);
    }
}
