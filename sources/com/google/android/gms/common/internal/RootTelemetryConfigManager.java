package com.google.android.gms.common.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.annotation.KeepForSdk;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public final class RootTelemetryConfigManager {

    @Nullable
    private static RootTelemetryConfigManager zza;
    private static final RootTelemetryConfiguration zzb = null;

    @Nullable
    private RootTelemetryConfiguration zzc;

    static {
        zzb = new RootTelemetryConfiguration(0, false, false, 0, 0);
    }

    private RootTelemetryConfigManager() {
    }

    @NonNull
    @KeepForSdk
    public static synchronized RootTelemetryConfigManager getInstance() {
        monitor-enter(RootTelemetryConfigManager.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (zza != null) goto L7;
        zza = new RootTelemetryConfigManager();     // Catch: Throwable -> L10
    L7:
        RootTelemetryConfigManager r1 = zza;     // Catch: Throwable -> L10
        monitor-exit(RootTelemetryConfigManager.class);
        return r1;
    }

    @Nullable
    @KeepForSdk
    public RootTelemetryConfiguration getConfig() {
        return this.zzc;
    }

    @VisibleForTesting
    public final synchronized void zza(@Nullable RootTelemetryConfiguration r3) {
        monitor-enter(this);
        if (r3 != null) goto L7;
        this.zzc = zzb;     // Catch: Throwable -> L17
        monitor-exit(this);
        return;
    L7:
        RootTelemetryConfiguration r0 = this.zzc;     // Catch: Throwable -> L17
        if (r0 != null) goto L10;
    L14:
        this.zzc = r3;     // Catch: Throwable -> L17
        monitor-exit(this);
        return;
    L10:
        if (r0.getVersion() < r3.getVersion()) goto L14;
        monitor-exit(this);
        return;
    L17:
        th = move-exception;
        throw th;
    }
}
