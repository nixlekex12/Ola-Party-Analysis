package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Pair;
import androidx.annotation.Nullable;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes3.dex */
public final class zzepz implements zzeps {
    private final zzfhm zza;
    private final zzcjd zzb;
    private final Context zzc;
    private final zzepp zzd;
    private final zzfmq zze;

    @Nullable
    private zzcve zzf;

    public zzepz(zzcjd r1, Context r2, zzepp r3, zzfhm r4) {
        this.zzb = r1;
        this.zzc = r2;
        this.zzd = r3;
        this.zza = r4;
        this.zze = r1.zzz();
        r4.zzv(r3.zzd());
    }

    static /* bridge */ /* synthetic */ zzcjd zzc(zzepz r0) {
        return r0.zzb;
    }

    static /* bridge */ /* synthetic */ zzepp zzd(zzepz r0) {
        return r0.zzd;
    }

    static /* bridge */ /* synthetic */ zzfmq zze(zzepz r0) {
        return r0.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzeps
    public final boolean zza() {
        zzcve r0 = this.zzf;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.zzf() == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzeps
    public final boolean zzb(com.google.android.gms.ads.internal.client.zzl r10, String r11, zzepq r12, zzepr r13) throws RemoteException {
        com.google.android.gms.ads.internal.zzu.zzp();
        if (com.google.android.gms.ads.internal.util.zzt.zzH(this.zzc) == true) goto L5;
    L10:
        if (r11 != null) goto L12;
        com.google.android.gms.ads.internal.util.client.zzm.zzg("Ad unit ID should not be null for NativeAdLoader.");
        Executor r14 = this.zzb.zzB();
        Runnable r15 = new zzepv(this);
    L8:
        r14.execute(r15);
        return false;
    L12:
        zzfil.zza(this.zzc, r10.zzf);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zziU)).booleanValue() == true) goto L15;
    L17:
        int r16 = ((zzept) r12).zza;
        Bundle r17 = zzdun.zza(new Pair[]{new Pair(zzdul.zza.zza(), Long.valueOf(r10.zzz)), new Pair(zzdul.zzb.zza(), Long.valueOf(com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis()))});
        zzfhm r1 = this.zza;
        r1.zzH(r10);
        r1.zzA(r17);
        r1.zzC(r16);
        Context r18 = this.zzc;
        zzfho r19 = r1.zzJ();
        zzfmu r2 = zzfmm.zza(r19);
        zzfmw r3 = zzfmw.zzg;
        zzfmc r7 = zzfmb.zzb(r18, r2, r3, r10);
        com.google.android.gms.ads.internal.client.zzcb r110 = r19.zzn;
        if (r110 == null) goto L20;
        this.zzd.zzd().zzm(r110);
    L20:
        zzdkc r111 = this.zzb.zzh();
        zzcyt r4 = new zzcyt();
        r4.zze(this.zzc);
        r4.zzi(r19);
        r111.zzf(r4.zzj());
        zzdfa r112 = new zzdfa();
        r112.zzk(this.zzd.zzd(), this.zzb.zzB());
        r111.zze(r112.zzn());
        r111.zzd(this.zzd.zzc());
        r111.zzc(new zzcsc(null));
        zzdkd r8 = r111.zzg();
        if (((Boolean) zzbgd.zzc.zze()).booleanValue() == false) goto L23;
        zzfmn r113 = r8.zzf();
        r113.zzd(r3);
        r113.zzb(r10.zzp);
        r113.zzg(r10.zzm);
        zzfmn r6 = r113;
    L24:
        this.zzb.zzy().zzc(1);
        zzgge r114 = zzcci.zza;
        zzhkx.zzb(r114);
        ScheduledExecutorService r115 = this.zzb.zzC();
        zzcvx r5 = r8.zza();
        zzcve r116 = new zzcve(r114, r115, r5.zzi(r5.zzj()));
        this.zzf = r116;
        r116.zze(new zzepy(this, r13, r6, r7, r8));
        return true;
    L23:
        r6 = null;
        goto L24
    L15:
        if (r10.zzf == false) goto L17;
        this.zzb.zzl().zzo(true);
        goto L17
    L5:
        if (r10.zzs != null) goto L10;
        com.google.android.gms.ads.internal.util.client.zzm.zzg("Failed to load the ad because app ID is missing.");
        r14 = this.zzb.zzB();
        r15 = new zzepu(this);
        goto L8
    }

    final /* synthetic */ void zzf() {
        this.zzd.zza().zzdB(zzfiq.zzd(4, null, null));
    }

    final /* synthetic */ void zzg() {
        this.zzd.zza().zzdB(zzfiq.zzd(6, null, null));
    }
}
