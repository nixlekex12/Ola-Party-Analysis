package com.google.android.gms.internal.p000authapi;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.auth.api.Auth;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.GmsClient;

/* JADX INFO: loaded from: classes3.dex */
public final class zbo extends GmsClient {
    private final Auth.AuthCredentialsOptions zba;

    public zbo(Context r8, Looper r9, ClientSettings r10, Auth.AuthCredentialsOptions r11, GoogleApiClient.ConnectionCallbacks r12, GoogleApiClient.OnConnectionFailedListener r13) {
        super(r8, r9, 68, r10, r12, r13);
        if (r11 != null) goto L5;
        r11 = Auth.AuthCredentialsOptions.zba;
    L5:
        Auth.AuthCredentialsOptions.Builder r14 = new Auth.AuthCredentialsOptions.Builder(r11);
        r14.zba(zbbj.zba());
        this.zba = new Auth.AuthCredentialsOptions(r14);
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    protected final /* synthetic */ IInterface createServiceInterface(IBinder r3) {
        if (r3 != null) goto L4;
        return null;
    L4:
        IInterface r0 = r3.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        if ((r0 instanceof zbt) == false) goto L8;
        return (zbt) r0;
    L8:
        return new zbt(r3);
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    protected final Bundle getGetServiceRequestExtraArgs() {
        return this.zba.zba();
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient, com.google.android.gms.common.api.Api.Client
    public final int getMinApkVersion() {
        return 12800000;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    protected final String getServiceDescriptor() {
        return "com.google.android.gms.auth.api.credentials.internal.ICredentialsService";
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    protected final String getStartServiceAction() {
        return "com.google.android.gms.auth.api.credentials.service.START";
    }

    final Auth.AuthCredentialsOptions zba() {
        return this.zba;
    }
}
