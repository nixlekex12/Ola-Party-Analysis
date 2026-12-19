package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import android.view.View;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeiw implements zzehr {
    private final Context zza;
    private final zzctg zzb;
    private View zzc;
    private zzbro zzd;

    public zzeiw(Context r1, zzctg r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    static /* bridge */ /* synthetic */ void zzd(zzeiw r0, zzbro r1) {
        r0.zzd = r1;
    }

    static /* bridge */ /* synthetic */ void zze(zzeiw r0, View r1) {
        r0.zzc = r1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzehr
    public final /* bridge */ /* synthetic */ Object zza(zzfhf r7, final zzfgt r8, final zzeho r9) throws zzfhv, zzelj {
        zzbeg r0 = zzbep.zzhU;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L5;
    L22:
        final View r1 = this.zzc;
    L23:
        zzcsg r10 = this.zzb.zza(new zzcvf(r7, r8, r9.zza), new zzcsm(r1, null, new zzeis(r9), (zzfgu) r8.zzv.get(0)));
        r10.zzg().zza(r1);
        ((zzejh) r9.zzc).zzc(r10.zzj());
        return r10.zza();
    L5:
        if (r8.zzah == false) goto L22;
        r1 = (View) ObjectWrapper.unwrap(this.zzd.zze());     // Catch: RemoteException -> L19
        boolean r2 = this.zzd.zzf();     // Catch: RemoteException -> L19
        if (r1 == null) goto L18;
        if (r2 == false) goto L23;
        r1 = (View) zzgft.zzn(zzgft.zzh(null), new zzeit(this, r1, r8), zzcci.zze).get();     // Catch: ExecutionException -> L12 Throwable -> L14
    L14:
        e = move-exception;
        throw new zzfhv(e);
    L18:
        throw new zzfhv(new Exception("BannerRtbAdapterWrapper interscrollerView should not be null"));
    L19:
        e = move-exception;
        throw new zzfhv(e);
    }

    @Override // com.google.android.gms.internal.ads.zzehr
    public final void zzb(zzfhf r11, zzfgt r12, zzeho r13) throws zzfhv {
        ((zzbte) r13.zzb).zzq(r12.zzaa);     // Catch: RemoteException -> L10
        zzbeg r0 = zzbep.zzhU;     // Catch: RemoteException -> L10
        zzeiu r1 = null;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L5;
    L8:
        ((zzbte) r13.zzb).zzj(r12.zzV, r12.zzw.toString(), r11.zza.zza.zzd, ObjectWrapper.wrap(this.zza), new zzeiv(this, r13, r1), (zzbrl) r13.zzc, r11.zza.zza.zze);     // Catch: RemoteException -> L10
        return;
    L5:
        if (r12.zzah == false) goto L8;
        ((zzbte) r13.zzb).zzk(r12.zzV, r12.zzw.toString(), r11.zza.zza.zzd, ObjectWrapper.wrap(this.zza), new zzeiv(this, r13, r1), (zzbrl) r13.zzc, r11.zza.zza.zze);     // Catch: RemoteException -> L10
        return;
    L10:
        e = move-exception;
        throw new zzfhv(e);
    }

    final /* synthetic */ com.google.common.util.concurrent.m zzc(View r1, zzfgt r2, Object r3) throws Exception {
        return zzgft.zzh(zzcub.zza(this.zza, r1, r2));
    }
}
