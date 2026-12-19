package com.google.android.gms.tasks;

import android.app.Activity;
import androidx.annotation.MainThread;
import com.google.android.gms.common.api.internal.LifecycleCallback;
import com.google.android.gms.common.api.internal.LifecycleFragment;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzv extends LifecycleCallback {
    private final List zza;

    private zzv(LifecycleFragment r2) {
        super(r2);
        this.zza = new ArrayList();
        this.mLifecycleFragment.addCallback("TaskOnStopCallback", this);
    }

    public static zzv zza(Activity r2) {
        LifecycleFragment r3 = LifecycleCallback.getFragment(r2);
        monitor-enter(r3);
        zzv r0 = (zzv) r3.getCallbackOrNull("TaskOnStopCallback", zzv.class);     // Catch: Throwable -> L9
        if (r0 != null) goto L7;
        r0 = new zzv(r3);     // Catch: Throwable -> L9
    L7:
        monitor-exit(r3);     // Catch: Throwable -> L9
        return r0;
    L9:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    @MainThread
    public final void onStop() {
        List r0 = this.zza;
        monitor-enter(r0);
        Iterator r1 = this.zza.iterator();     // Catch: Throwable -> L13
    L6:
        if (r1.hasNext() == false) goto L10;
        zzq r2 = (zzq) ((WeakReference) r1.next()).get();     // Catch: Throwable -> L13
        if (r2 == null) goto L6;
        r2.zzc();     // Catch: Throwable -> L13
        goto L6
    L10:
        this.zza.clear();     // Catch: Throwable -> L13
        monitor-exit(r0);     // Catch: Throwable -> L13
        return;
    L13:
        th = move-exception;
        throw th;
    }

    public final void zzb(zzq r4) {
        List r0 = this.zza;
        monitor-enter(r0);
        this.zza.add(new WeakReference(r4));     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
