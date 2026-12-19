package com.google.android.gms.internal.ads;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: loaded from: classes3.dex */
final class zzfxf implements ServiceConnection {
    final /* synthetic */ zzfxg zza;

    /* synthetic */ zzfxf(zzfxg r1, zzfxe r2) {
        this.zza = r1;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName r4, IBinder r5) {
        zzfxg.zzf(this.zza).zzc("ServiceConnectionImpl.onServiceConnected(%s)", new Object[]{r4});
        this.zza.zzc().post(new zzfxc(this, r5));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName r4) {
        zzfxg.zzf(this.zza).zzc("ServiceConnectionImpl.onServiceDisconnected(%s)", new Object[]{r4});
        this.zza.zzc().post(new zzfxd(this));
    }
}
