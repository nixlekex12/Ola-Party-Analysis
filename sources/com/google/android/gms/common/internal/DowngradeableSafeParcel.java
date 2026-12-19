package com.google.android.gms.common.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public abstract class DowngradeableSafeParcel extends AbstractSafeParcelable implements ReflectedParcelable {
    private static final Object zza = null;
    private boolean zzb;

    static {
        zza = new Object();
    }

    public DowngradeableSafeParcel() {
    }

    @KeepForSdk
    protected static boolean canUnparcelSafely(@NonNull String r1) {
        Object r2 = zza;
        monitor-enter(r2);
        monitor-exit(r2);     // Catch: Throwable -> L7
        return true;
    L7:
        th = move-exception;
        throw th;
    }

    @Nullable
    @KeepForSdk
    protected static Integer getUnparcelClientVersion() {
        Object r0 = zza;
        monitor-enter(r0);
        monitor-exit(r0);     // Catch: Throwable -> L7
        return null;
    L7:
        th = move-exception;
        throw th;
    }

    @KeepForSdk
    protected abstract boolean prepareForClientVersion(int r1);

    @KeepForSdk
    public void setShouldDowngrade(boolean r1) {
        this.zzb = r1;
    }

    @KeepForSdk
    protected boolean shouldDowngrade() {
        return this.zzb;
    }
}
