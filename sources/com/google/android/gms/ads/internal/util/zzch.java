package com.google.android.gms.ads.internal.util;

import android.content.Context;
import android.os.StrictMode;
import com.google.android.gms.internal.ads.zzbwj;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzch {
    @Deprecated
    public static Object zza(Context r2, Callable r3) {
        StrictMode.ThreadPolicy r0 = StrictMode.getThreadPolicy();     // Catch: Throwable -> L9
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(r0).permitDiskReads().permitDiskWrites().build());     // Catch: Throwable -> L6
        Object r4 = r3.call();     // Catch: Throwable -> L6
        StrictMode.setThreadPolicy(r0);     // Catch: Throwable -> L9
        return r4;
    L6:
        th = move-exception;
        StrictMode.setThreadPolicy(r0);     // Catch: Throwable -> L9
        throw th;     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Unexpected exception.", th);
        zzbwj.zza(r2).zzh(th, "StrictModeUtil.runWithLaxStrictMode");
        return null;
    }
}
