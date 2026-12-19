package com.google.android.gms.ads.internal.client;

import android.app.Activity;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzbeg;
import com.google.android.gms.internal.ads.zzbep;
import com.google.android.gms.internal.ads.zzbvf;
import com.google.android.gms.internal.ads.zzbvj;
import com.google.android.gms.internal.ads.zzbwj;

/* JADX INFO: loaded from: classes2.dex */
final class zzaa extends zzax {
    final /* synthetic */ Activity zza;
    final /* synthetic */ zzaw zzb;

    zzaa(zzaw r1, Activity r2) {
        this.zza = r2;
        this.zzb = r1;
    }

    @Override // com.google.android.gms.ads.internal.client.zzax
    @Nullable
    protected final /* bridge */ /* synthetic */ Object zza() {
        zzaw.zzt(this.zza, "ad_overlay");
        return null;
    }

    @Override // com.google.android.gms.ads.internal.client.zzax
    public final /* bridge */ /* synthetic */ Object zzb(zzce r2) throws RemoteException {
        return r2.zzm(ObjectWrapper.wrap(this.zza));
    }

    @Override // com.google.android.gms.ads.internal.client.zzax
    @Nullable
    public final /* bridge */ /* synthetic */ Object zzc() throws RemoteException {
        zzbep.zza(this.zza);
        zzbeg r0 = zzbep.zzkI;
        if (((Boolean) zzba.zzc().zza(r0)).booleanValue() == true) goto L14;
        zzaw r1 = this.zzb;
        Activity r2 = this.zza;
        return zzaw.zzn(r1).zza(r2);
    L14:
        IObjectWrapper r3 = ObjectWrapper.wrap(this.zza);     // Catch: NullPointerException -> L6 Throwable -> L8 com.google.android.gms.ads.internal.util.client.zzp -> L10
        return zzbvf.zzI(((zzbvj) com.google.android.gms.ads.internal.util.client.zzq.zzb(this.zza, "com.google.android.gms.ads.ChimeraAdOverlayCreatorImpl", new zzz())).zze(r3));
    L8:
        e = move-exception;
        zzaw.zzs(this.zzb, zzbwj.zza(this.zza.getApplicationContext()));
        zzaw.zzp(this.zzb).zzh(e, "ClientApiBroker.createAdOverlay");
        return null;
    }
}
