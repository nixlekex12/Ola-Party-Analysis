package com.google.android.gms.internal.auth;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.text.TextUtils;
import com.google.android.gms.auth.api.AuthProxy;
import com.google.android.gms.auth.api.AuthProxyOptions;
import com.google.android.gms.common.api.internal.ConnectionCallbacks;
import com.google.android.gms.common.api.internal.OnConnectionFailedListener;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.GmsClient;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbe extends GmsClient {
    private final Bundle zze;

    public zzbe(Context r8, Looper r9, ClientSettings r10, AuthProxyOptions r11, ConnectionCallbacks r12, OnConnectionFailedListener r13) {
        super(r8, r9, 16, r10, r12, r13);
        if (r11 != null) goto L5;
        Bundle r14 = new Bundle();
    L6:
        this.zze = r14;
        return;
    L5:
        r14 = r11.zza();
        goto L6
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    protected final /* synthetic */ IInterface createServiceInterface(IBinder r3) {
        if (r3 != null) goto L4;
        return null;
    L4:
        IInterface r0 = r3.queryLocalInterface("com.google.android.gms.auth.api.internal.IAuthService");
        if ((r0 instanceof zzbh) == false) goto L8;
        return (zzbh) r0;
    L8:
        return new zzbh(r3);
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    protected final Bundle getGetServiceRequestExtraArgs() {
        return this.zze;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient, com.google.android.gms.common.api.Api.Client
    public final int getMinApkVersion() {
        return 12451000;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    protected final String getServiceDescriptor() {
        return "com.google.android.gms.auth.api.internal.IAuthService";
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    protected final String getStartServiceAction() {
        return "com.google.android.gms.auth.service.START";
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient, com.google.android.gms.common.api.Api.Client
    public final boolean requiresSignIn() {
        ClientSettings r0 = getClientSettings();
        if (TextUtils.isEmpty(r0.getAccountName()) == false) goto L5;
        return false;
    L5:
        if (r0.getApplicableScopes(AuthProxy.API).isEmpty() == true) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    public final boolean usesClientTelemetry() {
        return true;
    }
}
