package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes3.dex */
final class zzfwj extends zzfww {
    final /* synthetic */ zzfwp zza;
    final /* synthetic */ zzfws zzb;
    final /* synthetic */ TaskCompletionSource zzc;
    final /* synthetic */ zzfwn zzd;

    zzfwj(zzfwn r1, TaskCompletionSource r2, zzfwp r3, zzfws r4, TaskCompletionSource r5) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
        this.zzd = r1;
        super(r2);
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [android.os.IInterface, com.google.android.gms.internal.ads.zzfvo] */
    @Override // com.google.android.gms.internal.ads.zzfww
    protected final void zza() {
        ?? r2 = this.zzd.zza.zze();     // Catch: RemoteException -> L11
        if (r2 != 0) goto L6;
        return;
    L6:
        zzfwn r3 = this.zzd;     // Catch: RemoteException -> L11
        String r4 = zzfwn.zzb(r3);     // Catch: RemoteException -> L11
        zzfwp r5 = this.zza;     // Catch: RemoteException -> L11
        String r6 = zzfwn.zzb(r3);     // Catch: RemoteException -> L11
        Bundle r7 = new Bundle();     // Catch: RemoteException -> L11
        r7.putBinder("windowToken", r5.zzf());     // Catch: RemoteException -> L11
        r7.putString("adFieldEnifd", r5.zzg());     // Catch: RemoteException -> L11
        r7.putInt("layoutGravity", r5.zzc());     // Catch: RemoteException -> L11
        r7.putFloat("layoutVerticalMargin", r5.zza());     // Catch: RemoteException -> L11
        r7.putInt("displayMode", 0);     // Catch: RemoteException -> L11
        r7.putInt("triggerMode", 0);     // Catch: RemoteException -> L11
        r7.putInt("windowWidthPx", r5.zze());     // Catch: RemoteException -> L11
        r7.putString("deeplinkUrl", null);     // Catch: RemoteException -> L11
        r7.putBoolean("stableSessionToken", true);     // Catch: RemoteException -> L11
        r7.putString("callerPackage", r6);     // Catch: RemoteException -> L11
        if (r5.zzh() == null) goto L9;
        r7.putString("appId", r5.zzh());     // Catch: RemoteException -> L11
    L9:
        r2.zzf(r4, r7, new zzfwm(this.zzd, this.zzb));     // Catch: RemoteException -> L11
        return;
    L11:
        e = move-exception;
        zzfwn.zza().zzb(e, "show overlay display from: %s", new Object[]{zzfwn.zzb(this.zzd)});
        this.zzc.trySetException(new RuntimeException(e));
    }
}
