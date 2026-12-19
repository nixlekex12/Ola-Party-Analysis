package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes2.dex */
final class zaam extends zabg {
    final /* synthetic */ ConnectionResult zaa;
    final /* synthetic */ zaao zab;

    zaam(zaao r1, zabf r2, ConnectionResult r3) {
        this.zab = r1;
        this.zaa = r3;
        super(r2);
    }

    @Override // com.google.android.gms.common.api.internal.zabg
    @GuardedBy
    public final void zaa() {
        zaaw.zas(this.zab.zaa, this.zaa);
    }
}
