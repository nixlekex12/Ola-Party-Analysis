package com.google.android.play.core.review;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes3.dex */
final class zzc extends ResultReceiver {
    final /* synthetic */ TaskCompletionSource zza;

    zzc(zzd r1, Handler r2, TaskCompletionSource r3) {
        this.zza = r3;
        super(r2);
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int r1, Bundle r2) {
        this.zza.trySetResult(null);
    }
}
