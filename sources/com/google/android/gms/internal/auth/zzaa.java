package com.google.android.gms.internal.auth;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes3.dex */
final class zzaa extends zzj {
    final /* synthetic */ TaskCompletionSource zza;

    zzaa(zzab r1, TaskCompletionSource r2) {
        this.zza = r2;
    }

    @Override // com.google.android.gms.internal.auth.zzk
    public final void zzb(Status r2, @Nullable Bundle r3) {
        zzab.zzf(r2, r3, this.zza);
    }
}
