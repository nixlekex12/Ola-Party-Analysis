package com.google.android.play.core.review;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes3.dex */
final class zzh extends zzg {
    final String zzd;

    zzh(zzi r3, TaskCompletionSource r4, String r5) {
        super(r3, new com.google.android.play.core.review.internal.zzi("OnRequestInstallCallback"), r4);
        this.zzd = r5;
    }

    @Override // com.google.android.play.core.review.zzg, com.google.android.play.core.review.internal.zzh
    public final void zzb(Bundle r4) throws RemoteException {
        super.zzb(r4);
        PendingIntent r0 = (PendingIntent) r4.get("confirmation_intent");
        boolean r5 = r4.getBoolean("is_review_no_op");
        this.zzb.trySetResult(new zza(r0, r5));
    }
}
