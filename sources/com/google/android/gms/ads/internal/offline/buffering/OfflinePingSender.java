package com.google.android.gms.ads.internal.offline.buffering;

import android.content.Context;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.google.android.gms.ads.internal.client.zzay;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.internal.ads.zzbrb;
import com.google.android.gms.internal.ads.zzbuz;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class OfflinePingSender extends Worker {
    private final zzbuz zza;

    public OfflinePingSender(@NonNull Context r2, @NonNull WorkerParameters r3) {
        super(r2, r3);
        this.zza = zzay.zza().zzm(r2, new zzbrb());
    }

    @Override // androidx.work.Worker
    @NonNull
    public final ListenableWorker.a doWork() {
        this.zza.zzh();     // Catch: RemoteException -> L4
        return ListenableWorker.a.c();
    L5:
        return ListenableWorker.a.a();
    }
}
