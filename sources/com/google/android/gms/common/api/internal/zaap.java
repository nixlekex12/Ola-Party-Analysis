package com.google.android.gms.common.api.internal;

import androidx.annotation.WorkerThread;
import com.google.android.gms.common.api.Api;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
final class zaap extends zaav {
    final /* synthetic */ zaaw zaa;
    private final ArrayList zac;

    public zaap(zaaw r2, ArrayList r3) {
        this.zaa = r2;
        super(r2, null);
        this.zac = r3;
    }

    @Override // com.google.android.gms.common.api.internal.zaav
    @WorkerThread
    public final void zaa() {
        zaaw r0 = this.zaa;
        zabe r1 = zaaw.zak(r0).zag;
        r1.zad = zaaw.zao(r0);
        ArrayList r2 = this.zac;
        int r3 = r2.size();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L5;
        Api.Client r5 = (Api.Client) r2.get(r4);
        zaaw r6 = this.zaa;
        r5.getRemoteService(zaaw.zam(r6), zaaw.zak(r6).zag.zad);
        r4 = r4 + 1;
        goto L3
    }
}
