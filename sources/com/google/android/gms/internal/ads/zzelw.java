package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public final class zzelw implements zzehr {
    private final Context zza;
    private final zzdrm zzb;

    public zzelw(Context r1, zzdrm r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzehr
    public final /* bridge */ /* synthetic */ Object zza(zzfhf r4, zzfgt r5, zzeho r6) throws zzfhv, zzelj {
        zzejq r0 = new zzejq(r5, (zzbte) r6.zzb, AdFormat.REWARDED);
        zzcvf r1 = new zzcvf(r4, r5, r6.zza);
        zzdrj r7 = new zzdrj(r0);
        zzdri r8 = this.zzb.zze(r1, r7);
        r0.zzb(r8.zzc());
        ((zzejh) r6.zzc).zzc(r8.zzo());
        return r8.zzi();
    }

    @Override // com.google.android.gms.internal.ads.zzehr
    public final void zzb(zzfhf r11, zzfgt r12, zzeho r13) throws zzfhv {
        ((zzbte) r13.zzb).zzq(r12.zzaa);     // Catch: RemoteException -> L8
        if (r11.zza.zza.zzo.zza != 3) goto L6;
        ((zzbte) r13.zzb).zzo(r12.zzV, r12.zzw.toString(), r11.zza.zza.zzd, ObjectWrapper.wrap(this.zza), new zzelv(this, r13, null), (zzbrl) r13.zzc);     // Catch: RemoteException -> L8
        return;
    L6:
        ((zzbte) r13.zzb).zzp(r12.zzV, r12.zzw.toString(), r11.zza.zza.zzd, ObjectWrapper.wrap(this.zza), new zzelv(this, r13, null), (zzbrl) r13.zzc);     // Catch: RemoteException -> L8
        return;
    L8:
        e = move-exception;
        com.google.android.gms.ads.internal.util.zze.zzb("Remote exception loading a rewarded RTB ad", e);
    }
}
