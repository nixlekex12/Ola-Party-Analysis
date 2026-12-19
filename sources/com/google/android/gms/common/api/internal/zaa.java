package com.google.android.gms.common.api.internal;

import android.app.Activity;
import androidx.annotation.MainThread;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@VisibleForTesting
final class zaa extends LifecycleCallback {
    private List zaa;

    private zaa(LifecycleFragment r2) {
        super(r2);
        this.zaa = new ArrayList();
        this.mLifecycleFragment.addCallback("LifecycleObserverOnStop", this);
    }

    static /* bridge */ /* synthetic */ zaa zaa(Activity r3) {
        monitor-enter(r3);
        LifecycleFragment r0 = LifecycleCallback.getFragment(r3);     // Catch: Throwable -> L8
        zaa r1 = (zaa) r0.getCallbackOrNull("LifecycleObserverOnStop", zaa.class);     // Catch: Throwable -> L8
        if (r1 != null) goto L6;
        r1 = new zaa(r0);     // Catch: Throwable -> L8
    L6:
        monitor-exit(r3);     // Catch: Throwable -> L8
        return r1;
    L8:
        th = move-exception;
        throw th;
    }

    static /* bridge */ /* synthetic */ void zab(zaa r0, Runnable r1) {
        r0.zac(r1);
    }

    private final synchronized void zac(Runnable r2) {
        monitor-enter(this);
        this.zaa.add(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    @MainThread
    public final void onStop() {
        monitor-enter(this);
        List r0 = this.zaa;     // Catch: Throwable -> L10
        this.zaa = new ArrayList();     // Catch: Throwable -> L10
        monitor-exit(this);     // Catch: Throwable -> L10
        Iterator r1 = r0.iterator();
    L7:
        if (r1.hasNext() == false) goto L9;
        ((Runnable) r1.next()).run();
        goto L7
    L9:
        return;
    L10:
        th = move-exception;
        throw th;
    }
}
