package com.google.android.gms.internal.ads;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcbz {

    @VisibleForTesting
    long zza;

    @VisibleForTesting
    long zzb;

    @VisibleForTesting
    int zzc;

    @VisibleForTesting
    int zzd;

    @VisibleForTesting
    long zze;

    @VisibleForTesting
    final String zzf;

    @VisibleForTesting
    int zzg;

    @VisibleForTesting
    int zzh;

    @VisibleForTesting
    int zzi;
    private final Object zzj;
    private final com.google.android.gms.ads.internal.util.zzg zzk;

    public zzcbz(String r3, com.google.android.gms.ads.internal.util.zzg r4) {
        this.zza = -1;
        this.zzb = -1;
        this.zzc = -1;
        this.zzd = -1;
        this.zzj = new Object();
        this.zzg = 0;
        this.zzh = 0;
        this.zzi = 0;
        this.zzf = r3;
        this.zzk = r4;
    }

    private final void zzi() {
        if (((Boolean) zzbgr.zza.zze()).booleanValue() == false) goto L12;
        Object r0 = this.zzj;
        monitor-enter(r0);
        this.zzc--;     // Catch: Throwable -> L9
        this.zzd--;     // Catch: Throwable -> L9
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public final int zza() {
        Object r0 = this.zzj;
        monitor-enter(r0);
        int r1 = this.zzi;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    public final Bundle zzb(Context r8, String r9) {
        Object r0 = this.zzj;
        monitor-enter(r0);
        Bundle r1 = new Bundle();     // Catch: Throwable -> L21
        if (this.zzk.zzS() == true) goto L7;
        r1.putString("session_id", this.zzf);     // Catch: Throwable -> L21
    L7:
        r1.putLong("basets", this.zzb);     // Catch: Throwable -> L21
        r1.putLong("currts", this.zza);     // Catch: Throwable -> L21
        r1.putString("seq_num", r9);     // Catch: Throwable -> L21
        r1.putInt("preqs", this.zzc);     // Catch: Throwable -> L21
        r1.putInt("preqs_in_session", this.zzd);     // Catch: Throwable -> L21
        r1.putLong("time_in_session", this.zze);     // Catch: Throwable -> L21
        r1.putInt("pclick", this.zzg);     // Catch: Throwable -> L21
        r1.putInt("pimp", this.zzh);     // Catch: Throwable -> L21
        Context r10 = zzbyf.zza(r8);     // Catch: Throwable -> L21
        int r2 = r10.getResources().getIdentifier("Theme.Translucent", "style", "android");     // Catch: Throwable -> L21
        boolean r3 = false;
        if (r2 != 0) goto L11;
        String r11 = "Please set theme of AdActivity to @android:style/Theme.Translucent to enable transparent background interstitial ad.";
    L10:
        com.google.android.gms.ads.internal.util.client.zzm.zzi(r11);     // Catch: Throwable -> L21
    L18:
        r1.putBoolean("support_transparent_background", r3);     // Catch: Throwable -> L21
        r1.putInt("consent_form_action_identifier", zza());     // Catch: Throwable -> L21
        monitor-exit(r0);     // Catch: Throwable -> L21
        return r1;
    L11:
        ComponentName r4 = new ComponentName(r10.getPackageName(), "com.google.android.gms.ads.AdActivity");     // Catch: Throwable -> L21
    L17:
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Fail to fetch AdActivity theme");     // Catch: Throwable -> L21
        r11 = "Please set theme of AdActivity to @android:style/Theme.Translucent to enable transparent background interstitial ad.";
        goto L10
    L13:
        if (r2 != r10.getPackageManager().getActivityInfo(r4, 0).theme) goto L15;
        r3 = true;
        goto L18
    L15:
        com.google.android.gms.ads.internal.util.client.zzm.zzi("Please set theme of AdActivity to @android:style/Theme.Translucent to enable transparent background interstitial ad.");     // Catch: PackageManager.NameNotFoundException -> L17 Throwable -> L21
    L21:
        th = move-exception;
        throw th;
    }

    public final void zzc() {
        Object r0 = this.zzj;
        monitor-enter(r0);
        this.zzg++;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final void zzd() {
        Object r0 = this.zzj;
        monitor-enter(r0);
        this.zzh++;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final void zze() {
        zzi();
    }

    public final void zzf() {
        zzi();
    }

    public final void zzg(com.google.android.gms.ads.internal.client.zzl r11, long r12) {
        Object r0 = this.zzj;
        monitor-enter(r0);
        long r1 = this.zzk.zzd();     // Catch: Throwable -> L25
        long r3 = com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis();     // Catch: Throwable -> L25
        if (this.zzb == (-1)) goto L7;
    L11:
        this.zza = r12;     // Catch: Throwable -> L25
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzdB)).booleanValue() == true) goto L19;
        Bundle r13 = r11.zzc;     // Catch: Throwable -> L25
        if (r13 == null) goto L19;
        if (r13.getInt("gw", 2) != 1) goto L19;
        monitor-exit(r0);     // Catch: Throwable -> L25
        return;
    L19:
        this.zzc++;     // Catch: Throwable -> L25
        int r14 = this.zzd + 1;     // Catch: Throwable -> L25
        this.zzd = r14;     // Catch: Throwable -> L25
        if (r14 != 0) goto L22;
        this.zze = 0;     // Catch: Throwable -> L25
        this.zzk.zzE(r3);     // Catch: Throwable -> L25
    L23:
        monitor-exit(r0);     // Catch: Throwable -> L25
        return;
    L22:
        this.zze = r3 - this.zzk.zze();     // Catch: Throwable -> L25
        goto L23
    L7:
        if ((r3 - r1) <= ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzaU)).longValue()) goto L9;
        this.zzd = -1;     // Catch: Throwable -> L25
    L10:
        this.zzb = r12;     // Catch: Throwable -> L25
        goto L11
    L9:
        this.zzd = this.zzk.zzc();     // Catch: Throwable -> L25
    L25:
        th = move-exception;
        throw th;
    }

    public final void zzh() {
        Object r0 = this.zzj;
        monitor-enter(r0);
        this.zzi++;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
