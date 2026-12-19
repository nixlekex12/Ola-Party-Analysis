package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.internal.BaseGmsClient;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbwu extends BaseGmsClient {
    public zzbwu(Context r9, Looper r10, BaseGmsClient.BaseConnectionCallbacks r11, BaseGmsClient.BaseOnConnectionFailedListener r12) {
        Context r0 = r9.getApplicationContext();
        if (r0 == null) goto L5;
        Context r2 = r0;
    L6:
        super(r2, r10, 8, r11, r12, null);
        return;
    L5:
        r2 = r9;
        goto L6
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    @VisibleForTesting
    protected final /* synthetic */ IInterface createServiceInterface(IBinder r3) {
        if (r3 != null) goto L4;
        return null;
    L4:
        IInterface r0 = r3.queryLocalInterface("com.google.android.gms.ads.internal.request.IAdsService");
        if ((r0 instanceof zzbxh) == false) goto L8;
        return (zzbxh) r0;
    L8:
        return new zzbxf(r3);
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    @VisibleForTesting
    protected final String getServiceDescriptor() {
        return "com.google.android.gms.ads.internal.request.IAdsService";
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    @VisibleForTesting
    protected final String getStartServiceAction() {
        return "com.google.android.gms.ads.service.ADS";
    }

    public final zzbxh zzp() throws DeadObjectException {
        return (zzbxh) super.getService();
    }
}
