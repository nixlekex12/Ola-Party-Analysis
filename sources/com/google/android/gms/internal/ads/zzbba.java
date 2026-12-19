package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
final class zzbba implements Application.ActivityLifecycleCallbacks {
    private final Application zza;
    private final WeakReference zzb;
    private boolean zzc;

    public zzbba(Application r2, Application.ActivityLifecycleCallbacks r3) {
        this.zzb = new WeakReference(r3);
        this.zza = r2;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity r2, Bundle r3) {
        zza(new zzbas(this, r2, r3));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity r2) {
        zza(new zzbay(this, r2));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity r2) {
        zza(new zzbav(this, r2));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity r2) {
        zza(new zzbau(this, r2));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity r2, Bundle r3) {
        zza(new zzbax(this, r2, r3));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity r2) {
        zza(new zzbat(this, r2));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity r2) {
        zza(new zzbaw(this, r2));
    }

    protected final void zza(zzbaz r2) {
        Application.ActivityLifecycleCallbacks r0 = (Application.ActivityLifecycleCallbacks) this.zzb.get();     // Catch: Exception -> L10
        if (r0 == null) goto L7;
        r2.zza(r0);     // Catch: Exception -> L10
        return;
    L7:
        if (this.zzc == true) goto L14;
        this.zza.unregisterActivityLifecycleCallbacks(this);     // Catch: Exception -> L10
        this.zzc = true;     // Catch: Exception -> L10
        return;
    L14:
        return;
    L10:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Error while dispatching lifecycle callback.", e);
    }
}
