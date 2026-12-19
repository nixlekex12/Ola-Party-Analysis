package com.google.android.play.core.review;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.core.review.internal.zzt;

/* JADX INFO: loaded from: classes3.dex */
class zzg extends com.google.android.play.core.review.internal.zzg {
    final com.google.android.play.core.review.internal.zzi zza;
    final TaskCompletionSource zzb;
    final /* synthetic */ zzi zzc;

    zzg(zzi r1, com.google.android.play.core.review.internal.zzi r2, TaskCompletionSource r3) {
        this.zzc = r1;
        this.zza = r2;
        this.zzb = r3;
    }

    @Override // com.google.android.play.core.review.internal.zzh
    public void zzb(Bundle r3) throws RemoteException {
        zzt r4 = this.zzc.zza;
        if (r4 == null) goto L5;
        r4.zzr(this.zzb);
    L5:
        this.zza.zzd("onGetLaunchReviewFlowInfo", new Object[0]);
    }
}
