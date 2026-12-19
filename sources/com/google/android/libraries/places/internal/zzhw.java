package com.google.android.libraries.places.internal;

import androidx.annotation.Nullable;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzhw {
    private Task zza;

    /* synthetic */ zzhw(zzhv r1) {
    }

    public abstract CancellationTokenSource zza();

    @Nullable
    public final Task zzc() {
        return this.zza;
    }

    public final void zzd(Task r1) {
        this.zza = r1;
    }
}
