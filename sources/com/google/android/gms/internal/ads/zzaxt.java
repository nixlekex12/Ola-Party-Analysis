package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
final class zzaxt implements Application.ActivityLifecycleCallbacks {
    private final Application zza;
    private final WeakReference zzb;
    private boolean zzc;

    public zzaxt(Application r2, Application.ActivityLifecycleCallbacks r3) {
        this.zzb = new WeakReference(r3);
        this.zza = r2;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity r2, Bundle r3) {
        zza(new zzaxl(this, r2, r3));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity r2) {
        zza(new zzaxr(this, r2));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity r2) {
        zza(new zzaxo(this, r2));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity r2) {
        zza(new zzaxn(this, r2));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity r2, Bundle r3) {
        zza(new zzaxq(this, r2, r3));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity r2) {
        zza(new zzaxm(this, r2));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity r2) {
        zza(new zzaxp(this, r2));
    }

    protected final void zza(zzaxs r2) {
        Application.ActivityLifecycleCallbacks r0 = (Application.ActivityLifecycleCallbacks) this.zzb.get();     // Catch: Exception -> L10
        if (r0 == null) goto L7;
        r2.zza(r0);     // Catch: Exception -> L10
        return;
    L7:
        if (this.zzc == true) goto L12;
        this.zza.unregisterActivityLifecycleCallbacks(this);     // Catch: Exception -> L10
        this.zzc = true;     // Catch: Exception -> L10
        return;
    L12:
        return;
    }
}
