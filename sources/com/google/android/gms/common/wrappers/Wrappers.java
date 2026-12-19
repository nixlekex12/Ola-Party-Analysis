package com.google.android.gms.common.wrappers;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.annotation.KeepForSdk;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class Wrappers {
    private static final Wrappers zza = null;

    @Nullable
    private PackageManagerWrapper zzb;

    static {
        zza = new Wrappers();
    }

    public Wrappers() {
    }

    @NonNull
    @KeepForSdk
    public static PackageManagerWrapper packageManager(@NonNull Context r1) {
        return zza.zza(r1);
    }

    @NonNull
    @VisibleForTesting
    public final synchronized PackageManagerWrapper zza(@NonNull Context r2) {
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L4:
        if (this.zzb == null) goto L6;
    L9:
        PackageManagerWrapper r3 = this.zzb;     // Catch: Throwable -> L12
        monitor-exit(this);
        return r3;
    L6:
        if (r2.getApplicationContext() == null) goto L8;
        r2 = r2.getApplicationContext();     // Catch: Throwable -> L12
    L8:
        this.zzb = new PackageManagerWrapper(r2);     // Catch: Throwable -> L12
        goto L9
    }
}
