package com.google.android.gms.location;

import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes3.dex */
final class zzau extends zzav {
    private final zzaf zza;

    public zzau(TaskCompletionSource r1, zzaf r2, byte[] r3) {
        super(r1);
        this.zza = r2;
    }

    @Override // com.google.android.gms.location.zzav, com.google.android.gms.internal.location.zzai
    public final void zzc() {
        zzaf r0 = this.zza;
        FusedLocationProviderClient r1 = r0.zza;
        zzaw r2 = r0.zzb;
        ListenerHolder r3 = r0.zzc;
        r2.zza(false);
        ListenerHolder.ListenerKey<?> r4 = r3.getListenerKey();
        if (r4 == null) goto L6;
        r1.doUnregisterEventListener(r4);
        return;
    }
}
