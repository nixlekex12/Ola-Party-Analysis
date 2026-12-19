package com.google.android.play.core.splitinstall.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: loaded from: classes3.dex */
final class zzae implements ServiceConnection {
    final /* synthetic */ zzaf zza;

    /* synthetic */ zzae(zzaf r1, zzad r2) {
        this.zza = r1;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName r4, IBinder r5) {
        zzaf.zzf(this.zza).zzd("ServiceConnectionImpl.onServiceConnected(%s)", new Object[]{r4});
        zzaf r6 = this.zza;
        r6.zzc().post(new zzab(this, r5));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName r4) {
        zzaf.zzf(this.zza).zzd("ServiceConnectionImpl.onServiceDisconnected(%s)", new Object[]{r4});
        zzaf r5 = this.zza;
        r5.zzc().post(new zzac(this));
    }
}
