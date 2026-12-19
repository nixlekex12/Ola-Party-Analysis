package com.google.android.gms.common.moduleinstall.internal;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.internal.ConnectionCallbacks;
import com.google.android.gms.common.api.internal.OnConnectionFailedListener;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.GmsClient;

/* JADX INFO: loaded from: classes2.dex */
public final class zaz extends GmsClient {
    protected zaz(Context r8, Looper r9, ClientSettings r10, ConnectionCallbacks r11, OnConnectionFailedListener r12) {
        super(r8, r9, 308, r10, r11, r12);
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    @Nullable
    protected final /* synthetic */ IInterface createServiceInterface(IBinder r3) {
        if (r3 != null) goto L4;
        return null;
    L4:
        IInterface r0 = r3.queryLocalInterface("com.google.android.gms.common.moduleinstall.internal.IModuleInstallService");
        if ((r0 instanceof zaf) == false) goto L8;
        return (zaf) r0;
    L8:
        return new zaf(r3);
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    public final Feature[] getApiFeatures() {
        return com.google.android.gms.internal.base.zav.zab;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient, com.google.android.gms.common.api.Api.Client
    public final int getMinApkVersion() {
        return 17895000;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    @NonNull
    protected final String getServiceDescriptor() {
        return "com.google.android.gms.common.moduleinstall.internal.IModuleInstallService";
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    @NonNull
    protected final String getStartServiceAction() {
        return "com.google.android.gms.chimera.container.moduleinstall.ModuleInstallService.START";
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    protected final boolean getUseDynamicLookup() {
        return true;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    public final boolean usesClientTelemetry() {
        return true;
    }
}
