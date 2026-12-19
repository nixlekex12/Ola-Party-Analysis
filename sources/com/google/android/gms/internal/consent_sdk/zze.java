package com.google.android.gms.internal.consent_sdk;

import androidx.annotation.AnyThread;
import androidx.annotation.Nullable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class zze {
    private final Executor zza;

    zze(Executor r1) {
        this.zza = r1;
    }

    @AnyThread
    public final Executor zza() {
        return this.zza;
    }

    @AnyThread
    public final void zzb(@Nullable final String r2, @Nullable final String r3, final zzd... r4) {
        Runnable r0 = new zzc(r2, r3, r4);
        this.zza.execute(r0);
    }
}
