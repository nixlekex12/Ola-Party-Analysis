package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public final class zzekl implements zzehr {
    private final Context zza;
    private final zzdkd zzb;
    private zzbru zzc;
    private final VersionInfoParcel zzd;

    public zzekl(Context r1, zzdkd r2, VersionInfoParcel r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzd = r3;
    }

    static /* bridge */ /* synthetic */ void zzc(zzekl r0, zzbru r1) {
        r0.zzc = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzehr
    public final /* bridge */ /* synthetic */ Object zza(zzfhf r5, zzfgt r6, zzeho r7) throws zzfhv, zzelj {
        if (r5.zza.zza.zzg.contains(Integer.toString(6)) == false) goto L11;
        zzdlt r0 = zzdlt.zzt(this.zzc);
        zzfho r1 = r5.zza.zza;
        String r2 = Integer.toString(r0.zzc());
        if (r1.zzg.contains(r2) == false) goto L9;
        zzdlv r8 = this.zzb.zze(new zzcvf(r5, r6, r7.zza), new zzdmf(r0), new zzdnw(null, null, this.zzc));
        ((zzejh) r7.zzc).zzc(r8.zzj());
        return r8.zza();
    L9:
        throw new zzelj(1, "No corresponding native ad listener");
    L11:
        throw new zzelj(2, "Unified must be used for RTB.");
    }

    @Override // com.google.android.gms.internal.ads.zzehr
    public final void zzb(zzfhf r12, zzfgt r13, zzeho r14) throws zzfhv {
        ((zzbte) r14.zzb).zzq(r13.zzaa);     // Catch: RemoteException -> L8
        int r0 = this.zzd.clientJarVersion;     // Catch: RemoteException -> L8
        zzbeg r1 = zzbep.zzbI;     // Catch: RemoteException -> L8
        zzekj r2 = null;
        if (r0 >= ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).intValue()) goto L6;
        ((zzbte) r14.zzb).zzm(r13.zzV, r13.zzw.toString(), r12.zza.zza.zzd, ObjectWrapper.wrap(this.zza), new zzekk(this, r14, r2), (zzbrl) r14.zzc);     // Catch: RemoteException -> L8
        return;
    L6:
        ((zzbte) r14.zzb).zzn(r13.zzV, r13.zzw.toString(), r12.zza.zza.zzd, ObjectWrapper.wrap(this.zza), new zzekk(this, r14, r2), (zzbrl) r14.zzc, r12.zza.zza.zzi);     // Catch: RemoteException -> L8
        return;
    L8:
        e = move-exception;
        throw new zzfhv(e);
    }
}
