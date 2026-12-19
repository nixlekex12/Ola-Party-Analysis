package com.google.android.gms.internal.p000authapi;

import android.app.PendingIntent;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.TaskUtil;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes3.dex */
final class zbbf extends zbae {
    final /* synthetic */ TaskCompletionSource zba;

    zbbf(zbbg r1, TaskCompletionSource r2) {
        this.zba = r2;
    }

    @Override // com.google.android.gms.internal.p000authapi.zbaf
    public final void zbb(Status r2, PendingIntent r3) {
        TaskUtil.setResultOrApiException(r2, r3, this.zba);
    }
}
