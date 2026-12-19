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
public final class zzfgk extends zzbyz {
    private final zzfgg zza;
    private final zzffw zzb;
    private final String zzc;
    private final zzfhg zzd;
    private final Context zze;
    private final VersionInfoParcel zzf;
    private final zzaxd zzg;
    private final zzdvc zzh;

    @Nullable
    private zzdrh zzi;
    private boolean zzj;

    public zzfgk(@Nullable String r1, zzfgg r2, Context r3, zzffw r4, zzfhg r5, VersionInfoParcel r6, zzaxd r7, zzdvc r8) {
        this.zzc = r1;
        this.zza = r2;
        this.zzb = r4;
        this.zzd = r5;
        this.zze = r3;
        this.zzf = r6;
        zzbeg r9 = zzbep.zzaE;
        this.zzj = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r9)).booleanValue();
        this.zzg = r7;
        this.zzh = r8;
    }

    static /* bridge */ /* synthetic */ zzdrh zzr(zzfgk r0) {
        return r0.zzi;
    }

    static /* bridge */ /* synthetic */ zzfhg zzs(zzfgk r0) {
        return r0.zzd;
    }

    static /* bridge */ /* synthetic */ void zzt(zzfgk r0, zzdrh r1) {
        r0.zzi = r1;
    }

    private final synchronized void zzu(com.google.android.gms.ads.internal.client.zzl r5, zzbzh r6, int r7) throws RemoteException {
        monitor-enter(this);
        boolean r1 = false;
        if (((Boolean) zzbgi.zzl.zze()).booleanValue() == false) goto L8;
        zzbeg r0 = zzbep.zzlg;     // Catch: Throwable -> L27
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L8;
        r1 = true;
    L8:
        int r2 = this.zzf.clientJarVersion;     // Catch: Throwable -> L27
        zzbeg r3 = zzbep.zzlh;     // Catch: Throwable -> L27
        if (r2 < ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r3)).intValue()) goto L11;
        if (r1 == false) goto L11;
    L12:
        this.zzb.zzk(r6);     // Catch: Throwable -> L27
        com.google.android.gms.ads.internal.zzu.zzp();     // Catch: Throwable -> L27
        if (com.google.android.gms.ads.internal.util.zzt.zzH(this.zze) == false) goto L21;
        if (r5.zzs != null) goto L21;
        com.google.android.gms.ads.internal.util.client.zzm.zzg("Failed to load the ad because app ID is missing.");     // Catch: Throwable -> L27
        this.zzb.zzdB(zzfiq.zzd(4, null, null));     // Catch: Throwable -> L27
        monitor-exit(this);
        return;
    L21:
        if (this.zzi == null) goto L24;
        monitor-exit(this);
        return;
    L24:
        zzffy r8 = new zzffy(null);     // Catch: Throwable -> L27
        this.zza.zzj(r7);     // Catch: Throwable -> L27
        this.zza.zzb(r5, this.zzc, r8, new zzfgj(this));     // Catch: Throwable -> L27
        monitor-exit(this);
        return;
    L11:
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");     // Catch: Throwable -> L27
    L27:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzbza
    public final Bundle zzb() {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        zzdrh r0 = this.zzi;
        if (r0 == null) goto L6;
        return r0.zza();
    L6:
        return new Bundle();
    }

    @Override // com.google.android.gms.internal.ads.zzbza
    @Nullable
    public final com.google.android.gms.ads.internal.client.zzdn zzc() {
        zzbeg r0 = zzbep.zzgW;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L11;
        zzdrh r1 = this.zzi;
        if (r1 != null) goto L8;
        return null;
    L8:
        return r1.zzl();
    L11:
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzbza
    @Nullable
    public final zzbyx zzd() {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        zzdrh r0 = this.zzi;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzbza
    @Nullable
    public final synchronized String zze() throws RemoteException {
        monitor-enter(this);
        zzdrh r0 = this.zzi;     // Catch: Throwable -> L13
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

    @Override // com.google.android.gms.internal.ads.zzbza
    public final synchronized void zzf(com.google.android.gms.ads.internal.client.zzl r2, zzbzh r3) throws RemoteException {
        monitor-enter(this);
        zzu(r2, r3, 2);     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzbza
    public final synchronized void zzg(com.google.android.gms.ads.internal.client.zzl r2, zzbzh r3) throws RemoteException {
        monitor-enter(this);
        zzu(r2, r3, 3);     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzbza
    public final synchronized void zzh(boolean r2) {
        monitor-enter(this);
        Preconditions.checkMainThread("setImmersiveMode must be called on the main UI thread.");     // Catch: Throwable -> L6
        this.zzj = r2;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzbza
    public final void zzi(com.google.android.gms.ads.internal.client.zzdd r3) {
        if (r3 != null) goto L5;
        this.zzb.zzg(null);
        return;
    L5:
        this.zzb.zzg(new zzfgi(this, r3));
    }

    @Override // com.google.android.gms.internal.ads.zzbza
    public final void zzj(com.google.android.gms.ads.internal.client.zzdg r3) {
        Preconditions.checkMainThread("setOnPaidEventListener must be called on the main UI thread.");
    L7:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzf("Error in making CSI ping for reporting paid event callback", e);
    L9:
        this.zzb.zzi(r3);
        return;
    L4:
        if (r3.zzf() == true) goto L9;
        this.zzh.zze();     // Catch: RemoteException -> L7
        goto L9
    }

    @Override // com.google.android.gms.internal.ads.zzbza
    public final void zzk(zzbzd r2) {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        this.zzb.zzj(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzbza
    public final synchronized void zzl(zzbzo r3) {
        monitor-enter(this);
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");     // Catch: Throwable -> L6
        zzfhg r0 = this.zzd;     // Catch: Throwable -> L6
        r0.zza = r3.zza;     // Catch: Throwable -> L6
        r0.zzb = r3.zzb;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzbza
    public final synchronized void zzm(IObjectWrapper r2) throws RemoteException {
        monitor-enter(this);
        zzn(r2, this.zzj);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzbza
    public final synchronized void zzn(IObjectWrapper r3, boolean r4) throws RemoteException {
        monitor-enter(this);
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");     // Catch: Throwable -> L14
        if (this.zzi != null) goto L8;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Rewarded can not be shown before loaded");     // Catch: Throwable -> L14
        this.zzb.zzq(zzfiq.zzd(9, null, null));     // Catch: Throwable -> L14
        monitor-exit(this);
        return;
    L8:
        zzbeg r0 = zzbep.zzcH;     // Catch: Throwable -> L14
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L11;
        this.zzg.zzc().zzn(new Throwable().getStackTrace());     // Catch: Throwable -> L14
    L11:
        Activity r5 = (Activity) ObjectWrapper.unwrap(r3);     // Catch: Throwable -> L14
        this.zzi.zzh(r4, r5);     // Catch: Throwable -> L14
        monitor-exit(this);
        return;
    L14:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzbza
    public final boolean zzo() {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        zzdrh r0 = this.zzi;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.zzf() == true) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzbza
    public final void zzp(zzbzi r2) {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        this.zzb.zzo(r2);
    }
}
