package com.google.android.gms.common.api.internal;

import androidx.annotation.WorkerThread;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.BaseGmsClient;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes2.dex */
final class zaao extends zaav {
    final /* synthetic */ zaaw zaa;
    private final Map zac;

    public zaao(zaaw r2, Map r3) {
        this.zaa = r2;
        super(r2, null);
        this.zac = r3;
    }

    @Override // com.google.android.gms.common.api.internal.zaav
    @GuardedBy
    @WorkerThread
    public final void zaa() {
        com.google.android.gms.common.internal.zal r0 = new com.google.android.gms.common.internal.zal(zaaw.zaf(this.zaa));
        ArrayList r1 = new ArrayList();
        ArrayList r2 = new ArrayList();
        Iterator r3 = this.zac.keySet().iterator();
    L4:
        if (r3.hasNext() == false) goto L11;
        Api.Client r4 = (Api.Client) r3.next();
        if (r4.requiresGooglePlayServices() == false) goto L10;
        if (zaal.zaa((zaal) this.zac.get(r4)) == true) goto L10;
        r1.add(r4);
    L10:
        r2.add(r4);
        goto L4
    L11:
        int r5 = 0;
        int r6 = -1;
        if (r1.isEmpty() == false) goto L18;
        int r7 = r2.size();
    L14:
        if (r5 >= r7) goto L22;
        Api.Client r8 = (Api.Client) r2.get(r5);
        r6 = r0.zab(zaaw.zac(this.zaa), r8);
        r5 = r5 + 1;
        if (r6 != 0) goto L14;
    L22:
        if (r6 == 0) goto L25;
        ConnectionResult r9 = new ConnectionResult(r6, null);
        zaaw r10 = this.zaa;
        zaaw.zak(r10).zal(new zaam(this, r10, r9));
        return;
    L25:
        zaaw r11 = this.zaa;
        if (zaaw.zav(r11) == true) goto L28;
    L30:
        Iterator r12 = this.zac.keySet().iterator();
    L32:
        if (r12.hasNext() == false) goto L39;
        Api.Client r13 = (Api.Client) r12.next();
        BaseGmsClient.ConnectionProgressReportCallbacks r14 = (BaseGmsClient.ConnectionProgressReportCallbacks) this.zac.get(r13);
        if (r13.requiresGooglePlayServices() == false) goto L38;
        if (r0.zab(zaaw.zac(this.zaa), r13) == 0) goto L38;
        zaaw r15 = this.zaa;
        zaaw.zak(r15).zal(new zaan(this, r15, r14));
    L38:
        r13.connect(r14);
        goto L32
    L39:
        return;
    L28:
        if (zaaw.zan(r11) == null) goto L30;
        zaaw.zan(r11).zab();
        goto L30
    L18:
        int r16 = r1.size();
    L19:
        if (r5 >= r16) goto L22;
        Api.Client r17 = (Api.Client) r1.get(r5);
        r6 = r0.zab(zaaw.zac(this.zaa), r17);
        r5 = r5 + 1;
        if (r6 == 0) goto L19;
        goto L22
    }
}
