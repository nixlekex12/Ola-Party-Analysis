package com.google.android.gms.common.providers;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
@Deprecated
public class PooledExecutorsProvider {
    private static PooledExecutorFactory zza;

    public interface PooledExecutorFactory {
        @NonNull
        @KeepForSdk
        @Deprecated
        ScheduledExecutorService newSingleThreadScheduledExecutor();
    }

    private PooledExecutorsProvider() {
    }

    @NonNull
    @KeepForSdk
    @Deprecated
    public static synchronized PooledExecutorFactory getInstance() {
        monitor-enter(PooledExecutorsProvider.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (zza != null) goto L7;
        zza = new zza();     // Catch: Throwable -> L10
    L7:
        PooledExecutorFactory r1 = zza;     // Catch: Throwable -> L10
        monitor-exit(PooledExecutorsProvider.class);
        return r1;
    }
}
