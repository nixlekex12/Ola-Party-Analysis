package com.google.android.gms.internal.ads;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
final class zzchi implements View.OnAttachStateChangeListener {
    final /* synthetic */ zzcaf zza;
    final /* synthetic */ zzchl zzb;

    zzchi(zzchl r1, zzcaf r2) {
        this.zza = r2;
        this.zzb = r1;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View r4) {
        zzcaf r0 = this.zza;
        zzchl.zzf(this.zzb, r4, r0, 10);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View r1) {
    }
}
