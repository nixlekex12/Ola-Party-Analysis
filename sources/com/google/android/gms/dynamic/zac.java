package com.google.android.gms.dynamic;

import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
final class zac implements zah {
    final /* synthetic */ Bundle zaa;
    final /* synthetic */ DeferredLifecycleHelper zab;

    zac(DeferredLifecycleHelper r1, Bundle r2) {
        this.zab = r1;
        this.zaa = r2;
    }

    @Override // com.google.android.gms.dynamic.zah
    public final int zaa() {
        return 1;
    }

    @Override // com.google.android.gms.dynamic.zah
    public final void zab(LifecycleDelegate r2) {
        DeferredLifecycleHelper.zaa(this.zab).onCreate(this.zaa);
    }
}
