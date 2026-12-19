package com.google.android.gms.internal.measurement;

import android.net.Uri;
import androidx.annotation.GuardedBy;
import androidx.collection.a;

/* JADX INFO: loaded from: classes3.dex */
public final class zzho {

    @GuardedBy
    private static final a zza = null;

    static {
        zza = new a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static synchronized Uri zza(String r4) {
        monitor-enter(zzho.class);
        a r1 = zza;     // Catch: Throwable -> L11
        Uri r2 = (Uri) r1.get("com.google.android.gms.measurement");     // Catch: Throwable -> L11
        if (r2 != null) goto L9;
        Uri r3 = Uri.parse("content://com.google.android.gms.phenotype/".concat(String.valueOf(Uri.encode("com.google.android.gms.measurement"))));     // Catch: Throwable -> L11
        r1.put("com.google.android.gms.measurement", r3);     // Catch: Throwable -> L11
        monitor-exit(zzho.class);
        return r3;
    L9:
        monitor-exit(zzho.class);
        return r2;
    L11:
        th = move-exception;
        throw th;
    }
}
