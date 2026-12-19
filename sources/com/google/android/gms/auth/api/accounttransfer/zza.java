package com.google.android.gms.auth.api.accounttransfer;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.internal.auth.zzap;

/* JADX INFO: loaded from: classes2.dex */
final class zza extends Api.AbstractClientBuilder {
    zza() {
    }

    @Override // com.google.android.gms.common.api.Api.AbstractClientBuilder
    public final /* synthetic */ Api.Client buildClient(Context r8, Looper r9, ClientSettings r10, Object r11, GoogleApiClient.ConnectionCallbacks r12, GoogleApiClient.OnConnectionFailedListener r13) {
        return new zzap(r8, r9, r10, (zzr) r11, r12, r13);
    }
}
