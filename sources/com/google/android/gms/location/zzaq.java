package com.google.android.gms.location;

import android.os.RemoteException;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes3.dex */
final class zzaq extends zzaw {
    final /* synthetic */ ListenerHolder zza;
    final /* synthetic */ FusedLocationProviderClient zzb;

    zzaq(FusedLocationProviderClient r1, ListenerHolder r2) {
        this.zzb = r1;
        this.zza = r2;
    }

    @Override // com.google.android.gms.common.api.internal.RemoteCall
    public final /* bridge */ /* synthetic */ void accept(Object r3, Object r4) throws RemoteException {
        com.google.android.gms.internal.location.zzbe r5 = (com.google.android.gms.internal.location.zzbe) r3;
        TaskCompletionSource r6 = (TaskCompletionSource) r4;
        if (zzb() == false) goto L8;
        zzar r1 = new zzar(this.zzb, r6);
        ListenerHolder.ListenerKey r7 = this.zza.getListenerKey();
        if (r7 == null) goto L9;
        r5.zzy(r7, r1);
        return;
    L9:
        return;
    }
}
