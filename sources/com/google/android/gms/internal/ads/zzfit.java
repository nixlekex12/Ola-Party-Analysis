package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.appset.AppSetIdClient;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfit {

    @Nullable
    @VisibleForTesting
    static Task zza;

    @Nullable
    @VisibleForTesting
    public static AppSetIdClient zzb;
    private static final Object zzc = null;

    static {
        zzc = new Object();
    }

    @Nullable
    public static Task zza(Context r1) {
        zzb(r1, false);
        Object r2 = zzc;
        monitor-enter(r2);
        Task r0 = zza;     // Catch: Throwable -> L7
        monitor-exit(r2);     // Catch: Throwable -> L7
        return r0;
    L7:
        th = move-exception;
        throw th;
    }

    public static void zzb(Context r2, boolean r3) {
        Object r0 = zzc;
        monitor-enter(r0);
    L19:
        th = move-exception;
        throw th;
    L5:
        if (zzb != null) goto L7;
        zzb = AppSet.getClient(r2);     // Catch: Throwable -> L19
    L7:
        Task r4 = zza;     // Catch: Throwable -> L19
        if (r4 != null) goto L10;
    L16:
        zza = ((AppSetIdClient) Preconditions.checkNotNull(zzb, "the appSetIdClient shouldn't be null")).getAppSetIdInfo();     // Catch: Throwable -> L19
    L17:
        monitor-exit(r0);     // Catch: Throwable -> L19
        return;
    L10:
        if (r4.isComplete() == true) goto L12;
    L13:
        if (r3 == false) goto L17;
        if (zza.isComplete() == false) goto L17;
    L12:
        if (zza.isSuccessful() == false) goto L16;
        goto L13
    }
}
