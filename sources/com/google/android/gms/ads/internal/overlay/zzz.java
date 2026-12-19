package com.google.android.gms.ads.internal.overlay;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.ads.zzbeg;
import com.google.android.gms.internal.ads.zzbep;
import com.google.android.gms.internal.ads.zzbvf;
import com.google.android.gms.internal.ads.zzdhi;

/* JADX INFO: loaded from: classes2.dex */
public final class zzz extends zzbvf {
    private final AdOverlayInfoParcel zza;
    private final Activity zzb;
    private boolean zzc;
    private boolean zzd;
    private boolean zze;

    public zzz(Activity r1, AdOverlayInfoParcel r2) {
        this.zza = r2;
        this.zzb = r1;
    }

    private final synchronized void zzb() {
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L4:
        if (this.zzd == true) goto L11;
        zzp r0 = this.zza.zzc;     // Catch: Throwable -> L13
        if (r0 == null) goto L8;
        r0.zzdu(4);     // Catch: Throwable -> L13
    L8:
        this.zzd = true;     // Catch: Throwable -> L13
        monitor-exit(this);
        return;
    L11:
        monitor-exit(this);
    }

    @Override // com.google.android.gms.internal.ads.zzbvg
    public final boolean zzH() throws RemoteException {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzbvg
    public final void zzh(int r1, int r2, Intent r3) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzbvg
    public final void zzi() throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzbvg
    public final void zzk(IObjectWrapper r1) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzbvg
    public final void zzl(@Nullable Bundle r4) {
        zzbeg r0 = zzbep.zziS;
        if (((Boolean) zzba.zzc().zza(r0)).booleanValue() == true) goto L5;
    L7:
        boolean r1 = false;
        if (r4 != null) goto L10;
    L12:
        AdOverlayInfoParcel r2 = this.zza;
        if (r2 != null) goto L16;
    L14:
        this.zzb.finish();
        return;
    L16:
        if (r1 == true) goto L14;
        if (r4 != null) goto L32;
        com.google.android.gms.ads.internal.client.zza r5 = r2.zzb;
        if (r5 == null) goto L22;
        r5.onAdClicked();
    L22:
        zzdhi r6 = this.zza.zzu;
        if (r6 == null) goto L26;
        r6.zzdG();
    L26:
        if (this.zzb.getIntent() == null) goto L32;
        if (this.zzb.getIntent().getBooleanExtra("shouldCallOnOverlayOpened", true) == false) goto L32;
        zzp r7 = this.zza.zzc;
        if (r7 == null) goto L32;
        r7.zzdr();
    L32:
        Activity r8 = this.zzb;
        AdOverlayInfoParcel r3 = this.zza;
        com.google.android.gms.ads.internal.zzu.zzh();
        zzc r9 = r3.zza;
        if (zza.zzb(r8, r9, r3.zzi, r9.zzi) == false) goto L14;
        return;
    L10:
        if (r4.getBoolean("com.google.android.gms.ads.internal.overlay.hasResumed", false) == false) goto L12;
        r1 = true;
        goto L12
    L5:
        if (this.zze == true) goto L7;
        this.zzb.requestWindowFeature(1);
        goto L7
    }

    @Override // com.google.android.gms.internal.ads.zzbvg
    public final void zzm() throws RemoteException {
        if (this.zzb.isFinishing() == false) goto L6;
        zzb();
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzbvg
    public final void zzo() throws RemoteException {
        zzp r0 = this.zza.zzc;
        if (r0 == null) goto L6;
        r0.zzdk();
    L6:
        if (this.zzb.isFinishing() == false) goto L9;
        zzb();
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzbvg
    public final void zzp(int r1, String[] r2, int[] r3) {
    }

    @Override // com.google.android.gms.internal.ads.zzbvg
    public final void zzq() throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzbvg
    public final void zzr() throws RemoteException {
        if (this.zzc == false) goto L6;
        this.zzb.finish();
        return;
    L6:
        this.zzc = true;
        zzp r0 = this.zza.zzc;
        if (r0 == null) goto L10;
        r0.zzdH();
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzbvg
    public final void zzs(Bundle r3) throws RemoteException {
        r3.putBoolean("com.google.android.gms.ads.internal.overlay.hasResumed", this.zzc);
    }

    @Override // com.google.android.gms.internal.ads.zzbvg
    public final void zzt() throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzbvg
    public final void zzu() throws RemoteException {
        if (this.zzb.isFinishing() == false) goto L6;
        zzb();
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzbvg
    public final void zzv() throws RemoteException {
        zzp r0 = this.zza.zzc;
        if (r0 == null) goto L6;
        r0.zzdt();
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzbvg
    public final void zzx() throws RemoteException {
        this.zze = true;
    }
}
