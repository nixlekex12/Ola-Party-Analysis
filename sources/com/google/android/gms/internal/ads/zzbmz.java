package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.internal.BaseGmsClient;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbmz extends com.google.android.gms.ads.internal.zzc {
    zzbmz(Context r8, Looper r9, BaseGmsClient.BaseConnectionCallbacks r10, BaseGmsClient.BaseOnConnectionFailedListener r11) {
        super(zzbyf.zza(r8), r9, 166, r10, r11, null);
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    @VisibleForTesting
    protected final /* synthetic */ IInterface createServiceInterface(IBinder r3) {
        if (r3 != null) goto L4;
        return null;
    L4:
        IInterface r0 = r3.queryLocalInterface("com.google.android.gms.ads.internal.httpcache.IHttpAssetsCacheService");
        if ((r0 instanceof zzbng) == false) goto L8;
        return (zzbng) r0;
    L8:
        return new zzbng(r3);
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    @VisibleForTesting
    protected final String getServiceDescriptor() {
        return "com.google.android.gms.ads.internal.httpcache.IHttpAssetsCacheService";
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    @VisibleForTesting
    protected final String getStartServiceAction() {
        return "com.google.android.gms.ads.service.HTTP";
    }

    public final zzbng zzp() throws DeadObjectException {
        return (zzbng) super.getService();
    }
}
