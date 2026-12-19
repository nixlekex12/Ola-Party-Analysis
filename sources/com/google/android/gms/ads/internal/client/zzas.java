package com.google.android.gms.ads.internal.client;

import android.content.Context;
import android.os.RemoteException;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzbeg;
import com.google.android.gms.internal.ads.zzbep;
import com.google.android.gms.internal.ads.zzbhy;
import com.google.android.gms.internal.ads.zzbic;
import com.google.android.gms.internal.ads.zzbwj;

/* JADX INFO: loaded from: classes2.dex */
final class zzas extends zzax {
    final /* synthetic */ FrameLayout zza;
    final /* synthetic */ FrameLayout zzb;
    final /* synthetic */ Context zzc;
    final /* synthetic */ zzaw zzd;

    zzas(zzaw r1, FrameLayout r2, FrameLayout r3, Context r4) {
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r1;
    }

    @Override // com.google.android.gms.ads.internal.client.zzax
    protected final /* bridge */ /* synthetic */ Object zza() {
        zzaw.zzt(this.zzc, "native_ad_view_delegate");
        return new zzez();
    }

    @Override // com.google.android.gms.ads.internal.client.zzax
    public final /* bridge */ /* synthetic */ Object zzb(zzce r3) throws RemoteException {
        FrameLayout r0 = this.zzb;
        return r3.zzi(ObjectWrapper.wrap(this.zza), ObjectWrapper.wrap(r0));
    }

    @Override // com.google.android.gms.ads.internal.client.zzax
    @Nullable
    public final /* bridge */ /* synthetic */ Object zzc() throws RemoteException {
        zzbep.zza(this.zzc);
        zzbeg r0 = zzbep.zzkI;
        if (((Boolean) zzba.zzc().zza(r0)).booleanValue() == true) goto L14;
        zzaw r1 = this.zzd;
        Context r2 = this.zzc;
        FrameLayout r3 = this.zza;
        FrameLayout r4 = this.zzb;
        return zzaw.zzj(r1).zza(r2, r3, r4);
    L14:
        IObjectWrapper r5 = ObjectWrapper.wrap(this.zzc);     // Catch: NullPointerException -> L6 Throwable -> L8 com.google.android.gms.ads.internal.util.client.zzp -> L10
        IObjectWrapper r6 = ObjectWrapper.wrap(this.zza);     // Catch: NullPointerException -> L6 Throwable -> L8 com.google.android.gms.ads.internal.util.client.zzp -> L10
        IObjectWrapper r7 = ObjectWrapper.wrap(this.zzb);     // Catch: NullPointerException -> L6 Throwable -> L8 com.google.android.gms.ads.internal.util.client.zzp -> L10
        return zzbhy.zzdA(((zzbic) com.google.android.gms.ads.internal.util.client.zzq.zzb(this.zzc, "com.google.android.gms.ads.ChimeraNativeAdViewDelegateCreatorImpl", new zzar())).zze(r5, r6, r7, 241806000));
    L8:
        e = move-exception;
        zzaw.zzs(this.zzd, zzbwj.zza(this.zzc));
        zzaw.zzp(this.zzd).zzh(e, "ClientApiBroker.createNativeAdViewDelegate");
        return null;
    }
}
