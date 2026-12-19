package com.google.android.gms.dynamic;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes2.dex */
final class zad implements zah {
    final /* synthetic */ FrameLayout zaa;
    final /* synthetic */ LayoutInflater zab;
    final /* synthetic */ ViewGroup zac;
    final /* synthetic */ Bundle zad;
    final /* synthetic */ DeferredLifecycleHelper zae;

    zad(DeferredLifecycleHelper r1, FrameLayout r2, LayoutInflater r3, ViewGroup r4, Bundle r5) {
        this.zae = r1;
        this.zaa = r2;
        this.zab = r3;
        this.zac = r4;
        this.zad = r5;
    }

    @Override // com.google.android.gms.dynamic.zah
    public final int zaa() {
        return 2;
    }

    @Override // com.google.android.gms.dynamic.zah
    public final void zab(LifecycleDelegate r5) {
        this.zaa.removeAllViews();
        this.zaa.addView(DeferredLifecycleHelper.zaa(this.zae).onCreateView(this.zab, this.zac, this.zad));
    }
}
