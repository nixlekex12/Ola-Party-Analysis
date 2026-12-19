package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class zzfpg implements Application.ActivityLifecycleCallbacks {
    protected boolean zza;
    private boolean zzb;
    private zzfpf zzc;

    public zzfpg() {
    }

    private final void zza(boolean r2) {
        if (this.zza == r2) goto L10;
        this.zza = r2;
        if (this.zzb == false) goto L11;
        zzb(r2);
        zzfpf r0 = this.zzc;
        if (r0 == null) goto L12;
        r0.zzc(r2);
        return;
    L12:
        return;
    L11:
        return;
    }

    private final boolean zzh() {
        ActivityManager.RunningAppProcessInfo r0 = new ActivityManager.RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(r0);
        if (r0.importance != 100) goto L6;
        return true;
    L6:
        if (zzc() == true) goto L9;
        return false;
    L9:
        return true;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity r1, Bundle r2) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity r1) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity r1) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity r1) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity r1, Bundle r2) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity r1) {
        zza(true);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity r1) {
        zza(zzh());
    }

    protected void zzb(boolean r1) {
    }

    protected boolean zzc() {
        return false;
    }

    public final void zzd(@NonNull Context r2) {
        if ((r2 instanceof Application) == false) goto L6;
        ((Application) r2).registerActivityLifecycleCallbacks(this);
        return;
    }

    public final void zze(zzfpf r1) {
        this.zzc = r1;
    }

    public final void zzf() {
        this.zzb = true;
        boolean r0 = zzh();
        this.zza = r0;
        zzb(r0);
    }

    public final void zzg() {
        this.zzb = false;
        this.zzc = null;
    }
}
