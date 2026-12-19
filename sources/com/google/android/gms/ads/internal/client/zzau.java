package com.google.android.gms.ads.internal.client;

import android.os.RemoteException;
import android.view.View;
import androidx.annotation.Nullable;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzbeg;
import com.google.android.gms.internal.ads.zzbep;
import com.google.android.gms.internal.ads.zzbie;
import com.google.android.gms.internal.ads.zzbii;
import com.google.android.gms.internal.ads.zzbwj;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
final class zzau extends zzax {
    final /* synthetic */ View zza;
    final /* synthetic */ HashMap zzb;
    final /* synthetic */ HashMap zzc;
    final /* synthetic */ zzaw zzd;

    zzau(zzaw r1, View r2, HashMap r3, HashMap r4) {
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r1;
    }

    @Override // com.google.android.gms.ads.internal.client.zzax
    protected final /* bridge */ /* synthetic */ Object zza() {
        zzaw.zzt(this.zza.getContext(), "native_ad_view_holder_delegate");
        return new zzfa();
    }

    @Override // com.google.android.gms.ads.internal.client.zzax
    public final /* bridge */ /* synthetic */ Object zzb(zzce r4) throws RemoteException {
        HashMap r0 = this.zzc;
        HashMap r1 = this.zzb;
        return r4.zzj(ObjectWrapper.wrap(this.zza), ObjectWrapper.wrap(r1), ObjectWrapper.wrap(r0));
    }

    @Override // com.google.android.gms.ads.internal.client.zzax
    @Nullable
    public final /* bridge */ /* synthetic */ Object zzc() throws RemoteException {
        zzbep.zza(this.zza.getContext());
        zzbeg r0 = zzbep.zzkI;
        if (((Boolean) zzba.zzc().zza(r0)).booleanValue() == true) goto L14;
        zzaw r1 = this.zzd;
        View r2 = this.zza;
        HashMap r3 = this.zzb;
        HashMap r4 = this.zzc;
        return zzaw.zzk(r1).zza(r2, r3, r4);
    L14:
        IObjectWrapper r5 = ObjectWrapper.wrap(this.zza);     // Catch: NullPointerException -> L6 RemoteException -> L8 Throwable -> L10
        IObjectWrapper r6 = ObjectWrapper.wrap(this.zzb);     // Catch: NullPointerException -> L6 RemoteException -> L8 Throwable -> L10
        IObjectWrapper r7 = ObjectWrapper.wrap(this.zzc);     // Catch: NullPointerException -> L6 RemoteException -> L8 Throwable -> L10
        return zzbie.zze(((zzbii) com.google.android.gms.ads.internal.util.client.zzq.zzb(this.zza.getContext(), "com.google.android.gms.ads.ChimeraNativeAdViewHolderDelegateCreatorImpl", new zzat())).zze(r5, r6, r7));
    L10:
        e = move-exception;
        zzaw.zzs(this.zzd, zzbwj.zza(this.zza.getContext()));
        zzaw.zzp(this.zzd).zzh(e, "ClientApiBroker.createNativeAdViewHolderDelegate");
        return null;
    }
}
