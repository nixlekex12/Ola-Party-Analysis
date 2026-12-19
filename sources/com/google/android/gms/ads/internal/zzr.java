package com.google.android.gms.ads.internal;

import android.os.AsyncTask;
import com.google.android.gms.internal.ads.zzaxd;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes2.dex */
final class zzr extends AsyncTask {
    final /* synthetic */ zzt zza;

    /* synthetic */ zzr(zzt r1, zzq r2) {
        this.zza = r1;
    }

    @Override // android.os.AsyncTask
    protected final /* bridge */ /* synthetic */ Object doInBackground(Object[] r1) {
        return zza((Void[]) r1);
    }

    @Override // android.os.AsyncTask
    protected final /* bridge */ /* synthetic */ void onPostExecute(Object r3) {
        zzt r0 = this.zza;
        String r4 = (String) r3;
        if (zzt.zze(r0) == null) goto L7;
        if (r4 == null) goto L8;
        zzt.zze(r0).loadUrl(r4);
        return;
    L8:
        return;
    }

    protected final String zza(Void... r6) {
        zzt r0 = this.zza;     // Catch: TimeoutException -> L5 ExecutionException -> L7 Throwable -> L9
        zzt.zzv(r0, (zzaxd) zzt.zzu(r0).get(1000, TimeUnit.MILLISECONDS));     // Catch: TimeoutException -> L5 ExecutionException -> L7 Throwable -> L9
    L12:
        return this.zza.zzp();
    L9:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("", e);
        goto L12
    }
}
