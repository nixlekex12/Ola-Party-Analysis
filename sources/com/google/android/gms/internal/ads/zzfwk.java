package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes3.dex */
final class zzfwk extends zzfww {
    final /* synthetic */ zzfwe zza;
    final /* synthetic */ zzfws zzb;
    final /* synthetic */ TaskCompletionSource zzc;
    final /* synthetic */ zzfwn zzd;

    zzfwk(zzfwn r1, TaskCompletionSource r2, zzfwe r3, zzfws r4, TaskCompletionSource r5) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
        this.zzd = r1;
        super(r2);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [android.os.IInterface, com.google.android.gms.internal.ads.zzfvo] */
    @Override // com.google.android.gms.internal.ads.zzfww
    protected final void zza() {
        ?? r0 = this.zzd.zza.zze();     // Catch: RemoteException -> L7
        if (r0 != 0) goto L5;
        return;
    L5:
        zzfwe r1 = this.zza;     // Catch: RemoteException -> L7
        String r2 = zzfwn.zzb(this.zzd);     // Catch: RemoteException -> L7
        Bundle r3 = new Bundle();     // Catch: RemoteException -> L7
        r3.putString("sessionToken", r1.zzb());     // Catch: RemoteException -> L7
        r3.putString("callerPackage", r2);     // Catch: RemoteException -> L7
        r3.putString("appId", r1.zza());     // Catch: RemoteException -> L7
        r0.zze(r3, new zzfwm(this.zzd, this.zzb));     // Catch: RemoteException -> L7
        return;
    L7:
        e = move-exception;
        zzfwn r4 = this.zzd;
        zzfwn.zza().zzb(e, "dismiss overlay display from: %s", new Object[]{zzfwn.zzb(r4)});
        this.zzc.trySetException(new RuntimeException(e));
    }
}
