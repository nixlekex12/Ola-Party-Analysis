package com.google.android.gms.common.api.internal;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
final class zabd extends zabw {
    private final WeakReference zaa;

    zabd(zabe r2) {
        this.zaa = new WeakReference(r2);
    }

    @Override // com.google.android.gms.common.api.internal.zabw
    public final void zaa() {
        zabe r0 = (zabe) this.zaa.get();
        if (r0 != null) goto L5;
        return;
    L5:
        zabe.zai(r0);
    }
}
