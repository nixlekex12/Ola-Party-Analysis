package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.os.Build;
import android.util.Log;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhn {
    static volatile zzid zza;
    private static final Object zzb = null;

    static {
        zza = zzid.zzc();
        zzb = new Object();
    }

    public static boolean zza(Context r5, Uri r6) {
        String r7 = r6.getAuthority();
        boolean r1 = false;
        if ("com.google.android.gms.phenotype".equals(r7) == true) goto L7;
        Log.e("PhenotypeClientHelper", String.valueOf(r7).concat(" is an unsupported authority. Only com.google.android.gms.phenotype authority is supported."));
        return false;
    L7:
        if (zza.zzb() == true) goto L9;
        Object r8 = zzb;
        monitor-enter(r8);
    L37:
        th = move-exception;
        throw th;
    L13:
        if (zza.zzb() == false) goto L18;
        boolean r9 = ((Boolean) zza.zza()).booleanValue();     // Catch: Throwable -> L37
        monitor-exit(r8);     // Catch: Throwable -> L37
        return r9;
    L18:
        if ("com.google.android.gms".equals(r5.getPackageName()) == true) goto L41;
        PackageManager r0 = r5.getPackageManager();     // Catch: Throwable -> L37
        if (Build.VERSION.SDK_INT >= 29) goto L23;
        int r3 = 0;
    L24:
        ProviderInfo r2 = r0.resolveContentProvider("com.google.android.gms.phenotype", r3);     // Catch: Throwable -> L37
        if (r2 != null) goto L27;
    L34:
        zza = zzid.zzd(Boolean.valueOf(r1));     // Catch: Throwable -> L37
        monitor-exit(r8);     // Catch: Throwable -> L37
        goto L9
    L27:
        if ("com.google.android.gms".equals(r2.packageName) == true) goto L41;
    L23:
        r3 = 268435456;
    L41:
        if ((r5.getPackageManager().getApplicationInfo("com.google.android.gms", 0).flags & 129) == 0) goto L34;
        r1 = true;
    L9:
        return ((Boolean) zza.zza()).booleanValue();
    }
}
