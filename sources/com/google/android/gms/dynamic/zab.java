package com.google.android.gms.dynamic;

import android.app.Activity;
import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
final class zab implements zah {
    final /* synthetic */ Activity zaa;
    final /* synthetic */ Bundle zab;
    final /* synthetic */ Bundle zac;
    final /* synthetic */ DeferredLifecycleHelper zad;

    zab(DeferredLifecycleHelper r1, Activity r2, Bundle r3, Bundle r4) {
        this.zad = r1;
        this.zaa = r2;
        this.zab = r3;
        this.zac = r4;
    }

    @Override // com.google.android.gms.dynamic.zah
    public final int zaa() {
        return 0;
    }

    @Override // com.google.android.gms.dynamic.zah
    public final void zab(LifecycleDelegate r4) {
        DeferredLifecycleHelper.zaa(this.zad).onInflate(this.zaa, this.zab, this.zac);
    }
}
