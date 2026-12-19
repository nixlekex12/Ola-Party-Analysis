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
import com.google.android.gms.internal.ads.zzbrf;
import com.google.android.gms.internal.ads.zzbwj;

/* JADX INFO: loaded from: classes2.dex */
final class zzao extends zzax {
    final /* synthetic */ Context zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzbrf zzc;
    final /* synthetic */ zzaw zzd;

    zzao(zzaw r1, Context r2, String r3, zzbrf r4) {
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r1;
    }

    @Override // com.google.android.gms.ads.internal.client.zzax
    protected final /* bridge */ /* synthetic */ Object zza() {
        zzaw.zzt(this.zza, "native_ad");
        return new zzeu();
    }

    @Override // com.google.android.gms.ads.internal.client.zzax
    public final /* bridge */ /* synthetic */ Object zzb(zzce r5) throws RemoteException {
        return r5.zzb(ObjectWrapper.wrap(this.zza), this.zzb, this.zzc, 241806000);
    }

    @Override // com.google.android.gms.ads.internal.client.zzax
    @Nullable
    public final /* bridge */ /* synthetic */ Object zzc() throws RemoteException {
        zzbep.zza(this.zza);
        zzbeg r0 = zzbep.zzkI;
        if (((Boolean) zzba.zzc().zza(r0)).booleanValue() == true) goto L21;
        zzaw r1 = this.zzd;
        Context r2 = this.zza;
        String r3 = this.zzb;
        zzbrf r4 = this.zzc;
        return zzaw.zza(r1).zza(r2, r3, r4);
    L21:
        IObjectWrapper r5 = ObjectWrapper.wrap(this.zza);     // Catch: NullPointerException -> L13 RemoteException -> L15 Throwable -> L17
        IBinder r6 = ((zzbr) com.google.android.gms.ads.internal.util.client.zzq.zzb(this.zza, "com.google.android.gms.ads.ChimeraAdLoaderBuilderCreatorImpl", new zzan())).zze(r5, this.zzb, this.zzc, 241806000);     // Catch: NullPointerException -> L13 RemoteException -> L15 Throwable -> L17
        if (r6 == null) goto L22;
        IInterface r7 = r6.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoaderBuilder");     // Catch: NullPointerException -> L13 RemoteException -> L15 Throwable -> L17
        if ((r7 instanceof zzbq) == false) goto L11;
        Object r8 = (zzbq) r7;     // Catch: NullPointerException -> L13 RemoteException -> L15 Throwable -> L17
    L23:
        return r8;
    L11:
        r8 = new zzbo(r6);     // Catch: NullPointerException -> L13 RemoteException -> L15 Throwable -> L17
        goto L23
    L22:
        return null;
    L17:
        e = move-exception;
        zzaw.zzs(this.zzd, zzbwj.zza(this.zza));
        zzaw.zzp(this.zzd).zzh(e, "ClientApiBroker.createAdLoaderBuilder");
        return null;
    }
}
