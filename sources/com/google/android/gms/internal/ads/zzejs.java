package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class zzejs implements zzehr {
    private final Context zza;
    private final zzdjh zzb;
    private final VersionInfoParcel zzc;
    private final Executor zzd;

    public zzejs(Context r1, VersionInfoParcel r2, zzdjh r3, Executor r4) {
        this.zza = r1;
        this.zzc = r2;
        this.zzb = r3;
        this.zzd = r4;
    }

    @Override // com.google.android.gms.internal.ads.zzehr
    public final /* bridge */ /* synthetic */ Object zza(zzfhf r3, zzfgt r4, final zzeho r5) throws zzfhv, zzelj {
        zzcvf r0 = new zzcvf(r3, r4, r5.zza);
        zzdik r6 = new zzdik(new zzejr(this, r5), null);
        zzdih r7 = this.zzb.zze(r0, r6);
        r7.zzd().zzo(new zzcpt((zzfim) r5.zzb), this.zzd);
        ((zzejh) r5.zzc).zzc(r7.zzk());
        return r7.zzg();
    }

    @Override // com.google.android.gms.internal.ads.zzehr
    public final void zzb(zzfhf r8, zzfgt r9, zzeho r10) throws zzfhv {
        zzfim r1 = (zzfim) r10.zzb;
        zzfho r11 = r8.zza.zza;
        String r4 = r9.zzw.toString();
        String r5 = com.google.android.gms.ads.internal.util.zzbw.zzm(r9.zzt);
        r1.zzo(this.zza, r11.zzd, r4, r5, (zzbrl) r10.zzc);
    }

    final /* synthetic */ void zzc(zzeho r2, boolean r3, Context r4, zzczy r5) throws zzdjo {
        ((zzfim) r2.zzb).zzv(r3);     // Catch: zzfhv -> L8
        int r6 = this.zzc.clientJarVersion;     // Catch: zzfhv -> L8
        zzbeg r7 = zzbep.zzaI;     // Catch: zzfhv -> L8
        if (r6 >= ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r7)).intValue()) goto L6;
        ((zzfim) r2.zzb).zzx();     // Catch: zzfhv -> L8
        return;
    L6:
        ((zzfim) r2.zzb).zzy(r4);     // Catch: zzfhv -> L8
        return;
    L8:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzi("Cannot show interstitial.");
        throw new zzdjo(e.getCause());
    }
}
