package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import android.view.View;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeiq implements zzehr {
    private final Context zza;
    private final zzctg zzb;
    private final Executor zzc;

    public zzeiq(Context r1, zzctg r2, Executor r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzehr
    public final /* bridge */ /* synthetic */ Object zza(zzfhf r7, final zzfgt r8, zzeho r9) throws zzfhv, zzelj {
        zzbeg r0 = zzbep.zzhU;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L5;
    L26:
        final View r2 = ((zzfim) r9.zzb).zza();
    L27:
        zzctg r1 = this.zzb;
        zzcvf r4 = new zzcvf(r7, r8, r9.zza);
        final zzfim r10 = (zzfim) r9.zzb;
        Objects.requireNonNull(r10);
        zzcsg r11 = r1.zza(r4, new zzcsm(r2, null, new zzeip(r10), (zzfgu) r8.zzv.get(0)));
        r11.zzg().zza(r2);
        r11.zzd().zzo(new zzcpt((zzfim) r9.zzb), this.zzc);
        ((zzejh) r9.zzc).zzc(r11.zzk());
        return r11.zza();
    L5:
        if (r8.zzah == false) goto L26;
        zzbro r3 = ((zzfim) r9.zzb).zzc();
        if (r3 != null) goto L29;
        com.google.android.gms.ads.internal.util.client.zzm.zzg("getInterscrollerAd should not be null after loadInterscrollerAd loaded ad.");
        throw new zzfhv(new Exception("getInterscrollerAd should not be null after loadInterscrollerAd loaded ad."));
    L29:
        r2 = (View) ObjectWrapper.unwrap(r3.zze());     // Catch: RemoteException -> L21
        boolean r5 = r3.zzf();     // Catch: RemoteException -> L21
        if (r2 == null) goto L20;
        if (r5 == false) goto L27;
        r2 = (View) zzgft.zzn(zzgft.zzh(null), new zzeio(this, r2, r8), zzcci.zze).get();     // Catch: Throwable -> L14 InterruptedException -> L16
    L14:
        e = move-exception;
        throw new zzfhv(e);
    L20:
        throw new zzfhv(new Exception("BannerAdapterWrapper interscrollerView should not be null"));
    L21:
        e = move-exception;
        throw new zzfhv(e);
    }

    @Override // com.google.android.gms.internal.ads.zzehr
    public final void zzb(zzfhf r11, zzfgt r12, zzeho r13) throws zzfhv {
        com.google.android.gms.ads.internal.client.zzq r0 = r11.zza.zza.zze;
        if (r0.zzn == false) goto L6;
        com.google.android.gms.ads.internal.client.zzq r2 = new com.google.android.gms.ads.internal.client.zzq(this.zza, com.google.android.gms.ads.zzb.zzd(r0.zze, r0.zzb));
    L5:
        com.google.android.gms.ads.internal.client.zzq r5 = r2;
        zzbeg r1 = zzbep.zzhU;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == true) goto L15;
    L18:
        Object r3 = r13.zzb;
        Context r4 = this.zza;
        zzfim r6 = (zzfim) r3;
        zzfho r14 = r11.zza.zza;
        String r7 = r12.zzw.toString();
        String r8 = com.google.android.gms.ads.internal.util.zzbw.zzm(r12.zzt);
        zzdav r15 = r13.zzc;
        r6.zzm(r4, r5, r14.zzd, r7, r8, (zzbrl) r15);
        return;
    L15:
        if (r12.zzah == false) goto L18;
        Object r9 = r13.zzb;
        Context r10 = this.zza;
        zzfim r16 = (zzfim) r9;
        zzfho r17 = r11.zza.zza;
        String r18 = r12.zzw.toString();
        String r19 = com.google.android.gms.ads.internal.util.zzbw.zzm(r12.zzt);
        zzdav r110 = r13.zzc;
        r16.zzn(r10, r5, r17.zzd, r18, r19, (zzbrl) r110);
        return;
    L6:
        zzbeg r20 = zzbep.zzhU;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r20)).booleanValue() == true) goto L9;
    L11:
        r2 = zzfhu.zza(this.zza, r12.zzv);
        goto L5
    L9:
        if (r12.zzah == false) goto L11;
        r2 = new com.google.android.gms.ads.internal.client.zzq(this.zza, com.google.android.gms.ads.zzb.zze(r0.zze, r0.zzb));
        goto L5
    }

    final /* synthetic */ com.google.common.util.concurrent.m zzc(View r1, zzfgt r2, Object r3) throws Exception {
        return zzgft.zzh(zzcub.zza(this.zza, r1, r2));
    }
}
