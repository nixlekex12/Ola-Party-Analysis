package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class zzerg {
    private final AtomicBoolean zza;

    @Nullable
    private zzerf zzb;

    public zzerg() {
        this.zza = new AtomicBoolean(false);
    }

    @Nullable
    final zzerf zza() {
        return this.zzb;
    }

    final void zzb(zzerf r1) {
        this.zzb = r1;
    }

    public final void zzc(boolean r2) {
        this.zza.set(true);
    }

    public final boolean zzd() {
        return this.zza.get();
    }
}
