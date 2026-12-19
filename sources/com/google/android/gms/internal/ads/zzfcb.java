package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Pair;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.internal.Preconditions;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzfcb implements zzeps {
    protected final zzcjd zza;
    private final Context zzb;
    private final Executor zzc;
    private final zzfcr zzd;
    private final zzfek zze;
    private final VersionInfoParcel zzf;
    private final ViewGroup zzg;
    private final zzfmq zzh;
    private final zzfhm zzi;

    @Nullable
    private com.google.common.util.concurrent.m zzj;

    protected zzfcb(Context r1, Executor r2, zzcjd r3, zzfek r4, zzfcr r5, zzfhm r6, VersionInfoParcel r7) {
        this.zzb = r1;
        this.zzc = r2;
        this.zza = r3;
        this.zze = r4;
        this.zzd = r5;
        this.zzi = r6;
        this.zzf = r7;
        this.zzg = new FrameLayout(r1);
        this.zzh = r3.zzz();
    }

    public static /* synthetic */ zzcyr zzc(zzfcb r0, zzfei r1) {
        return r0.zzm(r1);
    }

    static /* bridge */ /* synthetic */ zzcyr zzd(zzfcb r0, zzfei r1) {
        return r0.zzm(r1);
    }

    static /* bridge */ /* synthetic */ zzfcr zzf(zzfcb r0) {
        return r0.zzd;
    }

    static /* bridge */ /* synthetic */ zzfek zzg(zzfcb r0) {
        return r0.zze;
    }

    static /* bridge */ /* synthetic */ zzfmq zzh(zzfcb r0) {
        return r0.zzh;
    }

    static /* bridge */ /* synthetic */ Executor zzi(zzfcb r0) {
        return r0.zzc;
    }

    static /* bridge */ /* synthetic */ void zzj(zzfcb r0, com.google.common.util.concurrent.m r1) {
        r0.zzj = null;
    }

    private final synchronized zzcyr zzm(zzfei r5) {
        monitor-enter(this);
        zzfca r6 = (zzfca) r5;     // Catch: Throwable -> L11
        zzbeg r0 = zzbep.zzil;     // Catch: Throwable -> L11
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L8;
        zzcsc r1 = new zzcsc(this.zzg);     // Catch: Throwable -> L11
        zzcyt r2 = new zzcyt();     // Catch: Throwable -> L11
        r2.zze(this.zzb);     // Catch: Throwable -> L11
        r2.zzi(r6.zza);     // Catch: Throwable -> L11
        zzcyv r7 = r2.zzj();     // Catch: Throwable -> L11
        zzdfa r3 = new zzdfa();     // Catch: Throwable -> L11
        r3.zzc(this.zzd, this.zzc);     // Catch: Throwable -> L11
        r3.zzl(this.zzd, this.zzc);     // Catch: Throwable -> L11
        zzcyr r8 = zze(r1, r7, r3.zzn());     // Catch: Throwable -> L11
        monitor-exit(this);
        return r8;
    L8:
        zzfcr r4 = zzfcr.zzi(this.zzd);     // Catch: Throwable -> L11
        zzdfa r9 = new zzdfa();     // Catch: Throwable -> L11
        r9.zzb(r4, this.zzc);     // Catch: Throwable -> L11
        r9.zzg(r4, this.zzc);     // Catch: Throwable -> L11
        r9.zzh(r4, this.zzc);     // Catch: Throwable -> L11
        r9.zzi(r4, this.zzc);     // Catch: Throwable -> L11
        r9.zzc(r4, this.zzc);     // Catch: Throwable -> L11
        r9.zzl(r4, this.zzc);     // Catch: Throwable -> L11
        r9.zzm(r4);     // Catch: Throwable -> L11
        zzcsc r10 = new zzcsc(this.zzg);     // Catch: Throwable -> L11
        zzcyt r11 = new zzcyt();     // Catch: Throwable -> L11
        r11.zze(this.zzb);     // Catch: Throwable -> L11
        r11.zzi(r6.zza);     // Catch: Throwable -> L11
        zzcyr r12 = zze(r10, r11.zzj(), r9.zzn());     // Catch: Throwable -> L11
        monitor-exit(this);
        return r12;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzeps
    public final boolean zza() {
        com.google.common.util.concurrent.m r0 = this.zzj;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.isDone() == true) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzeps
    public final synchronized boolean zzb(com.google.android.gms.ads.internal.client.zzl r9, String r10, zzepq r11, zzepr r12) throws RemoteException {
        monitor-enter(this);
    L35:
        th = move-exception;
        throw th;
    L4:
        if (((Boolean) zzbgi.zzd.zze()).booleanValue() == true) goto L6;
    L8:
        boolean r13 = false;
    L10:
        if (this.zzf.clientJarVersion < ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzlh)).intValue()) goto L12;
        if (r13 == false) goto L12;
    L13:
        if (r10 != null) goto L18;
        com.google.android.gms.ads.internal.util.client.zzm.zzg("Ad unit ID should not be null for app open ad.");     // Catch: Throwable -> L35
        this.zzc.execute(new zzfbv(this));     // Catch: Throwable -> L35
        monitor-exit(this);
        return false;
    L18:
        if (this.zzj == null) goto L22;
        monitor-exit(this);
        return false;
    L22:
        if (((Boolean) zzbgd.zzc.zze()).booleanValue() == false) goto L26;
        zzfek r14 = this.zze;     // Catch: Throwable -> L35
        if (r14.zzd() == null) goto L26;
        zzfmn r15 = ((zzcrp) r14.zzd()).zzh();     // Catch: Throwable -> L35
        r15.zzd(zzfmw.zzf);     // Catch: Throwable -> L35
        r15.zzb(r9.zzp);     // Catch: Throwable -> L35
        r15.zzg(r9.zzm);     // Catch: Throwable -> L35
        zzfmn r4 = r15;
    L27:
        zzfil.zza(this.zzb, r9.zzf);     // Catch: Throwable -> L35
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zziU)).booleanValue() == true) goto L30;
    L32:
        Bundle r16 = zzdun.zza(new Pair[]{new Pair(zzdul.zza.zza(), Long.valueOf(r9.zzz)), new Pair(zzdul.zzb.zza(), Long.valueOf(com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis()))});     // Catch: Throwable -> L35
        zzfhm r1 = this.zzi;     // Catch: Throwable -> L35
        r1.zzt(r10);     // Catch: Throwable -> L35
        r1.zzs(com.google.android.gms.ads.internal.client.zzq.zzb());     // Catch: Throwable -> L35
        r1.zzH(r9);     // Catch: Throwable -> L35
        r1.zzA(r16);     // Catch: Throwable -> L35
        Context r17 = this.zzb;     // Catch: Throwable -> L35
        zzfho r18 = r1.zzJ();     // Catch: Throwable -> L35
        zzfmc r5 = zzfmb.zzb(r17, zzfmm.zza(r18), zzfmw.zzf, r9);     // Catch: Throwable -> L35
        zzfca r6 = new zzfca(null);     // Catch: Throwable -> L35
        r6.zza = r18;     // Catch: Throwable -> L35
        com.google.common.util.concurrent.m r19 = this.zze.zzc(new zzfel(r6, null), new zzfbw(this), null);     // Catch: Throwable -> L35
        this.zzj = r19;     // Catch: Throwable -> L35
        zzgft.zzr(r19, new zzfby(this, r12, r4, r5, r6), this.zzc);     // Catch: Throwable -> L35
        monitor-exit(this);
        return true;
    L30:
        if (r9.zzf == false) goto L32;
        this.zza.zzl().zzo(true);     // Catch: Throwable -> L35
    L26:
        r4 = null;
    L12:
        Preconditions.checkMainThread("loadAd must be called on the main UI thread.");     // Catch: Throwable -> L35
        goto L13
    L6:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzlg)).booleanValue() == false) goto L8;
        r13 = true;
        goto L10
    }

    protected abstract zzcyr zze(zzcsc r1, zzcyv r2, zzdfc r3);

    final /* synthetic */ void zzk() {
        this.zzd.zzdB(zzfiq.zzd(6, null, null));
    }

    public final void zzl(com.google.android.gms.ads.internal.client.zzw r2) {
        this.zzi.zzu(r2);
    }
}
