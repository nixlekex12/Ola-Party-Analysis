package com.google.android.gms.fido.fido2;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes2.dex */
final class zzu extends com.google.android.gms.internal.fido.zzd {
    final /* synthetic */ TaskCompletionSource zza;

    zzu(Fido2PrivilegedApiClient r1, TaskCompletionSource r2) {
        this.zza = r2;
    }

    @Override // com.google.android.gms.internal.fido.zze
    public final void zzb(boolean r2) {
        this.zza.setResult(Boolean.valueOf(r2));
    }

    @Override // com.google.android.gms.internal.fido.zze
    public final void zzc(Status r3) {
        this.zza.trySetException(new ApiException(r3));
    }
}
