package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeie implements zzehr {
    private final Context zza;
    private final zzcrt zzb;

    zzeie(Context r1, zzcrt r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzehr
    public final /* bridge */ /* synthetic */ Object zza(zzfhf r4, zzfgt r5, zzeho r6) throws zzfhv, zzelj {
        zzejq r0 = new zzejq(r5, (zzbte) r6.zzb, AdFormat.APP_OPEN_AD);
        zzcvf r1 = new zzcvf(r4, r5, r6.zza);
        zzdik r7 = new zzdik(r0, null);
        zzcrr r2 = new zzcrr(r5.zzab);
        zzcrq r8 = this.zzb.zza(r1, r7, r2);
        r0.zzb(r8.zzc());
        ((zzejh) r6.zzc).zzc(r8.zzj());
        return r8.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzehr
    public final void zzb(zzfhf r9, zzfgt r10, zzeho r11) throws zzfhv {
        ((zzbte) r11.zzb).zzq(r10.zzaa);     // Catch: RemoteException -> L4
        ((zzbte) r11.zzb).zzi(r10.zzV, r10.zzw.toString(), r9.zza.zza.zzd, ObjectWrapper.wrap(this.zza), new zzeid(r11, null), (zzbrl) r11.zzc);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.zze.zzb("Remote exception loading an app open RTB ad", e);
        throw new zzfhv(e);
    }
}
