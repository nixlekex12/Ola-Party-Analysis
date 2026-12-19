package com.google.android.gms.dynamic;

/* JADX INFO: loaded from: classes2.dex */
final class zaf implements zah {
    final /* synthetic */ DeferredLifecycleHelper zaa;

    zaf(DeferredLifecycleHelper r1) {
        this.zaa = r1;
    }

    @Override // com.google.android.gms.dynamic.zah
    public final int zaa() {
        return 4;
    }

    @Override // com.google.android.gms.dynamic.zah
    public final void zab(LifecycleDelegate r1) {
        DeferredLifecycleHelper.zaa(this.zaa).onStart();
    }
}
