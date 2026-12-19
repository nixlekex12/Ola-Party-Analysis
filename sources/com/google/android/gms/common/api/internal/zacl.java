package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes2.dex */
final class zacl extends UnregisterListenerMethod {
    final /* synthetic */ RegistrationMethods.Builder zaa;

    zacl(RegistrationMethods.Builder r1, ListenerHolder.ListenerKey r2) {
        this.zaa = r1;
        super(r2);
    }

    @Override // com.google.android.gms.common.api.internal.UnregisterListenerMethod
    protected final void unregisterListener(Api.AnyClient r2, TaskCompletionSource<Boolean> r3) throws RemoteException {
        RegistrationMethods.Builder.zab(this.zaa).accept(r2, r3);
    }
}
