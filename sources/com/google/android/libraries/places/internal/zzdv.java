package com.google.android.libraries.places.internal;

import androidx.annotation.Nullable;
import com.google.android.gms.tasks.CancellationToken;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzdv {
    private final zzgl zza;

    protected zzdv(zzgl r1) {
        this.zza = r1;
    }

    @Nullable
    protected final CancellationToken zza() {
        return this.zza.getCancellationToken();
    }

    protected final zzgl zzb() {
        return this.zza;
    }

    protected abstract String zzc();

    protected abstract Map zzd();
}
