package com.google.android.gms.dynamic;

/* JADX INFO: loaded from: classes2.dex */
final class zag implements zah {
    final /* synthetic */ DeferredLifecycleHelper zaa;

    zag(DeferredLifecycleHelper r1) {
        this.zaa = r1;
    }

    @Override // com.google.android.gms.dynamic.zah
    public final int zaa() {
        return 5;
    }

    @Override // com.google.android.gms.dynamic.zah
    public final void zab(LifecycleDelegate r1) {
        DeferredLifecycleHelper.zaa(this.zaa).onResume();
    }
}
