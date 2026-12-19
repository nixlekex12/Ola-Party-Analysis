package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.Application;

/* JADX INFO: loaded from: classes3.dex */
final class zzaxo implements zzaxs {
    final /* synthetic */ Activity zza;

    zzaxo(zzaxt r1, Activity r2) {
        this.zza = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzaxs
    public final void zza(Application.ActivityLifecycleCallbacks r2) {
        r2.onActivityPaused(this.zza);
    }
}
