package com.google.android.gms.location;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.internal.ConnectionCallbacks;
import com.google.android.gms.common.api.internal.OnConnectionFailedListener;
import com.google.android.gms.common.internal.ClientSettings;

/* JADX INFO: loaded from: classes3.dex */
final class zza extends Api.AbstractClientBuilder {
    zza() {
    }

    @Override // com.google.android.gms.common.api.Api.AbstractClientBuilder
    public final /* bridge */ /* synthetic */ Api.Client buildClient(Context r8, Looper r9, ClientSettings r10, Object r11, ConnectionCallbacks r12, OnConnectionFailedListener r13) {
        Api.ApiOptions.NoOptions r14 = (Api.ApiOptions.NoOptions) r11;
        return new com.google.android.gms.internal.location.zzbe(r8, r9, r10, r12, r13, "activity_recognition");
    }
}
