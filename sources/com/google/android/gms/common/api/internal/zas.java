package com.google.android.gms.common.api.internal;

/* JADX INFO: loaded from: classes2.dex */
final class zas {
    final /* synthetic */ BasePendingResult zaa;

    /* synthetic */ zas(BasePendingResult r1, zar r2) {
        this.zaa = r1;
    }

    protected final void finalize() throws Throwable {
        BasePendingResult.zal(BasePendingResult.zaj(this.zaa));
        super.finalize();
    }
}
