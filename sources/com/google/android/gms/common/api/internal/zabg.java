package com.google.android.gms.common.api.internal;

/* JADX INFO: loaded from: classes2.dex */
abstract class zabg {
    private final zabf zaa;

    protected zabg(zabf r1) {
        this.zaa = r1;
    }

    protected abstract void zaa();

    public final void zab(zabi r3) {
        zabi.zah(r3).lock();
    L9:
        th = move-exception;
        zabi.zah(r3).unlock();
        throw th;
    L4:
        if (zabi.zag(r3) == this.zaa) goto L7;
    L5:
        zabi.zah(r3).unlock();
        return;
    L7:
        zaa();     // Catch: Throwable -> L9
        goto L5
    }
}
