package com.google.android.gms.internal.ads;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public class zzdez {
    protected final Map zza;

    protected zzdez(Set r2) {
        this.zza = new HashMap();
        zzp(r2);
    }

    public final synchronized void zzk(zzdha r2) {
        monitor-enter(this);
        zzo(r2.zza, r2.zzb);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzo(Object r2, Executor r3) {
        monitor-enter(this);
        this.zza.put(r2, r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzp(Set r2) {
        monitor-enter(this);
        Iterator r3 = r2.iterator();     // Catch: Throwable -> L10
    L5:
        if (r3.hasNext() == false) goto L8;
        zzk((zzdha) r3.next());     // Catch: Throwable -> L10
        goto L5
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    protected final synchronized void zzq(final zzdey r5) {
        monitor-enter(this);
        Iterator r0 = this.zza.entrySet().iterator();     // Catch: Throwable -> L10
    L5:
        if (r0.hasNext() == false) goto L8;
        Map.Entry r1 = (Map.Entry) r0.next();     // Catch: Throwable -> L10
        final Object r2 = r1.getKey();     // Catch: Throwable -> L10
        ((Executor) r1.getValue()).execute(new zzdex(r5, r2));     // Catch: Throwable -> L10
        goto L5
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }
}
