package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfgq extends zzbyj {
    private final zzfgg zza;
    private final zzffw zzb;
    private final zzfhg zzc;

    @Nullable
    private zzdrh zzd;
    private boolean zze;

    public zzfgq(zzfgg r1, zzffw r2, zzfhg r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    static /* bridge */ /* synthetic */ zzdrh zzv(zzfgq r0) {
        return r0.zzd;
    }

    static /* bridge */ /* synthetic */ zzfhg zzw(zzfgq r0) {
        return r0.zzc;
    }

    static /* bridge */ /* synthetic */ void zzx(zzfgq r0, zzdrh r1) {
        r0.zzd = r1;
    }

    private final synchronized boolean zzy() {
        monitor-enter(this);
        zzdrh r0 = this.zzd;     // Catch: Throwable -> L11
        if (r0 == null) goto L10;
        if (r0.zze() == true) goto L10;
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

    @Override // com.google.android.gms.internal.ads.zzbyk
    public final Bundle zzb() {
        Preconditions.checkMainThread("getAdMetadata can only be called from the UI thread.");
        zzdrh r0 = this.zzd;
        if (r0 == null) goto L6;
        return r0.zza();
    L6:
        return new Bundle();
    }

    @Override // com.google.android.gms.internal.ads.zzbyk
    @Nullable
    public final synchronized com.google.android.gms.ads.internal.client.zzdn zzc() throws RemoteException {
        monitor-enter(this);
        zzbeg r0 = zzbep.zzgW;     // Catch: Throwable -> L14
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L12;
        zzdrh r1 = this.zzd;     // Catch: Throwable -> L14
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

    @Override // com.google.android.gms.internal.ads.zzbyk
    @Nullable
    public final synchronized String zzd() throws RemoteException {
        monitor-enter(this);
        zzdrh r0 = this.zzd;     // Catch: Throwable -> L13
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

    @Override // com.google.android.gms.internal.ads.zzbyk
    public final void zze() throws RemoteException {
        zzf(null);
    }

    @Override // com.google.android.gms.internal.ads.zzbyk
    public final synchronized void zzf(IObjectWrapper r3) {
        monitor-enter(this);
        Preconditions.checkMainThread("destroy must be called on the main UI thread.");     // Catch: Throwable -> L13
        Context r1 = null;
        this.zzb.zzg(null);     // Catch: Throwable -> L13
        if (this.zzd == null) goto L11;
        if (r3 == null) goto L8;
        r1 = (Context) ObjectWrapper.unwrap(r3);     // Catch: Throwable -> L13
    L8:
        this.zzd.zzm().zza(r1);     // Catch: Throwable -> L13
        monitor-exit(this);
        return;
    L11:
        monitor-exit(this);
        return;
    L13:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzbyk
    public final synchronized void zzg(zzbyo r5) throws RemoteException {
        monitor-enter(this);
        Preconditions.checkMainThread("loadAd must be called on the main UI thread.");     // Catch: Throwable -> L21
        String r0 = r5.zzb;     // Catch: Throwable -> L21
        zzbeg r1 = zzbep.zzfx;     // Catch: Throwable -> L21
        String r2 = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1);     // Catch: Throwable -> L21
        if (r2 == null) goto L13;
        if (r0 == null) goto L13;
        if (Pattern.matches(r2, r0) == false) goto L13;
    L16:
        monitor-exit(this);
        return;
    L10:
        e = move-exception;
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "NonagonUtil.isPatternMatched");     // Catch: Throwable -> L21
    L13:
        if (zzy() == false) goto L18;
        zzbeg r3 = zzbep.zzfz;     // Catch: Throwable -> L21
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r3)).booleanValue() == false) goto L16;
    L18:
        zzffy r4 = new zzffy(null);     // Catch: Throwable -> L21
        this.zzd = null;     // Catch: Throwable -> L21
        this.zza.zzj(1);     // Catch: Throwable -> L21
        this.zza.zzb(r5.zza, r5.zzb, r4, new zzfgo(this));     // Catch: Throwable -> L21
        monitor-exit(this);
        return;
    L21:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzbyk
    public final void zzh() {
        zzi(null);
    }

    @Override // com.google.android.gms.internal.ads.zzbyk
    public final synchronized void zzi(IObjectWrapper r2) {
        monitor-enter(this);
        Preconditions.checkMainThread("pause must be called on the main UI thread.");     // Catch: Throwable -> L13
        if (this.zzd == null) goto L11;
        if (r2 != null) goto L7;
        Context r3 = null;
    L8:
        this.zzd.zzm().zzb(r3);     // Catch: Throwable -> L13
        monitor-exit(this);
        return;
    L7:
        r3 = (Context) ObjectWrapper.unwrap(r2);     // Catch: Throwable -> L13
        goto L8
    L11:
        monitor-exit(this);
        return;
    L13:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzbyk
    public final void zzj() {
        zzk(null);
    }

    @Override // com.google.android.gms.internal.ads.zzbyk
    public final synchronized void zzk(IObjectWrapper r2) {
        monitor-enter(this);
        Preconditions.checkMainThread("resume must be called on the main UI thread.");     // Catch: Throwable -> L13
        if (this.zzd == null) goto L11;
        if (r2 != null) goto L7;
        Context r3 = null;
    L8:
        this.zzd.zzm().zzc(r3);     // Catch: Throwable -> L13
        monitor-exit(this);
        return;
    L7:
        r3 = (Context) ObjectWrapper.unwrap(r2);     // Catch: Throwable -> L13
        goto L8
    L11:
        monitor-exit(this);
        return;
    L13:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzbyk
    public final void zzl(com.google.android.gms.ads.internal.client.zzby r3) {
        Preconditions.checkMainThread("setAdMetadataListener can only be called from the UI thread.");
        if (r3 != null) goto L6;
        this.zzb.zzg(null);
        return;
    L6:
        this.zzb.zzg(new zzfgp(this, r3));
    }

    @Override // com.google.android.gms.internal.ads.zzbyk
    public final synchronized void zzm(String r2) throws RemoteException {
        monitor-enter(this);
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.: setCustomData");     // Catch: Throwable -> L6
        this.zzc.zzb = r2;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzbyk
    public final synchronized void zzn(boolean r2) {
        monitor-enter(this);
        Preconditions.checkMainThread("setImmersiveMode must be called on the main UI thread.");     // Catch: Throwable -> L6
        this.zze = r2;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzbyk
    public final void zzo(zzbyn r2) throws RemoteException {
        Preconditions.checkMainThread("setRewardedVideoAdListener can only be called from the UI thread.");
        this.zzb.zzm(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzbyk
    public final synchronized void zzp(String r2) throws RemoteException {
        monitor-enter(this);
        Preconditions.checkMainThread("setUserId must be called on the main UI thread.");     // Catch: Throwable -> L6
        this.zzc.zza = r2;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzbyk
    public final synchronized void zzq() throws RemoteException {
        monitor-enter(this);
        zzr(null);     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzbyk
    public final synchronized void zzr(@Nullable IObjectWrapper r3) throws RemoteException {
        monitor-enter(this);
        Preconditions.checkMainThread("showAd must be called on the main UI thread.");     // Catch: Throwable -> L16
        if (this.zzd == null) goto L14;
        Activity r0 = null;
        if (r3 == null) goto L11;
        Object r4 = ObjectWrapper.unwrap(r3);     // Catch: Throwable -> L16
        if ((r4 instanceof Activity) == false) goto L11;
        r0 = (Activity) r4;     // Catch: Throwable -> L16
    L11:
        this.zzd.zzh(this.zze, r0);     // Catch: Throwable -> L16
        monitor-exit(this);
        return;
    L14:
        monitor-exit(this);
        return;
    L16:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzbyk
    public final boolean zzs() throws RemoteException {
        Preconditions.checkMainThread("isLoaded must be called on the main UI thread.");
        return zzy();
    }

    @Override // com.google.android.gms.internal.ads.zzbyk
    public final boolean zzt() {
        zzdrh r0 = this.zzd;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.zzg() == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzbyk
    public final void zzu(zzbyi r2) {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.: setRewardedAdSkuListener");
        this.zzb.zzn(r2);
    }
}
