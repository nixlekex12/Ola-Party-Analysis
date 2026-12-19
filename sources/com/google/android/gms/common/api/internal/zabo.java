package com.google.android.gms.common.api.internal;

/* JADX INFO: loaded from: classes2.dex */
final class zabo implements Runnable {
    final /* synthetic */ zabp zaa;

    zabo(zabp r1) {
        this.zaa = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zabq r0 = this.zaa.zaa;
        zabq.zae(r0).disconnect(zabq.zae(r0).getClass().getName().concat(" disconnecting because it was signed out."));
    }
}
