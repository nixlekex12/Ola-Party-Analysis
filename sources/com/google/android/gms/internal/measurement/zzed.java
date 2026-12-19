package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
final class zzed implements Application.ActivityLifecycleCallbacks {
    final /* synthetic */ zzee zza;

    zzed(zzee r1) {
        this.zza = r1;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity r3, Bundle r4) {
        zzee.zzt(this.zza, new zzdw(this, r4, r3));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity r3) {
        zzee.zzt(this.zza, new zzec(this, r3));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity r3) {
        zzee.zzt(this.zza, new zzdz(this, r3));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity r3) {
        zzee.zzt(this.zza, new zzdy(this, r3));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity r4, Bundle r5) {
        zzbz r0 = new zzbz();
        zzee.zzt(this.zza, new zzeb(this, r4, r0));
        Bundle r6 = r0.zzb(50);
        if (r6 == null) goto L6;
        r5.putAll(r6);
        return;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity r3) {
        zzee.zzt(this.zza, new zzdx(this, r3));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity r3) {
        zzee.zzt(this.zza, new zzea(this, r3));
    }
}
