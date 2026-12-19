package com.google.android.gms.ads.internal.offline.buffering;

import android.content.Context;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.google.android.gms.ads.internal.client.zzay;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzbrb;
import com.google.android.gms.internal.ads.zzbuz;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class OfflineNotificationPoster extends Worker {
    private final zzbuz zza;

    public OfflineNotificationPoster(@NonNull Context r2, @NonNull WorkerParameters r3) {
        super(r2, r3);
        this.zza = zzay.zza().zzm(r2, new zzbrb());
    }

    @Override // androidx.work.Worker
    @NonNull
    public final ListenableWorker.a doWork() {
        String r0 = getInputData().i("uri");
        String r1 = getInputData().i("gws_query_id");
        String r2 = getInputData().i("image_url");
        this.zza.zzj(ObjectWrapper.wrap(getApplicationContext()), new zza(r0, r1, r2));     // Catch: RemoteException -> L5
        return ListenableWorker.a.c();
    L6:
        return ListenableWorker.a.a();
    }
}
