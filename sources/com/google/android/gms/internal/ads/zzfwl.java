package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes3.dex */
final class zzfwl extends zzfww {
    final /* synthetic */ zzfwu zza;
    final /* synthetic */ int zzb;
    final /* synthetic */ zzfws zzc;
    final /* synthetic */ TaskCompletionSource zzd;
    final /* synthetic */ zzfwn zze;

    zzfwl(zzfwn r1, TaskCompletionSource r2, zzfwu r3, int r4, zzfws r5, TaskCompletionSource r6) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
        this.zzd = r6;
        this.zze = r1;
        super(r2);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [android.os.IInterface, com.google.android.gms.internal.ads.zzfvo] */
    @Override // com.google.android.gms.internal.ads.zzfww
    protected final void zza() {
        ?? r0 = this.zze.zza.zze();     // Catch: RemoteException -> L7
        if (r0 != 0) goto L5;
        return;
    L5:
        zzfwu r1 = this.zza;     // Catch: RemoteException -> L7
        String r2 = zzfwn.zzb(this.zze);     // Catch: RemoteException -> L7
        int r3 = this.zzb;     // Catch: RemoteException -> L7
        Bundle r4 = new Bundle();     // Catch: RemoteException -> L7
        r4.putString("sessionToken", r1.zzb());     // Catch: RemoteException -> L7
        r4.putInt("displayMode", r3);     // Catch: RemoteException -> L7
        r4.putString("callerPackage", r2);     // Catch: RemoteException -> L7
        r4.putString("appId", r1.zza());     // Catch: RemoteException -> L7
        r0.zzg(r4, new zzfwm(this.zze, this.zzc));     // Catch: RemoteException -> L7
        return;
    L7:
        e = move-exception;
        int r5 = this.zzb;
        zzfwn.zza().zzb(e, "switchDisplayMode overlay display to %d from: %s", new Object[]{Integer.valueOf(r5), zzfwn.zzb(this.zze)});
        this.zzd.trySetException(new RuntimeException(e));
    }
}
