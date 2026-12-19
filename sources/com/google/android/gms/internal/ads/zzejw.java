package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public final class zzejw implements zzehr {
    private final Context zza;
    private final zzdjh zzb;

    public zzejw(Context r1, zzdjh r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzehr
    public final /* bridge */ /* synthetic */ Object zza(zzfhf r4, zzfgt r5, zzeho r6) throws zzfhv, zzelj {
        zzejq r0 = new zzejq(r5, (zzbte) r6.zzb, AdFormat.INTERSTITIAL);
        zzcvf r1 = new zzcvf(r4, r5, r6.zza);
        zzdik r7 = new zzdik(r0, null);
        zzdih r8 = this.zzb.zze(r1, r7);
        r0.zzb(r8.zzc());
        ((zzejh) r6.zzc).zzc(r8.zzj());
        return r8.zzg();
    }

    @Override // com.google.android.gms.internal.ads.zzehr
    public final void zzb(zzfhf r9, zzfgt r10, zzeho r11) throws zzfhv {
        ((zzbte) r11.zzb).zzq(r10.zzaa);     // Catch: RemoteException -> L4
        ((zzbte) r11.zzb).zzl(r10.zzV, r10.zzw.toString(), r9.zza.zza.zzd, ObjectWrapper.wrap(this.zza), new zzejv(this, r11, null), (zzbrl) r11.zzc);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.zze.zzb("Remote exception loading a interstitial RTB ad", e);
        throw new zzfhv(e);
    }
}
