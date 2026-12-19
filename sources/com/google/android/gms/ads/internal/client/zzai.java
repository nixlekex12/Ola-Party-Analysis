package com.google.android.gms.ads.internal.client;

import android.content.Context;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.h5.OnH5AdsEventListener;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzbml;
import com.google.android.gms.internal.ads.zzbmu;
import com.google.android.gms.internal.ads.zzbmy;
import com.google.android.gms.internal.ads.zzbrf;

/* JADX INFO: loaded from: classes2.dex */
final class zzai extends zzax {
    final /* synthetic */ Context zza;
    final /* synthetic */ zzbrf zzb;
    final /* synthetic */ OnH5AdsEventListener zzc;

    zzai(zzaw r1, Context r2, zzbrf r3, OnH5AdsEventListener r4) {
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
    }

    @Override // com.google.android.gms.ads.internal.client.zzax
    @NonNull
    protected final /* synthetic */ Object zza() {
        return new zzbmy();
    }

    @Override // com.google.android.gms.ads.internal.client.zzax
    public final /* bridge */ /* synthetic */ Object zzb(zzce r5) throws RemoteException {
        IObjectWrapper r0 = ObjectWrapper.wrap(this.zza);
        zzbml r1 = new zzbml(this.zzc);
        return r5.zzk(r0, this.zzb, 241806000, r1);
    }

    @Override // com.google.android.gms.ads.internal.client.zzax
    @Nullable
    public final /* bridge */ /* synthetic */ Object zzc() throws RemoteException {
        IObjectWrapper r0 = ObjectWrapper.wrap(this.zza);
        return ((zzbmu) com.google.android.gms.ads.internal.util.client.zzq.zzb(this.zza, "com.google.android.gms.ads.DynamiteH5AdsManagerCreatorImpl", new zzah())).zze(r0, this.zzb, 241806000, new zzbml(this.zzc));
    L5:
        return null;
    }
}
