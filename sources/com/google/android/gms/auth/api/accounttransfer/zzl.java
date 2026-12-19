package com.google.android.gms.auth.api.accounttransfer;

import android.os.RemoteException;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.internal.auth.zzap;
import com.google.android.gms.internal.auth.zzau;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzl extends TaskApiCall {
    protected TaskCompletionSource zzb;

    /* synthetic */ zzl(int r2, zzk r3) {
        super(null, false, r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.common.api.internal.TaskApiCall
    protected final /* bridge */ /* synthetic */ void doExecute(Api.AnyClient r1, TaskCompletionSource r2) throws RemoteException {
        this.zzb = r2;
        zza((zzau) ((zzap) r1).getService());
    }

    protected abstract void zza(zzau r1) throws RemoteException;
}
