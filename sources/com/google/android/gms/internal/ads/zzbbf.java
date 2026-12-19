package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzbbf implements Application.ActivityLifecycleCallbacks {

    @Nullable
    private Activity zza;
    private Context zzb;
    private final Object zzc;
    private boolean zzd;
    private boolean zze;
    private final List zzf;
    private final List zzg;
    private Runnable zzh;
    private boolean zzi;
    private long zzj;

    zzbbf() {
        this.zzc = new Object();
        this.zzd = true;
        this.zze = false;
        this.zzf = new ArrayList();
        this.zzg = new ArrayList();
        this.zzi = false;
    }

    static /* bridge */ /* synthetic */ Object zzc(zzbbf r0) {
        return r0.zzc;
    }

    static /* bridge */ /* synthetic */ List zzd(zzbbf r0) {
        return r0.zzf;
    }

    static /* bridge */ /* synthetic */ void zze(zzbbf r0, boolean r1) {
        r0.zzd = false;
    }

    static /* bridge */ /* synthetic */ boolean zzi(zzbbf r0) {
        return r0.zzd;
    }

    static /* bridge */ /* synthetic */ boolean zzj(zzbbf r0) {
        return r0.zze;
    }

    private final void zzk(Activity r4) {
        Object r0 = this.zzc;
        monitor-enter(r0);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (r4.getClass().getName().startsWith("com.google.android.gms.ads") == true) goto L7;
        this.zza = r4;     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity r1, Bundle r2) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity r5) {
        Object r0 = this.zzc;
        monitor-enter(r0);
        Activity r1 = this.zza;     // Catch: Throwable -> L23
        if (r1 != null) goto L9;
        monitor-exit(r0);     // Catch: Throwable -> L23
        return;
    L9:
        if (r1.equals(r5) == false) goto L11;
        this.zza = null;     // Catch: Throwable -> L23
    L11:
        Iterator r6 = this.zzg.iterator();     // Catch: Throwable -> L23
    L13:
        if (r6.hasNext() == false) goto L21;
    L19:
        e = move-exception;
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "AppActivityTracker.ActivityListener.onActivityDestroyed");     // Catch: Throwable -> L23
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);     // Catch: Throwable -> L23
        goto L13
    L16:
        if (((zzbbu) r6.next()).zza() == false) goto L13;
        r6.remove();     // Catch: Exception -> L19 Throwable -> L23
    L21:
        monitor-exit(r0);     // Catch: Throwable -> L23
        return;
    L23:
        th = move-exception;
        throw th;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity r5) {
        zzk(r5);
        Object r6 = this.zzc;
        monitor-enter(r6);
        Iterator r0 = this.zzg.iterator();     // Catch: Throwable -> L18
    L6:
        if (r0.hasNext() == false) goto L12;
        ((zzbbu) r0.next()).zzb();     // Catch: Exception -> L10 Throwable -> L18
    L10:
        e = move-exception;
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "AppActivityTracker.ActivityListener.onActivityPaused");     // Catch: Throwable -> L18
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);     // Catch: Throwable -> L18
        goto L6
    L12:
        monitor-exit(r6);     // Catch: Throwable -> L18
        this.zze = true;
        Runnable r7 = this.zzh;
        if (r7 == null) goto L16;
        com.google.android.gms.ads.internal.util.zzt.zza.removeCallbacks(r7);
    L16:
        zzfuv r8 = com.google.android.gms.ads.internal.util.zzt.zza;
        zzbbe r1 = new zzbbe(this);
        this.zzh = r1;
        r8.postDelayed(r1, this.zzj);
        return;
    L18:
        th = move-exception;
        throw th;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity r7) {
        zzk(r7);
        this.zze = false;
        boolean r8 = !this.zzd;
        this.zzd = true;
        Runnable r1 = this.zzh;
        if (r1 == null) goto L5;
        com.google.android.gms.ads.internal.util.zzt.zza.removeCallbacks(r1);
    L5:
        Object r2 = this.zzc;
        monitor-enter(r2);
        Iterator r3 = this.zzg.iterator();     // Catch: Throwable -> L27
    L9:
        if (r3.hasNext() == false) goto L15;
        ((zzbbu) r3.next()).zzc();     // Catch: Exception -> L13 Throwable -> L27
    L13:
        e = move-exception;
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "AppActivityTracker.ActivityListener.onActivityResumed");     // Catch: Throwable -> L27
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);     // Catch: Throwable -> L27
        goto L9
    L15:
        if (r8 == false) goto L24;
        Iterator r9 = this.zzf.iterator();     // Catch: Throwable -> L27
    L18:
        if (r9.hasNext() == false) goto L25;
        ((zzbbg) r9.next()).zza(true);     // Catch: Exception -> L22 Throwable -> L27
    L22:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);     // Catch: Throwable -> L27
    L25:
        monitor-exit(r2);     // Catch: Throwable -> L27
        return;
    L24:
        com.google.android.gms.ads.internal.util.client.zzm.zze("App is still foreground.");     // Catch: Throwable -> L27
    L27:
        th = move-exception;
        throw th;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity r1, Bundle r2) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity r1) {
        zzk(r1);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity r1) {
    }

    @Nullable
    public final Activity zza() {
        return this.zza;
    }

    @Nullable
    public final Context zzb() {
        return this.zzb;
    }

    public final void zzf(zzbbg r3) {
        Object r0 = this.zzc;
        monitor-enter(r0);
        this.zzf.add(r3);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final void zzg(Application r2, Context r3) {
        if (this.zzi == true) goto L9;
        r2.registerActivityLifecycleCallbacks(this);
        if ((r3 instanceof Activity) == false) goto L7;
        zzk((Activity) r3);
    L7:
        this.zzb = r2;
        zzbeg r4 = zzbep.zzaT;
        this.zzj = ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r4)).longValue();
        this.zzi = true;
        return;
    }

    public final void zzh(zzbbg r3) {
        Object r0 = this.zzc;
        monitor-enter(r0);
        this.zzf.remove(r3);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
