package com.google.android.gms.ads.internal.client;

import android.os.RemoteException;
import com.google.android.gms.ads.initialization.InitializationStatus;
import com.google.android.gms.ads.initialization.OnInitializationCompleteListener;
import com.google.android.gms.internal.ads.zzbnt;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class zzei extends zzbnt {
    final /* synthetic */ zzej zza;

    /* synthetic */ zzei(zzej r1, zzeh r2) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbnu
    public final void zzb(List r5) throws RemoteException {
        Object r0 = zzej.zzg(this.zza);
        monitor-enter(r0);
        int r2 = 0;
        zzej.zzk(this.zza, false);     // Catch: Throwable -> L10
        zzej.zzj(this.zza, true);     // Catch: Throwable -> L10
        ArrayList r1 = new ArrayList(zzej.zzi(this.zza));     // Catch: Throwable -> L10
        zzej.zzi(this.zza).clear();     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        InitializationStatus r6 = zzej.zzd(r5);
        int r3 = r1.size();
    L7:
        if (r2 >= r3) goto L9;
        ((OnInitializationCompleteListener) r1.get(r2)).onInitializationComplete(r6);
        r2 = r2 + 1;
        goto L7
    L9:
        return;
    L10:
        th = move-exception;
        throw th;
    }
}
