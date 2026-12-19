package com.google.android.gms.common.api.internal;

/* JADX INFO: loaded from: classes2.dex */
final class zabn implements Runnable {
    final /* synthetic */ int zaa;
    final /* synthetic */ zabq zab;

    zabn(zabq r1, int r2) {
        this.zab = r1;
        this.zaa = r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zabq.zak(this.zab, this.zaa);
    }
}
