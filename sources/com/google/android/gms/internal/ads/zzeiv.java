package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import android.view.View;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
final class zzeiv extends zzbsr {
    final /* synthetic */ zzeiw zza;
    private final zzeho zzb;

    /* synthetic */ zzeiv(zzeiw r1, zzeho r2, zzeiu r3) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzbss
    public final void zze(String r3) throws RemoteException {
        ((zzejh) this.zzb.zzc).zzi(0, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzbss
    public final void zzf(com.google.android.gms.ads.internal.client.zze r2) throws RemoteException {
        ((zzejh) this.zzb.zzc).zzh(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzbss
    public final void zzg(IObjectWrapper r2) throws RemoteException {
        View r3 = (View) ObjectWrapper.unwrap(r2);
        zzeiw.zze(this.zza, r3);
        ((zzejh) this.zzb.zzc).zzo();
    }

    @Override // com.google.android.gms.internal.ads.zzbss
    public final void zzh(zzbro r2) throws RemoteException {
        zzeiw.zzd(this.zza, r2);
        ((zzejh) this.zzb.zzc).zzo();
    }
}
