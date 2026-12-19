package com.google.android.gms.dynamic;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
final class zaa implements OnDelegateCreatedListener {
    final /* synthetic */ DeferredLifecycleHelper zaa;

    zaa(DeferredLifecycleHelper r1) {
        this.zaa = r1;
    }

    @Override // com.google.android.gms.dynamic.OnDelegateCreatedListener
    public final void onDelegateCreated(LifecycleDelegate r3) {
        DeferredLifecycleHelper.zac(this.zaa, r3);
        Iterator r4 = DeferredLifecycleHelper.zab(this.zaa).iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        ((zah) r4.next()).zab(DeferredLifecycleHelper.zaa(this.zaa));
        goto L4
    L6:
        DeferredLifecycleHelper.zab(this.zaa).clear();
        DeferredLifecycleHelper.zad(this.zaa, null);
    }
}
