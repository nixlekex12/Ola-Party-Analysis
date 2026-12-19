package com.google.android.gms.common.stats;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.zzt;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class ConnectionTracker {
    private static final Object zzb = null;

    @Nullable
    private static volatile ConnectionTracker zzc;

    @NonNull
    @VisibleForTesting
    public final ConcurrentHashMap zza;

    static {
        zzb = new Object();
    }

    private ConnectionTracker() {
        this.zza = new ConcurrentHashMap();
    }

    @NonNull
    @KeepForSdk
    public static ConnectionTracker getInstance() {
        if (zzc != null) goto L14;
        Object r0 = zzb;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (zzc != null) goto L9;
        zzc = new ConnectionTracker();     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L14:
        ConnectionTracker r1 = zzc;
        Preconditions.checkNotNull(r1);
        return r1;
    }

    private static void zzb(Context r0, ServiceConnection r1) {
        r0.unbindService(r1);     // Catch: Throwable -> L4
        return;
    }

    private final boolean zzc(Context r4, String r5, Intent r6, ServiceConnection r7, int r8, boolean r9, @Nullable Executor r10) {
        ComponentName r11 = r6.getComponent();
        if (r11 == null) goto L13;
        String r12 = r11.getPackageName();
        "com.google.android.gms".equals(r12);
        if ((Wrappers.packageManager(r4).getApplicationInfo(r12, 0).flags & 2097152) == 0) goto L13;
        Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
        return false;
    L13:
        if (zzd(r7) == false) goto L27;
        ServiceConnection r13 = (ServiceConnection) this.zza.putIfAbsent(r7, r7);
        if (r13 == null) goto L28;
        if (r7 == r13) goto L28;
        Log.w("ConnectionTracker", String.format("Duplicate binding with the same ServiceConnection: %s, %s, %s.", new Object[]{r7, r5, r6.getAction()}));
    L28:
        boolean r14 = zze(r4, r6, r7, r8, r10);     // Catch: Throwable -> L23
        if (r14 == true) goto L32;
        this.zza.remove(r7, r7);
        return false;
    L32:
        return r14;
    L23:
        th = move-exception;
        this.zza.remove(r7, r7);
        throw th;
    L27:
        return zze(r4, r6, r7, r8, r10);
    }

    private static boolean zzd(ServiceConnection r0) {
        if ((r0 instanceof zzt) == true) goto L6;
        return true;
    L6:
        return false;
    }

    private static final boolean zze(Context r1, Intent r2, ServiceConnection r3, int r4, @Nullable Executor r5) {
        if (r5 != null) goto L5;
        r5 = null;
    L5:
        if (PlatformVersion.isAtLeastQ() == false) goto L10;
        if (r5 == null) goto L10;
        return a.a(r1, r2, r4, r5, r3);
    L10:
        return r1.bindService(r2, r3, r4);
    }

    @ResultIgnorabilityUnspecified
    @KeepForSdk
    public boolean bindService(@NonNull Context r10, @NonNull Intent r11, @NonNull ServiceConnection r12, int r13) {
        return zzc(r10, r10.getClass().getName(), r11, r12, r13, true, null);
    }

    @KeepForSdk
    public void unbindService(@NonNull Context r2, @NonNull ServiceConnection r3) {
        if (zzd(r3) == true) goto L5;
    L12:
        zzb(r2, r3);
        return;
    L5:
        if (this.zza.containsKey(r3) == false) goto L12;
        zzb(r2, (ServiceConnection) this.zza.get(r3));     // Catch: Throwable -> L9
        this.zza.remove(r3);
        return;
    L9:
        th = move-exception;
        this.zza.remove(r3);
        throw th;
    }

    @KeepForSdk
    public void unbindServiceSafe(@NonNull Context r1, @NonNull ServiceConnection r2) {
        unbindService(r1, r2);     // Catch: IllegalArgumentException -> L4
        return;
    }

    @ResultIgnorabilityUnspecified
    public final boolean zza(@NonNull Context r9, @NonNull String r10, @NonNull Intent r11, @NonNull ServiceConnection r12, int r13, @Nullable Executor r14) {
        return zzc(r9, r10, r11, r12, 4225, true, r14);
    }
}
