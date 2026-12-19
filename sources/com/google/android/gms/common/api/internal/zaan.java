package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.BaseGmsClient;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes2.dex */
final class zaan extends zabg {
    final /* synthetic */ BaseGmsClient.ConnectionProgressReportCallbacks zaa;

    zaan(zaao r1, zabf r2, BaseGmsClient.ConnectionProgressReportCallbacks r3) {
        this.zaa = r3;
        super(r2);
    }

    @Override // com.google.android.gms.common.api.internal.zabg
    @GuardedBy
    public final void zaa() {
        this.zaa.onReportServiceBinding(new ConnectionResult(16, null));
    }
}
