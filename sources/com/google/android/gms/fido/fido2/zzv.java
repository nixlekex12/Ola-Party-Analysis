package com.google.android.gms.fido.fido2;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class zzv extends com.google.android.gms.internal.fido.zzf {
    final /* synthetic */ TaskCompletionSource zza;

    zzv(Fido2PrivilegedApiClient r1, TaskCompletionSource r2) {
        this.zza = r2;
    }

    @Override // com.google.android.gms.internal.fido.zzg
    public final void zzb(List r2) {
        this.zza.setResult(r2);
    }

    @Override // com.google.android.gms.internal.fido.zzg
    public final void zzc(Status r3) {
        this.zza.trySetException(new ApiException(r3));
    }
}
