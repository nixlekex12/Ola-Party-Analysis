package com.google.android.gms.internal.ads;

import android.content.Context;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfvg extends zzfve {
    private static zzfvg zzc;

    static {
    }

    private zzfvg(Context r4) {
        super(r4, "paidv1_id", "paidv1_creation_time", "PaidV1LifecycleImpl");
    }

    public static final zzfvg zzj(Context r2) {
        monitor-enter(zzfvg.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (zzc != null) goto L7;
        zzc = new zzfvg(r2);     // Catch: Throwable -> L10
    L7:
        zzfvg r3 = zzc;     // Catch: Throwable -> L10
        monitor-exit(zzfvg.class);     // Catch: Throwable -> L10
        return r3;
    }

    public final zzfvd zzh(long r8, boolean r10) throws IOException {
        monitor-enter(zzfvg.class);
        zzfvd r9 = zzb(null, null, r8, r10);     // Catch: Throwable -> L8
        monitor-exit(zzfvg.class);     // Catch: Throwable -> L8
        return r9;
    L8:
        th = move-exception;
        throw th;
    }

    public final zzfvd zzi(String r2, String r3, long r4, boolean r6) throws IOException {
        monitor-enter(zzfvg.class);
        zzfvd r5 = zzb(r2, r3, r4, r6);     // Catch: Throwable -> L7
        monitor-exit(zzfvg.class);     // Catch: Throwable -> L7
        return r5;
    L7:
        th = move-exception;
        throw th;
    }

    public final void zzk() throws IOException {
        monitor-enter(zzfvg.class);
        zzf(false);     // Catch: Throwable -> L8
        monitor-exit(zzfvg.class);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public final void zzl() throws IOException {
        monitor-enter(zzfvg.class);
        zzf(true);     // Catch: Throwable -> L8
        monitor-exit(zzfvg.class);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }
}
