package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes2.dex */
@VisibleForTesting
public final class zze implements ServiceConnection {
    final /* synthetic */ BaseGmsClient zza;
    private final int zzb;

    public zze(BaseGmsClient r1, int r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName r4, IBinder r5) {
        BaseGmsClient r6 = this.zza;
        if (r5 != null) goto L6;
        BaseGmsClient.zzk(r6, 16);
        return;
    L6:
        Object r7 = BaseGmsClient.zzd(r6);
        monitor-enter(r7);
        BaseGmsClient r0 = this.zza;     // Catch: Throwable -> L18
        IInterface r1 = r5.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");     // Catch: Throwable -> L18
        if (r1 != null) goto L11;
    L13:
        IGmsServiceBroker r2 = new zzad(r5);     // Catch: Throwable -> L18
    L14:
        BaseGmsClient.zzh(r0, r2);     // Catch: Throwable -> L18
        monitor-exit(r7);     // Catch: Throwable -> L18
        this.zza.zzl(0, null, this.zzb);
        return;
    L11:
        if ((r1 instanceof IGmsServiceBroker) == false) goto L13;
        r2 = (IGmsServiceBroker) r1;     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        throw th;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName r4) {
        Object r5 = BaseGmsClient.zzd(this.zza);
        monitor-enter(r5);
        BaseGmsClient.zzh(this.zza, null);     // Catch: Throwable -> L8
        monitor-exit(r5);     // Catch: Throwable -> L8
        BaseGmsClient r6 = this.zza;
        int r0 = this.zzb;
        Handler r7 = r6.zzb;
        r7.sendMessage(r7.obtainMessage(6, r0, 1));
        return;
    L8:
        th = move-exception;
        throw th;
    }
}
