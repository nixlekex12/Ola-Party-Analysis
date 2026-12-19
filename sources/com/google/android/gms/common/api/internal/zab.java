package com.google.android.gms.common.api.internal;

import androidx.annotation.VisibleForTesting;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public final class zab extends ActivityLifecycleObserver {
    private final WeakReference zaa;

    @VisibleForTesting
    zab(zaa r2) {
        this.zaa = new WeakReference(r2);
    }

    @Override // com.google.android.gms.common.api.internal.ActivityLifecycleObserver
    @CanIgnoreReturnValue
    public final ActivityLifecycleObserver onStopCallOnce(Runnable r2) {
        zaa r0 = (zaa) this.zaa.get();
        if (r0 == null) goto L7;
        zaa.zab(r0, r2);
        return this;
    L7:
        throw new IllegalStateException("The target activity has already been GC'd");
    }
}
