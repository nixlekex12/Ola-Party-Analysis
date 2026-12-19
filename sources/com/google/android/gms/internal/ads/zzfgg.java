package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Pair;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfgg implements zzeps {
    private final Context zza;
    private final Executor zzb;
    private final zzcjd zzc;
    private final zzffw zzd;
    private final zzfek zze;
    private final zzfhg zzf;
    private final zzfmq zzg;
    private final zzfhm zzh;
    private com.google.common.util.concurrent.m zzi;

    public zzfgg(Context r1, Executor r2, zzcjd r3, zzfek r4, zzffw r5, zzfhm r6, zzfhg r7) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zze = r4;
        this.zzd = r5;
        this.zzh = r6;
        this.zzf = r7;
        this.zzg = r3.zzz();
    }

    public static /* synthetic */ zzdrl zzc(zzfgg r0, zzfei r1) {
        return r0.zzk(r1);
    }

    static /* bridge */ /* synthetic */ zzdrl zzd(zzfgg r0, zzfei r1) {
        return r0.zzk(r1);
    }

    static /* bridge */ /* synthetic */ zzfek zze(zzfgg r0) {
        return r0.zze;
    }

    static /* bridge */ /* synthetic */ zzffw zzf(zzfgg r0) {
        return r0.zzd;
    }

    static /* bridge */ /* synthetic */ zzfmq zzg(zzfgg r0) {
        return r0.zzg;
    }

    static /* bridge */ /* synthetic */ Executor zzh(zzfgg r0) {
        return r0.zzb;
    }

    private final zzdrl zzk(zzfei r4) {
        zzdrl r0 = this.zzc.zzi();
        zzcyt r1 = new zzcyt();
        r1.zze(this.zza);
        r1.zzi(((zzfgf) r4).zza);
        r1.zzh(this.zzf);
        r0.zzd(r1.zzj());
        r0.zzc(new zzdfa().zzn());
        return r0;
    }

    @Override // com.google.android.gms.internal.ads.zzeps
    public final boolean zza() {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzeps
    public final boolean zzb(com.google.android.gms.ads.internal.client.zzl r10, String r11, zzepq r12, zzepr r13) throws RemoteException {
        zzbyo r14 = new zzbyo(r10, r11);
        if (r14.zzb != null) goto L6;
        com.google.android.gms.ads.internal.util.client.zzm.zzg("Ad unit ID should not be null for rewarded video ad.");
        this.zzb.execute(new zzffz(this));
    L5:
        return false;
    L6:
        com.google.common.util.concurrent.m r15 = this.zzi;
        if (r15 == null) goto L12;
        if (r15.isDone() == false) goto L5;
    L12:
        if (((Boolean) zzbgd.zzc.zze()).booleanValue() == false) goto L16;
        zzfek r16 = this.zze;
        if (r16.zzd() == null) goto L16;
        zzfmn r17 = ((zzdrm) r16.zzd()).zzh();
        r17.zzd(zzfmw.zzd);
        r17.zzb(r14.zza.zzp);
        r17.zzg(r14.zza.zzm);
        zzfmn r6 = r17;
    L17:
        zzfil.zza(this.zza, r14.zza.zzf);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zziU)).booleanValue() == true) goto L20;
    L22:
        Bundle r18 = zzdun.zza(new Pair[]{new Pair(zzdul.zza.zza(), Long.valueOf(r14.zza.zzz)), new Pair(zzdul.zzb.zza(), Long.valueOf(com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis()))});
        zzfhm r0 = this.zzh;
        r0.zzt(r14.zzb);
        r0.zzs(com.google.android.gms.ads.internal.client.zzq.zzd());
        r0.zzH(r14.zza);
        r0.zzA(r18);
        Context r19 = this.zza;
        zzfho r1 = r0.zzJ();
        zzfmc r7 = zzfmb.zzb(r19, zzfmm.zza(r1), zzfmw.zzd, r14.zza);
        zzfgf r8 = new zzfgf(null);
        r8.zza = r1;
        com.google.common.util.concurrent.m r110 = this.zze.zzc(new zzfel(r8, null), new zzfga(this), null);
        this.zzi = r110;
        zzgft.zzr(r110, new zzfgd(this, r13, r6, r7, r8), this.zzb);
        return true;
    L20:
        if (r14.zza.zzf == false) goto L22;
        this.zzc.zzl().zzo(true);
    L16:
        r6 = null;
        goto L17
    }

    final /* synthetic */ void zzi() {
        this.zzd.zzdB(zzfiq.zzd(6, null, null));
    }

    final void zzj(int r2) {
        this.zzh.zzp().zza(r2);
    }
}
