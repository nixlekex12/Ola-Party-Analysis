package com.google.android.play.core.review.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: loaded from: classes3.dex */
final class zzs implements ServiceConnection {
    final /* synthetic */ zzt zza;

    /* synthetic */ zzs(zzt r1, zzr r2) {
        this.zza = r1;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName r4, IBinder r5) {
        zzt.zzf(this.zza).zzd("ServiceConnectionImpl.onServiceConnected(%s)", new Object[]{r4});
        zzt r6 = this.zza;
        r6.zzc().post(new zzp(this, r5));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName r4) {
        zzt.zzf(this.zza).zzd("ServiceConnectionImpl.onServiceDisconnected(%s)", new Object[]{r4});
        zzt r5 = this.zza;
        r5.zzc().post(new zzq(this));
    }
}
