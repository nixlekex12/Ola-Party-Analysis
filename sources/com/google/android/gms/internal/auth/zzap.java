package com.google.android.gms.internal.auth;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.GmsClient;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
public final class zzap extends GmsClient {
    private final Bundle zze;

    public zzap(Context r8, Looper r9, ClientSettings r10, com.google.android.gms.auth.api.accounttransfer.zzr r11, GoogleApiClient.ConnectionCallbacks r12, GoogleApiClient.OnConnectionFailedListener r13) {
        super(r8, r9, TJ.FLAG_FORCESSE3, r10, r12, r13);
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
        IInterface r0 = r3.queryLocalInterface("com.google.android.gms.auth.api.accounttransfer.internal.IAccountTransferService");
        if ((r0 instanceof zzau) == false) goto L8;
        return (zzau) r0;
    L8:
        return new zzau(r3);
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
        return "com.google.android.gms.auth.api.accounttransfer.internal.IAccountTransferService";
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    protected final String getStartServiceAction() {
        return "com.google.android.gms.auth.api.accounttransfer.service.START";
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    public final boolean usesClientTelemetry() {
        return true;
    }
}
