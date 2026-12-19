package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
final class zzbax implements zzbaz {
    final /* synthetic */ Activity zza;
    final /* synthetic */ Bundle zzb;

    zzbax(zzbba r1, Activity r2, Bundle r3) {
        this.zza = r2;
        this.zzb = r3;
    }

    @Override // com.google.android.gms.internal.ads.zzbaz
    public final void zza(Application.ActivityLifecycleCallbacks r3) {
        r3.onActivitySaveInstanceState(this.zza, this.zzb);
    }
}
