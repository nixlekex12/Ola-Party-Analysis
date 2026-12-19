package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.errorprone.annotations.concurrent.GuardedBy;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes2.dex */
public final class zzah {
    private static final Object zza = null;

    @GuardedBy
    private static boolean zzb;

    @Nullable
    private static String zzc;
    private static int zzd;

    static {
        zza = new Object();
    }

    public static int zza(Context r0) {
        zzc(r0);
        return zzd;
    }

    @Nullable
    public static String zzb(Context r0) {
        zzc(r0);
        return zzc;
    }

    private static void zzc(Context r3) {
        Object r0 = zza;
        monitor-enter(r0);
    L20:
        th = move-exception;
        throw th;
    L5:
        if (zzb == false) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L20
        return;
    L8:
        zzb = true;     // Catch: Throwable -> L20
        String r1 = r3.getPackageName();     // Catch: Throwable -> L20
        Bundle r4 = Wrappers.packageManager(r3).getApplicationInfo(r1, TJ.FLAG_FORCESSE3).metaData;     // Catch: PackageManager.NameNotFoundException -> L16 Throwable -> L20
        if (r4 != null) goto L14;
        monitor-exit(r0);     // Catch: Throwable -> L20
        return;
    L14:
        zzc = r4.getString("com.google.app.id");     // Catch: PackageManager.NameNotFoundException -> L16 Throwable -> L20
        zzd = r4.getInt("com.google.android.gms.version");     // Catch: PackageManager.NameNotFoundException -> L16 Throwable -> L20
    L18:
        monitor-exit(r0);     // Catch: Throwable -> L20
        return;
    L16:
        e = move-exception;
        Log.wtf("MetadataValueReader", "This should never happen.", e);     // Catch: Throwable -> L20
        goto L18
    }
}
