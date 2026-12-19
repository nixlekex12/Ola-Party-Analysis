package com.google.android.gms.common.api.internal;

/* JADX INFO: loaded from: classes2.dex */
final class zav implements Runnable {
    final /* synthetic */ zaaa zaa;

    zav(zaaa r1) {
        this.zaa = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zaaa.zaj(this.zaa).lock();
        zaaa.zap(this.zaa);     // Catch: Throwable -> L6
        zaaa.zaj(this.zaa).unlock();
        return;
    L6:
        th = move-exception;
        zaaa.zaj(this.zaa).unlock();
        throw th;
    }
}
