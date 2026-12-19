package com.google.android.gms.measurement.internal;

import android.content.Context;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;

/* JADX INFO: loaded from: classes3.dex */
@VisibleForTesting
public final class zzlj {
    final Context zza;

    @VisibleForTesting
    public zzlj(Context r1) {
        Preconditions.checkNotNull(r1);
        Context r2 = r1.getApplicationContext();
        Preconditions.checkNotNull(r2);
        this.zza = r2;
    }
}
