package com.google.android.gms.common.api.internal;

/* JADX INFO: loaded from: classes2.dex */
final class zacr implements Runnable {
    final /* synthetic */ com.google.android.gms.signin.internal.zak zaa;
    final /* synthetic */ zact zab;

    zacr(zact r1, com.google.android.gms.signin.internal.zak r2) {
        this.zab = r1;
        this.zaa = r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zact.zad(this.zab, this.zaa);
    }
}
