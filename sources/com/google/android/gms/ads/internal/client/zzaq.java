package com.google.android.gms.ads.internal.client;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzbeg;
import com.google.android.gms.internal.ads.zzbep;
import com.google.android.gms.internal.ads.zzbwj;

/* JADX INFO: loaded from: classes2.dex */
final class zzaq extends zzax {
    final /* synthetic */ Context zza;
    final /* synthetic */ zzaw zzb;

    zzaq(zzaw r1, Context r2) {
        this.zza = r2;
        this.zzb = r1;
    }

    @Override // com.google.android.gms.ads.internal.client.zzax
    protected final /* bridge */ /* synthetic */ Object zza() {
        zzaw.zzt(this.zza, "mobile_ads_settings");
        return new zzey();
    }

    @Override // com.google.android.gms.ads.internal.client.zzax
    public final /* bridge */ /* synthetic */ Object zzb(zzce r3) throws RemoteException {
        return r3.zzg(ObjectWrapper.wrap(this.zza), 241806000);
    }

    @Override // com.google.android.gms.ads.internal.client.zzax
    @Nullable
    public final /* bridge */ /* synthetic */ Object zzc() throws RemoteException {
        zzbep.zza(this.zza);
        zzbeg r0 = zzbep.zzkI;
        if (((Boolean) zzba.zzc().zza(r0)).booleanValue() == true) goto L21;
        zzaw r1 = this.zzb;
        Context r2 = this.zza;
        return zzaw.zzg(r1).zza(r2);
    L21:
        IObjectWrapper r3 = ObjectWrapper.wrap(this.zza);     // Catch: NullPointerException -> L13 RemoteException -> L15 Throwable -> L17
        IBinder r4 = ((zzcp) com.google.android.gms.ads.internal.util.client.zzq.zzb(this.zza, "com.google.android.gms.ads.ChimeraMobileAdsSettingManagerCreatorImpl", new zzap())).zze(r3, 241806000);     // Catch: NullPointerException -> L13 RemoteException -> L15 Throwable -> L17
        if (r4 == null) goto L22;
        IInterface r5 = r4.queryLocalInterface("com.google.android.gms.ads.internal.client.IMobileAdsSettingManager");     // Catch: NullPointerException -> L13 RemoteException -> L15 Throwable -> L17
        if ((r5 instanceof zzco) == false) goto L11;
        Object r6 = (zzco) r5;     // Catch: NullPointerException -> L13 RemoteException -> L15 Throwable -> L17
    L23:
        return r6;
    L11:
        r6 = new zzcm(r4);     // Catch: NullPointerException -> L13 RemoteException -> L15 Throwable -> L17
        goto L23
    L22:
        return null;
    L17:
        e = move-exception;
        zzaw.zzs(this.zzb, zzbwj.zza(this.zza));
        zzaw.zzp(this.zzb).zzh(e, "ClientApiBroker.getMobileAdsSettingsManager");
        return null;
    }
}
