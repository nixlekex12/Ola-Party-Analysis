package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.android.gms.common.util.ArrayUtils;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbcx extends com.google.android.gms.ads.internal.zzc {
    zzbcx(Context r8, Looper r9, BaseGmsClient.BaseConnectionCallbacks r10, BaseGmsClient.BaseOnConnectionFailedListener r11) {
        super(zzbyf.zza(r8), r9, 123, r10, r11, null);
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    @VisibleForTesting
    protected final /* synthetic */ IInterface createServiceInterface(IBinder r3) {
        if (r3 != null) goto L4;
        return null;
    L4:
        IInterface r0 = r3.queryLocalInterface("com.google.android.gms.ads.internal.cache.ICacheService");
        if ((r0 instanceof zzbda) == false) goto L8;
        return (zzbda) r0;
    L8:
        return new zzbda(r3);
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    public final Feature[] getApiFeatures() {
        return com.google.android.gms.ads.zzg.zzb;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    @VisibleForTesting
    protected final String getServiceDescriptor() {
        return "com.google.android.gms.ads.internal.cache.ICacheService";
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    @VisibleForTesting
    protected final String getStartServiceAction() {
        return "com.google.android.gms.ads.service.CACHE";
    }

    public final boolean zzp() {
        Feature[] r0 = getAvailableFeatures();
        zzbeg r1 = zzbep.zzbR;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == true) goto L5;
        return false;
    L5:
        if (ArrayUtils.contains(r0, com.google.android.gms.ads.zzg.zza) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public final zzbda zzq() throws DeadObjectException {
        return (zzbda) super.getService();
    }
}
