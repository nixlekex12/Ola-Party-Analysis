package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.Collections;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeoi extends com.google.android.gms.ads.internal.client.zzbt implements zzdcb {
    private final Context zza;
    private final zzfdf zzb;
    private final String zzc;
    private final zzepc zzd;
    private com.google.android.gms.ads.internal.client.zzq zze;
    private final zzfhm zzf;
    private final VersionInfoParcel zzg;
    private final zzdvc zzh;

    @Nullable
    private zzcsf zzi;

    public zzeoi(Context r1, com.google.android.gms.ads.internal.client.zzq r2, String r3, zzfdf r4, zzepc r5, VersionInfoParcel r6, zzdvc r7) {
        this.zza = r1;
        this.zzb = r4;
        this.zze = r2;
        this.zzc = r3;
        this.zzd = r5;
        this.zzf = r4.zzi();
        this.zzg = r6;
        this.zzh = r7;
        r4.zzp(this);
    }

    static /* bridge */ /* synthetic */ zzcsf zzb(zzeoi r0) {
        return r0.zzi;
    }

    static /* bridge */ /* synthetic */ void zzc(zzeoi r0, zzcsf r1) {
        r0.zzi = r1;
    }

    private final synchronized void zze(com.google.android.gms.ads.internal.client.zzq r2) {
        monitor-enter(this);
        this.zzf.zzs(r2);     // Catch: Throwable -> L6
        boolean r3 = this.zze.zzn;     // Catch: Throwable -> L6
        this.zzf.zzy(r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    private final synchronized boolean zzf(com.google.android.gms.ads.internal.client.zzl r5) throws RemoteException {
        monitor-enter(this);
    L19:
        th = move-exception;
        throw th;
    L4:
        if (zzh() == false) goto L6;
        Preconditions.checkMainThread("loadAd must be called on the main UI thread.");     // Catch: Throwable -> L19
    L6:
        com.google.android.gms.ads.internal.zzu.zzp();     // Catch: Throwable -> L19
        if (com.google.android.gms.ads.internal.util.zzt.zzH(this.zza) == true) goto L9;
    L16:
        zzfil.zza(this.zza, r5.zzf);     // Catch: Throwable -> L19
        boolean r6 = this.zzb.zzb(r5, this.zzc, null, new zzeoh(this));     // Catch: Throwable -> L19
        monitor-exit(this);
        return r6;
    L9:
        if (r5.zzs != null) goto L16;
        com.google.android.gms.ads.internal.util.client.zzm.zzg("Failed to load the ad because app ID is missing.");     // Catch: Throwable -> L19
        zzepc r7 = this.zzd;     // Catch: Throwable -> L19
        if (r7 == null) goto L14;
        r7.zzdB(zzfiq.zzd(4, null, null));     // Catch: Throwable -> L19
    L14:
        monitor-exit(this);
        return false;
    }

    private final boolean zzh() {
        if (((Boolean) zzbgi.zzf.zze()).booleanValue() == false) goto L7;
        zzbeg r0 = zzbep.zzlg;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L7;
        boolean r1 = true;
    L8:
        int r3 = this.zzg.clientJarVersion;
        zzbeg r4 = zzbep.zzlh;
        if (r3 < ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r4)).intValue()) goto L13;
        if (r1 == false) goto L13;
        return false;
    L13:
        return true;
    L7:
        r1 = false;
        goto L8
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final synchronized void zzA() {
        monitor-enter(this);
        Preconditions.checkMainThread("recordManualImpression must be called on the main UI thread.");     // Catch: Throwable -> L10
        zzcsf r0 = this.zzi;     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        r0.zzg();     // Catch: Throwable -> L10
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
    public final synchronized void zzB() {
        monitor-enter(this);
    L17:
        th = move-exception;
        throw th;
    L4:
        if (((Boolean) zzbgi.zzh.zze()).booleanValue() == false) goto L9;
        zzbeg r0 = zzbep.zzlc;     // Catch: Throwable -> L17
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L9;
        int r1 = this.zzg.clientJarVersion;     // Catch: Throwable -> L17
        zzbeg r2 = zzbep.zzli;     // Catch: Throwable -> L17
        if (r1 < ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r2)).intValue()) goto L9;
    L10:
        zzcsf r3 = this.zzi;     // Catch: Throwable -> L17
        if (r3 == null) goto L15;
        r3.zzm().zzc(null);     // Catch: Throwable -> L17
        monitor-exit(this);
        return;
    L15:
        monitor-exit(this);
        return;
    L9:
        Preconditions.checkMainThread("resume must be called on the main UI thread.");     // Catch: Throwable -> L17
        goto L10
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzC(com.google.android.gms.ads.internal.client.zzbe r2) {
        if (zzh() == false) goto L5;
        Preconditions.checkMainThread("setAdListener must be called on the main UI thread.");
    L5:
        this.zzb.zzo(r2);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzD(com.google.android.gms.ads.internal.client.zzbh r2) {
        if (zzh() == false) goto L5;
        Preconditions.checkMainThread("setAdListener must be called on the main UI thread.");
    L5:
        this.zzd.zzj(r2);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzE(com.google.android.gms.ads.internal.client.zzby r1) {
        Preconditions.checkMainThread("setAdMetadataListener must be called on the main UI thread.");
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final synchronized void zzF(com.google.android.gms.ads.internal.client.zzq r3) {
        monitor-enter(this);
        Preconditions.checkMainThread("setAdSize must be called on the main UI thread.");     // Catch: Throwable -> L10
        this.zzf.zzs(r3);     // Catch: Throwable -> L10
        this.zze = r3;     // Catch: Throwable -> L10
        zzcsf r0 = this.zzi;     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        r0.zzh(this.zzb.zzd(), r3);     // Catch: Throwable -> L10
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
    public final void zzG(com.google.android.gms.ads.internal.client.zzcb r2) {
        if (zzh() == false) goto L5;
        Preconditions.checkMainThread("setAppEventListener must be called on the main UI thread.");
    L5:
        this.zzd.zzm(r2);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzH(zzbcj r1) {
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzI(com.google.android.gms.ads.internal.client.zzw r1) {
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzJ(com.google.android.gms.ads.internal.client.zzci r1) {
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzK(com.google.android.gms.ads.internal.client.zzdu r1) {
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzL(boolean r1) {
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzM(zzbvp r1) {
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final synchronized void zzN(boolean r2) {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (zzh() == false) goto L6;
        Preconditions.checkMainThread("setManualImpressionsEnabled must be called from the main thread.");     // Catch: Throwable -> L9
    L6:
        this.zzf.zzB(r2);     // Catch: Throwable -> L9
        monitor-exit(this);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final synchronized void zzO(zzbfk r2) {
        monitor-enter(this);
        Preconditions.checkMainThread("setOnCustomRenderedAdLoadedListener must be called on the main UI thread.");     // Catch: Throwable -> L6
        this.zzb.zzq(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzP(com.google.android.gms.ads.internal.client.zzdg r3) {
        if (zzh() == false) goto L13;
        Preconditions.checkMainThread("setPaidEventListener must be called on the main UI thread.");
    L13:
    L9:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzf("Error in making CSI ping for reporting paid event callback", e);
    L11:
        this.zzd.zzl(r3);
        return;
    L6:
        if (r3.zzf() == true) goto L11;
        this.zzh.zze();     // Catch: RemoteException -> L9
        goto L11
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzQ(zzbvs r1, String r2) {
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzR(String r1) {
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzS(zzbyn r1) {
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzT(String r1) {
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final synchronized void zzU(com.google.android.gms.ads.internal.client.zzfk r2) {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (zzh() == false) goto L6;
        Preconditions.checkMainThread("setVideoOptions must be called on the main UI thread.");     // Catch: Throwable -> L9
    L6:
        this.zzf.zzI(r2);     // Catch: Throwable -> L9
        monitor-exit(this);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzW(IObjectWrapper r1) {
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzX() {
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final synchronized boolean zzY() {
        monitor-enter(this);
        zzcsf r0 = this.zzi;     // Catch: Throwable -> L11
        if (r0 == null) goto L10;
        if (r0.zzr() == false) goto L10;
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
    public final synchronized boolean zzZ() {
        monitor-enter(this);
        boolean r0 = this.zzb.zza();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzdcb
    public final synchronized void zza() {
        monitor-enter(this);
    L22:
        th = move-exception;
        throw th;
    L4:
        if (this.zzb.zzr() == false) goto L19;
        com.google.android.gms.ads.internal.client.zzq r0 = this.zzf.zzh();     // Catch: Throwable -> L22
        zzcsf r1 = this.zzi;     // Catch: Throwable -> L22
        if (r1 != null) goto L8;
    L12:
        zze(r0);     // Catch: Throwable -> L22
        this.zzf.zzx(true);     // Catch: Throwable -> L22
        zzf(this.zzf.zzf());     // Catch: RemoteException -> L15 Throwable -> L22
    L16:
        this.zzf.zzx(false);     // Catch: Throwable -> L22
        monitor-exit(this);
        return;
    L15:
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Failed to refresh the banner ad.");     // Catch: Throwable -> L22
        goto L16
    L8:
        if (r1.zzf() == null) goto L12;
        if (this.zzf.zzS() == false) goto L12;
        r0 = zzfhu.zza(this.zza, Collections.singletonList(this.zzi.zzf()));     // Catch: Throwable -> L22
        goto L12
    L19:
        this.zzb.zzn();     // Catch: Throwable -> L22
        monitor-exit(this);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final boolean zzaa() {
        return false;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final synchronized boolean zzab(com.google.android.gms.ads.internal.client.zzl r2) throws RemoteException {
        monitor-enter(this);
        zze(this.zze);     // Catch: Throwable -> L6
        boolean r3 = zzf(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final synchronized void zzac(com.google.android.gms.ads.internal.client.zzcf r2) {
        monitor-enter(this);
        Preconditions.checkMainThread("setCorrelationIdProvider must be called on the main UI thread");     // Catch: Throwable -> L6
        this.zzf.zzU(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final Bundle zzd() {
        Preconditions.checkMainThread("getAdMetadata must be called on the main UI thread.");
        return new Bundle();
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final synchronized com.google.android.gms.ads.internal.client.zzq zzg() {
        monitor-enter(this);
        Preconditions.checkMainThread("getAdSize must be called on the main UI thread.");     // Catch: Throwable -> L11
        zzcsf r0 = this.zzi;     // Catch: Throwable -> L11
        if (r0 == null) goto L8;
        com.google.android.gms.ads.internal.client.zzq r1 = zzfhu.zza(this.zza, Collections.singletonList(r0.zze()));     // Catch: Throwable -> L11
        monitor-exit(this);
        return r1;
    L8:
        com.google.android.gms.ads.internal.client.zzq r2 = this.zzf.zzh();     // Catch: Throwable -> L11
        monitor-exit(this);
        return r2;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final com.google.android.gms.ads.internal.client.zzbh zzi() {
        return this.zzd.zzg();
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final com.google.android.gms.ads.internal.client.zzcb zzj() {
        return this.zzd.zzi();
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    @Nullable
    public final synchronized com.google.android.gms.ads.internal.client.zzdn zzk() {
        monitor-enter(this);
        zzbeg r0 = zzbep.zzgW;     // Catch: Throwable -> L14
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L12;
        zzcsf r1 = this.zzi;     // Catch: Throwable -> L14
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
    @Nullable
    public final synchronized com.google.android.gms.ads.internal.client.zzdq zzl() {
        monitor-enter(this);
        Preconditions.checkMainThread("getVideoController must be called from the main thread.");     // Catch: Throwable -> L11
        zzcsf r0 = this.zzi;     // Catch: Throwable -> L11
        if (r0 == null) goto L9;
        com.google.android.gms.ads.internal.client.zzdq r1 = r0.zzd();     // Catch: Throwable -> L11
        monitor-exit(this);
        return r1;
    L9:
        monitor-exit(this);
        return null;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final IObjectWrapper zzn() {
        if (zzh() == false) goto L6;
        Preconditions.checkMainThread("getAdFrame must be called on the main UI thread.");
    L6:
        return ObjectWrapper.wrap(this.zzb.zzd());
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final synchronized String zzr() {
        monitor-enter(this);
        String r0 = this.zzc;     // Catch: Throwable -> L6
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
        zzcsf r0 = this.zzi;     // Catch: Throwable -> L13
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
        zzcsf r0 = this.zzi;     // Catch: Throwable -> L13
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
    L17:
        th = move-exception;
        throw th;
    L4:
        if (((Boolean) zzbgi.zze.zze()).booleanValue() == false) goto L9;
        zzbeg r0 = zzbep.zzld;     // Catch: Throwable -> L17
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L9;
        int r1 = this.zzg.clientJarVersion;     // Catch: Throwable -> L17
        zzbeg r2 = zzbep.zzli;     // Catch: Throwable -> L17
        if (r1 < ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r2)).intValue()) goto L9;
    L10:
        zzcsf r3 = this.zzi;     // Catch: Throwable -> L17
        if (r3 == null) goto L15;
        r3.zzb();     // Catch: Throwable -> L17
        monitor-exit(this);
        return;
    L15:
        monitor-exit(this);
        return;
    L9:
        Preconditions.checkMainThread("destroy must be called on the main UI thread.");     // Catch: Throwable -> L17
        goto L10
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzy(com.google.android.gms.ads.internal.client.zzl r1, com.google.android.gms.ads.internal.client.zzbk r2) {
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final synchronized void zzz() {
        monitor-enter(this);
    L17:
        th = move-exception;
        throw th;
    L4:
        if (((Boolean) zzbgi.zzg.zze()).booleanValue() == false) goto L9;
        zzbeg r0 = zzbep.zzle;     // Catch: Throwable -> L17
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L9;
        int r1 = this.zzg.clientJarVersion;     // Catch: Throwable -> L17
        zzbeg r2 = zzbep.zzli;     // Catch: Throwable -> L17
        if (r1 < ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r2)).intValue()) goto L9;
    L10:
        zzcsf r3 = this.zzi;     // Catch: Throwable -> L17
        if (r3 == null) goto L15;
        r3.zzm().zzb(null);     // Catch: Throwable -> L17
        monitor-exit(this);
        return;
    L15:
        monitor-exit(this);
        return;
    L9:
        Preconditions.checkMainThread("pause must be called on the main UI thread.");     // Catch: Throwable -> L17
        goto L10
    }
}
