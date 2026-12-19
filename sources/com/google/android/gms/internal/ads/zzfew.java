package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.util.Pair;
import androidx.annotation.Nullable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfew implements zzeps {
    private final Context zza;
    private final Executor zzb;
    private final zzcjd zzc;
    private final zzepc zzd;
    private final zzffw zze;

    @Nullable
    private zzbfk zzf;
    private final zzfmq zzg;
    private final zzfhm zzh;
    private com.google.common.util.concurrent.m zzi;

    public zzfew(Context r1, Executor r2, zzcjd r3, zzepc r4, zzffw r5, zzfhm r6) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zzh = r6;
        this.zze = r5;
        this.zzg = r3.zzz();
    }

    static /* bridge */ /* synthetic */ zzepc zzc(zzfew r0) {
        return r0.zzd;
    }

    static /* bridge */ /* synthetic */ zzffw zzd(zzfew r0) {
        return r0.zze;
    }

    static /* bridge */ /* synthetic */ zzfmq zze(zzfew r0) {
        return r0.zzg;
    }

    static /* bridge */ /* synthetic */ Executor zzf(zzfew r0) {
        return r0.zzb;
    }

    static /* bridge */ /* synthetic */ void zzg(zzfew r0, com.google.common.util.concurrent.m r1) {
        r0.zzi = null;
    }

    @Override // com.google.android.gms.internal.ads.zzeps
    public final boolean zza() {
        com.google.common.util.concurrent.m r0 = this.zzi;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.isDone() == true) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzeps
    public final boolean zzb(com.google.android.gms.ads.internal.client.zzl r10, String r11, zzepq r12, zzepr r13) {
        if (r11 != null) goto L7;
        com.google.android.gms.ads.internal.util.client.zzm.zzg("Ad unit ID should not be null for interstitial ad.");
        this.zzb.execute(new zzfeq(this));
        return false;
    L7:
        if (zza() == false) goto L10;
        return false;
    L10:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zziU)).booleanValue() == true) goto L12;
    L14:
        com.google.android.gms.ads.internal.client.zzq r14 = ((zzfep) r12).zza;
        Bundle r0 = zzdun.zza(new Pair[]{new Pair(zzdul.zza.zza(), Long.valueOf(r10.zzz)), new Pair(zzdul.zzb.zza(), Long.valueOf(com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis()))});
        zzfhm r1 = this.zzh;
        r1.zzt(r11);
        r1.zzs(r14);
        r1.zzH(r10);
        r1.zzA(r0);
        Context r15 = this.zza;
        zzfho r16 = r1.zzJ();
        zzfmu r2 = zzfmm.zza(r16);
        zzfmw r3 = zzfmw.zzc;
        zzfmc r7 = zzfmb.zzb(r15, r2, r3, r10);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzim)).booleanValue() == false) goto L18;
        zzdjg r17 = this.zzc.zzg();
        zzcyt r4 = new zzcyt();
        r4.zze(this.zza);
        r4.zzi(r16);
        r17.zze(r4.zzj());
        zzdfa r18 = new zzdfa();
        r18.zzj(this.zzd, this.zzb);
        r18.zzk(this.zzd, this.zzb);
        r17.zzd(r18.zzn());
        r17.zzc(new zzenl(this.zzf));
        zzdjh r19 = r17.zzf();
    L17:
        zzdjh r8 = r19;
        if (((Boolean) zzbgd.zzc.zze()).booleanValue() == false) goto L25;
        zzfmn r110 = r8.zzf();
        r110.zzd(r3);
        r110.zzb(r10.zzp);
        r110.zzg(r10.zzm);
        zzfmn r6 = r110;
    L26:
        zzcvx r111 = r8.zza();
        com.google.common.util.concurrent.m r112 = r111.zzi(r111.zzj());
        this.zzi = r112;
        zzgft.zzr(r112, new zzfev(this, r13, r6, r7, r8), this.zzb);
        return true;
    L25:
        r6 = null;
        goto L26
    L18:
        zzdfa r113 = new zzdfa();
        zzffw r5 = this.zze;
        if (r5 == null) goto L21;
        r113.zze(r5, this.zzb);
        r113.zzf(this.zze, this.zzb);
        r113.zzb(this.zze, this.zzb);
    L21:
        zzdjg r9 = this.zzc.zzg();
        zzcyt r20 = new zzcyt();
        r20.zze(this.zza);
        r20.zzi(r16);
        r9.zze(r20.zzj());
        r113.zzj(this.zzd, this.zzb);
        r113.zze(this.zzd, this.zzb);
        r113.zzf(this.zzd, this.zzb);
        r113.zzb(this.zzd, this.zzb);
        r113.zza(this.zzd, this.zzb);
        r113.zzl(this.zzd, this.zzb);
        r113.zzk(this.zzd, this.zzb);
        r113.zzi(this.zzd, this.zzb);
        r113.zzc(this.zzd, this.zzb);
        r9.zzd(r113.zzn());
        r9.zzc(new zzenl(this.zzf));
        r19 = r9.zzf();
        goto L17
    L12:
        if (r10.zzf == false) goto L14;
        this.zzc.zzl().zzo(true);
        goto L14
    }

    final /* synthetic */ void zzh() {
        this.zzd.zzdB(zzfiq.zzd(6, null, null));
    }

    public final void zzi(zzbfk r1) {
        this.zzf = r1;
    }
}
