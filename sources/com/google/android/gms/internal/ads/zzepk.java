package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public final class zzepk extends com.google.android.gms.ads.internal.client.zzbt {
    private final com.google.android.gms.ads.internal.client.zzq zza;
    private final Context zzb;
    private final zzfew zzc;
    private final String zzd;
    private final VersionInfoParcel zze;
    private final zzepc zzf;
    private final zzffw zzg;
    private final zzaxd zzh;
    private final zzdvc zzi;

    @Nullable
    private zzdig zzj;
    private boolean zzk;

    public zzepk(Context r1, com.google.android.gms.ads.internal.client.zzq r2, String r3, zzfew r4, zzepc r5, zzffw r6, VersionInfoParcel r7, zzaxd r8, zzdvc r9) {
        this.zza = r2;
        this.zzd = r3;
        this.zzb = r1;
        this.zzc = r4;
        this.zzf = r5;
        this.zzg = r6;
        this.zze = r7;
        zzbeg r10 = zzbep.zzaE;
        this.zzk = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r10)).booleanValue();
        this.zzh = r8;
        this.zzi = r9;
    }

    static /* bridge */ /* synthetic */ zzdig zzb(zzepk r0) {
        return r0.zzj;
    }

    static /* bridge */ /* synthetic */ void zzc(zzepk r0, zzdig r1) {
        r0.zzj = r1;
    }

    private final synchronized boolean zze() {
        monitor-enter(this);
        zzdig r0 = this.zzj;     // Catch: Throwable -> L11
        if (r0 == null) goto L10;
        if (r0.zza() == true) goto L10;
        boolean r1 = true;
    L8:
        monitor-exit(this);
        return r1;
    L10:
        r1 = false;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzA() {
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final synchronized void zzB() {
        monitor-enter(this);
        Preconditions.checkMainThread("resume must be called on the main UI thread.");     // Catch: Throwable -> L10
        zzdig r0 = this.zzj;     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        r0.zzm().zzc(null);     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzC(com.google.android.gms.ads.internal.client.zzbe r1) {
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzD(com.google.android.gms.ads.internal.client.zzbh r2) {
        Preconditions.checkMainThread("setAdListener must be called on the main UI thread.");
        this.zzf.zzj(r2);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzE(com.google.android.gms.ads.internal.client.zzby r1) {
        Preconditions.checkMainThread("setAdMetadataListener must be called on the main UI thread.");
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzF(com.google.android.gms.ads.internal.client.zzq r1) {
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzG(com.google.android.gms.ads.internal.client.zzcb r2) {
        Preconditions.checkMainThread("setAppEventListener must be called on the main UI thread.");
        this.zzf.zzm(r2);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzH(zzbcj r1) {
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzI(com.google.android.gms.ads.internal.client.zzw r1) {
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzJ(com.google.android.gms.ads.internal.client.zzci r2) {
        this.zzf.zzn(r2);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzK(com.google.android.gms.ads.internal.client.zzdu r1) {
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final synchronized void zzL(boolean r2) {
        monitor-enter(this);
        Preconditions.checkMainThread("setImmersiveMode must be called on the main UI thread.");     // Catch: Throwable -> L6
        this.zzk = r2;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzM(zzbvp r1) {
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzN(boolean r1) {
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final synchronized void zzO(zzbfk r2) {
        monitor-enter(this);
        Preconditions.checkMainThread("setOnCustomRenderedAdLoadedListener must be called on the main UI thread.");     // Catch: Throwable -> L6
        this.zzc.zzi(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzP(com.google.android.gms.ads.internal.client.zzdg r3) {
        Preconditions.checkMainThread("setPaidEventListener must be called on the main UI thread.");
    L7:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzf("Error in making CSI ping for reporting paid event callback", e);
    L9:
        this.zzf.zzl(r3);
        return;
    L4:
        if (r3.zzf() == true) goto L9;
        this.zzi.zze();     // Catch: RemoteException -> L7
        goto L9
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzQ(zzbvs r1, String r2) {
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzR(String r1) {
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzS(zzbyn r2) {
        this.zzg.zzm(r2);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzT(String r1) {
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzU(com.google.android.gms.ads.internal.client.zzfk r1) {
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final synchronized void zzW(IObjectWrapper r3) {
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L4:
        if (this.zzj != null) goto L8;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Interstitial can not be shown before loaded.");     // Catch: Throwable -> L14
        this.zzf.zzq(zzfiq.zzd(9, null, null));     // Catch: Throwable -> L14
        monitor-exit(this);
        return;
    L8:
        zzbeg r0 = zzbep.zzcH;     // Catch: Throwable -> L14
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L11;
        this.zzh.zzc().zzn(new Throwable().getStackTrace());     // Catch: Throwable -> L14
    L11:
        Activity r4 = (Activity) ObjectWrapper.unwrap(r3);     // Catch: Throwable -> L14
        this.zzj.zzc(this.zzk, r4);     // Catch: Throwable -> L14
        monitor-exit(this);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final synchronized void zzX() {
        monitor-enter(this);
        Preconditions.checkMainThread("showInterstitial must be called on the main UI thread.");     // Catch: Throwable -> L14
        if (this.zzj != null) goto L8;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Interstitial can not be shown before loaded.");     // Catch: Throwable -> L14
        this.zzf.zzq(zzfiq.zzd(9, null, null));     // Catch: Throwable -> L14
        monitor-exit(this);
        return;
    L8:
        zzbeg r0 = zzbep.zzcH;     // Catch: Throwable -> L14
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L11;
        this.zzh.zzc().zzn(new Throwable().getStackTrace());     // Catch: Throwable -> L14
    L11:
        this.zzj.zzc(this.zzk, null);     // Catch: Throwable -> L14
        monitor-exit(this);
        return;
    L14:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final synchronized boolean zzY() {
        monitor-enter(this);
        monitor-exit(this);
        return false;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final synchronized boolean zzZ() {
        monitor-enter(this);
        boolean r0 = this.zzc.zza();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final synchronized boolean zzaa() {
        monitor-enter(this);
        Preconditions.checkMainThread("isLoaded must be called on the main UI thread.");     // Catch: Throwable -> L6
        boolean r0 = zze();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final synchronized boolean zzab(com.google.android.gms.ads.internal.client.zzl r6) {
        monitor-enter(this);
    L27:
        th = move-exception;
        throw th;
    L4:
        if (((Boolean) zzbgi.zzi.zze()).booleanValue() == false) goto L8;
        zzbeg r0 = zzbep.zzlg;     // Catch: Throwable -> L27
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L8;
        boolean r1 = true;
    L9:
        int r2 = this.zze.clientJarVersion;     // Catch: Throwable -> L27
        zzbeg r3 = zzbep.zzlh;     // Catch: Throwable -> L27
        if (r2 < ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r3)).intValue()) goto L12;
        if (r1 == false) goto L12;
    L13:
        com.google.android.gms.ads.internal.zzu.zzp();     // Catch: Throwable -> L27
        if (com.google.android.gms.ads.internal.util.zzt.zzH(this.zzb) == false) goto L21;
        if (r6.zzs != null) goto L21;
        com.google.android.gms.ads.internal.util.client.zzm.zzg("Failed to load the ad because app ID is missing.");     // Catch: Throwable -> L27
        zzepc r7 = this.zzf;     // Catch: Throwable -> L27
        if (r7 == null) goto L25;
        r7.zzdB(zzfiq.zzd(4, null, null));     // Catch: Throwable -> L27
    L25:
        monitor-exit(this);
        return false;
    L21:
        if (zze() == true) goto L25;
        zzfil.zza(this.zzb, r6.zzf);     // Catch: Throwable -> L27
        this.zzj = null;     // Catch: Throwable -> L27
        boolean r8 = this.zzc.zzb(r6, this.zzd, new zzfep(this.zza), new zzepj(this));     // Catch: Throwable -> L27
        monitor-exit(this);
        return r8;
    L12:
        Preconditions.checkMainThread("loadAd must be called on the main UI thread.");     // Catch: Throwable -> L27
    L8:
        r1 = false;
        goto L9
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzac(com.google.android.gms.ads.internal.client.zzcf r1) {
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final Bundle zzd() {
        Preconditions.checkMainThread("getAdMetadata must be called on the main UI thread.");
        return new Bundle();
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final com.google.android.gms.ads.internal.client.zzq zzg() {
        return null;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final com.google.android.gms.ads.internal.client.zzbh zzi() {
        return this.zzf.zzg();
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final com.google.android.gms.ads.internal.client.zzcb zzj() {
        return this.zzf.zzi();
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    @Nullable
    public final synchronized com.google.android.gms.ads.internal.client.zzdn zzk() {
        monitor-enter(this);
        zzbeg r0 = zzbep.zzgW;     // Catch: Throwable -> L14
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L12;
        zzdig r1 = this.zzj;     // Catch: Throwable -> L14
        if (r1 == null) goto L12;
        zzcze r2 = r1.zzl();     // Catch: Throwable -> L14
        monitor-exit(this);
        return r2;
    L12:
        monitor-exit(this);
        return null;
    L14:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final com.google.android.gms.ads.internal.client.zzdq zzl() {
        return null;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final IObjectWrapper zzn() {
        return null;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final synchronized String zzr() {
        monitor-enter(this);
        String r0 = this.zzd;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    @Nullable
    public final synchronized String zzs() {
        monitor-enter(this);
        zzdig r0 = this.zzj;     // Catch: Throwable -> L13
        if (r0 == null) goto L11;
        if (r0.zzl() == null) goto L11;
        String r1 = r0.zzl().zzg();     // Catch: Throwable -> L13
        monitor-exit(this);
        return r1;
    L11:
        monitor-exit(this);
        return null;
    L13:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    @Nullable
    public final synchronized String zzt() {
        monitor-enter(this);
        zzdig r0 = this.zzj;     // Catch: Throwable -> L13
        if (r0 == null) goto L11;
        if (r0.zzl() == null) goto L11;
        String r1 = r0.zzl().zzg();     // Catch: Throwable -> L13
        monitor-exit(this);
        return r1;
    L11:
        monitor-exit(this);
        return null;
    L13:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final synchronized void zzx() {
        monitor-enter(this);
        Preconditions.checkMainThread("destroy must be called on the main UI thread.");     // Catch: Throwable -> L10
        zzdig r0 = this.zzj;     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        r0.zzm().zza(null);     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzy(com.google.android.gms.ads.internal.client.zzl r2, com.google.android.gms.ads.internal.client.zzbk r3) {
        this.zzf.zzk(r3);
        zzab(r2);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final synchronized void zzz() {
        monitor-enter(this);
        Preconditions.checkMainThread("pause must be called on the main UI thread.");     // Catch: Throwable -> L10
        zzdig r0 = this.zzj;     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        r0.zzm().zzb(null);     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }
}
