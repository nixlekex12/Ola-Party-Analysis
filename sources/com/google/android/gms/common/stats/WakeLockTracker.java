package com.google.android.gms.common.stats;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
@Deprecated
public class WakeLockTracker {
    private static final WakeLockTracker zza = null;

    static {
        zza = new WakeLockTracker();
    }

    public WakeLockTracker() {
    }

    @NonNull
    @KeepForSdk
    public static WakeLockTracker getInstance() {
        return zza;
    }

    @KeepForSdk
    public void registerAcquireEvent(@NonNull Context r1, @NonNull Intent r2, @NonNull String r3, @NonNull String r4, @NonNull String r5, int r6, @NonNull String r7) {
    }

    @KeepForSdk
    public void registerDeadlineEvent(@NonNull Context r1, @NonNull String r2, @NonNull String r3, @NonNull String r4, int r5, @NonNull List<String> r6, boolean r7, long r8) {
    }

    @KeepForSdk
    public void registerEvent(@NonNull Context r1, @NonNull String r2, int r3, @NonNull String r4, @NonNull String r5, @NonNull String r6, int r7, @NonNull List<String> r8) {
    }

    @KeepForSdk
    public void registerEvent(@NonNull Context r1, @NonNull String r2, int r3, @NonNull String r4, @NonNull String r5, @NonNull String r6, int r7, @NonNull List<String> r8, long r9) {
    }

    @KeepForSdk
    public void registerReleaseEvent(@NonNull Context r1, @NonNull Intent r2) {
    }
}
