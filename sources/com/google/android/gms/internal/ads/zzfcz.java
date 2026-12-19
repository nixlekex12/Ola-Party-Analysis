package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfcz extends com.google.android.gms.ads.internal.client.zzbt implements com.google.android.gms.ads.internal.overlay.zzp, zzbca {

    @Nullable
    protected zzcrz zza;
    private final zzcjd zzb;
    private final Context zzc;
    private AtomicBoolean zzd;
    private final String zze;
    private final zzfct zzf;
    private final zzfcr zzg;
    private final VersionInfoParcel zzh;
    private final zzdvc zzi;
    private long zzj;

    @Nullable
    private zzcrm zzk;

    public zzfcz(zzcjd r3, Context r4, String r5, zzfct r6, zzfcr r7, VersionInfoParcel r8, zzdvc r9) {
        this.zzd = new AtomicBoolean();
        this.zzj = -1;
        this.zzb = r3;
        this.zzc = r4;
        this.zze = r5;
        this.zzf = r6;
        this.zzg = r7;
        this.zzh = r8;
        this.zzi = r9;
        r7.zzm(this);
    }

    static /* bridge */ /* synthetic */ zzdvc zzh(zzfcz r0) {
        return r0.zzi;
    }

    static /* bridge */ /* synthetic */ zzfcr zzm(zzfcz r0) {
        return r0.zzg;
    }

    private final synchronized void zzq(int r6) {
        monitor-enter(this);
    L20:
        th = move-exception;
        throw th;
    L4:
        if (this.zzd.compareAndSet(false, true) == false) goto L18;
        this.zzg.zzj();     // Catch: Throwable -> L20
        zzcrm r0 = this.zzk;     // Catch: Throwable -> L20
        if (r0 == null) goto L9;
        com.google.android.gms.ads.internal.zzu.zzb().zze(r0);     // Catch: Throwable -> L20
    L9:
        if (this.zza == null) goto L15;
        long r2 = -1;
        if (this.zzj == (-1)) goto L14;
        r2 = com.google.android.gms.ads.internal.zzu.zzB().elapsedRealtime() - this.zzj;     // Catch: Throwable -> L20
    L14:
        this.zza.zze(r2, r6);     // Catch: Throwable -> L20
    L15:
        zzx();     // Catch: Throwable -> L20
        monitor-exit(this);
        return;
    L18:
        monitor-exit(this);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final synchronized void zzA() {
        monitor-enter(this);
        monitor-exit(this);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final synchronized void zzB() {
        monitor-enter(this);
        Preconditions.checkMainThread("resume must be called on the main UI thread.");     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzC(com.google.android.gms.ads.internal.client.zzbe r1) {
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzD(com.google.android.gms.ads.internal.client.zzbh r1) {
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzE(com.google.android.gms.ads.internal.client.zzby r1) {
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final synchronized void zzF(com.google.android.gms.ads.internal.client.zzq r1) {
        monitor-enter(this);
        Preconditions.checkMainThread("setAdSize must be called on the main UI thread.");     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzG(com.google.android.gms.ads.internal.client.zzcb r1) {
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzH(zzbcj r2) {
        this.zzg.zzo(r2);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzI(com.google.android.gms.ads.internal.client.zzw r2) {
        this.zzf.zzl(r2);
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
    public final synchronized void zzN(boolean r1) {
        monitor-enter(this);
        monitor-exit(this);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final synchronized void zzO(zzbfk r1) {
        monitor-enter(this);
        monitor-exit(this);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzP(com.google.android.gms.ads.internal.client.zzdg r1) {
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
    public final synchronized void zzU(com.google.android.gms.ads.internal.client.zzfk r1) {
        monitor-enter(this);
        monitor-exit(this);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzW(IObjectWrapper r1) {
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final synchronized void zzX() {
        monitor-enter(this);
        monitor-exit(this);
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
        boolean r0 = this.zzf.zza();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzbca
    public final void zza() {
        zzq(3);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final boolean zzaa() {
        return false;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final synchronized boolean zzab(com.google.android.gms.ads.internal.client.zzl r6) throws RemoteException {
        monitor-enter(this);
    L28:
        th = move-exception;
        throw th;
    L4:
        if (((Boolean) zzbgi.zzd.zze()).booleanValue() == false) goto L8;
        zzbeg r0 = zzbep.zzlg;     // Catch: Throwable -> L28
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L8;
        boolean r1 = true;
    L9:
        int r2 = this.zzh.clientJarVersion;     // Catch: Throwable -> L28
        zzbeg r3 = zzbep.zzlh;     // Catch: Throwable -> L28
        if (r2 < ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r3)).intValue()) goto L12;
        if (r1 == false) goto L12;
    L13:
        com.google.android.gms.ads.internal.zzu.zzp();     // Catch: Throwable -> L28
        if (com.google.android.gms.ads.internal.util.zzt.zzH(this.zzc) == false) goto L22;
        if (r6.zzs != null) goto L22;
        com.google.android.gms.ads.internal.util.client.zzm.zzg("Failed to load the ad because app ID is missing.");     // Catch: Throwable -> L28
        this.zzg.zzdB(zzfiq.zzd(4, null, null));     // Catch: Throwable -> L28
        monitor-exit(this);
        return false;
    L22:
        if (zzZ() == false) goto L25;
        monitor-exit(this);
        return false;
    L25:
        this.zzd = new AtomicBoolean();     // Catch: Throwable -> L28
        zzfcx r4 = new zzfcx(this);     // Catch: Throwable -> L28
        boolean r7 = this.zzf.zzb(r6, this.zze, r4, new zzfcy(this));     // Catch: Throwable -> L28
        monitor-exit(this);
        return r7;
    L12:
        Preconditions.checkMainThread("loadAd must be called on the main UI thread.");     // Catch: Throwable -> L28
    L8:
        r1 = false;
        goto L9
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final synchronized void zzac(com.google.android.gms.ads.internal.client.zzcf r1) {
        monitor-enter(this);
        monitor-exit(this);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final Bundle zzd() {
        return new Bundle();
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzp
    public final void zzdH() {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzp
    public final void zzdk() {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzp
    public final void zzdq() {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzp
    public final synchronized void zzdr() {
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L4:
        if (this.zza == null) goto L11;
        this.zzj = com.google.android.gms.ads.internal.zzu.zzB().elapsedRealtime();     // Catch: Throwable -> L13
        int r0 = this.zza.zza();     // Catch: Throwable -> L13
        if (r0 <= 0) goto L11;
        zzcrm r2 = new zzcrm(this.zzb.zzC(), com.google.android.gms.ads.internal.zzu.zzB());     // Catch: Throwable -> L13
        this.zzk = r2;     // Catch: Throwable -> L13
        r2.zzd(r0, new zzfcw(this));     // Catch: Throwable -> L13
        monitor-exit(this);
        return;
    L11:
        monitor-exit(this);
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzp
    public final synchronized void zzdt() {
        monitor-enter(this);
        zzcrz r0 = this.zza;     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        r0.zze(com.google.android.gms.ads.internal.zzu.zzB().elapsedRealtime() - this.zzj, 1);     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzp
    public final void zzdu(int r3) {
        if (r3 == 0) goto L16;
        int r4 = r3 - 1;
        if (r4 != 0) goto L6;
        zzq(2);
        return;
    L6:
        if (r4 == 1) goto L12;
        if (r4 == 2) goto L11;
        int r5 = 6;
    L9:
        zzq(r5);
        return;
    L11:
        r5 = 3;
        goto L9
    L12:
        r5 = 4;
        goto L9
    L16:
        throw null;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final synchronized com.google.android.gms.ads.internal.client.zzq zzg() {
        monitor-enter(this);
        monitor-exit(this);
        return null;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final com.google.android.gms.ads.internal.client.zzbh zzi() {
        return null;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final com.google.android.gms.ads.internal.client.zzcb zzj() {
        return null;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final synchronized com.google.android.gms.ads.internal.client.zzdn zzk() {
        monitor-enter(this);
        monitor-exit(this);
        return null;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final synchronized com.google.android.gms.ads.internal.client.zzdq zzl() {
        monitor-enter(this);
        monitor-exit(this);
        return null;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final IObjectWrapper zzn() {
        return null;
    }

    final /* synthetic */ void zzo() {
        zzq(5);
    }

    @VisibleForTesting
    public final void zzp() {
        this.zzb.zzB().execute(new zzfcv(this));
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final synchronized String zzr() {
        monitor-enter(this);
        String r0 = this.zze;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final synchronized String zzs() {
        monitor-enter(this);
        monitor-exit(this);
        return null;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final synchronized String zzt() {
        monitor-enter(this);
        monitor-exit(this);
        return null;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final synchronized void zzx() {
        monitor-enter(this);
        Preconditions.checkMainThread("destroy must be called on the main UI thread.");     // Catch: Throwable -> L10
        zzcrz r0 = this.zza;     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        r0.zzb();     // Catch: Throwable -> L10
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
    public final void zzy(com.google.android.gms.ads.internal.client.zzl r1, com.google.android.gms.ads.internal.client.zzbk r2) {
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final synchronized void zzz() {
        monitor-enter(this);
        Preconditions.checkMainThread("pause must be called on the main UI thread.");     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
