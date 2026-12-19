package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzarp {
    public static final boolean zza = false;
    private final List zzb;
    private boolean zzc;

    static {
        zza = zzarq.zzb;
    }

    zzarp() {
        this.zzb = new ArrayList();
        this.zzc = false;
    }

    protected final void finalize() throws Throwable {
        if (this.zzc == true) goto L6;
        zzb("Request on the loose");
        zzarq.zzb("Marker log finalized without finish() - uncaught exit point for request", new Object[0]);
        return;
    }

    public final synchronized void zza(String r9, long r10) {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.zzc == true) goto L9;
        this.zzb.add(new zzaro(r9, r10, SystemClock.elapsedRealtime()));     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L9:
        throw new IllegalStateException("Marker added to finished log");     // Catch: Throwable -> L10
    }

    public final synchronized void zzb(String r10) {
        monitor-enter(this);
        this.zzc = true;     // Catch: Throwable -> L18
        if (this.zzb.size() != 0) goto L7;
        long r7 = 0;
    L9:
        if (r7 <= 0) goto L16;
        long r1 = ((zzaro) this.zzb.get(0)).zzc;     // Catch: Throwable -> L18
        zzarq.zza("(%-4d ms) %s", new Object[]{Long.valueOf(r7), r10});     // Catch: Throwable -> L18
        Iterator r11 = this.zzb.iterator();     // Catch: Throwable -> L18
    L12:
        if (r11.hasNext() == false) goto L16;
        zzaro r5 = (zzaro) r11.next();     // Catch: Throwable -> L18
        long r6 = r5.zzc;     // Catch: Throwable -> L18
        zzarq.zza("(+%-4d) [%2d] %s", new Object[]{Long.valueOf(r6 - r1), Long.valueOf(r5.zzb), r5.zza});     // Catch: Throwable -> L18
        r1 = r6;
    L16:
        monitor-exit(this);
        return;
    L7:
        long r8 = ((zzaro) this.zzb.get(0)).zzc;     // Catch: Throwable -> L18
        List r2 = this.zzb;     // Catch: Throwable -> L18
        r7 = ((zzaro) r2.get(r2.size() - 1)).zzc - r8;     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        throw th;
    }
}
