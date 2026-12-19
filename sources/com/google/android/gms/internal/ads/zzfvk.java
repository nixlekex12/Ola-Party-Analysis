package com.google.android.gms.internal.ads;

import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfvk {
    public static com.google.common.util.concurrent.m zza(Task r2, CancellationTokenSource r3) {
        final zzfvj r4 = new zzfvj(r2, null);
        r2.addOnCompleteListener(zzggk.zzb(), new zzfvi(r4));
        return r4;
    }
}
