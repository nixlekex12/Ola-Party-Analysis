package com.google.android.gms.ads.internal.client;

import android.content.Context;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzbeg;
import com.google.android.gms.internal.ads.zzbep;
import com.google.android.gms.internal.ads.zzbrf;
import com.google.android.gms.internal.ads.zzbwj;

/* JADX INFO: loaded from: classes2.dex */
final class zzac extends zzax {
    final /* synthetic */ Context zza;
    final /* synthetic */ zzbrf zzb;

    zzac(zzaw r1, Context r2, zzbrf r3) {
        this.zza = r2;
        this.zzb = r3;
    }

    @Override // com.google.android.gms.ads.internal.client.zzax
    @Nullable
    protected final /* bridge */ /* synthetic */ Object zza() {
        zzaw.zzt(this.zza, "out_of_context_tester");
        return null;
    }

    @Override // com.google.android.gms.ads.internal.client.zzax
    @Nullable
    public final /* bridge */ /* synthetic */ Object zzb(zzce r4) throws RemoteException {
        Context r0 = this.zza;
        IObjectWrapper r1 = ObjectWrapper.wrap(r0);
        zzbep.zza(r0);
        zzbeg r2 = zzbep.zzjt;
        if (((Boolean) zzba.zzc().zza(r2)).booleanValue() == true) goto L5;
        return null;
    L5:
        return r4.zzh(r1, this.zzb, 241806000);
    }

    @Override // com.google.android.gms.ads.internal.client.zzax
    @Nullable
    public final /* bridge */ /* synthetic */ Object zzc() throws RemoteException {
        Context r0 = this.zza;
        IObjectWrapper r1 = ObjectWrapper.wrap(r0);
        zzbep.zza(r0);
        zzbeg r2 = zzbep.zzjt;
        if (((Boolean) zzba.zzc().zza(r2)).booleanValue() == false) goto L15;
        return ((zzdk) com.google.android.gms.ads.internal.util.client.zzq.zzb(this.zza, "com.google.android.gms.ads.DynamiteOutOfContextTesterCreatorImpl", new zzab())).zze(r1, this.zzb, 241806000);
    L8:
        e = move-exception;
        zzbwj.zza(this.zza).zzh(e, "ClientApiBroker.getOutOfContextTester");
        return null;
    L15:
        return null;
    }
}
