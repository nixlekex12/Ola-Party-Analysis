package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes2.dex */
final class zack extends RegisterListenerMethod {
    final /* synthetic */ RegistrationMethods.Builder zaa;

    zack(RegistrationMethods.Builder r1, ListenerHolder r2, Feature[] r3, boolean r4, int r5) {
        this.zaa = r1;
        super(r2, r3, r4, r5);
    }

    @Override // com.google.android.gms.common.api.internal.RegisterListenerMethod
    protected final void registerListener(Api.AnyClient r2, TaskCompletionSource<Void> r3) throws RemoteException {
        RegistrationMethods.Builder.zaa(this.zaa).accept(r2, r3);
    }
}
