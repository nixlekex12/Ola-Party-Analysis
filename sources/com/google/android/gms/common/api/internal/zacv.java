package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes2.dex */
final class zacv extends TaskApiCall {
    final /* synthetic */ TaskApiCall.Builder zaa;

    zacv(TaskApiCall.Builder r1, Feature[] r2, boolean r3, int r4) {
        this.zaa = r1;
        super(r2, r3, r4);
    }

    @Override // com.google.android.gms.common.api.internal.TaskApiCall
    protected final void doExecute(Api.AnyClient r2, TaskCompletionSource r3) throws RemoteException {
        TaskApiCall.Builder.zaa(this.zaa).accept(r2, r3);
    }
}
