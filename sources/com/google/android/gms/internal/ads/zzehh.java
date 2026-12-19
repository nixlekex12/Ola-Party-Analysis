package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.view.InputEvent;
import androidx.annotation.Nullable;
import androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class zzehh {

    @Nullable
    private MeasurementManagerFutures zza;
    private final Context zzb;

    zzehh(Context r1) {
        this.zzb = r1;
    }

    public final com.google.common.util.concurrent.m zza() {
        MeasurementManagerFutures r0 = MeasurementManagerFutures.a(this.zzb);     // Catch: Exception -> L8
        this.zza = r0;     // Catch: Exception -> L8
        if (r0 != null) goto L7;
        return zzgft.zzg(new IllegalStateException("MeasurementManagerFutures is null"));
    L7:
        return r0.b();
    L8:
        e = move-exception;
        return zzgft.zzg(e);
    }

    public final com.google.common.util.concurrent.m zzb(Uri r2, InputEvent r3) {
        MeasurementManagerFutures r0 = this.zza;     // Catch: Exception -> L4
        Objects.requireNonNull(r0);     // Catch: Exception -> L4
        return r0.c(r2, r3);
    L4:
        e = move-exception;
        return zzgft.zzg(e);
    }
}
