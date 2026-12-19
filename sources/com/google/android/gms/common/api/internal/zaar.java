package com.google.android.gms.common.api.internal;

import androidx.annotation.BinderThread;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
final class zaar extends com.google.android.gms.signin.internal.zac {
    private final WeakReference zaa;

    zaar(zaaw r2) {
        this.zaa = new WeakReference(r2);
    }

    @Override // com.google.android.gms.signin.internal.zac, com.google.android.gms.signin.internal.zae
    @BinderThread
    public final void zab(com.google.android.gms.signin.internal.zak r4) {
        zaaw r0 = (zaaw) this.zaa.get();
        if (r0 != null) goto L5;
        return;
    L5:
        zaaw.zak(r0).zal(new zaaq(this, r0, r0, r4));
    }
}
