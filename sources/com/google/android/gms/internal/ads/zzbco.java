package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.appopen.AppOpenAd;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbco {
    private com.google.android.gms.ads.internal.client.zzbu zza;
    private final Context zzb;
    private final String zzc;
    private final com.google.android.gms.ads.internal.client.zzdx zzd;

    @AppOpenAd.AppOpenAdOrientation
    private final int zze;
    private final AppOpenAd.AppOpenAdLoadCallback zzf;
    private final zzbrb zzg;
    private final com.google.android.gms.ads.internal.client.zzp zzh;

    public zzbco(Context r2, String r3, com.google.android.gms.ads.internal.client.zzdx r4, @AppOpenAd.AppOpenAdOrientation int r5, AppOpenAd.AppOpenAdLoadCallback r6) {
        this.zzg = new zzbrb();
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
        this.zzh = com.google.android.gms.ads.internal.client.zzp.zza;
    }

    public final void zza() {
        com.google.android.gms.ads.internal.client.zzq r0 = com.google.android.gms.ads.internal.client.zzq.zzb();     // Catch: RemoteException -> L9
        com.google.android.gms.ads.internal.client.zzbu r1 = com.google.android.gms.ads.internal.client.zzay.zza().zzd(this.zzb, r0, this.zzc, this.zzg);     // Catch: RemoteException -> L9
        this.zza = r1;     // Catch: RemoteException -> L9
        if (r1 != null) goto L5;
        return;
    L5:
        if (this.zze == 3) goto L7;
        com.google.android.gms.ads.internal.client.zzw r2 = new com.google.android.gms.ads.internal.client.zzw(this.zze);     // Catch: RemoteException -> L9
        this.zza.zzI(r2);     // Catch: RemoteException -> L9
    L7:
        this.zza.zzH(new zzbcb(this.zzf, this.zzc));     // Catch: RemoteException -> L9
        this.zza.zzab(this.zzh.zza(this.zzb, this.zzd));     // Catch: RemoteException -> L9
        return;
    L9:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }
}
