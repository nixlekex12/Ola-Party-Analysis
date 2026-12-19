package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfs {

    @Nullable
    private static zzfs zza;
    private final Handler zzb;
    private final CopyOnWriteArrayList zzc;
    private final Object zzd;

    @GuardedBy
    private int zze;

    private zzfs(Context r4) {
        this.zzb = new Handler(Looper.getMainLooper());
        this.zzc = new CopyOnWriteArrayList();
        this.zzd = new Object();
        this.zze = 0;
        IntentFilter r0 = new IntentFilter();
        r0.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        r4.registerReceiver(new zzfr(this, null), r0);
    }

    public static synchronized zzfs zzb(Context r2) {
        monitor-enter(zzfs.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (zza != null) goto L7;
        zza = new zzfs(r2);     // Catch: Throwable -> L10
    L7:
        zzfs r3 = zza;     // Catch: Throwable -> L10
        monitor-exit(zzfs.class);
        return r3;
    }

    static /* synthetic */ void zzc(zzfs r3, int r4) {
        Object r0 = r3.zzd;
        monitor-enter(r0);
    L18:
        th = move-exception;
        throw th;
    L5:
        if (r3.zze != r4) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L18
        return;
    L8:
        r3.zze = r4;     // Catch: Throwable -> L18
        monitor-exit(r0);     // Catch: Throwable -> L18
        Iterator r1 = r3.zzc.iterator();
    L12:
        if (r1.hasNext() == false) goto L17;
        WeakReference r2 = (WeakReference) r1.next();
        zzzw r5 = (zzzw) r2.get();
        if (r5 != null) goto L15;
        r3.zzc.remove(r2);
        goto L12
    L15:
        zzzy.zzh(r5.zza, r4);
        goto L12
    }

    public final int zza() {
        Object r0 = this.zzd;
        monitor-enter(r0);
        int r1 = this.zze;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    public final void zzd(final zzzw r4) {
        Iterator r0 = this.zzc.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        WeakReference r1 = (WeakReference) r0.next();
        if (r1.get() != null) goto L4;
        this.zzc.remove(r1);
        goto L4
    L8:
        this.zzc.add(new WeakReference(r4));
        this.zzb.post(new zzfo(this, r4));
    }
}
