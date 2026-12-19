package com.google.android.gms.common.api.internal;

/* JADX INFO: loaded from: classes2.dex */
final class zaak implements Runnable {
    final /* synthetic */ zaaw zaa;

    zaak(zaaw r1) {
        this.zaa = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zaaw r0 = this.zaa;
        zaaw.zaf(r0).cancelAvailabilityErrorNotifications(zaaw.zac(r0));
    }
}
