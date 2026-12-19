package com.google.android.gms.common.api.internal;

import androidx.annotation.WorkerThread;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.ResultTransform;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
final class zacy implements Runnable {
    final /* synthetic */ Result zaa;
    final /* synthetic */ zada zab;

    zacy(zada r1, Result r2) {
        this.zab = r1;
        this.zaa = r2;
    }

    @Override // java.lang.Runnable
    @WorkerThread
    public final void run() {
        ThreadLocal r0 = BasePendingResult.zaa;     // Catch: Throwable -> L7 RuntimeException -> L9
        r0.set(Boolean.TRUE);     // Catch: Throwable -> L7 RuntimeException -> L9
        PendingResult r1 = ((ResultTransform) Preconditions.checkNotNull(zada.zaa(this.zab))).onSuccess(this.zaa);     // Catch: Throwable -> L7 RuntimeException -> L9
        zada r2 = this.zab;     // Catch: Throwable -> L7 RuntimeException -> L9
        zada.zab(r2).sendMessage(zada.zab(r2).obtainMessage(0, r1));     // Catch: Throwable -> L7 RuntimeException -> L9
        r0.set(Boolean.FALSE);
        zada.zaf(this.zab, this.zaa);
        GoogleApiClient r3 = (GoogleApiClient) zada.zae(this.zab).get();
        if (r3 == null) goto L14;
    L5:
        r3.zap(this.zab);
        return;
    L14:
        return;
    L9:
        e = move-exception;
        zada r4 = this.zab;     // Catch: Throwable -> L7
        zada.zab(r4).sendMessage(zada.zab(r4).obtainMessage(1, e));     // Catch: Throwable -> L7
        BasePendingResult.zaa.set(Boolean.FALSE);
        zada.zaf(this.zab, this.zaa);
        r3 = (GoogleApiClient) zada.zae(this.zab).get();
        if (r3 != null) goto L5;
        return;
    L7:
        th = move-exception;
        BasePendingResult.zaa.set(Boolean.FALSE);
        zada.zaf(this.zab, this.zaa);
        GoogleApiClient r5 = (GoogleApiClient) zada.zae(this.zab).get();
        if (r5 == null) goto L19;
        r5.zap(this.zab);
    L19:
        throw th;
    }
}
