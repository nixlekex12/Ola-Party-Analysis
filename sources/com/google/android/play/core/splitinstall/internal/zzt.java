package com.google.android.play.core.splitinstall.internal;

import androidx.annotation.GuardedBy;
import com.google.android.play.core.listener.StateUpdatedListener;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class zzt {

    @GuardedBy
    protected final Set zza;

    public zzt() {
        this.zza = new HashSet();
    }

    public final synchronized void zza(StateUpdatedListener r2) {
        monitor-enter(this);
        this.zza.add(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzb(StateUpdatedListener r2) {
        monitor-enter(this);
        this.zza.remove(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzc(Object r3) {
        monitor-enter(this);
        Iterator r0 = this.zza.iterator();     // Catch: Throwable -> L10
    L5:
        if (r0.hasNext() == false) goto L8;
        ((StateUpdatedListener) r0.next()).onStateUpdate(r3);     // Catch: Throwable -> L10
        goto L5
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }
}
