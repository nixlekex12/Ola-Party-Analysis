package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfdf implements zzeps {
    private final Context zza;
    private final Executor zzb;
    private final zzcjd zzc;
    private final zzepc zzd;
    private final zzepg zze;
    private final ViewGroup zzf;

    @Nullable
    private zzbfk zzg;
    private final zzdca zzh;
    private final zzfmq zzi;
    private final zzdeh zzj;
    private final zzfhm zzk;
    private com.google.common.util.concurrent.m zzl;

    public zzfdf(Context r1, Executor r2, com.google.android.gms.ads.internal.client.zzq r3, zzcjd r4, zzepc r5, zzepg r6, zzfhm r7, zzdeh r8) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r4;
        this.zzd = r5;
        this.zze = r6;
        this.zzk = r7;
        this.zzh = r4.zzf();
        this.zzi = r4.zzz();
        this.zzf = new FrameLayout(r1);
        this.zzj = r8;
        r7.zzs(r3);
    }

    static /* bridge */ /* synthetic */ ViewGroup zzc(zzfdf r0) {
        return r0.zzf;
    }

    static /* bridge */ /* synthetic */ zzdca zze(zzfdf r0) {
        return r0.zzh;
    }

    static /* bridge */ /* synthetic */ zzdeh zzf(zzfdf r0) {
        return r0.zzj;
    }

    static /* bridge */ /* synthetic */ zzepc zzg(zzfdf r0) {
        return r0.zzd;
    }

    static /* bridge */ /* synthetic */ zzepg zzh(zzfdf r0) {
        return r0.zze;
    }

    static /* bridge */ /* synthetic */ zzfmq zzj(zzfdf r0) {
        return r0.zzi;
    }

    static /* bridge */ /* synthetic */ Executor zzk(zzfdf r0) {
        return r0.zzb;
    }

    static /* bridge */ /* synthetic */ void zzl(zzfdf r0, com.google.common.util.concurrent.m r1) {
        r0.zzl = null;
    }

    @Override // com.google.android.gms.internal.ads.zzeps
    public final boolean zza() {
        com.google.common.util.concurrent.m r0 = this.zzl;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.isDone() == true) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzeps
    public final boolean zzb(com.google.android.gms.ads.internal.client.zzl r11, String r12, @Nullable zzepq r13, zzepr r14) throws RemoteException {
        if (r12 != null) goto L7;
        com.google.android.gms.ads.internal.util.client.zzm.zzg("Ad unit ID should not be null for banner ad.");
        this.zzb.execute(new zzfdb(this));
        return false;
    L7:
        if (zza() == false) goto L10;
    L21:
        return false;
    L10:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zziU)).booleanValue() == true) goto L12;
    L14:
        Bundle r0 = zzdun.zza(new Pair[]{new Pair(zzdul.zza.zza(), Long.valueOf(r11.zzz)), new Pair(zzdul.zzb.zza(), Long.valueOf(com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis()))});
        zzfhm r2 = this.zzk;
        r2.zzt(r12);
        r2.zzH(r11);
        r2.zzA(r0);
        Context r15 = this.zza;
        zzfho r1 = r2.zzJ();
        zzfmu r3 = zzfmm.zza(r1);
        zzfmw r4 = zzfmw.zzb;
        zzfmc r8 = zzfmb.zzb(r15, r3, r4, r11);
        if (((Boolean) zzbgq.zze.zze()).booleanValue() == false) goto L23;
        if (this.zzk.zzh().zzk == false) goto L23;
        zzepc r16 = this.zzd;
        if (r16 == null) goto L21;
        r16.zzdB(zzfiq.zzd(7, null, null));
    L23:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzik)).booleanValue() == false) goto L25;
        zzctf r17 = this.zzc.zze();
        zzcyt r18 = new zzcyt();
        r18.zze(this.zza);
        r18.zzi(r1);
        r17.zzi(r18.zzj());
        zzdfa r19 = new zzdfa();
        r19.zzj(this.zzd, this.zzb);
        r19.zzk(this.zzd, this.zzb);
        r17.zzf(r19.zzn());
        r17.zze(new zzenl(this.zzg));
        r17.zzd(new zzdjy(zzdme.zza, null));
        r17.zzg(new zzcuh(this.zzh, this.zzj));
        zzcsc r5 = new zzcsc(this.zzf);
    L26:
        r17.zzc(r5);
        zzctg r110 = r17.zzk();
        if (((Boolean) zzbgd.zzc.zze()).booleanValue() == false) goto L29;
        zzfmn r111 = r110.zzj();
        r111.zzd(r4);
        r111.zzb(r11.zzp);
        r111.zzg(r11.zzm);
        zzfmn r7 = r111;
    L30:
        zzcvx r112 = r110.zzd();
        com.google.common.util.concurrent.m r113 = r112.zzi(r112.zzj());
        this.zzl = r113;
        zzgft.zzr(r113, new zzfde(this, r14, r7, r8, r110), this.zzb);
        return true;
    L29:
        r7 = null;
        goto L30
    L25:
        r17 = this.zzc.zze();
        zzcyt r114 = new zzcyt();
        r114.zze(this.zza);
        r114.zzi(r1);
        r17.zzi(r114.zzj());
        zzdfa r115 = new zzdfa();
        r115.zzj(this.zzd, this.zzb);
        r115.zza(this.zzd, this.zzb);
        r115.zza(this.zze, this.zzb);
        r115.zzl(this.zzd, this.zzb);
        r115.zzd(this.zzd, this.zzb);
        r115.zze(this.zzd, this.zzb);
        r115.zzf(this.zzd, this.zzb);
        r115.zzb(this.zzd, this.zzb);
        r115.zzk(this.zzd, this.zzb);
        r115.zzi(this.zzd, this.zzb);
        r17.zzf(r115.zzn());
        r17.zze(new zzenl(this.zzg));
        r17.zzd(new zzdjy(zzdme.zza, null));
        r17.zzg(new zzcuh(this.zzh, this.zzj));
        r5 = new zzcsc(this.zzf);
        goto L26
    L12:
        if (r11.zzf == false) goto L14;
        this.zzc.zzl().zzo(true);
        goto L14
    }

    public final ViewGroup zzd() {
        return this.zzf;
    }

    public final zzfhm zzi() {
        return this.zzk;
    }

    final /* synthetic */ void zzm() {
        this.zzd.zzdB(zzfiq.zzd(6, null, null));
    }

    public final void zzn() {
        zzdeh r0 = this.zzj;
        this.zzh.zzd(r0.zzc());
    }

    public final void zzo(com.google.android.gms.ads.internal.client.zzbe r2) {
        this.zze.zza(r2);
    }

    public final void zzp(zzdcb r3) {
        Executor r0 = this.zzb;
        this.zzh.zzo(r3, r0);
    }

    public final void zzq(zzbfk r1) {
        this.zzg = r1;
    }

    public final boolean zzr() {
        Object r0 = this.zzf.getParent();
        if ((r0 instanceof View) == true) goto L6;
        return false;
    L6:
        View r1 = (View) r0;
        com.google.android.gms.ads.internal.zzu.zzp();
        return com.google.android.gms.ads.internal.util.zzt.zzW(r1, r1.getContext());
    }
}
