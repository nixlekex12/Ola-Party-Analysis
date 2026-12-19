package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class zzehe {
    private final Context zza;
    private final VersionInfoParcel zzb;
    private final zzfgt zzc;

    @Nullable
    private final zzchd zzd;

    @Nullable
    private zzfou zze;

    zzehe(Context r1, VersionInfoParcel r2, zzfgt r3, @Nullable zzchd r4) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
    }

    public final synchronized void zza(View r3) {
        monitor-enter(this);
        zzfou r0 = this.zze;     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        com.google.android.gms.ads.internal.zzu.zzA().zzh(r0, r3);     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzb() {
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L4:
        if (this.zze == null) goto L10;
        zzchd r0 = this.zzd;     // Catch: Throwable -> L12
        if (r0 == null) goto L10;
        r0.zzd("onSdkImpression", zzgbf.zzd());     // Catch: Throwable -> L12
        monitor-exit(this);
        return;
    L10:
        monitor-exit(this);
    }

    public final synchronized void zzc() {
        monitor-enter(this);
        zzfou r0 = this.zze;     // Catch: Throwable -> L16
        if (r0 == null) goto L14;
        zzchd r1 = this.zzd;     // Catch: Throwable -> L16
        if (r1 == null) goto L14;
        Iterator r2 = r1.zzV().iterator();     // Catch: Throwable -> L16
    L9:
        if (r2.hasNext() == false) goto L11;
        View r3 = (View) r2.next();     // Catch: Throwable -> L16
        com.google.android.gms.ads.internal.zzu.zzA().zzh(r0, r3);     // Catch: Throwable -> L16
        goto L9
    L11:
        this.zzd.zzd("onSdkLoaded", zzgbf.zzd());     // Catch: Throwable -> L16
        monitor-exit(this);
        return;
    L14:
        monitor-exit(this);
        return;
    L16:
        th = move-exception;
        throw th;
    }

    public final synchronized boolean zzd() {
        monitor-enter(this);
        if (this.zze == null) goto L8;
        boolean r0 = true;
    L6:
        monitor-exit(this);
        return r0;
    L8:
        r0 = false;
    L9:
        th = move-exception;
        throw th;
    }

    public final synchronized boolean zze(boolean r5) {
        monitor-enter(this);
    L34:
        th = move-exception;
        throw th;
    L4:
        if (this.zzc.zzU == false) goto L32;
        zzbeg r6 = zzbep.zzeZ;     // Catch: Throwable -> L34
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r6)).booleanValue() == false) goto L32;
        zzbeg r7 = zzbep.zzfc;     // Catch: Throwable -> L34
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r7)).booleanValue() == false) goto L32;
        if (this.zzd == null) goto L32;
        if (this.zze == null) goto L17;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Omid javascript session service already started for ad.");     // Catch: Throwable -> L34
        monitor-exit(this);
        return false;
    L17:
        Context r8 = this.zza;     // Catch: Throwable -> L34
        if (com.google.android.gms.ads.internal.zzu.zzA().zzl(r8) == true) goto L23;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Unable to initialize omid.");     // Catch: Throwable -> L34
        monitor-exit(this);
        return false;
    L23:
        if (this.zzc.zzW.zzb() == false) goto L32;
        VersionInfoParcel r9 = this.zzb;     // Catch: Throwable -> L34
        zzchd r1 = this.zzd;     // Catch: Throwable -> L34
        zzfou r10 = com.google.android.gms.ads.internal.zzu.zzA().zze(r9, r1.zzG(), true);     // Catch: Throwable -> L34
        if (r10 != null) goto L29;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Unable to create javascript session service.");     // Catch: Throwable -> L34
        monitor-exit(this);
        return false;
    L29:
        com.google.android.gms.ads.internal.util.client.zzm.zzi("Created omid javascript session service.");     // Catch: Throwable -> L34
        this.zze = r10;     // Catch: Throwable -> L34
        this.zzd.zzas(this);     // Catch: Throwable -> L34
        monitor-exit(this);
        return true;
    L32:
        monitor-exit(this);
        return false;
    }

    public final synchronized void zzf(zzchs r3) {
        monitor-enter(this);
        zzfou r0 = this.zze;     // Catch: Throwable -> L12
        if (r0 != null) goto L6;
    L10:
        monitor-exit(this);
        return;
    L6:
        if (this.zzd == null) goto L10;
        com.google.android.gms.ads.internal.zzu.zzA().zzm(r0, r3);     // Catch: Throwable -> L12
        this.zze = null;     // Catch: Throwable -> L12
        this.zzd.zzas(null);     // Catch: Throwable -> L12
        monitor-exit(this);
        return;
    L12:
        th = move-exception;
        throw th;
    }
}
