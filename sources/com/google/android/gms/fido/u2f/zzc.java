package com.google.android.gms.fido.u2f;

import android.app.PendingIntent;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.TaskUtil;
import com.google.android.gms.internal.fido.zzt;
import com.google.android.gms.internal.fido.zzu;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes2.dex */
final class zzc extends zzu {
    final /* synthetic */ TaskCompletionSource zza;

    zzc(U2fApiClient r1, TaskCompletionSource r2) {
        this.zza = r2;
    }

    @Override // com.google.android.gms.internal.fido.zzv
    public final void zzb(Status r2, PendingIntent r3) throws RemoteException {
        TaskUtil.setResultOrApiException(r2, new zzt(r3), this.zza);
    }
}
