package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.internal.BaseGmsClient;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbwr extends com.google.android.gms.ads.internal.zzc {
    public zzbwr(Context r8, Looper r9, BaseGmsClient.BaseConnectionCallbacks r10, BaseGmsClient.BaseOnConnectionFailedListener r11) {
        super(zzbyf.zza(r8), r9, 8, r10, r11, null);
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    @VisibleForTesting
    protected final /* synthetic */ IInterface createServiceInterface(IBinder r3) {
        if (r3 != null) goto L4;
        return null;
    L4:
        IInterface r0 = r3.queryLocalInterface("com.google.android.gms.ads.internal.request.IAdRequestService");
        if ((r0 instanceof zzbxd) == false) goto L8;
        return (zzbxd) r0;
    L8:
        return new zzbxb(r3);
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    @VisibleForTesting
    protected final String getServiceDescriptor() {
        return "com.google.android.gms.ads.internal.request.IAdRequestService";
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    @VisibleForTesting
    protected final String getStartServiceAction() {
        return "com.google.android.gms.ads.service.START";
    }

    public final zzbxd zzp() throws DeadObjectException {
        return (zzbxd) super.getService();
    }
}
